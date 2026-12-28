#!/usr/bin/env bash

# 💡 AI를 사용해 원본 PowerShell 스크립트 -> Bash 스크립트 변환함.

COUNT=100
URL="http://localhost:18080/api/version"

while [[ $# -gt 0 ]]; do
  case "$1" in
    -c|--count)
      COUNT="$2"
      shift 2
      ;;
    -u|--url)
      URL="$2"
      shift 2
      ;;
    -h|--help)
      echo "사용법: $0 [-c|--count 횟수] [-u|--url 대상URL]"
      exit 0
      ;;
    *)
      # 위치 인자 지원: 첫 번째는 COUNT, 두 번째는 URL
      if [[ "$1" =~ ^[0-9]+$ ]]; then
        COUNT="$1"
      else
        URL="$1"
      fi
      shift
      ;;
  esac
done

if ! [[ "$COUNT" =~ ^[1-9][0-9]*$ ]]; then
  echo "오류: 횟수(COUNT)는 1 이상의 정수여야 합니다. (현재 값: $COUNT)" >&2
  exit 1
fi

v1=0
v2=0
err=0

CYAN='\033[0;36m'
GREEN='\033[0;32m'
YELLOW='\033[0;33m'
RED='\033[0;31m'
NC='\033[0m' # 색상 초기화

echo -e "${CYAN}[${URL}] 로 총 ${COUNT} 회 요청을 전송합니다...${NC}"

for ((i = 1; i <= COUNT; i++)); do
  if resp=$(curl -s --fail --max-time 3 "$URL" 2>/dev/null); then
    if [[ "$resp" == *"v2"* ]]; then
      ((v2++))
    elif [[ "$resp" == *"v1"* ]]; then
      ((v1++))
    else
      ((err++))
    fi
  else
    ((err++))
  fi
done

v1_pct=$(awk -v v="$v1" -v total="$COUNT" 'BEGIN { printf "%.1f", (v / total) * 100 }')
v2_pct=$(awk -v v="$v2" -v total="$COUNT" 'BEGIN { printf "%.1f", (v / total) * 100 }')

echo "----------------------------------------"
printf "${GREEN}v1 (Stable) : %3d 회 (%s%%)${NC}\n" "$v1" "$v1_pct"
printf "${YELLOW}v2 (Canary) : %3d 회 (%s%%)${NC}\n" "$v2" "$v2_pct"
printf "${RED}Error       : %3d 회${NC}\n" "$err"
echo "----------------------------------------"
