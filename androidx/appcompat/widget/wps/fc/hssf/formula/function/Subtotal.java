package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NotImplementedException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public class Subtotal implements Function {
    private static Function findFunction(int i10) throws EvaluationException {
        Function function;
        switch (i10) {
            case 1:
                function = AggregateFunction.AVERAGE;
                break;
            case 2:
                return Count.subtotalInstance();
            case 3:
                return Counta.subtotalInstance();
            case 4:
                function = AggregateFunction.MAX;
                break;
            case 5:
                function = AggregateFunction.MIN;
                break;
            case 6:
                function = AggregateFunction.PRODUCT;
                break;
            case 7:
                function = AggregateFunction.STDEV;
                break;
            case 8:
                throw new NotImplementedException("STDEVP");
            case 9:
                function = AggregateFunction.SUM;
                break;
            case 10:
                throw new NotImplementedException("VAR");
            case 11:
                throw new NotImplementedException("VARP");
            default:
                if (i10 <= 100 || i10 >= 112) {
                    throw EvaluationException.invalidValue();
                }
                throw new NotImplementedException("SUBTOTAL - with 'exclude hidden values' option");
        }
        return AggregateFunction.subtotalInstance(function);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function
    public ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        int length = valueEvalArr.length - 1;
        if (length < 1) {
            return ErrorEval.VALUE_INVALID;
        }
        try {
            Function functionFindFunction = findFunction(OperandResolver.coerceValueToInt(OperandResolver.getSingleValue(valueEvalArr[0], i10, i11)));
            ValueEval[] valueEvalArr2 = new ValueEval[length];
            System.arraycopy(valueEvalArr, 1, valueEvalArr2, 0, length);
            return functionFindFunction.evaluate(valueEvalArr2, i10, i11);
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
