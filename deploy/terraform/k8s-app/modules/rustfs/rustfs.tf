locals {
  app_name    = "rustfs"
  image       = "rustfs/rustfs:latest"
  volume_name = "rustfs-data"
}

# K8S rustfs Deployment.
resource "kubernetes_deployment" "this" {
  metadata {
    name      = local.app_name
    namespace = var.namespace
    labels    = { app = local.app_name, managed_by = "terraform" }
  }
  spec {
    replicas = 1
    selector { match_labels = { app = local.app_name } }
    template {
      metadata { labels = { app = local.app_name } }
      spec {
        container {
          name              = local.app_name
          image             = local.image
          image_pull_policy = "IfNotPresent"
          port {
            name           = "api"
            container_port = 9000
          }
          port {
            name           = "console"
            container_port = 9001
          }
          env_from {
            secret_ref { name = var.secret_name }
          }
          volume_mount {
            name       = local.volume_name
            mount_path = "/data"
          }
          readiness_probe {
            tcp_socket { port = 9000 }
            initial_delay_seconds = 5
            period_seconds        = 5
          }
          liveness_probe {
            tcp_socket { port = 9000 }
            initial_delay_seconds = 15
            period_seconds        = 10
          }
        }
        volume {
          name = local.volume_name
          empty_dir {}
        }
      }
    }
  }
}

# K8S rustfs Service.
resource "kubernetes_service" "this" {
  metadata {
    name      = local.app_name
    namespace = var.namespace
    labels    = { app = local.app_name }
  }
  spec {
    type     = "ClusterIP"
    selector = { app = local.app_name }
    port {
      name        = "api"
      port        = 9000
      target_port = 9000
    }
    port {
      name        = "console"
      port        = 9001
      target_port = 9001
    }
  }
}
