package androidx.appcompat.widget.wps.fc.hssf.formula.eval;

import androidx.appcompat.widget.wps.fc.hssf.formula.function.Fixed1ArgFunction;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final class UnaryMinusEval extends Fixed1ArgFunction {
    public static final Function instance = new UnaryMinusEval();

    private UnaryMinusEval() {
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function1Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
        try {
            double dCoerceValueToDouble = OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEval, i10, i11));
            return dCoerceValueToDouble == 0.0d ? NumberEval.ZERO : new NumberEval(-dCoerceValueToDouble);
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
