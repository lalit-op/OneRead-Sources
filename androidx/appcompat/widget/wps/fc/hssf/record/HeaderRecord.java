package androidx.appcompat.widget.wps.fc.hssf.record;

/* JADX INFO: loaded from: classes.dex */
public final class HeaderRecord extends HeaderFooterBase {
    public static final short sid = 20;

    public HeaderRecord(RecordInputStream recordInputStream) {
        super(recordInputStream);
    }

    public HeaderRecord(String str) {
        super(str);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.Record
    public Object clone() {
        return new HeaderRecord(getText());
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.Record
    public short getSid() {
        return (short) 20;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.Record
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("[HEADER]\n    .header = ");
        stringBuffer.append(getText());
        stringBuffer.append("\n[/HEADER]\n");
        return stringBuffer.toString();
    }
}
