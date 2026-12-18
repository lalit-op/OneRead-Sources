package androidx.appcompat.widget.wps.fc.hssf.record;

/* JADX INFO: loaded from: classes.dex */
public final class FooterRecord extends HeaderFooterBase {
    public static final short sid = 21;

    public FooterRecord(RecordInputStream recordInputStream) {
        super(recordInputStream);
    }

    public FooterRecord(String str) {
        super(str);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.Record
    public Object clone() {
        return new FooterRecord(getText());
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.Record
    public short getSid() {
        return (short) 21;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.Record
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[FOOTER]\n    .footer = ");
        stringBuffer.append(getText());
        stringBuffer.append("\n[/FOOTER]\n");
        return stringBuffer.toString();
    }
}
