package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public class Weekday extends Var1or2ArgFunction {
    private static final ValueEval DEFAULT_ARG1 = new NumberEval(1.0d);

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function1Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
        return evaluate(i10, i11, valueEval, DEFAULT_ARG1);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function2Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
        ValueEval valueEvalEvaluate = ((CalendarFieldFunction) CalendarFieldFunction.WEEKDAY).evaluate(i10, i11, valueEval);
        if (!(valueEval2 instanceof NumberEval)) {
            return valueEvalEvaluate;
        }
        int iRound = (int) Math.round(((NumberEval) valueEvalEvaluate).getNumberValue());
        int iRound2 = (int) Math.round(((NumberEval) valueEval2).getNumberValue());
        if (iRound2 == 1) {
            return valueEvalEvaluate;
        }
        if (iRound2 == 2) {
            int i12 = iRound - 1;
            if (i12 == 0) {
                i12 = 7;
            }
            return new NumberEval(i12);
        }
        if (iRound2 != 3) {
            return ErrorEval.valueOf(36);
        }
        int i13 = iRound - 2;
        if (i13 < 0) {
            i13 = 6;
        }
        return new NumberEval(i13);
    }
}
