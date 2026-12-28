# K8S my-app Deployment.
resource "kubernetes_deployment" "this" {
  wait_for_rollout = false

  timeouts {
    create = "20m"
    update = "20m"
  }

  metadata {
    name      = var.app_name
    namespace = var.namespace
    labels    = { app = var.app_name, managed_by = "terraform" }
  }
  spec {
    replicas = var.replicas
    selector { match_labels = { app = var.app_name } }
    template {
      metadata { labels = { app = var.app_name } }
      spec {
        init_container {
          name              = "wait-for-postgres"
          image             = "busybox:1.36"
          image_pull_policy = "IfNotPresent"
          command = [
            "/bin/sh",
            "-c",
            "until nc -z postgres 5432; do echo waiting for postgres; sleep 2; done"
          ]
        }
        init_container {
          name              = "wait-for-rustfs"
          image             = "busybox:1.36"
          image_pull_policy = "IfNotPresent"
          command = [
            "/bin/sh",
            "-c",
            "until nc -z rustfs 9000; do echo waiting for rustfs; sleep 2; done"
          ]
        }
        container {
          name              = var.app_name
          image             = var.image
          image_pull_policy = "IfNotPresent"
          port { container_port = 8080 }
          env_from {
            config_map_ref { name = var.config_map_name }
          }
          env_from {
            secret_ref { name = var.secret_name }
          }
          startup_probe {
            http_get {
              path = "/actuator/health"
              port = 8080
            }
            period_seconds  = 5
            timeout_seconds = 5
            # Minikube + JPA cold start ~3분+ (30×5s면 kubelet이 컨테이너 재시작 → apply 무한 대기 → 타임아웃)
            failure_threshold = 60
          }
          readiness_probe {
            http_get {
              path = "/actuator/health"
              port = 8080
            }
            period_seconds  = 5
            timeout_seconds = 5
          }
          liveness_probe {
            http_get {
              path = "/actuator/health"
              port = 8080
            }
            period_seconds  = 10
            timeout_seconds = 5
          }
        }
      }
    }
  }
}

# K8S my-app Service.
resource "kubernetes_service" "this" {
  metadata {
    name      = "${var.app_name}-svc"
    namespace = var.namespace
  }
  spec {
    type     = "ClusterIP"
    selector = { app = var.app_name }
    port {
      name        = "http"
      port        = 80
      target_port = 8080
    }
  }
}
