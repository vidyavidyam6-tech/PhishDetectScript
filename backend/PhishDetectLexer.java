// Generated from PhishDetect.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class PhishDetectLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		RULE=1, WHEN=2, THEN=3, FLAG=4, SENDER=5, SUBJECT=6, BODY=7, LINK=8, ATTACHMENT=9, 
		CONTAINS=10, EQUALS=11, ENDSWITH=12, AND=13, OR=14, LBRACE=15, RBRACE=16, 
		SEMI=17, STRING=18, ID=19, WS=20;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"RULE", "WHEN", "THEN", "FLAG", "SENDER", "SUBJECT", "BODY", "LINK", 
			"ATTACHMENT", "CONTAINS", "EQUALS", "ENDSWITH", "AND", "OR", "LBRACE", 
			"RBRACE", "SEMI", "STRING", "ID", "WS"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'rule'", "'when'", "'then'", "'flag'", "'sender'", "'subject'", 
			"'body'", "'link'", "'attachment'", "'contains'", "'equals'", "'endswith'", 
			"'and'", "'or'", "'{'", "'}'", "';'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "RULE", "WHEN", "THEN", "FLAG", "SENDER", "SUBJECT", "BODY", "LINK", 
			"ATTACHMENT", "CONTAINS", "EQUALS", "ENDSWITH", "AND", "OR", "LBRACE", 
			"RBRACE", "SEMI", "STRING", "ID", "WS"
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


	public PhishDetectLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "PhishDetect.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\u0014\u00a0\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002"+
		"\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002"+
		"\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e"+
		"\u0002\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011"+
		"\u0002\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\r\u0001\r\u0001\r\u0001\u000e\u0001\u000e\u0001\u000f"+
		"\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0005\u0011\u008c\b\u0011\n\u0011\f\u0011\u008f\t\u0011\u0001"+
		"\u0011\u0001\u0011\u0001\u0012\u0001\u0012\u0005\u0012\u0095\b\u0012\n"+
		"\u0012\f\u0012\u0098\t\u0012\u0001\u0013\u0004\u0013\u009b\b\u0013\u000b"+
		"\u0013\f\u0013\u009c\u0001\u0013\u0001\u0013\u0000\u0000\u0014\u0001\u0001"+
		"\u0003\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006\r\u0007\u000f"+
		"\b\u0011\t\u0013\n\u0015\u000b\u0017\f\u0019\r\u001b\u000e\u001d\u000f"+
		"\u001f\u0010!\u0011#\u0012%\u0013\'\u0014\u0001\u0000\u0004\u0002\u0000"+
		"\"\"\\\\\u0003\u0000AZ__az\u0004\u000009AZ__az\u0003\u0000\t\n\r\r  \u00a3"+
		"\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0003\u0001\u0000\u0000\u0000"+
		"\u0000\u0005\u0001\u0000\u0000\u0000\u0000\u0007\u0001\u0000\u0000\u0000"+
		"\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b\u0001\u0000\u0000\u0000\u0000"+
		"\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001\u0000\u0000\u0000\u0000\u0011"+
		"\u0001\u0000\u0000\u0000\u0000\u0013\u0001\u0000\u0000\u0000\u0000\u0015"+
		"\u0001\u0000\u0000\u0000\u0000\u0017\u0001\u0000\u0000\u0000\u0000\u0019"+
		"\u0001\u0000\u0000\u0000\u0000\u001b\u0001\u0000\u0000\u0000\u0000\u001d"+
		"\u0001\u0000\u0000\u0000\u0000\u001f\u0001\u0000\u0000\u0000\u0000!\u0001"+
		"\u0000\u0000\u0000\u0000#\u0001\u0000\u0000\u0000\u0000%\u0001\u0000\u0000"+
		"\u0000\u0000\'\u0001\u0000\u0000\u0000\u0001)\u0001\u0000\u0000\u0000"+
		"\u0003.\u0001\u0000\u0000\u0000\u00053\u0001\u0000\u0000\u0000\u00078"+
		"\u0001\u0000\u0000\u0000\t=\u0001\u0000\u0000\u0000\u000bD\u0001\u0000"+
		"\u0000\u0000\rL\u0001\u0000\u0000\u0000\u000fQ\u0001\u0000\u0000\u0000"+
		"\u0011V\u0001\u0000\u0000\u0000\u0013a\u0001\u0000\u0000\u0000\u0015j"+
		"\u0001\u0000\u0000\u0000\u0017q\u0001\u0000\u0000\u0000\u0019z\u0001\u0000"+
		"\u0000\u0000\u001b~\u0001\u0000\u0000\u0000\u001d\u0081\u0001\u0000\u0000"+
		"\u0000\u001f\u0083\u0001\u0000\u0000\u0000!\u0085\u0001\u0000\u0000\u0000"+
		"#\u0087\u0001\u0000\u0000\u0000%\u0092\u0001\u0000\u0000\u0000\'\u009a"+
		"\u0001\u0000\u0000\u0000)*\u0005r\u0000\u0000*+\u0005u\u0000\u0000+,\u0005"+
		"l\u0000\u0000,-\u0005e\u0000\u0000-\u0002\u0001\u0000\u0000\u0000./\u0005"+
		"w\u0000\u0000/0\u0005h\u0000\u000001\u0005e\u0000\u000012\u0005n\u0000"+
		"\u00002\u0004\u0001\u0000\u0000\u000034\u0005t\u0000\u000045\u0005h\u0000"+
		"\u000056\u0005e\u0000\u000067\u0005n\u0000\u00007\u0006\u0001\u0000\u0000"+
		"\u000089\u0005f\u0000\u00009:\u0005l\u0000\u0000:;\u0005a\u0000\u0000"+
		";<\u0005g\u0000\u0000<\b\u0001\u0000\u0000\u0000=>\u0005s\u0000\u0000"+
		">?\u0005e\u0000\u0000?@\u0005n\u0000\u0000@A\u0005d\u0000\u0000AB\u0005"+
		"e\u0000\u0000BC\u0005r\u0000\u0000C\n\u0001\u0000\u0000\u0000DE\u0005"+
		"s\u0000\u0000EF\u0005u\u0000\u0000FG\u0005b\u0000\u0000GH\u0005j\u0000"+
		"\u0000HI\u0005e\u0000\u0000IJ\u0005c\u0000\u0000JK\u0005t\u0000\u0000"+
		"K\f\u0001\u0000\u0000\u0000LM\u0005b\u0000\u0000MN\u0005o\u0000\u0000"+
		"NO\u0005d\u0000\u0000OP\u0005y\u0000\u0000P\u000e\u0001\u0000\u0000\u0000"+
		"QR\u0005l\u0000\u0000RS\u0005i\u0000\u0000ST\u0005n\u0000\u0000TU\u0005"+
		"k\u0000\u0000U\u0010\u0001\u0000\u0000\u0000VW\u0005a\u0000\u0000WX\u0005"+
		"t\u0000\u0000XY\u0005t\u0000\u0000YZ\u0005a\u0000\u0000Z[\u0005c\u0000"+
		"\u0000[\\\u0005h\u0000\u0000\\]\u0005m\u0000\u0000]^\u0005e\u0000\u0000"+
		"^_\u0005n\u0000\u0000_`\u0005t\u0000\u0000`\u0012\u0001\u0000\u0000\u0000"+
		"ab\u0005c\u0000\u0000bc\u0005o\u0000\u0000cd\u0005n\u0000\u0000de\u0005"+
		"t\u0000\u0000ef\u0005a\u0000\u0000fg\u0005i\u0000\u0000gh\u0005n\u0000"+
		"\u0000hi\u0005s\u0000\u0000i\u0014\u0001\u0000\u0000\u0000jk\u0005e\u0000"+
		"\u0000kl\u0005q\u0000\u0000lm\u0005u\u0000\u0000mn\u0005a\u0000\u0000"+
		"no\u0005l\u0000\u0000op\u0005s\u0000\u0000p\u0016\u0001\u0000\u0000\u0000"+
		"qr\u0005e\u0000\u0000rs\u0005n\u0000\u0000st\u0005d\u0000\u0000tu\u0005"+
		"s\u0000\u0000uv\u0005w\u0000\u0000vw\u0005i\u0000\u0000wx\u0005t\u0000"+
		"\u0000xy\u0005h\u0000\u0000y\u0018\u0001\u0000\u0000\u0000z{\u0005a\u0000"+
		"\u0000{|\u0005n\u0000\u0000|}\u0005d\u0000\u0000}\u001a\u0001\u0000\u0000"+
		"\u0000~\u007f\u0005o\u0000\u0000\u007f\u0080\u0005r\u0000\u0000\u0080"+
		"\u001c\u0001\u0000\u0000\u0000\u0081\u0082\u0005{\u0000\u0000\u0082\u001e"+
		"\u0001\u0000\u0000\u0000\u0083\u0084\u0005}\u0000\u0000\u0084 \u0001\u0000"+
		"\u0000\u0000\u0085\u0086\u0005;\u0000\u0000\u0086\"\u0001\u0000\u0000"+
		"\u0000\u0087\u008d\u0005\"\u0000\u0000\u0088\u008c\b\u0000\u0000\u0000"+
		"\u0089\u008a\u0005\\\u0000\u0000\u008a\u008c\t\u0000\u0000\u0000\u008b"+
		"\u0088\u0001\u0000\u0000\u0000\u008b\u0089\u0001\u0000\u0000\u0000\u008c"+
		"\u008f\u0001\u0000\u0000\u0000\u008d\u008b\u0001\u0000\u0000\u0000\u008d"+
		"\u008e\u0001\u0000\u0000\u0000\u008e\u0090\u0001\u0000\u0000\u0000\u008f"+
		"\u008d\u0001\u0000\u0000\u0000\u0090\u0091\u0005\"\u0000\u0000\u0091$"+
		"\u0001\u0000\u0000\u0000\u0092\u0096\u0007\u0001\u0000\u0000\u0093\u0095"+
		"\u0007\u0002\u0000\u0000\u0094\u0093\u0001\u0000\u0000\u0000\u0095\u0098"+
		"\u0001\u0000\u0000\u0000\u0096\u0094\u0001\u0000\u0000\u0000\u0096\u0097"+
		"\u0001\u0000\u0000\u0000\u0097&\u0001\u0000\u0000\u0000\u0098\u0096\u0001"+
		"\u0000\u0000\u0000\u0099\u009b\u0007\u0003\u0000\u0000\u009a\u0099\u0001"+
		"\u0000\u0000\u0000\u009b\u009c\u0001\u0000\u0000\u0000\u009c\u009a\u0001"+
		"\u0000\u0000\u0000\u009c\u009d\u0001\u0000\u0000\u0000\u009d\u009e\u0001"+
		"\u0000\u0000\u0000\u009e\u009f\u0006\u0013\u0000\u0000\u009f(\u0001\u0000"+
		"\u0000\u0000\u0005\u0000\u008b\u008d\u0096\u009c\u0001\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}