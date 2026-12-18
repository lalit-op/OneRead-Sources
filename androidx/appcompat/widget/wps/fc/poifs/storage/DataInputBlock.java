package androidx.appcompat.widget.wps.fc.poifs.storage;

/* JADX INFO: loaded from: classes.dex */
public final class DataInputBlock {
    private final byte[] _buf;
    private int _maxIndex;
    private int _readIndex;

    public DataInputBlock(byte[] bArr, int i10) {
        this._buf = bArr;
        this._readIndex = i10;
        this._maxIndex = bArr.length;
    }

    private void readSpanning(DataInputBlock dataInputBlock, int i10, byte[] bArr) {
        System.arraycopy(dataInputBlock._buf, dataInputBlock._readIndex, bArr, 0, i10);
        int length = bArr.length - i10;
        System.arraycopy(this._buf, 0, bArr, i10, length);
        this._readIndex = length;
    }

    public int available() {
        return this._maxIndex - this._readIndex;
    }

    public void readFully(byte[] bArr, int i10, int i11) {
        System.arraycopy(this._buf, this._readIndex, bArr, i10, i11);
        this._readIndex += i11;
    }

    public int readIntLE() {
        int i10 = this._readIndex;
        byte[] bArr = this._buf;
        int i11 = i10 + 1;
        int i12 = bArr[i10] & 255;
        int i13 = i11 + 1;
        int i14 = bArr[i11] & 255;
        int i15 = i13 + 1;
        int i16 = bArr[i13] & 255;
        int i17 = bArr[i15] & 255;
        this._readIndex = i15 + 1;
        return (i17 << 24) + (i16 << 16) + (i14 << 8) + (i12 << 0);
    }

    public int readIntLE(DataInputBlock dataInputBlock, int i10) {
        byte[] bArr = new byte[4];
        readSpanning(dataInputBlock, i10, bArr);
        int i11 = bArr[0] & 255;
        int i12 = bArr[1] & 255;
        return ((bArr[3] & 255) << 24) + ((bArr[2] & 255) << 16) + (i12 << 8) + (i11 << 0);
    }

    public long readLongLE() {
        int i10 = this._readIndex;
        byte[] bArr = this._buf;
        int i11 = i10 + 1;
        int i12 = bArr[i10] & 255;
        int i13 = i11 + 1;
        int i14 = bArr[i11] & 255;
        int i15 = i13 + 1;
        int i16 = bArr[i13] & 255;
        int i17 = i15 + 1;
        int i18 = bArr[i15] & 255;
        int i19 = i17 + 1;
        int i20 = bArr[i17] & 255;
        int i21 = i19 + 1;
        int i22 = bArr[i19] & 255;
        int i23 = i21 + 1;
        int i24 = bArr[i21] & 255;
        int i25 = bArr[i23] & 255;
        this._readIndex = i23 + 1;
        return (((long) i25) << 56) + (((long) i24) << 48) + (((long) i22) << 40) + (((long) i20) << 32) + (((long) i18) << 24) + ((long) (i16 << 16)) + ((long) (i14 << 8)) + ((long) (i12 << 0));
    }

    public long readLongLE(DataInputBlock dataInputBlock, int i10) {
        byte[] bArr = new byte[8];
        readSpanning(dataInputBlock, i10, bArr);
        int i11 = bArr[0] & 255;
        int i12 = bArr[1] & 255;
        int i13 = bArr[2] & 255;
        int i14 = bArr[3] & 255;
        int i15 = bArr[4] & 255;
        int i16 = bArr[5] & 255;
        return (((long) (bArr[7] & 255)) << 56) + (((long) (bArr[6] & 255)) << 48) + (((long) i16) << 40) + (((long) i15) << 32) + (((long) i14) << 24) + ((long) (i13 << 16)) + ((long) (i12 << 8)) + ((long) (i11 << 0));
    }

    public int readUByte() {
        byte[] bArr = this._buf;
        int i10 = this._readIndex;
        this._readIndex = i10 + 1;
        return bArr[i10] & 255;
    }

    public int readUShortLE() {
        int i10 = this._readIndex;
        byte[] bArr = this._buf;
        int i11 = i10 + 1;
        int i12 = bArr[i10] & 255;
        int i13 = bArr[i11] & 255;
        this._readIndex = i11 + 1;
        return (i13 << 8) + (i12 << 0);
    }

    public int readUShortLE(DataInputBlock dataInputBlock) {
        byte[] bArr = dataInputBlock._buf;
        int i10 = bArr[bArr.length - 1] & 255;
        byte[] bArr2 = this._buf;
        int i11 = this._readIndex;
        this._readIndex = i11 + 1;
        return ((bArr2[i11] & 255) << 8) + (i10 << 0);
    }
}
