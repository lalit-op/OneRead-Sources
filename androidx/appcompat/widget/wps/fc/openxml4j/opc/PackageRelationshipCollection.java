package androidx.appcompat.widget.wps.fc.openxml4j.opc;

import a.a;
import androidx.appcompat.widget.wps.fc.dom4j.Attribute;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.ElementHandler;
import androidx.appcompat.widget.wps.fc.dom4j.ElementPath;
import androidx.appcompat.widget.wps.fc.dom4j.io.SAXReader;
import androidx.appcompat.widget.wps.fc.openxml4j.exceptions.InvalidFormatException;
import androidx.appcompat.widget.wps.fc.util.POILogFactory;
import androidx.appcompat.widget.wps.fc.util.POILogger;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class PackageRelationshipCollection implements Iterable<PackageRelationship> {
    private static POILogger logger = POILogFactory.getLogger(PackageRelationshipCollection.class);
    private ZipPackage container;
    boolean fCorePropertiesRelationship;
    private PackagePartName partName;
    private PackagePart relationshipPart;
    private TreeMap<String, PackageRelationship> relationshipsByID;
    private TreeMap<String, PackageRelationship> relationshipsByType;
    private PackagePart sourcePart;

    public class SaxHandler implements ElementHandler {
        public SaxHandler() {
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onEnd(ElementPath elementPath) {
            Element current = elementPath.getCurrent();
            try {
                if (current.getName().equals(PackageRelationship.RELATIONSHIP_TAG_NAME)) {
                    String value = current.attribute(PackageRelationship.ID_ATTRIBUTE_NAME).getValue();
                    String value2 = current.attribute(PackageRelationship.TYPE_ATTRIBUTE_NAME).getValue();
                    if (value2.equals(PackageRelationshipTypes.CORE_PROPERTIES)) {
                        PackageRelationshipCollection packageRelationshipCollection = PackageRelationshipCollection.this;
                        if (packageRelationshipCollection.fCorePropertiesRelationship) {
                            throw new InvalidFormatException("OPC Compliance error [M4.1]: there is more than one core properties relationship in the package !");
                        }
                        packageRelationshipCollection.fCorePropertiesRelationship = true;
                    }
                    Attribute attribute = current.attribute(PackageRelationship.TARGET_MODE_ATTRIBUTE_NAME);
                    TargetMode targetMode = TargetMode.INTERNAL;
                    if (attribute != null && !attribute.getValue().toLowerCase().equals("internal")) {
                        targetMode = TargetMode.EXTERNAL;
                    }
                    String value3 = "";
                    try {
                        value3 = current.attribute(PackageRelationship.TARGET_ATTRIBUTE_NAME).getValue();
                        PackageRelationshipCollection.this.addRelationship(PackagingURIHelper.toURI(value3), targetMode, value2, value);
                    } catch (URISyntaxException e4) {
                        PackageRelationshipCollection.logger.log(POILogger.ERROR, (Object) ("Cannot convert " + value3 + " in a valid relationship URI-> ignored"), (Throwable) e4);
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            current.detach();
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onStart(ElementPath elementPath) {
        }
    }

    public PackageRelationshipCollection() {
        this.relationshipsByID = new TreeMap<>();
        this.relationshipsByType = new TreeMap<>();
    }

    public PackageRelationshipCollection(PackagePart packagePart) {
        this(packagePart._container, packagePart);
    }

    public PackageRelationshipCollection(PackageRelationshipCollection packageRelationshipCollection, String str) {
        this();
        for (PackageRelationship packageRelationship : packageRelationshipCollection.relationshipsByID.values()) {
            if (str == null || packageRelationship.getRelationshipType().equals(str)) {
                addRelationship(packageRelationship);
            }
        }
    }

    public PackageRelationshipCollection(ZipPackage zipPackage) {
        this(zipPackage, (PackagePart) null);
    }

    public PackageRelationshipCollection(ZipPackage zipPackage, PackagePart packagePart) throws InvalidFormatException {
        this();
        if (zipPackage == null) {
            throw new IllegalArgumentException("container");
        }
        if (packagePart != null && packagePart.isRelationshipPart()) {
            throw new IllegalArgumentException("part");
        }
        this.container = zipPackage;
        this.sourcePart = packagePart;
        PackagePartName relationshipPartName = getRelationshipPartName(packagePart);
        this.partName = relationshipPartName;
        if (zipPackage.containPart(relationshipPartName)) {
            PackagePart part = zipPackage.getPart(this.partName);
            this.relationshipPart = part;
            parseRelationshipsPart(part);
        }
    }

    private static PackagePartName getRelationshipPartName(PackagePart packagePart) {
        return PackagingURIHelper.getRelationshipPartName(packagePart == null ? PackagingURIHelper.PACKAGE_ROOT_PART_NAME : packagePart.getPartName());
    }

    private void parseRelationshipsPart(PackagePart packagePart) throws InvalidFormatException {
        try {
            this.fCorePropertiesRelationship = false;
            SAXReader sAXReader = new SAXReader();
            logger.log(POILogger.DEBUG, "Parsing relationship: " + packagePart.getPartName());
            InputStream inputStream = packagePart.getInputStream();
            sAXReader.addHandler("/Relationships/Relationship", new SaxHandler());
            sAXReader.read(inputStream);
            inputStream.close();
        } catch (Exception e4) {
            logger.log(POILogger.ERROR, (Throwable) e4);
            throw new InvalidFormatException(e4.getMessage());
        }
    }

    public PackageRelationship addRelationship(URI uri, TargetMode targetMode, String str, String str2) {
        String str3;
        String string;
        if (str2 == null) {
            int i10 = 0;
            do {
                StringBuilder sb2 = new StringBuilder("rId");
                i10++;
                sb2.append(i10);
                string = sb2.toString();
            } while (this.relationshipsByID.get(string) != null);
            str3 = string;
        } else {
            str3 = str2;
        }
        PackageRelationship packageRelationship = new PackageRelationship(this.container, this.sourcePart, uri, targetMode, str, str3);
        this.relationshipsByID.put(packageRelationship.getId(), packageRelationship);
        this.relationshipsByType.put(packageRelationship.getRelationshipType(), packageRelationship);
        return packageRelationship;
    }

    public void addRelationship(PackageRelationship packageRelationship) {
        this.relationshipsByID.put(packageRelationship.getId(), packageRelationship);
        this.relationshipsByType.put(packageRelationship.getRelationshipType(), packageRelationship);
    }

    public void clear() {
        this.relationshipsByID.clear();
        this.relationshipsByType.clear();
    }

    public PackageRelationship getRelationship(int i10) {
        if (i10 < 0 || i10 > this.relationshipsByID.values().size()) {
            throw new IllegalArgumentException("index");
        }
        int i11 = 0;
        for (PackageRelationship packageRelationship : this.relationshipsByID.values()) {
            int i12 = i11 + 1;
            if (i10 == i11) {
                return packageRelationship;
            }
            i11 = i12;
        }
        return null;
    }

    public PackageRelationship getRelationshipByID(String str) {
        return this.relationshipsByID.get(str);
    }

    public PackageRelationshipCollection getRelationships(String str) {
        return new PackageRelationshipCollection(this, str);
    }

    @Override // java.lang.Iterable
    public Iterator<PackageRelationship> iterator() {
        return this.relationshipsByID.values().iterator();
    }

    public Iterator<PackageRelationship> iterator(String str) {
        ArrayList arrayList = new ArrayList();
        for (PackageRelationship packageRelationship : this.relationshipsByID.values()) {
            if (packageRelationship.getRelationshipType().equals(str)) {
                arrayList.add(packageRelationship);
            }
        }
        return arrayList.iterator();
    }

    public void removeRelationship(PackageRelationship packageRelationship) {
        if (packageRelationship == null) {
            throw new IllegalArgumentException("rel");
        }
        this.relationshipsByID.values().remove(packageRelationship);
        this.relationshipsByType.values().remove(packageRelationship);
    }

    public void removeRelationship(String str) {
        PackageRelationship packageRelationship;
        TreeMap<String, PackageRelationship> treeMap = this.relationshipsByID;
        if (treeMap == null || this.relationshipsByType == null || (packageRelationship = treeMap.get(str)) == null) {
            return;
        }
        this.relationshipsByID.remove(packageRelationship.getId());
        this.relationshipsByType.values().remove(packageRelationship);
    }

    public int size() {
        return this.relationshipsByID.values().size();
    }

    public String toString() {
        String str;
        StringBuilder sbK;
        StringBuilder sbK2;
        StringBuilder sbK3;
        if (this.relationshipsByID == null) {
            str = "relationshipsByID=null";
        } else {
            str = this.relationshipsByID.size() + " relationship(s) = [";
        }
        PackagePart packagePart = this.relationshipPart;
        if (packagePart == null || packagePart._partName == null) {
            sbK = a.k(str, ",relationshipPart=null");
        } else {
            sbK = a.k(str, ",");
            sbK.append(this.relationshipPart._partName);
        }
        String string = sbK.toString();
        PackagePart packagePart2 = this.sourcePart;
        if (packagePart2 == null || packagePart2._partName == null) {
            sbK2 = a.k(string, ",sourcePart=null");
        } else {
            sbK2 = a.k(string, ",");
            sbK2.append(this.sourcePart._partName);
        }
        String string2 = sbK2.toString();
        if (this.partName != null) {
            sbK3 = a.k(string2, ",");
            sbK3.append(this.partName);
        } else {
            sbK3 = a.k(string2, ",uri=null)");
        }
        return androidx.appcompat.widget.wps.fc.codec.a.h(sbK3.toString(), "]");
    }
}
