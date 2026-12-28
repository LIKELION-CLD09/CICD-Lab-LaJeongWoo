locals {
  env = terraform.workspace

  env_app_name    = "my-app"
  env_namespace   = "tf-app-${terraform.workspace}"
  env_image       = "my-app:v1"
  env_replicas    = terraform.workspace == "prod" ? 2 : 1
  env_app_version = "v1-${local.env}"

  env_secret_name     = "${local.env_app_name}-secret"
  env_config_map_name = "${local.env_app_name}-config"
  env_ingress_host    = "${local.env}.tf.localhost"
}

resource "kubernetes_namespace" "this" {
  metadata { name = local.env_namespace }
}

module "postgres" {
  source = "./modules/postgres"

  namespace   = local.env_namespace
  secret_name = local.env_secret_name
}

module "rustfs" {
  source = "./modules/rustfs"

  namespace   = local.env_namespace
  secret_name = local.env_secret_name
}

module "app" {
  source = "./modules/app"

  namespace       = local.env_namespace
  secret_name     = local.env_secret_name
  config_map_name = local.env_config_map_name

  app_name     = local.env_app_name
  image        = local.env_image
  replicas     = local.env_replicas
  app_version  = local.env_app_version
  ingress_host = local.env_ingress_host

  depends_on = [
    module.postgres,
    module.rustfs
  ]
}
