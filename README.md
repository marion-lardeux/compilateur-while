# Compilateur While

## Commandes
    mvn test                 # génère le parser, compile, lance tous les tests
    mvn package              # idem + fabrique le jar exécutable

## Affichage AST
    java -jar target/compilateur-while-1.0-SNAPSHOT-jar-with-dependencies.jar src/test/resources/while/valid/t_while.while             # format text
    java -jar target/compilateur-while-1.0-SNAPSHOT-jar-with-dependencies.jar src/test/resources/while/valid/t_while.while --types     # type de chaque noeud
    java -jar target/compilateur-while-1.0-SNAPSHOT-jar-with-dependencies.jar src/test/resources/while/valid/t_while.while --dot       # format Graphviz

## Affichage AST annoté
    java -jar target/compilateur-while-1.0-SNAPSHOT-jar-with-dependencies.jar src/test/resources/while/valid/t_while.while --annote       # format Graphviz
    
## Organisation
    pom.xml
    src/main/antlr3/fr/TLCproject/parser/grammar_while.g   grammaire (génère grammar_whileLexer / grammar_whileParser)
    src/main/java/fr/TLCproject/Main.java                  point d'entrée
    src/main/java/fr/TLCproject/table_symboles/            table des symboles et visiteur
    src/test/java/                                         tests JUnit
    src/test/resources/while/valid                         programmes valides + .expected (AST attendu)
    src/test/resources/while/non_valid                     programmes qui doivent être rejetés


