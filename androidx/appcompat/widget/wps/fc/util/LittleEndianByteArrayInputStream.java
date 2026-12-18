package androidx.appcompat.widget.wps.fc.util;

/* JADX INFO: loaded from: classes.dex */
public final class LittleEndianByteArrayInputStream implements LittleEndianInput {
    private final byte[] _buf;
    private final int _endIndex;
    private int _readIndex;

    public LittleEndianByteArrayInputStream(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public LittleEndianByteArrayInputStream(byte[] bArr, int i10) {
        this(bArr, i10, bArr.length - i10);
    }

    public LittleEndianByteArrayInputStream(byte[] bArr, int i10, int i11) {
        this._buf = bArr;
        this._readIndex = i10;
        this._endIndex = i10 + i11;
    }

    private void checkPosition(int i10) {
        if (i10 > this._endIndex - this._readIndex) {
            throw new RuntimeException("Buffer overrun");
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public int available() {
        return this._endIndex - this._readIndex;
    }

    public int getReadIndex() {
        return this._readIndex;
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public byte readByte() {
        checkPosition(1);
        byte[] bArr = this._buf;
        int i10 = this._readIndex;
        this._readIndex = i10 + 1;
        return bArr[i10];
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public void readFully(byte[] bArr) {
        readFully(bArr, 0, bArr.length);
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public void readFully(byte[] bArr, int i10, int i11) {
        checkPosition(i11);
        System.arraycopy(this._buf, this._readIndex, bArr, i10, i11);
        this._readIndex += i11;
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public int readInt() {
        checkPosition(4);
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

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public long readLong() {
        checkPosition(8);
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

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public short readShort() {
        return (short) readUShort();
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public int readUByte() {
        checkPosition(1);
        byte[] bArr = this._buf;
        int i10 = this._readIndex;
        this._readIndex = i10 + 1;
        return bArr[i10] & 255;
    }

    @Override // androidx.appcompat.widget.wps.fc.util.LittleEndianInput
    public int readUShort() {
        checkPosition(2);
        int i10 = this._readIndex;
        byte[] bArr = this._buf;
        int i11 = i10 + 1;
        int i12 = bArr[i10] & 255;
        int i13 = bArr[i11] & 255;
        this._readIndex = i11 + 1;
        return (i13 << 8) + (i12 << 0);
    }
}
