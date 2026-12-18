package androidx.appcompat.widget.wps.fc.hssf.formula.eval;

import androidx.appcompat.widget.wps.fc.hssf.formula.function.Fixed2ArgFunction;
import androidx.appcompat.widget.wps.fc.hssf.formula.function.Function;

/* JADX INFO: loaded from: classes.dex */
public abstract class TwoOperandNumericOperation extends Fixed2ArgFunction {
    public static final Function AddEval = new TwoOperandNumericOperation() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.eval.TwoOperandNumericOperation.1
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.eval.TwoOperandNumericOperation
        public double evaluate(double d, double d10) {
            return d + d10;
        }
    };
    public static final Function DivideEval = new TwoOperandNumericOperation() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.eval.TwoOperandNumericOperation.2
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.eval.TwoOperandNumericOperation
        public double evaluate(double d, double d10) throws EvaluationException {
            if (d10 != 0.0d) {
                return d / d10;
            }
            throw new EvaluationException(ErrorEval.DIV_ZERO);
        }
    };
    public static final Function MultiplyEval = new TwoOperandNumericOperation() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.eval.TwoOperandNumericOperation.3
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.eval.TwoOperandNumericOperation
        public double evaluate(double d, double d10) {
            return d * d10;
        }
    };
    public static final Function PowerEval = new TwoOperandNumericOperation() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.eval.TwoOperandNumericOperation.4
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.eval.TwoOperandNumericOperation
        public double evaluate(double d, double d10) {
            return Math.pow(d, d10);
        }
    };
    public static final Function SubtractEval = new SubtractEvalClass();

    public static final class SubtractEvalClass extends TwoOperandNumericOperation {
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.eval.TwoOperandNumericOperation
        public double evaluate(double d, double d10) {
            return d - d10;
        }
    }

    public abstract double evaluate(double d, double d10);

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function2Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
        try {
            double dEvaluate = evaluate(singleOperandEvaluate(valueEval, i10, i11), singleOperandEvaluate(valueEval2, i10, i11));
            if (dEvaluate != 0.0d || (this instanceof SubtractEvalClass)) {
                return (Double.isNaN(dEvaluate) || Double.isInfinite(dEvaluate)) ? ErrorEval.NUM_ERROR : new NumberEval(dEvaluate);
            }
            return NumberEval.ZERO;
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }

    public final double singleOperandEvaluate(ValueEval valueEval, int i10, int i11) {
        return OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEval, i10, i11));
    }
}
