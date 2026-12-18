package androidx.appcompat.widget.wps.fc.poifs.property;

import androidx.appcompat.widget.wps.fc.poifs.storage.ListManagedBlock;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class PropertyFactory {
    private PropertyFactory() {
    }

    public static List<Property> convertToProperties(ListManagedBlock[] listManagedBlockArr) {
        ArrayList arrayList = new ArrayList();
        for (ListManagedBlock listManagedBlock : listManagedBlockArr) {
            convertToProperties(listManagedBlock.getData(), arrayList);
        }
        return arrayList;
    }

    public static void convertToProperties(byte[] bArr, List<Property> list) {
        Property directoryProperty;
        int length = bArr.length / 128;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            byte b10 = bArr[i10 + 66];
            if (b10 == 1) {
                directoryProperty = new DirectoryProperty(list.size(), bArr, i10);
            } else if (b10 != 2) {
                directoryProperty = b10 != 5 ? null : new RootProperty(list.size(), bArr, i10);
            } else {
                directoryProperty = new DocumentProperty(list.size(), bArr, i10);
            }
            list.add(directoryProperty);
            i10 += 128;
        }
    }
}
