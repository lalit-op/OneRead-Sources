package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;
import androidx.appcompat.widget.wps.ss.util.DateUtil;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes.dex */
public final class DateFunc extends Fixed3ArgFunction {
    public static final Function instance = new DateFunc();

    private DateFunc() {
    }

    private static double evaluate(int i10, int i11, int i12) throws EvaluationException {
        if (i10 < 0 || i11 < 0 || i12 < 0) {
            throw new EvaluationException(ErrorEval.VALUE_INVALID);
        }
        if (i10 == 1900 && i11 == 1 && i12 == 29) {
            return 60.0d;
        }
        if (i10 == 1900 && ((i11 == 0 && i12 >= 60) || (i11 == 1 && i12 >= 30))) {
            i12--;
        }
        int i13 = i12;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(i10, i11, i13, 0, 0, 0);
        gregorianCalendar.set(14, 0);
        return DateUtil.getExcelDate(gregorianCalendar.getTime(), false);
    }

    private static int getYear(double d) {
        int i10 = (int) d;
        if (i10 < 0) {
            return -1;
        }
        return i10 < 1900 ? i10 + 1900 : i10;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function3Arg
    public ValueEval evaluate(int i10, int i11, ValueEval valueEval, ValueEval valueEval2, ValueEval valueEval3) {
        try {
            double dEvaluate = evaluate(getYear(NumericFunction.singleOperandEvaluate(valueEval, i10, i11)), (int) (NumericFunction.singleOperandEvaluate(valueEval2, i10, i11) - 1.0d), (int) NumericFunction.singleOperandEvaluate(valueEval3, i10, i11));
            NumericFunction.checkValue(dEvaluate);
            return new NumberEval(dEvaluate);
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
