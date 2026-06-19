// Generated from f:/PC/verilog/verilog parser/DEF_AI/grammar/DEF.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class DEFParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		VERSION=1, DESIGN=2, UNITS=3, DISTANCE=4, MICRONS=5, DIEAREA=6, DIVIDERCHAR=7, 
		BUSBITCHARS=8, COMPONENTS=9, NETS=10, PINS=11, NET=12, DIRECTION=13, ROWS=14, 
		ROW=15, BY=16, DO=17, STEP=18, TRACKS=19, LAYER=20, USE=21, PORT=22, SIGNAL=23, 
		POWER=24, GROUND=25, CLOCK=26, SOURCE=27, STAR=28, DIST=29, FIXED=30, 
		ROUTED=31, NEW=32, GCELLGRID=33, VIAS=34, SPECIALNETS=35, PLACED=36, END=37, 
		PLUS=38, MINUS=39, LPAREN=40, RPAREN=41, SEMI=42, ID=43, NUMBER=44, STRING=45, 
		COMMENT=46, WS=47;
	public static final int
		RULE_defFile = 0, RULE_statement = 1, RULE_skipSection = 2, RULE_gcellgridStmt = 3, 
		RULE_viasStmt = 4, RULE_viaLine = 5, RULE_specialnetsStmt = 6, RULE_specialNet = 7, 
		RULE_endDesignStmt = 8, RULE_versionStmt = 9, RULE_dividerStmt = 10, RULE_busbitcharsStmt = 11, 
		RULE_designStmt = 12, RULE_unitsStmt = 13, RULE_dieareaStmt = 14, RULE_componentsStmt = 15, 
		RULE_component = 16, RULE_componentProperty = 17, RULE_coord = 18, RULE_point = 19, 
		RULE_rowsStmt = 20, RULE_row = 21, RULE_tracksStmt = 22, RULE_track = 23, 
		RULE_pinsStmt = 24, RULE_pin = 25, RULE_useType = 26, RULE_netsStmt = 27, 
		RULE_net = 28, RULE_netRoute = 29, RULE_netUse = 30, RULE_connection = 31;
	private static String[] makeRuleNames() {
		return new String[] {
			"defFile", "statement", "skipSection", "gcellgridStmt", "viasStmt", "viaLine", 
			"specialnetsStmt", "specialNet", "endDesignStmt", "versionStmt", "dividerStmt", 
			"busbitcharsStmt", "designStmt", "unitsStmt", "dieareaStmt", "componentsStmt", 
			"component", "componentProperty", "coord", "point", "rowsStmt", "row", 
			"tracksStmt", "track", "pinsStmt", "pin", "useType", "netsStmt", "net", 
			"netRoute", "netUse", "connection"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'VERSION'", "'DESIGN'", "'UNITS'", "'DISTANCE'", "'MICRONS'", 
			"'DIEAREA'", "'DIVIDERCHAR'", "'BUSBITCHARS'", "'COMPONENTS'", "'NETS'", 
			"'PINS'", "'NET'", "'DIRECTION'", "'ROWS'", "'ROW'", "'BY'", "'DO'", 
			"'STEP'", "'TRACKS'", "'LAYER'", "'USE'", "'PORT'", "'SIGNAL'", "'POWER'", 
			"'GROUND'", "'CLOCK'", "'SOURCE'", "'*'", "'DIST'", "'FIXED'", "'ROUTED'", 
			"'NEW'", "'GCELLGRID'", "'VIAS'", "'SPECIALNETS'", "'PLACED'", "'END'", 
			"'+'", "'-'", "'('", "')'", "';'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "VERSION", "DESIGN", "UNITS", "DISTANCE", "MICRONS", "DIEAREA", 
			"DIVIDERCHAR", "BUSBITCHARS", "COMPONENTS", "NETS", "PINS", "NET", "DIRECTION", 
			"ROWS", "ROW", "BY", "DO", "STEP", "TRACKS", "LAYER", "USE", "PORT", 
			"SIGNAL", "POWER", "GROUND", "CLOCK", "SOURCE", "STAR", "DIST", "FIXED", 
			"ROUTED", "NEW", "GCELLGRID", "VIAS", "SPECIALNETS", "PLACED", "END", 
			"PLUS", "MINUS", "LPAREN", "RPAREN", "SEMI", "ID", "NUMBER", "STRING", 
			"COMMENT", "WS"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "DEF.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public DEFParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DefFileContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(DEFParser.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public DefFileContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_defFile; }
	}

	public final DefFileContext defFile() throws RecognitionException {
		DefFileContext _localctx = new DefFileContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_defFile);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(67);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 197569056718L) != 0)) {
				{
				{
				setState(64);
				statement();
				}
				}
				setState(69);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(70);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public VersionStmtContext versionStmt() {
			return getRuleContext(VersionStmtContext.class,0);
		}
		public DividerStmtContext dividerStmt() {
			return getRuleContext(DividerStmtContext.class,0);
		}
		public BusbitcharsStmtContext busbitcharsStmt() {
			return getRuleContext(BusbitcharsStmtContext.class,0);
		}
		public DesignStmtContext designStmt() {
			return getRuleContext(DesignStmtContext.class,0);
		}
		public UnitsStmtContext unitsStmt() {
			return getRuleContext(UnitsStmtContext.class,0);
		}
		public DieareaStmtContext dieareaStmt() {
			return getRuleContext(DieareaStmtContext.class,0);
		}
		public PinsStmtContext pinsStmt() {
			return getRuleContext(PinsStmtContext.class,0);
		}
		public RowsStmtContext rowsStmt() {
			return getRuleContext(RowsStmtContext.class,0);
		}
		public TracksStmtContext tracksStmt() {
			return getRuleContext(TracksStmtContext.class,0);
		}
		public ComponentsStmtContext componentsStmt() {
			return getRuleContext(ComponentsStmtContext.class,0);
		}
		public NetsStmtContext netsStmt() {
			return getRuleContext(NetsStmtContext.class,0);
		}
		public EndDesignStmtContext endDesignStmt() {
			return getRuleContext(EndDesignStmtContext.class,0);
		}
		public SkipSectionContext skipSection() {
			return getRuleContext(SkipSectionContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		try {
			setState(85);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case VERSION:
				enterOuterAlt(_localctx, 1);
				{
				setState(72);
				versionStmt();
				}
				break;
			case DIVIDERCHAR:
				enterOuterAlt(_localctx, 2);
				{
				setState(73);
				dividerStmt();
				}
				break;
			case BUSBITCHARS:
				enterOuterAlt(_localctx, 3);
				{
				setState(74);
				busbitcharsStmt();
				}
				break;
			case DESIGN:
				enterOuterAlt(_localctx, 4);
				{
				setState(75);
				designStmt();
				}
				break;
			case UNITS:
				enterOuterAlt(_localctx, 5);
				{
				setState(76);
				unitsStmt();
				}
				break;
			case DIEAREA:
				enterOuterAlt(_localctx, 6);
				{
				setState(77);
				dieareaStmt();
				}
				break;
			case PINS:
				enterOuterAlt(_localctx, 7);
				{
				setState(78);
				pinsStmt();
				}
				break;
			case ROW:
				enterOuterAlt(_localctx, 8);
				{
				setState(79);
				rowsStmt();
				}
				break;
			case TRACKS:
				enterOuterAlt(_localctx, 9);
				{
				setState(80);
				tracksStmt();
				}
				break;
			case COMPONENTS:
				enterOuterAlt(_localctx, 10);
				{
				setState(81);
				componentsStmt();
				}
				break;
			case NETS:
				enterOuterAlt(_localctx, 11);
				{
				setState(82);
				netsStmt();
				}
				break;
			case END:
				enterOuterAlt(_localctx, 12);
				{
				setState(83);
				endDesignStmt();
				}
				break;
			case GCELLGRID:
			case VIAS:
			case SPECIALNETS:
				enterOuterAlt(_localctx, 13);
				{
				setState(84);
				skipSection();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SkipSectionContext extends ParserRuleContext {
		public GcellgridStmtContext gcellgridStmt() {
			return getRuleContext(GcellgridStmtContext.class,0);
		}
		public ViasStmtContext viasStmt() {
			return getRuleContext(ViasStmtContext.class,0);
		}
		public SpecialnetsStmtContext specialnetsStmt() {
			return getRuleContext(SpecialnetsStmtContext.class,0);
		}
		public SkipSectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_skipSection; }
	}

	public final SkipSectionContext skipSection() throws RecognitionException {
		SkipSectionContext _localctx = new SkipSectionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_skipSection);
		try {
			setState(90);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case GCELLGRID:
				enterOuterAlt(_localctx, 1);
				{
				setState(87);
				gcellgridStmt();
				}
				break;
			case VIAS:
				enterOuterAlt(_localctx, 2);
				{
				setState(88);
				viasStmt();
				}
				break;
			case SPECIALNETS:
				enterOuterAlt(_localctx, 3);
				{
				setState(89);
				specialnetsStmt();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class GcellgridStmtContext extends ParserRuleContext {
		public TerminalNode GCELLGRID() { return getToken(DEFParser.GCELLGRID, 0); }
		public List<TerminalNode> SEMI() { return getTokens(DEFParser.SEMI); }
		public TerminalNode SEMI(int i) {
			return getToken(DEFParser.SEMI, i);
		}
		public GcellgridStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_gcellgridStmt; }
	}

	public final GcellgridStmtContext gcellgridStmt() throws RecognitionException {
		GcellgridStmtContext _localctx = new GcellgridStmtContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_gcellgridStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(92);
			match(GCELLGRID);
			setState(96);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 277076930199550L) != 0)) {
				{
				{
				setState(93);
				_la = _input.LA(1);
				if ( _la <= 0 || (_la==SEMI) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(98);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(99);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ViasStmtContext extends ParserRuleContext {
		public List<TerminalNode> VIAS() { return getTokens(DEFParser.VIAS); }
		public TerminalNode VIAS(int i) {
			return getToken(DEFParser.VIAS, i);
		}
		public TerminalNode NUMBER() { return getToken(DEFParser.NUMBER, 0); }
		public TerminalNode SEMI() { return getToken(DEFParser.SEMI, 0); }
		public TerminalNode END() { return getToken(DEFParser.END, 0); }
		public List<ViaLineContext> viaLine() {
			return getRuleContexts(ViaLineContext.class);
		}
		public ViaLineContext viaLine(int i) {
			return getRuleContext(ViaLineContext.class,i);
		}
		public ViasStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_viasStmt; }
	}

	public final ViasStmtContext viasStmt() throws RecognitionException {
		ViasStmtContext _localctx = new ViasStmtContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_viasStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(101);
			match(VIAS);
			setState(102);
			match(NUMBER);
			setState(103);
			match(SEMI);
			setState(107);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==MINUS) {
				{
				{
				setState(104);
				viaLine();
				}
				}
				setState(109);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(110);
			match(END);
			setState(111);
			match(VIAS);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ViaLineContext extends ParserRuleContext {
		public TerminalNode MINUS() { return getToken(DEFParser.MINUS, 0); }
		public List<TerminalNode> SEMI() { return getTokens(DEFParser.SEMI); }
		public TerminalNode SEMI(int i) {
			return getToken(DEFParser.SEMI, i);
		}
		public ViaLineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_viaLine; }
	}

	public final ViaLineContext viaLine() throws RecognitionException {
		ViaLineContext _localctx = new ViaLineContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_viaLine);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(113);
			match(MINUS);
			setState(117);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 277076930199550L) != 0)) {
				{
				{
				setState(114);
				_la = _input.LA(1);
				if ( _la <= 0 || (_la==SEMI) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(119);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(120);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SpecialnetsStmtContext extends ParserRuleContext {
		public List<TerminalNode> SPECIALNETS() { return getTokens(DEFParser.SPECIALNETS); }
		public TerminalNode SPECIALNETS(int i) {
			return getToken(DEFParser.SPECIALNETS, i);
		}
		public TerminalNode NUMBER() { return getToken(DEFParser.NUMBER, 0); }
		public TerminalNode SEMI() { return getToken(DEFParser.SEMI, 0); }
		public TerminalNode END() { return getToken(DEFParser.END, 0); }
		public List<SpecialNetContext> specialNet() {
			return getRuleContexts(SpecialNetContext.class);
		}
		public SpecialNetContext specialNet(int i) {
			return getRuleContext(SpecialNetContext.class,i);
		}
		public SpecialnetsStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_specialnetsStmt; }
	}

	public final SpecialnetsStmtContext specialnetsStmt() throws RecognitionException {
		SpecialnetsStmtContext _localctx = new SpecialnetsStmtContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_specialnetsStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(122);
			match(SPECIALNETS);
			setState(123);
			match(NUMBER);
			setState(124);
			match(SEMI);
			setState(128);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==MINUS) {
				{
				{
				setState(125);
				specialNet();
				}
				}
				setState(130);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(131);
			match(END);
			setState(132);
			match(SPECIALNETS);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SpecialNetContext extends ParserRuleContext {
		public TerminalNode MINUS() { return getToken(DEFParser.MINUS, 0); }
		public TerminalNode ID() { return getToken(DEFParser.ID, 0); }
		public List<TerminalNode> SEMI() { return getTokens(DEFParser.SEMI); }
		public TerminalNode SEMI(int i) {
			return getToken(DEFParser.SEMI, i);
		}
		public SpecialNetContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_specialNet; }
	}

	public final SpecialNetContext specialNet() throws RecognitionException {
		SpecialNetContext _localctx = new SpecialNetContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_specialNet);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(134);
			match(MINUS);
			setState(135);
			match(ID);
			setState(139);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 277076930199550L) != 0)) {
				{
				{
				setState(136);
				_la = _input.LA(1);
				if ( _la <= 0 || (_la==SEMI) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(141);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(142);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EndDesignStmtContext extends ParserRuleContext {
		public TerminalNode END() { return getToken(DEFParser.END, 0); }
		public TerminalNode DESIGN() { return getToken(DEFParser.DESIGN, 0); }
		public EndDesignStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_endDesignStmt; }
	}

	public final EndDesignStmtContext endDesignStmt() throws RecognitionException {
		EndDesignStmtContext _localctx = new EndDesignStmtContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_endDesignStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(144);
			match(END);
			setState(145);
			match(DESIGN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VersionStmtContext extends ParserRuleContext {
		public TerminalNode VERSION() { return getToken(DEFParser.VERSION, 0); }
		public TerminalNode NUMBER() { return getToken(DEFParser.NUMBER, 0); }
		public TerminalNode SEMI() { return getToken(DEFParser.SEMI, 0); }
		public VersionStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_versionStmt; }
	}

	public final VersionStmtContext versionStmt() throws RecognitionException {
		VersionStmtContext _localctx = new VersionStmtContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_versionStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(147);
			match(VERSION);
			setState(148);
			match(NUMBER);
			setState(149);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DividerStmtContext extends ParserRuleContext {
		public TerminalNode DIVIDERCHAR() { return getToken(DEFParser.DIVIDERCHAR, 0); }
		public TerminalNode STRING() { return getToken(DEFParser.STRING, 0); }
		public TerminalNode SEMI() { return getToken(DEFParser.SEMI, 0); }
		public DividerStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dividerStmt; }
	}

	public final DividerStmtContext dividerStmt() throws RecognitionException {
		DividerStmtContext _localctx = new DividerStmtContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_dividerStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(151);
			match(DIVIDERCHAR);
			setState(152);
			match(STRING);
			setState(153);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BusbitcharsStmtContext extends ParserRuleContext {
		public TerminalNode BUSBITCHARS() { return getToken(DEFParser.BUSBITCHARS, 0); }
		public TerminalNode STRING() { return getToken(DEFParser.STRING, 0); }
		public TerminalNode SEMI() { return getToken(DEFParser.SEMI, 0); }
		public BusbitcharsStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_busbitcharsStmt; }
	}

	public final BusbitcharsStmtContext busbitcharsStmt() throws RecognitionException {
		BusbitcharsStmtContext _localctx = new BusbitcharsStmtContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_busbitcharsStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(155);
			match(BUSBITCHARS);
			setState(156);
			match(STRING);
			setState(157);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DesignStmtContext extends ParserRuleContext {
		public TerminalNode DESIGN() { return getToken(DEFParser.DESIGN, 0); }
		public TerminalNode ID() { return getToken(DEFParser.ID, 0); }
		public TerminalNode SEMI() { return getToken(DEFParser.SEMI, 0); }
		public DesignStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_designStmt; }
	}

	public final DesignStmtContext designStmt() throws RecognitionException {
		DesignStmtContext _localctx = new DesignStmtContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_designStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(159);
			match(DESIGN);
			setState(160);
			match(ID);
			setState(161);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UnitsStmtContext extends ParserRuleContext {
		public TerminalNode UNITS() { return getToken(DEFParser.UNITS, 0); }
		public TerminalNode DISTANCE() { return getToken(DEFParser.DISTANCE, 0); }
		public TerminalNode MICRONS() { return getToken(DEFParser.MICRONS, 0); }
		public TerminalNode NUMBER() { return getToken(DEFParser.NUMBER, 0); }
		public TerminalNode SEMI() { return getToken(DEFParser.SEMI, 0); }
		public UnitsStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unitsStmt; }
	}

	public final UnitsStmtContext unitsStmt() throws RecognitionException {
		UnitsStmtContext _localctx = new UnitsStmtContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_unitsStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(163);
			match(UNITS);
			setState(164);
			match(DISTANCE);
			setState(165);
			match(MICRONS);
			setState(166);
			match(NUMBER);
			setState(167);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DieareaStmtContext extends ParserRuleContext {
		public TerminalNode DIEAREA() { return getToken(DEFParser.DIEAREA, 0); }
		public List<TerminalNode> LPAREN() { return getTokens(DEFParser.LPAREN); }
		public TerminalNode LPAREN(int i) {
			return getToken(DEFParser.LPAREN, i);
		}
		public List<TerminalNode> NUMBER() { return getTokens(DEFParser.NUMBER); }
		public TerminalNode NUMBER(int i) {
			return getToken(DEFParser.NUMBER, i);
		}
		public List<TerminalNode> RPAREN() { return getTokens(DEFParser.RPAREN); }
		public TerminalNode RPAREN(int i) {
			return getToken(DEFParser.RPAREN, i);
		}
		public TerminalNode SEMI() { return getToken(DEFParser.SEMI, 0); }
		public DieareaStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_dieareaStmt; }
	}

	public final DieareaStmtContext dieareaStmt() throws RecognitionException {
		DieareaStmtContext _localctx = new DieareaStmtContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_dieareaStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(169);
			match(DIEAREA);
			setState(170);
			match(LPAREN);
			setState(171);
			match(NUMBER);
			setState(172);
			match(NUMBER);
			setState(173);
			match(RPAREN);
			setState(174);
			match(LPAREN);
			setState(175);
			match(NUMBER);
			setState(176);
			match(NUMBER);
			setState(177);
			match(RPAREN);
			setState(178);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentsStmtContext extends ParserRuleContext {
		public List<TerminalNode> COMPONENTS() { return getTokens(DEFParser.COMPONENTS); }
		public TerminalNode COMPONENTS(int i) {
			return getToken(DEFParser.COMPONENTS, i);
		}
		public TerminalNode NUMBER() { return getToken(DEFParser.NUMBER, 0); }
		public TerminalNode SEMI() { return getToken(DEFParser.SEMI, 0); }
		public TerminalNode END() { return getToken(DEFParser.END, 0); }
		public List<ComponentContext> component() {
			return getRuleContexts(ComponentContext.class);
		}
		public ComponentContext component(int i) {
			return getRuleContext(ComponentContext.class,i);
		}
		public ComponentsStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentsStmt; }
	}

	public final ComponentsStmtContext componentsStmt() throws RecognitionException {
		ComponentsStmtContext _localctx = new ComponentsStmtContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_componentsStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(180);
			match(COMPONENTS);
			setState(181);
			match(NUMBER);
			setState(182);
			match(SEMI);
			setState(186);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==MINUS) {
				{
				{
				setState(183);
				component();
				}
				}
				setState(188);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(189);
			match(END);
			setState(190);
			match(COMPONENTS);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentContext extends ParserRuleContext {
		public TerminalNode MINUS() { return getToken(DEFParser.MINUS, 0); }
		public List<TerminalNode> ID() { return getTokens(DEFParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(DEFParser.ID, i);
		}
		public TerminalNode SEMI() { return getToken(DEFParser.SEMI, 0); }
		public List<ComponentPropertyContext> componentProperty() {
			return getRuleContexts(ComponentPropertyContext.class);
		}
		public ComponentPropertyContext componentProperty(int i) {
			return getRuleContext(ComponentPropertyContext.class,i);
		}
		public ComponentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_component; }
	}

	public final ComponentContext component() throws RecognitionException {
		ComponentContext _localctx = new ComponentContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_component);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(192);
			match(MINUS);
			setState(193);
			match(ID);
			setState(194);
			match(ID);
			setState(198);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==PLUS) {
				{
				{
				setState(195);
				componentProperty();
				}
				}
				setState(200);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(201);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ComponentPropertyContext extends ParserRuleContext {
		public TerminalNode PLUS() { return getToken(DEFParser.PLUS, 0); }
		public TerminalNode SOURCE() { return getToken(DEFParser.SOURCE, 0); }
		public TerminalNode ID() { return getToken(DEFParser.ID, 0); }
		public TerminalNode DIST() { return getToken(DEFParser.DIST, 0); }
		public TerminalNode PLACED() { return getToken(DEFParser.PLACED, 0); }
		public TerminalNode LPAREN() { return getToken(DEFParser.LPAREN, 0); }
		public List<TerminalNode> NUMBER() { return getTokens(DEFParser.NUMBER); }
		public TerminalNode NUMBER(int i) {
			return getToken(DEFParser.NUMBER, i);
		}
		public TerminalNode RPAREN() { return getToken(DEFParser.RPAREN, 0); }
		public TerminalNode FIXED() { return getToken(DEFParser.FIXED, 0); }
		public ComponentPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_componentProperty; }
	}

	public final ComponentPropertyContext componentProperty() throws RecognitionException {
		ComponentPropertyContext _localctx = new ComponentPropertyContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_componentProperty);
		try {
			setState(223);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(203);
				match(PLUS);
				setState(204);
				match(SOURCE);
				setState(205);
				match(ID);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(206);
				match(PLUS);
				setState(207);
				match(SOURCE);
				setState(208);
				match(DIST);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(209);
				match(PLUS);
				setState(210);
				match(PLACED);
				setState(211);
				match(LPAREN);
				setState(212);
				match(NUMBER);
				setState(213);
				match(NUMBER);
				setState(214);
				match(RPAREN);
				setState(215);
				match(ID);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(216);
				match(PLUS);
				setState(217);
				match(FIXED);
				setState(218);
				match(LPAREN);
				setState(219);
				match(NUMBER);
				setState(220);
				match(NUMBER);
				setState(221);
				match(RPAREN);
				setState(222);
				match(ID);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CoordContext extends ParserRuleContext {
		public TerminalNode NUMBER() { return getToken(DEFParser.NUMBER, 0); }
		public TerminalNode STAR() { return getToken(DEFParser.STAR, 0); }
		public CoordContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_coord; }
	}

	public final CoordContext coord() throws RecognitionException {
		CoordContext _localctx = new CoordContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_coord);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(225);
			_la = _input.LA(1);
			if ( !(_la==STAR || _la==NUMBER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PointContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(DEFParser.LPAREN, 0); }
		public List<CoordContext> coord() {
			return getRuleContexts(CoordContext.class);
		}
		public CoordContext coord(int i) {
			return getRuleContext(CoordContext.class,i);
		}
		public TerminalNode RPAREN() { return getToken(DEFParser.RPAREN, 0); }
		public PointContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_point; }
	}

	public final PointContext point() throws RecognitionException {
		PointContext _localctx = new PointContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_point);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(227);
			match(LPAREN);
			setState(228);
			coord();
			setState(229);
			coord();
			setState(230);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RowsStmtContext extends ParserRuleContext {
		public List<RowContext> row() {
			return getRuleContexts(RowContext.class);
		}
		public RowContext row(int i) {
			return getRuleContext(RowContext.class,i);
		}
		public RowsStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_rowsStmt; }
	}

	public final RowsStmtContext rowsStmt() throws RecognitionException {
		RowsStmtContext _localctx = new RowsStmtContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_rowsStmt);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(233); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(232);
					row();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(235); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RowContext extends ParserRuleContext {
		public TerminalNode ROW() { return getToken(DEFParser.ROW, 0); }
		public List<TerminalNode> ID() { return getTokens(DEFParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(DEFParser.ID, i);
		}
		public List<TerminalNode> NUMBER() { return getTokens(DEFParser.NUMBER); }
		public TerminalNode NUMBER(int i) {
			return getToken(DEFParser.NUMBER, i);
		}
		public TerminalNode DO() { return getToken(DEFParser.DO, 0); }
		public TerminalNode BY() { return getToken(DEFParser.BY, 0); }
		public TerminalNode STEP() { return getToken(DEFParser.STEP, 0); }
		public TerminalNode SEMI() { return getToken(DEFParser.SEMI, 0); }
		public RowContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_row; }
	}

	public final RowContext row() throws RecognitionException {
		RowContext _localctx = new RowContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_row);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(237);
			match(ROW);
			setState(238);
			match(ID);
			setState(239);
			match(ID);
			setState(240);
			match(NUMBER);
			setState(241);
			match(NUMBER);
			setState(242);
			match(ID);
			setState(243);
			match(DO);
			setState(244);
			match(NUMBER);
			setState(245);
			match(BY);
			setState(246);
			match(NUMBER);
			setState(247);
			match(STEP);
			setState(248);
			match(NUMBER);
			setState(249);
			match(NUMBER);
			setState(250);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TracksStmtContext extends ParserRuleContext {
		public List<TrackContext> track() {
			return getRuleContexts(TrackContext.class);
		}
		public TrackContext track(int i) {
			return getRuleContext(TrackContext.class,i);
		}
		public TracksStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tracksStmt; }
	}

	public final TracksStmtContext tracksStmt() throws RecognitionException {
		TracksStmtContext _localctx = new TracksStmtContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_tracksStmt);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(253); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(252);
					track();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(255); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TrackContext extends ParserRuleContext {
		public TerminalNode TRACKS() { return getToken(DEFParser.TRACKS, 0); }
		public List<TerminalNode> ID() { return getTokens(DEFParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(DEFParser.ID, i);
		}
		public List<TerminalNode> NUMBER() { return getTokens(DEFParser.NUMBER); }
		public TerminalNode NUMBER(int i) {
			return getToken(DEFParser.NUMBER, i);
		}
		public TerminalNode DO() { return getToken(DEFParser.DO, 0); }
		public TerminalNode STEP() { return getToken(DEFParser.STEP, 0); }
		public TerminalNode LAYER() { return getToken(DEFParser.LAYER, 0); }
		public TerminalNode SEMI() { return getToken(DEFParser.SEMI, 0); }
		public TrackContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_track; }
	}

	public final TrackContext track() throws RecognitionException {
		TrackContext _localctx = new TrackContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_track);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(257);
			match(TRACKS);
			setState(258);
			match(ID);
			setState(259);
			match(NUMBER);
			setState(260);
			match(DO);
			setState(261);
			match(NUMBER);
			setState(262);
			match(STEP);
			setState(263);
			match(NUMBER);
			setState(264);
			match(LAYER);
			setState(265);
			match(ID);
			setState(266);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PinsStmtContext extends ParserRuleContext {
		public List<TerminalNode> PINS() { return getTokens(DEFParser.PINS); }
		public TerminalNode PINS(int i) {
			return getToken(DEFParser.PINS, i);
		}
		public TerminalNode NUMBER() { return getToken(DEFParser.NUMBER, 0); }
		public TerminalNode SEMI() { return getToken(DEFParser.SEMI, 0); }
		public TerminalNode END() { return getToken(DEFParser.END, 0); }
		public List<PinContext> pin() {
			return getRuleContexts(PinContext.class);
		}
		public PinContext pin(int i) {
			return getRuleContext(PinContext.class,i);
		}
		public PinsStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pinsStmt; }
	}

	public final PinsStmtContext pinsStmt() throws RecognitionException {
		PinsStmtContext _localctx = new PinsStmtContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_pinsStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(268);
			match(PINS);
			setState(269);
			match(NUMBER);
			setState(270);
			match(SEMI);
			setState(274);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==MINUS) {
				{
				{
				setState(271);
				pin();
				}
				}
				setState(276);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(277);
			match(END);
			setState(278);
			match(PINS);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PinContext extends ParserRuleContext {
		public TerminalNode MINUS() { return getToken(DEFParser.MINUS, 0); }
		public List<TerminalNode> ID() { return getTokens(DEFParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(DEFParser.ID, i);
		}
		public List<TerminalNode> PLUS() { return getTokens(DEFParser.PLUS); }
		public TerminalNode PLUS(int i) {
			return getToken(DEFParser.PLUS, i);
		}
		public TerminalNode NET() { return getToken(DEFParser.NET, 0); }
		public TerminalNode DIRECTION() { return getToken(DEFParser.DIRECTION, 0); }
		public TerminalNode USE() { return getToken(DEFParser.USE, 0); }
		public UseTypeContext useType() {
			return getRuleContext(UseTypeContext.class,0);
		}
		public TerminalNode LAYER() { return getToken(DEFParser.LAYER, 0); }
		public List<TerminalNode> LPAREN() { return getTokens(DEFParser.LPAREN); }
		public TerminalNode LPAREN(int i) {
			return getToken(DEFParser.LPAREN, i);
		}
		public List<TerminalNode> NUMBER() { return getTokens(DEFParser.NUMBER); }
		public TerminalNode NUMBER(int i) {
			return getToken(DEFParser.NUMBER, i);
		}
		public List<TerminalNode> RPAREN() { return getTokens(DEFParser.RPAREN); }
		public TerminalNode RPAREN(int i) {
			return getToken(DEFParser.RPAREN, i);
		}
		public TerminalNode PLACED() { return getToken(DEFParser.PLACED, 0); }
		public TerminalNode SEMI() { return getToken(DEFParser.SEMI, 0); }
		public TerminalNode PORT() { return getToken(DEFParser.PORT, 0); }
		public PinContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pin; }
	}

	public final PinContext pin() throws RecognitionException {
		PinContext _localctx = new PinContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_pin);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(280);
			match(MINUS);
			setState(281);
			match(ID);
			setState(282);
			match(PLUS);
			setState(283);
			match(NET);
			setState(284);
			match(ID);
			setState(285);
			match(PLUS);
			setState(286);
			match(DIRECTION);
			setState(287);
			match(ID);
			setState(288);
			match(PLUS);
			setState(289);
			match(USE);
			setState(290);
			useType();
			setState(293);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
			case 1:
				{
				setState(291);
				match(PLUS);
				setState(292);
				match(PORT);
				}
				break;
			}
			setState(295);
			match(PLUS);
			setState(296);
			match(LAYER);
			setState(297);
			match(ID);
			setState(298);
			match(LPAREN);
			setState(299);
			match(NUMBER);
			setState(300);
			match(NUMBER);
			setState(301);
			match(RPAREN);
			setState(302);
			match(LPAREN);
			setState(303);
			match(NUMBER);
			setState(304);
			match(NUMBER);
			setState(305);
			match(RPAREN);
			setState(306);
			match(PLUS);
			setState(307);
			match(PLACED);
			setState(308);
			match(LPAREN);
			setState(309);
			match(NUMBER);
			setState(310);
			match(NUMBER);
			setState(311);
			match(RPAREN);
			setState(312);
			match(ID);
			setState(313);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UseTypeContext extends ParserRuleContext {
		public TerminalNode SIGNAL() { return getToken(DEFParser.SIGNAL, 0); }
		public TerminalNode POWER() { return getToken(DEFParser.POWER, 0); }
		public TerminalNode GROUND() { return getToken(DEFParser.GROUND, 0); }
		public TerminalNode CLOCK() { return getToken(DEFParser.CLOCK, 0); }
		public UseTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_useType; }
	}

	public final UseTypeContext useType() throws RecognitionException {
		UseTypeContext _localctx = new UseTypeContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_useType);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(315);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 125829120L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NetsStmtContext extends ParserRuleContext {
		public List<TerminalNode> NETS() { return getTokens(DEFParser.NETS); }
		public TerminalNode NETS(int i) {
			return getToken(DEFParser.NETS, i);
		}
		public TerminalNode NUMBER() { return getToken(DEFParser.NUMBER, 0); }
		public TerminalNode SEMI() { return getToken(DEFParser.SEMI, 0); }
		public TerminalNode END() { return getToken(DEFParser.END, 0); }
		public List<NetContext> net() {
			return getRuleContexts(NetContext.class);
		}
		public NetContext net(int i) {
			return getRuleContext(NetContext.class,i);
		}
		public NetsStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_netsStmt; }
	}

	public final NetsStmtContext netsStmt() throws RecognitionException {
		NetsStmtContext _localctx = new NetsStmtContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_netsStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(317);
			match(NETS);
			setState(318);
			match(NUMBER);
			setState(319);
			match(SEMI);
			setState(323);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==MINUS) {
				{
				{
				setState(320);
				net();
				}
				}
				setState(325);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(326);
			match(END);
			setState(327);
			match(NETS);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NetContext extends ParserRuleContext {
		public TerminalNode MINUS() { return getToken(DEFParser.MINUS, 0); }
		public TerminalNode ID() { return getToken(DEFParser.ID, 0); }
		public TerminalNode SEMI() { return getToken(DEFParser.SEMI, 0); }
		public List<ConnectionContext> connection() {
			return getRuleContexts(ConnectionContext.class);
		}
		public ConnectionContext connection(int i) {
			return getRuleContext(ConnectionContext.class,i);
		}
		public TerminalNode PLUS() { return getToken(DEFParser.PLUS, 0); }
		public TerminalNode USE() { return getToken(DEFParser.USE, 0); }
		public NetUseContext netUse() {
			return getRuleContext(NetUseContext.class,0);
		}
		public List<NetRouteContext> netRoute() {
			return getRuleContexts(NetRouteContext.class);
		}
		public NetRouteContext netRoute(int i) {
			return getRuleContext(NetRouteContext.class,i);
		}
		public NetContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_net; }
	}

	public final NetContext net() throws RecognitionException {
		NetContext _localctx = new NetContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_net);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(329);
			match(MINUS);
			setState(330);
			match(ID);
			setState(332); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(331);
				connection();
				}
				}
				setState(334); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==LPAREN );
			setState(339);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
			case 1:
				{
				setState(336);
				match(PLUS);
				setState(337);
				match(USE);
				setState(338);
				netUse();
				}
				break;
			}
			setState(344);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==NEW || _la==PLUS) {
				{
				{
				setState(341);
				netRoute();
				}
				}
				setState(346);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(347);
			match(SEMI);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NetRouteContext extends ParserRuleContext {
		public TerminalNode PLUS() { return getToken(DEFParser.PLUS, 0); }
		public TerminalNode ROUTED() { return getToken(DEFParser.ROUTED, 0); }
		public List<TerminalNode> SEMI() { return getTokens(DEFParser.SEMI); }
		public TerminalNode SEMI(int i) {
			return getToken(DEFParser.SEMI, i);
		}
		public TerminalNode NEW() { return getToken(DEFParser.NEW, 0); }
		public NetRouteContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_netRoute; }
	}

	public final NetRouteContext netRoute() throws RecognitionException {
		NetRouteContext _localctx = new NetRouteContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_netRoute);
		int _la;
		try {
			int _alt;
			setState(364);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case PLUS:
				enterOuterAlt(_localctx, 1);
				{
				setState(349);
				match(PLUS);
				setState(350);
				match(ROUTED);
				setState(354);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,19,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(351);
						_la = _input.LA(1);
						if ( _la <= 0 || (_la==SEMI) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						}
						} 
					}
					setState(356);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,19,_ctx);
				}
				}
				break;
			case NEW:
				enterOuterAlt(_localctx, 2);
				{
				setState(357);
				match(NEW);
				setState(361);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(358);
						_la = _input.LA(1);
						if ( _la <= 0 || (_la==SEMI) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						}
						} 
					}
					setState(363);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,20,_ctx);
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class NetUseContext extends ParserRuleContext {
		public TerminalNode SIGNAL() { return getToken(DEFParser.SIGNAL, 0); }
		public TerminalNode POWER() { return getToken(DEFParser.POWER, 0); }
		public TerminalNode GROUND() { return getToken(DEFParser.GROUND, 0); }
		public TerminalNode CLOCK() { return getToken(DEFParser.CLOCK, 0); }
		public NetUseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_netUse; }
	}

	public final NetUseContext netUse() throws RecognitionException {
		NetUseContext _localctx = new NetUseContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_netUse);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(366);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 125829120L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConnectionContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(DEFParser.LPAREN, 0); }
		public List<TerminalNode> ID() { return getTokens(DEFParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(DEFParser.ID, i);
		}
		public TerminalNode RPAREN() { return getToken(DEFParser.RPAREN, 0); }
		public ConnectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_connection; }
	}

	public final ConnectionContext connection() throws RecognitionException {
		ConnectionContext _localctx = new ConnectionContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_connection);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(368);
			match(LPAREN);
			setState(369);
			match(ID);
			setState(370);
			match(ID);
			setState(371);
			match(RPAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001/\u0176\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007\u0012"+
		"\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007\u0015"+
		"\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007\u0018"+
		"\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007\u001b"+
		"\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007\u001e"+
		"\u0002\u001f\u0007\u001f\u0001\u0000\u0005\u0000B\b\u0000\n\u0000\f\u0000"+
		"E\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001V\b\u0001"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002[\b\u0002\u0001\u0003"+
		"\u0001\u0003\u0005\u0003_\b\u0003\n\u0003\f\u0003b\t\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0005\u0004"+
		"j\b\u0004\n\u0004\f\u0004m\t\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0005\u0001\u0005\u0005\u0005t\b\u0005\n\u0005\f\u0005w\t\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0005\u0006\u007f\b\u0006\n\u0006\f\u0006\u0082\t\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0005\u0007\u008a"+
		"\b\u0007\n\u0007\f\u0007\u008d\t\u0007\u0001\u0007\u0001\u0007\u0001\b"+
		"\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0005\u000f\u00b9\b\u000f\n\u000f\f\u000f"+
		"\u00bc\t\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0005\u0010\u00c5\b\u0010\n\u0010\f\u0010\u00c8"+
		"\t\u0010\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u00e0"+
		"\b\u0011\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013\u0001\u0013\u0001"+
		"\u0013\u0001\u0013\u0001\u0014\u0004\u0014\u00ea\b\u0014\u000b\u0014\f"+
		"\u0014\u00eb\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0016\u0004\u0016"+
		"\u00fe\b\u0016\u000b\u0016\f\u0016\u00ff\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0005\u0018\u0111\b\u0018\n\u0018\f\u0018\u0114\t\u0018\u0001\u0018"+
		"\u0001\u0018\u0001\u0018\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0003\u0019\u0126\b\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019"+
		"\u0001\u0019\u0001\u001a\u0001\u001a\u0001\u001b\u0001\u001b\u0001\u001b"+
		"\u0001\u001b\u0005\u001b\u0142\b\u001b\n\u001b\f\u001b\u0145\t\u001b\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001c\u0001\u001c\u0001\u001c\u0004"+
		"\u001c\u014d\b\u001c\u000b\u001c\f\u001c\u014e\u0001\u001c\u0001\u001c"+
		"\u0001\u001c\u0003\u001c\u0154\b\u001c\u0001\u001c\u0005\u001c\u0157\b"+
		"\u001c\n\u001c\f\u001c\u015a\t\u001c\u0001\u001c\u0001\u001c\u0001\u001d"+
		"\u0001\u001d\u0001\u001d\u0005\u001d\u0161\b\u001d\n\u001d\f\u001d\u0164"+
		"\t\u001d\u0001\u001d\u0001\u001d\u0005\u001d\u0168\b\u001d\n\u001d\f\u001d"+
		"\u016b\t\u001d\u0003\u001d\u016d\b\u001d\u0001\u001e\u0001\u001e\u0001"+
		"\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0000"+
		"\u0000 \u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018"+
		"\u001a\u001c\u001e \"$&(*,.02468:<>\u0000\u0003\u0001\u0000**\u0002\u0000"+
		"\u001c\u001c,,\u0001\u0000\u0017\u001a\u0179\u0000C\u0001\u0000\u0000"+
		"\u0000\u0002U\u0001\u0000\u0000\u0000\u0004Z\u0001\u0000\u0000\u0000\u0006"+
		"\\\u0001\u0000\u0000\u0000\be\u0001\u0000\u0000\u0000\nq\u0001\u0000\u0000"+
		"\u0000\fz\u0001\u0000\u0000\u0000\u000e\u0086\u0001\u0000\u0000\u0000"+
		"\u0010\u0090\u0001\u0000\u0000\u0000\u0012\u0093\u0001\u0000\u0000\u0000"+
		"\u0014\u0097\u0001\u0000\u0000\u0000\u0016\u009b\u0001\u0000\u0000\u0000"+
		"\u0018\u009f\u0001\u0000\u0000\u0000\u001a\u00a3\u0001\u0000\u0000\u0000"+
		"\u001c\u00a9\u0001\u0000\u0000\u0000\u001e\u00b4\u0001\u0000\u0000\u0000"+
		" \u00c0\u0001\u0000\u0000\u0000\"\u00df\u0001\u0000\u0000\u0000$\u00e1"+
		"\u0001\u0000\u0000\u0000&\u00e3\u0001\u0000\u0000\u0000(\u00e9\u0001\u0000"+
		"\u0000\u0000*\u00ed\u0001\u0000\u0000\u0000,\u00fd\u0001\u0000\u0000\u0000"+
		".\u0101\u0001\u0000\u0000\u00000\u010c\u0001\u0000\u0000\u00002\u0118"+
		"\u0001\u0000\u0000\u00004\u013b\u0001\u0000\u0000\u00006\u013d\u0001\u0000"+
		"\u0000\u00008\u0149\u0001\u0000\u0000\u0000:\u016c\u0001\u0000\u0000\u0000"+
		"<\u016e\u0001\u0000\u0000\u0000>\u0170\u0001\u0000\u0000\u0000@B\u0003"+
		"\u0002\u0001\u0000A@\u0001\u0000\u0000\u0000BE\u0001\u0000\u0000\u0000"+
		"CA\u0001\u0000\u0000\u0000CD\u0001\u0000\u0000\u0000DF\u0001\u0000\u0000"+
		"\u0000EC\u0001\u0000\u0000\u0000FG\u0005\u0000\u0000\u0001G\u0001\u0001"+
		"\u0000\u0000\u0000HV\u0003\u0012\t\u0000IV\u0003\u0014\n\u0000JV\u0003"+
		"\u0016\u000b\u0000KV\u0003\u0018\f\u0000LV\u0003\u001a\r\u0000MV\u0003"+
		"\u001c\u000e\u0000NV\u00030\u0018\u0000OV\u0003(\u0014\u0000PV\u0003,"+
		"\u0016\u0000QV\u0003\u001e\u000f\u0000RV\u00036\u001b\u0000SV\u0003\u0010"+
		"\b\u0000TV\u0003\u0004\u0002\u0000UH\u0001\u0000\u0000\u0000UI\u0001\u0000"+
		"\u0000\u0000UJ\u0001\u0000\u0000\u0000UK\u0001\u0000\u0000\u0000UL\u0001"+
		"\u0000\u0000\u0000UM\u0001\u0000\u0000\u0000UN\u0001\u0000\u0000\u0000"+
		"UO\u0001\u0000\u0000\u0000UP\u0001\u0000\u0000\u0000UQ\u0001\u0000\u0000"+
		"\u0000UR\u0001\u0000\u0000\u0000US\u0001\u0000\u0000\u0000UT\u0001\u0000"+
		"\u0000\u0000V\u0003\u0001\u0000\u0000\u0000W[\u0003\u0006\u0003\u0000"+
		"X[\u0003\b\u0004\u0000Y[\u0003\f\u0006\u0000ZW\u0001\u0000\u0000\u0000"+
		"ZX\u0001\u0000\u0000\u0000ZY\u0001\u0000\u0000\u0000[\u0005\u0001\u0000"+
		"\u0000\u0000\\`\u0005!\u0000\u0000]_\b\u0000\u0000\u0000^]\u0001\u0000"+
		"\u0000\u0000_b\u0001\u0000\u0000\u0000`^\u0001\u0000\u0000\u0000`a\u0001"+
		"\u0000\u0000\u0000ac\u0001\u0000\u0000\u0000b`\u0001\u0000\u0000\u0000"+
		"cd\u0005*\u0000\u0000d\u0007\u0001\u0000\u0000\u0000ef\u0005\"\u0000\u0000"+
		"fg\u0005,\u0000\u0000gk\u0005*\u0000\u0000hj\u0003\n\u0005\u0000ih\u0001"+
		"\u0000\u0000\u0000jm\u0001\u0000\u0000\u0000ki\u0001\u0000\u0000\u0000"+
		"kl\u0001\u0000\u0000\u0000ln\u0001\u0000\u0000\u0000mk\u0001\u0000\u0000"+
		"\u0000no\u0005%\u0000\u0000op\u0005\"\u0000\u0000p\t\u0001\u0000\u0000"+
		"\u0000qu\u0005\'\u0000\u0000rt\b\u0000\u0000\u0000sr\u0001\u0000\u0000"+
		"\u0000tw\u0001\u0000\u0000\u0000us\u0001\u0000\u0000\u0000uv\u0001\u0000"+
		"\u0000\u0000vx\u0001\u0000\u0000\u0000wu\u0001\u0000\u0000\u0000xy\u0005"+
		"*\u0000\u0000y\u000b\u0001\u0000\u0000\u0000z{\u0005#\u0000\u0000{|\u0005"+
		",\u0000\u0000|\u0080\u0005*\u0000\u0000}\u007f\u0003\u000e\u0007\u0000"+
		"~}\u0001\u0000\u0000\u0000\u007f\u0082\u0001\u0000\u0000\u0000\u0080~"+
		"\u0001\u0000\u0000\u0000\u0080\u0081\u0001\u0000\u0000\u0000\u0081\u0083"+
		"\u0001\u0000\u0000\u0000\u0082\u0080\u0001\u0000\u0000\u0000\u0083\u0084"+
		"\u0005%\u0000\u0000\u0084\u0085\u0005#\u0000\u0000\u0085\r\u0001\u0000"+
		"\u0000\u0000\u0086\u0087\u0005\'\u0000\u0000\u0087\u008b\u0005+\u0000"+
		"\u0000\u0088\u008a\b\u0000\u0000\u0000\u0089\u0088\u0001\u0000\u0000\u0000"+
		"\u008a\u008d\u0001\u0000\u0000\u0000\u008b\u0089\u0001\u0000\u0000\u0000"+
		"\u008b\u008c\u0001\u0000\u0000\u0000\u008c\u008e\u0001\u0000\u0000\u0000"+
		"\u008d\u008b\u0001\u0000\u0000\u0000\u008e\u008f\u0005*\u0000\u0000\u008f"+
		"\u000f\u0001\u0000\u0000\u0000\u0090\u0091\u0005%\u0000\u0000\u0091\u0092"+
		"\u0005\u0002\u0000\u0000\u0092\u0011\u0001\u0000\u0000\u0000\u0093\u0094"+
		"\u0005\u0001\u0000\u0000\u0094\u0095\u0005,\u0000\u0000\u0095\u0096\u0005"+
		"*\u0000\u0000\u0096\u0013\u0001\u0000\u0000\u0000\u0097\u0098\u0005\u0007"+
		"\u0000\u0000\u0098\u0099\u0005-\u0000\u0000\u0099\u009a\u0005*\u0000\u0000"+
		"\u009a\u0015\u0001\u0000\u0000\u0000\u009b\u009c\u0005\b\u0000\u0000\u009c"+
		"\u009d\u0005-\u0000\u0000\u009d\u009e\u0005*\u0000\u0000\u009e\u0017\u0001"+
		"\u0000\u0000\u0000\u009f\u00a0\u0005\u0002\u0000\u0000\u00a0\u00a1\u0005"+
		"+\u0000\u0000\u00a1\u00a2\u0005*\u0000\u0000\u00a2\u0019\u0001\u0000\u0000"+
		"\u0000\u00a3\u00a4\u0005\u0003\u0000\u0000\u00a4\u00a5\u0005\u0004\u0000"+
		"\u0000\u00a5\u00a6\u0005\u0005\u0000\u0000\u00a6\u00a7\u0005,\u0000\u0000"+
		"\u00a7\u00a8\u0005*\u0000\u0000\u00a8\u001b\u0001\u0000\u0000\u0000\u00a9"+
		"\u00aa\u0005\u0006\u0000\u0000\u00aa\u00ab\u0005(\u0000\u0000\u00ab\u00ac"+
		"\u0005,\u0000\u0000\u00ac\u00ad\u0005,\u0000\u0000\u00ad\u00ae\u0005)"+
		"\u0000\u0000\u00ae\u00af\u0005(\u0000\u0000\u00af\u00b0\u0005,\u0000\u0000"+
		"\u00b0\u00b1\u0005,\u0000\u0000\u00b1\u00b2\u0005)\u0000\u0000\u00b2\u00b3"+
		"\u0005*\u0000\u0000\u00b3\u001d\u0001\u0000\u0000\u0000\u00b4\u00b5\u0005"+
		"\t\u0000\u0000\u00b5\u00b6\u0005,\u0000\u0000\u00b6\u00ba\u0005*\u0000"+
		"\u0000\u00b7\u00b9\u0003 \u0010\u0000\u00b8\u00b7\u0001\u0000\u0000\u0000"+
		"\u00b9\u00bc\u0001\u0000\u0000\u0000\u00ba\u00b8\u0001\u0000\u0000\u0000"+
		"\u00ba\u00bb\u0001\u0000\u0000\u0000\u00bb\u00bd\u0001\u0000\u0000\u0000"+
		"\u00bc\u00ba\u0001\u0000\u0000\u0000\u00bd\u00be\u0005%\u0000\u0000\u00be"+
		"\u00bf\u0005\t\u0000\u0000\u00bf\u001f\u0001\u0000\u0000\u0000\u00c0\u00c1"+
		"\u0005\'\u0000\u0000\u00c1\u00c2\u0005+\u0000\u0000\u00c2\u00c6\u0005"+
		"+\u0000\u0000\u00c3\u00c5\u0003\"\u0011\u0000\u00c4\u00c3\u0001\u0000"+
		"\u0000\u0000\u00c5\u00c8\u0001\u0000\u0000\u0000\u00c6\u00c4\u0001\u0000"+
		"\u0000\u0000\u00c6\u00c7\u0001\u0000\u0000\u0000\u00c7\u00c9\u0001\u0000"+
		"\u0000\u0000\u00c8\u00c6\u0001\u0000\u0000\u0000\u00c9\u00ca\u0005*\u0000"+
		"\u0000\u00ca!\u0001\u0000\u0000\u0000\u00cb\u00cc\u0005&\u0000\u0000\u00cc"+
		"\u00cd\u0005\u001b\u0000\u0000\u00cd\u00e0\u0005+\u0000\u0000\u00ce\u00cf"+
		"\u0005&\u0000\u0000\u00cf\u00d0\u0005\u001b\u0000\u0000\u00d0\u00e0\u0005"+
		"\u001d\u0000\u0000\u00d1\u00d2\u0005&\u0000\u0000\u00d2\u00d3\u0005$\u0000"+
		"\u0000\u00d3\u00d4\u0005(\u0000\u0000\u00d4\u00d5\u0005,\u0000\u0000\u00d5"+
		"\u00d6\u0005,\u0000\u0000\u00d6\u00d7\u0005)\u0000\u0000\u00d7\u00e0\u0005"+
		"+\u0000\u0000\u00d8\u00d9\u0005&\u0000\u0000\u00d9\u00da\u0005\u001e\u0000"+
		"\u0000\u00da\u00db\u0005(\u0000\u0000\u00db\u00dc\u0005,\u0000\u0000\u00dc"+
		"\u00dd\u0005,\u0000\u0000\u00dd\u00de\u0005)\u0000\u0000\u00de\u00e0\u0005"+
		"+\u0000\u0000\u00df\u00cb\u0001\u0000\u0000\u0000\u00df\u00ce\u0001\u0000"+
		"\u0000\u0000\u00df\u00d1\u0001\u0000\u0000\u0000\u00df\u00d8\u0001\u0000"+
		"\u0000\u0000\u00e0#\u0001\u0000\u0000\u0000\u00e1\u00e2\u0007\u0001\u0000"+
		"\u0000\u00e2%\u0001\u0000\u0000\u0000\u00e3\u00e4\u0005(\u0000\u0000\u00e4"+
		"\u00e5\u0003$\u0012\u0000\u00e5\u00e6\u0003$\u0012\u0000\u00e6\u00e7\u0005"+
		")\u0000\u0000\u00e7\'\u0001\u0000\u0000\u0000\u00e8\u00ea\u0003*\u0015"+
		"\u0000\u00e9\u00e8\u0001\u0000\u0000\u0000\u00ea\u00eb\u0001\u0000\u0000"+
		"\u0000\u00eb\u00e9\u0001\u0000\u0000\u0000\u00eb\u00ec\u0001\u0000\u0000"+
		"\u0000\u00ec)\u0001\u0000\u0000\u0000\u00ed\u00ee\u0005\u000f\u0000\u0000"+
		"\u00ee\u00ef\u0005+\u0000\u0000\u00ef\u00f0\u0005+\u0000\u0000\u00f0\u00f1"+
		"\u0005,\u0000\u0000\u00f1\u00f2\u0005,\u0000\u0000\u00f2\u00f3\u0005+"+
		"\u0000\u0000\u00f3\u00f4\u0005\u0011\u0000\u0000\u00f4\u00f5\u0005,\u0000"+
		"\u0000\u00f5\u00f6\u0005\u0010\u0000\u0000\u00f6\u00f7\u0005,\u0000\u0000"+
		"\u00f7\u00f8\u0005\u0012\u0000\u0000\u00f8\u00f9\u0005,\u0000\u0000\u00f9"+
		"\u00fa\u0005,\u0000\u0000\u00fa\u00fb\u0005*\u0000\u0000\u00fb+\u0001"+
		"\u0000\u0000\u0000\u00fc\u00fe\u0003.\u0017\u0000\u00fd\u00fc\u0001\u0000"+
		"\u0000\u0000\u00fe\u00ff\u0001\u0000\u0000\u0000\u00ff\u00fd\u0001\u0000"+
		"\u0000\u0000\u00ff\u0100\u0001\u0000\u0000\u0000\u0100-\u0001\u0000\u0000"+
		"\u0000\u0101\u0102\u0005\u0013\u0000\u0000\u0102\u0103\u0005+\u0000\u0000"+
		"\u0103\u0104\u0005,\u0000\u0000\u0104\u0105\u0005\u0011\u0000\u0000\u0105"+
		"\u0106\u0005,\u0000\u0000\u0106\u0107\u0005\u0012\u0000\u0000\u0107\u0108"+
		"\u0005,\u0000\u0000\u0108\u0109\u0005\u0014\u0000\u0000\u0109\u010a\u0005"+
		"+\u0000\u0000\u010a\u010b\u0005*\u0000\u0000\u010b/\u0001\u0000\u0000"+
		"\u0000\u010c\u010d\u0005\u000b\u0000\u0000\u010d\u010e\u0005,\u0000\u0000"+
		"\u010e\u0112\u0005*\u0000\u0000\u010f\u0111\u00032\u0019\u0000\u0110\u010f"+
		"\u0001\u0000\u0000\u0000\u0111\u0114\u0001\u0000\u0000\u0000\u0112\u0110"+
		"\u0001\u0000\u0000\u0000\u0112\u0113\u0001\u0000\u0000\u0000\u0113\u0115"+
		"\u0001\u0000\u0000\u0000\u0114\u0112\u0001\u0000\u0000\u0000\u0115\u0116"+
		"\u0005%\u0000\u0000\u0116\u0117\u0005\u000b\u0000\u0000\u01171\u0001\u0000"+
		"\u0000\u0000\u0118\u0119\u0005\'\u0000\u0000\u0119\u011a\u0005+\u0000"+
		"\u0000\u011a\u011b\u0005&\u0000\u0000\u011b\u011c\u0005\f\u0000\u0000"+
		"\u011c\u011d\u0005+\u0000\u0000\u011d\u011e\u0005&\u0000\u0000\u011e\u011f"+
		"\u0005\r\u0000\u0000\u011f\u0120\u0005+\u0000\u0000\u0120\u0121\u0005"+
		"&\u0000\u0000\u0121\u0122\u0005\u0015\u0000\u0000\u0122\u0125\u00034\u001a"+
		"\u0000\u0123\u0124\u0005&\u0000\u0000\u0124\u0126\u0005\u0016\u0000\u0000"+
		"\u0125\u0123\u0001\u0000\u0000\u0000\u0125\u0126\u0001\u0000\u0000\u0000"+
		"\u0126\u0127\u0001\u0000\u0000\u0000\u0127\u0128\u0005&\u0000\u0000\u0128"+
		"\u0129\u0005\u0014\u0000\u0000\u0129\u012a\u0005+\u0000\u0000\u012a\u012b"+
		"\u0005(\u0000\u0000\u012b\u012c\u0005,\u0000\u0000\u012c\u012d\u0005,"+
		"\u0000\u0000\u012d\u012e\u0005)\u0000\u0000\u012e\u012f\u0005(\u0000\u0000"+
		"\u012f\u0130\u0005,\u0000\u0000\u0130\u0131\u0005,\u0000\u0000\u0131\u0132"+
		"\u0005)\u0000\u0000\u0132\u0133\u0005&\u0000\u0000\u0133\u0134\u0005$"+
		"\u0000\u0000\u0134\u0135\u0005(\u0000\u0000\u0135\u0136\u0005,\u0000\u0000"+
		"\u0136\u0137\u0005,\u0000\u0000\u0137\u0138\u0005)\u0000\u0000\u0138\u0139"+
		"\u0005+\u0000\u0000\u0139\u013a\u0005*\u0000\u0000\u013a3\u0001\u0000"+
		"\u0000\u0000\u013b\u013c\u0007\u0002\u0000\u0000\u013c5\u0001\u0000\u0000"+
		"\u0000\u013d\u013e\u0005\n\u0000\u0000\u013e\u013f\u0005,\u0000\u0000"+
		"\u013f\u0143\u0005*\u0000\u0000\u0140\u0142\u00038\u001c\u0000\u0141\u0140"+
		"\u0001\u0000\u0000\u0000\u0142\u0145\u0001\u0000\u0000\u0000\u0143\u0141"+
		"\u0001\u0000\u0000\u0000\u0143\u0144\u0001\u0000\u0000\u0000\u0144\u0146"+
		"\u0001\u0000\u0000\u0000\u0145\u0143\u0001\u0000\u0000\u0000\u0146\u0147"+
		"\u0005%\u0000\u0000\u0147\u0148\u0005\n\u0000\u0000\u01487\u0001\u0000"+
		"\u0000\u0000\u0149\u014a\u0005\'\u0000\u0000\u014a\u014c\u0005+\u0000"+
		"\u0000\u014b\u014d\u0003>\u001f\u0000\u014c\u014b\u0001\u0000\u0000\u0000"+
		"\u014d\u014e\u0001\u0000\u0000\u0000\u014e\u014c\u0001\u0000\u0000\u0000"+
		"\u014e\u014f\u0001\u0000\u0000\u0000\u014f\u0153\u0001\u0000\u0000\u0000"+
		"\u0150\u0151\u0005&\u0000\u0000\u0151\u0152\u0005\u0015\u0000\u0000\u0152"+
		"\u0154\u0003<\u001e\u0000\u0153\u0150\u0001\u0000\u0000\u0000\u0153\u0154"+
		"\u0001\u0000\u0000\u0000\u0154\u0158\u0001\u0000\u0000\u0000\u0155\u0157"+
		"\u0003:\u001d\u0000\u0156\u0155\u0001\u0000\u0000\u0000\u0157\u015a\u0001"+
		"\u0000\u0000\u0000\u0158\u0156\u0001\u0000\u0000\u0000\u0158\u0159\u0001"+
		"\u0000\u0000\u0000\u0159\u015b\u0001\u0000\u0000\u0000\u015a\u0158\u0001"+
		"\u0000\u0000\u0000\u015b\u015c\u0005*\u0000\u0000\u015c9\u0001\u0000\u0000"+
		"\u0000\u015d\u015e\u0005&\u0000\u0000\u015e\u0162\u0005\u001f\u0000\u0000"+
		"\u015f\u0161\b\u0000\u0000\u0000\u0160\u015f\u0001\u0000\u0000\u0000\u0161"+
		"\u0164\u0001\u0000\u0000\u0000\u0162\u0160\u0001\u0000\u0000\u0000\u0162"+
		"\u0163\u0001\u0000\u0000\u0000\u0163\u016d\u0001\u0000\u0000\u0000\u0164"+
		"\u0162\u0001\u0000\u0000\u0000\u0165\u0169\u0005 \u0000\u0000\u0166\u0168"+
		"\b\u0000\u0000\u0000\u0167\u0166\u0001\u0000\u0000\u0000\u0168\u016b\u0001"+
		"\u0000\u0000\u0000\u0169\u0167\u0001\u0000\u0000\u0000\u0169\u016a\u0001"+
		"\u0000\u0000\u0000\u016a\u016d\u0001\u0000\u0000\u0000\u016b\u0169\u0001"+
		"\u0000\u0000\u0000\u016c\u015d\u0001\u0000\u0000\u0000\u016c\u0165\u0001"+
		"\u0000\u0000\u0000\u016d;\u0001\u0000\u0000\u0000\u016e\u016f\u0007\u0002"+
		"\u0000\u0000\u016f=\u0001\u0000\u0000\u0000\u0170\u0171\u0005(\u0000\u0000"+
		"\u0171\u0172\u0005+\u0000\u0000\u0172\u0173\u0005+\u0000\u0000\u0173\u0174"+
		"\u0005)\u0000\u0000\u0174?\u0001\u0000\u0000\u0000\u0016CUZ`ku\u0080\u008b"+
		"\u00ba\u00c6\u00df\u00eb\u00ff\u0112\u0125\u0143\u014e\u0153\u0158\u0162"+
		"\u0169\u016c";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}