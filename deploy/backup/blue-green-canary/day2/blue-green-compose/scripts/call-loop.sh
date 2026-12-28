#!/usr/bin/env bash

# 💡 AI를 사용해 원본 PowerShell 스크립트 -> Bash 스크립트 변환함.

URL="http://localhost/api/version"
success=0
fail=0

# 고정 형태의 /api/version JSON에서 문자열 필드만 추출 (실험용)
json_string_field() {
  local key=$1 body=$2
  if [[ $body =~ \"$key\"[[:space:]]*:[[:space:]]*\"([^\"]+)\" ]]; then
    printf '%s' "${BASH_REMATCH[1]}"
  fi
}

for i in $(seq 1 30); do
  time=$(date "+%H:%M:%S")
  num=$(printf '%02d' "$i")

  if response=$(curl -sf --max-time 2 "$URL" 2>&1); then
    color=$(json_string_field color "$response")
    version=$(json_string_field version "$response")
    message=$(json_string_field message "$response")
    success=$((success + 1))
    printf '\033[32m[%s] #%s OK   -> color=%-5s version=%s msg=%s\033[0m\n' \
      "$time" "$num" "$color" "$version" "$message"
  else
    fail=$((fail + 1))
    printf '\033[31m[%s] #%s FAIL -> %s\033[0m\n' "$time" "$num" "$response"
  fi

  sleep 1
done

printf '\n\033[36m=== 실험 결과: 성공 %s건 / 실패 %s건 ===\033[0m\n' "$success" "$fail"