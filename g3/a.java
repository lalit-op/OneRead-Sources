package g3;

import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class a extends b implements DataInput {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f11432e = new int[8];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f11433f = new int[8];
    public final boolean d;

    static {
        int i10 = 1;
        int i11 = 1;
        for (int i12 = 0; i12 < 8; i12++) {
            f11432e[i12] = i10;
            f11433f[i12] = i11;
            i10 <<= 1;
            i11 = (i11 << 1) + 1;
        }
    }

    public a(FileInputStream fileInputStream) {
        super(fileInputStream);
        this.d = true;
    }

    public final byte[] b(int i10) throws EOFException {
        byte[] bArr = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iR = ((e) this).read();
            if (iR < 0) {
                throw new EOFException();
            }
            bArr[i11] = (byte) iR;
        }
        return bArr;
    }

    public final int[] h(int i10) throws EOFException {
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int iR = ((e) this).read();
            if (iR < 0) {
                throw new EOFException();
            }
            iArr[i11] = iR;
        }
        return iArr;
    }

    public final long m() {
        long unsignedByte = readUnsignedByte();
        long unsignedByte2 = readUnsignedByte();
        long unsignedByte3 = readUnsignedByte();
        long unsignedByte4 = readUnsignedByte();
        return this.d ? (unsignedByte4 << 24) + (unsignedByte3 << 16) + (unsignedByte2 << 8) + unsignedByte : unsignedByte4 + (unsignedByte << 24) + (unsignedByte2 << 16) + (unsignedByte3 << 8);
    }

    @Override // java.io.DataInput
    public final boolean readBoolean() {
        return readUnsignedByte() != 0;
    }

    @Override // java.io.DataInput
    public final byte readByte() throws EOFException {
        int iR = ((e) this).read();
        if (iR >= 0) {
            return (byte) iR;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final char readChar() throws EOFException {
        int unsignedByte = readUnsignedByte();
        int unsignedByte2 = readUnsignedByte();
        return this.d ? (char) ((unsignedByte << 8) + unsignedByte2) : (char) ((unsignedByte2 << 8) + unsignedByte);
    }

    @Override // java.io.DataInput
    public final double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public final float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr) throws EOFException {
        readFully(bArr, 0, bArr.length);
    }

    @Override // java.io.DataInput
    public final void readFully(byte[] bArr, int i10, int i11) throws EOFException {
        if (i11 < 0) {
            throw new IndexOutOfBoundsException();
        }
        int i12 = 0;
        while (i12 < i11) {
            int iA = read(bArr, i10 + i12, i11 - i12);
            if (iA < 0) {
                throw new EOFException();
            }
            i12 += iA;
        }
    }

    @Override // java.io.DataInput
    public final int readInt() throws EOFException {
        int unsignedByte = readUnsignedByte();
        int unsignedByte2 = readUnsignedByte();
        int unsignedByte3 = readUnsignedByte();
        int unsignedByte4 = readUnsignedByte();
        return this.d ? (unsignedByte4 << 24) + (unsignedByte3 << 16) + (unsignedByte2 << 8) + unsignedByte : unsignedByte4 + (unsignedByte << 24) + (unsignedByte2 << 16) + (unsignedByte3 << 8);
    }

    @Override // java.io.DataInput
    public final String readLine() throws IOException {
        throw new IOException("ByteOrderInputStream.readLine() is deprecated and not implemented.");
    }

    @Override // java.io.DataInput
    public final long readLong() {
        long j10 = readInt();
        long j11 = readInt();
        if (this.d) {
            return (j11 << 32) + (j10 & 4294967295L);
        }
        return (j11 & 4294967295L) + (j10 << 32);
    }

    @Override // java.io.DataInput
    public final short readShort() throws EOFException {
        int unsignedByte = readUnsignedByte();
        int unsignedByte2 = readUnsignedByte();
        return this.d ? (short) ((unsignedByte2 << 8) + unsignedByte) : (short) ((unsignedByte << 8) + unsignedByte2);
    }

    @Override // java.io.DataInput
    public final String readUTF() {
        return DataInputStream.readUTF(this);
    }

    @Override // java.io.DataInput
    public final int readUnsignedByte() throws EOFException {
        int iR = ((e) this).read();
        if (iR >= 0) {
            return iR;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public final int readUnsignedShort() throws EOFException {
        int unsignedByte = readUnsignedByte();
        int unsignedByte2 = readUnsignedByte();
        return this.d ? (unsignedByte2 << 8) + unsignedByte : unsignedByte2 + (unsignedByte << 8);
    }

    @Override // java.io.DataInput
    public final int skipBytes(int i10) {
        int i11 = 0;
        while (i11 < i10) {
            long j10 = i10 - i11;
            skip(j10);
            int i12 = (int) j10;
            if (i12 <= 0) {
                break;
            }
            i11 += i12;
        }
        return i11;
    }
}
