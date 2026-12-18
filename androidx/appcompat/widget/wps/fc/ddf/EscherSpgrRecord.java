package androidx.appcompat.widget.wps.fc.ddf;

import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.util.HexDump;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import androidx.appcompat.widget.wps.fc.util.RecordFormatException;

/* JADX INFO: loaded from: classes.dex */
public class EscherSpgrRecord extends EscherRecord {
    public static final String RECORD_DESCRIPTION = "MsofbtSpgr";
    public static final short RECORD_ID = -4087;
    private int field_1_rectX1;
    private int field_2_rectY1;
    private int field_3_rectX2;
    private int field_4_rectY2;

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public void dispose() {
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public int fillFields(byte[] bArr, int i10, EscherRecordFactory escherRecordFactory) {
        int header = readHeader(bArr, i10);
        int i11 = i10 + 8;
        this.field_1_rectX1 = LittleEndian.getInt(bArr, i11 + 0);
        this.field_2_rectY1 = LittleEndian.getInt(bArr, i11 + 4);
        this.field_3_rectX2 = LittleEndian.getInt(bArr, i11 + 8);
        this.field_4_rectY2 = LittleEndian.getInt(bArr, i11 + 12);
        int i12 = header - 16;
        if (i12 == 0) {
            return i12 + 24;
        }
        throw new RecordFormatException(d.b("Expected no remaining bytes but got ", i12));
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public short getRecordId() {
        return RECORD_ID;
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public String getRecordName() {
        return "Spgr";
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public int getRecordSize() {
        return 24;
    }

    public int getRectX1() {
        return this.field_1_rectX1;
    }

    public int getRectX2() {
        return this.field_3_rectX2;
    }

    public int getRectY1() {
        return this.field_2_rectY1;
    }

    public int getRectY2() {
        return this.field_4_rectY2;
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public int serialize(int i10, byte[] bArr, EscherSerializationListener escherSerializationListener) {
        escherSerializationListener.beforeRecordSerialize(i10, getRecordId(), this);
        LittleEndian.putShort(bArr, i10, getOptions());
        LittleEndian.putShort(bArr, i10 + 2, getRecordId());
        LittleEndian.putInt(bArr, i10 + 4, 16);
        LittleEndian.putInt(bArr, i10 + 8, this.field_1_rectX1);
        LittleEndian.putInt(bArr, i10 + 12, this.field_2_rectY1);
        LittleEndian.putInt(bArr, i10 + 16, this.field_3_rectX2);
        LittleEndian.putInt(bArr, i10 + 20, this.field_4_rectY2);
        escherSerializationListener.afterRecordSerialize(getRecordSize() + i10, getRecordId(), getRecordSize() + i10, this);
        return 24;
    }

    public void setRectX1(int i10) {
        this.field_1_rectX1 = i10;
    }

    public void setRectX2(int i10) {
        this.field_3_rectX2 = i10;
    }

    public void setRectY1(int i10) {
        this.field_2_rectY1 = i10;
    }

    public void setRectY2(int i10) {
        this.field_4_rectY2 = i10;
    }

    public String toString() {
        return getClass().getName() + ":\n  RecordId: 0x" + HexDump.toHex(RECORD_ID) + "\n  Options: 0x" + HexDump.toHex(getOptions()) + "\n  RectX: " + this.field_1_rectX1 + "\n  RectY: " + this.field_2_rectY1 + "\n  RectWidth: " + this.field_3_rectX2 + "\n  RectHeight: " + this.field_4_rectY2 + '\n';
    }
}
