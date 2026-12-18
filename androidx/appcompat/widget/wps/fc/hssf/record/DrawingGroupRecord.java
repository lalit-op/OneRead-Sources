package androidx.appcompat.widget.wps.fc.hssf.record;

import androidx.appcompat.widget.wps.fc.ddf.EscherRecord;
import androidx.appcompat.widget.wps.fc.ddf.NullEscherSerializationListener;
import androidx.appcompat.widget.wps.fc.util.ArrayUtil;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DrawingGroupRecord extends AbstractEscherHolderRecord {
    private static final int MAX_DATA_SIZE = 8224;
    static final int MAX_RECORD_SIZE = 8228;
    public static final short sid = 235;

    public DrawingGroupRecord() {
    }

    public DrawingGroupRecord(RecordInputStream recordInputStream) {
        super(recordInputStream);
    }

    private int getRawDataSize() {
        List<EscherRecord> escherRecords = getEscherRecords();
        byte[] rawData = getRawData();
        if (escherRecords.size() == 0 && rawData != null) {
            return rawData.length;
        }
        Iterator<EscherRecord> it = escherRecords.iterator();
        int recordSize = 0;
        while (it.hasNext()) {
            recordSize += it.next().getRecordSize();
        }
        return recordSize;
    }

    public static int grossSizeFromDataSize(int i10) {
        return ((((i10 - 1) / MAX_DATA_SIZE) + 1) * 4) + i10;
    }

    private void writeContinueHeader(byte[] bArr, int i10, int i11) {
        LittleEndian.putShort(bArr, i10 + 0, (short) 60);
        LittleEndian.putShort(bArr, i10 + 2, (short) i11);
    }

    private int writeData(int i10, byte[] bArr, byte[] bArr2) {
        int i11 = 0;
        int i12 = 0;
        while (i11 < bArr2.length) {
            int iMin = Math.min(bArr2.length - i11, MAX_DATA_SIZE);
            if (i11 / MAX_DATA_SIZE >= 2) {
                writeContinueHeader(bArr, i10, iMin);
            } else {
                writeHeader(bArr, i10, iMin);
            }
            int i13 = i10 + 4;
            ArrayUtil.arraycopy(bArr2, i11, bArr, i13, iMin);
            i10 = i13 + iMin;
            i11 += iMin;
            i12 = i12 + 4 + iMin;
        }
        return i12;
    }

    private void writeHeader(byte[] bArr, int i10, int i11) {
        LittleEndian.putShort(bArr, i10 + 0, getSid());
        LittleEndian.putShort(bArr, i10 + 2, (short) i11);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.AbstractEscherHolderRecord
    public String getRecordName() {
        return "MSODRAWINGGROUP";
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.AbstractEscherHolderRecord, androidx.appcompat.widget.wps.fc.hssf.record.RecordBase
    public int getRecordSize() {
        return grossSizeFromDataSize(getRawDataSize());
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.AbstractEscherHolderRecord, androidx.appcompat.widget.wps.fc.hssf.record.Record
    public short getSid() {
        return sid;
    }

    public void processChildRecords() {
        convertRawBytesToEscherRecords();
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.AbstractEscherHolderRecord, androidx.appcompat.widget.wps.fc.hssf.record.RecordBase
    public int serialize(int i10, byte[] bArr) {
        byte[] rawData = getRawData();
        if (getEscherRecords().size() == 0 && rawData != null) {
            return writeData(i10, bArr, rawData);
        }
        byte[] bArr2 = new byte[getRawDataSize()];
        Iterator<EscherRecord> it = getEscherRecords().iterator();
        int iSerialize = 0;
        while (it.hasNext()) {
            iSerialize += it.next().serialize(iSerialize, bArr2, new NullEscherSerializationListener());
        }
        return writeData(i10, bArr, bArr2);
    }
}
