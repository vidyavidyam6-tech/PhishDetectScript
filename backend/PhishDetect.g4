grammar PhishDetect;

program : ruleDefinition* EOF ;

ruleDefinition
    : RULE ID LBRACE
      WHEN condition
      THEN FLAG STRING SEMI
      RBRACE
    ;

condition : predicate (logicOp predicate)* ;

predicate : field operator STRING ;

field
    : SENDER
    | SUBJECT
    | BODY
    | LINK
    | ATTACHMENT
    ;

operator : CONTAINS | EQUALS | ENDSWITH ;

logicOp : AND | OR ;

RULE : 'rule';
WHEN : 'when';
THEN : 'then';
FLAG : 'flag';

SENDER : 'sender';
SUBJECT : 'subject';
BODY : 'body';
LINK : 'link';
ATTACHMENT : 'attachment';

CONTAINS : 'contains';
EQUALS : 'equals';
ENDSWITH : 'endswith';

AND : 'and';
OR : 'or';

LBRACE : '{';
RBRACE : '}';
SEMI : ';';

STRING : '"' (~["\\] | '\\' .)* '"';
ID : [a-zA-Z_] [a-zA-Z_0-9]*;

WS : [ \t\r\n]+ -> skip;
