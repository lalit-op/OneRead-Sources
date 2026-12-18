package androidx.appcompat.widget.wps.fc.ppt.reader;

import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.io.SAXReader;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationship;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationshipTypes;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ZipPackage;
import androidx.appcompat.widget.wps.fc.ppt.ShapeManage;
import androidx.appcompat.widget.wps.system.g;
import c2.c;
import c2.d;
import c2.f;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MasterReader {
    private static MasterReader masterReader = new MasterReader();
    private int styleIndex = 10;

    public static MasterReader instance() {
        return masterReader;
    }

    private void processBackgroundAndFill(g gVar, c cVar, ZipPackage zipPackage, PackagePart packagePart, Element element) {
        Element element2 = element.element("bg");
        if (element2 != null) {
            cVar.f4831a = BackgroundReader.instance().getBackground(gVar, zipPackage, packagePart, cVar, element2);
        }
    }

    private void processClrMap(c cVar, ZipPackage zipPackage, PackagePart packagePart, Element element) throws IOException {
        PackagePart part;
        PackageRelationship relationship = packagePart.getRelationshipsByType(PackageRelationshipTypes.THEME_PART).getRelationship(0);
        if (relationship == null || (part = zipPackage.getPart(relationship.getTargetURI())) == null) {
            return;
        }
        Map<String, Integer> themeColorMap = ThemeReader.instance().getThemeColorMap(part);
        Element element2 = element.element("clrMap");
        if (element2 != null) {
            for (int i10 = 0; i10 < element2.attributeCount(); i10++) {
                String name = element2.attribute(i10).getName();
                String strAttributeValue = element2.attributeValue(name);
                if (!name.equals(strAttributeValue)) {
                    cVar.f4832b.put(strAttributeValue, Integer.valueOf(themeColorMap.get(strAttributeValue).intValue()));
                }
                cVar.f4832b.put(name, Integer.valueOf(themeColorMap.get(strAttributeValue).intValue()));
            }
        }
    }

    private void processStyle(g gVar, c cVar, Element element) {
        Element element2 = element.element("txStyles");
        if (element2 != null) {
            StyleReader.instance().setStyleIndex(this.styleIndex);
            cVar.f4835f = StyleReader.instance().getStyles(gVar, cVar, null, element2.element("titleStyle"));
            cVar.f4836g = StyleReader.instance().getStyles(gVar, cVar, null, element2.element("bodyStyle"));
            cVar.f4837h = StyleReader.instance().getStyles(gVar, cVar, null, element2.element("otherStyle"));
            this.styleIndex = StyleReader.instance().getStyleIndex();
        }
    }

    private void processTextStyle(g gVar, c cVar, Element element) {
        Iterator itElementIterator = element.elementIterator();
        while (itElementIterator.hasNext()) {
            Element element2 = (Element) itElementIterator.next();
            String placeholderType = ReaderKit.instance().getPlaceholderType(element2);
            if ("ctrTitle".equals(placeholderType)) {
                placeholderType = "title";
            }
            int placeholderIdx = ReaderKit.instance().getPlaceholderIdx(element2);
            Element element3 = element2.element("txBody");
            if (element3 != null) {
                Element element4 = element3.element("lstStyle");
                StyleReader.instance().setStyleIndex(this.styleIndex);
                if (!(("title".equals(placeholderType) || "ctrTitle".equals(placeholderType) || "dt".equals(placeholderType) || "ftr".equals(placeholderType) || "sldNum".equals(placeholderType)) ? false : true)) {
                    cVar.f4833c.put(placeholderType, StyleReader.instance().getStyles(gVar, cVar, element2, element4));
                } else if (placeholderIdx > 0) {
                    cVar.d.put(Integer.valueOf(placeholderIdx), StyleReader.instance().getStyles(gVar, cVar, element2, element4));
                }
                this.styleIndex = StyleReader.instance().getStyleIndex();
            }
        }
    }

    public void dispose() {
        this.styleIndex = 10;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x009f  */
    public c getMasterData(g gVar, ZipPackage zipPackage, PackagePart packagePart, d dVar) throws IOException {
        InputStream inputStream;
        c cVar;
        c cVar2;
        d dVar2 = dVar;
        SAXReader sAXReader = new SAXReader();
        InputStream inputStream2 = packagePart.getInputStream();
        Element rootElement = sAXReader.read(inputStream2).getRootElement();
        if (rootElement != null) {
            c cVar3 = new c();
            processClrMap(cVar3, zipPackage, packagePart, rootElement);
            processStyle(gVar, cVar3, rootElement);
            Element element = rootElement.element("cSld");
            if (element != null) {
                processBackgroundAndFill(gVar, cVar3, zipPackage, packagePart, element);
                Element element2 = element.element("spTree");
                if (element2 != null) {
                    processTextStyle(gVar, cVar3, element2);
                    f fVar = new f();
                    fVar.f4850c = 0;
                    Iterator itElementIterator = element2.elementIterator();
                    while (itElementIterator.hasNext()) {
                        ShapeManage.instance().processShape(gVar, zipPackage, packagePart, null, cVar3, null, null, fVar, (byte) 0, (Element) itElementIterator.next(), null, 1.0f, 1.0f);
                        dVar2 = dVar2;
                        inputStream2 = inputStream2;
                    }
                    cVar2 = cVar3;
                    inputStream = inputStream2;
                    d dVar3 = dVar2;
                    if (fVar.f() > 0) {
                        int size = dVar3.d.size();
                        dVar3.d.add(fVar);
                        cVar2.f4838i = size;
                    }
                } else {
                    cVar2 = cVar3;
                    inputStream = inputStream2;
                }
            } else {
                cVar2 = cVar3;
                inputStream = inputStream2;
            }
            cVar = cVar2;
        } else {
            inputStream = inputStream2;
            cVar = null;
        }
        inputStream.close();
        return cVar;
    }
}
