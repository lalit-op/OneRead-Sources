package androidx.appcompat.widget.wps.fc.hssf.formula.atp;

import androidx.appcompat.widget.wps.fc.hssf.formula.OperationEvaluationContext;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.FreeRefFunction;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction;

/* JADX INFO: loaded from: classes.dex */
final class MRound implements FreeRefFunction {
    public static final FreeRefFunction instance = new MRound();

    private MRound() {
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.FreeRefFunction
    public ValueEval evaluate(ValueEval[] valueEvalArr, OperationEvaluationContext operationEvaluationContext) {
        if (valueEvalArr.length != 2) {
            return ErrorEval.VALUE_INVALID;
        }
        try {
            double dCoerceValueToDouble = OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEvalArr[0], operationEvaluationContext.getRowIndex(), operationEvaluationContext.getColumnIndex()));
            double dCoerceValueToDouble2 = OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEvalArr[1], operationEvaluationContext.getRowIndex(), operationEvaluationContext.getColumnIndex()));
            double dRound = 0.0d;
            if (dCoerceValueToDouble2 != 0.0d) {
                if (dCoerceValueToDouble * dCoerceValueToDouble2 < 0.0d) {
                    throw new EvaluationException(ErrorEval.NUM_ERROR);
                }
                dRound = dCoerceValueToDouble2 * Math.round(dCoerceValueToDouble / dCoerceValueToDouble2);
            }
            NumericFunction.checkValue(dRound);
            return new NumberEval(dRound);
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
