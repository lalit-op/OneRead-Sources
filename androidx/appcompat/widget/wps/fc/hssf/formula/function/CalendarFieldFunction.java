package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ErrorEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.EvaluationException;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.OperandResolver;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;
import androidx.appcompat.widget.wps.ss.util.DateUtil;
import java.util.Date;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes.dex */
public final class CalendarFieldFunction extends Fixed1ArgFunction {
    private final int _dateFieldId;
    public static final Function YEAR = new CalendarFieldFunction(1);
    public static final Function MONTH = new CalendarFieldFunction(2);
    public static final Function WEEKDAY = new CalendarFieldFunction(7);
    public static final Function DAY = new CalendarFieldFunction(5);
    public static final Function HOUR = new CalendarFieldFunction(11);
    public static final Function MINUTE = new CalendarFieldFunction(12);
    public static final Function SECOND = new CalendarFieldFunction(13);

    private CalendarFieldFunction(int i10) {
        this._dateFieldId = i10;
    }

    private int getCalField(double d) {
        if (((int) d) == 0) {
            int i10 = this._dateFieldId;
            if (i10 == 1) {
                return 1900;
            }
            if (i10 == 2) {
                return 1;
            }
            if (i10 == 5) {
                return 0;
            }
        }
        Date javaDate = DateUtil.getJavaDate(d, false);
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTime(javaDate);
        int i11 = gregorianCalendar.get(this._dateFieldId);
        return this._dateFieldId == 2 ? i11 + 1 : i11;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function1Arg
    public final ValueEval evaluate(int i10, int i11, ValueEval valueEval) {
        try {
            double dCoerceValueToDouble = OperandResolver.coerceValueToDouble(OperandResolver.getSingleValue(valueEval, i10, i11));
            return dCoerceValueToDouble < 0.0d ? ErrorEval.NUM_ERROR : new NumberEval(getCalField(dCoerceValueToDouble));
        } catch (EvaluationException e4) {
            return e4.getErrorEval();
        }
    }
}
