# Compilateur While

## Commandes
    mvn test                 # génère le parser, compile, lance tous les tests
    mvn package              # idem + fabrique le jar exécutable
    java -jar target/compilateur-while-1.0-SNAPSHOT-jar-with-dependencies.jar prog.while
    java -jar target/compilateur-while-1.0-SNAPSHOT-jar-with-dependencies.jar prog.while --types
    java -jar target/compilateur-while-1.0-SNAPSHOT-jar-with-dependencies.jar prog.while --dot

## Organisation
    pom.xml
    src/main/antlr3/fr/TLCproject/parser/grammar_while.g   grammaire (génère grammar_whileLexer / grammar_whileParser)
    src/main/java/fr/TLCproject/Main.java                  point d'entrée
    src/main/java/fr/TLCproject/table_symboles/            table des symboles et visiteur
    src/test/java/                                         tests JUnit
    src/test/resources/while/valid                         programmes valides + .expected (AST attendu)
    src/test/resources/while/non_valid                     programmes qui doivent être rejetés


