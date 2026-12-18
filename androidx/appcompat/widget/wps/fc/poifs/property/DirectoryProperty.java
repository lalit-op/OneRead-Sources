package androidx.appcompat.widget.wps.fc.poifs.property;

import androidx.appcompat.widget.wps.fc.codec.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class DirectoryProperty extends Property implements Parent {
    private List<Property> _children;
    private Set<String> _children_names;

    public static class PropertyComparator implements Comparator<Property> {
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
        
            if (r6.startsWith("__") != false) goto L9;
         */
        @Override // java.util.Comparator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public int compare(androidx.appcompat.widget.wps.fc.poifs.property.Property r5, androidx.appcompat.widget.wps.fc.poifs.property.Property r6) {
            /*
                r4 = this;
                java.lang.String r5 = r5.getName()
                java.lang.String r6 = r6.getName()
                int r0 = r5.length()
                int r1 = r6.length()
                int r0 = r0 - r1
                if (r0 != 0) goto L48
                java.lang.String r0 = "_VBA_PROJECT"
                int r1 = r5.compareTo(r0)
                r2 = 1
                if (r1 != 0) goto L1e
            L1c:
                r0 = 1
                goto L48
            L1e:
                int r0 = r6.compareTo(r0)
                r1 = -1
                if (r0 != 0) goto L27
            L25:
                r0 = -1
                goto L48
            L27:
                java.lang.String r0 = "__"
                boolean r3 = r5.startsWith(r0)
                if (r3 == 0) goto L3a
                boolean r3 = r6.startsWith(r0)
                if (r3 == 0) goto L3a
            L35:
                int r0 = r5.compareToIgnoreCase(r6)
                goto L48
            L3a:
                boolean r3 = r5.startsWith(r0)
                if (r3 == 0) goto L41
                goto L1c
            L41:
                boolean r0 = r6.startsWith(r0)
                if (r0 == 0) goto L35
                goto L25
            L48:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.wps.fc.poifs.property.DirectoryProperty.PropertyComparator.compare(androidx.appcompat.widget.wps.fc.poifs.property.Property, androidx.appcompat.widget.wps.fc.poifs.property.Property):int");
        }

        @Override // java.util.Comparator
        public boolean equals(Object obj) {
            return this == obj;
        }
    }

    public DirectoryProperty(int i10, byte[] bArr, int i11) {
        super(i10, bArr, i11);
        this._children = new ArrayList();
        this._children_names = new HashSet();
    }

    public DirectoryProperty(String str) {
        this._children = new ArrayList();
        this._children_names = new HashSet();
        setName(str);
        setSize(0);
        setPropertyType((byte) 1);
        setStartBlock(0);
        setNodeColor((byte) 1);
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.property.Parent
    public void addChild(Property property) throws IOException {
        String name = property.getName();
        if (this._children_names.contains(name)) {
            throw new IOException(a.i("Duplicate name \"", name, "\""));
        }
        this._children_names.add(name);
        this._children.add(property);
    }

    public boolean changeName(Property property, String str) {
        String name = property.getName();
        property.setName(str);
        String name2 = property.getName();
        if (this._children_names.contains(name2)) {
            property.setName(name);
            return false;
        }
        this._children_names.add(name2);
        this._children_names.remove(name);
        return true;
    }

    public boolean deleteChild(Property property) {
        boolean zRemove = this._children.remove(property);
        if (zRemove) {
            this._children_names.remove(property.getName());
        }
        return zRemove;
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.property.Parent
    public Iterator<Property> getChildren() {
        return this._children.iterator();
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.property.Property
    public boolean isDirectory() {
        return true;
    }

    @Override // androidx.appcompat.widget.wps.fc.poifs.property.Property
    public void preWrite() {
        Property property;
        if (this._children.size() > 0) {
            Child[] childArr = (Property[]) this._children.toArray(new Property[0]);
            Arrays.sort(childArr, new PropertyComparator());
            int length = childArr.length / 2;
            setChildProperty(childArr[length].getIndex());
            childArr[0].setPreviousChild(null);
            childArr[0].setNextChild(null);
            for (int i10 = 1; i10 < length; i10++) {
                childArr[i10].setPreviousChild(childArr[i10 - 1]);
                childArr[i10].setNextChild(null);
            }
            if (length != 0) {
                childArr[length].setPreviousChild(childArr[length - 1]);
            }
            if (length != childArr.length - 1) {
                Property property2 = childArr[length];
                int i11 = length + 1;
                Property property3 = childArr[i11];
                while (true) {
                    property2.setNextChild(property3);
                    if (i11 >= childArr.length - 1) {
                        break;
                    }
                    childArr[i11].setPreviousChild(null);
                    property2 = childArr[i11];
                    i11++;
                    property3 = childArr[i11];
                }
                childArr[childArr.length - 1].setPreviousChild(null);
                property = childArr[childArr.length - 1];
            } else {
                property = childArr[length];
            }
            property.setNextChild(null);
        }
    }
}
