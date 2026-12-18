package androidx.appcompat.widget.wps.fc.ddf;

/* JADX INFO: loaded from: classes.dex */
public interface EscherSerializationListener {
    void afterRecordSerialize(int i10, short s10, int i11, EscherRecord escherRecord);

    void beforeRecordSerialize(int i10, short s10, EscherRecord escherRecord);
}
