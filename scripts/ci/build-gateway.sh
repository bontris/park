#!/usr/bin/env bash
# Compila el API Gateway (Spring Boot 3, Java 17) solo con Maven Central.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
mvn -B -s "$ROOT/scripts/ci/maven-settings.xml" ${MAVEN_EXTRA_ARGS:-} \
  -f "$ROOT/Java/smpa-apigateway/smpa-apigateway-core/pom.xml" -DskipTests package
ls -la "$ROOT"/Java/smpa-apigateway/smpa-apigateway-core/target/*.jar
