package androidx.appcompat.widget.wps.fc.hssf.formula;

import androidx.appcompat.widget.wps.fc.codec.a;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NameEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NameXEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.FreeRefFunction;

/* JADX INFO: loaded from: classes.dex */
final class UserDefinedFunction implements FreeRefFunction {
    public static final FreeRefFunction instance = new UserDefinedFunction();

    private UserDefinedFunction() {
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.FreeRefFunction
    public ValueEval evaluate(ValueEval[] valueEvalArr, OperationEvaluationContext operationEvaluationContext) {
        String strResolveNameXText;
        int length = valueEvalArr.length;
        if (length < 1) {
            throw new RuntimeException("function name argument missing");
        }
        ValueEval valueEval = valueEvalArr[0];
        if (valueEval instanceof NameEval) {
            strResolveNameXText = ((NameEval) valueEval).getFunctionName();
        } else {
            if (!(valueEval instanceof NameXEval)) {
                throw new RuntimeException(a.f(valueEval, new StringBuilder("First argument should be a NameEval, but got ("), ")"));
            }
            strResolveNameXText = operationEvaluationContext.getWorkbook().resolveNameXText(((NameXEval) valueEval).getPtg());
        }
        FreeRefFunction freeRefFunctionFindUserDefinedFunction = operationEvaluationContext.findUserDefinedFunction(strResolveNameXText);
        if (freeRefFunctionFindUserDefinedFunction == null) {
            return ErrorEval.valueOf(29);
        }
        int i10 = length - 1;
        ValueEval[] valueEvalArr2 = new ValueEval[i10];
        System.arraycopy(valueEvalArr, 1, valueEvalArr2, 0, i10);
        return freeRefFunctionFindUserDefinedFunction.evaluate(valueEvalArr2, operationEvaluationContext);
    }
}
