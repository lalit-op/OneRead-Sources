package androidx.appcompat.widget.wps.fc.ddf;

import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DefaultEscherRecordFactory implements EscherRecordFactory {
    private static Class<?>[] escherRecordClasses;
    private static Map<Short, Constructor<? extends EscherRecord>> recordsMap;

    static {
        Class<?>[] clsArr = {EscherBSERecord.class, EscherOptRecord.class, EscherTertiaryOptRecord.class, EscherClientAnchorRecord.class, EscherDgRecord.class, EscherSpgrRecord.class, EscherSpRecord.class, EscherClientDataRecord.class, EscherDggRecord.class, EscherSplitMenuColorsRecord.class, EscherChildAnchorRecord.class, EscherTextboxRecord.class, EscherBinaryTagRecord.class};
        escherRecordClasses = clsArr;
        recordsMap = recordsToMap(clsArr);
    }

    private static Map<Short, Constructor<? extends EscherRecord>> recordsToMap(Class<?>[] clsArr) {
        HashMap map = new HashMap();
        Class<?>[] clsArr2 = new Class[0];
        for (Class<?> cls : clsArr) {
            try {
                try {
                    map.put(Short.valueOf(cls.getField("RECORD_ID").getShort(null)), cls.getConstructor(clsArr2));
                } catch (NoSuchMethodException e4) {
                    throw new RuntimeException(e4);
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (IllegalArgumentException e11) {
                throw new RuntimeException(e11);
            } catch (NoSuchFieldException e12) {
                throw new RuntimeException(e12);
            }
        }
        return map;
    }

    @Override // androidx.appcompat.widget.wps.fc.ddf.EscherRecordFactory
    public EscherRecord createRecord(byte[] bArr, int i10) {
        EscherRecord escherRecordNewInstance;
        EscherRecord.EscherRecordHeader header = EscherRecord.EscherRecordHeader.readHeader(bArr, i10);
        if ((header.getOptions() & 15) == 15 && header.getRecordId() != -4083) {
            escherRecordNewInstance = new EscherContainerRecord();
        } else if (header.getRecordId() < -4072 || header.getRecordId() > -3817) {
            Constructor<? extends EscherRecord> constructor = recordsMap.get(Short.valueOf(header.getRecordId()));
            if (constructor == null) {
                return new UnknownEscherRecord();
            }
            try {
                escherRecordNewInstance = constructor.newInstance(new Object[0]);
            } catch (Exception unused) {
                return new UnknownEscherRecord();
            }
        } else if (header.getRecordId() == -4065 || header.getRecordId() == -4067 || header.getRecordId() == -4066) {
            escherRecordNewInstance = new EscherBitmapBlip();
        } else {
            escherRecordNewInstance = (header.getRecordId() == -4070 || header.getRecordId() == -4069 || header.getRecordId() == -4068) ? new EscherMetafileBlip() : new EscherBlipRecord();
        }
        escherRecordNewInstance.setRecordId(header.getRecordId());
        escherRecordNewInstance.setOptions(header.getOptions());
        return escherRecordNewInstance;
    }
}
