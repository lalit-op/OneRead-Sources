package androidx.appcompat.widget.wps.fc.hssf.record;

import a.j;
import alldocumentreader.office.viewer.filereader.utils.d;
import androidx.appcompat.widget.wps.fc.util.HexDump;
import androidx.appcompat.widget.wps.fc.util.LittleEndianInput;
import androidx.appcompat.widget.wps.fc.util.LittleEndianOutput;
import androidx.appcompat.widget.wps.fc.util.LittleEndianOutputStream;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class SubRecord {

    public static final class UnknownSubRecord extends SubRecord {
        private final byte[] _data;
        private final int _sid;

        public UnknownSubRecord(LittleEndianInput littleEndianInput, int i10, int i11) {
            this._sid = i10;
            byte[] bArr = new byte[i11];
            littleEndianInput.readFully(bArr);
            this._data = bArr;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.record.SubRecord
        public Object clone() {
            return this;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.record.SubRecord
        public int getDataSize() {
            return this._data.length;
        }

        @Override // androidx.appcompat.widget.wps.fc.hssf.record.SubRecord
        public void serialize(LittleEndianOutput littleEndianOutput) {
            littleEndianOutput.writeShort(this._sid);
            littleEndianOutput.writeShort(this._data.length);
            littleEndianOutput.write(this._data);
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer(64);
            d.h(UnknownSubRecord.class, stringBuffer, " [sid=");
            j.m(this._sid, stringBuffer, " size=");
            stringBuffer.append(this._data.length);
            stringBuffer.append(" : ");
            stringBuffer.append(HexDump.toHex(this._data));
            stringBuffer.append("]\n");
            return stringBuffer.toString();
        }
    }

    public static SubRecord createSubRecord(LittleEndianInput littleEndianInput, int i10) {
        int uShort = littleEndianInput.readUShort();
        int uShort2 = littleEndianInput.readUShort();
        if (uShort == 0) {
            return new EndSubRecord(littleEndianInput, uShort2);
        }
        if (uShort == 6) {
            return new GroupMarkerSubRecord(littleEndianInput, uShort2);
        }
        if (uShort == 9) {
            return new EmbeddedObjectRefSubRecord(littleEndianInput, uShort2);
        }
        if (uShort == 19) {
            return new LbsDataSubRecord(littleEndianInput, uShort2, i10);
        }
        if (uShort == 21) {
            return new CommonObjectDataSubRecord(littleEndianInput, uShort2);
        }
        if (uShort != 12) {
            return uShort != 13 ? new UnknownSubRecord(littleEndianInput, uShort, uShort2) : new NoteStructureSubRecord(littleEndianInput, uShort2);
        }
        return new FtCblsSubRecord(littleEndianInput, uShort2);
    }

    public abstract Object clone();

    public abstract int getDataSize();

    public boolean isTerminating() {
        return false;
    }

    public abstract void serialize(LittleEndianOutput littleEndianOutput);

    public byte[] serialize() {
        int dataSize = getDataSize() + 4;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(dataSize);
        serialize(new LittleEndianOutputStream(byteArrayOutputStream));
        if (byteArrayOutputStream.size() == dataSize) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new RuntimeException("write size mismatch");
    }
}
