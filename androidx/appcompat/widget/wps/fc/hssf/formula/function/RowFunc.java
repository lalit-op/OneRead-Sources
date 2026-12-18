package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.AreaEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.RefEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public final class RowFunc implements Function0Arg, Function1Arg {
    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function0Arg
    public ValueEval evaluate(int i10, int i11) {
        return new NumberEval(i10 + 1);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function1Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
        int row;
        if (valueEval instanceof AreaEval) {
            row = ((AreaEval) valueEval).getFirstRow();
        } else {
            if (!(valueEval instanceof RefEval)) {
                return ErrorEval.VALUE_INVALID;
            }
            row = ((RefEval) valueEval).getRow();
        }
        return new NumberEval(row + 1);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function
    public ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        int length = valueEvalArr.length;
        if (length != 0) {
            return length != 1 ? ErrorEval.VALUE_INVALID : evaluate(i10, i11, valueEvalArr[0]);
        }
        return new NumberEval(i10 + 1);
    }
}
