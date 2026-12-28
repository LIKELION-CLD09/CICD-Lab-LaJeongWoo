# 앱 설정 값. K8S 클러스터 내 설정 저장소에 저장.
resource "kubernetes_config_map" "this" {
  metadata {
    name      = local.env_config_map_name
    namespace = local.env_namespace
  }
  data = {
    APP_VERSION = local.env_app_version
    APP_COLOR   = "blue"
  }
}
