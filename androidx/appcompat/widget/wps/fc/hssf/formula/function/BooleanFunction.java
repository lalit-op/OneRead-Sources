package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.TwoDEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.BoolEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.RefEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;

/* JADX INFO: loaded from: classes.dex */
public abstract class BooleanFunction implements Function {
    public static final Function AND = new BooleanFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.BooleanFunction.1
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.BooleanFunction
        public boolean getInitialResultValue() {
            return true;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.BooleanFunction
        public boolean partialEvaluate(boolean z10, boolean z11) {
            return z10 && z11;
        }
    };
    public static final Function OR = new BooleanFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.BooleanFunction.2
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.BooleanFunction
        public boolean getInitialResultValue() {
            return false;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.BooleanFunction
        public boolean partialEvaluate(boolean z10, boolean z11) {
            return z10 || z11;
        }
    };
    public static final Function FALSE = new Fixed0ArgFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.BooleanFunction.3
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function0Arg
        public ValueEval evaluate(int i10, int i11) {
            return BoolEval.FALSE;
        }
    };
    public static final Function TRUE = new Fixed0ArgFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.BooleanFunction.4
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function0Arg
        public ValueEval evaluate(int i10, int i11) {
            return BoolEval.TRUE;
        }
    };
    public static final Function NOT = new Fixed1ArgFunction() { // from class: androidx.appcompat.widget.wps.fc.hssf.formula.function.BooleanFunction.5
        @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function1Arg
        public ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
            try {
                ValueEval singleValue = OperandResolver.getSingleValue(valueEval, i10, i11);
                boolean zBooleanValue = false;
                Boolean boolCoerceValueToBoolean = OperandResolver.coerceValueToBoolean(singleValue, false);
                if (boolCoerceValueToBoolean != null) {
                    zBooleanValue = boolCoerceValueToBoolean.booleanValue();
                }
                return BoolEval.valueOf(!zBooleanValue);
            } catch (EvaluationException e4) {
                return e4.getErrorEval();
            }
        }
    };

    private boolean calculate(ValueEval[] valueEvalArr) throws EvaluationException {
        boolean initialResultValue = getInitialResultValue();
        boolean z10 = false;
        for (ValueEval valueEval : valueEvalArr) {
            if (valueEval instanceof TwoDEval) {
                TwoDEval twoDEval = (TwoDEval) valueEval;
                int height = twoDEval.getHeight();
                int width = twoDEval.getWidth();
                for (int i10 = 0; i10 < height; i10++) {
                    for (int i11 = 0; i11 < width; i11++) {
                        Boolean boolCoerceValueToBoolean = OperandResolver.coerceValueToBoolean(twoDEval.getValue(i10, i11), true);
                        if (boolCoerceValueToBoolean != null) {
                            initialResultValue = partialEvaluate(initialResultValue, boolCoerceValueToBoolean.booleanValue());
                            z10 = true;
                        }
                    }
                }
            } else {
                Boolean boolCoerceValueToBoolean2 = valueEval instanceof RefEval ? OperandResolver.coerceValueToBoolean(((RefEval) valueEval).getInnerValueEval(), true) : OperandResolver.coerceValueToBoolean(valueEval, false);
                if (boolCoerceValueToBoolean2 != null) {
                    initialResultValue = partialEvaluate(initialResultValue, boolCoerceValueToBoolean2.booleanValue());
                    z10 = true;
                }
            }
        }
        if (z10) {
            return initialResultValue;
        }
        throw new EvaluationException(ErrorEval.VALUE_INVALID);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function
    public final ValueEval evaluate(ValueEval[] valueEvalArr, int i10, int i11) {
        if (valueEvalArr.length < 1) {
            return ErrorEval.VALUE_INVALID;
        }
        try {
            return BoolEval.valueOf(calculate(valueEvalArr));
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }

    public abstract boolean getInitialResultValue();

    public abstract boolean partialEvaluate(boolean z10, boolean z11);
}
