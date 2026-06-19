# Generated from DEF.g4 by ANTLR 4.13.2
from antlr4 import *
if "." in __name__:
    from .DEFParser import DEFParser
else:
    from DEFParser import DEFParser

# This class defines a complete listener for a parse tree produced by DEFParser.
class DEFListener(ParseTreeListener):

    # Enter a parse tree produced by DEFParser#defFile.
    def enterDefFile(self, ctx:DEFParser.DefFileContext):
        pass

    # Exit a parse tree produced by DEFParser#defFile.
    def exitDefFile(self, ctx:DEFParser.DefFileContext):
        pass


    # Enter a parse tree produced by DEFParser#statement.
    def enterStatement(self, ctx:DEFParser.StatementContext):
        pass

    # Exit a parse tree produced by DEFParser#statement.
    def exitStatement(self, ctx:DEFParser.StatementContext):
        pass


    # Enter a parse tree produced by DEFParser#skipSection.
    def enterSkipSection(self, ctx:DEFParser.SkipSectionContext):
        pass

    # Exit a parse tree produced by DEFParser#skipSection.
    def exitSkipSection(self, ctx:DEFParser.SkipSectionContext):
        pass


    # Enter a parse tree produced by DEFParser#gcellgridStmt.
    def enterGcellgridStmt(self, ctx:DEFParser.GcellgridStmtContext):
        pass

    # Exit a parse tree produced by DEFParser#gcellgridStmt.
    def exitGcellgridStmt(self, ctx:DEFParser.GcellgridStmtContext):
        pass


    # Enter a parse tree produced by DEFParser#viasStmt.
    def enterViasStmt(self, ctx:DEFParser.ViasStmtContext):
        pass

    # Exit a parse tree produced by DEFParser#viasStmt.
    def exitViasStmt(self, ctx:DEFParser.ViasStmtContext):
        pass


    # Enter a parse tree produced by DEFParser#viaLine.
    def enterViaLine(self, ctx:DEFParser.ViaLineContext):
        pass

    # Exit a parse tree produced by DEFParser#viaLine.
    def exitViaLine(self, ctx:DEFParser.ViaLineContext):
        pass


    # Enter a parse tree produced by DEFParser#specialnetsStmt.
    def enterSpecialnetsStmt(self, ctx:DEFParser.SpecialnetsStmtContext):
        pass

    # Exit a parse tree produced by DEFParser#specialnetsStmt.
    def exitSpecialnetsStmt(self, ctx:DEFParser.SpecialnetsStmtContext):
        pass


    # Enter a parse tree produced by DEFParser#specialNet.
    def enterSpecialNet(self, ctx:DEFParser.SpecialNetContext):
        pass

    # Exit a parse tree produced by DEFParser#specialNet.
    def exitSpecialNet(self, ctx:DEFParser.SpecialNetContext):
        pass


    # Enter a parse tree produced by DEFParser#endDesignStmt.
    def enterEndDesignStmt(self, ctx:DEFParser.EndDesignStmtContext):
        pass

    # Exit a parse tree produced by DEFParser#endDesignStmt.
    def exitEndDesignStmt(self, ctx:DEFParser.EndDesignStmtContext):
        pass


    # Enter a parse tree produced by DEFParser#versionStmt.
    def enterVersionStmt(self, ctx:DEFParser.VersionStmtContext):
        pass

    # Exit a parse tree produced by DEFParser#versionStmt.
    def exitVersionStmt(self, ctx:DEFParser.VersionStmtContext):
        pass


    # Enter a parse tree produced by DEFParser#dividerStmt.
    def enterDividerStmt(self, ctx:DEFParser.DividerStmtContext):
        pass

    # Exit a parse tree produced by DEFParser#dividerStmt.
    def exitDividerStmt(self, ctx:DEFParser.DividerStmtContext):
        pass


    # Enter a parse tree produced by DEFParser#busbitcharsStmt.
    def enterBusbitcharsStmt(self, ctx:DEFParser.BusbitcharsStmtContext):
        pass

    # Exit a parse tree produced by DEFParser#busbitcharsStmt.
    def exitBusbitcharsStmt(self, ctx:DEFParser.BusbitcharsStmtContext):
        pass


    # Enter a parse tree produced by DEFParser#designStmt.
    def enterDesignStmt(self, ctx:DEFParser.DesignStmtContext):
        pass

    # Exit a parse tree produced by DEFParser#designStmt.
    def exitDesignStmt(self, ctx:DEFParser.DesignStmtContext):
        pass


    # Enter a parse tree produced by DEFParser#unitsStmt.
    def enterUnitsStmt(self, ctx:DEFParser.UnitsStmtContext):
        pass

    # Exit a parse tree produced by DEFParser#unitsStmt.
    def exitUnitsStmt(self, ctx:DEFParser.UnitsStmtContext):
        pass


    # Enter a parse tree produced by DEFParser#dieareaStmt.
    def enterDieareaStmt(self, ctx:DEFParser.DieareaStmtContext):
        pass

    # Exit a parse tree produced by DEFParser#dieareaStmt.
    def exitDieareaStmt(self, ctx:DEFParser.DieareaStmtContext):
        pass


    # Enter a parse tree produced by DEFParser#componentsStmt.
    def enterComponentsStmt(self, ctx:DEFParser.ComponentsStmtContext):
        pass

    # Exit a parse tree produced by DEFParser#componentsStmt.
    def exitComponentsStmt(self, ctx:DEFParser.ComponentsStmtContext):
        pass


    # Enter a parse tree produced by DEFParser#component.
    def enterComponent(self, ctx:DEFParser.ComponentContext):
        pass

    # Exit a parse tree produced by DEFParser#component.
    def exitComponent(self, ctx:DEFParser.ComponentContext):
        pass


    # Enter a parse tree produced by DEFParser#componentProperty.
    def enterComponentProperty(self, ctx:DEFParser.ComponentPropertyContext):
        pass

    # Exit a parse tree produced by DEFParser#componentProperty.
    def exitComponentProperty(self, ctx:DEFParser.ComponentPropertyContext):
        pass


    # Enter a parse tree produced by DEFParser#coord.
    def enterCoord(self, ctx:DEFParser.CoordContext):
        pass

    # Exit a parse tree produced by DEFParser#coord.
    def exitCoord(self, ctx:DEFParser.CoordContext):
        pass


    # Enter a parse tree produced by DEFParser#point.
    def enterPoint(self, ctx:DEFParser.PointContext):
        pass

    # Exit a parse tree produced by DEFParser#point.
    def exitPoint(self, ctx:DEFParser.PointContext):
        pass


    # Enter a parse tree produced by DEFParser#rowsStmt.
    def enterRowsStmt(self, ctx:DEFParser.RowsStmtContext):
        pass

    # Exit a parse tree produced by DEFParser#rowsStmt.
    def exitRowsStmt(self, ctx:DEFParser.RowsStmtContext):
        pass


    # Enter a parse tree produced by DEFParser#row.
    def enterRow(self, ctx:DEFParser.RowContext):
        pass

    # Exit a parse tree produced by DEFParser#row.
    def exitRow(self, ctx:DEFParser.RowContext):
        pass


    # Enter a parse tree produced by DEFParser#tracksStmt.
    def enterTracksStmt(self, ctx:DEFParser.TracksStmtContext):
        pass

    # Exit a parse tree produced by DEFParser#tracksStmt.
    def exitTracksStmt(self, ctx:DEFParser.TracksStmtContext):
        pass


    # Enter a parse tree produced by DEFParser#track.
    def enterTrack(self, ctx:DEFParser.TrackContext):
        pass

    # Exit a parse tree produced by DEFParser#track.
    def exitTrack(self, ctx:DEFParser.TrackContext):
        pass


    # Enter a parse tree produced by DEFParser#pinsStmt.
    def enterPinsStmt(self, ctx:DEFParser.PinsStmtContext):
        pass

    # Exit a parse tree produced by DEFParser#pinsStmt.
    def exitPinsStmt(self, ctx:DEFParser.PinsStmtContext):
        pass


    # Enter a parse tree produced by DEFParser#pin.
    def enterPin(self, ctx:DEFParser.PinContext):
        pass

    # Exit a parse tree produced by DEFParser#pin.
    def exitPin(self, ctx:DEFParser.PinContext):
        pass


    # Enter a parse tree produced by DEFParser#useType.
    def enterUseType(self, ctx:DEFParser.UseTypeContext):
        pass

    # Exit a parse tree produced by DEFParser#useType.
    def exitUseType(self, ctx:DEFParser.UseTypeContext):
        pass


    # Enter a parse tree produced by DEFParser#netsStmt.
    def enterNetsStmt(self, ctx:DEFParser.NetsStmtContext):
        pass

    # Exit a parse tree produced by DEFParser#netsStmt.
    def exitNetsStmt(self, ctx:DEFParser.NetsStmtContext):
        pass


    # Enter a parse tree produced by DEFParser#net.
    def enterNet(self, ctx:DEFParser.NetContext):
        pass

    # Exit a parse tree produced by DEFParser#net.
    def exitNet(self, ctx:DEFParser.NetContext):
        pass


    # Enter a parse tree produced by DEFParser#netRoute.
    def enterNetRoute(self, ctx:DEFParser.NetRouteContext):
        pass

    # Exit a parse tree produced by DEFParser#netRoute.
    def exitNetRoute(self, ctx:DEFParser.NetRouteContext):
        pass


    # Enter a parse tree produced by DEFParser#netUse.
    def enterNetUse(self, ctx:DEFParser.NetUseContext):
        pass

    # Exit a parse tree produced by DEFParser#netUse.
    def exitNetUse(self, ctx:DEFParser.NetUseContext):
        pass


    # Enter a parse tree produced by DEFParser#connection.
    def enterConnection(self, ctx:DEFParser.ConnectionContext):
        pass

    # Exit a parse tree produced by DEFParser#connection.
    def exitConnection(self, ctx:DEFParser.ConnectionContext):
        pass



del DEFParser