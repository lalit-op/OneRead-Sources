package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.AreaEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.RefEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public final class Column implements Function0Arg, Function1Arg {
    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function0Arg
    public ValueEval evaluate(int i10, int i11) {
        return new NumberEval(i11 + 1);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function1Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
        int column;
        if (valueEval instanceof AreaEval) {
            column = ((AreaEval) valueEval).getFirstColumn();
        } else {
            if (!(valueEval instanceof RefEval)) {
                return ErrorEval.VALUE_INVALID;
            }
            column = ((RefEval) valueEval).getColumn();
        }
        return new NumberEval(column + 1);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function
    public ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        int length = valueEvalArr.length;
        if (length != 0) {
            return length != 1 ? ErrorEval.VALUE_INVALID : evaluate(i10, i11, valueEvalArr[0]);
        }
        return new NumberEval(i11 + 1);
    }
}
