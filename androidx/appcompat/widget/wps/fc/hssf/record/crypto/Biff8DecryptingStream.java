package androidx.appcompat.widget.wps.fc.hssf.record.crypto;

import androidx.appcompat.widget.wps.fc.hssf.record.BiffHeaderInput;
import androidx.appcompat.widget.wps.fc.util.LittleEndianInput;
import androidx.appcompat.widget.wps.fc.util.LittleEndianInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class Biff8DecryptingStream implements BiffHeaderInput, LittleEndianInput {
    private final LittleEndianInput _le;
    private final Biff8RC4 _rc4;

    /* JADX WARN: Multi-variable type inference failed */
    public Biff8DecryptingStream(InputStream inputStream, int i10, Biff8EncryptionKey biff8EncryptionKey) {
        this._rc4 = new Biff8RC4(i10, biff8EncryptionKey);
        if (inputStream instanceof LittleEndianInput) {
            this._le = (LittleEndianInput) inputStream;
        } else {
            this._le = new LittleEndianInputStream(inputStream);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.BiffHeaderInput
    public int available() {
        return this._le.available();
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public byte readByte() {
        return (byte) this._rc4.xorByte(this._le.readUByte());
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.BiffHeaderInput
    public int readDataSize() {
        int uShort = this._le.readUShort();
        this._rc4.skipTwoBytes();
        return uShort;
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public double readDouble() {
        double dLongBitsToDouble = Double.longBitsToDouble(readLong());
        if (Double.isNaN(dLongBitsToDouble)) {
            throw new RuntimeException("Did not expect to read NaN");
        }
        return dLongBitsToDouble;
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public void readFully(byte[] bArr) {
        readFully(bArr, 0, bArr.length);
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public void readFully(byte[] bArr, int i10, int i11) {
        this._le.readFully(bArr, i10, i11);
        this._rc4.xor(bArr, i10, i11);
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public int readInt() {
        return this._rc4.xorInt(this._le.readInt());
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public long readLong() {
        return this._rc4.xorLong(this._le.readLong());
    }

    @Override // androidx.appcompat.widget.wps.fc.hssf.record.BiffHeaderInput
    public int readRecordSID() {
        int uShort = this._le.readUShort();
        this._rc4.skipTwoBytes();
        this._rc4.startRecord(uShort);
        return uShort;
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public short readShort() {
        return (short) this._rc4.xorShort(this._le.readUShort());
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public int readUByte() {
        return this._rc4.xorByte(this._le.readUByte());
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public int readUShort() {
        return this._rc4.xorShort(this._le.readUShort());
    }
}
