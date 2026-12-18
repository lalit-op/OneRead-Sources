package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public final class Irr implements Function {
    public static double irr(double[] dArr) {
        return irr(dArr, 0.1d);
    }

    public static double irr(double[] dArr, double d) {
        int i10 = 0;
        while (i10 < 20) {
            double dPow = 0.0d;
            double dPow2 = 0.0d;
            int i11 = 0;
            while (i11 < dArr.length) {
                double d10 = 1.0d + d;
                dPow += dArr[i11] / Math.pow(d10, i11);
                double d11 = ((double) (-i11)) * dArr[i11];
                i11++;
                dPow2 += d11 / Math.pow(d10, i11);
            }
            double d12 = d - (dPow / dPow2);
            if (Math.abs(d12 - d) <= 1.0E-7d) {
                return d12;
            }
            i10++;
            d = d12;
        }
        return Double.NaN;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function
    public ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        if (valueEvalArr.length == 0 || valueEvalArr.length > 2) {
            return ErrorEval.VALUE_INVALID;
        }
        try {
            double dIrr = irr(AggregateFunction.ValueCollector.collectValues(valueEvalArr[0]), valueEvalArr.length == 2 ? NumericFunction.singleOperandEvaluate(valueEvalArr[1], i10, i11) : 0.1d);
            NumericFunction.checkValue(dIrr);
            return new NumberEval(dIrr);
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
