package androidx.appcompat.widget.wps.fc.ss.format;

import java.util.Formatter;

/* JADX INFO: loaded from: classes.dex */
public class CellGeneralFormatter extends CellFormatter {
    public CellGeneralFormatter() {
        super("General");
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0056  */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066 A[LOOP:0: B:26:0x0060->B:28:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatter
    public void formatValue(StringBuffer stringBuffer, Object obj) {
        String str;
        boolean z10;
        int length;
        int i10;
        if (!(obj instanceof Number)) {
            stringBuffer.append(obj.toString());
            return;
        }
        double dDoubleValue = ((Number) obj).doubleValue();
        if (dDoubleValue == 0.0d) {
            stringBuffer.append('0');
            return;
        }
        double dLog10 = Math.log10(Math.abs(dDoubleValue));
        if (dLog10 <= 10.0d && dLog10 >= -9.0d) {
            if (((long) dDoubleValue) != dDoubleValue) {
                str = "%1.9f";
            } else {
                str = "%1.0f";
                z10 = false;
            }
            new Formatter(stringBuffer).format(CellFormatter.LOCALE, str, obj);
            if (z10) {
                if (str.endsWith("E")) {
                    length = stringBuffer.lastIndexOf("E");
                } else {
                    length = stringBuffer.length();
                }
                i10 = length - 1;
                while (stringBuffer.charAt(i10) == '0') {
                    stringBuffer.deleteCharAt(i10);
                    i10--;
                }
                if (stringBuffer.charAt(i10) == '.') {
                    stringBuffer.deleteCharAt(i10);
                }
            }
        }
        str = "%1.5E";
        z10 = true;
        new Formatter(stringBuffer).format(CellFormatter.LOCALE, str, obj);
        if (z10) {
            if (str.endsWith("E")) {
                length = stringBuffer.lastIndexOf("E");
            } else {
                length = stringBuffer.length();
            }
            i10 = length - 1;
            while (stringBuffer.charAt(i10) == '0') {
                stringBuffer.deleteCharAt(i10);
                i10--;
            }
            if (stringBuffer.charAt(i10) == '.') {
                stringBuffer.deleteCharAt(i10);
            }
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatter
    public void simpleValue(StringBuffer stringBuffer, Object obj) {
        formatValue(stringBuffer, obj);
    }
}
