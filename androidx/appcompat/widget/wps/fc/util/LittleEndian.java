package androidx.appcompat.widget.wps.fc.util;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class LittleEndian implements LittleEndianConsts {

    public static final class BufferUnderrunException extends IOException {
        public BufferUnderrunException() {
            super("buffer underrun");
        }
    }

    private LittleEndian() {
    }

    public static byte[] getByteArray(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return bArr2;
    }

    public static double getDouble(byte[] bArr, int i10) {
        return Double.longBitsToDouble(getLong(bArr, i10));
    }

    public static float getFloat(byte[] bArr, int i10) {
        return Float.intBitsToFloat(getInt(bArr, i10));
    }

    public static int getInt(byte[] bArr) {
        return getInt(bArr, 0);
    }

    public static int getInt(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        int i12 = bArr[i10] & 255;
        int i13 = i11 + 1;
        int i14 = bArr[i11] & 255;
        return ((bArr[i13 + 1] & 255) << 24) + ((bArr[i13] & 255) << 16) + (i14 << 8) + (i12 << 0);
    }

    public static long getLong(byte[] bArr, int i10) {
        long j10 = 0;
        for (int i11 = (i10 + 8) - 1; i11 >= i10; i11--) {
            j10 = (j10 << 8) | ((long) (bArr[i11] & 255));
        }
        return j10;
    }

    public static short getShort(byte[] bArr) {
        return getShort(bArr, 0);
    }

    public static short getShort(byte[] bArr, int i10) {
        return (short) (((bArr[i10 + 1] & 255) << 8) + ((bArr[i10] & 255) << 0));
    }

    public static long getUInt(byte[] bArr) {
        return getUInt(bArr, 0);
    }

    public static long getUInt(byte[] bArr, int i10) {
        return ((long) getInt(bArr, i10)) & 4294967295L;
    }

    public static int getUShort(byte[] bArr) {
        return getUShort(bArr, 0);
    }

    public static int getUShort(byte[] bArr, int i10) {
        return ((bArr[i10 + 1] & 255) << 8) + ((bArr[i10] & 255) << 0);
    }

    public static int getUnsignedByte(byte[] bArr, int i10) {
        return bArr[i10] & 255;
    }

    public static void putByte(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) i11;
    }

    public static void putDouble(byte[] bArr, int i10, double d) {
        putLong(bArr, i10, Double.doubleToLongBits(d));
    }

    public static void putInt(byte[] bArr, int i10) {
        putInt(bArr, 0, i10);
    }

    public static void putInt(byte[] bArr, int i10, int i11) {
        int i12 = i10 + 1;
        bArr[i10] = (byte) ((i11 >>> 0) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        int i13 = i12 + 1;
        bArr[i12] = (byte) ((i11 >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        bArr[i13] = (byte) ((i11 >>> 16) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        bArr[i13 + 1] = (byte) ((i11 >>> 24) & FunctionEval.FunctionID.EXTERNAL_FUNC);
    }

    public static void putLong(byte[] bArr, int i10, long j10) {
        int i11 = i10 + 8;
        while (i10 < i11) {
            bArr[i10] = (byte) (255 & j10);
            j10 >>= 8;
            i10++;
        }
    }

    public static void putShort(byte[] bArr, int i10, short s10) {
        bArr[i10] = (byte) ((s10 >>> 0) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        bArr[i10 + 1] = (byte) ((s10 >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
    }

    public static void putShort(byte[] bArr, short s10) {
        putShort(bArr, 0, s10);
    }

    public static void putUShort(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) ((i11 >>> 0) & FunctionEval.FunctionID.EXTERNAL_FUNC);
        bArr[i10 + 1] = (byte) ((i11 >>> 8) & FunctionEval.FunctionID.EXTERNAL_FUNC);
    }

    public static int readInt(InputStream inputStream) throws IOException {
        int i10 = inputStream.read();
        int i11 = inputStream.read();
        int i12 = inputStream.read();
        int i13 = inputStream.read();
        if ((i10 | i11 | i12 | i13) >= 0) {
            return (i13 << 24) + (i12 << 16) + (i11 << 8) + (i10 << 0);
        }
        throw new BufferUnderrunException();
    }

    public static long readLong(InputStream inputStream) throws IOException {
        int i10 = inputStream.read();
        int i11 = inputStream.read();
        int i12 = inputStream.read();
        int i13 = inputStream.read();
        int i14 = inputStream.read();
        int i15 = inputStream.read();
        int i16 = inputStream.read();
        int i17 = inputStream.read();
        if ((i10 | i11 | i12 | i13 | i14 | i15 | i16 | i17) >= 0) {
            return (((long) i17) << 56) + (((long) i16) << 48) + (((long) i15) << 40) + (((long) i14) << 32) + (((long) i13) << 24) + ((long) (i12 << 16)) + ((long) (i11 << 8)) + ((long) (i10 << 0));
        }
        throw new BufferUnderrunException();
    }

    public static short readShort(InputStream inputStream) {
        return (short) readUShort(inputStream);
    }

    public static int readUShort(InputStream inputStream) throws IOException {
        int i10 = inputStream.read();
        int i11 = inputStream.read();
        if ((i10 | i11) >= 0) {
            return (i11 << 8) + (i10 << 0);
        }
        throw new BufferUnderrunException();
    }

    public static int ubyteToInt(byte b10) {
        return b10 & 255;
    }
}
