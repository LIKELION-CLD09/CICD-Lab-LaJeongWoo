cd "$(dirname "$0")"

# 1. ../../nginx/service-env.inc 파일 내용을 변경.
cat <<'EOF' > ../../nginx/service-env.inc
set $service_url http://app-green:8080;
EOF

# 2. nginx 컨테이너에서 nginx 설정 테스트
docker exec bg-nginx nginx -t

# 3. nginx 컨테이너에서 nginx 설정 리로드
docker exec bg-nginx nginx -s reload