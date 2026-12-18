package androidx.appcompat.widget.wps.fc.ppt.reader;

import a.m;
import androidx.appcompat.widget.wps.fc.dom4j.Document;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.io.SAXReader;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationship;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ZipPackage;
import androidx.appcompat.widget.wps.fc.ppt.attribute.ParaAttr;
import androidx.appcompat.widget.wps.fc.ppt.attribute.SectionAttr;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.system.g;
import c2.c;
import c2.d;
import c2.f;
import i2.e;
import i2.k;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1.b;
import w1.h;
import w1.n;
import x1.a;

/* JADX INFO: loaded from: classes.dex */
public class SmartArtReader {
    private static SmartArtReader reader = new SmartArtReader();

    private b getBackgrouond(g gVar, ZipPackage zipPackage, PackagePart packagePart, d dVar, c cVar, c2.b bVar, f fVar, Element element, int i10) {
        b bVar2;
        String strAttributeValue;
        if (element.attribute("useBgFill") == null || (strAttributeValue = element.attributeValue("useBgFill")) == null || strAttributeValue.length() <= 0 || Integer.parseInt(strAttributeValue) <= 0) {
            bVar2 = null;
        } else {
            bVar2 = fVar.f4854h;
            if (bVar2 == null) {
                if (bVar != null) {
                    bVar2 = bVar.f4825a;
                }
                if (bVar2 == null && cVar != null) {
                    bVar2 = cVar.f4831a;
                }
            }
        }
        Element element2 = element.element("spPr");
        String name = element.getName();
        if (bVar2 != null || element2.element("noFill") != null || name.equals("cxnSp")) {
            return bVar2;
        }
        b bVarProcessBackground = BackgroundReader.instance().processBackground(gVar, zipPackage, packagePart, cVar, element2);
        return (bVarProcessBackground != null || i10 == 19 || i10 == 185 || i10 == 85 || i10 == 86 || i10 == 186 || i10 == 87 || i10 == 88 || i10 == 233) ? bVarProcessBackground : BackgroundReader.instance().processBackground(gVar, zipPackage, packagePart, cVar, element.element("style"));
    }

    private w1.g getTextBoxData(g gVar, c cVar, c2.b bVar, Element element) {
        Element element2 = element.element("txXfrm");
        Rectangle shapeAnchor = element2 != null ? ReaderKit.instance().getShapeAnchor(element2, 1.0f, 1.0f) : null;
        Element element3 = element.element("txBody");
        if (element3 == null) {
            return null;
        }
        n nVar = new n();
        nVar.d = shapeAnchor;
        k kVar = new k();
        kVar.f12264a = 0L;
        nVar.f17438l = kVar;
        e eVar = kVar.f12266c;
        float f10 = shapeAnchor.width;
        float f11 = a.f18673i;
        i2.b bVar2 = (i2.b) eVar;
        bVar2.e((short) 8192, (int) (f10 * f11));
        bVar2.e((short) 8193, (int) (shapeAnchor.height * f11));
        SectionAttr.instance().setSectionAttribute(element3.element("bodyPr"), eVar, bVar != null ? bVar.b(0, null) : null, cVar != null ? cVar.b(0, null) : null, false);
        kVar.f12265b = ParaAttr.instance().processParagraph(gVar, cVar, bVar, null, kVar, element.element("style"), element3, "dgm", 0);
        k kVar2 = nVar.f17438l;
        if (kVar2 != null && kVar2.getText() != null && nVar.f17438l.getText().length() > 0 && !"\n".equals(nVar.f17438l.getText())) {
            ReaderKit.instance().processRotation(nVar, element.element("txXfrm"));
        }
        Element element4 = element3.element("bodyPr");
        if (element4 != null) {
            String strAttributeValue = element4.attributeValue("wrap");
            nVar.f17437k = strAttributeValue == null || "square".equalsIgnoreCase(strAttributeValue);
        }
        return nVar;
    }

    public static SmartArtReader instance() {
        return reader;
    }

    private w1.g processAutoShape(g gVar, ZipPackage zipPackage, PackagePart packagePart, d dVar, c cVar, c2.b bVar, f fVar, Element element) {
        int i10;
        Float[] fArr;
        byte b10;
        byte b11;
        Float[] fArr2;
        List listElements;
        String strAttributeValue;
        Element element2 = element.element("spPr");
        if (element2 == null) {
            return null;
        }
        Rectangle shapeAnchor = ReaderKit.instance().getShapeAnchor(element2.element("xfrm"), 1.0f, 1.0f);
        String placeholderName = ReaderKit.instance().getPlaceholderName(element);
        boolean z10 = true;
        int iX = element.getName().equals("cxnSp") ? 20 : (placeholderName.contains("Text Box") || placeholderName.contains("TextBox")) ? 1 : 0;
        Element element3 = element2.element("prstGeom");
        if (element3 != null) {
            if (element3.attribute("prst") != null && (strAttributeValue = element3.attributeValue("prst")) != null && strAttributeValue.length() > 0) {
                iX = fd.b.x(strAttributeValue);
            }
            Element element4 = element3.element("avLst");
            if (element4 == null || (listElements = element4.elements("gd")) == null || listElements.size() <= 0) {
                fArr2 = null;
            } else {
                fArr2 = new Float[listElements.size()];
                for (int i11 = 0; i11 < listElements.size(); i11++) {
                    fArr2[i11] = Float.valueOf(Float.parseFloat(((Element) listElements.get(i11)).attributeValue("fmla").substring(4)) / 100000.0f);
                }
            }
            i10 = iX;
            fArr = fArr2;
        } else if (element2.element("custGeom") != null) {
            fArr = null;
            i10 = UnknownRecord.BITMAP_00E9;
        } else {
            i10 = iX;
            fArr = null;
        }
        Float[] fArr3 = fArr;
        int i12 = i10;
        b backgrouond = getBackgrouond(gVar, zipPackage, packagePart, dVar, cVar, bVar, fVar, element, i12);
        r1.c cVarU = rb.a.u(gVar, zipPackage, packagePart, cVar, element);
        Element element5 = element2.element("ln");
        Element element6 = element.element("style");
        if (element5 == null ? element6 == null || element6.element("lnRef") == null : element5.element("noFill") != null) {
            z10 = false;
        }
        if (i12 == 20 || i12 == 32 || i12 == 34 || i12 == 38) {
            h hVar = new h();
            hVar.f17411k = i12;
            hVar.d = shapeAnchor;
            hVar.f17412l = fArr3;
            hVar.f17405i = cVarU;
            if (element5 != null) {
                Element element7 = element5.element("headEnd");
                if (element7 != null && element7.attribute("type") != null && (b11 = w1.d.b(element7.attributeValue("type"))) != 0) {
                    hVar.o(b11, w1.d.a(element7.attributeValue("w")), w1.d.a(element7.attributeValue("len")));
                }
                Element element8 = element5.element("tailEnd");
                if (element8 != null && element8.attribute("type") != null && (b10 = w1.d.b(element8.attributeValue("type"))) != 0) {
                    hVar.o(b10, w1.d.a(element8.attributeValue("w")), w1.d.a(element8.attributeValue("len")));
                }
            }
            processGrpRotation(hVar, element2);
            return hVar;
        }
        if (i12 == 233) {
            w1.c cVar2 = new w1.c();
            m.m0(cVar2, element, backgrouond, z10, cVarU != null ? cVarU.f15682b : null, element5, shapeAnchor);
            cVar2.f17411k = i12;
            processGrpRotation(cVar2, element2);
            cVar2.f17405i = cVarU;
            return cVar2;
        }
        if (backgrouond == null && cVarU == null) {
            return null;
        }
        w1.e eVar = new w1.e(i12);
        eVar.d = shapeAnchor;
        if (backgrouond != null) {
            eVar.f17400c = backgrouond;
        }
        if (cVarU != null) {
            eVar.f17405i = cVarU;
        }
        eVar.f17412l = fArr3;
        processGrpRotation(eVar, element2);
        return eVar;
    }

    private void processGrpRotation(w1.g gVar, Element element) {
        ReaderKit.instance().processRotation(element, gVar);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x009b  */
    public w1.k read(g gVar, ZipPackage zipPackage, d dVar, c cVar, c2.b bVar, f fVar, PackagePart packagePart, PackagePart packagePart2) {
        r1.c cVar2;
        Element element;
        Element element2;
        String strAttributeValue;
        PackageRelationship relationship;
        int iRound;
        SAXReader sAXReader = new SAXReader();
        InputStream inputStream = packagePart2.getInputStream();
        Document document = sAXReader.read(inputStream);
        inputStream.close();
        Element rootElement = document.getRootElement();
        b bVarProcessBackground = BackgroundReader.instance().processBackground(gVar, zipPackage, packagePart2, cVar, rootElement.element("bg"));
        Element element3 = rootElement.element("whole").element("ln");
        if (element3 == null || element3.element("noFill") != null) {
            cVar2 = null;
        } else {
            if (element3.attributeValue("w") != null) {
                float f10 = Integer.parseInt(element3.attributeValue("w"));
                boolean z10 = a.f18666a;
                iRound = Math.round((f10 * 96.0f) / 914400.0f);
            } else {
                iRound = 1;
            }
            Element element4 = element3.element("prstDash");
            boolean z11 = (element4 == null || "solid".equalsIgnoreCase(element4.attributeValue("val"))) ? false : true;
            b bVarProcessBackground2 = BackgroundReader.instance().processBackground(gVar, zipPackage, packagePart2, cVar, element3);
            if (bVarProcessBackground2 != null) {
                cVar2 = new r1.c();
                cVar2.f15682b = bVarProcessBackground2;
                cVar2.f15680a = iRound;
                cVar2.f15683c = z11;
            } else {
                cVar2 = null;
            }
        }
        Element element5 = rootElement.element("extLst");
        PackagePart part = (element5 == null || (element = element5.element("ext")) == null || (element2 = element.element("dataModelExt")) == null || (strAttributeValue = element2.attributeValue("relId")) == null || (relationship = packagePart.getRelationship(strAttributeValue)) == null) ? null : zipPackage.getPart(relationship.getTargetURI());
        if (part == null) {
            return null;
        }
        InputStream inputStream2 = part.getInputStream();
        Document document2 = sAXReader.read(inputStream2);
        inputStream2.close();
        w1.k kVar = new w1.k();
        kVar.f17400c = bVarProcessBackground;
        kVar.f17405i = cVar2;
        Element element6 = document2.getRootElement().element("spTree");
        if (element6 != null) {
            Iterator itElementIterator = element6.elementIterator("sp");
            while (itElementIterator.hasNext()) {
                Element element7 = (Element) itElementIterator.next();
                w1.g gVarProcessAutoShape = processAutoShape(gVar, zipPackage, part, dVar, cVar, bVar, fVar, element7);
                ArrayList arrayList = kVar.f17421k;
                if (gVarProcessAutoShape != null) {
                    gVarProcessAutoShape.i(kVar);
                    arrayList.add(gVarProcessAutoShape);
                }
                w1.g textBoxData = getTextBoxData(gVar, cVar, bVar, element7);
                if (textBoxData != null) {
                    arrayList.add(textBoxData);
                }
            }
        }
        return kVar;
    }
}
