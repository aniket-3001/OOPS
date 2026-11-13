#!/bin/zsh
# usage: ./demo.sh   (needs javac/java)
set -e
t=$(mktemp -d); trap 'rm -rf "$t"' EXIT
for mode in "default serialVersionUID (computed by the JVM)" "fixed serialVersionUID = 1L"; do
  echo "== $mode"
  for v in v1 v2; do mkdir -p $t/$v; cp $v/Person.java $t/$v/; cp Write.java Read.java $t/$v/
    if [[ "$mode" == fixed* ]]; then sed -i.bak 's/{ String name/{ static final long serialVersionUID = 1L; String name/' $t/$v/Person.java; fi
    javac -d $t/$v $t/$v/*.java; done
  (cd $t && java -cp v1 Write && java -cp v2 Read)
done
