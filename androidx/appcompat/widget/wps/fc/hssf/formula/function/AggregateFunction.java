package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public abstract class AggregateFunction extends MultiOperandNumericFunction {
    public static final Function AVEDEV = new AggregateFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.AggregateFunction.2
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
        public double evaluate(double[] dArr) {
            return StatsLib.avedev(dArr);
        }
    };
    public static final Function AVERAGE = new AggregateFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.AggregateFunction.3
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
        public double evaluate(double[] dArr) throws EvaluationException {
            if (dArr.length >= 1) {
                return MathX.average(dArr);
            }
            throw new EvaluationException(ErrorEval.DIV_ZERO);
        }
    };
    public static final Function DEVSQ = new AggregateFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.AggregateFunction.4
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
        public double evaluate(double[] dArr) {
            return StatsLib.devsq(dArr);
        }
    };
    public static final Function LARGE = new LargeSmall(true);
    public static final Function MAX = new AggregateFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.AggregateFunction.5
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
        public double evaluate(double[] dArr) {
            if (dArr.length > 0) {
                return MathX.max(dArr);
            }
            return 0.0d;
        }
    };
    public static final Function MEDIAN = new AggregateFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.AggregateFunction.6
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
        public double evaluate(double[] dArr) {
            return StatsLib.median(dArr);
        }
    };
    public static final Function MIN = new AggregateFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.AggregateFunction.7
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
        public double evaluate(double[] dArr) {
            if (dArr.length > 0) {
                return MathX.min(dArr);
            }
            return 0.0d;
        }
    };
    public static final Function PRODUCT = new AggregateFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.AggregateFunction.8
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
        public double evaluate(double[] dArr) {
            return MathX.product(dArr);
        }
    };
    public static final Function SMALL = new LargeSmall(false);
    public static final Function STDEV = new AggregateFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.AggregateFunction.9
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
        public double evaluate(double[] dArr) throws EvaluationException {
            if (dArr.length >= 1) {
                return StatsLib.stdev(dArr);
            }
            throw new EvaluationException(ErrorEval.DIV_ZERO);
        }
    };
    public static final Function SUM = new AggregateFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.AggregateFunction.10
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
        public double evaluate(double[] dArr) {
            return MathX.sum(dArr);
        }
    };
    public static final Function SUMSQ = new AggregateFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.AggregateFunction.11
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
        public double evaluate(double[] dArr) {
            return MathX.sumsq(dArr);
        }
    };
    public static final Function VAR = new AggregateFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.AggregateFunction.12
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
        public double evaluate(double[] dArr) throws EvaluationException {
            if (dArr.length >= 1) {
                return StatsLib.var(dArr);
            }
            throw new EvaluationException(ErrorEval.DIV_ZERO);
        }
    };
    public static final Function VARP = new AggregateFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.AggregateFunction.13
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
        public double evaluate(double[] dArr) throws EvaluationException {
            if (dArr.length >= 1) {
                return StatsLib.varp(dArr);
            }
            throw new EvaluationException(ErrorEval.DIV_ZERO);
        }
    };
    public static final Function DB = new AggregateFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.AggregateFunction.14
        private void checkParas(double[] dArr) throws EvaluationException {
            int length = dArr.length;
            if (length != 4 && length != 5) {
                throw new EvaluationException(ErrorEval.NA);
            }
            double d = dArr[2];
            if (d > 0.0d) {
                double d10 = dArr[3];
                if (d10 > 0.0d && d10 - d <= 1.0d) {
                    if (length == 5) {
                        double d11 = dArr[4];
                        if (d11 > 12.0d || d11 <= 0.0d) {
                            throw new EvaluationException(ErrorEval.NA);
                        }
                        return;
                    }
                    return;
                }
            }
            throw new EvaluationException(ErrorEval.NA);
        }

        private double db(double d, double d10, double d11, double d12, double d13) throws EvaluationException {
            double d14;
            if (Math.abs(d12 - ((double) ((int) d12))) > 0.001d) {
                throw new EvaluationException(ErrorEval.NA);
            }
            double dRound = ((double) Math.round(((float) (1.0d - Math.pow(d10 / d, 1.0d / d11))) * 1000.0f)) / 1000.0d;
            if (Math.abs(d12 - 1.0d) < 0.001d) {
                d14 = d * dRound * d13;
            } else {
                double d15 = ((d * dRound) * d13) / 12.0d;
                double d16 = d - d15;
                int i10 = 2;
                if (d12 <= d11) {
                    while (i10 <= d12) {
                        d15 = d16 * dRound;
                        d16 -= d15;
                        i10++;
                    }
                    return d15;
                }
                if (d12 - d11 > 1.0d) {
                    throw new EvaluationException(ErrorEval.NA);
                }
                if (Math.abs(d13 - 12.0d) < 0.001d) {
                    return 0.0d;
                }
                while (i10 <= d11) {
                    d16 -= d16 * dRound;
                    i10++;
                }
                d14 = (12.0d - d13) * d16 * dRound;
            }
            return d14 / 12.0d;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
        public double evaluate(double[] dArr) throws EvaluationException {
            checkParas(dArr);
            int length = dArr.length;
            if (length == 4) {
                return db(dArr[0], dArr[1], dArr[2], dArr[3], 12.0d);
            }
            if (length == 5) {
                return db(dArr[0], dArr[1], dArr[2], dArr[3], dArr[4]);
            }
            throw new EvaluationException(ErrorEval.NA);
        }
    };
    public static final Function DDB = new AggregateFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.AggregateFunction.15
        private void checkParas(double[] dArr) throws EvaluationException {
            int length = dArr.length;
            if (length != 4 && length != 5) {
                throw new EvaluationException(ErrorEval.NA);
            }
            double d = dArr[2];
            if (d > 0.0d) {
                double d10 = dArr[3];
                if (d10 > 0.0d && d10 <= d) {
                    return;
                }
            }
            throw new EvaluationException(ErrorEval.NA);
        }

        private double ddb(double d, double d10, double d11, double d12, double d13) throws EvaluationException {
            if (Math.abs(d12 - ((double) ((int) d12))) > 0.001d) {
                throw new EvaluationException(ErrorEval.NA);
            }
            double dRound = ((double) Math.round(((float) (d13 / d11)) * 1000.0f)) / 1000.0d;
            double dMin = Math.min(d * dRound, d - d10);
            for (int i10 = 2; i10 <= d12; i10++) {
                dMin = Math.min(d * dRound, d - d10);
                d -= dMin;
            }
            return dMin;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
        public double evaluate(double[] dArr) throws EvaluationException {
            checkParas(dArr);
            int length = dArr.length;
            if (length == 4) {
                return ddb(dArr[0], dArr[1], dArr[2], dArr[3], 2.0d);
            }
            if (length == 5) {
                return ddb(dArr[0], dArr[1], dArr[2], dArr[3], dArr[4]);
            }
            throw new EvaluationException(ErrorEval.NA);
        }
    };

    public static final class LargeSmall extends Fixed2ArgFunction {
        private final boolean _isLarge;

        public LargeSmall(boolean z10) {
            this._isLarge = z10;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function2Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
            try {
                double dCoerceValueToDouble = OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEval2, i10, i11));
                if (dCoerceValueToDouble < 1.0d) {
                    return ErrorEval.NUM_ERROR;
                }
                int iCeil = (int) Math.ceil(dCoerceValueToDouble);
                try {
                    double[] dArrCollectValues = ValueCollector.collectValues(valueEval);
                    if (iCeil > dArrCollectValues.length) {
                        return ErrorEval.NUM_ERROR;
                    }
                    double dKthLargest = this._isLarge ? StatsLib.kthLargest(dArrCollectValues, iCeil) : StatsLib.kthSmallest(dArrCollectValues, iCeil);
                    NumericFunction.checkValue(dKthLargest);
                    return new NumberEval(dKthLargest);
                } catch (EvaluationException e4) {
                    return e4.getErrorEval();
                }
            } catch (EvaluationException unused) {
                return ErrorEval.VALUE_INVALID;
            }
        }
    }

    public static final class ValueCollector extends MultiOperandNumericFunction {
        private static final ValueCollector instance = new ValueCollector();

        public ValueCollector() {
            super(false, false);
        }

        public static double[] collectValues(ValueEval... valueEvalArr) {
            return instance.getNumberArray(valueEvalArr);
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
        public double evaluate(double[] dArr) {
            throw new IllegalStateException("should not be called");
        }
    }

    public AggregateFunction() {
        super(false, false);
    }

    public static Function subtotalInstance(Function function) {
        return new AggregateFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.AggregateFunction.1
            @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
            public double evaluate(double[] dArr) {
                return AggregateFunction.this.evaluate(dArr);
            }

            @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.MultiOperandNumericFunction
            public boolean isSubtotalCounted() {
                return false;
            }
        };
    }
}
