#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT_DIR"

echo "Starting Docker Kafka stack..."
docker-compose -f docker/docker-compose.yml up -d

echo "Waiting 5s for Kafka..."
sleep 5

echo "Build & run using Gradle wrapper if present..."
if [ -x "./gradlew" ]; then
  ./gradlew clean run
else
  echo "Gradle wrapper not found. Generate it with: gradle wrapper --gradle-version 8.6 (or run with a local gradle install)"
fi
