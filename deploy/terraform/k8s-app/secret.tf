# K8S 기동에 필요한 비밀 값. K8S 클러스터 내 비밀 저장소에 저장.
resource "kubernetes_secret" "this" {
  metadata {
    name      = local.env_secret_name
    namespace = local.env_namespace
  }

  data = {
    POSTGRES_DB       = var.postgres_db
    POSTGRES_USER     = var.postgres_user
    POSTGRES_PASSWORD = var.postgres_password

    SPRING_DATASOURCE_URL      = "jdbc:postgresql://postgres:5432/${var.postgres_db}"
    SPRING_DATASOURCE_USERNAME = var.postgres_user
    SPRING_DATASOURCE_PASSWORD = var.postgres_password

    SERVER_PORT = var.server_port

    APP_JWT_SECRET                 = var.app_jwt_secret
    APP_JWT_ACCESS_TOKEN_DURATION  = var.app_jwt_access_token_duration
    APP_JWT_REFRESH_TOKEN_DURATION = var.app_jwt_refresh_token_duration

    RUSTFS_ACCESS_KEY      = var.rustfs_access_key
    RUSTFS_SECRET_KEY      = var.rustfs_secret_key
    RUSTFS_ADDRESS         = var.rustfs_address
    RUSTFS_CONSOLE_ADDRESS = var.rustfs_console_address
    RUSTFS_CONSOLE_ENABLE  = var.rustfs_console_enable

    S3_ENDPOINT   = var.s3_endpoint != "" ? var.s3_endpoint : var.rustfs_address
    S3_REGION     = var.s3_region != "" ? var.s3_region : "ap-northeast-2"
    S3_BUCKET     = var.s3_bucket != "" ? var.s3_bucket : "lab-uploads"
    S3_ACCESS_KEY = var.s3_access_key != "" ? var.s3_access_key : var.rustfs_access_key
    S3_SECRET_KEY = var.s3_secret_key != "" ? var.s3_secret_key : var.rustfs_secret_key
    S3_PATH_STYLE = var.s3_path_style != "" ? var.s3_path_style : "true"
  }
}
