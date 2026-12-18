package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.BoolEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public abstract class NumericFunction implements Function {
    static final double ZERO = 0.0d;
    static final double TEN = 10.0d;
    static final double LOG_10_TO_BASE_e = Math.log(TEN);
    public static final Function ABS = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.1
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return Math.abs(d);
        }
    };
    public static final Function ACOS = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.2
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return Math.acos(d);
        }
    };
    public static final Function ACOSH = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.3
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return MathX.acosh(d);
        }
    };
    public static final Function ASIN = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.4
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return Math.asin(d);
        }
    };
    public static final Function ASINH = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.5
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return MathX.asinh(d);
        }
    };
    public static final Function ATAN = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.6
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return Math.atan(d);
        }
    };
    public static final Function ATANH = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.7
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return MathX.atanh(d);
        }
    };
    public static final Function COS = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.8
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return Math.cos(d);
        }
    };
    public static final Function COSH = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.9
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return MathX.cosh(d);
        }
    };
    public static final Function DEGREES = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.10
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return Math.toDegrees(d);
        }
    };
    static final NumberEval DOLLAR_ARG2_DEFAULT = new NumberEval(2.0d);
    public static final Function DOLLAR = new Var1or2ArgFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.11
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function1Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
            return evaluate(i10, i11, valueEval, NumericFunction.DOLLAR_ARG2_DEFAULT);
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function2Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
            try {
                return ((int) NumericFunction.singleOperandEvaluate(valueEval2, i10, i11)) > 127 ? ErrorEval.VALUE_INVALID : new NumberEval(NumericFunction.singleOperandEvaluate(valueEval, i10, i11));
            } catch (EvaluationException e4) {
                return e4.getErrorEval();
            }
        }
    };
    public static final Function EXP = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.12
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return Math.pow(2.718281828459045d, d);
        }
    };
    public static final Function FACT = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.13
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return MathX.factorial((int) d);
        }
    };
    public static final Function INT = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.14
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return Math.round(d - 0.5d);
        }
    };
    public static final Function LN = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.15
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return Math.log(d);
        }
    };
    public static final Function LOG10 = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.16
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return Math.log(d) / NumericFunction.LOG_10_TO_BASE_e;
        }
    };
    public static final Function RADIANS = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.17
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return Math.toRadians(d);
        }
    };
    public static final Function SIGN = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.18
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return MathX.sign(d);
        }
    };
    public static final Function SIN = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.19
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return Math.sin(d);
        }
    };
    public static final Function SINH = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.20
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return MathX.sinh(d);
        }
    };
    public static final Function SQRT = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.21
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return Math.sqrt(d);
        }
    };
    public static final Function TAN = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.22
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return Math.tan(d);
        }
    };
    public static final Function TANH = new OneArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.23
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.OneArg
        public double evaluate(double d) {
            return MathX.tanh(d);
        }
    };
    public static final Function ATAN2 = new TwoArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.24
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.TwoArg
        public double evaluate(double d, double d10) throws EvaluationException {
            if (d == 0.0d && d10 == 0.0d) {
                throw new EvaluationException(ErrorEval.DIV_ZERO);
            }
            return Math.atan2(d10, d);
        }
    };
    public static final Function CEILING = new TwoArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.25
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.TwoArg
        public double evaluate(double d, double d10) {
            return MathX.ceiling(d, d10);
        }
    };
    public static final Function COMBIN = new TwoArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.26
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.TwoArg
        public double evaluate(double d, double d10) throws EvaluationException {
            if (d > 2.147483647E9d || d10 > 2.147483647E9d) {
                throw new EvaluationException(ErrorEval.NUM_ERROR);
            }
            return MathX.nChooseK((int) d, (int) d10);
        }
    };
    public static final Function FLOOR = new TwoArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.27
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.TwoArg
        public double evaluate(double d, double d10) throws EvaluationException {
            if (d10 != 0.0d) {
                return MathX.floor(d, d10);
            }
            if (d == 0.0d) {
                return 0.0d;
            }
            throw new EvaluationException(ErrorEval.DIV_ZERO);
        }
    };
    public static final Function MOD = new TwoArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.28
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.TwoArg
        public double evaluate(double d, double d10) throws EvaluationException {
            if (d10 != 0.0d) {
                return MathX.mod(d, d10);
            }
            throw new EvaluationException(ErrorEval.DIV_ZERO);
        }
    };
    public static final Function POWER = new TwoArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.29
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.TwoArg
        public double evaluate(double d, double d10) {
            return Math.pow(d, d10);
        }
    };
    public static final Function ROUND = new TwoArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.30
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.TwoArg
        public double evaluate(double d, double d10) {
            return MathX.round(d, (int) d10);
        }
    };
    public static final Function ROUNDDOWN = new TwoArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.31
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.TwoArg
        public double evaluate(double d, double d10) {
            return MathX.roundDown(d, (int) d10);
        }
    };
    public static final Function ROUNDUP = new TwoArg() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.32
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.TwoArg
        public double evaluate(double d, double d10) {
            return MathX.roundUp(d, (int) d10);
        }
    };
    static final NumberEval TRUNC_ARG2_DEFAULT = new NumberEval(0.0d);
    public static final Function TRUNC = new Var1or2ArgFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.33
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function1Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
            return evaluate(i10, i11, valueEval, NumericFunction.TRUNC_ARG2_DEFAULT);
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function2Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
            try {
                double dSingleOperandEvaluate = NumericFunction.singleOperandEvaluate(valueEval, i10, i11);
                double dPow = Math.pow(NumericFunction.TEN, NumericFunction.singleOperandEvaluate(valueEval2, i10, i11));
                double dFloor = Math.floor(dSingleOperandEvaluate * dPow) / dPow;
                NumericFunction.checkValue(dFloor);
                return new NumberEval(dFloor);
            } catch (EvaluationException e4) {
                return e4.getErrorEval();
            }
        }
    };
    public static final Function LOG = new Log();
    static final NumberEval PI_EVAL = new NumberEval(3.141592653589793d);
    public static final Function PI = new Fixed0ArgFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.34
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function0Arg
        public ValueEval evaluate(int i10, int i11) {
            return NumericFunction.PI_EVAL;
        }
    };
    public static final Function RAND = new Fixed0ArgFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.35
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function0Arg
        public ValueEval evaluate(int i10, int i11) {
            return new NumberEval(Math.random());
        }
    };
    public static final Function POISSON = new Fixed3ArgFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.NumericFunction.36
        private static final double DEFAULT_RETURN_RESULT = 1.0d;
        private final long[] FACTORIALS = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600, 6227020800L, 87178291200L, 1307674368000L, 20922789888000L, 355687428096000L, 6402373705728000L, 121645100408832000L, 2432902008176640000L};

        private boolean checkArgument(double d) throws EvaluationException {
            NumericFunction.checkValue(d);
            if (d >= 0.0d) {
                return true;
            }
            throw new EvaluationException(ErrorEval.NUM_ERROR);
        }

        private double cumulativeProbability(int i10, double d) {
            double dProbability = 0.0d;
            for (int i11 = 0; i11 <= i10; i11++) {
                dProbability += probability(i11, d);
            }
            return dProbability;
        }

        private boolean isDefaultResult(double d, double d10) {
            return d == 0.0d && d10 == 0.0d;
        }

        private double probability(int i10, double d) {
            return (Math.exp(-d) * Math.pow(d, i10)) / factorial(i10);
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function3Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3) {
            boolean booleanValue = ((BoolEval) valueEval3).getBooleanValue();
            try {
                double dSingleOperandEvaluate = NumericFunction.singleOperandEvaluate(valueEval, i10, i11);
                double dSingleOperandEvaluate2 = NumericFunction.singleOperandEvaluate(valueEval2, i10, i11);
                if (isDefaultResult(dSingleOperandEvaluate, dSingleOperandEvaluate2)) {
                    return new NumberEval(DEFAULT_RETURN_RESULT);
                }
                checkArgument(dSingleOperandEvaluate);
                checkArgument(dSingleOperandEvaluate2);
                int i12 = (int) dSingleOperandEvaluate;
                double dCumulativeProbability = booleanValue ? cumulativeProbability(i12, dSingleOperandEvaluate2) : probability(i12, dSingleOperandEvaluate2);
                NumericFunction.checkValue(dCumulativeProbability);
                return new NumberEval(dCumulativeProbability);
            } catch (EvaluationException e4) {
                return e4.getErrorEval();
            }
        }

        public long factorial(int i10) {
            if (i10 < 0 || i10 > 20) {
                throw new IllegalArgumentException("Valid argument should be in the range [0..20]");
            }
            return this.FACTORIALS[i10];
        }
    };

    public static final class Log extends Var1or2ArgFunction {
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function1Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
            try {
                double dLog = Math.log(NumericFunction.singleOperandEvaluate(valueEval, i10, i11)) / NumericFunction.LOG_10_TO_BASE_e;
                NumericFunction.checkValue(dLog);
                return new NumberEval(dLog);
            } catch (EvaluationException e4) {
                return e4.getErrorEval();
            }
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function2Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
            try {
                double dSingleOperandEvaluate = NumericFunction.singleOperandEvaluate(valueEval, i10, i11);
                double dSingleOperandEvaluate2 = NumericFunction.singleOperandEvaluate(valueEval2, i10, i11);
                double dLog = Math.log(dSingleOperandEvaluate);
                if (dSingleOperandEvaluate2 != 2.718281828459045d) {
                    dLog /= Math.log(dSingleOperandEvaluate2);
                }
                NumericFunction.checkValue(dLog);
                return new NumberEval(dLog);
            } catch (EvaluationException e4) {
                return e4.getErrorEval();
            }
        }
    }

    public static abstract class OneArg extends Fixed1ArgFunction {
        public final double eval(ValueEval[] valueEvalArr, int i10, int i11) throws EvaluationException {
            if (valueEvalArr.length == 1) {
                return evaluate(NumericFunction.singleOperandEvaluate(valueEvalArr[0], i10, i11));
            }
            throw new EvaluationException(ErrorEval.VALUE_INVALID);
        }

        public abstract double evaluate(double d);

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function1Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
            try {
                double dEvaluate = evaluate(NumericFunction.singleOperandEvaluate(valueEval, i10, i11));
                NumericFunction.checkValue(dEvaluate);
                return new NumberEval(dEvaluate);
            } catch (EvaluationException e4) {
                return e4.getErrorEval();
            }
        }
    }

    public static abstract class TwoArg extends Fixed2ArgFunction {
        public abstract double evaluate(double d, double d10);

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function2Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
            try {
                double dEvaluate = evaluate(NumericFunction.singleOperandEvaluate(valueEval, i10, i11), NumericFunction.singleOperandEvaluate(valueEval2, i10, i11));
                NumericFunction.checkValue(dEvaluate);
                return new NumberEval(dEvaluate);
            } catch (EvaluationException e4) {
                return e4.getErrorEval();
            }
        }
    }

    public static final void checkValue(double d) throws EvaluationException {
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            throw new EvaluationException(ErrorEval.NUM_ERROR);
        }
    }

    public static final double singleOperandEvaluate(ValueEval valueEval, int i10, int i11) throws EvaluationException {
        if (valueEval == null) {
            throw new IllegalArgumentException("arg must not be null");
        }
        double dCoerceValueToDouble = OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEval, i10, i11));
        checkValue(dCoerceValueToDouble);
        return dCoerceValueToDouble;
    }

    public abstract double eval(ValueEval[] valueEvalArr, int i10, int i11);

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function
    public final ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        try {
            double dEval = eval(valueEvalArr, i10, i11);
            checkValue(dEval);
            return new NumberEval(dEval);
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
