variable "namespace" {
  description = "리소스를 배포할 K8S 네임스페이스"
  type        = string
}

variable "secret_name" {
  description = "K8S Secret 명칭"
  type        = string
}