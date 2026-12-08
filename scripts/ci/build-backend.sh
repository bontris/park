#!/usr/bin/env bash
# Compila los 7 servicios core (Java 8) sin VPN ni Artifactory.
# Requisitos: JDK 8 en JAVA_HOME, Maven 3.9, y haber corrido install-sm-framework.sh.
# Los servicios se referencian entre si (ej. ot usa seguridad-api-impl y seguridad usa ot-api-impl),
# por eso se compila en dos fases: 1) APIs publicas (-Papi) de todos, 2) todo (-Pall).
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
SETTINGS="$ROOT/scripts/ci/maven-settings.xml"
MVN="mvn -B -s $SETTINGS ${MAVEN_EXTRA_ARGS:-}"
SERVICES="${SERVICES:-parametros media seguridad entidades repuestos reportes ot}"

for phase in api all; do
  for s in $SERVICES; do
    echo "::group::[$phase] smpa-$s"
    $MVN -f "$ROOT/Java/smpa-$s/smpa-$s-pom/pom.xml" -P"$phase" -DskipTests -Dmaven.javadoc.skip=true install
    echo "::endgroup::"
  done
done

echo ">> Artefactos:"
ls -la "$ROOT"/Java/smpa-*/smpa-*-core/target/*.jar
