package androidx.appcompat.widget.wps.fc.hssf.eventusermodel.dummyrecord;

import androidx.appcompat.widget.wps.fc.hssf.record.Record;
import androidx.appcompat.widget.wps.fc.hssf.record.RecordFormatException;

/* JADX INFO: loaded from: classes.dex */
abstract class DummyRecordBase extends Record {
    @Override // androidx.appcompat.widget.wps.fc.hssf.record.RecordBase
    public final int getRecordSize() {
        throw new RecordFormatException("Cannot serialize a dummy record");
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.Record
    public final short getSid() {
        return (short) -1;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.RecordBase
    public int serialize(int i10, byte[] bArr) {
        throw new RecordFormatException("Cannot serialize a dummy record");
    }
}
