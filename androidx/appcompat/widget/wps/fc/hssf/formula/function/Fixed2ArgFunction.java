package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public abstract class Fixed2ArgFunction implements Function2Arg {
    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function
    public final ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        return valueEvalArr.length != 2 ? ErrorEval.VALUE_INVALID : evaluate(i10, i11, valueEvalArr[0], valueEvalArr[1]);
    }
}
