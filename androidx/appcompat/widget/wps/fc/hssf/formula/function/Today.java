package androidx.appcompat.widget.wps.fc.hssf.formula.function;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.NumberEval;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.ValueEval;
import androidx.appcompat.widget.wps.ss.util.DateUtil;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes.dex */
public final class Today extends Fixed0ArgFunction {
    @Override // androidx.appcompat.widget.wps.fc.hssf.formula.function.Function0Arg
    public ValueEval evaluate(int i10, int i11) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(gregorianCalendar.get(1), gregorianCalendar.get(2), gregorianCalendar.get(5), 0, 0, 0);
        gregorianCalendar.set(14, 0);
        return new NumberEval(DateUtil.getExcelDate(gregorianCalendar.getTime()));
    }
}
