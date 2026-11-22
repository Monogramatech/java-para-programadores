#!/usr/bin/env bash
# Confere o exemplo de dois pacotes (cena do package-private): o javac tem de falhar com o erro esperado.
#   bash aula-2.2-parte-1/codigo/pacotes/roda.sh
cd "$(dirname "$0")"
JAVAC="${JAVA_HOME_CURSO:-C:/Program Files/Java/jdk-25.0.4}/bin/javac.exe"
out=$("$JAVAC" -J-Dstderr.encoding=UTF-8 -d "$(mktemp -d)" banco/Conta.java app/Main.java 2>&1)
echo "$out"
echo "$out" | grep -q "saldo is not public in Conta; cannot be accessed from outside package" && echo "ok: falhou como esperado" || { echo "FALHA: erro diferente"; exit 1; }
