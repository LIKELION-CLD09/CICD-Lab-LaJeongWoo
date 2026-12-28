locals {
  app_name    = "postgres"
  image       = "postgres:18-alpine"
  volume_name = "postgres-data"
}

# K8S postgres Deployment.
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
          port { container_port = 5432 }
          env_from {
            secret_ref { name = var.secret_name }
          }
          volume_mount {
            name       = local.volume_name
            mount_path = "/var/lib/postgresql"
          }
          readiness_probe {
            exec {
              command = ["/bin/sh", "-c", "pg_isready -U \"$POSTGRES_USER\" -d \"$POSTGRES_DB\""]
            }
            initial_delay_seconds = 5
            period_seconds        = 5
          }
          liveness_probe {
            exec {
              command = ["/bin/sh", "-c", "pg_isready -U \"$POSTGRES_USER\" -d \"$POSTGRES_DB\""]
            }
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

# K8S postgres Service.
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
      name        = "postgres"
      port        = 5432
      target_port = 5432
    }
  }
}
