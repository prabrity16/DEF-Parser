grammar DEF;

/* =====================================================
   TOP LEVEL
   ===================================================== */

defFile
    : statement* EOF
    ;

statement
    : versionStmt
    |dividerStmt
    |busbitcharsStmt
    | designStmt
    | unitsStmt
    | dieareaStmt
    |pinsStmt
    |rowsStmt
    |tracksStmt
    | componentsStmt
    | netsStmt
    | endDesignStmt
    | skipSection
    ;


skipSection
    : gcellgridStmt
    | viasStmt
    |specialnetsStmt
    ;

gcellgridStmt
    : GCELLGRID (~SEMI)* SEMI
    ;

viasStmt
    : VIAS NUMBER SEMI
      viaLine*
      END VIAS
    ;

viaLine
    : MINUS  (~SEMI)* SEMI
    ;


specialnetsStmt
    : SPECIALNETS NUMBER SEMI
      specialNet*
      END SPECIALNETS
    ;

specialNet
    : MINUS ID
      (~SEMI)*
      SEMI
    ;    
/* =====================================================
   HEADER
   ===================================================== */
endDesignStmt
    : END DESIGN
    ;

versionStmt
    : VERSION NUMBER SEMI
    ;

dividerStmt
    : DIVIDERCHAR STRING SEMI
    ;

busbitcharsStmt
    : BUSBITCHARS STRING SEMI
    ;

designStmt
    : DESIGN ID SEMI
    ;

unitsStmt
    : UNITS DISTANCE MICRONS NUMBER SEMI
    ;

dieareaStmt
    : DIEAREA
      LPAREN NUMBER NUMBER RPAREN
      LPAREN NUMBER NUMBER RPAREN
      SEMI
    ;

/* =====================================================
   COMPONENTS
   ===================================================== */

componentsStmt
    : COMPONENTS NUMBER SEMI
      component*
      END COMPONENTS
    ;

component
    : MINUS ID ID
      componentProperty*
      SEMI
    ;

componentProperty
    : PLUS SOURCE ID
    | PLUS SOURCE DIST
    | PLUS PLACED LPAREN NUMBER NUMBER RPAREN ID
    | PLUS FIXED LPAREN NUMBER NUMBER RPAREN ID
    ;


coord
    : NUMBER
    | STAR
    ;

point
    : LPAREN coord coord RPAREN
    ;
/* =====================================================
   ROWS
   ===================================================== */

rowsStmt
    : row+
    ;
row
    : ROW
      ID
      ID
      NUMBER
      NUMBER
      ID
      DO
      NUMBER
      BY
      NUMBER
      STEP
      NUMBER
      NUMBER
      SEMI
    ;



/* =====================================================
   TRACKS
   ===================================================== */

tracksStmt
    : track+
    ;

track
    : TRACKS
      ID
      NUMBER
      DO
      NUMBER
      STEP
      NUMBER
      LAYER
      ID
      SEMI
    ;

/* =====================================================
   PINS
   ===================================================== */

pinsStmt
    : PINS NUMBER SEMI
      pin*
      END PINS
    ;

pin
    : MINUS ID
      PLUS NET ID
      PLUS DIRECTION ID
      PLUS USE useType
      (PLUS PORT)?
      PLUS LAYER ID
      LPAREN NUMBER NUMBER RPAREN
      LPAREN NUMBER NUMBER RPAREN
      PLUS PLACED
      LPAREN NUMBER NUMBER RPAREN
      ID
      SEMI
    ;    


useType
    : SIGNAL
    | POWER
    | GROUND
    | CLOCK
    ;
/* =====================================================
   NETS
   ===================================================== */

netsStmt
    : NETS NUMBER SEMI
      net*
      END NETS
    ;

net
    : MINUS ID connection+
      (PLUS USE netUse)?
      netRoute*
      SEMI
    ;

netRoute
    : PLUS ROUTED (~SEMI)*
    | NEW (~SEMI)*
    ;

netUse
    : SIGNAL
    | POWER
    | GROUND
    | CLOCK
    ;
connection
    : LPAREN ID ID RPAREN
    ;

/* =====================================================
   TOKENS
   ===================================================== */

VERSION    : 'VERSION';
DESIGN     : 'DESIGN';
UNITS      : 'UNITS';
DISTANCE   : 'DISTANCE';
MICRONS    : 'MICRONS';
DIEAREA    : 'DIEAREA';

DIVIDERCHAR : 'DIVIDERCHAR';
BUSBITCHARS : 'BUSBITCHARS';

COMPONENTS : 'COMPONENTS';
NETS       : 'NETS';
PINS       : 'PINS';
NET        : 'NET';
DIRECTION  : 'DIRECTION';
ROWS       : 'ROWS';
ROW        : 'ROW';
BY         : 'BY';
DO         : 'DO';  
STEP       : 'STEP';
TRACKS     : 'TRACKS';
LAYER      : 'LAYER';
USE        : 'USE';
PORT       : 'PORT';
SIGNAL     : 'SIGNAL';
POWER      : 'POWER';
GROUND     : 'GROUND';
CLOCK      : 'CLOCK';
SOURCE     : 'SOURCE';
STAR       : '*';
DIST       : 'DIST';
FIXED      : 'FIXED';
ROUTED     : 'ROUTED';
NEW        : 'NEW';

GCELLGRID : 'GCELLGRID';
VIAS : 'VIAS';
SPECIALNETS : 'SPECIALNETS';

PLACED     : 'PLACED';
END        : 'END';

PLUS       : '+';
MINUS      : '-';

LPAREN     : '(';
RPAREN     : ')';

SEMI       : ';';

/* =====================================================
   IDENTIFIERS
   ===================================================== */

ID
    : [a-zA-Z_]
      [a-zA-Z0-9_./[\]\\$:-]*
    ;

/* =====================================================
   NUMBERS
   ===================================================== */

NUMBER
    : '-'?[0-9]+ ('.' [0-9]+)?
    ;

/* =====================================================
   WHITESPACE
   ===================================================== */

STRING
    : '"' .*? '"'
    ;


COMMENT
    : '#' ~[\r\n]* -> skip
    ;
WS
    : [ \t\r\n]+ -> skip
    ;