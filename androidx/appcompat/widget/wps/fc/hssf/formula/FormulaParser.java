package androidx.appcompat.widget.wps.fc.hssf.formula;

import a.a;
import a.j;
import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.FunctionMetadata;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.FunctionMetadataRegistry;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AbstractFunctionPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AddPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Area3DPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AreaPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.ArrayPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AttrPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.BoolPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.ConcatPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.DividePtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.EqualPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.ErrPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.FuncPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.FuncVarPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.GreaterEqualPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.GreaterThanPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.IntPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.LessEqualPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.LessThanPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.MemAreaPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.MemFuncPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.MissingArgPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.MultiplyPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.NamePtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.NameXPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.NotEqualPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.NumberPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.OperandPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.OperationPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.ParenthesisPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.PercentPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.PowerPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.RangePtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ref3DPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.RefPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.StringPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.SubtractPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.UnaryMinusPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.UnaryPlusPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.UnionPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.ValueOperatorPtg;
import androidx.appcompat.widget.wps.fc.ss.SpreadsheetVersion;
import androidx.appcompat.widget.wps.fc.ss.util.AreaReference;
import androidx.appcompat.widget.wps.fc.ss.util.CellReference;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class FormulaParser {
    private static final Pattern CELL_REF_PATTERN = Pattern.compile("(\\$?[A-Za-z]+)?(\\$?[0-9]+)?");
    private static char TAB = '\t';
    private FormulaParsingWorkbook _book;
    private final int _formulaLength;
    private final String _formulaString;
    private int _pointer = 0;
    private ParseNode _rootNode;
    private int _sheetIndex;
    private SpreadsheetVersion _ssVersion;
    private char look;

    public static final class Identifier {
        private final boolean _isQuoted;
        private final String _name;

        public Identifier(String str, boolean z10) {
            this._name = str;
            this._isQuoted = z10;
        }

        public String getName() {
            return this._name;
        }

        public boolean isQuoted() {
            return this._isQuoted;
        }

        public String toString() {
            String str;
            StringBuffer stringBuffer = new StringBuffer(64);
            d.h(Identifier.class, stringBuffer, " [");
            if (this._isQuoted) {
                str = "'";
                stringBuffer.append("'");
                stringBuffer.append(this._name);
            } else {
                str = this._name;
            }
            stringBuffer.append(str);
            stringBuffer.append("]");
            return stringBuffer.toString();
        }
    }

    public static final class SheetIdentifier {
        private final String _bookName;
        private final Identifier _sheetIdentifier;

        public SheetIdentifier(String str, Identifier identifier) {
            this._bookName = str;
            this._sheetIdentifier = identifier;
        }

        public String getBookName() {
            return this._bookName;
        }

        public Identifier getSheetIdentifier() {
            return this._sheetIdentifier;
        }

        public String toString() {
            String name;
            StringBuffer stringBuffer = new StringBuffer(64);
            d.h(SheetIdentifier.class, stringBuffer, " [");
            if (this._bookName != null) {
                stringBuffer.append(" [");
                stringBuffer.append(this._sheetIdentifier.getName());
                stringBuffer.append("]");
            }
            if (this._sheetIdentifier.isQuoted()) {
                name = "'";
                stringBuffer.append("'");
                stringBuffer.append(this._sheetIdentifier.getName());
            } else {
                name = this._sheetIdentifier.getName();
            }
            stringBuffer.append(name);
            stringBuffer.append("]");
            return stringBuffer.toString();
        }
    }

    public static final class SimpleRangePart {
        private final String _rep;
        private final Type _type;

        public enum Type {
            CELL,
            ROW,
            COLUMN;

            public static Type get(boolean z10, boolean z11) {
                if (z10) {
                    return z11 ? CELL : COLUMN;
                }
                if (z11) {
                    return ROW;
                }
                throw new IllegalArgumentException("must have either letters or numbers");
            }
        }

        public SimpleRangePart(String str, boolean z10, boolean z11) {
            this._rep = str;
            this._type = Type.get(z10, z11);
        }

        public CellReference getCellReference() {
            if (this._type == Type.CELL) {
                return new CellReference(this._rep);
            }
            throw new IllegalStateException("Not applicable to this type");
        }

        public String getRep() {
            return this._rep;
        }

        public boolean isCell() {
            return this._type == Type.CELL;
        }

        public boolean isColumn() {
            return this._type == Type.COLUMN;
        }

        public boolean isCompatibleForArea(SimpleRangePart simpleRangePart) {
            return this._type == simpleRangePart._type;
        }

        public boolean isRow() {
            return this._type == Type.ROW;
        }

        public boolean isRowOrColumn() {
            return this._type != Type.CELL;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append(SimpleRangePart.class.getName());
            sb2.append(" [");
            return d.e(sb2, this._rep, "]");
        }
    }

    private FormulaParser(String str, FormulaParsingWorkbook formulaParsingWorkbook, int i10) {
        this._formulaString = str;
        this._book = formulaParsingWorkbook;
        this._ssVersion = formulaParsingWorkbook == null ? SpreadsheetVersion.EXCEL97 : formulaParsingWorkbook.getSpreadsheetVersion();
        this._formulaLength = str.length();
        this._sheetIndex = i10;
    }

    private ParseNode[] Arguments() {
        ArrayList arrayList = new ArrayList(2);
        SkipWhite();
        if (this.look == ')') {
            return ParseNode.EMPTY_ARRAY;
        }
        while (true) {
            boolean z10 = true;
            while (true) {
                SkipWhite();
                if (isArgumentDelimiter(this.look)) {
                    break;
                }
                arrayList.add(comparisonExpression());
                SkipWhite();
                if (!isArgumentDelimiter(this.look)) {
                    throw expected("',' or ')'");
                }
                z10 = false;
            }
            if (z10) {
                arrayList.add(new ParseNode(MissingArgPtg.instance));
            }
            if (this.look == ')') {
                ParseNode[] parseNodeArr = new ParseNode[arrayList.size()];
                arrayList.toArray(parseNodeArr);
                return parseNodeArr;
            }
            Match(',');
        }
    }

    private void GetChar() {
        int i10 = this._pointer;
        int i11 = this._formulaLength;
        if (i10 > i11) {
            throw new RuntimeException("too far");
        }
        this.look = i10 < i11 ? this._formulaString.charAt(i10) : (char) 0;
        this._pointer++;
    }

    private String GetNum() {
        StringBuffer stringBuffer = new StringBuffer();
        while (IsDigit(this.look)) {
            stringBuffer.append(this.look);
            GetChar();
        }
        if (stringBuffer.length() == 0) {
            return null;
        }
        return stringBuffer.toString();
    }

    private static boolean IsAlpha(char c4) {
        return Character.isLetter(c4) || c4 == '$' || c4 == '_';
    }

    private static boolean IsDigit(char c4) {
        return Character.isDigit(c4);
    }

    private static boolean IsWhite(char c4) {
        return c4 == ' ' || c4 == TAB;
    }

    private void Match(char c4) {
        if (this.look == c4) {
            GetChar();
            return;
        }
        throw expected("'" + c4 + "'");
    }

    private void SkipWhite() {
        while (IsWhite(this.look)) {
            GetChar();
        }
    }

    private ParseNode Term() {
        ValueOperatorPtg valueOperatorPtg;
        ParseNode parseNodePowerFactor = powerFactor();
        while (true) {
            SkipWhite();
            char c4 = this.look;
            if (c4 == '*') {
                Match('*');
                valueOperatorPtg = MultiplyPtg.instance;
            } else {
                if (c4 != '/') {
                    return parseNodePowerFactor;
                }
                Match('/');
                valueOperatorPtg = DividePtg.instance;
            }
            parseNodePowerFactor = new ParseNode(valueOperatorPtg, parseNodePowerFactor, powerFactor());
        }
    }

    private ParseNode additiveExpression() {
        ValueOperatorPtg valueOperatorPtg;
        ParseNode parseNodeTerm = Term();
        while (true) {
            SkipWhite();
            char c4 = this.look;
            if (c4 == '+') {
                Match('+');
                valueOperatorPtg = AddPtg.instance;
            } else {
                if (c4 != '-') {
                    return parseNodeTerm;
                }
                Match('-');
                valueOperatorPtg = SubtractPtg.instance;
            }
            parseNodeTerm = new ParseNode(valueOperatorPtg, parseNodeTerm, Term());
        }
    }

    private static ParseNode augmentWithMemPtg(ParseNode parseNode) {
        return new ParseNode(needsMemFunc(parseNode) ? new MemFuncPtg(parseNode.getEncodedSize()) : new MemAreaPtg(parseNode.getEncodedSize()), parseNode);
    }

    private void checkRowLengths(Object[][] objArr, int i10) {
        for (int i11 = 0; i11 < objArr.length; i11++) {
            int length = objArr[i11].length;
            if (length != i10) {
                StringBuilder sbJ = a.j("Array row ", i11, " has length ", length, " but row 0 has length ");
                sbJ.append(i10);
                throw new FormulaParseException(sbJ.toString());
            }
        }
    }

    private static void checkValidRangeOperand(String str, int i10, ParseNode parseNode) {
        if (isValidRangeOperand(parseNode)) {
            return;
        }
        throw new FormulaParseException("The " + str + " of the range operator ':' at position " + i10 + " is not a proper reference.");
    }

    private ParseNode comparisonExpression() {
        ParseNode parseNodeConcatExpression = concatExpression();
        while (true) {
            SkipWhite();
            switch (this.look) {
                case '<':
                case '=':
                case '>':
                    parseNodeConcatExpression = new ParseNode(getComparisonToken(), parseNodeConcatExpression, concatExpression());
                    break;
                default:
                    return parseNodeConcatExpression;
            }
        }
    }

    private ParseNode concatExpression() {
        ParseNode parseNodeAdditiveExpression = additiveExpression();
        while (true) {
            SkipWhite();
            if (this.look != '&') {
                return parseNodeAdditiveExpression;
            }
            Match('&');
            parseNodeAdditiveExpression = new ParseNode(ConcatPtg.instance, parseNodeAdditiveExpression, additiveExpression());
        }
    }

    private static Double convertArrayNumber(Ptg ptg, boolean z10) {
        double value;
        if (ptg instanceof IntPtg) {
            value = ((IntPtg) ptg).getValue();
        } else {
            if (!(ptg instanceof NumberPtg)) {
                throw new RuntimeException("Unexpected ptg (" + ptg.getClass().getName() + ")");
            }
            value = ((NumberPtg) ptg).getValue();
        }
        if (!z10) {
            value = -value;
        }
        return new Double(value);
    }

    private static AreaReference createAreaRef(SimpleRangePart simpleRangePart, SimpleRangePart simpleRangePart2) {
        if (simpleRangePart.isCompatibleForArea(simpleRangePart2)) {
            if (simpleRangePart.isRow()) {
                return AreaReference.getWholeRow(simpleRangePart.getRep(), simpleRangePart2.getRep());
            }
            return simpleRangePart.isColumn() ? AreaReference.getWholeColumn(simpleRangePart.getRep(), simpleRangePart2.getRep()) : new AreaReference(simpleRangePart.getCellReference(), simpleRangePart2.getCellReference());
        }
        StringBuilder sb2 = new StringBuilder("has incompatible parts: '");
        sb2.append(simpleRangePart.getRep());
        sb2.append("' and '");
        throw new FormulaParseException(d.e(sb2, simpleRangePart2.getRep(), "'."));
    }

    private ParseNode createAreaRefParseNode(SheetIdentifier sheetIdentifier, SimpleRangePart simpleRangePart, SimpleRangePart simpleRangePart2) {
        int externalSheetIndex;
        Ptg areaPtg;
        if (sheetIdentifier == null) {
            externalSheetIndex = Integer.MIN_VALUE;
        } else {
            String name = sheetIdentifier.getSheetIdentifier().getName();
            externalSheetIndex = sheetIdentifier.getBookName() == null ? this._book.getExternalSheetIndex(name) : this._book.getExternalSheetIndex(sheetIdentifier.getBookName(), name);
        }
        if (simpleRangePart2 == null) {
            CellReference cellReference = simpleRangePart.getCellReference();
            areaPtg = sheetIdentifier == null ? new RefPtg(cellReference) : new Ref3DPtg(cellReference, externalSheetIndex);
        } else {
            AreaReference areaReferenceCreateAreaRef = createAreaRef(simpleRangePart, simpleRangePart2);
            areaPtg = sheetIdentifier == null ? new AreaPtg(areaReferenceCreateAreaRef) : new Area3DPtg(areaReferenceCreateAreaRef, externalSheetIndex);
        }
        return new ParseNode(areaPtg);
    }

    private RuntimeException expected(String str) {
        String strE;
        if (this.look != '=' || this._formulaString.substring(0, this._pointer - 1).trim().length() >= 1) {
            strE = "Parse error near char " + (this._pointer - 1) + " '" + this.look + "' in specified formula '" + this._formulaString + "'. Expected " + str;
        } else {
            strE = d.e(new StringBuilder("The specified formula '"), this._formulaString, "' starts with an equals sign which is not allowed.");
        }
        return new FormulaParseException(strE);
    }

    private ParseNode function(String str) {
        Ptg ptgCreatePtg;
        if (AbstractFunctionPtg.isBuiltInFunctionName(str)) {
            ptgCreatePtg = null;
        } else {
            FormulaParsingWorkbook formulaParsingWorkbook = this._book;
            if (formulaParsingWorkbook == null) {
                throw new IllegalStateException(androidx.appcompat.widget.wps.fc.codec.a.i("Need book to evaluate name '", str, "'"));
            }
            EvaluationName name = formulaParsingWorkbook.getName(str, this._sheetIndex);
            if (name == null) {
                ptgCreatePtg = this._book.getNameXPtg(str);
                if (ptgCreatePtg == null) {
                    throw new FormulaParseException(androidx.appcompat.widget.wps.fc.codec.a.i("Name '", str, "' is completely unknown in the current workbook"));
                }
            } else {
                if (!name.isFunctionName()) {
                    throw new FormulaParseException(androidx.appcompat.widget.wps.fc.codec.a.i("Attempt to use name '", str, "' as a function, but defined name in workbook does not refer to a function"));
                }
                ptgCreatePtg = name.createPtg();
            }
        }
        Match('(');
        ParseNode[] parseNodeArrArguments = Arguments();
        Match(')');
        return getFunction(str, ptgCreatePtg, parseNodeArrArguments);
    }

    private Ptg getComparisonToken() {
        char c4 = this.look;
        if (c4 == '=') {
            Match(c4);
            return EqualPtg.instance;
        }
        boolean z10 = c4 == '>';
        Match(c4);
        char c10 = this.look;
        if (z10) {
            if (c10 != '=') {
                return GreaterThanPtg.instance;
            }
            Match('=');
            return GreaterEqualPtg.instance;
        }
        if (c10 == '=') {
            Match('=');
            return LessEqualPtg.instance;
        }
        if (c10 != '>') {
            return LessThanPtg.instance;
        }
        Match('>');
        return NotEqualPtg.instance;
    }

    private ParseNode getFunction(String str, Ptg ptg, ParseNode[] parseNodeArr) {
        FunctionMetadata functionByName = FunctionMetadataRegistry.getFunctionByName(str.toUpperCase());
        int length = parseNodeArr.length;
        if (functionByName == null) {
            if (ptg == null) {
                throw new IllegalStateException("NamePtg must be supplied for external functions");
            }
            int i10 = length + 1;
            ParseNode[] parseNodeArr2 = new ParseNode[i10];
            parseNodeArr2[0] = new ParseNode(ptg);
            System.arraycopy(parseNodeArr, 0, parseNodeArr2, 1, length);
            return new ParseNode(FuncVarPtg.create(str, i10), parseNodeArr2);
        }
        if (ptg != null) {
            throw new IllegalStateException("NamePtg no applicable to internal functions");
        }
        boolean z10 = !functionByName.hasFixedArgsLength();
        int index = functionByName.getIndex();
        if (index == 4 && parseNodeArr.length == 1) {
            return new ParseNode(AttrPtg.getSumSingle(), parseNodeArr);
        }
        validateNumArgs(parseNodeArr.length, functionByName);
        return new ParseNode(z10 ? FuncVarPtg.create(str, length) : FuncPtg.create(index), parseNodeArr);
    }

    private static Ptg getNumberPtgFromString(String str, String str2, String str3) {
        StringBuffer stringBuffer = new StringBuffer();
        if (str2 == null) {
            stringBuffer.append(str);
            if (str3 != null) {
                stringBuffer.append('E');
                stringBuffer.append(str3);
            }
            String string = stringBuffer.toString();
            try {
                int i10 = Integer.parseInt(string);
                return IntPtg.isInRange(i10) ? new IntPtg(i10) : new NumberPtg(string);
            } catch (NumberFormatException unused) {
                return new NumberPtg(string);
            }
        }
        if (str != null) {
            stringBuffer.append(str);
        }
        stringBuffer.append('.');
        stringBuffer.append(str2);
        if (str3 != null) {
            stringBuffer.append('E');
            stringBuffer.append(str3);
        }
        return new NumberPtg(stringBuffer.toString());
    }

    private Ptg[] getRPNPtg(int i10) {
        new OperandClassTransformer(i10).transformFormula(this._rootNode);
        return ParseNode.toTokenArray(this._rootNode);
    }

    private static boolean isArgumentDelimiter(char c4) {
        return c4 == ',' || c4 == ')';
    }

    private static boolean isUnquotedSheetNameChar(char c4) {
        return Character.isLetterOrDigit(c4) || c4 == '.' || c4 == '_';
    }

    private boolean isValidCellReference(String str) {
        boolean z10 = CellReference.classifyCellReference(str, this._ssVersion) == CellReference.NameType.CELL;
        if (!z10) {
            return z10;
        }
        if (!(FunctionMetadataRegistry.getFunctionByName(str.toUpperCase()) != null)) {
            return z10;
        }
        int i10 = this._pointer;
        resetPointer(str.length() + i10);
        SkipWhite();
        boolean z11 = this.look != '(';
        resetPointer(i10);
        return z11;
    }

    private static boolean isValidDefinedNameChar(char c4) {
        return Character.isLetterOrDigit(c4) || c4 == '.' || c4 == '?' || c4 == '\\' || c4 == '_';
    }

    private static boolean isValidRangeOperand(ParseNode parseNode) {
        Ptg token = parseNode.getToken();
        if (token instanceof OperandPtg) {
            return true;
        }
        if (token instanceof AbstractFunctionPtg) {
            return ((AbstractFunctionPtg) token).getDefaultOperandClass() == 0;
        }
        if (token instanceof ValueOperatorPtg) {
            return false;
        }
        if (token instanceof OperationPtg) {
            return true;
        }
        if (token instanceof ParenthesisPtg) {
            return isValidRangeOperand(parseNode.getChildren()[0]);
        }
        return token == ErrPtg.REF_INVALID;
    }

    private static boolean needsMemFunc(ParseNode parseNode) {
        Ptg token = parseNode.getToken();
        if ((token instanceof AbstractFunctionPtg) || (token instanceof ExternSheetReferenceToken) || (token instanceof NamePtg) || (token instanceof NameXPtg)) {
            return true;
        }
        boolean z10 = token instanceof OperationPtg;
        if (!z10 && !(token instanceof ParenthesisPtg)) {
            return !(token instanceof OperandPtg) && z10;
        }
        for (ParseNode parseNode2 : parseNode.getChildren()) {
            if (needsMemFunc(parseNode2)) {
                return true;
            }
        }
        return false;
    }

    private void parse() {
        this._pointer = 0;
        GetChar();
        this._rootNode = unionExpression();
        if (this._pointer > this._formulaLength) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("Unused input [");
        sb2.append(this._formulaString.substring(this._pointer - 1));
        sb2.append("] after attempting to parse the formula [");
        throw new FormulaParseException(d.e(sb2, this._formulaString, "]"));
    }

    public static Ptg[] parse(String str, FormulaParsingWorkbook formulaParsingWorkbook, int i10, int i11) {
        FormulaParser formulaParser = new FormulaParser(str, formulaParsingWorkbook, i11);
        formulaParser.parse();
        return formulaParser.getRPNPtg(i10);
    }

    private ParseNode parseArray() {
        ArrayList arrayList = new ArrayList();
        while (true) {
            arrayList.add(parseArrayRow());
            char c4 = this.look;
            if (c4 == '}') {
                Object[][] objArr = new Object[arrayList.size()][];
                arrayList.toArray(objArr);
                checkRowLengths(objArr, objArr[0].length);
                return new ParseNode(new ArrayPtg(objArr));
            }
            if (c4 != ';') {
                throw expected("'}' or ';'");
            }
            Match(';');
        }
    }

    private Object parseArrayItem() {
        SkipWhite();
        char c4 = this.look;
        if (c4 == '\"') {
            return parseStringLiteral();
        }
        if (c4 == '#') {
            return y1.a.b(parseErrorLiteral());
        }
        if (c4 != '-') {
            return (c4 == 'F' || c4 == 'T' || c4 == 'f' || c4 == 't') ? parseBooleanLiteral() : convertArrayNumber(parseNumber(), true);
        }
        Match('-');
        SkipWhite();
        return convertArrayNumber(parseNumber(), false);
    }

    private Object[] parseArrayRow() {
        char c4;
        ArrayList arrayList = new ArrayList();
        while (true) {
            arrayList.add(parseArrayItem());
            SkipWhite();
            c4 = this.look;
            if (c4 != ',') {
                break;
            }
            Match(',');
        }
        if (c4 != ';' && c4 != '}') {
            throw expected("'}' or ','");
        }
        Object[] objArr = new Object[arrayList.size()];
        arrayList.toArray(objArr);
        return objArr;
    }

    private Boolean parseBooleanLiteral() {
        String unquotedIdentifier = parseUnquotedIdentifier();
        if ("TRUE".equalsIgnoreCase(unquotedIdentifier)) {
            return Boolean.TRUE;
        }
        if ("FALSE".equalsIgnoreCase(unquotedIdentifier)) {
            return Boolean.FALSE;
        }
        throw expected("'TRUE' or 'FALSE'");
    }

    private int parseErrorLiteral() {
        Match('#');
        String upperCase = parseUnquotedIdentifier().toUpperCase();
        if (upperCase == null) {
            throw expected("remainder of error constant literal");
        }
        char cCharAt = upperCase.charAt(0);
        if (cCharAt == 'D') {
            if (!upperCase.equals("DIV")) {
                throw expected("#DIV/0!");
            }
            Match('/');
            Match('0');
            Match('!');
            return 7;
        }
        if (cCharAt != 'N') {
            if (cCharAt == 'R') {
                if (!upperCase.equals("REF")) {
                    throw expected("#REF!");
                }
                Match('!');
                return 23;
            }
            if (cCharAt != 'V') {
                throw expected("#VALUE!, #REF!, #DIV/0!, #NAME?, #NUM!, #NULL! or #N/A");
            }
            if (!upperCase.equals("VALUE")) {
                throw expected("#VALUE!");
            }
            Match('!');
            return 15;
        }
        if (upperCase.equals("NAME")) {
            Match('?');
            return 29;
        }
        if (upperCase.equals("NUM")) {
            Match('!');
            return 36;
        }
        if (upperCase.equals("NULL")) {
            Match('!');
            return 0;
        }
        if (!upperCase.equals("N")) {
            throw expected("#NAME?, #NUM!, #NULL! or #N/A");
        }
        Match('/');
        char c4 = this.look;
        if (c4 != 'A' && c4 != 'a') {
            throw expected("#N/A");
        }
        Match(c4);
        return 42;
    }

    private ParseNode parseNonRange(int i10) {
        resetPointer(i10);
        if (Character.isDigit(this.look)) {
            return new ParseNode(parseNumber());
        }
        if (this.look == '\"') {
            return new ParseNode(new StringPtg(parseStringLiteral()));
        }
        StringBuilder sb2 = new StringBuilder();
        if (!Character.isLetter(this.look) && this.look != '_') {
            throw expected("number, string, or defined name");
        }
        while (isValidDefinedNameChar(this.look)) {
            sb2.append(this.look);
            GetChar();
        }
        SkipWhite();
        String string = sb2.toString();
        if (this.look == '(') {
            return function(string);
        }
        if (string.equalsIgnoreCase("TRUE") || string.equalsIgnoreCase("FALSE")) {
            return new ParseNode(BoolPtg.valueOf(string.equalsIgnoreCase("TRUE")));
        }
        FormulaParsingWorkbook formulaParsingWorkbook = this._book;
        if (formulaParsingWorkbook == null) {
            throw new IllegalStateException(androidx.appcompat.widget.wps.fc.codec.a.i("Need book to evaluate name '", string, "'"));
        }
        EvaluationName name = formulaParsingWorkbook.getName(string, this._sheetIndex);
        if (name == null) {
            throw new FormulaParseException(androidx.appcompat.widget.wps.fc.codec.a.i("Specified named range '", string, "' does not exist in the current workbook."));
        }
        if (name.isRange()) {
            return new ParseNode(name.createPtg());
        }
        throw new FormulaParseException(androidx.appcompat.widget.wps.fc.codec.a.i("Specified name '", string, "' is not a range as expected."));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    private Ptg parseNumber() {
        String strGetNum;
        String str;
        String strGetNum2;
        String strGetNum3 = GetNum();
        String strConcat = null;
        if (this.look == '.') {
            GetChar();
            strGetNum = GetNum();
        } else {
            strGetNum = null;
        }
        if (this.look == 'E') {
            GetChar();
            char c4 = this.look;
            if (c4 == '+') {
                GetChar();
            } else {
                if (c4 == '-') {
                    GetChar();
                    str = "-";
                }
                strGetNum2 = GetNum();
                if (strGetNum2 != null) {
                    throw expected("Integer");
                }
                strConcat = str.concat(strGetNum2);
            }
            str = "";
            strGetNum2 = GetNum();
            if (strGetNum2 != null) {
                throw expected("Integer");
            }
            strConcat = str.concat(strGetNum2);
        }
        if (strGetNum3 == null && strGetNum == null) {
            throw expected("Integer");
        }
        return getNumberPtgFromString(strGetNum3, strGetNum, strConcat);
    }

    private ParseNode parseRangeExpression() {
        ParseNode rangeable = parseRangeable();
        boolean z10 = false;
        while (this.look == ':') {
            int i10 = this._pointer;
            GetChar();
            ParseNode rangeable2 = parseRangeable();
            checkValidRangeOperand("LHS", i10, rangeable);
            checkValidRangeOperand("RHS", i10, rangeable2);
            rangeable = new ParseNode(RangePtg.instance, new ParseNode[]{rangeable, rangeable2});
            z10 = true;
        }
        return z10 ? augmentWithMemPtg(rangeable) : rangeable;
    }

    private ParseNode parseRangeable() {
        char c4;
        String str;
        SkipWhite();
        int i10 = this._pointer;
        SheetIdentifier sheetName = parseSheetName();
        if (sheetName == null) {
            resetPointer(i10);
        } else {
            SkipWhite();
            i10 = this._pointer;
        }
        SimpleRangePart simpleRangePart = parseSimpleRangePart();
        if (simpleRangePart == null) {
            if (sheetName == null) {
                return parseNonRange(i10);
            }
            if (this.look == '#') {
                return new ParseNode(ErrPtg.valueOf(parseErrorLiteral()));
            }
            throw new FormulaParseException(j.j(new StringBuilder("Cell reference expected after sheet name at index "), this._pointer, "."));
        }
        boolean zIsWhite = IsWhite(this.look);
        if (zIsWhite) {
            SkipWhite();
        }
        char c10 = this.look;
        if (c10 == ':') {
            int i11 = this._pointer;
            GetChar();
            SkipWhite();
            SimpleRangePart simpleRangePart2 = parseSimpleRangePart();
            SimpleRangePart simpleRangePart3 = (simpleRangePart2 == null || simpleRangePart.isCompatibleForArea(simpleRangePart2)) ? simpleRangePart2 : null;
            if (simpleRangePart3 != null) {
                return createAreaRefParseNode(sheetName, simpleRangePart, simpleRangePart3);
            }
            resetPointer(i11);
            if (simpleRangePart.isCell()) {
                return createAreaRefParseNode(sheetName, simpleRangePart, simpleRangePart3);
            }
            if (sheetName == null) {
                str = "";
            } else {
                str = "'" + sheetName.getSheetIdentifier().getName() + '!';
            }
            throw new FormulaParseException(d.e(a.h(str), simpleRangePart.getRep(), "' is not a proper reference."));
        }
        if (c10 != '.') {
            if (simpleRangePart.isCell() && isValidCellReference(simpleRangePart.getRep())) {
                return createAreaRefParseNode(sheetName, simpleRangePart, null);
            }
            if (sheetName == null) {
                return parseNonRange(i10);
            }
            throw new FormulaParseException(j.j(new StringBuilder("Second part of cell reference expected after sheet name at index "), this._pointer, "."));
        }
        GetChar();
        int i12 = 1;
        while (true) {
            c4 = this.look;
            if (c4 != '.') {
                break;
            }
            i12++;
            GetChar();
        }
        boolean zIsWhite2 = IsWhite(c4);
        SkipWhite();
        SimpleRangePart simpleRangePart4 = parseSimpleRangePart();
        String strSubstring = this._formulaString.substring(i10 - 1, this._pointer - 1);
        if (simpleRangePart4 == null) {
            if (sheetName == null) {
                return parseNonRange(i10);
            }
            throw new FormulaParseException(j.j(new StringBuilder("Complete area reference expected after sheet name at index "), this._pointer, "."));
        }
        if (zIsWhite || zIsWhite2) {
            if (simpleRangePart.isRowOrColumn() || simpleRangePart4.isRowOrColumn()) {
                throw new FormulaParseException(androidx.appcompat.widget.wps.fc.codec.a.i("Dotted range (full row or column) expression '", strSubstring, "' must not contain whitespace."));
            }
            return createAreaRefParseNode(sheetName, simpleRangePart, simpleRangePart4);
        }
        if (i12 == 1 && simpleRangePart.isRow() && simpleRangePart4.isRow()) {
            return parseNonRange(i10);
        }
        if ((simpleRangePart.isRowOrColumn() || simpleRangePart4.isRowOrColumn()) && i12 != 2) {
            throw new FormulaParseException(androidx.appcompat.widget.wps.fc.codec.a.i("Dotted range (full row or column) expression '", strSubstring, "' must have exactly 2 dots."));
        }
        return createAreaRefParseNode(sheetName, simpleRangePart, simpleRangePart4);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x0038 A[EDGE_INSN: B:45:0x0038->B:14:0x0038 BREAK  A[LOOP:1: B:16:0x003b->B:46:0x003b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x003b A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004e -> B:14:0x0038). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:26:0x006a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private androidx.appcompat.widget.wps.fc.hssf.formula.FormulaParser.SheetIdentifier parseSheetName() {
        /*
            r9 = this;
            char r0 = r9.look
            r1 = 91
            r2 = 0
            if (r0 != r1) goto L21
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
        Lc:
            r9.GetChar()
            char r1 = r9.look
            r3 = 93
            if (r1 == r3) goto L19
            r0.append(r1)
            goto Lc
        L19:
            r9.GetChar()
            java.lang.String r0 = r0.toString()
            goto L22
        L21:
            r0 = r2
        L22:
            char r1 = r9.look
            r3 = 33
            r4 = 0
            r5 = 39
            if (r1 != r5) goto L6b
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            r1.<init>()
            r9.Match(r5)
            char r6 = r9.look
            r7 = 1
            if (r6 != r5) goto L3a
        L38:
            r6 = 1
            goto L3b
        L3a:
            r6 = 0
        L3b:
            if (r6 != 0) goto L51
            char r8 = r9.look
            r1.append(r8)
            r9.GetChar()
            char r8 = r9.look
            if (r8 != r5) goto L3b
            r9.Match(r5)
            char r6 = r9.look
            if (r6 == r5) goto L3a
            goto L38
        L51:
            androidx.appcompat.widget.wps.fc.hssf.formula.FormulaParser$Identifier r4 = new androidx.appcompat.widget.wps.fc.hssf.formula.FormulaParser$Identifier
            java.lang.String r1 = r1.toString()
            r4.<init>(r1, r7)
            r9.SkipWhite()
            char r1 = r9.look
            if (r1 != r3) goto L6a
            r9.GetChar()
            androidx.appcompat.widget.wps.fc.hssf.formula.FormulaParser$SheetIdentifier r1 = new androidx.appcompat.widget.wps.fc.hssf.formula.FormulaParser$SheetIdentifier
            r1.<init>(r0, r4)
            return r1
        L6a:
            return r2
        L6b:
            r5 = 95
            if (r1 == r5) goto L77
            boolean r1 = java.lang.Character.isLetter(r1)
            if (r1 == 0) goto L76
            goto L77
        L76:
            return r2
        L77:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
        L7c:
            char r5 = r9.look
            boolean r5 = isUnquotedSheetNameChar(r5)
            if (r5 == 0) goto L8d
            char r5 = r9.look
            r1.append(r5)
            r9.GetChar()
            goto L7c
        L8d:
            r9.SkipWhite()
            char r5 = r9.look
            if (r5 != r3) goto La5
            r9.GetChar()
            androidx.appcompat.widget.wps.fc.hssf.formula.FormulaParser$SheetIdentifier r2 = new androidx.appcompat.widget.wps.fc.hssf.formula.FormulaParser$SheetIdentifier
            androidx.appcompat.widget.wps.fc.hssf.formula.FormulaParser$Identifier r3 = new androidx.appcompat.widget.wps.fc.hssf.formula.FormulaParser$Identifier
            java.lang.String r1 = r1.toString()
            r3.<init>(r1, r4)
            r2.<init>(r0, r3)
        La5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.wps.fc.hssf.formula.FormulaParser.parseSheetName():androidx.appcompat.widget.wps.fc.hssf.formula.FormulaParser$SheetIdentifier");
    }

    private ParseNode parseSimpleFactor() {
        char c4;
        SkipWhite();
        char c10 = this.look;
        if (c10 == '\"') {
            return new ParseNode(new StringPtg(parseStringLiteral()));
        }
        if (c10 == '#') {
            return new ParseNode(ErrPtg.valueOf(parseErrorLiteral()));
        }
        if (c10 == '(') {
            Match('(');
            ParseNode parseNodeComparisonExpression = comparisonExpression();
            Match(')');
            return new ParseNode(ParenthesisPtg.instance, parseNodeComparisonExpression);
        }
        if (c10 == '+') {
            Match('+');
            return parseUnary(true);
        }
        if (c10 == '-') {
            Match('-');
            return parseUnary(false);
        }
        if (c10 == '{') {
            Match('{');
            ParseNode array = parseArray();
            Match('}');
            return array;
        }
        if (IsAlpha(c10) || Character.isDigit(this.look) || (c4 = this.look) == '\'' || c4 == '[') {
            return parseRangeExpression();
        }
        if (c4 == '.') {
            return new ParseNode(parseNumber());
        }
        throw expected("cell ref or constant literal");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0073, code lost:
    
        if (r5 <= 65536) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private androidx.appcompat.widget.wps.fc.hssf.formula.FormulaParser.SimpleRangePart parseSimpleRangePart() {
        /*
            r8 = this;
            int r0 = r8._pointer
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r3 = 0
        L6:
            int r4 = r8._formulaLength
            if (r0 >= r4) goto L2b
            java.lang.String r4 = r8._formulaString
            char r4 = r4.charAt(r0)
            boolean r5 = java.lang.Character.isDigit(r4)
            if (r5 == 0) goto L18
            r2 = 1
            goto L28
        L18:
            boolean r5 = java.lang.Character.isLetter(r4)
            if (r5 == 0) goto L20
            r3 = 1
            goto L28
        L20:
            r5 = 36
            if (r4 == r5) goto L28
            r5 = 95
            if (r4 != r5) goto L2b
        L28:
            int r0 = r0 + 1
            goto L6
        L2b:
            int r4 = r8._pointer
            int r5 = r4 + (-1)
            r6 = 0
            if (r0 > r5) goto L33
            return r6
        L33:
            java.lang.String r5 = r8._formulaString
            int r4 = r4 - r1
            java.lang.String r4 = r5.substring(r4, r0)
            java.util.regex.Pattern r5 = androidx.appcompat.widget.wps.fc.hssf.formula.FormulaParser.CELL_REF_PATTERN
            java.util.regex.Matcher r5 = r5.matcher(r4)
            boolean r5 = r5.matches()
            if (r5 != 0) goto L47
            return r6
        L47:
            if (r3 == 0) goto L52
            if (r2 == 0) goto L52
            boolean r5 = r8.isValidCellReference(r4)
            if (r5 != 0) goto L76
            return r6
        L52:
            java.lang.String r5 = ""
            java.lang.String r7 = "$"
            if (r3 == 0) goto L65
            java.lang.String r5 = r4.replace(r7, r5)
            androidx.appcompat.widget.wps.fc.ss.SpreadsheetVersion r7 = r8._ssVersion
            boolean r5 = androidx.appcompat.widget.wps.fc.ss.util.CellReference.isColumnWithnRange(r5, r7)
            if (r5 != 0) goto L76
            return r6
        L65:
            if (r2 == 0) goto L80
            java.lang.String r5 = r4.replace(r7, r5)     // Catch: java.lang.NumberFormatException -> L80
            int r5 = java.lang.Integer.parseInt(r5)     // Catch: java.lang.NumberFormatException -> L80
            if (r5 < r1) goto L80
            r7 = 65536(0x10000, float:9.1835E-41)
            if (r5 <= r7) goto L76
            goto L80
        L76:
            int r0 = r0 + r1
            r8.resetPointer(r0)
            androidx.appcompat.widget.wps.fc.hssf.formula.FormulaParser$SimpleRangePart r0 = new androidx.appcompat.widget.wps.fc.hssf.formula.FormulaParser$SimpleRangePart
            r0.<init>(r4, r3, r2)
            return r0
        L80:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.wps.fc.hssf.formula.FormulaParser.parseSimpleRangePart():androidx.appcompat.widget.wps.fc.hssf.formula.FormulaParser$SimpleRangePart");
    }

    private String parseStringLiteral() {
        Match('\"');
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            if (this.look == '\"') {
                GetChar();
                if (this.look != '\"') {
                    return stringBuffer.toString();
                }
            }
            stringBuffer.append(this.look);
            GetChar();
        }
    }

    private ParseNode parseUnary(boolean z10) {
        boolean z11 = IsDigit(this.look) || this.look == '.';
        ParseNode parseNodePowerFactor = powerFactor();
        if (z11) {
            Ptg token = parseNodePowerFactor.getToken();
            if (token instanceof NumberPtg) {
                return z10 ? parseNodePowerFactor : new ParseNode(new NumberPtg(-((NumberPtg) token).getValue()));
            }
            if (token instanceof IntPtg) {
                return z10 ? parseNodePowerFactor : new ParseNode(new NumberPtg(-((IntPtg) token).getValue()));
            }
        }
        return new ParseNode(z10 ? UnaryPlusPtg.instance : UnaryMinusPtg.instance, parseNodePowerFactor);
    }

    private String parseUnquotedIdentifier() {
        if (this.look == '\'') {
            throw expected("unquoted identifier");
        }
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            if (!Character.isLetterOrDigit(this.look) && this.look != '.') {
                break;
            }
            sb2.append(this.look);
            GetChar();
        }
        if (sb2.length() < 1) {
            return null;
        }
        return sb2.toString();
    }

    private ParseNode percentFactor() {
        ParseNode simpleFactor = parseSimpleFactor();
        while (true) {
            SkipWhite();
            if (this.look != '%') {
                return simpleFactor;
            }
            Match('%');
            simpleFactor = new ParseNode(PercentPtg.instance, simpleFactor);
        }
    }

    private ParseNode powerFactor() {
        ParseNode parseNodePercentFactor = percentFactor();
        while (true) {
            SkipWhite();
            if (this.look != '^') {
                return parseNodePercentFactor;
            }
            Match('^');
            parseNodePercentFactor = new ParseNode(PowerPtg.instance, parseNodePercentFactor, percentFactor());
        }
    }

    private void resetPointer(int i10) {
        this._pointer = i10;
        this.look = i10 <= this._formulaLength ? this._formulaString.charAt(i10 - 1) : (char) 0;
    }

    private ParseNode unionExpression() {
        ParseNode parseNodeComparisonExpression = comparisonExpression();
        boolean z10 = false;
        while (true) {
            SkipWhite();
            if (this.look != ',') {
                break;
            }
            GetChar();
            z10 = true;
            parseNodeComparisonExpression = new ParseNode(UnionPtg.instance, parseNodeComparisonExpression, comparisonExpression());
        }
        return z10 ? augmentWithMemPtg(parseNodeComparisonExpression) : parseNodeComparisonExpression;
    }

    private void validateNumArgs(int i10, FunctionMetadata functionMetadata) {
        StringBuilder sb2;
        FormulaParsingWorkbook formulaParsingWorkbook;
        StringBuilder sbK;
        if (i10 < functionMetadata.getMinParams()) {
            String str = "Too few arguments to function '" + functionMetadata.getName() + "'. ";
            if (functionMetadata.hasFixedArgsLength()) {
                sbK = a.k(str, "Expected ");
                sbK.append(functionMetadata.getMinParams());
            } else {
                sbK = a.k(str, "At least ");
                sbK.append(functionMetadata.getMinParams());
                sbK.append(" were expected");
            }
            throw new FormulaParseException(sbK.toString() + " but got " + i10 + ".");
        }
        int maxParams = (!functionMetadata.hasUnlimitedVarags() || (formulaParsingWorkbook = this._book) == null) ? functionMetadata.getMaxParams() : formulaParsingWorkbook.getSpreadsheetVersion().getMaxFunctionArgs();
        if (i10 > maxParams) {
            String str2 = "Too many arguments to function '" + functionMetadata.getName() + "'. ";
            if (functionMetadata.hasFixedArgsLength()) {
                sb2 = new StringBuilder();
                sb2.append(str2);
                sb2.append("Expected ");
                sb2.append(maxParams);
            } else {
                sb2 = new StringBuilder();
                sb2.append(str2);
                sb2.append("At most ");
                sb2.append(maxParams);
                sb2.append(" were expected");
            }
            throw new FormulaParseException(sb2.toString() + " but got " + i10 + ".");
        }
    }
}
