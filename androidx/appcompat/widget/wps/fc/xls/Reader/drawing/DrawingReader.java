package androidx.appcompat.widget.wps.fc.xls.Reader.drawing;

import a.m;
import androidx.appcompat.widget.wps.fc.c;
import androidx.appcompat.widget.wps.fc.dom4j.Document;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.io.SAXReader;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationship;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationshipCollection;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationshipTypes;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ZipPackage;
import androidx.appcompat.widget.wps.fc.ppt.attribute.ParaAttr;
import androidx.appcompat.widget.wps.fc.ppt.attribute.RunAttr;
import androidx.appcompat.widget.wps.fc.ppt.attribute.SectionAttr;
import androidx.appcompat.widget.wps.fc.ppt.reader.PictureReader;
import androidx.appcompat.widget.wps.fc.ppt.reader.ReaderKit;
import androidx.appcompat.widget.wps.fc.xls.Reader.SchemeColorUtil;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.system.g;
import c3.a;
import com.google.ads.ADRequestList;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import i2.e;
import i2.h;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n2.d;
import o2.b;
import w1.f;
import w1.i;
import w1.k;
import w1.n;

/* JADX INFO: loaded from: classes.dex */
public class DrawingReader {
    private static DrawingReader reader = new DrawingReader();
    private Map<String, a> chartList;
    private Map<String, Integer> drawingList;
    private int offset;
    private d sheet;
    private Map<String, k> smartArtList;

    private void dispose() {
        this.sheet = null;
        Map<String, Integer> map = this.drawingList;
        if (map != null) {
            map.clear();
            this.drawingList = null;
        }
        Map<String, a> map2 = this.chartList;
        if (map2 != null) {
            map2.clear();
            this.chartList = null;
        }
        Map<String, k> map3 = this.smartArtList;
        if (map3 != null) {
            map3.clear();
            this.smartArtList = null;
        }
    }

    private o2.a getCellAnchor(Element element) {
        if (element == null) {
            return null;
        }
        o2.a aVar = new o2.a();
        aVar.f14944b = (short) Integer.parseInt(element.element("col").getText());
        float f10 = Long.parseLong(element.element("colOff").getText());
        boolean z10 = x1.a.f18666a;
        aVar.f14945c = (int) ((f10 * 96.0f) / 914400.0f);
        aVar.f14943a = Integer.parseInt(element.element("row").getText());
        aVar.d = (int) ((Long.parseLong(element.element("rowOff").getText()) * 96.0f) / 914400.0f);
        return aVar;
    }

    private void getCellAnchors(g gVar, ZipPackage zipPackage, PackagePart packagePart, Element element) {
        if (element == null || !element.hasContent()) {
            return;
        }
        Iterator itElementIterator = element.elementIterator();
        b oneCellAnchor = null;
        while (itElementIterator.hasNext()) {
            Element element2 = (Element) itElementIterator.next();
            if (element2.getName().equalsIgnoreCase("twoCellAnchor")) {
                oneCellAnchor = getTwoCellAnchor(element2);
            } else if (element2.getName().equalsIgnoreCase("oneCellAnchor")) {
                oneCellAnchor = getOneCellAnchor(element2);
            }
            b bVar = oneCellAnchor;
            Iterator itElementIterator2 = element2.elementIterator();
            while (itElementIterator2.hasNext()) {
                Element element3 = (Element) itElementIterator2.next();
                u2.a aVar = u2.a.f16410b;
                d dVar = this.sheet;
                aVar.getClass();
                processShape(gVar, zipPackage, packagePart, element3, null, 1.0f, 1.0f, u2.a.d(dVar, bVar));
            }
            oneCellAnchor = bVar;
        }
    }

    private w1.a getChart(Element element, Rectangle rectangle) {
        String strAttributeValue;
        if (element == null || (strAttributeValue = element.attributeValue(FacebookMediationAdapter.KEY_ID)) == null) {
            return null;
        }
        w1.a aVar = new w1.a();
        aVar.d = rectangle;
        aVar.f17397k = this.chartList.get(strAttributeValue);
        return aVar;
    }

    private static h2.a getFont(Element element) {
        h2.a aVar = new h2.a();
        if (element.attributeValue("sz") != null) {
            aVar.f11737b = Integer.parseInt(element.attributeValue("sz")) / 100;
        }
        if (element.attributeValue("b") != null && Integer.parseInt(element.attributeValue("b")) != 0) {
            aVar.d = true;
        }
        if (element.attributeValue("i") != null && Integer.parseInt(element.attributeValue("i")) != 0) {
            aVar.f11738c = true;
        }
        if (element.attributeValue("u") != null) {
            if (element.attributeValue("u").equalsIgnoreCase("sng")) {
                aVar.f11741g = 1;
            } else if (element.attributeValue("u").equalsIgnoreCase("dbl")) {
                aVar.f11741g = 2;
            }
        }
        if (element.attributeValue("strike") != null && !element.attributeValue("strike").equalsIgnoreCase("noStrike")) {
            aVar.f11742h = true;
        }
        element.element("solidFill");
        aVar.f11739e = 8;
        return aVar;
    }

    public static short getHorizontalByString(String str) {
        if (str == null || str.equalsIgnoreCase("l")) {
            return (short) 1;
        }
        if (str.equalsIgnoreCase("ctr")) {
            return (short) 2;
        }
        if (str.equalsIgnoreCase(ADRequestList.ORDER_R)) {
            return (short) 3;
        }
        return str.equalsIgnoreCase("just") ? (short) 5 : (short) 0;
    }

    private i getImageData(Element element, Rectangle rectangle) {
        Element element2 = element.element("blipFill");
        if (element2 == null) {
            return null;
        }
        v1.b bVarA = a0.a.A(element2);
        Element element3 = element2.element("blip");
        if (element3 == null || element3.attributeValue("embed") == null || element3.attributeValue("embed") == null || this.drawingList.get(element3.attributeValue("embed")) == null) {
            return null;
        }
        i iVar = new i();
        int iIntValue = this.drawingList.get(element3.attributeValue("embed")).intValue();
        iVar.d = rectangle;
        iVar.f17419k = iIntValue;
        iVar.f17420l = bVarA;
        ReaderKit.instance().processRotation(element.element("spPr"), iVar);
        return iVar;
    }

    private b getOneCellAnchor(Element element) {
        o2.a cellAnchor = getCellAnchor(element.element("from"));
        b bVar = new b((short) 0);
        bVar.f14947b = cellAnchor;
        Element element2 = element.element("ext");
        float f10 = Long.parseLong(element2.attributeValue("cx"));
        boolean z10 = x1.a.f18666a;
        bVar.d = (int) ((f10 * 96.0f) / 914400.0f);
        bVar.f14949e = (int) ((Long.parseLong(element2.attributeValue("cy")) * 96.0f) / 914400.0f);
        return bVar;
    }

    private k getSmartArt(Element element, Rectangle rectangle) {
        if (element != null) {
            try {
                String strAttributeValue = element.element("relIds").attributeValue("dm");
                Integer.parseInt(strAttributeValue.substring(3));
                k kVar = this.smartArtList.get(strAttributeValue);
                kVar.d = rectangle;
                return kVar;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    private n getTextBoxData(g gVar, Element element, Rectangle rectangle) {
        n nVar = new n();
        i2.k kVar = new i2.k();
        kVar.f12264a = 0L;
        nVar.f17438l = kVar;
        e eVar = kVar.f12266c;
        float f10 = rectangle.width;
        float f11 = x1.a.f18673i;
        i2.b bVar = (i2.b) eVar;
        bVar.e((short) 8192, Math.round(f10 * f11));
        bVar.e((short) 8193, Math.round(rectangle.height * f11));
        Element element2 = element.element("txBody");
        if (element2 != null) {
            i2.b bVar2 = new i2.b();
            float f12 = c.f2501a * f11;
            float f13 = 2.0f * f12;
            bVar2.e((short) 8194, Math.round(f13));
            bVar2.e((short) 8195, Math.round(f13));
            bVar2.e((short) 8196, Math.round(f12));
            bVar2.e((short) 8197, Math.round(f12));
            Element element3 = element2.element("bodyPr");
            SectionAttr.instance().setSectionAttribute(element3, eVar, bVar2, null, false);
            if (element3 != null) {
                String strAttributeValue = element3.attributeValue("wrap");
                nVar.f17437k = strAttributeValue == null || "square".equalsIgnoreCase(strAttributeValue);
            }
            kVar.f12265b = processParagraph(gVar, kVar, element2);
        }
        nVar.d = rectangle;
        i2.k kVar2 = nVar.f17438l;
        if (kVar2 == null || kVar2.getText() == null || nVar.f17438l.getText().length() <= 0 || "\n".equals(nVar.f17438l.getText())) {
            return null;
        }
        ReaderKit.instance().processRotation(element.element("spPr"), nVar);
        return nVar;
    }

    public static o2.c getTextParagraph(Element element) {
        Element element2;
        o2.c cVar = new o2.c();
        Element element3 = element.element("pPr");
        if (element3 != null) {
            cVar.f14952c.f15684a = getHorizontalByString(element3.attributeValue("algn"));
        }
        h2.a font = null;
        String string = "";
        for (Element element4 : element.elements(ADRequestList.ORDER_R)) {
            if (font == null && (element2 = element4.element("rPr")) != null) {
                font = getFont(element2);
            }
            if (element4.element("t") != null) {
                StringBuilder sbH = a.a.h(string);
                sbH.append(element4.element("t").getText());
                string = sbH.toString();
            }
        }
        cVar.f14951b = font;
        cVar.f14950a = string;
        return cVar;
    }

    private b getTwoCellAnchor(Element element) {
        b bVar = new b((short) 1);
        bVar.f14947b = getCellAnchor(element.element("from"));
        bVar.f14948c = getCellAnchor(element.element("to"));
        return bVar;
    }

    public static short getVerticalByString(String str) {
        if (str != null && !str.equalsIgnoreCase("ctr")) {
            if (str.equalsIgnoreCase("t")) {
                return (short) 0;
            }
            if (str.equalsIgnoreCase("b")) {
                return (short) 2;
            }
            if (str.equalsIgnoreCase("just") || str.equalsIgnoreCase("dist")) {
                return (short) 3;
            }
        }
        return (short) 1;
    }

    public static DrawingReader instance() {
        return reader;
    }

    private Rectangle processGrpSpRect(f fVar, Rectangle rectangle) {
        if (fVar != null) {
            rectangle.x += fVar.f17414k;
            rectangle.f2535y += fVar.f17415l;
        }
        return rectangle;
    }

    private int processParagraph(g gVar, i2.k kVar, Element element) {
        this.offset = 0;
        for (Element element2 : element.elements("p")) {
            Element element3 = element2.element("pPr");
            i2.i iVar = new i2.i();
            iVar.f12264a = this.offset;
            ParaAttr.instance().setParaAttribute(gVar, element3, iVar.f12266c, null, -1, -1, 0, false, false);
            i2.i iVarProcessRun = processRun(gVar, kVar, iVar, element2, null);
            iVarProcessRun.f12265b = this.offset;
            kVar.a(iVarProcessRun);
        }
        return this.offset;
    }

    private i2.i processRun(g gVar, i2.k kVar, i2.i iVar, Element element, e eVar) {
        String text;
        int length;
        Element element2;
        i2.i iVar2 = iVar;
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
                iVar2 = new i2.i();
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

    /* JADX WARN: Code duplicated, block: B:75:0x022b A[PHI: r4
  0x022b: PHI (r4v7 w1.b) = (r4v5 w1.b), (r4v9 w1.b) binds: [B:74:0x0229, B:56:0x01d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:76:0x0231 A[PHI: r4
  0x0231: PHI (r4v8 w1.b) = (r4v5 w1.b), (r4v9 w1.b) binds: [B:74:0x0229, B:56:0x01d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void processShape(g gVar, ZipPackage zipPackage, PackagePart packagePart, Element element, f fVar, float f10, float f11, Rectangle rectangle) {
        Rectangle rectangle2;
        Element element2;
        Element element3;
        f fVar2;
        float[] fArr;
        Rectangle rectangle3;
        String name = element.getName();
        w1.b bVarP = null;
        Rectangle rectangleProcessGrpSpRect = null;
        bVarP = null;
        bVarP = null;
        bVarP = null;
        bVarP = null;
        if (name.equals("grpSp")) {
            Element element4 = element.element("grpSpPr");
            if (element4 != null) {
                Rectangle shapeAnchor = ReaderKit.instance().getShapeAnchor(element4.element("xfrm"), f10, f11);
                if (shapeAnchor.width == 0 || shapeAnchor.height == 0) {
                    return;
                }
                rectangleProcessGrpSpRect = processGrpSpRect(fVar, shapeAnchor);
                float[] anchorFitZoom = ReaderKit.instance().getAnchorFitZoom(element4.element("xfrm"));
                Rectangle childShapeAnchor = ReaderKit.instance().getChildShapeAnchor(element4.element("xfrm"), anchorFitZoom[0] * f10, anchorFitZoom[1] * f11);
                f fVar3 = new f();
                fVar3.d = rectangleProcessGrpSpRect;
                int i10 = rectangleProcessGrpSpRect.x - childShapeAnchor.x;
                int i11 = rectangleProcessGrpSpRect.f2535y - childShapeAnchor.f2535y;
                fVar3.f17414k = i10;
                fVar3.f17415l = i11;
                ReaderKit.instance().processRotation(element4, fVar3);
                fArr = anchorFitZoom;
                fVar2 = fVar3;
            } else {
                fVar2 = null;
                fArr = null;
            }
            if (fVar == null) {
                rectangle3 = rectangle;
            } else {
                Rectangle rectangle4 = new Rectangle();
                Rectangle rectangle5 = fVar.d;
                int i12 = rectangle.x;
                int i13 = rectangleProcessGrpSpRect.x - rectangle5.x;
                int i14 = rectangle.width;
                int i15 = rectangle5.width;
                rectangle4.x = ((i13 * i14) / i15) + i12;
                int i16 = rectangle.f2535y;
                int i17 = rectangleProcessGrpSpRect.f2535y - rectangle5.f2535y;
                int i18 = rectangle.height;
                int i19 = rectangle5.height;
                rectangle4.f2535y = ((i17 * i18) / i19) + i16;
                rectangle4.width = (i14 * rectangleProcessGrpSpRect.width) / i15;
                rectangle4.height = (i18 * rectangleProcessGrpSpRect.height) / i19;
                rectangle3 = rectangle4;
            }
            for (Iterator itElementIterator = element.elementIterator(); itElementIterator.hasNext(); itElementIterator = itElementIterator) {
                processShape(gVar, zipPackage, packagePart, (Element) itElementIterator.next(), fVar2, fArr[0] * f10, fArr[1] * f11, rectangle3);
                fVar2 = fVar2;
            }
            f fVar4 = fVar2;
            fVar4.d = rectangle3;
            if (fVar == null) {
                this.sheet.b(fVar4);
                return;
            } else {
                fVar.n(fVar4);
                return;
            }
        }
        if (name.equals("AlternateContent")) {
            Element element5 = element.element("Choice");
            if (element5 != null) {
                Iterator itElementIterator2 = element5.elementIterator();
                while (itElementIterator2.hasNext()) {
                    processShape(gVar, zipPackage, packagePart, (Element) itElementIterator2.next(), fVar, f10, f11, null);
                }
                return;
            }
            return;
        }
        if (fVar == null) {
            rectangle2 = rectangle;
        } else {
            Element element6 = element.element("spPr");
            if (element6 == null) {
                return;
            }
            Rectangle rectangleProcessGrpSpRect2 = processGrpSpRect(fVar, ReaderKit.instance().getShapeAnchor(element6.element("xfrm"), f10, f11));
            Rectangle rectangle6 = fVar.d;
            int i20 = rectangle.x;
            int i21 = rectangleProcessGrpSpRect2.x - rectangle6.x;
            int i22 = rectangle.width;
            int i23 = rectangle6.width;
            rectangleProcessGrpSpRect2.x = ((i21 * i22) / i23) + i20;
            int i24 = rectangle.f2535y;
            int i25 = rectangleProcessGrpSpRect2.f2535y - rectangle6.f2535y;
            int i26 = rectangle.height;
            int i27 = rectangle6.height;
            rectangleProcessGrpSpRect2.f2535y = ((i25 * i26) / i27) + i24;
            rectangleProcessGrpSpRect2.width = (i22 * rectangleProcessGrpSpRect2.width) / i23;
            rectangleProcessGrpSpRect2.height = (i26 * rectangleProcessGrpSpRect2.height) / i27;
            rectangle2 = rectangleProcessGrpSpRect2;
        }
        if (this.sheet.f14683j == 0 && rectangle2 == null) {
            return;
        }
        if (name.equals("sp") || name.equals("cxnSp")) {
            bVarP = m.P(gVar, zipPackage, packagePart, element, rectangle2, SchemeColorUtil.getSchemeColor(this.sheet.f14675a), 1, false);
            if (bVarP != null) {
                if (fVar == null) {
                    this.sheet.b(bVarP);
                } else {
                    fVar.n(bVarP);
                }
            }
            n textBoxData = getTextBoxData(gVar, element, rectangle2);
            if (textBoxData != null) {
                if (fVar == null) {
                    this.sheet.b(textBoxData);
                } else {
                    fVar.n(textBoxData);
                }
            }
        } else if (name.equals("pic")) {
            bVarP = getImageData(element, rectangle2);
            if (bVarP != null) {
                Element element7 = element.element("spPr");
                Map<String, Integer> schemeColor = SchemeColorUtil.getSchemeColor(this.sheet.f14675a);
                if (element7 != null) {
                    bVarP.f17400c = m.n0(gVar, zipPackage, packagePart, element7, schemeColor);
                    bVarP.f17405i = rb.a.t(gVar, zipPackage, packagePart, element7.element("ln"), schemeColor);
                }
                if (fVar == null) {
                    this.sheet.b(bVarP);
                } else {
                    fVar.n(bVarP);
                }
            }
        } else if (name.equals("graphicFrame") && (element2 = element.element("graphic")) != null && (element3 = element2.element("graphicData")) != null && element3.attribute("uri") != null) {
            String strAttributeValue = element3.attributeValue("uri");
            if (strAttributeValue.equals(PackageRelationshipTypes.CHART_TYPE)) {
                bVarP = getChart(element3.element("chart"), rectangle2);
            } else if (strAttributeValue.equals(PackageRelationshipTypes.DIAGRAM_TYPE)) {
                bVarP = getSmartArt(element3, rectangle2);
            }
            if (bVarP != null) {
                ReaderKit.instance().processRotation(element.element("spPr"), bVarP);
                if (fVar == null) {
                    this.sheet.b(bVarP);
                } else {
                    fVar.n(bVarP);
                }
            }
        }
        if (bVarP == null || Math.abs(bVarP.f17403g) <= 1.0f) {
            return;
        }
        Rectangle bounds = bVarP.getBounds();
        u2.a.k(bounds, bVarP.f17403g);
        bVarP.d = bounds;
    }

    public void processOLEPicture(g gVar, ZipPackage zipPackage, PackagePart packagePart, d dVar, Element element) {
        PackagePart oLEPart;
        b excelShapeAnchor;
        this.sheet = dVar;
        if (element != null) {
            Iterator it = element.elements("oleObject").iterator();
            while (it.hasNext()) {
                String strAttributeValue = ((Element) it.next()).attributeValue("shapeId");
                if (strAttributeValue != null && (oLEPart = PictureReader.instance().getOLEPart(zipPackage, packagePart, strAttributeValue, Boolean.TRUE)) != null && (excelShapeAnchor = PictureReader.instance().getExcelShapeAnchor(strAttributeValue)) != null) {
                    i iVar = new i();
                    iVar.f17419k = gVar.c().g().c(oLEPart);
                    u2.a.f16410b.getClass();
                    iVar.d = u2.a.d(dVar, excelShapeAnchor);
                    dVar.b(iVar);
                }
            }
        }
    }

    public void read(g gVar, ZipPackage zipPackage, PackagePart packagePart, d dVar) throws IOException {
        this.sheet = dVar;
        Map<String, Integer> schemeColor = SchemeColorUtil.getSchemeColor(dVar.f14675a);
        PackageRelationshipCollection relationshipsByType = packagePart.getRelationshipsByType(PackageRelationshipTypes.CHART_PART);
        this.chartList = new HashMap();
        for (PackageRelationship packageRelationship : relationshipsByType) {
            this.chartList.put(packageRelationship.getId(), ChartReader.instance().read(gVar, zipPackage, zipPackage.getPart(packageRelationship.getTargetURI()), schemeColor, (byte) 1));
        }
        this.smartArtList = new HashMap();
        PackageRelationshipCollection relationshipsByType2 = packagePart.getRelationshipsByType(PackageRelationshipTypes.DIAGRAM_DATA);
        if (relationshipsByType2 != null && relationshipsByType2.size() > 0) {
            int size = relationshipsByType2.size();
            for (int i10 = 0; i10 < size; i10++) {
                PackageRelationship relationship = relationshipsByType2.getRelationship(i10);
                this.smartArtList.put(relationship.getId(), SmartArtReader.instance().read(gVar, zipPackage, packagePart, zipPackage.getPart(relationship.getTargetURI()), schemeColor, dVar));
            }
        }
        PackageRelationshipCollection relationshipsByType3 = packagePart.getRelationshipsByType(PackageRelationshipTypes.IMAGE_PART);
        this.drawingList = new HashMap(10);
        for (PackageRelationship packageRelationship2 : relationshipsByType3) {
            this.drawingList.put(packageRelationship2.getId(), Integer.valueOf(gVar.c().g().c(zipPackage.getPart(packageRelationship2.getTargetURI()))));
        }
        SAXReader sAXReader = new SAXReader();
        InputStream inputStream = packagePart.getInputStream();
        Document document = sAXReader.read(inputStream);
        inputStream.close();
        getCellAnchors(gVar, zipPackage, packagePart, document.getRootElement());
        dispose();
    }
}
