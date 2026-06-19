# Generated from DEF.g4 by ANTLR 4.13.2
from antlr4 import *
if "." in __name__:
    from .DEFParser import DEFParser
else:
    from DEFParser import DEFParser

# This class defines a complete generic visitor for a parse tree produced by DEFParser.

class DEFVisitor(ParseTreeVisitor):

    # Visit a parse tree produced by DEFParser#defFile.
    def visitDefFile(self, ctx:DEFParser.DefFileContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#statement.
    def visitStatement(self, ctx:DEFParser.StatementContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#skipSection.
    def visitSkipSection(self, ctx:DEFParser.SkipSectionContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#gcellgridStmt.
    def visitGcellgridStmt(self, ctx:DEFParser.GcellgridStmtContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#viasStmt.
    def visitViasStmt(self, ctx:DEFParser.ViasStmtContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#viaLine.
    def visitViaLine(self, ctx:DEFParser.ViaLineContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#specialnetsStmt.
    def visitSpecialnetsStmt(self, ctx:DEFParser.SpecialnetsStmtContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#specialNet.
    def visitSpecialNet(self, ctx:DEFParser.SpecialNetContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#endDesignStmt.
    def visitEndDesignStmt(self, ctx:DEFParser.EndDesignStmtContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#versionStmt.
    def visitVersionStmt(self, ctx:DEFParser.VersionStmtContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#dividerStmt.
    def visitDividerStmt(self, ctx:DEFParser.DividerStmtContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#busbitcharsStmt.
    def visitBusbitcharsStmt(self, ctx:DEFParser.BusbitcharsStmtContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#designStmt.
    def visitDesignStmt(self, ctx:DEFParser.DesignStmtContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#unitsStmt.
    def visitUnitsStmt(self, ctx:DEFParser.UnitsStmtContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#dieareaStmt.
    def visitDieareaStmt(self, ctx:DEFParser.DieareaStmtContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#componentsStmt.
    def visitComponentsStmt(self, ctx:DEFParser.ComponentsStmtContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#component.
    def visitComponent(self, ctx:DEFParser.ComponentContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#componentProperty.
    def visitComponentProperty(self, ctx:DEFParser.ComponentPropertyContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#coord.
    def visitCoord(self, ctx:DEFParser.CoordContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#point.
    def visitPoint(self, ctx:DEFParser.PointContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#rowsStmt.
    def visitRowsStmt(self, ctx:DEFParser.RowsStmtContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#row.
    def visitRow(self, ctx:DEFParser.RowContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#tracksStmt.
    def visitTracksStmt(self, ctx:DEFParser.TracksStmtContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#track.
    def visitTrack(self, ctx:DEFParser.TrackContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#pinsStmt.
    def visitPinsStmt(self, ctx:DEFParser.PinsStmtContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#pin.
    def visitPin(self, ctx:DEFParser.PinContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#useType.
    def visitUseType(self, ctx:DEFParser.UseTypeContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#netsStmt.
    def visitNetsStmt(self, ctx:DEFParser.NetsStmtContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#net.
    def visitNet(self, ctx:DEFParser.NetContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#netRoute.
    def visitNetRoute(self, ctx:DEFParser.NetRouteContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#netUse.
    def visitNetUse(self, ctx:DEFParser.NetUseContext):
        return self.visitChildren(ctx)


    # Visit a parse tree produced by DEFParser#connection.
    def visitConnection(self, ctx:DEFParser.ConnectionContext):
        return self.visitChildren(ctx)



del DEFParser