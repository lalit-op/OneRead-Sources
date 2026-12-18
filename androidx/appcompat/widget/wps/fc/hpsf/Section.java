package androidx.appcompat.widget.wps.fc.hpsf;

import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Section {
    protected Map<Long, String> dictionary;
    protected ClassID formatID;
    protected long offset;
    protected Property[] properties;
    protected int size;
    private boolean wasNull;

    public class PropertyListEntry implements Comparable<PropertyListEntry> {

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        int f2513id;
        int length;
        int offset;

        public PropertyListEntry() {
        }

        @Override // java.lang.Comparable
        public int compareTo(PropertyListEntry propertyListEntry) {
            int i10 = propertyListEntry.offset;
            int i11 = this.offset;
            if (i11 < i10) {
                return -1;
            }
            return i11 == i10 ? 0 : 1;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(getClass().getName());
            stringBuffer.append("[id=");
            stringBuffer.append(this.f2513id);
            stringBuffer.append(", offset=");
            stringBuffer.append(this.offset);
            stringBuffer.append(", length=");
            stringBuffer.append(this.length);
            stringBuffer.append(']');
            return stringBuffer.toString();
        }
    }

    public Section() {
    }

    public Section(byte[] bArr, int i10) {
        int i11;
        this.formatID = new ClassID(bArr, i10);
        long uInt = LittleEndian.getUInt(bArr, i10 + 16);
        this.offset = uInt;
        int i12 = (int) uInt;
        this.size = (int) LittleEndian.getUInt(bArr, i12);
        int i13 = i12 + 4;
        int uInt2 = (int) LittleEndian.getUInt(bArr, i13);
        int i14 = i13 + 4;
        this.properties = new Property[uInt2];
        ArrayList<PropertyListEntry> arrayList = new ArrayList(uInt2);
        int i15 = 0;
        for (int i16 = 0; i16 < this.properties.length; i16++) {
            PropertyListEntry propertyListEntry = new PropertyListEntry();
            propertyListEntry.f2513id = (int) LittleEndian.getUInt(bArr, i14);
            int i17 = i14 + 4;
            propertyListEntry.offset = (int) LittleEndian.getUInt(bArr, i17);
            i14 = i17 + 4;
            arrayList.add(propertyListEntry);
        }
        Collections.sort(arrayList);
        int i18 = 0;
        while (true) {
            i11 = uInt2 - 1;
            if (i18 >= i11) {
                break;
            }
            PropertyListEntry propertyListEntry2 = (PropertyListEntry) arrayList.get(i18);
            i18++;
            propertyListEntry2.length = ((PropertyListEntry) arrayList.get(i18)).offset - propertyListEntry2.offset;
        }
        if (uInt2 > 0) {
            PropertyListEntry propertyListEntry3 = (PropertyListEntry) arrayList.get(i11);
            propertyListEntry3.length = this.size - propertyListEntry3.offset;
        }
        Iterator it = arrayList.iterator();
        int uShort = -1;
        while (uShort == -1 && it.hasNext()) {
            PropertyListEntry propertyListEntry4 = (PropertyListEntry) it.next();
            if (propertyListEntry4.f2513id == 1) {
                int i19 = (int) (this.offset + ((long) propertyListEntry4.offset));
                long uInt3 = LittleEndian.getUInt(bArr, i19);
                int i20 = i19 + 4;
                if (uInt3 != 2) {
                    throw new HPSFRuntimeException("Value type of property ID 1 is not VT_I2 but " + uInt3 + ".");
                }
                uShort = LittleEndian.getUShort(bArr, i20);
            }
        }
        for (PropertyListEntry propertyListEntry5 : arrayList) {
            Property property = new Property(propertyListEntry5.f2513id, bArr, this.offset + ((long) propertyListEntry5.offset), propertyListEntry5.length, uShort);
            if (property.getID() == 1) {
                property = new Property(property.getID(), property.getType(), Integer.valueOf(uShort));
            }
            this.properties[i15] = property;
            i15++;
        }
        this.dictionary = (Map) getProperty(0L);
    }

    private Property[] remove(Property[] propertyArr, int i10) {
        int length = propertyArr.length - 1;
        Property[] propertyArr2 = new Property[length];
        if (i10 > 0) {
            System.arraycopy(propertyArr, 0, propertyArr2, 0, i10);
        }
        System.arraycopy(propertyArr, i10 + 1, propertyArr2, i10, length - i10);
        return propertyArr2;
    }

    public boolean equals(Object obj) {
        boolean zEquals;
        if (obj != null && (obj instanceof Section)) {
            Section section = (Section) obj;
            if (!section.getFormatID().equals(getFormatID())) {
                return false;
            }
            int length = getProperties().length;
            Property[] propertyArrRemove = new Property[length];
            int length2 = section.getProperties().length;
            Property[] propertyArrRemove2 = new Property[length2];
            System.arraycopy(getProperties(), 0, propertyArrRemove, 0, length);
            System.arraycopy(section.getProperties(), 0, propertyArrRemove2, 0, length2);
            Property property = null;
            Property property2 = null;
            int i10 = 0;
            while (true) {
                zEquals = true;
                if (i10 >= propertyArrRemove.length) {
                    break;
                }
                long id2 = propertyArrRemove[i10].getID();
                if (id2 == 0) {
                    property2 = propertyArrRemove[i10];
                    propertyArrRemove = remove(propertyArrRemove, i10);
                    i10--;
                }
                if (id2 == 1) {
                    propertyArrRemove = remove(propertyArrRemove, i10);
                    i10--;
                }
                i10++;
            }
            int i11 = 0;
            while (i11 < propertyArrRemove2.length) {
                long id3 = propertyArrRemove2[i11].getID();
                if (id3 == 0) {
                    property = propertyArrRemove2[i11];
                    propertyArrRemove2 = remove(propertyArrRemove2, i11);
                    i11--;
                }
                if (id3 == 1) {
                    propertyArrRemove2 = remove(propertyArrRemove2, i11);
                    i11--;
                }
                i11++;
            }
            if (propertyArrRemove.length != propertyArrRemove2.length) {
                return false;
            }
            if (property2 != null && property != null) {
                zEquals = property2.getValue().equals(property.getValue());
            } else if (property2 != null || property != null) {
                zEquals = false;
            }
            if (zEquals) {
                return Util.equals(propertyArrRemove, propertyArrRemove2);
            }
        }
        return false;
    }

    public int getCodepage() {
        Integer num = (Integer) getProperty(1L);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public Map<Long, String> getDictionary() {
        return this.dictionary;
    }

    public ClassID getFormatID() {
        return this.formatID;
    }

    public long getOffset() {
        return this.offset;
    }

    public String getPIDString(long j10) {
        Map<Long, String> map = this.dictionary;
        String pIDString = map != null ? map.get(Long.valueOf(j10)) : null;
        if (pIDString == null) {
            pIDString = SectionIDMap.getPIDString(getFormatID().getBytes(), j10);
        }
        return pIDString == null ? SectionIDMap.UNDEFINED : pIDString;
    }

    public Property[] getProperties() {
        return this.properties;
    }

    public Object getProperty(long j10) {
        int i10 = 0;
        this.wasNull = false;
        while (true) {
            Property[] propertyArr = this.properties;
            if (i10 >= propertyArr.length) {
                this.wasNull = true;
                return null;
            }
            if (j10 == propertyArr[i10].getID()) {
                return this.properties[i10].getValue();
            }
            i10++;
        }
    }

    public boolean getPropertyBooleanValue(int i10) {
        Boolean bool = (Boolean) getProperty(i10);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public int getPropertyCount() {
        return this.properties.length;
    }

    public int getPropertyIntValue(long j10) {
        Object property = getProperty(j10);
        if (property == null) {
            return 0;
        }
        if ((property instanceof Long) || (property instanceof Integer)) {
            return ((Number) property).intValue();
        }
        throw new HPSFRuntimeException("This property is not an integer type, but " + property.getClass().getName() + ".");
    }

    public int getSize() {
        return this.size;
    }

    public int hashCode() {
        long jHashCode = ((long) getFormatID().hashCode()) + 0;
        for (Property property : getProperties()) {
            jHashCode += (long) property.hashCode();
        }
        return (int) (jHashCode & 4294967295L);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        Property[] properties = getProperties();
        stringBuffer.append(getClass().getName());
        stringBuffer.append("[formatID: ");
        stringBuffer.append(getFormatID());
        stringBuffer.append(", offset: ");
        stringBuffer.append(getOffset());
        stringBuffer.append(", propertyCount: ");
        stringBuffer.append(getPropertyCount());
        stringBuffer.append(", size: ");
        stringBuffer.append(getSize());
        stringBuffer.append(", properties: [\n");
        for (Property property : properties) {
            stringBuffer.append(property.toString());
            stringBuffer.append(",\n");
        }
        stringBuffer.append("]]");
        return stringBuffer.toString();
    }

    public boolean wasNull() {
        return this.wasNull;
    }
}
