# PostgreSQL
variable "postgres_db" {
  description = "PostgreSQL DB명"
  type        = string
}

variable "postgres_user" {
  description = "PostgreSQL 사용자명"
  type        = string
}

variable "postgres_password" {
  description = "PostgreSQL 비밀번호"
  type        = string
  sensitive   = true
}

# Server
variable "server_port" {
  description = "서버 포트"
  type        = string
}

variable "app_jwt_secret" {
  description = "JWT 서명 키"
  type        = string
  sensitive   = true
}

variable "app_jwt_access_token_duration" {
  description = "Access token 유효 기간"
  type        = string
}

variable "app_jwt_refresh_token_duration" {
  description = "Refresh token 유효 기간"
  type        = string
}

# RustFS
variable "rustfs_access_key" {
  description = "RustFS access key"
  type        = string
  sensitive   = true
}

variable "rustfs_secret_key" {
  description = "RustFS secret key"
  type        = string
  sensitive   = true

  validation {
    condition     = length(var.rustfs_secret_key) >= 8
    error_message = "rustfs_secret_key는 최소 8자 이상이어야 합니다."
  }
}

variable "rustfs_address" {
  description = "RustFS API 주소"
  type        = string
}

variable "rustfs_console_address" {
  description = "RustFS console 주소"
  type        = string
}

variable "rustfs_console_enable" {
  description = "RustFS console 활성화 여부"
  type        = string
}

# S3 설정 값. 비어있으면 Local RustFS를 기본 객체 저장소로 사용.
variable "s3_endpoint" {
  description = "S3 endpoint"
  type        = string
  default     = ""
}

variable "s3_region" {
  description = "S3 region"
  type        = string
  default     = ""
}

variable "s3_bucket" {
  description = "S3 bucket"
  type        = string
  default     = ""
}

variable "s3_access_key" {
  description = "S3 access key"
  type        = string
  sensitive   = true
  default     = ""
}

variable "s3_secret_key" {
  description = "S3 secret key"
  type        = string
  sensitive   = true
  default     = ""
}

variable "s3_path_style" {
  description = "S3 path-style access"
  type        = string
  default     = ""
}
