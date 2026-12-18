package androidx.appcompat.widget.wps.fc.hssf.formula.eval;

import androidx.appcompat.widget.wps.fc.codec.a;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.Fixed2ArgFunction;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.Function;
import androidx.appcompat.widget.wps.fc.ss.util.NumberComparer;

/* JADX INFO: loaded from: classes.dex */
public abstract class RelationalOperationEval extends Fixed2ArgFunction {
    public static final Function EqualEval = new RelationalOperationEval() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.eval.RelationalOperationEval.1
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.eval.RelationalOperationEval
        public boolean convertComparisonResult(int i10) {
            return i10 == 0;
        }
    };
    public static final Function GreaterEqualEval = new RelationalOperationEval() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.eval.RelationalOperationEval.2
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.eval.RelationalOperationEval
        public boolean convertComparisonResult(int i10) {
            return i10 >= 0;
        }
    };
    public static final Function GreaterThanEval = new RelationalOperationEval() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.eval.RelationalOperationEval.3
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.eval.RelationalOperationEval
        public boolean convertComparisonResult(int i10) {
            return i10 > 0;
        }
    };
    public static final Function LessEqualEval = new RelationalOperationEval() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.eval.RelationalOperationEval.4
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.eval.RelationalOperationEval
        public boolean convertComparisonResult(int i10) {
            return i10 <= 0;
        }
    };
    public static final Function LessThanEval = new RelationalOperationEval() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.eval.RelationalOperationEval.5
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.eval.RelationalOperationEval
        public boolean convertComparisonResult(int i10) {
            return i10 < 0;
        }
    };
    public static final Function NotEqualEval = new RelationalOperationEval() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.eval.RelationalOperationEval.6
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.eval.RelationalOperationEval
        public boolean convertComparisonResult(int i10) {
            return i10 != 0;
        }
    };

    private static int compareBlank(ValueEval valueEval) {
        if (valueEval == BlankEval.instance) {
            return 0;
        }
        if (valueEval instanceof BoolEval) {
            return ((BoolEval) valueEval).getBooleanValue() ? -1 : 0;
        }
        if (valueEval instanceof NumberEval) {
            return NumberComparer.compare(0.0d, ((NumberEval) valueEval).getNumberValue());
        }
        if (valueEval instanceof StringEval) {
            return ((StringEval) valueEval).getStringValue().length() < 1 ? 0 : -1;
        }
        throw new IllegalArgumentException(a.f(valueEval, new StringBuilder("bad value class ("), ")"));
    }

    private static int doCompare(ValueEval valueEval, ValueEval valueEval2) {
        BlankEval blankEval = BlankEval.instance;
        if (valueEval == blankEval) {
            return compareBlank(valueEval2);
        }
        if (valueEval2 == blankEval) {
            return -compareBlank(valueEval);
        }
        if (valueEval instanceof BoolEval) {
            if (!(valueEval2 instanceof BoolEval)) {
                return 1;
            }
            BoolEval boolEval = (BoolEval) valueEval;
            if (boolEval.getBooleanValue() == ((BoolEval) valueEval2).getBooleanValue()) {
                return 0;
            }
            return boolEval.getBooleanValue() ? 1 : -1;
        }
        if (valueEval2 instanceof BoolEval) {
            return -1;
        }
        if (valueEval instanceof StringEval) {
            if (valueEval2 instanceof StringEval) {
                return ((StringEval) valueEval).getStringValue().compareToIgnoreCase(((StringEval) valueEval2).getStringValue());
            }
            return 1;
        }
        if (valueEval2 instanceof StringEval) {
            return -1;
        }
        if ((valueEval instanceof NumberEval) && (valueEval2 instanceof NumberEval)) {
            return NumberComparer.compare(((NumberEval) valueEval).getNumberValue(), ((NumberEval) valueEval2).getNumberValue());
        }
        throw new IllegalArgumentException("Bad operand types (" + valueEval.getClass().getName() + "), (" + valueEval2.getClass().getName() + ")");
    }

    public abstract boolean convertComparisonResult(int i10);

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function2Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
        try {
            return BoolEval.valueOf(convertComparisonResult(doCompare(OperandResolver.getSingleValue(valueEval, i10, i11), OperandResolver.getSingleValue(valueEval2, i10, i11))));
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
