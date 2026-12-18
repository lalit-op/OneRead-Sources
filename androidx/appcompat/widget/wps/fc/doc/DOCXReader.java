package androidx.appcompat.widget.wps.fc.doc;

import a.m;
import a0.a;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import androidx.appcompat.widget.wps.fc.dom4j.Document;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.ElementHandler;
import androidx.appcompat.widget.wps.fc.dom4j.ElementPath;
import androidx.appcompat.widget.wps.fc.dom4j.io.SAXReader;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.DataFormatRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.SeriesTextRecord;
import androidx.appcompat.widget.wps.fc.hssf.record.chart.UnitsRecord;
import androidx.appcompat.widget.wps.fc.openxml4j.exceptions.InvalidFormatException;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationship;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationshipTypes;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ZipPackage;
import androidx.appcompat.widget.wps.fc.ppt.reader.ReaderKit;
import androidx.appcompat.widget.wps.fc.ppt.reader.ThemeReader;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import androidx.appcompat.widget.wps.fc.ss.util.CellUtil;
import androidx.appcompat.widget.wps.fc.util.NumberFormatUtil;
import androidx.appcompat.widget.wps.fc.xls.Reader.drawing.ChartReader;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.system.AbortReaderError;
import androidx.appcompat.widget.wps.system.c;
import com.google.ads.ADRequestList;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.my.target.ads.Reward;
import i2.h;
import i2.i;
import i2.k;
import i2.l;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import l3.d;
import l3.e;
import v1.b;
import w1.f;
import w1.g;
import w1.o;
import w1.p;
import w1.q;
import w1.r;
import w1.s;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public class DOCXReader extends c {
    private String filePath;
    private PackagePart hfPart;
    private boolean isProcessHF;
    private boolean isProcessSectionAttribute;
    private boolean isProcessWatermark;
    private long offset;
    private PackagePart packagePart;
    private k secElem;
    private int styleID;
    private long textboxIndex;
    private Map<String, Integer> themeColor;
    private e wpdoc;
    private ZipPackage zipPackage;
    private Map<String, Integer> styleStrID = new HashMap();
    private Map<String, Integer> tableStyle = new HashMap();
    private Map<Integer, Integer> tableGridCol = new HashMap();
    Hashtable<String, String> bulletNumbersID = new Hashtable<>();
    private List<g> relativeType = new ArrayList();
    private Map<g, int[]> relativeValue = new HashMap();

    public class DOCXSaxHandler implements ElementHandler {
        public DOCXSaxHandler() {
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onEnd(ElementPath elementPath) {
            if (((c) DOCXReader.this).abortReader) {
                throw new AbortReaderError("abort Reader");
            }
            Element current = elementPath.getCurrent();
            String name = current.getName();
            current.elements();
            if ("p".equals(name)) {
                DOCXReader.this.processParagraph(current, 0);
            }
            if ("sdt".equals(current.getName())) {
                current = current.element("sdtContent");
                if (current != null) {
                    DOCXReader.this.processParagraphs(current.elements());
                }
            } else if ("tbl".equals(name)) {
                DOCXReader.this.processTable(current);
            } else if ("pict".equals(name)) {
                i iVar = new i();
                long j10 = DOCXReader.this.offset;
                iVar.f12264a = DOCXReader.this.offset;
                DOCXReader.this.processPicture(current, iVar);
                iVar.f12265b = DOCXReader.this.offset;
                if (DOCXReader.this.offset > j10) {
                    DOCXReader.this.wpdoc.c(iVar, DOCXReader.this.offset);
                }
            }
            current.detach();
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onStart(ElementPath elementPath) {
        }
    }

    public DOCXReader(androidx.appcompat.widget.wps.system.g gVar, String str) {
        this.control = gVar;
        this.filePath = str;
    }

    private w1.i addPicture(Element element, Rectangle rectangle) {
        Element element2;
        String strAttributeValue;
        PackagePart part;
        PackagePart packagePart;
        w1.i iVar = null;
        if (element != null && rectangle != null && (element2 = element.element("blipFill")) != null) {
            b bVarA = a.A(element2);
            Element element3 = element2.element("blip");
            if (element3 != null && (strAttributeValue = element3.attributeValue("embed")) != null) {
                if (!this.isProcessHF || (packagePart = this.hfPart) == null) {
                    PackagePart packagePart2 = this.packagePart;
                    part = (packagePart2 == null || packagePart2.getRelationship(strAttributeValue) == null) ? null : this.zipPackage.getPart(this.packagePart.getRelationship(strAttributeValue).getTargetURI());
                } else {
                    part = this.zipPackage.getPart(packagePart.getRelationship(strAttributeValue).getTargetURI());
                }
                if (part != null) {
                    iVar = new w1.i();
                    try {
                        iVar.f17419k = this.control.c().g().c(part);
                    } catch (Exception e4) {
                        androidx.appcompat.widget.wps.system.g gVar = this.control;
                        if (gVar != null && gVar.c() != null) {
                            this.control.c().c().a(false, e4);
                        }
                    }
                    iVar.f17420l = bVarA;
                    iVar.d = rectangle;
                }
            }
        }
        return iVar;
    }

    private void addShape(w1.b bVar, i iVar) {
        androidx.appcompat.widget.wps.system.g gVar;
        if (bVar == null || iVar == null || (gVar = this.control) == null || gVar.c() == null) {
            return;
        }
        h hVar = new h(String.valueOf(1));
        long j10 = this.offset;
        hVar.f12264a = j10;
        long j11 = j10 + 1;
        this.offset = j11;
        hVar.f12265b = j11;
        iVar.a(hVar);
        ((i2.b) hVar.f12266c).e((short) 13, this.control.c().h().a(bVar));
    }

    private int convertedNumberFormat(String str) {
        if ("decimal".equalsIgnoreCase(str)) {
            return 0;
        }
        if ("upperRoman".equalsIgnoreCase(str)) {
            return 1;
        }
        if ("lowerRoman".equalsIgnoreCase(str)) {
            return 2;
        }
        if ("upperLetter".equalsIgnoreCase(str)) {
            return 3;
        }
        if ("lowerLetter".equalsIgnoreCase(str)) {
            return 4;
        }
        if ("chineseCountingThousand".equalsIgnoreCase(str)) {
            return 39;
        }
        if ("chineseLegalSimplified".equalsIgnoreCase(str)) {
            return 38;
        }
        if ("ideographTraditional".equalsIgnoreCase(str)) {
            return 30;
        }
        if ("ideographZodiac".equalsIgnoreCase(str)) {
            return 31;
        }
        if ("ordinal".equalsIgnoreCase(str)) {
            return 5;
        }
        if ("cardinalText".equalsIgnoreCase(str)) {
            return 6;
        }
        if ("ordinalText".equalsIgnoreCase(str)) {
            return 7;
        }
        return "decimalZero".equalsIgnoreCase(str) ? 22 : 0;
    }

    private byte getAlign(String str) {
        if ("left".equalsIgnoreCase(str)) {
            return (byte) 1;
        }
        if ("right".equalsIgnoreCase(str)) {
            return (byte) 3;
        }
        if ("top".equalsIgnoreCase(str)) {
            return (byte) 4;
        }
        if ("bottom".equalsIgnoreCase(str)) {
            return (byte) 5;
        }
        if ("center".equalsIgnoreCase(str)) {
            return (byte) 2;
        }
        if ("inside".equalsIgnoreCase(str)) {
            return (byte) 6;
        }
        return "outside".equalsIgnoreCase(str) ? (byte) 7 : (byte) 0;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    private c1.b getArrowExtendPath(Path path, p1.b bVar, r1.c cVar, boolean z10, byte b10) {
        c1.b bVar2 = new c1.b();
        bVar2.f4823e = true;
        bVar2.f4820a = path;
        if (bVar != null || z10) {
            if (z10) {
                if (b10 == 5) {
                    bVar2.a(cVar);
                } else if (cVar != null) {
                    bVar2.f4821b = cVar.f15682b;
                } else if (bVar != null) {
                    bVar2.f4821b = bVar;
                }
            } else if (bVar != null) {
                bVar2.f4821b = bVar;
            }
        }
        return bVar2;
    }

    private int getArrowLength(String str) {
        if ("short".equalsIgnoreCase(str)) {
            return 0;
        }
        return "long".equalsIgnoreCase(str) ? 2 : 1;
    }

    private byte getArrowType(String str) {
        if ("block".equalsIgnoreCase(str)) {
            return (byte) 1;
        }
        if ("classic".equalsIgnoreCase(str)) {
            return (byte) 2;
        }
        if ("oval".equalsIgnoreCase(str)) {
            return (byte) 4;
        }
        if ("diamond".equalsIgnoreCase(str)) {
            return (byte) 3;
        }
        return "open".equalsIgnoreCase(str) ? (byte) 5 : (byte) 0;
    }

    private int getArrowWidth(String str) {
        if ("narrow".equalsIgnoreCase(str)) {
            return 0;
        }
        return "wide".equalsIgnoreCase(str) ? 2 : 1;
    }

    private int getAutoShapeType(Element element) {
        int i10;
        String name = element.getName();
        if (name.equals("rect")) {
            i10 = 1;
        } else if (name.equals("roundrect")) {
            i10 = 2;
        } else if (name.equals("oval")) {
            i10 = 3;
        } else if (name.equals("curve")) {
            i10 = 248;
        } else if (name.equals("polyline")) {
            i10 = 249;
        } else {
            i10 = name.equals("line") ? 247 : 0;
        }
        if (element.attribute("type") == null) {
            return element.attribute("path") != null ? UnknownRecord.BITMAP_00E9 : i10;
        }
        String strAttributeValue = element.attributeValue("type");
        return (strAttributeValue == null || strAttributeValue.length() <= 9) ? i10 : NumberFormatUtil.toInt(strAttributeValue.substring(9));
    }

    private int getColor(String str, boolean z10) {
        if (str == null) {
            return z10 ? -1 : -16777216;
        }
        int iIndexOf = str.indexOf(" ");
        if (iIndexOf > 0) {
            str = str.substring(0, iIndexOf);
        }
        if (str.charAt(0) == '#') {
            if (str.length() > 6) {
                return Color.parseColor(str);
            }
            if (str.length() == 4) {
                StringBuilder sb2 = new StringBuilder("#");
                for (int i10 = 1; i10 < 4; i10++) {
                    sb2.append(str.charAt(i10));
                    sb2.append(str.charAt(i10));
                }
                return Color.parseColor(sb2.toString());
            }
        }
        if (!str.contains("black") && !str.contains("darken")) {
            if (str.contains("green")) {
                return -16744448;
            }
            if (str.contains("silver")) {
                return -4144960;
            }
            if (str.contains("lime")) {
                return -16711936;
            }
            if (str.contains("gray")) {
                return -8355712;
            }
            if (str.contains("olive")) {
                return -8355840;
            }
            if (str.contains("white")) {
                return -1;
            }
            if (str.contains("yellow")) {
                return -256;
            }
            if (str.contains("maroon")) {
                return -8388608;
            }
            if (str.contains("navy")) {
                return -16777088;
            }
            if (str.contains("red")) {
                return -65536;
            }
            if (str.contains("blue")) {
                return -16776961;
            }
            if (str.contains("purple")) {
                return -8388480;
            }
            if (str.contains("teal")) {
                return -16744320;
            }
            if (str.contains("fuchsia")) {
                return -65281;
            }
            if (str.contains("aqua")) {
                return -16711681;
            }
            if (z10) {
                return -1;
            }
        }
        return -16777216;
    }

    private short getDrawingWrapType(Element element) {
        if (element == null) {
            return (short) -1;
        }
        if (element.element("wrapNone") != null) {
            return "1".equalsIgnoreCase(element.attributeValue("behindDoc")) ? (short) 6 : (short) 3;
        }
        if (element.element("wrapSquare") != null) {
            return (short) 1;
        }
        if (element.element("wrapTight") != null) {
            return (short) 0;
        }
        if (element.element("wrapThrough") != null) {
            return (short) 4;
        }
        return element.element("wrapTopAndBottom") != null ? (short) 5 : (short) 2;
    }

    private byte getFillType(String str) {
        if ("gradient".equalsIgnoreCase(str)) {
            return (byte) 7;
        }
        if ("gradientRadial".equalsIgnoreCase(str)) {
            return (byte) 4;
        }
        if ("pattern".equalsIgnoreCase(str)) {
            return (byte) 1;
        }
        if ("tile".equalsIgnoreCase(str)) {
            return (byte) 2;
        }
        return "frame".equalsIgnoreCase(str) ? (byte) 3 : (byte) 0;
    }

    private int getRadialGradientPositionType(Element element) {
        String[] strArrSplit;
        String strAttributeValue = element.attributeValue("focusposition");
        if (strAttributeValue == null || strAttributeValue.length() <= 0 || (strArrSplit = strAttributeValue.split(",")) == null) {
            return 0;
        }
        if (strArrSplit.length == 2) {
            if (".5".equalsIgnoreCase(strArrSplit[0]) && ".5".equalsIgnoreCase(strArrSplit[1])) {
                return 4;
            }
            if ("1".equalsIgnoreCase(strArrSplit[0]) && "1".equalsIgnoreCase(strArrSplit[1])) {
                return 3;
            }
            if ("".equalsIgnoreCase(strArrSplit[0]) && "1".equalsIgnoreCase(strArrSplit[1])) {
                return 2;
            }
            if (!"1".equalsIgnoreCase(strArrSplit[0]) || !"".equalsIgnoreCase(strArrSplit[1])) {
                return 0;
            }
        } else if (strArrSplit.length != 1 || !"1".equalsIgnoreCase(strArrSplit[0])) {
            return 0;
        }
        return 1;
    }

    private byte getRelative(String str) {
        if ("margin".equalsIgnoreCase(str)) {
            return (byte) 1;
        }
        if ("page".equalsIgnoreCase(str)) {
            return (byte) 2;
        }
        if ("column".equalsIgnoreCase(str)) {
            return (byte) 0;
        }
        if ("character".equalsIgnoreCase(str)) {
            return (byte) 3;
        }
        if ("leftMargin".equalsIgnoreCase(str)) {
            return (byte) 4;
        }
        if ("rightMargin".equalsIgnoreCase(str)) {
            return (byte) 5;
        }
        if ("insideMargin".equalsIgnoreCase(str)) {
            return (byte) 8;
        }
        if ("outsideMargin".equalsIgnoreCase(str)) {
            return (byte) 9;
        }
        if ("paragraph".equalsIgnoreCase(str)) {
            return (byte) 10;
        }
        if ("line".equalsIgnoreCase(str)) {
            return (byte) 11;
        }
        if ("topMargin".equalsIgnoreCase(str)) {
            return (byte) 6;
        }
        return "bottomMargin".equalsIgnoreCase(str) ? (byte) 7 : (byte) 0;
    }

    private short getShapeWrapType(Element element) {
        Element element2 = element.element("wrap");
        if (element2 != null) {
            String strAttributeValue = element2.attributeValue("type");
            if ("none".equalsIgnoreCase(strAttributeValue)) {
                return (short) 2;
            }
            if ("square".equalsIgnoreCase(strAttributeValue)) {
                return (short) 1;
            }
            if ("tight".equalsIgnoreCase(strAttributeValue)) {
                return (short) 0;
            }
            if ("topAndBottom".equalsIgnoreCase(strAttributeValue)) {
                return (short) 5;
            }
            if ("through".equalsIgnoreCase(strAttributeValue)) {
                return (short) 4;
            }
        }
        String strAttributeValue2 = element.attributeValue("style");
        if (strAttributeValue2 == null) {
            return (short) -1;
        }
        String[] strArrSplit = strAttributeValue2.split(";");
        for (int length = strArrSplit.length - 1; length >= 0; length--) {
            if (strArrSplit[length].contains("z-index:")) {
                return NumberFormatUtil.toInt(strArrSplit[length].replace("z-index:", "")) > 0 ? (short) 3 : (short) 6;
            }
        }
        return (short) -1;
    }

    private float getValue(String str) {
        float f10;
        int iIndexOf = str.indexOf("pt");
        if (iIndexOf > 0) {
            f10 = Float.parseFloat(str.substring(0, iIndexOf));
        } else {
            int iIndexOf2 = str.indexOf("in");
            if (iIndexOf2 > 0) {
                float f11 = Float.parseFloat(str.substring(0, iIndexOf2));
                boolean z10 = x1.a.f18666a;
                f10 = f11 * 72.0f;
            } else {
                float f12 = Float.parseFloat(str);
                boolean z11 = x1.a.f18666a;
                f10 = (f12 * 72.0f) / 914400.0f;
            }
        }
        return f10 * x1.a.f18670f;
    }

    private float getValueInPt(String str, float f10) {
        if (str.contains("pt")) {
            return Float.parseFloat(str.substring(0, str.indexOf("pt")));
        }
        if (str.contains("in")) {
            float f11 = Float.parseFloat(str.substring(0, str.indexOf("in")));
            boolean z10 = x1.a.f18666a;
            return f11 * 72.0f;
        }
        if (str.contains("mm")) {
            return Float.parseFloat(str.substring(0, str.indexOf("mm"))) * 2.835f;
        }
        float f12 = Float.parseFloat(str) * f10;
        boolean z11 = x1.a.f18666a;
        return (f12 * 72.0f) / 914400.0f;
    }

    private boolean hasTextbox2007(Element element) {
        String strAttributeValue;
        Element element2 = element.element("textbox");
        if (element2 == null) {
            return (element.element("textpath") == null || (strAttributeValue = element.element("textpath").attributeValue("string")) == null || strAttributeValue.length() <= 0) ? false : true;
        }
        if (element2.element("txbxContent") != null) {
            return true;
        }
        return false;
    }

    private boolean hasTextbox2010(Element element) {
        Element element2 = element.element("txbx");
        return (element2 == null || element2.element("txbxContent") == null) ? false : true;
    }

    private void openFile() throws Exception {
        p1.b bVarProcessBackgroundAndFill;
        ZipPackage zipPackage = new ZipPackage(this.filePath);
        this.zipPackage = zipPackage;
        if (zipPackage.getParts().size() == 0) {
            throw new Exception("Format error");
        }
        PackageRelationship relationship = this.zipPackage.getRelationshipsByType(PackageRelationshipTypes.CORE_DOCUMENT).getRelationship(0);
        if (!"/word/document.xml".equals(relationship.getTargetURI().toString())) {
            throw new Exception("Format error");
        }
        this.packagePart = this.zipPackage.getPart(relationship);
        processThemeColor();
        processBulletNumber();
        processStyle();
        this.secElem = new k();
        this.offset = 0L;
        SAXReader sAXReader = new SAXReader();
        DOCXSaxHandler dOCXSaxHandler = new DOCXSaxHandler();
        sAXReader.addHandler("/document/body/tbl", dOCXSaxHandler);
        sAXReader.addHandler("/document/body/p", dOCXSaxHandler);
        sAXReader.addHandler("/document/body/sdt", dOCXSaxHandler);
        Document document = sAXReader.read(this.packagePart.getInputStream());
        Element element = document.getRootElement().element("background");
        if (element != null) {
            if (element.element("background") != null) {
                bVarProcessBackgroundAndFill = processBackgroundAndFill(element.element("background"));
            } else {
                String strAttributeValue = element.attributeValue("color");
                if (strAttributeValue != null) {
                    p1.b bVar = new p1.b();
                    bVar.d = Color.parseColor("#".concat(strAttributeValue));
                    bVarProcessBackgroundAndFill = bVar;
                } else {
                    bVarProcessBackgroundAndFill = null;
                }
            }
            this.wpdoc.f13715e = bVarProcessBackgroundAndFill;
        }
        processSection(document.getRootElement().element("body"));
        processRelativeShapeSize();
    }

    private void processAlternateContent(Element element, i iVar) {
        Element element2;
        Element element3;
        short drawingWrapType;
        Element element4;
        Element element5;
        r rVar;
        String strAttributeValue;
        if (element == null || (element2 = element.element("Choice")) == null || (element3 = element2.element("drawing")) == null) {
            return;
        }
        Element element6 = element3.element("anchor");
        if (element6 == null) {
            element6 = element3.element("inline");
            drawingWrapType = 2;
        } else {
            drawingWrapType = -1;
        }
        if (element6 != null) {
            Element element7 = element6.element("docPr");
            if ((element7 != null && (strAttributeValue = element7.attributeValue("name")) != null && (strAttributeValue.startsWith("Genko") || strAttributeValue.startsWith("Header") || strAttributeValue.startsWith("Footer"))) || (element4 = element6.element("graphic")) == null || (element5 = element4.element("graphicData")) == null) {
                return;
            }
            Iterator itElementIterator = element5.elementIterator();
            while (itElementIterator.hasNext()) {
                w1.b bVarProcessAutoShape2010 = processAutoShape2010(iVar, (Element) itElementIterator.next(), null, 1.0f, 1.0f, 0, 0, true);
                if (bVarProcessAutoShape2010 != null) {
                    if ((bVarProcessAutoShape2010 instanceof p) && (rVar = ((p) bVarProcessAutoShape2010).B) != null) {
                        if (drawingWrapType == -1) {
                            drawingWrapType = getDrawingWrapType(element6);
                        }
                        rVar.f17450n = drawingWrapType;
                        setShapeWrapType(rVar, drawingWrapType);
                    }
                    processWrapAndPosition_Drawing((p) bVarProcessAutoShape2010, element6, bVarProcessAutoShape2010.getBounds());
                }
            }
        }
    }

    private void processArrow(p pVar, Element element) {
        Element element2 = element.element("stroke");
        if (element2 != null) {
            byte arrowType = getArrowType(element2.attributeValue("startarrow"));
            if (arrowType > 0) {
                pVar.o(arrowType, getArrowWidth(element2.attributeValue("startarrowwidth")), getArrowLength(element2.attributeValue("startarrowlength")));
            }
            byte arrowType2 = getArrowType(element2.attributeValue("endarrow"));
            if (arrowType2 > 0) {
                pVar.n(arrowType2, getArrowWidth(element2.attributeValue("endarrowwidth")), getArrowLength(element2.attributeValue("endarrowlength")));
            }
        }
    }

    private p processAutoShape(Element element, i iVar, r rVar, float f10, float f11, boolean z10) {
        Float[] fArr;
        DOCXReader dOCXReader;
        Element element2;
        p pVar;
        Path path;
        Path path2;
        PointF pointF;
        Path path3;
        PointF pointF2;
        PointF pointF3;
        Path path4;
        PointF pointF4;
        Path path5;
        PointF pointF5;
        Path path6;
        PointF pointF6;
        Path path7;
        String strAttributeValue;
        if (element == null) {
            return null;
        }
        int autoShapeType = getAutoShapeType(element);
        String[] strArrSplit = (element.attribute("adj") == null || (strAttributeValue = element.attributeValue("adj")) == null || strAttributeValue.length() <= 0) ? null : strAttributeValue.split(",");
        if (strArrSplit == null || strArrSplit.length <= 0) {
            fArr = null;
        } else {
            fArr = new Float[strArrSplit.length];
            for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                String str = strArrSplit[i10];
                if (str == null || str.length() <= 0) {
                    fArr[i10] = null;
                } else {
                    fArr[i10] = Float.valueOf(Float.parseFloat(str) / 21600.0f);
                }
            }
        }
        p1.b bVarProcessBackgroundAndFill = processBackgroundAndFill(element);
        r1.c cVarProcessLine = processLine(element);
        if (autoShapeType == 32 || autoShapeType == 33 || autoShapeType == 34 || autoShapeType == 38) {
            dOCXReader = this;
            element2 = element;
            pVar = new p();
            pVar.f17411k = autoShapeType;
            pVar.f17405i = cVarProcessLine;
            dOCXReader.processArrow(pVar, element2);
            if (pVar.f17411k == 33 && fArr == null) {
                pVar.f17412l = new Float[]{Float.valueOf(1.0f)};
            } else {
                pVar.f17412l = fArr;
            }
        } else {
            if (autoShapeType == 233) {
                pVar = new p();
                pVar.f17411k = UnknownRecord.BITMAP_00E9;
                processArrow(pVar, element);
                PathWithArrow pathWithArrowCreatePath = VMLPathParser.instance().createPath(pVar, element.attributeValue("path"), Math.round((cVarProcessLine != null ? cVarProcessLine.f15680a : 1) * processPolygonZoom(element, pVar, rVar, f10, f11)));
                if (pathWithArrowCreatePath != null) {
                    Path[] polygonPath = pathWithArrowCreatePath.getPolygonPath();
                    if (polygonPath != null) {
                        for (Path path8 : polygonPath) {
                            c1.b bVar = new c1.b();
                            bVar.f4820a = path8;
                            if (cVarProcessLine != null) {
                                bVar.a(cVarProcessLine);
                            }
                            if (bVarProcessBackgroundAndFill != null) {
                                bVar.f4821b = bVarProcessBackgroundAndFill;
                            }
                            pVar.r(bVar);
                        }
                    }
                    if (pathWithArrowCreatePath.getStartArrow() != null) {
                        pVar.r(getArrowExtendPath(pathWithArrowCreatePath.getStartArrow(), bVarProcessBackgroundAndFill, cVarProcessLine, true, pVar.f17417n.f17410c));
                    }
                    if (pathWithArrowCreatePath.getEndArrow() != null) {
                        pVar.r(getArrowExtendPath(pathWithArrowCreatePath.getEndArrow(), bVarProcessBackgroundAndFill, cVarProcessLine, true, pVar.f17418o.f17410c));
                    }
                }
            } else if (autoShapeType == 247 || autoShapeType == 248 || autoShapeType == 249) {
                pVar = new p();
                pVar.f17411k = autoShapeType;
                processArrow(pVar, element);
                Path path9 = new Path();
                int i11 = cVarProcessLine != null ? cVarProcessLine.f15680a : 1;
                if (autoShapeType == 20) {
                    if (cVarProcessLine != null) {
                        bVarProcessBackgroundAndFill = cVarProcessLine.f15682b;
                    }
                    PointF pointFH = processPoints(element.attributeValue("from"))[0];
                    PointF pointFH2 = processPoints(element.attributeValue("to"))[0];
                    if (pVar.q()) {
                        d1.a aVarE = d1.b.e(pointFH2.x, pointFH2.y, pointFH.x, pointFH.y, pVar.f17417n, i11);
                        path6 = aVarE.f10149a;
                        pointF5 = aVarE.f10150b;
                    } else {
                        pointF5 = null;
                        path6 = null;
                    }
                    if (pVar.p()) {
                        d1.a aVarE2 = d1.b.e(pointFH.x, pointFH.y, pointFH2.x, pointFH2.y, pVar.f17418o, i11);
                        path7 = aVarE2.f10149a;
                        pointF6 = aVarE2.f10150b;
                    } else {
                        pointF6 = null;
                        path7 = null;
                    }
                    if (pointF5 != null) {
                        pointFH = d1.b.h(pointFH.x, pointFH.y, pointF5.x, pointF5.y, pVar.f17417n.f17410c);
                    }
                    if (pointF6 != null) {
                        pointFH2 = d1.b.h(pointFH2.x, pointFH2.y, pointF6.x, pointF6.y, pVar.f17418o.f17410c);
                    }
                    path9.moveTo(pointFH.x, pointFH.y);
                    path9.lineTo(pointFH2.x, pointFH2.y);
                    path = path6;
                    path2 = path7;
                    cVarProcessLine = cVarProcessLine;
                    dOCXReader = this;
                    element2 = element;
                } else {
                    if (autoShapeType == 248) {
                        PointF pointFH3 = processPoints(element.attributeValue("from"))[0];
                        PointF pointF7 = processPoints(element.attributeValue("control1"))[0];
                        PointF pointF8 = processPoints(element.attributeValue("control2"))[0];
                        PointF pointFH4 = processPoints(element.attributeValue("to"))[0];
                        if (pVar.q()) {
                            d1.a aVarD = d1.b.d(pointFH4.x, pointFH4.y, pointF8.x, pointF8.y, pointF7.x, pointF7.y, pointFH3.x, pointFH3.y, pVar.f17417n, i11);
                            path4 = aVarD.f10149a;
                            pointF3 = aVarD.f10150b;
                        } else {
                            pointF3 = null;
                            path4 = null;
                        }
                        if (pVar.p()) {
                            d1.a aVarD2 = d1.b.d(pointFH3.x, pointFH3.y, pointF7.x, pointF7.y, pointF8.x, pointF8.y, pointFH4.x, pointFH4.y, pVar.f17418o, i11);
                            path5 = aVarD2.f10149a;
                            pointF4 = aVarD2.f10150b;
                        } else {
                            pointF4 = null;
                            path5 = null;
                        }
                        if (pointF3 != null) {
                            pointFH3 = d1.b.h(pointFH3.x, pointFH3.y, pointF3.x, pointF3.y, pVar.f17417n.f17410c);
                        }
                        if (pointF4 != null) {
                            pointFH4 = d1.b.h(pointFH4.x, pointFH4.y, pointF4.x, pointF4.y, pVar.f17418o.f17410c);
                        }
                        path9.moveTo(pointFH3.x, pointFH3.y);
                        path9.cubicTo(pointF7.x, pointF7.y, pointF8.x, pointF8.y, pointFH4.x, pointFH4.y);
                        dOCXReader = this;
                        element2 = element;
                        path = path4;
                        path2 = path5;
                    } else {
                        bVarProcessBackgroundAndFill = bVarProcessBackgroundAndFill;
                        cVarProcessLine = cVarProcessLine;
                        if (autoShapeType == 249) {
                            element2 = element;
                            dOCXReader = this;
                            PointF[] pointFArrProcessPoints = dOCXReader.processPoints(element2.attributeValue("points"));
                            int length = pointFArrProcessPoints.length;
                            if (pVar.q()) {
                                PointF pointF9 = pointFArrProcessPoints[1];
                                float f12 = pointF9.x;
                                float f13 = pointF9.y;
                                PointF pointF10 = pointFArrProcessPoints[0];
                                d1.a aVarE3 = d1.b.e(f12, f13, pointF10.x, pointF10.y, pVar.f17417n, i11);
                                path3 = aVarE3.f10149a;
                                pointF = aVarE3.f10150b;
                            } else {
                                pointF = null;
                                path3 = null;
                            }
                            if (pVar.p()) {
                                PointF pointF11 = pointFArrProcessPoints[length - 2];
                                float f14 = pointF11.x;
                                float f15 = pointF11.y;
                                PointF pointF12 = pointFArrProcessPoints[length - 1];
                                d1.a aVarE4 = d1.b.e(f14, f15, pointF12.x, pointF12.y, pVar.f17418o, i11);
                                Path path10 = aVarE4.f10149a;
                                pointF2 = aVarE4.f10150b;
                                path2 = path10;
                            } else {
                                pointF2 = null;
                                path2 = null;
                            }
                            if (pointF != null) {
                                PointF pointF13 = pointFArrProcessPoints[0];
                                pointFArrProcessPoints[0] = d1.b.h(pointF13.x, pointF13.y, pointF.x, pointF.y, pVar.f17417n.f17410c);
                            }
                            if (pointF2 != null) {
                                int i12 = length - 1;
                                PointF pointF14 = pointFArrProcessPoints[i12];
                                pointFArrProcessPoints[i12] = d1.b.h(pointF14.x, pointF14.y, pointF2.x, pointF2.y, pVar.f17418o.f17410c);
                            }
                            PointF pointF15 = pointFArrProcessPoints[0];
                            path9.moveTo(pointF15.x, pointF15.y);
                            for (int i13 = 1; i13 < pointFArrProcessPoints.length; i13++) {
                                PointF pointF16 = pointFArrProcessPoints[i13];
                                path9.lineTo(pointF16.x, pointF16.y);
                            }
                            path = path3;
                        } else {
                            dOCXReader = this;
                            element2 = element;
                            bVarProcessBackgroundAndFill = bVarProcessBackgroundAndFill;
                            path = null;
                            path2 = null;
                        }
                    }
                    bVarProcessBackgroundAndFill = bVarProcessBackgroundAndFill;
                }
                c1.b bVar2 = new c1.b();
                bVar2.f4820a = path9;
                r1.c cVar = cVarProcessLine;
                if (cVarProcessLine != null) {
                    bVar2.a(cVar);
                }
                if (bVarProcessBackgroundAndFill != null) {
                    bVar2.f4821b = bVarProcessBackgroundAndFill;
                }
                pVar.r(bVar2);
                if (path != null) {
                    pVar.r(getArrowExtendPath(path, bVarProcessBackgroundAndFill, cVar, true, pVar.f17417n.f17410c));
                }
                if (path2 != null) {
                    pVar.r(getArrowExtendPath(path2, bVarProcessBackgroundAndFill, cVar, true, pVar.f17418o.f17410c));
                }
            } else {
                String strAttributeValue2 = element.attributeValue(FacebookMediationAdapter.KEY_ID);
                if (strAttributeValue2 != null && strAttributeValue2.indexOf("WaterMarkObject") > 0) {
                    this.isProcessWatermark = true;
                }
                pVar = this.isProcessWatermark ? new t() : new p();
                pVar.f17411k = autoShapeType;
                processArrow(pVar, element);
                if (bVarProcessBackgroundAndFill != null) {
                    pVar.f17400c = bVarProcessBackgroundAndFill;
                }
                if (cVarProcessLine != null) {
                    pVar.f17405i = cVarProcessLine;
                }
                pVar.f17412l = fArr;
            }
            dOCXReader = this;
            element2 = element;
        }
        pVar.f17413m = true;
        pVar.f17448y = rVar == null ? getShapeWrapType(element) : rVar.f17450n;
        processAutoShapeStyle(element, pVar, rVar, f10, f11);
        dOCXReader.processRotation(pVar);
        if (dOCXReader.isProcessWatermark) {
            dOCXReader.processWatermark((t) pVar, element2);
            dOCXReader.isProcessWatermark = false;
        }
        if (rVar == null) {
            dOCXReader.addShape(pVar, iVar);
        } else {
            rVar.n(pVar);
        }
        return pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r19v0, types: [androidx.appcompat.widget.wps.fc.doc.DOCXReader, androidx.appcompat.widget.wps.system.c] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v14, types: [w1.p] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r23v0, types: [w1.f, w1.g, w1.r] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [w1.b] */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4, types: [w1.b, w1.g] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    private w1.b processAutoShape2010(PackagePart packagePart, i iVar, Element element, r rVar, float f10, float f11, int i10, int i11, boolean z10) {
        Rectangle rectangle;
        ?? pVar;
        w1.e eVar;
        PackagePart packagePart2;
        Object objAddPicture;
        ?? r10 = 0;
        r10 = 0;
        r10 = 0;
        r10 = 0;
        r10 = 0;
        if (element != null) {
            String name = element.getName();
            Element element2 = (name.equals("wsp") || name.equals("sp") || name.equals("pic")) ? element.element("spPr") : (name.equals("wgp") || name.equals("grpSp")) ? element.element("grpSpPr") : null;
            if (element2 != null) {
                Rectangle shapeAnchor = ReaderKit.instance().getShapeAnchor(element2.element("xfrm"), f10, f11);
                if (shapeAnchor != null) {
                    if (z10) {
                        shapeAnchor.x += i10;
                        shapeAnchor.f2535y += i11;
                    }
                    shapeAnchor = processGrpSpRect(rVar, shapeAnchor);
                }
                rectangle = shapeAnchor;
            } else {
                rectangle = null;
            }
            if (rectangle != null && (name.equals("wgp") || name.equals("grpSp"))) {
                Element element3 = element.element("grpSpPr");
                if (element3 != null) {
                    float[] anchorFitZoom = ReaderKit.instance().getAnchorFitZoom(element3.element("xfrm"));
                    Rectangle childShapeAnchor = ReaderKit.instance().getChildShapeAnchor(element3.element("xfrm"), anchorFitZoom[0] * f10, anchorFitZoom[1] * f11);
                    if (z10) {
                        childShapeAnchor.x += i10;
                        childShapeAnchor.f2535y += i11;
                    }
                    r rVar2 = new r();
                    int i12 = rectangle.x - childShapeAnchor.x;
                    int i13 = rectangle.f2535y - childShapeAnchor.f2535y;
                    rVar2.f17414k = i12;
                    rVar2.f17415l = i13;
                    rVar2.d = rectangle;
                    ReaderKit.instance().processRotation(element3, rVar2);
                    for (Iterator itElementIterator = element.elementIterator(); itElementIterator.hasNext(); itElementIterator = itElementIterator) {
                        processAutoShape2010(packagePart, iVar, (Element) itElementIterator.next(), rVar2, anchorFitZoom[0] * f10, anchorFitZoom[1] * f11, 0, 0, false);
                        rVar2 = rVar2;
                    }
                    r rVar3 = rVar2;
                    objAddPicture = rVar3;
                    if (rVar == 0) {
                        pVar = new p();
                        pVar.B = rVar3;
                        r10 = pVar;
                    } else {
                        r10 = objAddPicture;
                    }
                }
            } else if (rectangle != null) {
                if (name.equals("wsp") || name.equals("sp")) {
                    try {
                        if (!this.isProcessHF || (packagePart2 = this.hfPart) == null) {
                            w1.e eVarP = m.P(this.control, this.zipPackage, packagePart, element, rectangle, this.themeColor, 0, hasTextbox2010(element));
                            eVar = eVarP;
                            pVar = eVarP;
                            if (eVarP != null) {
                                try {
                                    processTextbox2010(packagePart, (p) eVar, element);
                                    pVar = eVar;
                                } catch (Exception e4) {
                                    e = e4;
                                    r10 = eVar;
                                    e.printStackTrace();
                                }
                            }
                        } else {
                            w1.e eVarP2 = m.P(this.control, this.zipPackage, packagePart2, element, rectangle, this.themeColor, 0, hasTextbox2010(element));
                            pVar = eVarP2;
                            if (eVarP2 != null) {
                                eVar = eVarP2;
                                processTextbox2010(packagePart, (p) eVar, element);
                                pVar = eVar;
                            }
                        }
                        r10 = pVar;
                    } catch (Exception e10) {
                        e = e10;
                    }
                } else if (name.equals("pic")) {
                    objAddPicture = addPicture(element, rectangle);
                    r10 = objAddPicture;
                }
            }
            if (r10 != 0) {
                if (rVar == 0) {
                    addShape(r10, iVar);
                } else {
                    r10.f17398a = rVar;
                    if (r10 instanceof p) {
                        ((p) r10).f17448y = rVar.f17450n;
                    }
                    rVar.n(r10);
                }
            }
        }
        return r10;
    }

    private w1.b processAutoShape2010(i iVar, Element element, r rVar, float f10, float f11, int i10, int i11, boolean z10) {
        return processAutoShape2010(this.packagePart, iVar, element, rVar, f10, f11, i10, i11, z10);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e4  */
    private void processAutoShapeForPict(Element element, i iVar, r rVar, float f10, float f11) {
        p pVarProcessAutoShape;
        w1.b bVar;
        float f12;
        float f13;
        float f14;
        float f15;
        String strAttributeValue;
        String[] strArrSplit;
        String strAttributeValue2;
        String[] strArrSplit2;
        String name = element.getName();
        if (!"group".equalsIgnoreCase(name)) {
            String strAttributeValue3 = element.attributeValue(FacebookMediationAdapter.KEY_ID);
            if (strAttributeValue3 == null || !(strAttributeValue3.startsWith("Genko") || strAttributeValue3.startsWith("Header") || strAttributeValue3.startsWith("Footer"))) {
                if ("shape".equalsIgnoreCase(name)) {
                    if (element.element("imagedata") != null) {
                        processPicture(element, iVar);
                        return;
                    } else {
                        pVarProcessAutoShape = processAutoShape(element, iVar, rVar, f10, f11, hasTextbox2007(element));
                        if (pVarProcessAutoShape == null) {
                            return;
                        }
                    }
                } else if ((!"line".equalsIgnoreCase(name) && !"polyline".equalsIgnoreCase(name) && !"curve".equalsIgnoreCase(name) && !"rect".equalsIgnoreCase(name) && !"roundrect".equalsIgnoreCase(name) && !"oval".equalsIgnoreCase(name)) || (pVarProcessAutoShape = processAutoShape(element, iVar, rVar, f10, f11, hasTextbox2007(element))) == null) {
                    return;
                }
                processTextbox2007(this.packagePart, pVarProcessAutoShape, element);
                return;
            }
            return;
        }
        String strAttributeValue4 = element.attributeValue(FacebookMediationAdapter.KEY_ID);
        if (strAttributeValue4 == null || !(strAttributeValue4.startsWith("Genko") || strAttributeValue4.startsWith("Header") || strAttributeValue4.startsWith("Footer"))) {
            r rVar2 = new r();
            if (rVar == null) {
                p pVar = new p();
                pVar.B = rVar2;
                bVar = pVar;
            } else {
                bVar = rVar2;
            }
            Rectangle rectangleProcessAutoShapeStyle = processAutoShapeStyle(element, bVar, rVar, f10, f11);
            if (rectangleProcessAutoShapeStyle == null) {
                bVar.dispose();
                return;
            }
            float[] fArr = {1.0f, 1.0f};
            Rectangle rectangle = new Rectangle();
            if (element.attribute("coordorigin") == null || (strAttributeValue2 = element.attributeValue("coordorigin")) == null || strAttributeValue2.length() <= 0 || (strArrSplit2 = strAttributeValue2.split(",")) == null) {
                f12 = 0.0f;
                f13 = 0.0f;
            } else if (strArrSplit2.length == 2) {
                f13 = strArrSplit2[0].length() > 0 ? Float.parseFloat(strArrSplit2[0]) : 0.0f;
                f12 = Float.parseFloat(strArrSplit2[1]);
            } else if (strArrSplit2.length == 1) {
                f13 = Float.parseFloat(strArrSplit2[0]);
                f12 = 0.0f;
            } else {
                f12 = 0.0f;
                f13 = 0.0f;
            }
            if (element.attribute("coordsize") == null || (strAttributeValue = element.attributeValue("coordsize")) == null || strAttributeValue.length() <= 0 || (strArrSplit = strAttributeValue.split(",")) == null) {
                f14 = 0.0f;
                f15 = 0.0f;
            } else if (strArrSplit.length == 2) {
                f14 = strArrSplit[0].length() > 0 ? Float.parseFloat(strArrSplit[0]) : 0.0f;
                f15 = Float.parseFloat(strArrSplit[1]);
            } else {
                if (strArrSplit.length == 1) {
                    f14 = Float.parseFloat(strArrSplit[0]);
                } else {
                    f14 = 0.0f;
                }
                f15 = 0.0f;
            }
            if (f14 != 0.0f && f15 != 0.0f) {
                float f16 = rectangleProcessAutoShapeStyle.width * 914400;
                boolean z10 = x1.a.f18666a;
                fArr[0] = ((f16 / 96.0f) / f10) / f14;
                fArr[1] = (((rectangleProcessAutoShapeStyle.height * 914400) / 96.0f) / f11) / f15;
            }
            Rectangle rectangleProcessGrpSpRect = processGrpSpRect(rVar, rectangleProcessAutoShapeStyle);
            float f17 = fArr[0];
            boolean z11 = x1.a.f18666a;
            int i10 = (int) ((((f13 * f17) * f10) * 96.0f) / 914400.0f);
            rectangle.x = i10;
            float f18 = fArr[1];
            int i11 = (int) ((((f12 * f18) * f11) * 96.0f) / 914400.0f);
            rectangle.f2535y = i11;
            rectangle.width = (int) ((((f14 * f17) * f10) * 96.0f) / 914400.0f);
            rectangle.height = (int) ((((f15 * f18) * f11) * 96.0f) / 914400.0f);
            if (rVar == null) {
                rectangle.x = i10 + rectangleProcessGrpSpRect.x;
                rectangle.f2535y = i11 + rectangleProcessGrpSpRect.f2535y;
            }
            int i12 = rectangleProcessGrpSpRect.x - rectangle.x;
            int i13 = rectangleProcessGrpSpRect.f2535y - rectangle.f2535y;
            rVar2.f17414k = i12;
            rVar2.f17415l = i13;
            rVar2.d = rectangleProcessGrpSpRect;
            rVar2.f17398a = rVar;
            rVar2.f17403g = bVar.f17403g;
            rVar2.f17401e = bVar.f17401e;
            rVar2.f17402f = bVar.f17402f;
            if (rVar == null) {
                short shapeWrapType = getShapeWrapType(element);
                rVar2.f17450n = shapeWrapType;
                ((p) bVar).f17448y = shapeWrapType;
            } else {
                rVar2.f17450n = rVar.f17450n;
            }
            Iterator itElementIterator = element.elementIterator();
            while (itElementIterator.hasNext()) {
                processAutoShapeForPict((Element) itElementIterator.next(), iVar, rVar2, fArr[0] * f10, fArr[1] * f11);
            }
            for (g gVar : rVar2.o()) {
                if ((gVar instanceof o) && (bVar instanceof o)) {
                    o oVar = (o) gVar;
                    o oVar2 = (o) bVar;
                    oVar.f17448y = oVar2.f17448y;
                    oVar.f17442q = oVar2.f17442q;
                    oVar.f17443r = oVar2.f17443r;
                    oVar.f17444s = oVar2.f17444s;
                    oVar.t = oVar2.t;
                    oVar.f17445u = oVar2.f17445u;
                    oVar.f17446v = oVar2.f17446v;
                    oVar.f17447w = oVar2.f17447w;
                    oVar.x = oVar2.x;
                }
            }
            if (rVar == null) {
                addShape(bVar, iVar);
            } else {
                rVar.n(bVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:166:0x037f  */
    private Rectangle processAutoShapeStyle(Element element, w1.b bVar, f fVar, float f10, float f11) {
        String strAttributeValue;
        String strAttributeValue2;
        String[] strArr;
        float f12;
        String str;
        p pVar;
        byte b10;
        p pVar2;
        byte b11;
        int i10;
        float valueInPt;
        float valueInPt2;
        if (element == null || bVar == null || element.attribute("style") == null || element.attribute("style") == null || (strAttributeValue = element.attributeValue("style")) == null) {
            return null;
        }
        String[] strArrSplit = strAttributeValue.split(";");
        float valueInPt3 = 0.0f;
        char c4 = 0;
        float f13 = 0.0f;
        float f14 = 0.0f;
        float valueInPt4 = 0.0f;
        int i11 = 0;
        while (i11 < strArrSplit.length) {
            String[] strArrSplit2 = strArrSplit[i11].split(":");
            if (strArrSplit2 == null || (str = strArrSplit2[c4]) == null || strArrSplit2[1] == null || "position".equalsIgnoreCase(str)) {
                strArr = strArrSplit;
                f12 = valueInPt3;
                valueInPt3 = f12;
            } else {
                if ("left".equalsIgnoreCase(strArrSplit2[c4])) {
                    valueInPt2 = getValueInPt(strArrSplit2[1], f10);
                } else {
                    if ("top".equalsIgnoreCase(strArrSplit2[c4])) {
                        valueInPt = getValueInPt(strArrSplit2[1], f11);
                    } else {
                        if ("text-align".equalsIgnoreCase(strArrSplit2[c4])) {
                            strArr = strArrSplit;
                            f12 = valueInPt3;
                        } else {
                            if ("margin-left".equalsIgnoreCase(strArrSplit2[c4])) {
                                valueInPt2 = getValueInPt(strArrSplit2[1], 1.0f);
                            } else if ("margin-top".equalsIgnoreCase(strArrSplit2[c4])) {
                                valueInPt = getValueInPt(strArrSplit2[1], 1.0f);
                            } else if ("width".equalsIgnoreCase(strArrSplit2[c4])) {
                                valueInPt4 = getValueInPt(strArrSplit2[1], f10);
                            } else if ("height".equalsIgnoreCase(strArrSplit2[c4])) {
                                valueInPt3 = getValueInPt(strArrSplit2[1], f11);
                            } else {
                                if ("mso-width-percent".equalsIgnoreCase(strArrSplit2[c4])) {
                                    if (this.relativeType.contains(bVar)) {
                                        this.relativeValue.get(bVar)[c4] = (int) Float.parseFloat(strArrSplit2[1]);
                                    } else {
                                        int[] iArr = new int[4];
                                        iArr[c4] = (int) Float.parseFloat(strArrSplit2[1]);
                                        this.relativeType.add(bVar);
                                        this.relativeValue.put(bVar, iArr);
                                    }
                                } else if ("mso-height-percent".equalsIgnoreCase(strArrSplit2[c4])) {
                                    if (this.relativeType.contains(bVar)) {
                                        this.relativeValue.get(bVar)[2] = (int) Float.parseFloat(strArrSplit2[1]);
                                    } else {
                                        int[] iArr2 = new int[4];
                                        iArr2[2] = (int) Float.parseFloat(strArrSplit2[1]);
                                        this.relativeType.add(bVar);
                                        this.relativeValue.put(bVar, iArr2);
                                    }
                                } else if ("flip".equalsIgnoreCase(strArrSplit2[0])) {
                                    if ("x".equalsIgnoreCase(strArrSplit2[1])) {
                                        bVar.f17401e = true;
                                    } else if ("y".equalsIgnoreCase(strArrSplit2[1])) {
                                        bVar.f17402f = true;
                                    }
                                } else if (CellUtil.ROTATION.equalsIgnoreCase(strArrSplit2[0])) {
                                    if (strArrSplit2[1].indexOf("fd") > 0) {
                                        String str2 = strArrSplit2[1];
                                        String strSubstring = str2.substring(0, str2.length() - 2);
                                        strArrSplit2[1] = strSubstring;
                                        i10 = NumberFormatUtil.toInt(strSubstring) / 60000;
                                    } else {
                                        i10 = NumberFormatUtil.toInt(strArrSplit2[1]);
                                    }
                                    bVar.f17403g = i10;
                                } else if (!"mso-width-relative".equalsIgnoreCase(strArrSplit2[0]) && !"mso-height-relative".equalsIgnoreCase(strArrSplit2[0])) {
                                    if (fVar == null && bVar.getType() != 7 && "mso-position-horizontal".equalsIgnoreCase(strArrSplit2[0])) {
                                        ((p) bVar).t = getAlign(strArrSplit2[1]);
                                    } else if (fVar == null && bVar.getType() != 7 && "mso-left-percent".equalsIgnoreCase(strArrSplit2[0])) {
                                        p pVar3 = (p) bVar;
                                        pVar3.f17444s = NumberFormatUtil.toInt(strArrSplit2[1]);
                                        pVar3.f17442q = (byte) 1;
                                    } else {
                                        strArr = strArrSplit;
                                        if (fVar != null || bVar.getType() == 7) {
                                            f12 = valueInPt3;
                                        } else {
                                            f12 = valueInPt3;
                                            if ("mso-position-horizontal-relative".equalsIgnoreCase(strArrSplit2[0])) {
                                                if ("margin".equalsIgnoreCase(strArrSplit2[1])) {
                                                    ((p) bVar).f17443r = (byte) 1;
                                                } else {
                                                    if ("page".equalsIgnoreCase(strArrSplit2[1])) {
                                                        pVar2 = (p) bVar;
                                                        b11 = 2;
                                                    } else if ("left-margin-area".equalsIgnoreCase(strArrSplit2[1])) {
                                                        pVar2 = (p) bVar;
                                                        b11 = 4;
                                                    } else if ("right-margin-area".equalsIgnoreCase(strArrSplit2[1])) {
                                                        pVar2 = (p) bVar;
                                                        b11 = 5;
                                                    } else if ("inner-margin-area".equalsIgnoreCase(strArrSplit2[1])) {
                                                        pVar2 = (p) bVar;
                                                        b11 = 8;
                                                    } else if ("outer-margin-area".equalsIgnoreCase(strArrSplit2[1])) {
                                                        pVar2 = (p) bVar;
                                                        b11 = 9;
                                                    } else if ("text".equalsIgnoreCase(strArrSplit2[1])) {
                                                        pVar2 = (p) bVar;
                                                        b11 = 0;
                                                    } else if ("char".equalsIgnoreCase(strArrSplit2[1])) {
                                                        pVar2 = (p) bVar;
                                                        b11 = 3;
                                                    }
                                                    pVar2.f17443r = b11;
                                                }
                                            }
                                        }
                                        if (fVar == null && bVar.getType() != 7 && "mso-position-vertical".equalsIgnoreCase(strArrSplit2[0])) {
                                            ((p) bVar).x = getAlign(strArrSplit2[1]);
                                        } else if (fVar == null && bVar.getType() != 7 && "mso-top-percent".equalsIgnoreCase(strArrSplit2[0])) {
                                            p pVar4 = (p) bVar;
                                            pVar4.f17447w = NumberFormatUtil.toInt(strArrSplit2[1]);
                                            pVar4.f17445u = (byte) 1;
                                        } else if (fVar == null && bVar.getType() != 7 && "mso-position-vertical-relative".equalsIgnoreCase(strArrSplit2[0])) {
                                            if ("line".equalsIgnoreCase(strArrSplit2[1])) {
                                                pVar = (p) bVar;
                                                b10 = 11;
                                            } else if ("text".equalsIgnoreCase(strArrSplit2[1])) {
                                                pVar = (p) bVar;
                                                b10 = 10;
                                            } else if ("margin".equalsIgnoreCase(strArrSplit2[1])) {
                                                ((p) bVar).f17446v = (byte) 1;
                                            } else if ("page".equalsIgnoreCase(strArrSplit2[1])) {
                                                pVar = (p) bVar;
                                                b10 = 2;
                                            } else if ("top-margin-area".equalsIgnoreCase(strArrSplit2[1])) {
                                                pVar = (p) bVar;
                                                b10 = 6;
                                            } else if ("bottom-margin-area".equalsIgnoreCase(strArrSplit2[1])) {
                                                pVar = (p) bVar;
                                                b10 = 7;
                                            } else if ("inner-margin-area".equalsIgnoreCase(strArrSplit2[1])) {
                                                pVar = (p) bVar;
                                                b10 = 8;
                                            } else if ("outer-margin-area".equalsIgnoreCase(strArrSplit2[1])) {
                                                pVar = (p) bVar;
                                                b10 = 9;
                                            }
                                            pVar.f17446v = b10;
                                        }
                                    }
                                }
                                strArr = strArrSplit;
                                f12 = valueInPt3;
                            }
                            strArr = strArrSplit;
                        }
                        valueInPt3 = f12;
                    }
                    f14 += valueInPt;
                    strArr = strArrSplit;
                }
                f13 += valueInPt2;
                strArr = strArrSplit;
            }
            i11++;
            strArrSplit = strArr;
            c4 = 0;
        }
        Rectangle rectangle = new Rectangle();
        float f15 = x1.a.f18670f;
        rectangle.x = (int) (f13 * f15);
        rectangle.f2535y = (int) (f14 * f15);
        rectangle.width = (int) (valueInPt4 * f15);
        rectangle.height = (int) (valueInPt3 * f15);
        if (bVar.getType() != 7 && ((p) bVar).B == null) {
            processGrpSpRect(fVar, rectangle);
        }
        if (bVar instanceof p) {
            p pVar5 = (p) bVar;
            if (pVar5.f17411k == 233 && (strAttributeValue2 = element.attributeValue("coordsize")) != null && strAttributeValue2.length() > 0) {
                String[] strArrSplit3 = strAttributeValue2.split(",");
                Matrix matrix = new Matrix();
                matrix.postScale(rectangle.width / NumberFormatUtil.toInt(strArrSplit3[0]), rectangle.height / NumberFormatUtil.toInt(strArrSplit3[1]));
                Iterator it = pVar5.f17407p.iterator();
                while (it.hasNext()) {
                    ((c1.b) it.next()).f4820a.transform(matrix);
                }
            }
        }
        bVar.d = rectangle;
        return rectangle;
    }

    private p1.b processBackgroundAndFill(Element element) {
        String strAttributeValue;
        String strAttributeValue2;
        PackagePart packagePart;
        String strAttributeValue3;
        p1.b bVar = null;
        if (element.attribute("filled") == null || (strAttributeValue3 = element.attributeValue("filled")) == null || strAttributeValue3.length() <= 0 || !(strAttributeValue3.equals("f") || strAttributeValue3.equals("false"))) {
            Element element2 = element.element("fill");
            int color = -1;
            if (element2 != null && element2.attribute(FacebookMediationAdapter.KEY_ID) != null && (strAttributeValue2 = element2.attributeValue(FacebookMediationAdapter.KEY_ID)) != null && strAttributeValue2.length() > 0) {
                PackagePart part = (!this.isProcessHF || (packagePart = this.hfPart) == null) ? this.zipPackage.getPart(this.packagePart.getRelationship(strAttributeValue2).getTargetURI()) : this.zipPackage.getPart(packagePart.getRelationship(strAttributeValue2).getTargetURI());
                if (part != null) {
                    bVar = new p1.b();
                    byte fillType = getFillType(element2.attributeValue("type"));
                    try {
                        if (fillType == 2) {
                            bVar.f15138c = (byte) 2;
                            bVar.f15140f = new p1.g(this.control.c().g().i(this.control.c().g().c(part)), 0, 1.0f, 1.0f);
                        } else if (fillType == 1) {
                            String strAttributeValue4 = element.attributeValue("fillcolor");
                            int color2 = (strAttributeValue4 == null || strAttributeValue4.length() <= 0) ? -1 : getColor(strAttributeValue4, false);
                            String strAttributeValue5 = element2.attributeValue("color2");
                            int color3 = strAttributeValue5 != null ? getColor(strAttributeValue5, true) : -1;
                            bVar.f15138c = (byte) 1;
                            bVar.f15140f = new p1.e(this.control.c().g().i(this.control.c().g().c(part)), color3, color2);
                        } else {
                            bVar.f15138c = (byte) 3;
                            bVar.f15139e = this.control.c().g().c(part);
                        }
                    } catch (Exception e4) {
                        this.control.c().c().a(false, e4);
                    }
                }
            }
            if (bVar == null) {
                bVar = new p1.b();
                byte fillType2 = element2 != null ? getFillType(element2.attributeValue("type")) : (byte) 0;
                if (element2 == null || fillType2 == 0) {
                    bVar.f15138c = (byte) 0;
                    String strAttributeValue6 = element.attributeValue("fillcolor");
                    if (strAttributeValue6 != null && strAttributeValue6.length() > 0) {
                        color = getColor(strAttributeValue6, true);
                    }
                    if (element2 != null && (strAttributeValue = element2.attributeValue("opacity")) != null) {
                        float f10 = Float.parseFloat(strAttributeValue);
                        if (f10 > 1.0f) {
                            f10 /= 65536.0f;
                        }
                        color = (((byte) (f10 * 255.0f)) << 24) | (16777215 & color);
                    }
                    bVar.d = color;
                } else {
                    p1.c gradient = readGradient(element, element2, fillType2);
                    bVar.f15138c = fillType2;
                    bVar.f15140f = gradient;
                }
            }
        }
        return bVar;
    }

    private void processBorder(Element element, r1.a aVar) {
        String strAttributeValue = element.attributeValue("color");
        if (strAttributeValue != null && !"auto".equals(strAttributeValue)) {
            Color.parseColor("#".concat(strAttributeValue));
        }
        aVar.getClass();
        String strAttributeValue2 = element.attributeValue("space");
        if (strAttributeValue2 != null) {
            NumberFormatUtil.toInt(strAttributeValue2);
            boolean z10 = x1.a.f18666a;
        }
        aVar.getClass();
    }

    private void processBulletNumber() throws IOException {
        PackagePart part;
        Element element;
        String strAttributeValue;
        Integer num;
        PackageRelationship relationship = this.packagePart.getRelationshipsByType(PackageRelationshipTypes.BULLET_NUMBER_PART).getRelationship(0);
        if (relationship == null || (part = this.zipPackage.getPart(relationship.getTargetURI())) == null) {
            return;
        }
        SAXReader sAXReader = new SAXReader();
        InputStream inputStream = part.getInputStream();
        Element rootElement = sAXReader.read(inputStream).getRootElement();
        for (Element element2 : rootElement.elements("num")) {
            Element element3 = element2.element("abstractNumId");
            if (element3 != null) {
                this.bulletNumbersID.put(element2.attributeValue("numId"), element3.attributeValue("val"));
            }
        }
        for (Element element4 : rootElement.elements("abstractNum")) {
            s1.a aVar = new s1.a();
            String strAttributeValue2 = element4.attributeValue("abstractNumId");
            if (strAttributeValue2 != null) {
                aVar.f15949a = NumberFormatUtil.toInt(strAttributeValue2);
            }
            List listElements = element4.elements("lvl");
            int size = listElements.size();
            s1.b[] bVarArr = new s1.b[size];
            for (int i10 = 0; i10 < size; i10++) {
                s1.b bVar = new s1.b();
                bVarArr[i10] = bVar;
                processListLevel(bVar, (Element) listElements.get(i10));
            }
            aVar.f15951c = bVarArr;
            if (size == 0 && (element = element4.element("numStyleLink")) != null && (strAttributeValue = element.attributeValue("val")) != null && (num = this.styleStrID.get(strAttributeValue)) != null) {
                aVar.f15950b = num.shortValue();
                l lVarA = i2.m.f12281b.a(num.intValue());
                int iB = lVarA.f12280c.b(SeriesTextRecord.sid, true);
                if (iB == Integer.MIN_VALUE) {
                    iB = -1;
                }
                if (iB >= 0) {
                    lVarA.f12280c.e(SeriesTextRecord.sid, NumberFormatUtil.toInt(this.bulletNumbersID.get(String.valueOf(iB))));
                }
            }
            l8.c cVarE = this.control.c().e();
            Integer numValueOf = Integer.valueOf(aVar.f15949a);
            LinkedHashMap linkedHashMap = (LinkedHashMap) cVarE.f13798a;
            linkedHashMap.put(numValueOf, aVar);
            linkedHashMap.size();
        }
        inputStream.close();
    }

    private int processCell(Element element, l3.c cVar, int i10, boolean z10, String str) {
        l3.a aVar = new l3.a();
        aVar.f12264a = this.offset;
        Element element2 = element.element("tcPr");
        int iProcessCellAttribute = element2 != null ? processCellAttribute(element2, aVar.f12266c, i10) : 0;
        processParagraphs_Table(element.elements(), 1);
        aVar.f12265b = this.offset;
        cVar.d.a(aVar);
        if (z10 && this.tableStyle.containsKey(str)) {
            ((i2.b) aVar.f12266c).e((short) 8202, this.tableStyle.get(str).intValue());
        }
        if (iProcessCellAttribute > 0) {
            for (int i11 = 1; i11 < iProcessCellAttribute; i11++) {
                cVar.d.a(new l3.a());
            }
        }
        return iProcessCellAttribute;
    }

    private int processCellAttribute(Element element, i2.e eVar, int i10) {
        Element element2 = element.element("gridSpan");
        int i11 = element2 != null ? NumberFormatUtil.toInt(element2.attributeValue("val")) : 1;
        Element element3 = element.element("tcW");
        int iIntValue = 0;
        if (element3 != null) {
            int iMax = NumberFormatUtil.toInt(element3.attributeValue("w"));
            String strAttributeValue = element3.attributeValue("type");
            if ("pct".equals(strAttributeValue) || "auto".equals(strAttributeValue)) {
                for (int i12 = i10; i12 < i10 + i11; i12++) {
                    iIntValue += this.tableGridCol.get(Integer.valueOf(i12)).intValue();
                }
                iMax = Math.max(iIntValue, iMax);
            }
            ((i2.b) eVar).e((short) 12297, iMax);
        } else {
            for (int i13 = i10; i13 < i10 + i11; i13++) {
                iIntValue += this.tableGridCol.get(Integer.valueOf(i13)).intValue();
            }
            ((i2.b) eVar).e((short) 12297, iIntValue);
        }
        Element element4 = element.element("vMerge");
        if (element4 != null) {
            ((i2.b) eVar).e((short) 12303, 1);
            if (element4.attributeValue("val") != null) {
                ((i2.b) eVar).e((short) 12302, 1);
            }
        }
        Element element5 = element.element("vAlign");
        if (element5 != null) {
            String strAttributeValue2 = element5.attributeValue("val");
            if ("center".equals(strAttributeValue2)) {
                ((i2.b) eVar).e((short) 12304, 1);
            } else if ("bottom".equals(strAttributeValue2)) {
                ((i2.b) eVar).e((short) 12304, 2);
            }
        }
        return i11;
    }

    private void processEmbeddedTable(Element element, int i10) {
        Iterator it = element.elements("tr").iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Element) it.next()).elements("tc").iterator();
            while (it2.hasNext()) {
                processParagraphs_Table(((Element) it2.next()).elements(), i10);
            }
        }
    }

    private Rectangle processGrpSpRect(f fVar, Rectangle rectangle) {
        if (fVar != null) {
            rectangle.x += fVar.f17414k;
            rectangle.f2535y += fVar.f17415l;
        }
        return rectangle;
    }

    private void processHeaderAndFooter(PackageRelationship packageRelationship, boolean z10) throws IOException {
        if (packageRelationship != null) {
            PackagePart part = this.zipPackage.getPart(packageRelationship.getTargetURI());
            this.hfPart = part;
            if (part != null) {
                this.isProcessHF = true;
                this.offset = z10 ? 1152921504606846976L : 2305843009213693952L;
                SAXReader sAXReader = new SAXReader();
                InputStream inputStream = this.hfPart.getInputStream();
                List listElements = sAXReader.read(inputStream).getRootElement().elements();
                l3.b bVar = new l3.b(z10 ? (short) 5 : (short) 6);
                bVar.f12264a = this.offset;
                processParagraphs(listElements);
                long j10 = this.offset;
                bVar.f12265b = j10;
                this.wpdoc.l(bVar, j10);
                inputStream.close();
                this.isProcessHF = false;
            }
        }
    }

    private h processHyperlinkRun(Element element, i iVar) {
        PackageRelationship relationshipByID;
        int iB;
        Element element2;
        String text;
        String strAttributeValue;
        try {
            String strAttributeValue2 = element.attributeValue(FacebookMediationAdapter.KEY_ID);
            relationshipByID = strAttributeValue2 != null ? this.packagePart.getRelationshipsByType(PackageRelationshipTypes.HYPERLINK_PART).getRelationshipByID(strAttributeValue2) : null;
            while (true) {
                h hVar = null;
                for (Element element3 : element.elements(ADRequestList.ORDER_R)) {
                    Element element4 = element3.element("instrText");
                    if (element4 != null && (text = element4.getText()) != null && text.contains("PAGEREF")) {
                        iB = -1;
                    }
                    Element element5 = element3.element("ruby");
                    if (element5 == null || (element2 = element5.element("rubyBase")) == null || (element3 = element2.element(ADRequestList.ORDER_R)) != null) {
                        Element element6 = element3.element("t");
                        if (element6 == null) {
                            Element element7 = element3.element("drawing");
                            if (element7 != null) {
                                processPictureAndDiagram(element7, iVar);
                            }
                        } else {
                            String text2 = element6.getText();
                            int length = text2.length();
                            if (length > 0) {
                                hVar = new h(text2);
                                i2.e eVar = hVar.f12266c;
                                Element element8 = element3.element("rPr");
                                if (element8 != null) {
                                    processRunAttribute(element8, eVar);
                                }
                                long j10 = this.offset;
                                hVar.f12264a = j10;
                                long j11 = j10 + ((long) length);
                                this.offset = j11;
                                hVar.f12265b = j11;
                                iVar.a(hVar);
                                if (iB >= 0) {
                                    ((i2.b) eVar).e((short) 3, -16776961);
                                    ((i2.b) eVar).e((short) 8, 1);
                                    ((i2.b) eVar).e((short) 9, -16776961);
                                    ((i2.b) eVar).e((short) 12, iB);
                                }
                            }
                        }
                    }
                }
                return hVar;
            }
        } catch (InvalidFormatException e4) {
            this.control.c().c().a(true, e4);
        }
        iB = relationshipByID != null ? this.control.c().d().b(1, relationshipByID.getTargetURI().toString()) : -1;
        if (iB == -1 && (strAttributeValue = element.attributeValue("anchor")) != null) {
            iB = this.control.c().d().b(5, strAttributeValue);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a0 A[PHI: r0
  0x00a0: PHI (r0v15 java.lang.String) = (r0v9 java.lang.String), (r0v10 java.lang.String), (r0v11 java.lang.String) binds: [B:32:0x009e, B:35:0x00ab, B:38:0x00b4] A[DONT_GENERATE, DONT_INLINE]] */
    private r1.c processLine(Element element) {
        Element element2;
        int iRound;
        String strAttributeValue = element.attributeValue("stroked");
        if ("f".equalsIgnoreCase(strAttributeValue) || "false".equalsIgnoreCase(strAttributeValue)) {
            return null;
        }
        String strAttributeValue2 = element.attributeValue("type");
        List listElements = element.getParent().elements("shapetype");
        if (strAttributeValue2 != null && listElements != null) {
            Iterator it = listElements.iterator();
            do {
                if (!it.hasNext()) {
                    element2 = null;
                    break;
                }
                element2 = (Element) it.next();
            } while (!strAttributeValue2.equals("#" + element2.attributeValue(FacebookMediationAdapter.KEY_ID)));
        } else {
            element2 = null;
            break;
        }
        if (element2 != null) {
            String strAttributeValue3 = element2.attributeValue("stroked");
            if ("f".equalsIgnoreCase(strAttributeValue3) || "false".equalsIgnoreCase(strAttributeValue3)) {
                return null;
            }
        }
        String strAttributeValue4 = element.attributeValue("strokecolor");
        boolean z10 = false;
        int color = (strAttributeValue4 == null || strAttributeValue4.length() <= 0) ? -16777216 : getColor(strAttributeValue4, false);
        p1.b bVar = new p1.b();
        bVar.d = color;
        String strAttributeValue5 = element.attributeValue("strokeweight");
        if (element.attributeValue("strokeweight") != null) {
            String str = "pt";
            if (strAttributeValue5.indexOf("pt") >= 0) {
                strAttributeValue5 = strAttributeValue5.replace(str, "");
            } else {
                str = "mm";
                if (strAttributeValue5.indexOf("mm") >= 0) {
                    strAttributeValue5 = strAttributeValue5.replace(str, "");
                } else {
                    str = "cm";
                    if (strAttributeValue5.indexOf("cm") >= 0) {
                        strAttributeValue5 = strAttributeValue5.replace(str, "");
                    }
                }
            }
            iRound = Math.round(Float.parseFloat(strAttributeValue5) * x1.a.f18670f);
        } else {
            iRound = 1;
        }
        if (element.element("stroke") != null && element.element("stroke").attributeValue("dashstyle") != null) {
            z10 = true;
        }
        r1.c cVar = new r1.c();
        cVar.f15682b = bVar;
        cVar.f15680a = iRound;
        cVar.f15683c = z10;
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ae  */
    private void processListLevel(s1.b bVar, Element element) {
        Element element2;
        Element element3 = element.element("start");
        if (element3 != null) {
            bVar.f15953a = NumberFormatUtil.toInt(element3.attributeValue("val"));
        }
        Element element4 = element.element("lvlJc");
        if (element4 != null) {
            String strAttributeValue = element4.attributeValue("val");
            if ("left".equals(strAttributeValue) || "center".equals(strAttributeValue) || "right".equals(strAttributeValue)) {
                bVar.getClass();
            }
        }
        Element element5 = element.element("suff");
        if (element5 != null) {
            String strAttributeValue2 = element5.attributeValue("val");
            if ("space".equals(strAttributeValue2)) {
                bVar.d = (byte) 1;
            } else if ("nothing".equals(strAttributeValue2)) {
                bVar.d = (byte) 2;
            }
        }
        Element element6 = element.element("numFmt");
        if (element6 != null) {
            bVar.f15954b = convertedNumberFormat(element6.attributeValue("val"));
        }
        Element element7 = element.element("lvlText");
        if (element7 != null) {
            StringBuilder sb2 = new StringBuilder();
            String strAttributeValue3 = element7.attributeValue("val");
            int i10 = 0;
            while (i10 < strAttributeValue3.length()) {
                char cCharAt = strAttributeValue3.charAt(i10);
                if (cCharAt == '%') {
                    int i11 = i10 + 1;
                    sb2.append((char) (NumberFormatUtil.toInt(strAttributeValue3.substring(i11, i10 + 2)) - 1));
                    i10 = i11;
                } else {
                    if (cCharAt == 61548) {
                        cCharAt = 9679;
                    } else if (cCharAt == 61550) {
                        cCharAt = 9632;
                    } else if (cCharAt == 61557) {
                        cCharAt = 9670;
                    } else if (cCharAt == 61692) {
                        cCharAt = 8730;
                    } else if (cCharAt == 61656) {
                        cCharAt = 9733;
                    } else if (cCharAt == 61618) {
                        cCharAt = 9734;
                    } else if (cCharAt >= 61440) {
                        cCharAt = 9679;
                    }
                    sb2.append(cCharAt);
                }
                i10++;
            }
            char[] cArr = new char[sb2.length()];
            sb2.getChars(0, sb2.length(), cArr, 0);
            bVar.f15955c = cArr;
        }
        Element element8 = element.element("pPr");
        if (element8 == null || (element2 = element8.element("ind")) == null) {
            return;
        }
        String strAttributeValue4 = element2.attributeValue("hanging");
        if (strAttributeValue4 != null) {
            bVar.f15957f = -NumberFormatUtil.toInt(strAttributeValue4);
        }
        String strAttributeValue5 = element2.attributeValue("left");
        if (strAttributeValue5 != null) {
            bVar.f15956e = NumberFormatUtil.toInt(strAttributeValue5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0247  */
    /* JADX WARN: Code duplicated, block: B:125:0x024d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0268  */
    /* JADX WARN: Code duplicated, block: B:136:0x0284  */
    /* JADX WARN: Code duplicated, block: B:138:0x028c  */
    /* JADX WARN: Code duplicated, block: B:144:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:156:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:158:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:162:0x02f4 A[PHI: r2 r9
  0x02f4: PHI (r2v41 int) = (r2v40 int), (r2v48 int) binds: [B:161:0x02f2, B:154:0x02d5] A[DONT_GENERATE, DONT_INLINE]
  0x02f4: PHI (r9v17 int) = (r9v16 int), (r9v19 int) binds: [B:161:0x02f2, B:154:0x02d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x010b A[PHI: r3
  0x010b: PHI (r3v56 java.lang.String) = (r3v29 java.lang.String), (r3v59 java.lang.String) binds: [B:58:0x0109, B:42:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0157, code lost:
    
        if (r2 != 0.0f) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void processParaAttribute(androidx.appcompat.widget.wps.fc.dom4j.Element r19, i2.e r20, int r21) {
        /*
            Method dump skipped, instruction units count: 1054
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.wps.fc.doc.DOCXReader.processParaAttribute(androidx.appcompat.widget.wps.fc.dom4j.Element, i2.e, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processParagraph(Element element, int i10) {
        e eVar;
        i iVar = new i();
        long j10 = this.offset;
        iVar.f12264a = j10;
        processParaAttribute(element.element("pPr"), iVar.f12266c, i10);
        processRun(element, iVar, true);
        long j11 = this.offset;
        iVar.f12265b = j11;
        if (j11 <= j10 || (eVar = this.wpdoc) == null) {
            return;
        }
        eVar.c(iVar, j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processParagraphs(List<Element> list) {
        Iterator<Element> it = list.iterator();
        while (it.hasNext()) {
            Element next = it.next();
            if ("sdt".equals(next.getName()) && (next = next.element("sdtContent")) != null) {
                processParagraphs(next.elements());
            }
            if ("p".equals(next.getName())) {
                processParagraph(next, 0);
            } else if ("tbl".equals(next.getName())) {
                processTable(next);
            }
        }
    }

    private void processParagraphs_Table(List<Element> list, int i10) {
        Iterator<Element> it = list.iterator();
        while (it.hasNext()) {
            Element next = it.next();
            if ("sdt".equals(next.getName()) && (next = next.element("sdtContent")) != null) {
                processParagraphs_Table(next.elements(), i10);
            }
            if ("p".equals(next.getName())) {
                processParagraph(next, i10);
            } else if ("tbl".equals(next.getName())) {
                processEmbeddedTable(next, i10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processPicture(Element element, i iVar) {
        String strAttributeValue;
        o oVar;
        PackagePart packagePart;
        if (element != null) {
            Element element2 = element.element("imagedata");
            if (element2 == null && (element2 = element.element("rect")) != null) {
                element2 = element2.element("fill");
                element = element2;
            }
            if (element2 == null || (strAttributeValue = element2.attributeValue(FacebookMediationAdapter.KEY_ID)) == null) {
                return;
            }
            PackagePart part = (!this.isProcessHF || (packagePart = this.hfPart) == null) ? this.zipPackage.getPart(this.packagePart.getRelationship(strAttributeValue).getTargetURI()) : this.zipPackage.getPart(packagePart.getRelationship(strAttributeValue).getTargetURI());
            String strAttributeValue2 = element.attributeValue("style");
            if (part == null || strAttributeValue2 == null) {
                return;
            }
            String strAttributeValue3 = element.attributeValue(FacebookMediationAdapter.KEY_ID);
            if (strAttributeValue3 != null && strAttributeValue3.indexOf("PictureWatermark") > 0) {
                this.isProcessWatermark = true;
            }
            try {
                int iC = this.control.c().g().c(part);
                short shapeWrapType = getShapeWrapType(element);
                if (this.isProcessWatermark) {
                    t tVar = new t();
                    String strAttributeValue4 = element2.attributeValue("blacklevel");
                    if (strAttributeValue4 != null) {
                        tVar.I = Float.parseFloat(strAttributeValue4) / 100000.0f;
                    }
                    String strAttributeValue5 = element2.attributeValue("gain");
                    if (strAttributeValue5 != null) {
                        Float.parseFloat(strAttributeValue5);
                    }
                    tVar.C = (byte) 1;
                    tVar.H = iC;
                    oVar = tVar;
                } else {
                    b bVarB = a.B(element2);
                    w1.i iVar2 = new w1.i();
                    iVar2.f17419k = iC;
                    iVar2.f17420l = bVarB;
                    s sVar = new s();
                    sVar.s(iVar2);
                    oVar = sVar;
                }
                oVar.f17448y = shapeWrapType;
                w1.b bVar = oVar;
                Rectangle rectangleProcessAutoShapeStyle = processAutoShapeStyle(element, bVar, null, 1000.0f, 1000.0f);
                if (!this.isProcessWatermark) {
                    w1.i iVar3 = ((s) bVar).C;
                    iVar3.d = rectangleProcessAutoShapeStyle;
                    iVar3.f17400c = processBackgroundAndFill(element);
                    iVar3.f17405i = processLine(element);
                }
                addShape(bVar, iVar);
                this.isProcessWatermark = false;
            } catch (Exception e4) {
                this.control.c().c().a(false, e4);
            }
        }
    }

    private void processPictureAndDiagram(Element element, i iVar) {
        Element element2;
        boolean z10;
        Element element3;
        Element element4;
        Element element5;
        String strAttributeValue;
        String strAttributeValue2;
        String strAttributeValue3;
        PackagePart packagePart;
        Element element6;
        Element element7 = element.element("inline");
        if (element7 == null) {
            element2 = element.element("anchor");
            z10 = false;
        } else {
            element2 = element7;
            z10 = true;
        }
        if (element2 == null || (element3 = element2.element("graphic")) == null || (element4 = element3.element("graphicData")) == null) {
            return;
        }
        Element element8 = element4.element("pic");
        if (element8 != null) {
            Element element9 = element8.element("spPr");
            if (element9 != null) {
                if (element9.element("blipFill") == null || (element6 = element9.element("blipFill").element("blip")) == null || element6.attributeValue("embed") == null) {
                    packagePart = null;
                } else if (!this.isProcessHF || (packagePart = this.hfPart) == null) {
                    packagePart = this.packagePart;
                }
                w1.i iVarAddPicture = addPicture(element8, ReaderKit.instance().getShapeAnchor(element9.element("xfrm"), 1.0f, 1.0f));
                if (iVarAddPicture != null) {
                    androidx.appcompat.widget.wps.system.g gVar = this.control;
                    ZipPackage zipPackage = this.zipPackage;
                    Map<String, Integer> map = this.themeColor;
                    iVarAddPicture.f17400c = m.n0(gVar, zipPackage, packagePart, element9, map);
                    iVarAddPicture.f17405i = rb.a.t(gVar, zipPackage, packagePart, element9.element("ln"), map);
                    s sVar = new s();
                    sVar.s(iVarAddPicture);
                    sVar.d = iVarAddPicture.d;
                    if (z10) {
                        sVar.f17448y = (short) 2;
                    } else {
                        processWrapAndPosition_Drawing(sVar, element2, iVarAddPicture.d);
                    }
                    addShape(sVar, iVar);
                    return;
                }
                return;
            }
            return;
        }
        if (element4.element("chart") == null) {
            if (element4.element("relIds") == null || (element5 = element4.element("relIds")) == null || (strAttributeValue = element5.attributeValue("dm")) == null) {
                return;
            }
            try {
                PackageRelationship relationshipByID = this.packagePart.getRelationshipsByType(PackageRelationshipTypes.DIAGRAM_DATA).getRelationshipByID(strAttributeValue);
                if (relationshipByID != null) {
                    Rectangle rectangle = new Rectangle();
                    Element element10 = element2.element("extent");
                    if (element10 != null) {
                        if (element10.attribute("cx") != null && (strAttributeValue3 = element10.attributeValue("cx")) != null && strAttributeValue3.length() > 0) {
                            float f10 = NumberFormatUtil.toInt(strAttributeValue3);
                            boolean z11 = x1.a.f18666a;
                            rectangle.width = (int) ((f10 * 96.0f) / 914400.0f);
                        }
                        if (element10.attribute("cy") != null && (strAttributeValue2 = element10.attributeValue("cy")) != null && strAttributeValue2.length() > 0) {
                            float f11 = NumberFormatUtil.toInt(strAttributeValue2);
                            boolean z12 = x1.a.f18666a;
                            rectangle.height = (int) ((f11 * 96.0f) / 914400.0f);
                        }
                    }
                    processSmart(this.control, this.zipPackage, this.zipPackage.getPart(relationshipByID.getTargetURI()), iVar, element2, rectangle, z10);
                    return;
                }
                return;
            } catch (Exception unused) {
                return;
            }
        }
        Element element11 = element4.element("chart");
        if (element11 == null || element11.attribute(FacebookMediationAdapter.KEY_ID) == null) {
            return;
        }
        PackageRelationship relationship = this.packagePart.getRelationship(element11.attributeValue(FacebookMediationAdapter.KEY_ID));
        if (relationship != null) {
            try {
                c3.a aVar = ChartReader.instance().read(this.control, this.zipPackage, this.zipPackage.getPart(relationship.getTargetURI()), this.themeColor, (byte) 0);
                if (aVar != null) {
                    Rectangle rectangle2 = new Rectangle();
                    Element element12 = element2.element("simplePos");
                    if (element12 != null) {
                        String strAttributeValue4 = element12.attributeValue("x");
                        if (strAttributeValue4 != null) {
                            float f12 = NumberFormatUtil.toInt(strAttributeValue4);
                            boolean z13 = x1.a.f18666a;
                            rectangle2.x = (int) ((f12 * 96.0f) / 914400.0f);
                        }
                        String strAttributeValue5 = element12.attributeValue("y");
                        if (strAttributeValue5 != null) {
                            float f13 = NumberFormatUtil.toInt(strAttributeValue5);
                            boolean z14 = x1.a.f18666a;
                            rectangle2.f2535y = (int) ((f13 * 96.0f) / 914400.0f);
                        }
                    }
                    Element element13 = element2.element("extent");
                    if (element13 != null) {
                        String strAttributeValue6 = element13.attributeValue("cx");
                        if (strAttributeValue6 != null) {
                            float f14 = NumberFormatUtil.toInt(strAttributeValue6);
                            boolean z15 = x1.a.f18666a;
                            rectangle2.width = (int) ((f14 * 96.0f) / 914400.0f);
                        }
                        String strAttributeValue7 = element13.attributeValue("cy");
                        if (strAttributeValue7 != null) {
                            float f15 = NumberFormatUtil.toInt(strAttributeValue7);
                            boolean z16 = x1.a.f18666a;
                            rectangle2.height = (int) ((f15 * 96.0f) / 914400.0f);
                        }
                    }
                    q qVar = new q();
                    qVar.C = aVar;
                    qVar.d = rectangle2;
                    if (z10) {
                        qVar.f17448y = (short) 2;
                    } else {
                        processWrapAndPosition_Drawing(qVar, element2, rectangle2);
                    }
                    addShape(qVar, iVar);
                }
            } catch (Exception unused2) {
            }
        }
    }

    private PointF[] processPoints(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            String[] strArrSplit = str.split(",");
            int length = strArrSplit.length;
            for (int i10 = 0; i10 < length - 1; i10 += 2) {
                arrayList.add(new PointF(getValue(strArrSplit[i10]), getValue(strArrSplit[i10 + 1])));
            }
        }
        return (PointF[]) arrayList.toArray(new PointF[arrayList.size()]);
    }

    private float processPolygonZoom(Element element, w1.b bVar, f fVar, float f10, float f11) {
        String strAttributeValue;
        String strAttributeValue2;
        String str;
        int iIndexOf;
        int iIndexOf2;
        float f12;
        String str2;
        String str3;
        int iIndexOf3;
        int iIndexOf4;
        float f13;
        String str4;
        String str5;
        float f14;
        if (element == null || bVar == null || element.attribute("style") == null || element.attribute("style") == null || (strAttributeValue = element.attributeValue("style")) == null) {
            return 1.0f;
        }
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        for (String str6 : strAttributeValue.split(";")) {
            String[] strArrSplit = str6.split(":");
            if (strArrSplit != null && (str = strArrSplit[0]) != null && strArrSplit[1] != null) {
                if ("left".equalsIgnoreCase(str)) {
                    iIndexOf3 = strArrSplit[1].indexOf("pt");
                    if (iIndexOf3 > 0) {
                        str5 = strArrSplit[1];
                        f13 = Float.parseFloat(str5.substring(0, iIndexOf3));
                    } else {
                        iIndexOf4 = strArrSplit[1].indexOf("in");
                        if (iIndexOf4 > 0) {
                            str4 = strArrSplit[1];
                            float f19 = Float.parseFloat(str4.substring(0, iIndexOf4));
                            boolean z10 = x1.a.f18666a;
                            f13 = f19 * 72.0f;
                        } else {
                            float f20 = Float.parseFloat(strArrSplit[1]) * f10;
                            boolean z11 = x1.a.f18666a;
                            f13 = (f20 * 72.0f) / 914400.0f;
                        }
                    }
                    f15 = f13 + f15;
                } else if ("top".equalsIgnoreCase(strArrSplit[0])) {
                    iIndexOf = strArrSplit[1].indexOf("pt");
                    if (iIndexOf > 0) {
                        str3 = strArrSplit[1];
                        f14 = Float.parseFloat(str3.substring(0, iIndexOf));
                        f16 = f14 + f16;
                    } else {
                        iIndexOf2 = strArrSplit[1].indexOf("in");
                        if (iIndexOf2 > 0) {
                            str2 = strArrSplit[1];
                            float f21 = Float.parseFloat(str2.substring(0, iIndexOf2));
                            boolean z12 = x1.a.f18666a;
                            f14 = f21 * 72.0f;
                            f16 = f14 + f16;
                        } else {
                            f12 = Float.parseFloat(strArrSplit[1]) * f11;
                            boolean z13 = x1.a.f18666a;
                            f14 = (f12 * 72.0f) / 914400.0f;
                            f16 = f14 + f16;
                        }
                    }
                } else if ("margin-left".equalsIgnoreCase(strArrSplit[0])) {
                    iIndexOf3 = strArrSplit[1].indexOf("pt");
                    if (iIndexOf3 > 0) {
                        str5 = strArrSplit[1];
                        f13 = Float.parseFloat(str5.substring(0, iIndexOf3));
                    } else {
                        iIndexOf4 = strArrSplit[1].indexOf("in");
                        if (iIndexOf4 > 0) {
                            str4 = strArrSplit[1];
                            float f110 = Float.parseFloat(str4.substring(0, iIndexOf4));
                            boolean z14 = x1.a.f18666a;
                            f13 = f110 * 72.0f;
                        } else {
                            float f22 = Float.parseFloat(strArrSplit[1]);
                            boolean z15 = x1.a.f18666a;
                            f13 = (f22 * 72.0f) / 914400.0f;
                        }
                    }
                    f15 = f13 + f15;
                } else if ("margin-top".equalsIgnoreCase(strArrSplit[0])) {
                    iIndexOf = strArrSplit[1].indexOf("pt");
                    if (iIndexOf > 0) {
                        str3 = strArrSplit[1];
                        f14 = Float.parseFloat(str3.substring(0, iIndexOf));
                        f16 = f14 + f16;
                    } else {
                        iIndexOf2 = strArrSplit[1].indexOf("in");
                        if (iIndexOf2 > 0) {
                            str2 = strArrSplit[1];
                            float f23 = Float.parseFloat(str2.substring(0, iIndexOf2));
                            boolean z16 = x1.a.f18666a;
                            f14 = f23 * 72.0f;
                            f16 = f14 + f16;
                        } else {
                            f12 = Float.parseFloat(strArrSplit[1]);
                            boolean z17 = x1.a.f18666a;
                            f14 = (f12 * 72.0f) / 914400.0f;
                            f16 = f14 + f16;
                        }
                    }
                } else if ("width".equalsIgnoreCase(strArrSplit[0])) {
                    int iIndexOf5 = strArrSplit[1].indexOf("pt");
                    if (iIndexOf5 > 0) {
                        f17 = Float.parseFloat(strArrSplit[1].substring(0, iIndexOf5));
                    } else {
                        int iIndexOf6 = strArrSplit[1].indexOf("in");
                        if (iIndexOf6 > 0) {
                            float f24 = Float.parseFloat(strArrSplit[1].substring(0, iIndexOf6));
                            boolean z18 = x1.a.f18666a;
                            f17 = f24 * 72.0f;
                        } else {
                            float f25 = Float.parseFloat(strArrSplit[1]) * f10;
                            boolean z19 = x1.a.f18666a;
                            f17 = (f25 * 72.0f) / 914400.0f;
                        }
                    }
                } else if ("height".equalsIgnoreCase(strArrSplit[0])) {
                    int iIndexOf7 = strArrSplit[1].indexOf("pt");
                    if (iIndexOf7 > 0) {
                        f18 = Float.parseFloat(strArrSplit[1].substring(0, iIndexOf7));
                    } else {
                        int iIndexOf8 = strArrSplit[1].indexOf("in");
                        if (iIndexOf8 > 0) {
                            float f26 = Float.parseFloat(strArrSplit[1].substring(0, iIndexOf8));
                            boolean z20 = x1.a.f18666a;
                            f18 = f26 * 72.0f;
                        } else {
                            float f27 = Float.parseFloat(strArrSplit[1]) * f11;
                            boolean z21 = x1.a.f18666a;
                            f18 = (f27 * 72.0f) / 914400.0f;
                        }
                    }
                }
            }
        }
        Rectangle rectangle = new Rectangle();
        float f28 = x1.a.f18670f;
        rectangle.x = (int) (f15 * f28);
        rectangle.f2535y = (int) (f16 * f28);
        rectangle.width = (int) (f17 * f28);
        rectangle.height = (int) (f18 * f28);
        if (bVar.getType() != 7 && ((p) bVar).B == null) {
            processGrpSpRect(fVar, rectangle);
        }
        if (!(bVar instanceof p) || ((p) bVar).f17411k != 233 || (strAttributeValue2 = element.attributeValue("coordsize")) == null || strAttributeValue2.length() <= 0) {
            return 1.0f;
        }
        String[] strArrSplit2 = strAttributeValue2.split(",");
        return Math.min(NumberFormatUtil.toInt(strArrSplit2[0]) / rectangle.width, NumberFormatUtil.toInt(strArrSplit2[1]) / rectangle.height);
    }

    private void processRelativeShapeSize() {
        int iB = ((i2.b) this.secElem.f12266c).b((short) 8192, true);
        if (iB == Integer.MIN_VALUE) {
            iB = 1000;
        }
        int iB2 = ((i2.b) this.secElem.f12266c).b((short) 8193, true);
        if (iB2 == Integer.MIN_VALUE) {
            iB2 = 1200;
        }
        for (g gVar : this.relativeType) {
            int[] iArr = this.relativeValue.get(gVar);
            Rectangle bounds = gVar.getBounds();
            int i10 = iArr[0];
            if (i10 > 0) {
                bounds.width = (int) (((iB * x1.a.f18672h) * i10) / 1000.0f);
            }
            int i11 = iArr[2];
            if (i11 > 0) {
                bounds.height = (int) (((iB2 * x1.a.f18672h) * i11) / 1000.0f);
            }
        }
    }

    private void processRow(Element element, d dVar, boolean z10, String str) {
        l3.c cVar = new l3.c();
        cVar.f12264a = this.offset;
        Element element2 = element.element("trPr");
        if (element2 != null) {
            processRowAttribute(element2, cVar.f12266c);
        }
        Iterator it = element.elements("tc").iterator();
        int iProcessCell = 0;
        while (it.hasNext()) {
            iProcessCell += processCell((Element) it.next(), cVar, iProcessCell, z10, str);
        }
        cVar.f12265b = this.offset;
        dVar.f13712e.a(cVar);
    }

    private void processRowAttribute(Element element, i2.e eVar) {
        Element element2 = element.element("trHeight");
        if (element2 != null) {
            ((i2.b) eVar).e((short) 12296, NumberFormatUtil.toInt(element2.attributeValue("val")));
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x023a  */
    /* JADX WARN: Code duplicated, block: B:122:0x0242  */
    /* JADX WARN: Code duplicated, block: B:123:0x0252  */
    /* JADX WARN: Code duplicated, block: B:125:0x0258  */
    /* JADX WARN: Code duplicated, block: B:128:0x0271  */
    /* JADX WARN: Code duplicated, block: B:131:0x027b A[LOOP:2: B:129:0x0275->B:131:0x027b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x028f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0297  */
    /* JADX WARN: Code duplicated, block: B:135:0x029b  */
    /* JADX WARN: Code duplicated, block: B:137:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:140:0x02ad A[LOOP:3: B:138:0x02a7->B:140:0x02ad, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:141:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:143:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:146:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:153:0x02e9 A[PHI: r2
  0x02e9: PHI (r2v10 androidx.appcompat.widget.wps.fc.dom4j.Element) = 
  (r2v9 androidx.appcompat.widget.wps.fc.dom4j.Element)
  (r2v9 androidx.appcompat.widget.wps.fc.dom4j.Element)
  (r2v38 androidx.appcompat.widget.wps.fc.dom4j.Element)
 binds: [B:147:0x02d7, B:149:0x02df, B:151:0x02e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:155:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:157:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:158:0x0313 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:159:0x0315  */
    /* JADX WARN: Code duplicated, block: B:161:0x0323  */
    /* JADX WARN: Code duplicated, block: B:162:0x0329  */
    /* JADX WARN: Code duplicated, block: B:163:0x032e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0336  */
    /* JADX WARN: Code duplicated, block: B:168:0x0341  */
    /* JADX WARN: Code duplicated, block: B:171:0x034a  */
    /* JADX WARN: Code duplicated, block: B:177:0x0368  */
    /* JADX WARN: Code duplicated, block: B:179:0x0372  */
    /* JADX WARN: Code duplicated, block: B:182:0x0382  */
    /* JADX WARN: Code duplicated, block: B:184:0x038b  */
    /* JADX WARN: Code duplicated, block: B:186:0x039c  */
    /* JADX WARN: Code duplicated, block: B:187:0x039e A[PHI: r0 r2 r3
  0x039e: PHI (r0v33 java.lang.String) = (r0v32 java.lang.String), (r0v38 java.lang.String) binds: [B:186:0x039c, B:180:0x037f] A[DONT_GENERATE, DONT_INLINE]
  0x039e: PHI (r2v22 int) = (r2v21 int), (r2v34 int) binds: [B:186:0x039c, B:180:0x037f] A[DONT_GENERATE, DONT_INLINE]
  0x039e: PHI (r3v7 int) = (r3v6 int), (r3v10 int) binds: [B:186:0x039c, B:180:0x037f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:188:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:190:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:194:0x03df  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bc  */
    /* JADX WARN: Instruction removed from duplicated block: B:157:0x02ff, please report this as an issue */
    private boolean processRun(Element element, i iVar, byte b10, boolean z10) {
        Element element2;
        Iterator it;
        String str;
        String str2;
        String str3;
        Element element3;
        Element element4;
        Element element5;
        Element element6;
        Element element7;
        Element element8;
        Element element9;
        String strValueOf;
        int length;
        h hVar;
        Element element10;
        h hVarProcessHyperlinkRun;
        String strSubstring;
        int iLastIndexOf;
        int iIndexOf;
        int i10;
        int iB;
        Element element11;
        Iterator itElementIterator;
        Iterator itElementIterator2;
        Element element12;
        Element element13;
        int i11;
        int i12;
        int i13;
        boolean zProcessRun;
        Element element14;
        Element element15;
        String strAttributeValue;
        boolean z11;
        byte b11;
        androidx.appcompat.widget.wps.system.g gVar;
        byte b12 = b10;
        Iterator it2 = element.elements().iterator();
        String str4 = "";
        boolean z12 = false;
        h hVar2 = null;
        boolean z13 = false;
        boolean z14 = false;
        String string = "";
        String string2 = string;
        while (true) {
            boolean zProcessRun2 = z13;
            boolean z15 = z14;
            boolean z16 = false;
            while (true) {
                if (!it2.hasNext()) {
                    if (zProcessRun2) {
                        if (z10 && hVar2 != null && !z15) {
                            hVar2.a(hVar2.getText() + "\n");
                            this.offset = this.offset + 1;
                        }
                        return zProcessRun2;
                    }
                    h hVar3 = new h("\n");
                    Element element16 = element.element("pPr");
                    if (element16 != null) {
                        element16 = element16.element("rPr");
                    }
                    if (element16 != null) {
                        processRunAttribute(element16, hVar3.f12266c);
                    }
                    long j10 = this.offset;
                    hVar3.f12264a = j10;
                    long j11 = j10 + 1;
                    this.offset = j11;
                    hVar3.f12265b = j11;
                    iVar.a(hVar3);
                    return zProcessRun2;
                }
                element2 = (Element) it2.next();
                String name = element2.getName();
                if ("smartTag".equals(name)) {
                    zProcessRun2 = processRun(element2, iVar, z12);
                } else {
                    if ("hyperlink".equals(name)) {
                        hVarProcessHyperlinkRun = processHyperlinkRun(element2, iVar);
                        if (hVarProcessHyperlinkRun != null) {
                            it = it2;
                            str = str4;
                            hVar2 = hVarProcessHyperlinkRun;
                            zProcessRun2 = true;
                        } else {
                            hVar2 = hVarProcessHyperlinkRun;
                            it = it2;
                            str = str4;
                            zProcessRun2 = false;
                        }
                        z12 = false;
                        b12 = b10;
                    } else if ("bookmarkStart".equals(name)) {
                        String strAttributeValue2 = element2.attributeValue("name");
                        if (strAttributeValue2 != null && (gVar = this.control) != null && gVar.c() != null) {
                            androidx.appcompat.widget.wps.system.r rVarC = this.control.c();
                            if (rVarC.f2868h == null) {
                                rVarC.f2868h = new q1.b(0);
                            }
                            rVarC.f2868h.f15381b.put(strAttributeValue2, new q1.a(strAttributeValue2, this.offset));
                        }
                    } else {
                        it = it2;
                        if ("fldSimple".equals(name)) {
                            String strAttributeValue3 = element2.attributeValue("instr");
                            if (strAttributeValue3 == null) {
                                z11 = false;
                                b11 = -1;
                            } else if (strAttributeValue3.contains("NUMPAGES")) {
                                z11 = false;
                                b11 = 2;
                            } else if (strAttributeValue3.contains("PAGE")) {
                                z11 = false;
                                b11 = 1;
                            } else {
                                z11 = false;
                                b11 = -1;
                            }
                            zProcessRun2 = processRun(element2, iVar, b11, z11);
                            str = str4;
                        } else if ("sdt".equals(name)) {
                            Element element17 = element2.element("sdtContent");
                            if (element17 != null) {
                                Element element18 = element2.element("sdtPr");
                                if (element18 != null && (element14 = element18.element("docPartObj")) != null && (element15 = element14.element("docPartGallery")) != null && (strAttributeValue = element15.attributeValue("val")) != null) {
                                    if (this.isProcessHF && strAttributeValue.contains("Margins")) {
                                        return false;
                                    }
                                    if (strAttributeValue.contains("Watermarks")) {
                                        this.isProcessWatermark = true;
                                    }
                                }
                                zProcessRun = processRun(element17, iVar, false);
                                hVar2 = null;
                                zProcessRun2 = zProcessRun;
                            }
                            str = str4;
                            z12 = false;
                            b12 = b10;
                        } else if ("ins".equals(name)) {
                            zProcessRun = processRun(element2, iVar, false);
                            zProcessRun2 = zProcessRun;
                            str = str4;
                            z12 = false;
                            b12 = b10;
                        } else {
                            if (ADRequestList.ORDER_R.equals(name)) {
                                Element element19 = element2.element("fldChar");
                                str = str4;
                                if (element19 != null) {
                                    String strAttributeValue4 = element19.attributeValue("fldCharType");
                                    if ("begin".equals(strAttributeValue4)) {
                                        z12 = false;
                                        z16 = true;
                                    } else if (!"separate".equals(strAttributeValue4)) {
                                        if ("end".equals(strAttributeValue4)) {
                                            break;
                                        }
                                        if (z16) {
                                            element12 = element2.element("instrText");
                                            if (element12 != null) {
                                                StringBuilder sbH = a.a.h(string);
                                                sbH.append(element12.getText());
                                                string = sbH.toString();
                                            } else {
                                                element13 = element2.element("t");
                                                if (element13 != null) {
                                                    StringBuilder sbH2 = a.a.h(string2);
                                                    sbH2.append(element13.getText());
                                                    string2 = sbH2.toString();
                                                }
                                            }
                                        }
                                        str2 = string;
                                        str3 = string2;
                                        element3 = element2.element("object");
                                        if (element3 != null) {
                                            itElementIterator2 = element3.elementIterator();
                                            while (itElementIterator2.hasNext()) {
                                                processAutoShapeForPict((Element) itElementIterator2.next(), iVar, null, 1.0f, 1.0f);
                                            }
                                        } else {
                                            element4 = element2.element("drawing");
                                            if (element4 != null) {
                                                processPictureAndDiagram(element4, iVar);
                                            } else {
                                                element5 = element2.element("pict");
                                                if (element5 != null) {
                                                    itElementIterator = element5.elementIterator();
                                                    while (itElementIterator.hasNext()) {
                                                        processAutoShapeForPict((Element) itElementIterator.next(), iVar, null, 1.0f, 1.0f);
                                                    }
                                                } else {
                                                    element6 = element2.element("AlternateContent");
                                                    if (element6 != null) {
                                                        processAlternateContent(element6, iVar);
                                                    } else {
                                                        element7 = element2.element("ruby");
                                                        if (element7 != null || (element11 = element7.element("rubyBase")) == null || (element2 = element11.element(ADRequestList.ORDER_R)) != null) {
                                                            element8 = element2.element("br");
                                                            element9 = element2.element("t");
                                                            if (element9 != null) {
                                                                strValueOf = element9.getText();
                                                                if (element8 != null) {
                                                                    strValueOf = String.valueOf((char) 11) + strValueOf;
                                                                }
                                                            } else if (element8 == null) {
                                                                strValueOf = str;
                                                            } else if ("page".equals(element8.attributeValue("type"))) {
                                                                strValueOf = String.valueOf('\f');
                                                                z15 = true;
                                                            } else {
                                                                strValueOf = String.valueOf((char) 11);
                                                            }
                                                            length = strValueOf.length();
                                                            if (length > 0) {
                                                                hVar = new h(strValueOf);
                                                                element10 = element2.element("rPr");
                                                                if (element10 != null) {
                                                                    processRunAttribute(element10, hVar.f12266c);
                                                                }
                                                                if (this.isProcessHF && this.hfPart != null && b12 > 0) {
                                                                    ((i2.b) hVar.f12266c).e((short) 15, b12);
                                                                }
                                                                long j12 = this.offset;
                                                                hVar.f12264a = j12;
                                                                long j13 = j12 + ((long) length);
                                                                this.offset = j13;
                                                                hVar.f12265b = j13;
                                                                iVar.a(hVar);
                                                                if (str2 != null) {
                                                                    if (str2.indexOf("mailto") >= 0) {
                                                                        strSubstring = str2.substring(str2.indexOf("mailto"));
                                                                        iIndexOf = strSubstring.indexOf("\"");
                                                                        i10 = 0;
                                                                        if (iIndexOf > 0) {
                                                                            strSubstring = strSubstring.substring(i10, iIndexOf);
                                                                        }
                                                                    } else if (str2.indexOf("HYPERLINK") >= 0) {
                                                                        String strSubstring2 = str2.substring(str2.indexOf("\"") + 1);
                                                                        iLastIndexOf = strSubstring2.lastIndexOf("\"");
                                                                        strSubstring = strSubstring2;
                                                                        if (iLastIndexOf > 0) {
                                                                            iIndexOf = iLastIndexOf;
                                                                            i10 = 0;
                                                                            strSubstring = strSubstring.substring(i10, iIndexOf);
                                                                        }
                                                                    } else {
                                                                        strSubstring = null;
                                                                    }
                                                                    if (strSubstring != null && (iB = this.control.c().d().b(1, strSubstring)) >= 0) {
                                                                        ((i2.b) hVar.f12266c).e((short) 3, -16776961);
                                                                        ((i2.b) hVar.f12266c).e((short) 8, 1);
                                                                        ((i2.b) hVar.f12266c).e((short) 9, -16776961);
                                                                        ((i2.b) hVar.f12266c).e((short) 12, iB);
                                                                    }
                                                                    string = str;
                                                                    string2 = string;
                                                                } else {
                                                                    string = str2;
                                                                    string2 = str3;
                                                                }
                                                                hVarProcessHyperlinkRun = hVar;
                                                                hVar2 = hVarProcessHyperlinkRun;
                                                                zProcessRun2 = true;
                                                            }
                                                        }
                                                        string = str2;
                                                        string2 = str3;
                                                    }
                                                }
                                            }
                                        }
                                        string = str2;
                                        string2 = str3;
                                    }
                                } else {
                                    if (z16) {
                                        element12 = element2.element("instrText");
                                        if (element12 != null) {
                                            StringBuilder sbH3 = a.a.h(string);
                                            sbH3.append(element12.getText());
                                            string = sbH3.toString();
                                        } else {
                                            element13 = element2.element("t");
                                            if (element13 != null) {
                                                StringBuilder sbH4 = a.a.h(string2);
                                                sbH4.append(element13.getText());
                                                string2 = sbH4.toString();
                                            }
                                        }
                                    }
                                    str2 = string;
                                    str3 = string2;
                                    element3 = element2.element("object");
                                    if (element3 != null) {
                                        itElementIterator2 = element3.elementIterator();
                                        while (itElementIterator2.hasNext()) {
                                            processAutoShapeForPict((Element) itElementIterator2.next(), iVar, null, 1.0f, 1.0f);
                                        }
                                    } else {
                                        element4 = element2.element("drawing");
                                        if (element4 != null) {
                                            processPictureAndDiagram(element4, iVar);
                                        } else {
                                            element5 = element2.element("pict");
                                            if (element5 != null) {
                                                itElementIterator = element5.elementIterator();
                                                while (itElementIterator.hasNext()) {
                                                    processAutoShapeForPict((Element) itElementIterator.next(), iVar, null, 1.0f, 1.0f);
                                                }
                                            } else {
                                                element6 = element2.element("AlternateContent");
                                                if (element6 != null) {
                                                    processAlternateContent(element6, iVar);
                                                } else {
                                                    element7 = element2.element("ruby");
                                                    if (element7 != null) {
                                                        element8 = element2.element("br");
                                                        element9 = element2.element("t");
                                                        if (element9 != null) {
                                                            strValueOf = element9.getText();
                                                            if (element8 != null) {
                                                                strValueOf = String.valueOf((char) 11) + strValueOf;
                                                            }
                                                        } else if (element8 == null) {
                                                            strValueOf = str;
                                                        } else if ("page".equals(element8.attributeValue("type"))) {
                                                            strValueOf = String.valueOf('\f');
                                                            z15 = true;
                                                        } else {
                                                            strValueOf = String.valueOf((char) 11);
                                                        }
                                                        length = strValueOf.length();
                                                        if (length > 0) {
                                                            hVar = new h(strValueOf);
                                                            element10 = element2.element("rPr");
                                                            if (element10 != null) {
                                                                processRunAttribute(element10, hVar.f12266c);
                                                            }
                                                            if (this.isProcessHF) {
                                                                ((i2.b) hVar.f12266c).e((short) 15, b12);
                                                            }
                                                            long j14 = this.offset;
                                                            hVar.f12264a = j14;
                                                            long j15 = j14 + ((long) length);
                                                            this.offset = j15;
                                                            hVar.f12265b = j15;
                                                            iVar.a(hVar);
                                                            if (str2 != null) {
                                                                if (str2.indexOf("mailto") >= 0) {
                                                                    strSubstring = str2.substring(str2.indexOf("mailto"));
                                                                    iIndexOf = strSubstring.indexOf("\"");
                                                                    i10 = 0;
                                                                    if (iIndexOf > 0) {
                                                                        strSubstring = strSubstring.substring(i10, iIndexOf);
                                                                    }
                                                                } else if (str2.indexOf("HYPERLINK") >= 0) {
                                                                    String strSubstring3 = str2.substring(str2.indexOf("\"") + 1);
                                                                    iLastIndexOf = strSubstring3.lastIndexOf("\"");
                                                                    strSubstring = strSubstring3;
                                                                    if (iLastIndexOf > 0) {
                                                                        iIndexOf = iLastIndexOf;
                                                                        i10 = 0;
                                                                        strSubstring = strSubstring.substring(i10, iIndexOf);
                                                                    }
                                                                } else {
                                                                    strSubstring = null;
                                                                }
                                                                if (strSubstring != null) {
                                                                    ((i2.b) hVar.f12266c).e((short) 3, -16776961);
                                                                    ((i2.b) hVar.f12266c).e((short) 8, 1);
                                                                    ((i2.b) hVar.f12266c).e((short) 9, -16776961);
                                                                    ((i2.b) hVar.f12266c).e((short) 12, iB);
                                                                }
                                                                string = str;
                                                                string2 = string;
                                                            } else {
                                                                string = str2;
                                                                string2 = str3;
                                                            }
                                                            hVarProcessHyperlinkRun = hVar;
                                                            hVar2 = hVarProcessHyperlinkRun;
                                                            zProcessRun2 = true;
                                                        }
                                                    } else {
                                                        element8 = element2.element("br");
                                                        element9 = element2.element("t");
                                                        if (element9 != null) {
                                                            strValueOf = element9.getText();
                                                            if (element8 != null) {
                                                                strValueOf = String.valueOf((char) 11) + strValueOf;
                                                            }
                                                        } else if (element8 == null) {
                                                            strValueOf = str;
                                                        } else if ("page".equals(element8.attributeValue("type"))) {
                                                            strValueOf = String.valueOf('\f');
                                                            z15 = true;
                                                        } else {
                                                            strValueOf = String.valueOf((char) 11);
                                                        }
                                                        length = strValueOf.length();
                                                        if (length > 0) {
                                                            hVar = new h(strValueOf);
                                                            element10 = element2.element("rPr");
                                                            if (element10 != null) {
                                                                processRunAttribute(element10, hVar.f12266c);
                                                            }
                                                            if (this.isProcessHF) {
                                                                ((i2.b) hVar.f12266c).e((short) 15, b12);
                                                            }
                                                            long j16 = this.offset;
                                                            hVar.f12264a = j16;
                                                            long j17 = j16 + ((long) length);
                                                            this.offset = j17;
                                                            hVar.f12265b = j17;
                                                            iVar.a(hVar);
                                                            if (str2 != null) {
                                                                if (str2.indexOf("mailto") >= 0) {
                                                                    strSubstring = str2.substring(str2.indexOf("mailto"));
                                                                    iIndexOf = strSubstring.indexOf("\"");
                                                                    i10 = 0;
                                                                    if (iIndexOf > 0) {
                                                                        strSubstring = strSubstring.substring(i10, iIndexOf);
                                                                    }
                                                                } else if (str2.indexOf("HYPERLINK") >= 0) {
                                                                    String strSubstring4 = str2.substring(str2.indexOf("\"") + 1);
                                                                    iLastIndexOf = strSubstring4.lastIndexOf("\"");
                                                                    strSubstring = strSubstring4;
                                                                    if (iLastIndexOf > 0) {
                                                                        iIndexOf = iLastIndexOf;
                                                                        i10 = 0;
                                                                        strSubstring = strSubstring.substring(i10, iIndexOf);
                                                                    }
                                                                } else {
                                                                    strSubstring = null;
                                                                }
                                                                if (strSubstring != null) {
                                                                    ((i2.b) hVar.f12266c).e((short) 3, -16776961);
                                                                    ((i2.b) hVar.f12266c).e((short) 8, 1);
                                                                    ((i2.b) hVar.f12266c).e((short) 9, -16776961);
                                                                    ((i2.b) hVar.f12266c).e((short) 12, iB);
                                                                }
                                                                string = str;
                                                                string2 = string;
                                                            } else {
                                                                string = str2;
                                                                string2 = str3;
                                                            }
                                                            hVarProcessHyperlinkRun = hVar;
                                                            hVar2 = hVarProcessHyperlinkRun;
                                                            zProcessRun2 = true;
                                                        }
                                                    }
                                                    string = str2;
                                                    string2 = str3;
                                                }
                                            }
                                        }
                                    }
                                    string = str2;
                                    string2 = str3;
                                }
                            } else {
                                str = str4;
                            }
                            z12 = false;
                            b12 = b10;
                        }
                        hVar2 = null;
                        z12 = false;
                        b12 = b10;
                    }
                    it2 = it;
                    str4 = str;
                }
                it = it2;
                str = str4;
                z12 = false;
                b12 = b10;
                it2 = it;
                str4 = str;
            }
            if (string != null) {
                if (string.indexOf(9675) > 0) {
                    string2 = string.substring(string.indexOf(",") + 1, string.length() - 1);
                    i13 = -1;
                    i12 = 0;
                } else if (string.indexOf(9633) > 0) {
                    string2 = string.substring(string.indexOf(",") + 1, string.length() - 1);
                    i13 = -1;
                    i12 = 1;
                } else if (string.indexOf(9651) > 0) {
                    string2 = string.substring(string.indexOf(",") + 1, string.length() - 1);
                    i13 = -1;
                    i12 = 2;
                } else if (string.indexOf(9671) > 0) {
                    string2 = string.substring(string.indexOf(",") + 1, string.length() - 1);
                    i13 = -1;
                    i12 = 3;
                } else {
                    if (string.contains("NUMPAGES")) {
                        i11 = 2;
                    } else {
                        i11 = string.contains("PAGE") ? 1 : -1;
                    }
                    i12 = -1;
                    i13 = i11;
                }
                if (string2.length() > 0) {
                    hVar2 = new h(string2);
                    Element element20 = element2.element("rPr");
                    if (element20 != null) {
                        processRunAttribute(element20, hVar2.f12266c);
                    }
                    long j18 = this.offset;
                    hVar2.f12264a = j18;
                    long length2 = j18 + ((long) string2.length());
                    this.offset = length2;
                    hVar2.f12265b = length2;
                    if (i12 >= 0) {
                        ((i2.b) hVar2.f12266c).e((short) 16, i12);
                    } else if (this.isProcessHF && this.hfPart != null && i13 > 0) {
                        ((i2.b) hVar2.f12266c).e((short) 15, i13);
                    }
                    iVar.a(hVar2);
                    zProcessRun2 = true;
                }
                z13 = zProcessRun2;
                string = str;
                string2 = string;
            } else {
                z13 = zProcessRun2;
            }
            z12 = false;
            z14 = z15;
            it2 = it;
            str4 = str;
        }
    }

    private boolean processRun(Element element, i iVar, boolean z10) {
        return processRun(element, iVar, (byte) -1, z10);
    }

    private void processRunAttribute(Element element, i2.e eVar) {
        String strAttributeValue;
        int iA;
        Element element2 = element.element("szCs");
        Element element3 = element.element("sz");
        if (element2 != null || element3 != null) {
            float fMax = element2 != null ? Math.max(12.0f, Float.parseFloat(element2.attributeValue("val")) / 2.0f) : 12.0f;
            if (element3 != null) {
                fMax = Math.max(fMax, Float.parseFloat(element3.attributeValue("val")) / 2.0f);
            }
            ((i2.b) eVar).e((short) 1, (int) fMax);
        }
        Element element4 = element.element("rFonts");
        if (element4 != null) {
            String strAttributeValue2 = element4.attributeValue("hAnsi");
            if (strAttributeValue2 == null) {
                strAttributeValue2 = element4.attributeValue("eastAsia");
            }
            if (strAttributeValue2 != null && (iA = h2.c.f().a(strAttributeValue2)) >= 0) {
                ((i2.b) eVar).e((short) 2, iA);
            }
        }
        Element element5 = element.element("color");
        int i10 = -16777216;
        if (element5 != null) {
            String strAttributeValue3 = element5.attributeValue("val");
            if ("auto".equals(strAttributeValue3) || "FFFFFF".equals(strAttributeValue3)) {
                ((i2.b) eVar).e((short) 3, -16777216);
            } else {
                ((i2.b) eVar).e((short) 3, Color.parseColor("#" + strAttributeValue3));
            }
        }
        if (element.element("b") != null) {
            ((i2.b) eVar).e((short) 4, 1);
        }
        if (element.element("i") != null) {
            ((i2.b) eVar).e((short) 5, 1);
        }
        Element element6 = element.element("u");
        if (element6 != null && element6.attributeValue("val") != null) {
            ((i2.b) eVar).e((short) 8, 1);
            String strAttributeValue4 = element6.attributeValue("color");
            if (strAttributeValue4 != null && strAttributeValue4.equals("auto")) {
                ((i2.b) eVar).e((short) 9, -16777216);
            } else if (strAttributeValue4 != null && strAttributeValue4.length() > 0) {
                ((i2.b) eVar).e((short) 9, Color.parseColor("#".concat(strAttributeValue4)));
            }
        }
        Element element7 = element.element("strike");
        if (element7 != null) {
            ((i2.b) eVar).e((short) 6, !"0".equals(element7.attributeValue("val")) ? 1 : 0);
        }
        Element element8 = element.element("dstrike");
        if (element8 != null) {
            ((i2.b) eVar).e((short) 7, !"0".equals(element8.attributeValue("val")) ? 1 : 0);
        }
        Element element9 = element.element("vertAlign");
        if (element9 != null) {
            ((i2.b) eVar).e((short) 10, element9.attributeValue("val").equals("superscript") ? 1 : 2);
        }
        Element element10 = element.element("rStyle");
        if (element10 != null && (strAttributeValue = element10.attributeValue("val")) != null && strAttributeValue.length() > 0) {
            ((i2.b) eVar).e((short) 4096, this.styleStrID.get(strAttributeValue).intValue());
        }
        Element element11 = element.element("highlight");
        if (element11 != null) {
            String strAttributeValue5 = element11.attributeValue("val");
            if ("yellow".equals(strAttributeValue5)) {
                i10 = -256;
            } else if ("green".equals(strAttributeValue5)) {
                i10 = -16711936;
            } else if ("cyan".equals(strAttributeValue5)) {
                i10 = -16711681;
            } else if ("magenta".equals(strAttributeValue5)) {
                i10 = -65281;
            } else if ("blue".equals(strAttributeValue5)) {
                i10 = -16776961;
            } else if ("red".equals(strAttributeValue5)) {
                i10 = -65536;
            } else if ("darkBlue".equals(strAttributeValue5)) {
                i10 = -16777077;
            } else if ("darkCyan".equals(strAttributeValue5)) {
                i10 = -16741493;
            } else if ("darkGreen".equals(strAttributeValue5)) {
                i10 = -16751616;
            } else if ("darkMagenta".equals(strAttributeValue5)) {
                i10 = -8388480;
            } else if ("darkRed".equals(strAttributeValue5)) {
                i10 = -7667712;
            } else if ("darkYellow".equals(strAttributeValue5)) {
                i10 = -8355840;
            } else if ("darkGray".equals(strAttributeValue5)) {
                i10 = -12303292;
            } else if ("lightGray".equals(strAttributeValue5)) {
                i10 = -3355444;
            } else if (!"black".equals(strAttributeValue5)) {
                i10 = -1;
            }
            ((i2.b) eVar).e((short) 11, i10);
        }
    }

    private void processSection(Element element) {
        k kVar = this.secElem;
        kVar.f12264a = 0L;
        kVar.f12265b = this.offset;
        this.wpdoc.h(kVar);
        processSectionAttribute(element.element("sectPr"));
    }

    private void processSectionAttribute(Element element) {
        String strAttributeValue;
        String strAttributeValue2;
        i2.g gVarD;
        if (element == null || this.isProcessSectionAttribute) {
            return;
        }
        i2.e eVar = this.secElem.f12266c;
        Element element2 = element.element("pgSz");
        if (element2 != null) {
            i2.b bVar = (i2.b) eVar;
            bVar.e((short) 8192, NumberFormatUtil.toInt(element2.attributeValue("w")));
            bVar.e((short) 8193, NumberFormatUtil.toInt(element2.attributeValue(ADRequestList.ORDER_H)));
        }
        Element element3 = element.element("pgMar");
        if (element3 != null) {
            i2.b bVar2 = (i2.b) eVar;
            bVar2.e((short) 8194, NumberFormatUtil.toInt(element3.attributeValue("left")));
            bVar2.e((short) 8195, NumberFormatUtil.toInt(element3.attributeValue("right")));
            bVar2.e((short) 8196, NumberFormatUtil.toInt(element3.attributeValue("top")));
            bVar2.e((short) 8197, NumberFormatUtil.toInt(element3.attributeValue("bottom")));
            if (element3.attributeValue("header") != null) {
                bVar2.e((short) 8199, NumberFormatUtil.toInt(element3.attributeValue("header")));
            }
            if (element3.attributeValue("footer") != null) {
                bVar2.e((short) 8200, NumberFormatUtil.toInt(element3.attributeValue("footer")));
            }
        }
        Element element4 = element.element("pgBorders");
        if (element4 != null) {
            fd.b bVar3 = new fd.b();
            "page".equals(element4.attributeValue("offsetFrom"));
            Element element5 = element4.element("top");
            if (element5 != null) {
                processBorder(element5, new r1.a());
            }
            Element element6 = element4.element("left");
            if (element6 != null) {
                processBorder(element6, new r1.a());
            }
            Element element7 = element4.element("right");
            if (element7 != null) {
                processBorder(element7, new r1.a());
            }
            Element element8 = element4.element("bottom");
            if (element8 != null) {
                processBorder(element8, new r1.a());
            }
            androidx.appcompat.widget.wps.system.r rVarC = this.control.c();
            if (rVarC.f2866f == null) {
                rVarC.f2866f = new r1.b(0);
            }
            r1.b bVar4 = rVarC.f2866f;
            int size = ((List) bVar4.f15681a).size();
            ((List) bVar4.f15681a).add(bVar3);
            ((i2.b) eVar).e((short) 8203, size);
        }
        Element element9 = element.element("docGrid");
        if (element9 != null) {
            String strAttributeValue3 = element9.attributeValue("type");
            if (("lines".equals(strAttributeValue3) || "linesAndChars".equals(strAttributeValue3) || "snapToChars".equals(strAttributeValue3)) && (strAttributeValue2 = element9.attributeValue("linePitch")) != null && strAttributeValue2.length() > 0) {
                ((i2.b) eVar).e((short) 8204, NumberFormatUtil.toInt(strAttributeValue2));
                for (int i10 = 0; i10 < this.textboxIndex; i10++) {
                    e eVar2 = this.wpdoc;
                    eVar2.getClass();
                    try {
                        i2.d dVar = eVar2.f13713b[5];
                        gVarD = dVar != null ? dVar.d(i10) : null;
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                    i2.e eVar3 = this.secElem.f12266c;
                    i2.e eVar4 = ((i2.a) gVarD).f12266c;
                    int iB = ((i2.b) eVar3).b((short) 8204, true);
                    if (iB == Integer.MIN_VALUE) {
                        iB = -1;
                    }
                    ((i2.b) eVar4).e((short) 8204, iB);
                }
            }
        }
        long j10 = this.offset;
        List listElements = element.elements("headerReference");
        String strAttributeValue4 = "";
        if (listElements != null && listElements.size() > 0) {
            if (listElements.size() != 1) {
                Iterator it = listElements.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        strAttributeValue = "";
                        break;
                    }
                    Element element10 = (Element) it.next();
                    if (Reward.DEFAULT.equals(element10.attributeValue("type"))) {
                        strAttributeValue = element10.attributeValue(FacebookMediationAdapter.KEY_ID);
                        break;
                    }
                }
            } else {
                strAttributeValue = ((Element) listElements.get(0)).attributeValue(FacebookMediationAdapter.KEY_ID);
            }
            if (strAttributeValue != null && strAttributeValue.length() > 0) {
                try {
                    PackageRelationship relationshipByID = this.packagePart.getRelationshipsByType(PackageRelationshipTypes.HEADER_PART).getRelationshipByID(strAttributeValue);
                    if (relationshipByID != null) {
                        processHeaderAndFooter(relationshipByID, true);
                    }
                } catch (Exception e4) {
                    this.control.c().c().a(true, e4);
                }
            }
        }
        List<Element> listElements2 = element.elements("footerReference");
        if (listElements2 != null && listElements2.size() > 0) {
            if (listElements2.size() != 1) {
                for (Element element11 : listElements2) {
                    if (Reward.DEFAULT.equals(element11.attributeValue("type"))) {
                        strAttributeValue4 = element11.attributeValue(FacebookMediationAdapter.KEY_ID);
                        break;
                    }
                }
            } else {
                strAttributeValue4 = ((Element) listElements2.get(0)).attributeValue(FacebookMediationAdapter.KEY_ID);
            }
            if (strAttributeValue4 != null && strAttributeValue4.length() > 0) {
                try {
                    PackageRelationship relationshipByID2 = this.packagePart.getRelationshipsByType(PackageRelationshipTypes.FOOTER_PART).getRelationshipByID(strAttributeValue4);
                    if (relationshipByID2 != null) {
                        processHeaderAndFooter(relationshipByID2, false);
                    }
                } catch (Exception e10) {
                    this.control.c().c().a(true, e10);
                }
            }
        }
        this.offset = j10;
        this.isProcessSectionAttribute = true;
    }

    private void processSmart(androidx.appcompat.widget.wps.system.g gVar, ZipPackage zipPackage, PackagePart packagePart, i iVar, Element element, Rectangle rectangle, boolean z10) throws IOException {
        InputStream inputStream;
        Element rootElement;
        Element element2;
        short drawingWrapType;
        Element element3;
        Element element4;
        String strAttributeValue;
        if (packagePart == null || (inputStream = packagePart.getInputStream()) == null) {
            return;
        }
        SAXReader sAXReader = new SAXReader();
        Document document = sAXReader.read(inputStream);
        inputStream.close();
        Element rootElement2 = document.getRootElement();
        p1.b bVarN0 = m.n0(gVar, zipPackage, packagePart, rootElement2.element("bg"), this.themeColor);
        r1.c cVarT = rb.a.t(gVar, zipPackage, packagePart, rootElement2.element("whole").element("ln"), this.themeColor);
        Element element5 = rootElement2.element("extLst");
        PackagePart part = (element5 == null || (element3 = element5.element("ext")) == null || (element4 = element3.element("dataModelExt")) == null || (strAttributeValue = element4.attributeValue("relId")) == null) ? null : zipPackage.getPart(this.packagePart.getRelationship(strAttributeValue).getTargetURI());
        if (part == null) {
            return;
        }
        InputStream inputStream2 = part.getInputStream();
        Document document2 = sAXReader.read(inputStream2);
        inputStream2.close();
        if (document2 == null || (rootElement = document2.getRootElement()) == null || (element2 = rootElement.element("spTree")) == null) {
            return;
        }
        r rVar = new r();
        p pVar = new p();
        pVar.B = rVar;
        if (z10) {
            drawingWrapType = 2;
        } else {
            processWrapAndPosition_Drawing(pVar, element, rectangle);
            drawingWrapType = getDrawingWrapType(element);
        }
        rVar.d = rectangle;
        pVar.f17400c = bVarN0;
        pVar.f17405i = cVarT;
        pVar.f17411k = 1;
        if (drawingWrapType != 2) {
            rVar.f17450n = drawingWrapType;
            pVar.f17448y = drawingWrapType;
        } else {
            rVar.f17450n = (short) 2;
            pVar.f17448y = (short) 2;
        }
        pVar.d = rectangle;
        Iterator itElementIterator = element2.elementIterator();
        while (itElementIterator.hasNext()) {
            processAutoShape2010(part, iVar, (Element) itElementIterator.next(), rVar, 1.0f, 1.0f, 0, 0, false);
        }
        addShape(pVar, iVar);
    }

    private void processStyle() throws IOException {
        PackagePart part;
        Element element;
        Element element2;
        Element element3;
        String strAttributeValue;
        Element element4;
        Element element5;
        PackageRelationship relationship = this.packagePart.getRelationshipsByType(PackageRelationshipTypes.STYLE_PART).getRelationship(0);
        if (relationship == null || (part = this.zipPackage.getPart(relationship.getTargetURI())) == null) {
            return;
        }
        SAXReader sAXReader = new SAXReader();
        InputStream inputStream = part.getInputStream();
        Element rootElement = sAXReader.read(inputStream).getRootElement();
        List<Element> listElements = rootElement.elements("style");
        Element element6 = rootElement.element("docDefaults");
        if (element6 != null) {
            l lVar = new l();
            this.styleStrID.put("docDefaults", Integer.valueOf(this.styleID));
            int i10 = this.styleID;
            lVar.f12278a = i10;
            this.styleID = i10 + 1;
            Element element7 = element6.element("pPrDefault");
            i2.b bVar = lVar.f12280c;
            if (element7 != null && (element5 = element7.element("pPr")) != null) {
                processParaAttribute(element5, bVar, 0);
            }
            Element element8 = element6.element("rPrDefault");
            if (element8 != null && (element4 = element8.element("rPr")) != null) {
                processRunAttribute(element4, bVar);
            }
            i2.m.f12281b.f12282a.put(Integer.valueOf(lVar.f12278a), lVar);
        }
        for (Element element9 : listElements) {
            if (this.abortReader) {
                break;
            }
            if ("table".equals(element9.attributeValue("type")) && (element = element9.element("tblStylePr")) != null && "firstRow".equals(element.attributeValue("type")) && (element2 = element.element("tcPr")) != null && (element3 = element2.element("shd")) != null && (strAttributeValue = element3.attributeValue("fill")) != null) {
                this.tableStyle.put(element9.attributeValue("styleId"), Integer.valueOf(Color.parseColor("#".concat(strAttributeValue))));
            }
            l lVar2 = new l();
            String strAttributeValue2 = element9.attributeValue("styleId");
            if (strAttributeValue2 != null) {
                Integer num = this.styleStrID.get(strAttributeValue2);
                if (num == null) {
                    this.styleStrID.put(strAttributeValue2, Integer.valueOf(this.styleID));
                    int i11 = this.styleID;
                    lVar2.f12278a = i11;
                    this.styleID = i11 + 1;
                } else {
                    lVar2.f12278a = num.intValue();
                }
            }
            "paragraph".equals(element9.attributeValue("type"));
            Element element10 = element9.element("name");
            if (element10 != null) {
                element10.attributeValue("val");
            }
            Element element11 = element9.element("basedOn");
            if (element11 != null) {
                String strAttributeValue3 = element11.attributeValue("val");
                if (strAttributeValue3 != null) {
                    Integer num2 = this.styleStrID.get(strAttributeValue3);
                    if (num2 == null) {
                        this.styleStrID.put(strAttributeValue3, Integer.valueOf(this.styleID));
                        int i12 = this.styleID;
                        lVar2.f12279b = i12;
                        this.styleID = i12 + 1;
                    } else {
                        lVar2.f12279b = num2.intValue();
                    }
                }
            } else if ("1".equals(element9.attributeValue(Reward.DEFAULT))) {
                lVar2.f12279b = 0;
            }
            Element element12 = element9.element("pPr");
            i2.b bVar2 = lVar2.f12280c;
            if (element12 != null) {
                processParaAttribute(element12, bVar2, 0);
            }
            Element element13 = element9.element("rPr");
            if (element13 != null) {
                processRunAttribute(element13, bVar2);
            }
            i2.m.f12281b.f12282a.put(Integer.valueOf(lVar2.f12278a), lVar2);
        }
        inputStream.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processTable(Element element) {
        List listElements;
        String strAttributeValue;
        d dVar = new d();
        dVar.f12264a = this.offset;
        Element element2 = element.element("tblPr");
        String str = "";
        if (element2 != null) {
            processTableAttribute(element2, dVar.f12266c);
            Element element3 = element2.element("tblStyle");
            if (element3 != null && (strAttributeValue = element3.attributeValue("val")) != null) {
                str = strAttributeValue;
            }
        }
        Element element4 = element.element("tblGrid");
        if (element4 != null && (listElements = element4.elements("gridCol")) != null) {
            for (int i10 = 0; i10 < listElements.size(); i10++) {
                this.tableGridCol.put(Integer.valueOf(i10), Integer.valueOf(NumberFormatUtil.toInt(((Element) listElements.get(i10)).attributeValue("w"))));
            }
        }
        Iterator it = element.elements("tr").iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            processRow((Element) it.next(), dVar, z10, str);
            z10 = false;
        }
        long j10 = this.offset;
        dVar.f12265b = j10;
        this.wpdoc.c(dVar, j10);
    }

    private void processTableAttribute(Element element, i2.e eVar) {
        String strAttributeValue;
        i2.b bVar;
        int i10;
        Element element2 = element.element("jc");
        if (element2 != null) {
            String strAttributeValue2 = element2.attributeValue("val");
            if ("center".equals(strAttributeValue2)) {
                bVar = (i2.b) eVar;
                i10 = 1;
            } else if ("right".equals(strAttributeValue2)) {
                bVar = (i2.b) eVar;
                i10 = 2;
            }
            bVar.e(DataFormatRecord.sid, i10);
        }
        Element element3 = element.element("tblInd");
        if (element3 == null || (strAttributeValue = element3.attributeValue("w")) == null) {
            return;
        }
        ((i2.b) eVar).e(UnitsRecord.sid, NumberFormatUtil.toInt(strAttributeValue));
    }

    private boolean processTextbox2007(PackagePart packagePart, p pVar, Element element) {
        String str;
        long j10;
        String str2;
        String str3;
        int iRound;
        int i10;
        int iRound2;
        int iRound3;
        String str4;
        String str5;
        String str6;
        int i11;
        Element element2 = element.element("textbox");
        String str7 = "bottom";
        String str8 = "v-text-anchor";
        String str9 = ":";
        if (element2 != null) {
            Element element3 = element2.element("txbxContent");
            if (element3 == null) {
                return false;
            }
            long j11 = this.offset;
            long j12 = this.textboxIndex;
            String str10 = "bottom";
            String str11 = "none";
            this.offset = (j12 << 32) + 5764607523034234880L;
            pVar.f17449z = (int) j12;
            k kVar = new k();
            long j13 = this.offset;
            kVar.f12264a = j13;
            this.wpdoc.l(kVar, j13);
            processParagraphs(element3.elements());
            i2.e eVar = kVar.f12266c;
            float f10 = pVar.getBounds().width;
            float f11 = x1.a.f18673i;
            i2.b bVar = (i2.b) eVar;
            bVar.e((short) 8192, (int) (f10 * f11));
            bVar.e((short) 8193, (int) (pVar.getBounds().height * f11));
            String strAttributeValue = element2.attributeValue("inset");
            if (strAttributeValue != null) {
                String[] strArrSplit = strAttributeValue.split(",");
                int iRound4 = (strArrSplit.length <= 0 || strArrSplit[0].length() <= 0) ? 144 : Math.round(getValueInPt(strArrSplit[0], 1.0f) * 20.0f);
                iRound3 = (strArrSplit.length <= 1 || strArrSplit[1].length() <= 0) ? 72 : Math.round(getValueInPt(strArrSplit[1], 1.0f) * 20.0f);
                iRound2 = (strArrSplit.length <= 2 || strArrSplit[2].length() <= 0) ? 144 : Math.round(getValueInPt(strArrSplit[2], 1.0f) * 20.0f);
                int i12 = iRound4;
                if (strArrSplit.length <= 3 || strArrSplit[3].length() <= 0) {
                    i10 = i12;
                    iRound = 72;
                } else {
                    iRound = Math.round(getValueInPt(strArrSplit[3], 1.0f) * 20.0f);
                    i10 = i12;
                }
            } else {
                iRound = 72;
                i10 = 144;
                iRound2 = 144;
                iRound3 = 72;
            }
            bVar.e((short) 8196, iRound3);
            bVar.e((short) 8197, iRound);
            bVar.e((short) 8194, i10);
            bVar.e((short) 8195, iRound2);
            String strAttributeValue2 = element.attributeValue("style");
            if (strAttributeValue2 != null) {
                String[] strArrSplit2 = strAttributeValue2.split(";");
                int i13 = 0;
                while (i13 < strArrSplit2.length) {
                    String[] strArrSplit3 = strArrSplit2[i13].split(":");
                    if (strArrSplit3 == null || (str6 = strArrSplit3[0]) == null || strArrSplit3[1] == null || "text-align".equalsIgnoreCase(str6)) {
                        str4 = str10;
                        str5 = str11;
                    } else {
                        if (!"v-text-anchor".equalsIgnoreCase(strArrSplit3[0])) {
                            str4 = str10;
                            if ("mso-wrap-style".equalsIgnoreCase(strArrSplit3[0])) {
                                str5 = str11;
                                pVar.A = !str5.equalsIgnoreCase(strArrSplit3[1]);
                            }
                        } else if ("middle".equals(strArrSplit3[1])) {
                            bVar.e((short) 8198, 1);
                            str4 = str10;
                        } else {
                            str4 = str10;
                            if (!str4.equals(strArrSplit3[1])) {
                                i11 = "top".equals(strArrSplit3[1]) ? 0 : 2;
                            }
                            bVar.e((short) 8198, i11);
                        }
                        str5 = str11;
                    }
                    i13++;
                    str11 = str5;
                    str10 = str4;
                }
            }
            long j14 = this.textboxIndex;
            pVar.f17449z = (int) j14;
            kVar.f12265b = this.offset;
            this.textboxIndex = j14 + 1;
            j10 = j11;
        } else {
            if (element.element("textpath") == null) {
                return false;
            }
            String strAttributeValue3 = element.element("textpath").attributeValue("string");
            pVar.f17400c = null;
            String str12 = "none";
            long j15 = this.offset;
            long j16 = this.textboxIndex;
            String str13 = "middle";
            String str14 = "mso-wrap-style";
            this.offset = (j16 << 32) + 5764607523034234880L;
            pVar.f17449z = (int) j16;
            k kVar2 = new k();
            long j17 = this.offset;
            kVar2.f12264a = j17;
            this.wpdoc.l(kVar2, j17);
            i iVar = new i();
            long j18 = this.offset;
            iVar.f12264a = j18;
            int length = strAttributeValue3.length();
            if (length > 0) {
                h hVar = new h(strAttributeValue3);
                String strAttributeValue4 = element.attributeValue("fillcolor");
                if (strAttributeValue4 != null && strAttributeValue4.length() > 0) {
                    ((i2.b) hVar.f12266c).e((short) 3, getColor(strAttributeValue4, true));
                }
                float width = (float) pVar.getBounds().getWidth();
                float f12 = x1.a.f18672h;
                float f13 = width - (288.0f * f12);
                float height = ((float) pVar.getBounds().getHeight()) - (f12 * 144.0f);
                Paint paintA = b1.c.f4683c.a();
                int i14 = 12;
                str = "text-align";
                paintA.setTextSize(12);
                for (Paint.FontMetrics fontMetrics = paintA.getFontMetrics(); ((int) paintA.measureText(strAttributeValue3)) < f13 && ((int) Math.ceil(fontMetrics.descent - fontMetrics.ascent)) < height; fontMetrics = paintA.getFontMetrics()) {
                    i14++;
                    paintA.setTextSize(i14);
                }
                ((i2.b) hVar.f12266c).e((short) 1, (int) ((i14 - 1) * x1.a.f18671g));
                long j19 = this.offset;
                hVar.f12264a = j19;
                long j20 = j19 + ((long) length);
                this.offset = j20;
                hVar.f12265b = j20;
                iVar.a(hVar);
            } else {
                str7 = "bottom";
                str8 = "v-text-anchor";
                str = "text-align";
            }
            long j21 = this.offset;
            iVar.f12265b = j21;
            if (j21 > j18) {
                this.wpdoc.c(iVar, j21);
            }
            i2.e eVar2 = kVar2.f12266c;
            float f14 = pVar.getBounds().width;
            float f15 = x1.a.f18673i;
            i2.b bVar2 = (i2.b) eVar2;
            bVar2.e((short) 8192, (int) (f14 * f15));
            bVar2.e((short) 8193, (int) (pVar.getBounds().height * f15));
            bVar2.e((short) 8196, 72);
            bVar2.e((short) 8197, 72);
            bVar2.e((short) 8194, 144);
            bVar2.e((short) 8195, 144);
            String strAttributeValue5 = element.attributeValue("style");
            if (strAttributeValue5 != null) {
                String[] strArrSplit4 = strAttributeValue5.split(";");
                int i15 = 0;
                while (i15 < strArrSplit4.length) {
                    String str15 = str9;
                    String[] strArrSplit5 = strArrSplit4[i15].split(str15);
                    if (strArrSplit5 == null || (str3 = strArrSplit5[0]) == null || strArrSplit5[1] == null) {
                        str2 = str;
                    } else {
                        str2 = str;
                        if (!str2.equalsIgnoreCase(str3)) {
                            str8 = str8;
                            if (str8.equalsIgnoreCase(strArrSplit5[0])) {
                                str13 = str13;
                                if (str13.equals(strArrSplit5[1])) {
                                    bVar2.e((short) 8198, 1);
                                    str14 = str14;
                                } else {
                                    str7 = str7;
                                    if (str7.equals(strArrSplit5[1])) {
                                        bVar2.e((short) 8198, 2);
                                    } else if ("top".equals(strArrSplit5[1])) {
                                        bVar2.e((short) 8198, 0);
                                    }
                                    str14 = str14;
                                }
                            } else {
                                str13 = str13;
                                str7 = str7;
                                str14 = str14;
                                if (str14.equalsIgnoreCase(strArrSplit5[0])) {
                                    str12 = str12;
                                    pVar.A = !str12.equalsIgnoreCase(strArrSplit5[1]);
                                }
                            }
                            str12 = str12;
                        }
                        i15++;
                        str9 = str15;
                        str8 = str8;
                        str = str2;
                        str13 = str13;
                        str7 = str7;
                        str14 = str14;
                        str12 = str12;
                    }
                    i15++;
                    str9 = str15;
                    str8 = str8;
                    str = str2;
                    str13 = str13;
                    str7 = str7;
                    str14 = str14;
                    str12 = str12;
                }
            }
            long j22 = this.textboxIndex;
            pVar.f17449z = (int) j22;
            kVar2.f12265b = this.offset;
            this.textboxIndex = j22 + 1;
            j10 = j15;
        }
        this.offset = j10;
        return true;
    }

    private boolean processTextbox2010(PackagePart packagePart, p pVar, Element element) {
        Element element2;
        Element element3 = element.element("txbx");
        if (element3 == null || (element2 = element3.element("txbxContent")) == null) {
            return false;
        }
        long j10 = this.offset;
        long j11 = this.textboxIndex;
        this.offset = (j11 << 32) + 5764607523034234880L;
        pVar.f17449z = (int) j11;
        k kVar = new k();
        long j12 = this.offset;
        kVar.f12264a = j12;
        this.wpdoc.l(kVar, j12);
        processParagraphs(element2.elements());
        i2.e eVar = kVar.f12266c;
        float f10 = pVar.getBounds().width;
        float f11 = x1.a.f18673i;
        i2.b bVar = (i2.b) eVar;
        bVar.e((short) 8192, (int) (f10 * f11));
        bVar.e((short) 8193, (int) (pVar.getBounds().height * f11));
        Element element4 = element.element("bodyPr");
        if (element4 != null) {
            bVar.e((short) 8196, processValue(element4.attributeValue("tIns"), false));
            bVar.e((short) 8197, processValue(element4.attributeValue("bIns"), false));
            bVar.e((short) 8194, processValue(element4.attributeValue("lIns"), true));
            bVar.e((short) 8195, processValue(element4.attributeValue("rIns"), true));
            String strAttributeValue = element4.attributeValue("anchor");
            if ("ctr".equals(strAttributeValue)) {
                bVar.e((short) 8198, 1);
            } else if ("b".equals(strAttributeValue)) {
                bVar.e((short) 8198, 2);
            } else if ("t".equals(strAttributeValue)) {
                bVar.e((short) 8198, 0);
            }
            String strAttributeValue2 = element4.attributeValue("wrap");
            pVar.A = strAttributeValue2 == null || "square".equalsIgnoreCase(strAttributeValue2);
            pVar.f17449z = (int) this.textboxIndex;
        }
        kVar.f12265b = this.offset;
        this.textboxIndex++;
        this.offset = j10;
        return true;
    }

    private void processThemeColor() throws IOException {
        PackageRelationship relationship;
        PackagePart part;
        PackagePart packagePart = this.packagePart;
        if (packagePart == null || (relationship = packagePart.getRelationshipsByType(PackageRelationshipTypes.THEME_PART).getRelationship(0)) == null || (part = this.zipPackage.getPart(relationship.getTargetURI())) == null) {
            return;
        }
        Map<String, Integer> themeColorMap = ThemeReader.instance().getThemeColorMap(part);
        this.themeColor = themeColorMap;
        if (themeColorMap != null) {
            themeColorMap.put("bg1", themeColorMap.get("lt1"));
            Map<String, Integer> map = this.themeColor;
            map.put("tx1", map.get("dk1"));
            Map<String, Integer> map2 = this.themeColor;
            map2.put("bg2", map2.get("lt2"));
            Map<String, Integer> map3 = this.themeColor;
            map3.put("tx2", map3.get("dk2"));
        }
    }

    private int processValue(String str, boolean z10) {
        int i10 = z10 ? 144 : 72;
        if (str != null) {
            return (int) ((((ReaderKit.instance().isDecimal(str) ? NumberFormatUtil.toInt(str) : NumberFormatUtil.toInt(str, 16)) * 96.0f) / 914400.0f) * x1.a.f18673i);
        }
        return i10;
    }

    private void processWatermark(t tVar, Element element) {
        Element element2 = element.element("textpath");
        if (element2 != null) {
            tVar.C = (byte) 0;
            String strAttributeValue = element.attributeValue("fillcolor");
            if (strAttributeValue != null && strAttributeValue.length() > 0) {
                tVar.G = getColor(strAttributeValue, false);
            }
            Element element3 = element.element("fill");
            if (element3 != null) {
                tVar.K = Float.parseFloat(element3.attributeValue("opacity")) * 0.2f;
            }
            tVar.D = element2.attributeValue("string");
            for (String str : element2.attributeValue("style").split(";")) {
                String[] strArrSplit = str.split(":");
                if ("font-size".equalsIgnoreCase(strArrSplit[0])) {
                    int i10 = NumberFormatUtil.toInt(strArrSplit[1].replace("pt", ""));
                    if (i10 == 1) {
                        tVar.E = true;
                    } else {
                        tVar.F = i10;
                    }
                }
            }
        }
    }

    private void processWrapAndPosition_Drawing(o oVar, Element element, Rectangle rectangle) {
        if ("1".equalsIgnoreCase(element.attributeValue("behindDoc"))) {
            oVar.f17448y = (short) 6;
        }
        oVar.f17448y = getDrawingWrapType(element);
        Iterator it = element.elements("AlternateContent").iterator();
        Element element2 = null;
        Element element3 = null;
        while (it.hasNext()) {
            Element element4 = ((Element) it.next()).element("Choice");
            if (element4 != null) {
                if (element4.element("positionH") != null) {
                    element2 = element4.element("positionH");
                }
                if (element4.element("positionV") != null) {
                    element3 = element4.element("positionV");
                }
            }
        }
        if (element2 == null) {
            element2 = element.element("positionH");
        }
        if (element2 != null) {
            oVar.f17443r = getRelative(element2.attributeValue("relativeFrom"));
            if (element2.element("align") != null) {
                oVar.t = getAlign(element2.element("align").getText());
            } else if (element2.element("posOffset") != null) {
                float f10 = NumberFormatUtil.toInt(element2.element("posOffset").getText());
                boolean z10 = x1.a.f18666a;
                rectangle.translate(Math.round((f10 * 96.0f) / 914400.0f), 0);
            } else if (element2.element("pctPosHOffset") != null) {
                oVar.f17444s = NumberFormatUtil.toInt(element2.element("pctPosHOffset").getText()) / 100;
                oVar.f17442q = (byte) 1;
            }
        }
        if (element3 == null) {
            element3 = element.element("positionV");
        }
        if (element3 != null) {
            oVar.f17446v = getRelative(element3.attributeValue("relativeFrom"));
            if (element3.element("align") != null) {
                oVar.x = getAlign(element3.element("align").getText());
                return;
            }
            if (element3.element("posOffset") != null) {
                float f11 = NumberFormatUtil.toInt(element3.element("posOffset").getText());
                boolean z11 = x1.a.f18666a;
                rectangle.translate(0, Math.round((f11 * 96.0f) / 914400.0f));
            } else if (element3.element("pctPosVOffset") != null) {
                oVar.f17447w = NumberFormatUtil.toInt(element3.element("pctPosVOffset").getText()) / 100;
                oVar.f17445u = (byte) 1;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0037  */
    private p1.c readGradient(Element element, Element element2, byte b10) {
        int color;
        int[] iArr;
        float[] fArr;
        String strAttributeValue = element2.attributeValue("focus");
        int i10 = strAttributeValue != null ? NumberFormatUtil.toInt(strAttributeValue.replace("%", "")) : 0;
        String strAttributeValue2 = element2.attributeValue("angle");
        int i11 = strAttributeValue2 != null ? NumberFormatUtil.toInt(strAttributeValue2) : 0;
        if (i11 == -135) {
            i11 = 45;
        } else if (i11 == -90) {
            i11 += 90;
        } else if (i11 == -45) {
            i11 = ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS;
        } else if (i11 == 0) {
            i11 += 90;
        }
        String strAttributeValue3 = element2.attributeValue("colors");
        if (strAttributeValue3 != null) {
            String[] strArrSplit = strAttributeValue3.split(";");
            int length = strArrSplit.length;
            iArr = new int[length];
            fArr = new float[length];
            for (int i12 = 0; i12 < length; i12++) {
                int iIndexOf = strArrSplit[i12].indexOf(" ");
                String strSubstring = strArrSplit[i12].substring(0, iIndexOf);
                boolean zContains = strSubstring.contains("f");
                float f10 = Float.parseFloat(strSubstring);
                if (zContains) {
                    fArr[i12] = f10 / 100000.0f;
                } else {
                    fArr[i12] = f10;
                }
                String str = strArrSplit[i12];
                iArr[i12] = getColor(str.substring(iIndexOf + 1, str.length()), true);
            }
        } else {
            int color2 = getColor(element.attributeValue("fillcolor"), true);
            String strAttributeValue4 = element2.attributeValue("color2");
            if (strAttributeValue4 != null) {
                String strReplace = strAttributeValue4.replace("fill ", "");
                int iIndexOf2 = strReplace.indexOf("(");
                int iIndexOf3 = strReplace.indexOf(")");
                if (iIndexOf2 >= 0 && iIndexOf3 >= 0) {
                    strReplace.substring(iIndexOf2 + 1, iIndexOf3);
                }
                color = getColor(strReplace, true);
            } else {
                color = 0;
            }
            iArr = new int[]{color2, color};
            fArr = new float[]{0.0f, 1.0f};
        }
        p1.c dVar = b10 == 7 ? new p1.d(i11, iArr, fArr) : b10 == 4 ? new p1.f(getRadialGradientPositionType(element2), iArr, fArr) : null;
        if (dVar != null) {
            dVar.f15142e = i10;
        }
        return dVar;
    }

    private void setShapeWrapType(r rVar, short s10) {
        for (g gVar : rVar.o()) {
            if (gVar instanceof o) {
                ((o) gVar).f17448y = s10;
            } else if (gVar instanceof r) {
                setShapeWrapType((r) gVar, s10);
            }
        }
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public void dispose() {
        if (isReaderFinish()) {
            this.filePath = null;
            this.zipPackage = null;
            this.wpdoc = null;
            this.packagePart = null;
            Map<String, Integer> map = this.styleStrID;
            if (map != null) {
                map.clear();
                this.styleStrID = null;
            }
            Map<Integer, Integer> map2 = this.tableGridCol;
            if (map2 != null) {
                map2.clear();
                this.tableGridCol = null;
            }
            this.tableGridCol = null;
            this.control = null;
            List<g> list = this.relativeType;
            if (list != null) {
                list.clear();
                this.relativeType = null;
            }
            Map<g, int[]> map3 = this.relativeValue;
            if (map3 != null) {
                map3.clear();
                this.relativeValue = null;
            }
            Hashtable<String, String> hashtable = this.bulletNumbersID;
            if (hashtable != null) {
                hashtable.clear();
                this.bulletNumbersID = null;
            }
        }
    }

    @Override // androidx.appcompat.widget.wps.system.c, androidx.appcompat.widget.wps.system.k
    public Object getModel() throws Exception {
        e eVar = this.wpdoc;
        if (eVar != null) {
            return eVar;
        }
        this.wpdoc = new e();
        openFile();
        return this.wpdoc;
    }

    public void processRotation(w1.e eVar) {
        float f10 = eVar.f17403g;
        boolean z10 = eVar.f17401e;
        if (z10) {
            f10 = -f10;
        }
        boolean z11 = eVar.f17402f;
        if (z11) {
            f10 = -f10;
        }
        int i10 = eVar.f17411k;
        if ((i10 == 32 || i10 == 34 || i10 == 38) && ((f10 == 45.0f || f10 == 135.0f || f10 == 225.0f) && !z10 && !z11)) {
            f10 -= 90.0f;
        }
        eVar.f17403g = f10;
    }

    @Override // androidx.appcompat.widget.wps.system.c
    public boolean searchContent(File file, String str) throws IOException {
        ZipPackage zipPackage = new ZipPackage(this.filePath);
        this.zipPackage = zipPackage;
        boolean z10 = false;
        this.packagePart = this.zipPackage.getPart(zipPackage.getRelationshipsByType(PackageRelationshipTypes.CORE_DOCUMENT).getRelationship(0));
        SAXReader sAXReader = new SAXReader();
        InputStream inputStream = this.packagePart.getInputStream();
        Element element = sAXReader.read(inputStream).getRootElement().element("body");
        StringBuilder sb2 = new StringBuilder();
        if (element != null) {
            Iterator it = element.elements("p").iterator();
            while (it.hasNext()) {
                Iterator it2 = ((Element) it.next()).elements(ADRequestList.ORDER_R).iterator();
                while (it2.hasNext()) {
                    Element element2 = ((Element) it2.next()).element("t");
                    if (element2 != null) {
                        sb2.append(element2.getText());
                    }
                }
                if (sb2.indexOf(str) >= 0) {
                    z10 = true;
                    break;
                }
                sb2.delete(0, sb2.length());
            }
        }
        this.zipPackage = null;
        this.packagePart = null;
        inputStream.close();
        return z10;
    }
}
