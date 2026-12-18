package androidx.appcompat.widget.wps.fc.hssf.record;

import a.i;
import a.j;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Area3DPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.AreaPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ptg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.Ref3DPtg;
import androidx.appcompat.widget.wps.fc.hssf.formula.ptg.RefPtg;
import androidx.appcompat.widget.wps.fc.util.HexDump;
import androidx.appcompat.widget.wps.fc.util.LittleEndianInput;
import androidx.appcompat.widget.wps.fc.util.LittleEndianInputStream;
import androidx.appcompat.widget.wps.fc.util.LittleEndianOutput;
import androidx.appcompat.widget.wps.fc.util.StringUtil;
import java.io.ByteArrayInputStream;

/* JADX INFO: loaded from: classes.dex */
public final class EmbeddedObjectRefSubRecord extends SubRecord {
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    public static final short sid = 9;
    private int field_1_unknown_int;
    private Ptg field_2_refPtg;
    private byte[] field_2_unknownFormulaData;
    private boolean field_3_unicode_flag;
    private String field_4_ole_classname;
    private Byte field_4_unknownByte;
    private Integer field_5_stream_id;
    private byte[] field_6_unknown;

    public EmbeddedObjectRefSubRecord() {
        this.field_2_unknownFormulaData = new byte[]{2, 108, 106, 22, 1};
        this.field_6_unknown = EMPTY_BYTE_ARRAY;
        this.field_4_ole_classname = null;
    }

    public EmbeddedObjectRefSubRecord(LittleEndianInput littleEndianInput, int i10) {
        int i11;
        int i12 = i10 - 2;
        int i13 = i12 - littleEndianInput.readShort();
        int uShort = littleEndianInput.readUShort();
        this.field_1_unknown_int = littleEndianInput.readInt();
        byte[] rawData = readRawData(littleEndianInput, uShort);
        int i14 = ((i12 - 2) - 4) - uShort;
        Ptg refPtg = readRefPtg(rawData);
        this.field_2_refPtg = refPtg;
        if (refPtg == null) {
            this.field_2_unknownFormulaData = rawData;
        } else {
            this.field_2_unknownFormulaData = null;
        }
        int i15 = 0;
        if (i14 < i13 + 3) {
            this.field_4_ole_classname = null;
        } else {
            if (littleEndianInput.readByte() != 3) {
                throw new RecordFormatException("Expected byte 0x03 here");
            }
            int uShort2 = littleEndianInput.readUShort();
            if (uShort2 > 0) {
                boolean z10 = (littleEndianInput.readByte() & 1) != 0;
                this.field_3_unicode_flag = z10;
                if (z10) {
                    this.field_4_ole_classname = StringUtil.readUnicodeLE(littleEndianInput, uShort2);
                    i11 = (uShort2 * 2) + 4;
                } else {
                    this.field_4_ole_classname = StringUtil.readCompressedUnicode(littleEndianInput, uShort2);
                    i11 = uShort2 + 4;
                }
                i15 = i11;
            } else {
                this.field_4_ole_classname = "";
                i15 = 3;
            }
        }
        int i16 = i14 - i15;
        if ((i15 + uShort) % 2 != 0) {
            byte b10 = littleEndianInput.readByte();
            i16--;
            if (this.field_2_refPtg != null && this.field_4_ole_classname == null) {
                this.field_4_unknownByte = Byte.valueOf(b10);
            }
        }
        int i17 = i16 - i13;
        if (i17 > 0) {
            System.err.println("Discarding " + i17 + " unexpected padding bytes ");
            readRawData(littleEndianInput, i17);
            i16 -= i17;
        }
        if (i13 >= 4) {
            this.field_5_stream_id = Integer.valueOf(littleEndianInput.readInt());
            i16 -= 4;
        } else {
            this.field_5_stream_id = null;
        }
        this.field_6_unknown = readRawData(littleEndianInput, i16);
    }

    private int getDataSize(int i10) {
        int i11 = i10 + 2;
        if (this.field_5_stream_id != null) {
            i11 += 4;
        }
        return i11 + this.field_6_unknown.length;
    }

    private int getStreamIDOffset(int i10) {
        int i11 = i10 + 6;
        String str = this.field_4_ole_classname;
        if (str != null) {
            i11 += 3;
            int length = str.length();
            if (length > 0) {
                int i12 = i11 + 1;
                i11 = this.field_3_unicode_flag ? i12 + (length * 2) : i12 + length;
            }
        }
        return i11 % 2 != 0 ? i11 + 1 : i11;
    }

    private static byte[] readRawData(LittleEndianInput littleEndianInput, int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(j.h("Negative size (", i10, ")"));
        }
        if (i10 == 0) {
            return EMPTY_BYTE_ARRAY;
        }
        byte[] bArr = new byte[i10];
        littleEndianInput.readFully(bArr);
        return bArr;
    }

    private static Ptg readRefPtg(byte[] bArr) {
        LittleEndianInputStream littleEndianInputStream = new LittleEndianInputStream(new ByteArrayInputStream(bArr));
        byte b10 = littleEndianInputStream.readByte();
        if (b10 == 36) {
            return new RefPtg(littleEndianInputStream);
        }
        if (b10 == 37) {
            return new AreaPtg(littleEndianInputStream);
        }
        if (b10 == 58) {
            return new Ref3DPtg(littleEndianInputStream);
        }
        if (b10 != 59) {
            return null;
        }
        return new Area3DPtg(littleEndianInputStream);
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.SubRecord
    public Object clone() {
        return this;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.SubRecord
    public int getDataSize() {
        Ptg ptg = this.field_2_refPtg;
        return getDataSize(getStreamIDOffset(ptg == null ? this.field_2_unknownFormulaData.length : ptg.getSize()));
    }

    public String getOLEClassName() {
        return this.field_4_ole_classname;
    }

    public byte[] getObjectData() {
        return this.field_6_unknown;
    }

    public short getSid() {
        return (short) 9;
    }

    public Integer getStreamId() {
        return this.field_5_stream_id;
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.SubRecord
    public void serialize(LittleEndianOutput littleEndianOutput) {
        Ptg ptg = this.field_2_refPtg;
        int length = ptg == null ? this.field_2_unknownFormulaData.length : ptg.getSize();
        int streamIDOffset = getStreamIDOffset(length);
        int dataSize = getDataSize(streamIDOffset);
        littleEndianOutput.writeShort(9);
        littleEndianOutput.writeShort(dataSize);
        littleEndianOutput.writeShort(streamIDOffset);
        littleEndianOutput.writeShort(length);
        littleEndianOutput.writeInt(this.field_1_unknown_int);
        Ptg ptg2 = this.field_2_refPtg;
        if (ptg2 == null) {
            littleEndianOutput.write(this.field_2_unknownFormulaData);
        } else {
            ptg2.write(littleEndianOutput);
        }
        int i10 = length + 12;
        if (this.field_4_ole_classname != null) {
            littleEndianOutput.writeByte(3);
            int length2 = this.field_4_ole_classname.length();
            littleEndianOutput.writeShort(length2);
            i10 = i10 + 1 + 2;
            if (length2 > 0) {
                littleEndianOutput.writeByte(this.field_3_unicode_flag ? 1 : 0);
                int i11 = i10 + 1;
                if (this.field_3_unicode_flag) {
                    StringUtil.putUnicodeLE(this.field_4_ole_classname, littleEndianOutput);
                    i10 = i11 + (length2 * 2);
                } else {
                    StringUtil.putCompressedUnicode(this.field_4_ole_classname, littleEndianOutput);
                    i10 = i11 + length2;
                }
            }
        }
        int i12 = streamIDOffset - (i10 - 6);
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException(i.h("Bad padding calculation (", streamIDOffset, ", ", i10, ")"));
            }
            Byte b10 = this.field_4_unknownByte;
            littleEndianOutput.writeByte(b10 == null ? 0 : b10.intValue());
        }
        Integer num = this.field_5_stream_id;
        if (num != null) {
            littleEndianOutput.writeInt(num.intValue());
        }
        littleEndianOutput.write(this.field_6_unknown);
    }

    public String toString() {
        String string;
        StringBuffer stringBuffer = new StringBuffer("[ftPictFmla]\n    .f2unknown     = ");
        stringBuffer.append(HexDump.intToHex(this.field_1_unknown_int));
        stringBuffer.append("\n");
        if (this.field_2_refPtg == null) {
            stringBuffer.append("    .f3unknown     = ");
            string = HexDump.toHex(this.field_2_unknownFormulaData);
        } else {
            stringBuffer.append("    .formula       = ");
            string = this.field_2_refPtg.toString();
        }
        stringBuffer.append(string);
        stringBuffer.append("\n");
        if (this.field_4_ole_classname != null) {
            stringBuffer.append("    .unicodeFlag   = ");
            stringBuffer.append(this.field_3_unicode_flag);
            stringBuffer.append("\n    .oleClassname  = ");
            stringBuffer.append(this.field_4_ole_classname);
            stringBuffer.append("\n");
        }
        if (this.field_4_unknownByte != null) {
            stringBuffer.append("    .f4unknown   = ");
            stringBuffer.append(HexDump.byteToHex(this.field_4_unknownByte.intValue()));
            stringBuffer.append("\n");
        }
        if (this.field_5_stream_id != null) {
            stringBuffer.append("    .streamId      = ");
            stringBuffer.append(HexDump.intToHex(this.field_5_stream_id.intValue()));
            stringBuffer.append("\n");
        }
        if (this.field_6_unknown.length > 0) {
            stringBuffer.append("    .f7unknown     = ");
            stringBuffer.append(HexDump.toHex(this.field_6_unknown));
            stringBuffer.append("\n");
        }
        stringBuffer.append("[/ftPictFmla]");
        return stringBuffer.toString();
    }
}
