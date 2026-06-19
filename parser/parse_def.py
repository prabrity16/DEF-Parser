from antlr4 import *

from generated.grammar.DEFLexer import DEFLexer
from generated.grammar.DEFParser import DEFParser

from parser.visitor import DefVisitorImpl
import json
import os


def parse_def(file_name):

    input_stream = FileStream(file_name)

    lexer = DEFLexer(input_stream)

    token_stream = CommonTokenStream(lexer)
   
    token_stream.fill()

    

    parser = DEFParser(token_stream)

    tree = parser.defFile()
    
    
    tree_str = tree.toStringTree(recog=parser)

    
    
    
    visitor = DefVisitorImpl()

    visitor.visit(tree)

    data = {
    "version": visitor.version,
    "design": visitor.design,
    "units": visitor.units,
    "pins": visitor.pins,
    "rows": visitor.rows,
    "tracks": visitor.tracks,
    "components": visitor.components,
    "nets": visitor.nets
}

    os.makedirs("output", exist_ok=True)

    with open("output/def.json", "w") as f:
      json.dump(data, f, indent=4)

    print("Saved: output/def.json")

    return visitor