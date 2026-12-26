grammar grammar_while;

options {
	output = AST;
	ASTLabelType = CommonTree;
}

tokens {
	PROGRAM; FUNC; PARAMS; RETURNS; BLOCK;
	AFFECT; VARS; EXPRS;
	NOP_CMD; IF_CMD; WHILE_CMD; FOR_CMD; FOREACH_CMD;
	EQ_EXPR; CONS_EXPR; LIST_EXPR; HD_EXPR; TL_EXPR; CALL;
	FNAME;
}

// Package Java du lexer et du parser generes (necessaire pour pouvoir les importer
// depuis les autres packages, par exemple fr.TLCproject.table_symboles)
@header { package fr.TLCproject.parser; }
@lexer::header { package fr.TLCproject.parser; }

// Règles syntaxiques
start 	: function+ EOF -> ^(PROGRAM function+)
;

function	: FUNCTION SYMBOL COLON definition -> ^(FUNC FNAME[$SYMBOL] definition)
;

definition	: READ inputs PERCENT commands PERCENT WRITE outputs -> inputs commands outputs
;

inputs	: (VARIABLE (COMMA VARIABLE)* )? -> ^(PARAMS VARIABLE*)
;

outputs	: VARIABLE (COMMA VARIABLE)* -> ^(RETURNS VARIABLE+)
; 

commands	: command (SEMI command)* -> ^(BLOCK command+)
;

command	: NOP -> NOP_CMD
	| vars ASSIGN exprs -> ^(AFFECT vars exprs)
	| IF e=expression THEN c1=commands (ELSE c2=commands)? FI -> ^(IF_CMD $e $c1 $c2?)
            	| WHILE e=expression DO c=commands OD -> ^(WHILE_CMD $e $c)
            	| FOR e=expression DO c=commands OD -> ^(FOR_CMD $e $c)
	| FOREACH VARIABLE IN e=expression DO c=commands OD -> ^(FOREACH_CMD VARIABLE $e $c)
	;
		
vars	 : VARIABLE (COMMA VARIABLE)*  -> ^(VARS VARIABLE+)
;

exprs	: expression (COMMA expression)* -> ^(EXPRS expression+)
;

expression	: e1=exprBase
	(EQUAL e2=exprBase -> ^(EQ_EXPR $e1 $e2)
	|                                       -> $e1
	)
;

exprBase	: NIL
	| VARIABLE
	| SYMBOL
	| LPAR CONS e+=exprBase* RPAR -> ^(CONS_EXPR $e*)
	| LPAR LIST e+=exprBase* RPAR -> ^(LIST_EXPR $e*)
	| LPAR HD exprBase RPAR -> ^(HD_EXPR exprBase)
	| LPAR TL exprBase RPAR -> ^(TL_EXPR exprBase)
	| LPAR SYMBOL e+=exprBase* RPAR -> ^(CALL FNAME[$SYMBOL] $e*)
;

// Règles lexicales

// Mots-clés
FUNCTION 	: 'function' ;
READ        	: 'read' ;
WRITE	: 'write' ;
NOP        	: 'nop' ;
IF	: 'if' ;
THEN	: 'then' ;
ELSE	: 'else' ;
FI	: 'fi' ;
WHILE	: 'while' ;
DO	: 'do' ;
OD	: 'od' ;
FOR	: 'for' ;
FOREACH	: 'foreach' ;
IN	: 'in' ;
NIL	: 'nil' ;
CONS	: 'cons' ;
LIST	: 'list' ;
HD	: 'hd' ;
TL	: 'tl' ;

// Ponctuation et opérateurs
COLON	: ':' ;
PERCENT	: '%' ;
COMMA	: ',' ;
SEMI	: ';' ;
ASSIGN	: ':=' ;
EQUAL	: '=?' ;
LPAR	: '(' ;
RPAR	: ')' ;

// Identifiants
VARIABLE	: MAJ (MAJ | MIN | DEC)* SUFFIXE? ;
SYMBOL	: MIN (MAJ | MIN | DEC)* SUFFIXE? ;

// Fragments
fragment MAJ	: 'A'..'Z' ;
fragment MIN	: 'a'..'z' ;
fragment DEC	: '0'..'9' ;
fragment SUFFIXE	: '!' | '?' ;

// Eléments ignorés
COMMENT	: '//' ~('\n'|'\r')* ('\r'? '\n')? {$channel=HIDDEN;}
	| '/*' ( options {greedy=false;} : . )* '*/' {$channel=HIDDEN;}
	;

WS  :   ( ' ' | '\t' | '\r' | '\n') {$channel=HIDDEN;};
