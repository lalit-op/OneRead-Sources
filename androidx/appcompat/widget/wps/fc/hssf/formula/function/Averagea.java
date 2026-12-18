package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.TwoDEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.BlankEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.BoolEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.RefEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.StringEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public class Averagea implements Function {
    private static final int DEFAULT_MAX_NUM_OPERANDS = 30;
    static final double[] EMPTY_DOUBLE_ARRAY = new double[0];
    private final boolean _isBlankCounted;
    private final boolean _isReferenceBoolCounted;

    public static class DoubleList {
        private double[] _array = new double[8];
        private int _count = 0;

        private void ensureCapacity(int i10) {
            double[] dArr = this._array;
            if (i10 > dArr.length) {
                double[] dArr2 = new double[(i10 * 3) / 2];
                System.arraycopy(dArr, 0, dArr2, 0, this._count);
                this._array = dArr2;
            }
        }

        public void add(double d) {
            ensureCapacity(this._count + 1);
            double[] dArr = this._array;
            int i10 = this._count;
            dArr[i10] = d;
            this._count = i10 + 1;
        }

        public double[] toArray() {
            int i10 = this._count;
            if (i10 < 1) {
                return Averagea.EMPTY_DOUBLE_ARRAY;
            }
            double[] dArr = new double[i10];
            System.arraycopy(this._array, 0, dArr, 0, i10);
            return dArr;
        }
    }

    public Averagea() {
        this._isReferenceBoolCounted = false;
        this._isBlankCounted = false;
    }

    public Averagea(boolean z10, boolean z11) {
        this._isReferenceBoolCounted = z10;
        this._isBlankCounted = z11;
    }

    private void collectValue(ValueEval valueEval, boolean z10, DoubleList doubleList) throws EvaluationException {
        double dDoubleValue;
        if (valueEval == null) {
            throw new IllegalArgumentException("ve must not be null");
        }
        if (valueEval instanceof NumberEval) {
            dDoubleValue = ((NumberEval) valueEval).getNumberValue();
        } else {
            if (valueEval instanceof ErrorEval) {
                throw new EvaluationException((ErrorEval) valueEval);
            }
            if (!(valueEval instanceof StringEval)) {
                if (valueEval instanceof BoolEval) {
                    if (z10 || this._isReferenceBoolCounted) {
                        doubleList.add(((BoolEval) valueEval).getNumberValue());
                        return;
                    }
                    return;
                }
                if (valueEval == BlankEval.instance) {
                    if (this._isBlankCounted) {
                        doubleList.add(0.0d);
                        return;
                    }
                    return;
                } else {
                    throw new RuntimeException("Invalid ValueEval type passed for conversion: (" + valueEval.getClass() + ")");
                }
            }
            if (z10) {
                doubleList.add(0.0d);
                return;
            }
            Double d = OperandResolver.parseDouble(((StringEval) valueEval).getStringValue());
            if (d == null) {
                throw new EvaluationException(ErrorEval.VALUE_INVALID);
            }
            dDoubleValue = d.doubleValue();
        }
        doubleList.add(dDoubleValue);
    }

    private void collectValues(ValueEval valueEval, DoubleList doubleList) throws EvaluationException {
        if (!(valueEval instanceof TwoDEval)) {
            if (valueEval instanceof RefEval) {
                collectValue(((RefEval) valueEval).getInnerValueEval(), true, doubleList);
                return;
            } else {
                collectValue(valueEval, false, doubleList);
                return;
            }
        }
        TwoDEval twoDEval = (TwoDEval) valueEval;
        int width = twoDEval.getWidth();
        int height = twoDEval.getHeight();
        for (int i10 = 0; i10 < height; i10++) {
            for (int i11 = 0; i11 < width; i11++) {
                ValueEval value = twoDEval.getValue(i10, i11);
                if (isSubtotalCounted() || !twoDEval.isSubTotal(i10, i11)) {
                    collectValue(value, true, doubleList);
                }
            }
        }
    }

    public double evaluate(double[] dArr) throws EvaluationException {
        if (dArr.length >= 1) {
            return MathX.average(dArr);
        }
        throw new EvaluationException(ErrorEval.DIV_ZERO);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function
    public final ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        try {
            double dEvaluate = evaluate(getNumberArray(valueEvalArr));
            return (Double.isNaN(dEvaluate) || Double.isInfinite(dEvaluate)) ? ErrorEval.NUM_ERROR : new NumberEval(dEvaluate);
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }

    public int getMaxNumOperands() {
        return 30;
    }

    public final double[] getNumberArray(ValueEval[] valueEvalArr) throws EvaluationException {
        if (valueEvalArr.length > getMaxNumOperands()) {
            throw EvaluationException.invalidValue();
        }
        DoubleList doubleList = new DoubleList();
        for (ValueEval valueEval : valueEvalArr) {
            collectValues(valueEval, doubleList);
        }
        return doubleList.toArray();
    }

    public boolean isSubtotalCounted() {
        return true;
    }
}
