package androidx.appcompat.widget.wps.fc.ddf;

import androidx.appcompat.widget.wps.fc.util.HexDump;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;

/* JADX INFO: loaded from: classes.dex */
public final class EscherBSERecord extends EscherRecord {
    public static final byte BT_DIB = 7;
    public static final byte BT_EMF = 2;
    public static final byte BT_ERROR = 0;
    public static final byte BT_JPEG = 5;
    public static final byte BT_PICT = 4;
    public static final byte BT_PNG = 6;
    public static final byte BT_UNKNOWN = 1;
    public static final byte BT_WMF = 3;
    public static final String RECORD_DESCRIPTION = "MsofbtBSE";
    public static final short RECORD_ID = -4089;
    private byte[] _remainingData;
    private byte field_10_unused2;
    private byte field_11_unused3;
    private EscherBlipRecord field_12_blipRecord;
    private byte field_1_blipTypeWin32;
    private byte field_2_blipTypeMacOS;
    private byte[] field_3_uid;
    private short field_4_tag;
    private int field_5_size;
    private int field_6_ref;
    private int field_7_offset;
    private byte field_8_usage;
    private byte field_9_name;

    public static String getBlipType(byte b10) {
        switch (b10) {
            case 0:
                return " ERROR";
            case 1:
                return " UNKNOWN";
            case 2:
                return " EMF";
            case 3:
                return " WMF";
            case 4:
                return " PICT";
            case 5:
                return " JPEG";
            case 6:
                return " PNG";
            case 7:
                return " DIB";
            default:
                return b10 < 32 ? " NotKnown" : " Client";
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public void dispose() {
        this.field_3_uid = null;
        this._remainingData = null;
        EscherBlipRecord escherBlipRecord = this.field_12_blipRecord;
        if (escherBlipRecord != null) {
            escherBlipRecord.dispose();
            this.field_12_blipRecord = null;
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public int fillFields(byte[] bArr, int i10, EscherRecordFactory escherRecordFactory) {
        int iFillFields;
        int header = readHeader(bArr, i10);
        int i11 = i10 + 8;
        this.field_1_blipTypeWin32 = bArr[i11];
        this.field_2_blipTypeMacOS = bArr[i11 + 1];
        byte[] bArr2 = new byte[16];
        this.field_3_uid = bArr2;
        System.arraycopy(bArr, i11 + 2, bArr2, 0, 16);
        this.field_4_tag = LittleEndian.getShort(bArr, i11 + 18);
        this.field_5_size = LittleEndian.getInt(bArr, i11 + 20);
        this.field_6_ref = LittleEndian.getInt(bArr, i11 + 24);
        this.field_7_offset = LittleEndian.getInt(bArr, i11 + 28);
        this.field_8_usage = bArr[i11 + 32];
        this.field_9_name = bArr[i11 + 33];
        this.field_10_unused2 = bArr[i11 + 34];
        this.field_11_unused3 = bArr[i11 + 35];
        int i12 = header - 36;
        if (i12 > 0) {
            int i13 = i11 + 36;
            EscherRecord escherRecordCreateRecord = escherRecordFactory.createRecord(bArr, i13);
            if (escherRecordCreateRecord instanceof EscherBlipRecord) {
                EscherBlipRecord escherBlipRecord = (EscherBlipRecord) escherRecordCreateRecord;
                this.field_12_blipRecord = escherBlipRecord;
                iFillFields = escherBlipRecord.fillFields(bArr, i13, escherRecordFactory);
            } else {
                if (escherRecordCreateRecord instanceof EscherBSERecord) {
                    return fillFields(bArr, i13, escherRecordFactory);
                }
                iFillFields = 0;
            }
        } else {
            iFillFields = 0;
        }
        int i14 = iFillFields + 36 + i11;
        int i15 = i12 - iFillFields;
        byte[] bArr3 = new byte[i15];
        this._remainingData = bArr3;
        System.arraycopy(bArr, i14, bArr3, 0, i15);
        int i16 = i15 + 8 + 36;
        EscherBlipRecord escherBlipRecord2 = this.field_12_blipRecord;
        return i16 + (escherBlipRecord2 != null ? escherBlipRecord2.getRecordSize() : 0);
    }

    public EscherBlipRecord getBlipRecord() {
        return this.field_12_blipRecord;
    }

    public byte getBlipTypeMacOS() {
        return this.field_2_blipTypeMacOS;
    }

    public byte getBlipTypeWin32() {
        return this.field_1_blipTypeWin32;
    }

    public byte getName() {
        return this.field_9_name;
    }

    public int getOffset() {
        return this.field_7_offset;
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public String getRecordName() {
        return "BSE";
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public int getRecordSize() {
        EscherBlipRecord escherBlipRecord = this.field_12_blipRecord;
        int recordSize = escherBlipRecord != null ? escherBlipRecord.getRecordSize() : 0;
        byte[] bArr = this._remainingData;
        return recordSize + 44 + (bArr != null ? bArr.length : 0);
    }

    public int getRef() {
        return this.field_6_ref;
    }

    public byte[] getRemainingData() {
        return this._remainingData;
    }

    public int getSize() {
        return this.field_5_size;
    }

    public short getTag() {
        return this.field_4_tag;
    }

    public byte[] getUid() {
        return this.field_3_uid;
    }

    public byte getUnused2() {
        return this.field_10_unused2;
    }

    public byte getUnused3() {
        return this.field_11_unused3;
    }

    public byte getUsage() {
        return this.field_8_usage;
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecord
    public int serialize(int i10, byte[] bArr, EscherSerializationListener escherSerializationListener) {
        escherSerializationListener.beforeRecordSerialize(i10, getRecordId(), this);
        if (this._remainingData == null) {
            this._remainingData = new byte[0];
        }
        LittleEndian.putShort(bArr, i10, getOptions());
        LittleEndian.putShort(bArr, i10 + 2, getRecordId());
        if (this._remainingData == null) {
            this._remainingData = new byte[0];
        }
        EscherBlipRecord escherBlipRecord = this.field_12_blipRecord;
        LittleEndian.putInt(bArr, i10 + 4, this._remainingData.length + 36 + (escherBlipRecord == null ? 0 : escherBlipRecord.getRecordSize()));
        int i11 = i10 + 8;
        bArr[i11] = this.field_1_blipTypeWin32;
        bArr[i10 + 9] = this.field_2_blipTypeMacOS;
        for (int i12 = 0; i12 < 16; i12++) {
            bArr[i10 + 10 + i12] = this.field_3_uid[i12];
        }
        LittleEndian.putShort(bArr, i10 + 26, this.field_4_tag);
        LittleEndian.putInt(bArr, i10 + 28, this.field_5_size);
        LittleEndian.putInt(bArr, i10 + 32, this.field_6_ref);
        LittleEndian.putInt(bArr, i10 + 36, this.field_7_offset);
        bArr[i10 + 40] = this.field_8_usage;
        bArr[i10 + 41] = this.field_9_name;
        bArr[i10 + 42] = this.field_10_unused2;
        bArr[i10 + 43] = this.field_11_unused3;
        EscherBlipRecord escherBlipRecord2 = this.field_12_blipRecord;
        int iSerialize = escherBlipRecord2 != null ? escherBlipRecord2.serialize(i10 + 44, bArr, new NullEscherSerializationListener()) : 0;
        if (this._remainingData == null) {
            this._remainingData = new byte[0];
        }
        byte[] bArr2 = this._remainingData;
        System.arraycopy(bArr2, 0, bArr, i10 + 44 + iSerialize, bArr2.length);
        int length = i11 + 36 + this._remainingData.length + iSerialize;
        int i13 = length - i10;
        escherSerializationListener.afterRecordSerialize(length, getRecordId(), i13, this);
        return i13;
    }

    public void setBlipRecord(EscherBlipRecord escherBlipRecord) {
        this.field_12_blipRecord = escherBlipRecord;
    }

    public void setBlipTypeMacOS(byte b10) {
        this.field_2_blipTypeMacOS = b10;
    }

    public void setBlipTypeWin32(byte b10) {
        this.field_1_blipTypeWin32 = b10;
    }

    public void setName(byte b10) {
        this.field_9_name = b10;
    }

    public void setOffset(int i10) {
        this.field_7_offset = i10;
    }

    public void setRef(int i10) {
        this.field_6_ref = i10;
    }

    public void setRemainingData(byte[] bArr) {
        this._remainingData = bArr;
    }

    public void setSize(int i10) {
        this.field_5_size = i10;
    }

    public void setTag(short s10) {
        this.field_4_tag = s10;
    }

    public void setUid(byte[] bArr) {
        this.field_3_uid = bArr;
    }

    public void setUnused2(byte b10) {
        this.field_10_unused2 = b10;
    }

    public void setUnused3(byte b10) {
        this.field_11_unused3 = b10;
    }

    public void setUsage(byte b10) {
        this.field_8_usage = b10;
    }

    public String toString() {
        byte[] bArr = this._remainingData;
        String hex = bArr == null ? null : HexDump.toHex(bArr, 32);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(EscherBSERecord.class.getName());
        sb2.append(":\n  RecordId: 0x");
        sb2.append(HexDump.toHex(RECORD_ID));
        sb2.append("\n  Options: 0x");
        sb2.append(HexDump.toHex(getOptions()));
        sb2.append("\n  BlipTypeWin32: ");
        sb2.append((int) this.field_1_blipTypeWin32);
        sb2.append("\n  BlipTypeMacOS: ");
        sb2.append((int) this.field_2_blipTypeMacOS);
        sb2.append("\n  SUID: ");
        byte[] bArr2 = this.field_3_uid;
        sb2.append(bArr2 == null ? "" : HexDump.toHex(bArr2));
        sb2.append("\n  Tag: ");
        sb2.append((int) this.field_4_tag);
        sb2.append("\n  Size: ");
        sb2.append(this.field_5_size);
        sb2.append("\n  Ref: ");
        sb2.append(this.field_6_ref);
        sb2.append("\n  Offset: ");
        sb2.append(this.field_7_offset);
        sb2.append("\n  Usage: ");
        sb2.append((int) this.field_8_usage);
        sb2.append("\n  Name: ");
        sb2.append((int) this.field_9_name);
        sb2.append("\n  Unused2: ");
        sb2.append((int) this.field_10_unused2);
        sb2.append("\n  Unused3: ");
        sb2.append((int) this.field_11_unused3);
        sb2.append("\n  blipRecord: ");
        sb2.append(this.field_12_blipRecord);
        sb2.append("\n  Extra Data:\n");
        sb2.append(hex);
        return sb2.toString();
    }
}
