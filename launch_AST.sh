#!/bin/bash
cd "$(dirname "$0")"
export PATH="$PWD/zulu7.56.0.11-ca-jdk7.0.352-linux_x64/bin:$PATH"
JAR=antlrworks-1.5.2-complete.jar

case "$1" in
  gui)
    java -jar $JAR
    ;;
  build)
    rm -rf output && mkdir output
    java -cp $JAR org.antlr.Tool -o output grammar_while.g || exit 1
    javac -nowarn -cp .:$JAR:output -d output output/*.java *.java || exit 1
    echo "Build OK"
    ;;
  run)
    # ./launch_AST.sh run fichier.while [--dot]
    java -cp output:$JAR Main "$2" ${3:+"$3"}
    ;;
  test)
    # Compare l'AST de chaque test/valid/*.while avec son .expected,
    # puis verifie que chaque test/non_valid/*.while est rejete.
    pass=0; fail=0
    for w in test/valid/*.while; do
      exp="${w%.while}.expected"
      [ -f "$exp" ] || { echo "SANS .expected : $w"; fail=$((fail+1)); continue; }
      out=$(java -cp output:$JAR Main "$w" 2>&1)
      if [ "$out" = "$(cat "$exp")" ]; then pass=$((pass+1))
      else fail=$((fail+1)); echo "ECHEC  $w"; echo "  attendu: $(cat "$exp")"; echo "  obtenu : $out"; fi
    done
    for w in test/non_valid/*.while; do
      if java -cp output:$JAR Main "$w" >/dev/null 2>&1; then
        echo "ACCEPTE A TORT : $w"; fail=$((fail+1)); else pass=$((pass+1)); fi
    done
    echo "Resultat : $pass OK, $fail echec(s)"
    [ $fail -eq 0 ]
    ;;
  *)
    echo "Usage: ./launch_AST.sh gui | build | run fichier.while [--dot] | test"
    ;;
esac
