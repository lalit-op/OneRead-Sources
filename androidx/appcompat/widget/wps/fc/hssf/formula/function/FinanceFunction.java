package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.BoolEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public abstract class FinanceFunction implements Function3Arg, Function4Arg {
    private static final ValueEval DEFAULT_ARG3 = NumberEval.ZERO;
    private static final ValueEval DEFAULT_ARG4 = BoolEval.FALSE;
    public static final Function FV = new FinanceFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.FinanceFunction.1
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.FinanceFunction
        public double evaluate(double d, double d10, double d11, double d12, boolean z10) {
            return FinanceLib.fv(d, d10, d11, d12, z10);
        }
    };
    public static final Function NPER = new FinanceFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.FinanceFunction.2
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.FinanceFunction
        public double evaluate(double d, double d10, double d11, double d12, boolean z10) {
            return FinanceLib.nper(d, d10, d11, d12, z10);
        }
    };
    public static final Function PMT = new FinanceFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.FinanceFunction.3
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.FinanceFunction
        public double evaluate(double d, double d10, double d11, double d12, boolean z10) {
            return FinanceLib.pmt(d, d10, d11, d12, z10);
        }
    };
    public static final Function PV = new FinanceFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.FinanceFunction.4
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.FinanceFunction
        public double evaluate(double d, double d10, double d11, double d12, boolean z10) {
            return FinanceLib.pv(d, d10, d11, d12, z10);
        }
    };

    public abstract double evaluate(double d, double d10, double d11, double d12, boolean z10);

    public double evaluate(double[] dArr) {
        double d;
        double d10;
        int length = dArr.length;
        if (length != 3) {
            if (length == 4) {
                d = 0.0d;
            } else {
                if (length != 5) {
                    throw new IllegalStateException("Wrong number of arguments");
                }
                d = dArr[4];
            }
            d10 = dArr[3];
        } else {
            d = 0.0d;
            d10 = 0.0d;
        }
        return evaluate(dArr[0], dArr[1], dArr[2], d10, d != 0.0d);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function3Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3) {
        return evaluate(i10, i11, valueEval, valueEval2, valueEval3, DEFAULT_ARG3);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function4Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3, ValueEval valueEval4) {
        return evaluate(i10, i11, valueEval, valueEval2, valueEval3, valueEval4, DEFAULT_ARG4);
    }

    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3, ValueEval valueEval4, ValueEval valueEval5) {
        try {
            double dEvaluate = evaluate(NumericFunction.singleOperandEvaluate(valueEval, i10, i11), NumericFunction.singleOperandEvaluate(valueEval2, i10, i11), NumericFunction.singleOperandEvaluate(valueEval3, i10, i11), NumericFunction.singleOperandEvaluate(valueEval4, i10, i11), NumericFunction.singleOperandEvaluate(valueEval5, i10, i11) != 0.0d);
            NumericFunction.checkValue(dEvaluate);
            return new NumberEval(dEvaluate);
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function
    public ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        ValueEval valueEval;
        ValueEval valueEval2;
        ValueEval valueEval3;
        ValueEval valueEval4;
        ValueEval valueEval5;
        int length = valueEvalArr.length;
        if (length == 3) {
            valueEval = valueEvalArr[0];
            valueEval2 = valueEvalArr[1];
            valueEval3 = valueEvalArr[2];
            valueEval4 = DEFAULT_ARG3;
            valueEval5 = DEFAULT_ARG4;
        } else if (length == 4) {
            valueEval = valueEvalArr[0];
            ValueEval valueEval6 = valueEvalArr[1];
            ValueEval valueEval7 = valueEvalArr[2];
            ValueEval valueEval8 = valueEvalArr[3];
            valueEval5 = DEFAULT_ARG4;
            valueEval2 = valueEval6;
            valueEval3 = valueEval7;
            valueEval4 = valueEval8;
        } else {
            if (length != 5) {
                return ErrorEval.VALUE_INVALID;
            }
            valueEval = valueEvalArr[0];
            ValueEval valueEval9 = valueEvalArr[1];
            ValueEval valueEval10 = valueEvalArr[2];
            valueEval2 = valueEval9;
            valueEval3 = valueEval10;
            valueEval4 = valueEvalArr[3];
            valueEval5 = valueEvalArr[4];
        }
        return evaluate(i10, i11, valueEval, valueEval2, valueEval3, valueEval4, valueEval5);
    }
}
