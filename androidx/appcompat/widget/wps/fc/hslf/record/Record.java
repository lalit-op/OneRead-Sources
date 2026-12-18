package androidx.appcompat.widget.wps.fc.hslf.record;

import androidx.appcompat.widget.wps.fc.hslf.exceptions.CorruptPowerPointFileException;
import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import androidx.appcompat.widget.wps.fc.util.POILogFactory;
import androidx.appcompat.widget.wps.fc.util.POILogger;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class Record {
    protected POILogger logger = POILogFactory.getLogger(getClass());

    public static Record buildRecordAtOffset(byte[] bArr, int i10) {
        long uShort = LittleEndian.getUShort(bArr, i10 + 2);
        int uInt = (int) LittleEndian.getUInt(bArr, i10 + 4);
        if (uInt < 0) {
            uInt = 0;
        }
        return createRecordForType(uShort, bArr, i10, uInt + 8);
    }

    public static Record buildRecordAtOffset(byte[] bArr, int i10, int i11) {
        long uShort = LittleEndian.getUShort(bArr, i10 + 2);
        int uInt = (int) LittleEndian.getUInt(bArr, i10 + 4);
        if (uInt < 0) {
            uInt = 0;
        }
        return createRecordForType(uShort, bArr, i10, uInt + 8, i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Record createRecordForType(long j10, byte[] bArr, int i10, int i11) {
        Class<? extends Record> clsRecordHandlingClass = null;
        if (i10 + i11 > bArr.length) {
            System.err.println("Warning: Skipping record of type " + j10 + " at position " + i10 + " which claims to be longer than the file! (" + i11 + " vs " + (bArr.length - i10) + ")");
            return null;
        }
        try {
            clsRecordHandlingClass = RecordTypes.recordHandlingClass((int) j10);
            if (clsRecordHandlingClass == null) {
                clsRecordHandlingClass = RecordTypes.recordHandlingClass(RecordTypes.Unknown.typeID);
            }
            Class<?> cls = Integer.TYPE;
            Record recordNewInstance = clsRecordHandlingClass.getDeclaredConstructor(byte[].class, cls, cls).newInstance(bArr, Integer.valueOf(i10), Integer.valueOf(i11));
            if (recordNewInstance instanceof PositionDependentRecord) {
                ((PositionDependentRecord) recordNewInstance).setLastOnDiskOffset(i10);
            }
            return recordNewInstance;
        } catch (IllegalAccessException e4) {
            throw new RuntimeException("Couldn't access the constructor for type with id " + j10 + " on class " + clsRecordHandlingClass + " : " + e4, e4);
        } catch (InstantiationException e10) {
            throw new RuntimeException("Couldn't instantiate the class for type with id " + j10 + " on class " + clsRecordHandlingClass + " : " + e10, e10);
        } catch (NoSuchMethodException e11) {
            throw new RuntimeException("Couldn't access the constructor for type with id " + j10 + " on class " + clsRecordHandlingClass + " : " + e11, e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException("Couldn't instantiate the class for type with id " + j10 + " on class " + clsRecordHandlingClass + " : " + e12 + "\nCause was : " + e12.getCause(), e12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Record createRecordForType(long j10, byte[] bArr, int i10, int i11, int i12) {
        Class<? extends Record> clsRecordHandlingClass = null;
        if (i10 + i11 > bArr.length) {
            System.err.println("Warning: Skipping record of type " + j10 + " at position " + i10 + " which claims to be longer than the file! (" + i11 + " vs " + (bArr.length - i10) + ")");
            return null;
        }
        try {
            clsRecordHandlingClass = RecordTypes.recordHandlingClass((int) j10);
            if (clsRecordHandlingClass == null) {
                clsRecordHandlingClass = RecordTypes.recordHandlingClass(RecordTypes.Unknown.typeID);
            }
            Class<?> cls = Integer.TYPE;
            Record recordNewInstance = clsRecordHandlingClass.getDeclaredConstructor(byte[].class, cls, cls).newInstance(bArr, Integer.valueOf(i10), Integer.valueOf(i11));
            if (recordNewInstance instanceof PositionDependentRecord) {
                ((PositionDependentRecord) recordNewInstance).setLastOnDiskOffset(i12);
            }
            return recordNewInstance;
        } catch (IllegalAccessException e4) {
            throw new RuntimeException("Couldn't access the constructor for type with id " + j10 + " on class " + clsRecordHandlingClass + " : " + e4, e4);
        } catch (InstantiationException e10) {
            throw new RuntimeException("Couldn't instantiate the class for type with id " + j10 + " on class " + clsRecordHandlingClass + " : " + e10, e10);
        } catch (NoSuchMethodException e11) {
            throw new RuntimeException("Couldn't access the constructor for type with id " + j10 + " on class " + clsRecordHandlingClass + " : " + e11, e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException("Couldn't instantiate the class for type with id " + j10 + " on class " + clsRecordHandlingClass + " : " + e12 + "\nCause was : " + e12.getCause(), e12);
        }
    }

    public static Record[] findChildRecords(byte[] bArr, int i10, int i11) {
        ArrayList arrayList = new ArrayList(5);
        int i12 = i10;
        while (i12 <= (i10 + i11) - 8) {
            long uShort = LittleEndian.getUShort(bArr, i12 + 2);
            int uInt = (int) LittleEndian.getUInt(bArr, i12 + 4);
            if (uInt < 0) {
                uInt = 0;
            }
            if (i12 == 0 && uShort == 0 && uInt == 65535) {
                throw new CorruptPowerPointFileException("Corrupt document - starts with record of type 0000 and length 0xFFFF");
            }
            Record recordCreateRecordForType = createRecordForType(uShort, bArr, i12, uInt + 8);
            if (recordCreateRecordForType != null) {
                arrayList.add(recordCreateRecordForType);
            }
            i12 = i12 + 8 + uInt;
        }
        return (Record[]) arrayList.toArray(new Record[arrayList.size()]);
    }

    public static void writeLittleEndian(int i10, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4];
        LittleEndian.putInt(bArr, i10);
        outputStream.write(bArr);
    }

    public static void writeLittleEndian(short s10, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[2];
        LittleEndian.putShort(bArr, s10);
        outputStream.write(bArr);
    }

    public abstract void dispose();

    public abstract Record[] getChildRecords();

    public abstract long getRecordType();

    public abstract boolean isAnAtom();
}
