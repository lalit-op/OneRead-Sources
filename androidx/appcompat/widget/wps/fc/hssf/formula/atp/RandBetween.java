package androidx.appcompat.widget.wps.fc.hssf.formula.atp;

import androidx.appcompat.widget.wps.fc.hssf.formula.OperationEvaluationContext;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.FreeRefFunction;

/* JADX INFO: loaded from: classes.dex */
final class RandBetween implements FreeRefFunction {
    public static final FreeRefFunction instance = new RandBetween();

    private RandBetween() {
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.FreeRefFunction
    public ValueEval evaluate(ValueEval[] valueEvalArr, OperationEvaluationContext operationEvaluationContext) {
        if (valueEvalArr.length != 2) {
            return ErrorEval.VALUE_INVALID;
        }
        try {
            double dCoerceValueToDouble = OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEvalArr[0], operationEvaluationContext.getRowIndex(), operationEvaluationContext.getColumnIndex()));
            double dCoerceValueToDouble2 = OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEvalArr[1], operationEvaluationContext.getRowIndex(), operationEvaluationContext.getColumnIndex()));
            if (dCoerceValueToDouble > dCoerceValueToDouble2) {
                return ErrorEval.NUM_ERROR;
            }
            double dCeil = Math.ceil(dCoerceValueToDouble);
            double dFloor = Math.floor(dCoerceValueToDouble2);
            if (dCeil > dFloor) {
                dFloor = dCeil;
            }
            return new NumberEval(dCeil + ((double) ((int) (((dFloor - dCeil) + 1.0d) * Math.random()))));
        } catch (EvaluationException unused) {
            return ErrorEval.VALUE_INVALID;
        }
    }
}
