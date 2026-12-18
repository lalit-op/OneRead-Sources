package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.StringEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public final class Replace extends Fixed4ArgFunction {
    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function4Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3, ValueEval valueEval4) {
        try {
            String strEvaluateStringArg = TextFunction.evaluateStringArg(valueEval, i10, i11);
            int iEvaluateIntArg = TextFunction.evaluateIntArg(valueEval2, i10, i11);
            int iEvaluateIntArg2 = TextFunction.evaluateIntArg(valueEval3, i10, i11);
            String strEvaluateStringArg2 = TextFunction.evaluateStringArg(valueEval4, i10, i11);
            if (iEvaluateIntArg < 1 || iEvaluateIntArg2 < 0) {
                return ErrorEval.VALUE_INVALID;
            }
            StringBuffer stringBuffer = new StringBuffer(strEvaluateStringArg);
            if (iEvaluateIntArg <= strEvaluateStringArg.length() && iEvaluateIntArg2 != 0) {
                int i12 = iEvaluateIntArg - 1;
                stringBuffer.delete(i12, iEvaluateIntArg2 + i12);
            }
            if (iEvaluateIntArg > stringBuffer.length()) {
                stringBuffer.append(strEvaluateStringArg2);
            } else {
                stringBuffer.insert(iEvaluateIntArg - 1, strEvaluateStringArg2);
            }
            return new StringEval(stringBuffer.toString());
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
