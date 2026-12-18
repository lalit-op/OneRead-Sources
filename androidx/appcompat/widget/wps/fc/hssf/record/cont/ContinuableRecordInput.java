package androidx.appcompat.widget.wps.fc.hssf.record.cont;

import androidx.appcompat.widget.wps.fc.hssf.record.RecordInputStream;
import androidx.appcompat.widget.wps.fc.util.LittleEndianInput;

/* JADX INFO: loaded from: classes.dex */
public class ContinuableRecordInput implements LittleEndianInput {
    private final RecordInputStream _in;

    public ContinuableRecordInput(RecordInputStream recordInputStream) {
        this._in = recordInputStream;
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public int available() {
        return this._in.available();
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public byte readByte() {
        return this._in.readByte();
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public double readDouble() {
        return this._in.readDouble();
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public void readFully(byte[] bArr) {
        this._in.readFully(bArr);
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public void readFully(byte[] bArr, int i10, int i11) {
        this._in.readFully(bArr, i10, i11);
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public int readInt() {
        int uByte = this._in.readUByte();
        int uByte2 = this._in.readUByte();
        return (this._in.readUByte() << 24) + (this._in.readUByte() << 16) + (uByte2 << 8) + (uByte << 0);
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public long readLong() {
        int uByte = this._in.readUByte();
        int uByte2 = this._in.readUByte();
        int uByte3 = this._in.readUByte();
        int uByte4 = this._in.readUByte();
        int uByte5 = this._in.readUByte();
        int uByte6 = this._in.readUByte();
        return (((long) this._in.readUByte()) << 56) + (((long) this._in.readUByte()) << 48) + (((long) uByte6) << 40) + (((long) uByte5) << 32) + (((long) uByte4) << 24) + ((long) (uByte3 << 16)) + ((long) (uByte2 << 8)) + ((long) (uByte << 0));
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public short readShort() {
        return this._in.readShort();
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public int readUByte() {
        return this._in.readUByte();
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public int readUShort() {
        return (readUByte() << 8) + (readUByte() << 0);
    }
}
