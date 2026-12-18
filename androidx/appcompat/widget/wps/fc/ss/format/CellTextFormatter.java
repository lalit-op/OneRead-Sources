package androidx.appcompat.widget.wps.fc.ss.format;

import java.util.regex.Matcher;

/* JADX INFO: loaded from: classes.dex */
public class CellTextFormatter extends CellFormatter {
    static final CellFormatter SIMPLE_TEXT = new CellTextFormatter("@");
    private final String desc;
    private final int[] textPos;

    public CellTextFormatter(String str) {
        super(str);
        final int[] iArr = new int[1];
        String string = CellFormatPart.parseFormat(str, CellFormatType.TEXT, new CellFormatPart.PartHandler() { // from class: androidx.appcompat.widget.wps.fc.ss.format.CellTextFormatter.1
            @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatPart.PartHandler
            public String handlePart(Matcher matcher, String str2, CellFormatType cellFormatType, StringBuffer stringBuffer) {
                if (!str2.equals("@")) {
                    return null;
                }
                int[] iArr2 = iArr;
                iArr2[0] = iArr2[0] + 1;
                return "\u0000";
            }
        }).toString();
        this.desc = string;
        int i10 = 0;
        this.textPos = new int[iArr[0]];
        int length = string.length() - 1;
        while (true) {
            int[] iArr2 = this.textPos;
            if (i10 >= iArr2.length) {
                return;
            }
            iArr2[i10] = this.desc.lastIndexOf("\u0000", length);
            length = this.textPos[i10] - 1;
            i10++;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatter
    public void formatValue(StringBuffer stringBuffer, Object obj) {
        int length = stringBuffer.length();
        String string = obj.toString();
        stringBuffer.append(this.desc);
        int i10 = 0;
        while (true) {
            int[] iArr = this.textPos;
            if (i10 >= iArr.length) {
                return;
            }
            int i11 = iArr[i10] + length;
            stringBuffer.replace(i11, i11 + 1, string);
            i10++;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ss.format.CellFormatter
    public void simpleValue(StringBuffer stringBuffer, Object obj) {
        SIMPLE_TEXT.formatValue(stringBuffer, obj);
    }
}
