#!/usr/bin/env bash
# Instala el framework SM (binario de OSP versionado en Java/library) en el repositorio Maven local,
# para compilar sin VPN ni Artifactory. Uso: scripts/ci/install-sm-framework.sh
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/../.." && pwd)"
LIB="$ROOT/Java/library"
SETTINGS="$ROOT/scripts/ci/maven-settings.xml"
MVN="mvn -B -q -s $SETTINGS ${MAVEN_EXTRA_ARGS:-}"
WORK="$(mktemp -d)"; trap 'rm -rf "$WORK"' EXIT

echo ">> Super-POMs SM"
for d in "$LIB"/super-pom/*/; do
  for f in "$d"pom.xml "$d"sm-core-pom.xml; do
    [ -f "$f" ] || continue
    $MVN org.apache.maven.plugins:maven-install-plugin:3.1.2:install-file -Dfile="$f" -DpomFile="$f" -Dpackaging=pom
    echo "   $(basename "$d")/$(basename "$f")"
  done
done

echo ">> POMs padre SM 4.12.2 (usados por sm-manager-api, sm-datarepo-*, sm-pyservice-*)"
for f in "$LIB"/poms-4.12.2/*.pom; do
  $MVN org.apache.maven.plugins:maven-install-plugin:3.1.2:install-file -Dfile="$f" -DpomFile="$f" -Dpackaging=pom
  echo "   $(basename "$f")"
done

echo ">> Librerias SM"
for j in "$LIB"/*.jar; do
  pom="$WORK/$(basename "$j" .jar).pom"
  unzip -p "$j" 'META-INF/maven/*/pom.xml' > "$pom"
  $MVN org.apache.maven.plugins:maven-install-plugin:3.1.2:install-file -Dfile="$j" -DpomFile="$pom"
  echo "   $(basename "$j")"
done

echo ">> Artefactos adicionales (jar + pom con el mismo nombre en Java/library/extra)"
for j in "$LIB"/extra/*.jar; do
  [ -f "$j" ] || continue
  $MVN org.apache.maven.plugins:maven-install-plugin:3.1.2:install-file -Dfile="$j" -DpomFile="${j%.jar}.pom"
  echo "   $(basename "$j")"
done
