package androidx.appcompat.widget.wps.fc.xls.Reader.drawing;

import a.m;
import androidx.appcompat.widget.wps.fc.dom4j.Document;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.io.SAXReader;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ZipPackage;
import androidx.appcompat.widget.wps.fc.ppt.attribute.ParaAttr;
import androidx.appcompat.widget.wps.fc.ppt.attribute.RunAttr;
import androidx.appcompat.widget.wps.fc.ppt.attribute.SectionAttr;
import androidx.appcompat.widget.wps.fc.ppt.reader.ReaderKit;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.system.g;
import com.google.ads.ADRequestList;
import i2.b;
import i2.e;
import i2.h;
import i2.i;
import i2.k;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n2.d;
import r1.c;
import w1.n;
import x1.a;

/* JADX INFO: loaded from: classes.dex */
public class SmartArtReader {
    private static SmartArtReader reader = new SmartArtReader();
    private int offset;
    private d sheet;

    private n getTextBoxData(g gVar, Element element) {
        Element element2 = element.element("txXfrm");
        Rectangle shapeAnchor = element2 != null ? ReaderKit.instance().getShapeAnchor(element2, 1.0f, 1.0f) : null;
        Element element3 = element.element("txBody");
        if (element3 == null) {
            return null;
        }
        n nVar = new n();
        k kVar = new k();
        kVar.f12264a = 0L;
        nVar.f17438l = kVar;
        e eVar = kVar.f12266c;
        float f10 = shapeAnchor.width;
        float f11 = a.f18673i;
        b bVar = (b) eVar;
        bVar.e((short) 8192, Math.round(f10 * f11));
        bVar.e((short) 8193, Math.round(shapeAnchor.height * f11));
        float f12 = f11 * 2.0f;
        bVar.e((short) 8194, Math.round(f12));
        bVar.e((short) 8195, Math.round(f12));
        bVar.e((short) 8196, 0);
        bVar.e((short) 8197, 0);
        Element element4 = element2.element("bodyPr");
        SectionAttr.instance().setSectionAttribute(element4, eVar, null, null, false);
        if (element4 != null) {
            String strAttributeValue = element4.attributeValue("wrap");
            nVar.f17437k = strAttributeValue == null || "square".equalsIgnoreCase(strAttributeValue);
        }
        kVar.f12265b = processParagraph(gVar, kVar, element3);
        nVar.d = shapeAnchor;
        k kVar2 = nVar.f17438l;
        if (kVar2 != null && kVar2.getText() != null && nVar.f17438l.getText().length() > 0 && !"\n".equals(nVar.f17438l.getText())) {
            ReaderKit.instance().processRotation(nVar, element.element("txXfrm"));
        }
        return nVar;
    }

    public static SmartArtReader instance() {
        return reader;
    }

    private int processParagraph(g gVar, k kVar, Element element) {
        this.offset = 0;
        for (Element element2 : element.elements("p")) {
            Element element3 = element2.element("pPr");
            i iVar = new i();
            iVar.f12264a = this.offset;
            ParaAttr.instance().setParaAttribute(gVar, element3, iVar.f12266c, null, -1, -1, 0, false, false);
            i iVarProcessRun = processRun(gVar, kVar, iVar, element2, null);
            iVarProcessRun.f12265b = this.offset;
            kVar.a(iVarProcessRun);
        }
        return this.offset;
    }

    private i processRun(g gVar, k kVar, i iVar, Element element, e eVar) {
        String text;
        int length;
        Element element2;
        i iVar2 = iVar;
        List<Element> listElements = element.elements(ADRequestList.ORDER_R);
        if (listElements.size() == 0) {
            h hVar = new h("\n");
            Element element3 = element.element("pPr");
            if (element3 != null && (element2 = element3.element("rPr")) != null) {
                RunAttr.instance().setRunAttribute(this.sheet, element2, hVar.f12266c, eVar);
            }
            int i10 = this.offset;
            hVar.f12264a = i10;
            int i11 = i10 + 1;
            this.offset = i11;
            hVar.f12265b = i11;
            iVar2.a(hVar);
            return iVar2;
        }
        e eVar2 = eVar;
        h hVar2 = null;
        for (Element element4 : listElements) {
            if (element4.getName().equalsIgnoreCase(ADRequestList.ORDER_R)) {
                Element element5 = element4.element("t");
                if (element5 != null && (length = (text = element5.getText()).length()) >= 0) {
                    hVar2 = new h(text);
                    RunAttr.instance().setRunAttribute(this.sheet, element4.element("rPr"), hVar2.f12266c, eVar2);
                    int i12 = this.offset;
                    hVar2.f12264a = i12;
                    int i13 = i12 + length;
                    this.offset = i13;
                    hVar2.f12265b = i13;
                    iVar2.a(hVar2);
                }
            } else if (element4.getName().equalsIgnoreCase("br")) {
                if (hVar2 != null) {
                    hVar2.a(hVar2.getText() + "\n");
                    this.offset = this.offset + 1;
                }
                iVar2.f12265b = this.offset;
                kVar.a(iVar2);
                iVar2 = new i();
                iVar2.f12264a = this.offset;
                eVar2 = null;
                ParaAttr.instance().setParaAttribute(gVar, element.element("pPr"), iVar2.f12266c, null, -1, -1, 0, false, false);
            }
        }
        if (hVar2 != null) {
            hVar2.a(hVar2.getText() + "\n");
            this.offset = this.offset + 1;
        }
        return iVar2;
    }

    public w1.k read(g gVar, ZipPackage zipPackage, PackagePart packagePart, PackagePart packagePart2, Map<String, Integer> map, d dVar) throws IOException {
        Element element;
        Element element2;
        String strAttributeValue;
        this.sheet = dVar;
        SAXReader sAXReader = new SAXReader();
        InputStream inputStream = packagePart2.getInputStream();
        Document document = sAXReader.read(inputStream);
        inputStream.close();
        Element rootElement = document.getRootElement();
        p1.b bVarN0 = m.n0(gVar, zipPackage, packagePart2, rootElement.element("bg"), map);
        c cVarT = rb.a.t(gVar, zipPackage, packagePart2, rootElement.element("whole").element("ln"), map);
        Element element3 = rootElement.element("extLst");
        Rectangle rectangle = null;
        PackagePart part = (element3 == null || (element = element3.element("ext")) == null || (element2 = element.element("dataModelExt")) == null || (strAttributeValue = element2.attributeValue("relId")) == null) ? null : zipPackage.getPart(packagePart.getRelationship(strAttributeValue).getTargetURI());
        if (part == null) {
            return null;
        }
        InputStream inputStream2 = part.getInputStream();
        Document document2 = sAXReader.read(inputStream2);
        inputStream2.close();
        w1.k kVar = new w1.k();
        kVar.f17400c = bVarN0;
        kVar.f17405i = cVarT;
        Iterator itElementIterator = document2.getRootElement().element("spTree").elementIterator("sp");
        while (itElementIterator.hasNext()) {
            Element element4 = (Element) itElementIterator.next();
            Element element5 = element4.element("spPr");
            w1.e eVarP = m.P(gVar, zipPackage, packagePart2, element4, element5 != null ? ReaderKit.instance().getShapeAnchor(element5.element("xfrm"), 1.0f, 1.0f) : rectangle, map, 1, false);
            ArrayList arrayList = kVar.f17421k;
            if (eVarP != null) {
                arrayList.add(eVarP);
            }
            n textBoxData = getTextBoxData(gVar, element4);
            if (textBoxData != null) {
                arrayList.add(textBoxData);
            }
            rectangle = null;
        }
        return kVar;
    }
}
