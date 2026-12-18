package androidx.appcompat.widget.wps.fc.ddf;

import androidx.appcompat.widget.wps.fc.util.LittleEndian;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class EscherPropertyFactory {
    public List<EscherProperty> createProperties(byte[] bArr, int i10, short s10) {
        EscherProperty escherArrayProperty;
        ArrayList<EscherProperty> arrayList = new ArrayList();
        for (int i11 = 0; i11 < s10; i11++) {
            short s11 = LittleEndian.getShort(bArr, i10);
            int i12 = LittleEndian.getInt(bArr, i10 + 2);
            short s12 = (short) (s11 & 16383);
            boolean z10 = (s11 & Short.MIN_VALUE) != 0;
            byte propertyType = EscherProperties.getPropertyType(s12);
            if (propertyType == 1) {
                escherArrayProperty = new EscherBoolProperty(s11, i12);
            } else if (propertyType == 2) {
                escherArrayProperty = new EscherRGBProperty(s11, i12);
            } else if (propertyType == 3) {
                escherArrayProperty = new EscherShapePathProperty(s11, i12);
            } else if (z10) {
                escherArrayProperty = propertyType == 5 ? new EscherArrayProperty(s11, new byte[i12]) : new EscherComplexProperty(s11, new byte[i12]);
            } else {
                escherArrayProperty = new EscherSimpleProperty(s11, i12);
            }
            arrayList.add(escherArrayProperty);
            i10 += 6;
        }
        for (EscherProperty escherProperty : arrayList) {
            if (escherProperty instanceof EscherComplexProperty) {
                if (escherProperty instanceof EscherArrayProperty) {
                    i10 = ((EscherArrayProperty) escherProperty).setArrayData(bArr, i10) + i10;
                } else {
                    byte[] complexData = ((EscherComplexProperty) escherProperty).getComplexData();
                    System.arraycopy(bArr, i10, complexData, 0, complexData.length);
                    i10 += complexData.length;
                }
            }
        }
        return arrayList;
    }
}
