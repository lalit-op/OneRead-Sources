package androidx.appcompat.widget.wps.fc.openxml4j.opc;

import androidx.appcompat.widget.wps.fc.openxml4j.exceptions.InvalidOperationException;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class PackagePartCollection extends TreeMap<PackagePartName, PackagePart> {
    private static final long serialVersionUID = 2515031135957635515L;

    @Override // java.util.TreeMap, java.util.AbstractMap
    public Object clone() {
        return super.clone();
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
    public PackagePart put(PackagePartName packagePartName, PackagePart packagePart) {
        if (containsKey(packagePartName)) {
            throw new InvalidOperationException("You can't add a part with a part name derived from another part ! [M1.11]");
        }
        return (PackagePart) super.put(packagePartName, packagePart);
    }

    @Override // java.util.TreeMap, java.util.AbstractMap, java.util.Map
    public PackagePart remove(Object obj) {
        return (PackagePart) super.remove(obj);
    }
}
