
from generated.grammar.DEFVisitor import DEFVisitor


class DefVisitorImpl(DEFVisitor):
    

    def __init__(self):
        

        self.version = None
        self.design = None
        self.units = None

        self.pins = []
        self.rows = []
        self.tracks = []
        self.components = []
        self.nets = []
        self.special_nets=[]

    # ----------------------------------
    # VERSION
    # ----------------------------------
    
    def visitVersionStmt(self, ctx):
        

        self.version = ctx.NUMBER().getText()

        return self.visitChildren(ctx)

    # ----------------------------------
    # DESIGN
    # ----------------------------------
    
    #def visitChildren(self, node):
     #print("VISITING:", type(node).__name__)
     #return super().visitChildren(node)
    

    def visitDesignStmt(self, ctx):

        self.design = ctx.ID().getText()

        return self.visitChildren(ctx)

    # ----------------------------------
    # UNITS
    # ----------------------------------

    def visitUnitsStmt(self, ctx):

        self.units = int(ctx.NUMBER().getText())

        return self.visitChildren(ctx)

    # ----------------------------------
    # COMPONENT
    # ----------------------------------
   
    def visitPin(self, ctx):
        

        ids = ctx.ID()
        nums = ctx.NUMBER()

        pin = {
         "name": ids[0].getText(),
         "net": ids[1].getText(),
         "direction": ids[2].getText(),
         "layer": ids[3].getText(),
         "orient": ids[4].getText(),

         "xl": float(nums[0].getText()),
         "yl": float(nums[1].getText()),
         "xh": float(nums[2].getText()),
         "yh": float(nums[3].getText()),

         "x": float(nums[4].getText()),
         "y": float(nums[5].getText()),
        }

        self.pins.append(pin)

        return None
    
    def visitRow(self, ctx):

        row_name = ctx.ID(0).getText()
        site_name = ctx.ID(1).getText()
        orient = ctx.ID(2).getText()

        x = int(ctx.NUMBER(0).getText())

        y = int(ctx.NUMBER(1).getText())

        num_x = int(ctx.NUMBER(2).getText())

        num_y = int(ctx.NUMBER(3).getText())

        step_x = int(ctx.NUMBER(4).getText())

        step_y = int(ctx.NUMBER(5).getText())

        self.rows.append({

            "name": row_name,
            "site": site_name,
            "orient": orient,

            "x": x,

            "y": y,

            "num_x": num_x,

            "num_y": num_y,

            "step_x": step_x,

            "step_y": step_y

        })

        return self.visitChildren(ctx)
   
    def visitTrack(self, ctx):

        direction = ctx.ID(0).getText()

        layer = ctx.ID(1).getText()

        start = int(ctx.NUMBER(0).getText())

        count = int(ctx.NUMBER(1).getText())

        step = int(ctx.NUMBER(2).getText())

        self.tracks.append({

            "direction": direction,

            

            "start": start,

            "count": count,

            "step": step,
            "layer": layer

        })

        return self.visitChildren(ctx)
     
    

    def visitSpecialNet(self, ctx):
     self.special_nets.append({
         "name": ctx.ID().getText()
      })
     return self.visitChildren(ctx) 
     
  


    def visitComponent(self, ctx):
        ids = ctx.ID()

        
        self.components.append({
           "instance": ids[0].getText(),
           "cell": ids[1].getText()
        })

        return self.visitChildren(ctx)
    
    def visitComponentsStmt(self, ctx):
     
     
     return self.visitChildren(ctx)
           
    def visitNetsStmt(self, ctx):
     
     return self.visitChildren(ctx)
    # ----------------------------------
    # NET
    # ----------------------------------

    def visitNet(self, ctx):
     

     net_name = ctx.ID().getText()

     connections = []

     for conn in ctx.connection():

        ids = conn.ID()

        inst = ids[0].getText()

        pin = ids[1].getText()

        connections.append(
            (inst, pin)
        )

     self.nets.append({

        "name": net_name,

        "connections": connections

    })

     return self.visitChildren(ctx)