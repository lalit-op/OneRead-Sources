package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.codec.a;
import androidx.appcompat.widget.wps.fc.hssf.formula.TwoDEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.BlankEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.BoolEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.RefEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.StringEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ErrorConstants;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class Countif extends Fixed2ArgFunction {

    public static final class BooleanMatcher extends MatcherBase {
        private final int _value;

        public BooleanMatcher(boolean z10, CmpOp cmpOp) {
            super(cmpOp);
            this._value = boolToInt(z10);
        }

        private static int boolToInt(boolean z10) {
            return z10 ? 1 : 0;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Countif.MatcherBase
        public String getValueText() {
            return this._value == 1 ? "TRUE" : "FALSE";
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.CountUtils.I_MatchPredicate
        public boolean matches(ValueEval valueEval) {
            if (!(valueEval instanceof StringEval) && (valueEval instanceof BoolEval)) {
                return evaluate(boolToInt(((BoolEval) valueEval).getBooleanValue()) - this._value);
            }
            return false;
        }
    }

    public static final class ErrorMatcher extends MatcherBase {
        private final int _value;

        public ErrorMatcher(int i10, CmpOp cmpOp) {
            super(cmpOp);
            this._value = i10;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Countif.MatcherBase
        public String getValueText() {
            return ErrorConstants.getText(this._value);
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.CountUtils.I_MatchPredicate
        public boolean matches(ValueEval valueEval) {
            if (valueEval instanceof ErrorEval) {
                return evaluate(((ErrorEval) valueEval).getErrorCode() - this._value);
            }
            return false;
        }
    }

    public static abstract class MatcherBase implements CountUtils.I_MatchPredicate {
        private final CmpOp _operator;

        public MatcherBase(CmpOp cmpOp) {
            this._operator = cmpOp;
        }

        public final boolean evaluate(int i10) {
            return this._operator.evaluate(i10);
        }

        public final boolean evaluate(boolean z10) {
            return this._operator.evaluate(z10);
        }

        public final int getCode() {
            return this._operator.getCode();
        }

        public abstract String getValueText();

        public final String toString() {
            StringBuffer stringBuffer = new StringBuffer(64);
            stringBuffer.append(getClass().getName());
            stringBuffer.append(" [");
            stringBuffer.append(this._operator.getRepresentation());
            stringBuffer.append(getValueText());
            stringBuffer.append("]");
            return stringBuffer.toString();
        }
    }

    public static final class NumberMatcher extends MatcherBase {
        private final double _value;

        public NumberMatcher(double d, CmpOp cmpOp) {
            super(cmpOp);
            this._value = d;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Countif.MatcherBase
        public String getValueText() {
            return String.valueOf(this._value);
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.CountUtils.I_MatchPredicate
        public boolean matches(ValueEval valueEval) {
            if (!(valueEval instanceof StringEval)) {
                if (valueEval instanceof NumberEval) {
                    return evaluate(Double.compare(((NumberEval) valueEval).getNumberValue(), this._value));
                }
                return false;
            }
            int code = getCode();
            if (code != 0 && code != 1) {
                return code == 2;
            }
            Double d = OperandResolver.parseDouble(((StringEval) valueEval).getStringValue());
            return d != null && this._value == d.doubleValue();
        }
    }

    public static final class StringMatcher extends MatcherBase {
        private final Pattern _pattern;
        private final String _value;

        public StringMatcher(String str, CmpOp cmpOp) {
            super(cmpOp);
            this._value = str;
            int code = cmpOp.getCode();
            this._pattern = (code == 0 || code == 1 || code == 2) ? getWildCardPattern(str) : null;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:30:0x005b  */
        private static Pattern getWildCardPattern(String str) {
            char cCharAt;
            int length = str.length();
            StringBuffer stringBuffer = new StringBuffer(length);
            int i10 = 0;
            boolean z10 = false;
            while (i10 < length) {
                char cCharAt2 = str.charAt(i10);
                if (cCharAt2 == '$' || cCharAt2 == '.') {
                    stringBuffer.append("\\");
                    stringBuffer.append(cCharAt2);
                } else {
                    if (cCharAt2 == '?') {
                        stringBuffer.append('.');
                    } else if (cCharAt2 == '[') {
                        stringBuffer.append("\\");
                        stringBuffer.append(cCharAt2);
                    } else if (cCharAt2 != '~') {
                        if (cCharAt2 != ']' && cCharAt2 != '^') {
                            switch (cCharAt2) {
                                case '(':
                                case ')':
                                    stringBuffer.append("\\");
                                    break;
                                case '*':
                                    stringBuffer.append(".*");
                                    break;
                            }
                        } else {
                            stringBuffer.append("\\");
                        }
                        stringBuffer.append(cCharAt2);
                    } else {
                        int i11 = i10 + 1;
                        if (i11 >= length || !((cCharAt = str.charAt(i11)) == '*' || cCharAt == '?')) {
                            stringBuffer.append('~');
                        } else {
                            stringBuffer.append('[');
                            stringBuffer.append(cCharAt);
                            stringBuffer.append(']');
                            i10 = i11;
                        }
                    }
                    z10 = true;
                }
                i10++;
            }
            if (z10) {
                return Pattern.compile(stringBuffer.toString());
            }
            return null;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Countif.MatcherBase
        public String getValueText() {
            Pattern pattern = this._pattern;
            return pattern == null ? this._value : pattern.pattern();
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.CountUtils.I_MatchPredicate
        public boolean matches(ValueEval valueEval) {
            if (valueEval instanceof BlankEval) {
                int code = getCode();
                return (code == 0 || code == 1) && this._value.length() == 0;
            }
            if (!(valueEval instanceof StringEval)) {
                return false;
            }
            String stringValue = ((StringEval) valueEval).getStringValue();
            if (stringValue.length() >= 1 || this._value.length() >= 1) {
                Pattern pattern = this._pattern;
                return pattern != null ? evaluate(pattern.matcher(stringValue).matches()) : evaluate(stringValue.compareTo(this._value));
            }
            int code2 = getCode();
            return code2 == 0 || code2 == 2;
        }
    }

    private double countMatchingCellsInArea(ValueEval valueEval, CountUtils.I_MatchPredicate i_MatchPredicate) {
        int iCountMatchingCellsInArea;
        if (valueEval instanceof RefEval) {
            iCountMatchingCellsInArea = CountUtils.countMatchingCell((RefEval) valueEval, i_MatchPredicate);
        } else {
            if (!(valueEval instanceof TwoDEval)) {
                throw new IllegalArgumentException(a.f(valueEval, new StringBuilder("Bad range arg type ("), ")"));
            }
            iCountMatchingCellsInArea = CountUtils.countMatchingCellsInArea((TwoDEval) valueEval, i_MatchPredicate);
        }
        return iCountMatchingCellsInArea;
    }

    public static CountUtils.I_MatchPredicate createCriteriaPredicate(ValueEval valueEval, int i10, int i11) {
        ValueEval valueEvalEvaluateCriteriaArg = evaluateCriteriaArg(valueEval, i10, i11);
        if (valueEvalEvaluateCriteriaArg instanceof NumberEval) {
            return new NumberMatcher(((NumberEval) valueEvalEvaluateCriteriaArg).getNumberValue(), CmpOp.OP_NONE);
        }
        if (valueEvalEvaluateCriteriaArg instanceof BoolEval) {
            return new BooleanMatcher(((BoolEval) valueEvalEvaluateCriteriaArg).getBooleanValue(), CmpOp.OP_NONE);
        }
        if (valueEvalEvaluateCriteriaArg instanceof StringEval) {
            return createGeneralMatchPredicate((StringEval) valueEvalEvaluateCriteriaArg);
        }
        if (valueEvalEvaluateCriteriaArg instanceof ErrorEval) {
            return new ErrorMatcher(((ErrorEval) valueEvalEvaluateCriteriaArg).getErrorCode(), CmpOp.OP_NONE);
        }
        if (valueEvalEvaluateCriteriaArg == BlankEval.instance) {
            return null;
        }
        throw new RuntimeException(a.f(valueEvalEvaluateCriteriaArg, new StringBuilder("Unexpected type for criteria ("), ")"));
    }

    private static CountUtils.I_MatchPredicate createGeneralMatchPredicate(StringEval stringEval) {
        String stringValue = stringEval.getStringValue();
        CmpOp operator = CmpOp.getOperator(stringValue);
        String strSubstring = stringValue.substring(operator.getLength());
        Boolean bool = parseBoolean(strSubstring);
        if (bool != null) {
            return new BooleanMatcher(bool.booleanValue(), operator);
        }
        Double d = OperandResolver.parseDouble(strSubstring);
        if (d != null) {
            return new NumberMatcher(d.doubleValue(), operator);
        }
        ErrorEval error = parseError(strSubstring);
        return error != null ? new ErrorMatcher(error.getErrorCode(), operator) : new StringMatcher(strSubstring, operator);
    }

    private static ValueEval evaluateCriteriaArg(ValueEval valueEval, int i10, int i11) {
        try {
            return OperandResolver.getSingleValue(valueEval, i10, (short) i11);
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0027  */
    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX WARN: Code duplicated, block: B:20:0x0032  */
    public static Boolean parseBoolean(String str) {
        if (str.length() < 1) {
            return null;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == 'F') {
            if ("FALSE".equalsIgnoreCase(str)) {
                return Boolean.FALSE;
            }
        } else if (cCharAt == 'T') {
            if ("TRUE".equalsIgnoreCase(str)) {
                return Boolean.TRUE;
            }
        } else if (cCharAt != 'f') {
            if (cCharAt == 't') {
                if ("TRUE".equalsIgnoreCase(str)) {
                    return Boolean.TRUE;
                }
            }
        } else if ("FALSE".equalsIgnoreCase(str)) {
            return Boolean.FALSE;
        }
        return null;
    }

    private static ErrorEval parseError(String str) {
        if (str.length() >= 4 && str.charAt(0) == '#') {
            if (str.equals("#NULL!")) {
                return ErrorEval.NULL_INTERSECTION;
            }
            if (str.equals("#DIV/0!")) {
                return ErrorEval.DIV_ZERO;
            }
            if (str.equals("#VALUE!")) {
                return ErrorEval.VALUE_INVALID;
            }
            if (str.equals("#REF!")) {
                return ErrorEval.REF_INVALID;
            }
            if (str.equals("#NAME?")) {
                return ErrorEval.NAME_INVALID;
            }
            if (str.equals("#NUM!")) {
                return ErrorEval.NUM_ERROR;
            }
            if (str.equals("#N/A")) {
                return ErrorEval.NA;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function2Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
        CountUtils.I_MatchPredicate i_MatchPredicateCreateCriteriaPredicate = createCriteriaPredicate(valueEval2, i10, i11);
        return i_MatchPredicateCreateCriteriaPredicate == null ? NumberEval.ZERO : new NumberEval(countMatchingCellsInArea(valueEval, i_MatchPredicateCreateCriteriaPredicate));
    }

    public static final class CmpOp {
        public static final int EQ = 1;
        public static final int GE = 6;
        public static final int GT = 5;
        public static final int LE = 3;
        public static final int LT = 4;
        public static final int NE = 2;
        public static final int NONE = 0;
        private final int _code;
        private final String _representation;
        public static final CmpOp OP_NONE = op("", 0);
        public static final CmpOp OP_EQ = op("=", 1);
        public static final CmpOp OP_NE = op("<>", 2);
        public static final CmpOp OP_LE = op("<=", 3);
        public static final CmpOp OP_LT = op("<", 4);
        public static final CmpOp OP_GT = op(">", 5);
        public static final CmpOp OP_GE = op(">=", 6);

        private CmpOp(String str, int i10) {
            this._representation = str;
            this._code = i10;
        }

        public static CmpOp getOperator(String str) {
            int length = str.length();
            if (length < 1) {
                return OP_NONE;
            }
            switch (str.charAt(0)) {
                case '<':
                    if (length > 1) {
                        char cCharAt = str.charAt(1);
                        if (cCharAt == '=') {
                            return OP_LE;
                        }
                        if (cCharAt == '>') {
                            return OP_NE;
                        }
                    }
                    return OP_LT;
                case '=':
                    return OP_EQ;
                case '>':
                    return (length <= 1 || str.charAt(1) != '=') ? OP_GT : OP_GE;
                default:
                    return OP_NONE;
            }
        }

        private static CmpOp op(String str, int i10) {
            return new CmpOp(str, i10);
        }

        public boolean evaluate(int i10) {
            switch (this._code) {
                case 0:
                case 1:
                    return i10 == 0;
                case 2:
                    return i10 != 0;
                case 3:
                    return i10 <= 0;
                case 4:
                    return i10 < 0;
                case 5:
                    return i10 > 0;
                case 6:
                    return i10 <= 0;
                default:
                    throw new RuntimeException(d.e(new StringBuilder("Cannot call boolean evaluate on non-equality operator '"), this._representation, "'"));
            }
        }

        public int getCode() {
            return this._code;
        }

        public int getLength() {
            return this._representation.length();
        }

        public String getRepresentation() {
            return this._representation;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer(64);
            d.h(CmpOp.class, stringBuffer, " [");
            stringBuffer.append(this._representation);
            stringBuffer.append("]");
            return stringBuffer.toString();
        }

        public boolean evaluate(boolean z10) {
            int i10 = this._code;
            if (i10 == 0 || i10 == 1) {
                return z10;
            }
            if (i10 == 2) {
                return !z10;
            }
            throw new RuntimeException(d.e(new StringBuilder("Cannot call boolean evaluate on non-equality operator '"), this._representation, "'"));
        }
    }
}
