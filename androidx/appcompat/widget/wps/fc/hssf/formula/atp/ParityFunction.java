package androidx.appcompat.widget.wps.fc.hssf.formula.atp;

import androidx.appcompat.widget.wps.fc.hssf.formula.OperationEvaluationContext;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.BoolEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.FreeRefFunction;

/* JADX INFO: loaded from: classes.dex */
final class ParityFunction implements FreeRefFunction {
    public static final FreeRefFunction IS_EVEN = new ParityFunction(0);
    public static final FreeRefFunction IS_ODD = new ParityFunction(1);
    private final int _desiredParity;

    private ParityFunction(int i10) {
        this._desiredParity = i10;
    }

    private static int evaluateArgParity(ValueEval valueEval, int i10, int i11) throws EvaluationException {
        double dCoerceValueToDouble = OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEval, i10, (short) i11));
        if (dCoerceValueToDouble < 0.0d) {
            dCoerceValueToDouble = -dCoerceValueToDouble;
        }
        return (int) (((long) Math.floor(dCoerceValueToDouble)) & 1);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.FreeRefFunction
    public ValueEval evaluate(ValueEval[] valueEvalArr, OperationEvaluationContext operationEvaluationContext) {
        if (valueEvalArr.length != 1) {
            return ErrorEval.VALUE_INVALID;
        }
        try {
            return BoolEval.valueOf(evaluateArgParity(valueEvalArr[0], operationEvaluationContext.getRowIndex(), operationEvaluationContext.getColumnIndex()) == this._desiredParity);
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
