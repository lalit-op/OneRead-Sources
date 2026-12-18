package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import a.a;
import androidx.appcompat.widget.wps.fc.hssf.formula.TwoDEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.RefEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public abstract class XYNumericFunction extends Fixed2ArgFunction {

    public interface Accumulator {
        double accumulate(double d, double d10);
    }

    public static final class AreaValueArray extends ValueArray {
        private final TwoDEval _ae;
        private final int _width;

        public AreaValueArray(TwoDEval twoDEval) {
            super(twoDEval.getHeight() * twoDEval.getWidth());
            this._ae = twoDEval;
            this._width = twoDEval.getWidth();
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.XYNumericFunction.ValueArray
        public ValueEval getItemInternal(int i10) {
            int i11 = this._width;
            return this._ae.getValue(i10 / i11, i10 % i11);
        }
    }

    public static final class RefValueArray extends ValueArray {
        private final RefEval _ref;

        public RefValueArray(RefEval refEval) {
            super(1);
            this._ref = refEval;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.XYNumericFunction.ValueArray
        public ValueEval getItemInternal(int i10) {
            return this._ref.getInnerValueEval();
        }
    }

    public static final class SingleCellValueArray extends ValueArray {
        private final ValueEval _value;

        public SingleCellValueArray(ValueEval valueEval) {
            super(1);
            this._value = valueEval;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.XYNumericFunction.ValueArray
        public ValueEval getItemInternal(int i10) {
            return this._value;
        }
    }

    public static abstract class ValueArray implements LookupUtils.ValueVector {
        private final int _size;

        public ValueArray(int i10) {
            this._size = i10;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.LookupUtils.ValueVector
        public ValueEval getItem(int i10) {
            if (i10 >= 0 && i10 <= this._size) {
                return getItemInternal(i10);
            }
            StringBuilder sbI = a.i("Specified index ", i10, " is outside range (0..");
            sbI.append(this._size - 1);
            sbI.append(")");
            throw new IllegalArgumentException(sbI.toString());
        }

        public abstract ValueEval getItemInternal(int i10);

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.LookupUtils.ValueVector
        public final int getSize() {
            return this._size;
        }
    }

    private static LookupUtils.ValueVector createValueVector(ValueEval valueEval) throws EvaluationException {
        if (valueEval instanceof ErrorEval) {
            throw new EvaluationException((ErrorEval) valueEval);
        }
        if (valueEval instanceof TwoDEval) {
            return new AreaValueArray((TwoDEval) valueEval);
        }
        return valueEval instanceof RefEval ? new RefValueArray((RefEval) valueEval) : new SingleCellValueArray(valueEval);
    }

    private double evaluateInternal(LookupUtils.ValueVector valueVector, LookupUtils.ValueVector valueVector2, int i10) throws EvaluationException {
        Accumulator accumulatorCreateAccumulator = createAccumulator();
        ErrorEval errorEval = null;
        ErrorEval errorEval2 = null;
        double dAccumulate = 0.0d;
        boolean z10 = false;
        for (int i11 = 0; i11 < i10; i11++) {
            ValueEval item = valueVector.getItem(i11);
            ValueEval item2 = valueVector2.getItem(i11);
            if ((item instanceof ErrorEval) && errorEval == null) {
                errorEval = (ErrorEval) item;
            } else if ((item2 instanceof ErrorEval) && errorEval2 == null) {
                errorEval2 = (ErrorEval) item2;
            } else if ((item instanceof NumberEval) && (item2 instanceof NumberEval)) {
                z10 = true;
                dAccumulate = accumulatorCreateAccumulator.accumulate(((NumberEval) item).getNumberValue(), ((NumberEval) item2).getNumberValue()) + dAccumulate;
            }
        }
        if (errorEval != null) {
            throw new EvaluationException(errorEval);
        }
        if (errorEval2 != null) {
            throw new EvaluationException(errorEval2);
        }
        if (z10) {
            return dAccumulate;
        }
        throw new EvaluationException(ErrorEval.DIV_ZERO);
    }

    public abstract Accumulator createAccumulator();

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function2Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2) {
        try {
            LookupUtils.ValueVector valueVectorCreateValueVector = createValueVector(valueEval);
            LookupUtils.ValueVector valueVectorCreateValueVector2 = createValueVector(valueEval2);
            int size = valueVectorCreateValueVector.getSize();
            if (size != 0 && valueVectorCreateValueVector2.getSize() == size) {
                double dEvaluateInternal = evaluateInternal(valueVectorCreateValueVector, valueVectorCreateValueVector2, size);
                return (Double.isNaN(dEvaluateInternal) || Double.isInfinite(dEvaluateInternal)) ? ErrorEval.NUM_ERROR : new NumberEval(dEvaluateInternal);
            }
            return ErrorEval.NA;
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
