package androidx.appcompat.widget.wps.fc.ddf;

/* JADX INFO: loaded from: classes.dex */
public class EscherOptRecord extends AbstractEscherOptRecord {
    public static final String RECORD_DESCRIPTION = "msofbtOPT";
    public static final short RECORD_ID = -4085;

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public void dispose() {
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public short getOptions() {
        setOptions((short) ((this.properties.size() << 4) | 3));
        return super.getOptions();
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public String getRecordName() {
        return "Opt";
    }
}
