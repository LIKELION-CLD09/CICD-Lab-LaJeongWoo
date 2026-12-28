variable "namespace" {
  description = "리소스를 배포할 K8S 네임스페이스"
  type        = string
}

variable "app_name" {
  description = "애플리케이션 이름"
  type        = string
}

variable "image" {
  description = "이미지 이름"
  type        = string
}

variable "replicas" {
  description = "복제본 수"
  type        = number
}

variable "app_version" {
  description = "애플리케이션 버전"
  type        = string
}

variable "ingress_host" {
  description = "Ingress 호스트"
  type        = string
}

variable "secret_name" {
  description = "K8S Secret 명칭"
  type        = string
}

variable "config_map_name" {
  description = "K8S ConfigMap 명칭"
  type        = string
}
