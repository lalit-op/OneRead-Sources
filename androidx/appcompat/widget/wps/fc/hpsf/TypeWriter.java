package androidx.appcompat.widget.wps.fc.hpsf;

import a.j;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public class TypeWriter {
    public static int writeToStream(OutputStream outputStream, double d) throws IOException {
        byte[] bArr = new byte[8];
        LittleEndian.putDouble(bArr, 0, d);
        outputStream.write(bArr, 0, 8);
        return 8;
    }

    public static int writeToStream(OutputStream outputStream, int i10) throws IOException {
        byte[] bArr = new byte[4];
        LittleEndian.putInt(bArr, 0, i10);
        outputStream.write(bArr, 0, 4);
        return 4;
    }

    public static int writeToStream(OutputStream outputStream, long j10) throws IOException {
        byte[] bArr = new byte[8];
        LittleEndian.putLong(bArr, 0, j10);
        outputStream.write(bArr, 0, 8);
        return 8;
    }

    public static int writeToStream(OutputStream outputStream, ClassID classID) throws IOException {
        byte[] bArr = new byte[16];
        classID.write(bArr, 0);
        outputStream.write(bArr, 0, 16);
        return 16;
    }

    public static int writeToStream(OutputStream outputStream, short s10) throws IOException {
        byte[] bArr = new byte[2];
        LittleEndian.putShort(bArr, 0, s10);
        outputStream.write(bArr, 0, 2);
        return 2;
    }

    public static void writeToStream(OutputStream outputStream, Property[] propertyArr, int i10) {
        if (propertyArr == null) {
            return;
        }
        for (Property property : propertyArr) {
            writeUIntToStream(outputStream, property.getID());
            writeUIntToStream(outputStream, property.getSize());
        }
        for (Property property2 : propertyArr) {
            long type = property2.getType();
            writeUIntToStream(outputStream, type);
            VariantSupport.write(outputStream, (int) type, property2.getValue(), i10);
        }
    }

    public static int writeUIntToStream(OutputStream outputStream, long j10) {
        long j11 = j10 & (-4294967296L);
        if (j11 == 0 || j11 == -4294967296L) {
            return writeToStream(outputStream, (int) j10);
        }
        throw new IllegalPropertySetDataException("Value " + j10 + " cannot be represented by 4 bytes.");
    }

    public static void writeUShortToStream(OutputStream outputStream, int i10) throws IOException {
        if (((-65536) & i10) != 0) {
            throw new IllegalPropertySetDataException(j.h("Value ", i10, " cannot be represented by 2 bytes."));
        }
        writeToStream(outputStream, (short) i10);
    }
}
