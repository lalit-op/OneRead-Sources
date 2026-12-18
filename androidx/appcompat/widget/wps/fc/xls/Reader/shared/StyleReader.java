package androidx.appcompat.widget.wps.fc.xls.Reader.shared;

import android.graphics.Color;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.ElementHandler;
import androidx.appcompat.widget.wps.fc.dom4j.ElementPath;
import androidx.appcompat.widget.wps.fc.dom4j.io.SAXReader;
import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.ss.util.CellUtil;
import androidx.appcompat.widget.wps.fc.util.NumberFormatUtil;
import androidx.appcompat.widget.wps.system.AbortReaderError;
import androidx.appcompat.widget.wps.system.k;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import n2.e;
import p1.b;
import r2.a;
import r2.c;
import r2.d;
import r2.f;

/* JADX INFO: loaded from: classes.dex */
public class StyleReader {
    private static StyleReader reader = new StyleReader();
    private e book;
    private int borderIndex;
    private Map<Integer, d> cellBorders;
    private int fillIndex;
    private Map<Integer, b> fills;
    private int fontIndex;
    private k iReader;
    private int indexedColor;
    private Map<Integer, f> numFmts;
    private int styleIndex;
    private s2.d tableFormatManager;

    public class StyleSaxHandler implements ElementHandler {
        public StyleSaxHandler() {
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onEnd(ElementPath elementPath) {
            Map map;
            Integer numValueOf;
            Object objProcessBorder;
            if (StyleReader.this.iReader.isAborted()) {
                throw new AbortReaderError("abort Reader");
            }
            Element current = elementPath.getCurrent();
            String name = current.getName();
            if (name.equals("numFmt")) {
                f fVarProcessNumberFormat = StyleReader.this.processNumberFormat(current);
                StyleReader.this.numFmts.put(Integer.valueOf(fVarProcessNumberFormat.f15697a), fVarProcessNumberFormat);
            } else if (name.equals(CellUtil.FONT)) {
                e eVar = StyleReader.this.book;
                int iAccess$308 = StyleReader.access$308(StyleReader.this);
                eVar.d.put(Integer.valueOf(iAccess$308), StyleReader.this.processFont(current));
            } else {
                if (name.equals("fill")) {
                    map = StyleReader.this.fills;
                    numValueOf = Integer.valueOf(StyleReader.access$608(StyleReader.this));
                    objProcessBorder = StyleReader.this.processFill(current);
                } else if (name.equals("border")) {
                    map = StyleReader.this.cellBorders;
                    numValueOf = Integer.valueOf(StyleReader.access$908(StyleReader.this));
                    objProcessBorder = StyleReader.this.processBorder(current);
                } else if (name.equals("xf")) {
                    e eVar2 = StyleReader.this.book;
                    int iAccess$1208 = StyleReader.access$1208(StyleReader.this);
                    eVar2.f14701g.put(Integer.valueOf(iAccess$1208), StyleReader.this.processCellStyle(current));
                } else if (name.equals("rgbColor")) {
                    StyleReader.this.book.b(StyleReader.access$1408(StyleReader.this), StyleReader.this.processIndexedColors(current));
                } else if (name.equals("dxf")) {
                    StyleReader.this.processTableFormat(current);
                }
                map.put(numValueOf, objProcessBorder);
            }
            current.detach();
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onStart(ElementPath elementPath) {
        }
    }

    public static /* synthetic */ int access$1208(StyleReader styleReader) {
        int i10 = styleReader.styleIndex;
        styleReader.styleIndex = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int access$1408(StyleReader styleReader) {
        int i10 = styleReader.indexedColor;
        styleReader.indexedColor = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int access$308(StyleReader styleReader) {
        int i10 = styleReader.fontIndex;
        styleReader.fontIndex = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int access$608(StyleReader styleReader) {
        int i10 = styleReader.fillIndex;
        styleReader.fillIndex = i10 + 1;
        return i10;
    }

    public static /* synthetic */ int access$908(StyleReader styleReader) {
        int i10 = styleReader.borderIndex;
        styleReader.borderIndex = i10 + 1;
        return i10;
    }

    private void dispose() {
        this.book = null;
        this.iReader = null;
        this.tableFormatManager = null;
        Map<Integer, f> map = this.numFmts;
        if (map != null) {
            map.clear();
            this.numFmts = null;
        }
        Map<Integer, d> map2 = this.cellBorders;
        if (map2 != null) {
            map2.clear();
            this.cellBorders = null;
        }
        Map<Integer, b> map3 = this.fills;
        if (map3 != null) {
            map3.clear();
            this.fills = null;
        }
    }

    private void getBuiltinNumberFormats() {
        String[] strArr = (String[]) c.f15689a.clone();
        int length = strArr.length;
        this.numFmts = new HashMap(length + 20);
        for (int i10 = 0; i10 < length; i10++) {
            this.numFmts.put(Integer.valueOf(i10), new f(strArr[i10], (short) i10));
        }
    }

    private short getColorIndex(Element element) {
        int iA;
        int iA2 = 0;
        if (element != null) {
            if (element.attribute("theme") != null) {
                Integer num = (Integer) this.book.f14703i.get(Integer.valueOf(Integer.parseInt(element.attributeValue("theme"))));
                int iIntValue = num != null ? num.intValue() : -1;
                if (element.attribute("tint") != null) {
                    double d = Double.parseDouble(element.attributeValue("tint"));
                    int iG = this.book.g(iIntValue, false);
                    iA = this.book.a(Color.rgb(a0.b.f(d, Color.red(iG) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(d, Color.green(iG) & FunctionEval.FunctionID.EXTERNAL_FUNC), a0.b.f(d, Color.blue(iG) & FunctionEval.FunctionID.EXTERNAL_FUNC)));
                } else {
                    iA2 = iIntValue;
                }
            } else if (element.attribute("rgb") != null) {
                String strAttributeValue = element.attributeValue("rgb");
                if (strAttributeValue.length() > 6) {
                    strAttributeValue = strAttributeValue.substring(strAttributeValue.length() - 6);
                }
                iA2 = this.book.a(Integer.parseInt(strAttributeValue, 16) | (-16777216));
            } else if (element.attribute("indexed") != null && (iA = Integer.parseInt(element.attributeValue("indexed"))) != 64) {
                iA2 = iA > 64 ? 9 : iA;
            }
        }
        return (short) iA2;
    }

    private static int getRadialCenterType(Element element) {
        if (element == null) {
            return 0;
        }
        String strAttributeValue = element.attributeValue("left");
        String strAttributeValue2 = element.attributeValue("top");
        String strAttributeValue3 = element.attributeValue("right");
        String strAttributeValue4 = element.attributeValue("bottom");
        if ("1".equalsIgnoreCase(strAttributeValue) && "1".equalsIgnoreCase(strAttributeValue3) && "1".equalsIgnoreCase(strAttributeValue4) && "1".equalsIgnoreCase(strAttributeValue2)) {
            return 3;
        }
        if ("1".equalsIgnoreCase(strAttributeValue4) && "1".equalsIgnoreCase(strAttributeValue2)) {
            return 2;
        }
        if ("1".equalsIgnoreCase(strAttributeValue) && "1".equalsIgnoreCase(strAttributeValue3)) {
            return 1;
        }
        return ("0.5".equalsIgnoreCase(strAttributeValue) && "0.5".equalsIgnoreCase(strAttributeValue2) && "0.5".equalsIgnoreCase(strAttributeValue3) && "0.5".equalsIgnoreCase(strAttributeValue4)) ? 4 : 0;
    }

    public static StyleReader instance() {
        return reader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d processBorder(Element element) {
        d dVar = new d();
        Element element2 = element.element("left");
        if (element2 != null) {
            dVar.f15690a = new r2.b(element2.attributeValue("style"), getColorIndex(element2.element("color")));
        }
        Element element3 = element.element("top");
        if (element3 != null) {
            dVar.f15691b = new r2.b(element3.attributeValue("style"), getColorIndex(element3.element("color")));
        }
        Element element4 = element.element("right");
        if (element4 != null) {
            dVar.f15692c = new r2.b(element4.attributeValue("style"), getColorIndex(element4.element("color")));
        }
        Element element5 = element.element("bottom");
        if (element5 != null) {
            dVar.d = new r2.b(element5.attributeValue("style"), getColorIndex(element5.element("color")));
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public r2.e processCellStyle(Element element) {
        r2.e eVar = new r2.e();
        String strAttributeValue = element.attributeValue("numFmtId");
        int i10 = strAttributeValue == null ? 0 : Integer.parseInt(strAttributeValue);
        if (this.numFmts.get(Integer.valueOf(i10)) != null) {
            eVar.f15693a = this.numFmts.get(Integer.valueOf(i10));
        }
        String strAttributeValue2 = element.attributeValue("fontId");
        eVar.f15694b = (short) (strAttributeValue2 == null ? 0 : Integer.parseInt(strAttributeValue2));
        String strAttributeValue3 = element.attributeValue("fillId");
        eVar.f15696e = this.fills.get(Integer.valueOf(strAttributeValue3 == null ? 0 : Integer.parseInt(strAttributeValue3)));
        String strAttributeValue4 = element.attributeValue("borderId");
        eVar.d = this.cellBorders.get(Integer.valueOf(strAttributeValue4 != null ? Integer.parseInt(strAttributeValue4) : 0));
        Element element2 = element.element(CellUtil.ALIGNMENT);
        if (element2 != null) {
            processCellStyleAlignment(eVar, element2);
        }
        return eVar;
    }

    private void processCellStyleAlignment(r2.e eVar, Element element) {
        a aVar;
        a aVar2;
        short s10;
        short s11 = 2;
        boolean z10 = true;
        if (element.attributeValue("vertical") != null) {
            String strAttributeValue = element.attributeValue("vertical");
            eVar.a();
            if (strAttributeValue.equalsIgnoreCase("top")) {
                aVar2 = eVar.f15695c;
                s10 = 0;
            } else if (strAttributeValue.equalsIgnoreCase("center")) {
                aVar2 = eVar.f15695c;
                s10 = 1;
            } else if (strAttributeValue.equalsIgnoreCase("bottom")) {
                aVar2 = eVar.f15695c;
                s10 = 2;
            } else if (strAttributeValue.equalsIgnoreCase("justify") || strAttributeValue.equalsIgnoreCase("distributed")) {
                eVar.f15695c.f15685b = (short) 3;
            }
            aVar2.f15685b = s10;
        }
        if (element.attributeValue("horizontal") != null) {
            String strAttributeValue2 = element.attributeValue("horizontal");
            eVar.a();
            if (strAttributeValue2 == null || strAttributeValue2.equalsIgnoreCase("general")) {
                aVar = eVar.f15695c;
                s11 = 0;
            } else if (strAttributeValue2.equalsIgnoreCase("left")) {
                aVar = eVar.f15695c;
                s11 = 1;
            } else if (strAttributeValue2.equalsIgnoreCase("center")) {
                aVar = eVar.f15695c;
            } else if (strAttributeValue2.equalsIgnoreCase("right")) {
                aVar = eVar.f15695c;
                s11 = 3;
            } else if (strAttributeValue2.equalsIgnoreCase("fill")) {
                aVar = eVar.f15695c;
                s11 = 4;
            } else if (strAttributeValue2.equalsIgnoreCase("justify") || strAttributeValue2.equalsIgnoreCase("distributed")) {
                eVar.f15695c.f15684a = (short) 5;
            }
            aVar.f15684a = s11;
        }
        if (element.attributeValue("textRotation") != null) {
            Integer.parseInt(element.attributeValue("textRotation"));
            eVar.a();
            eVar.f15695c.getClass();
        }
        if (element.attributeValue(CellUtil.WRAP_TEXT) != null) {
            String strAttributeValue3 = element.attributeValue(CellUtil.WRAP_TEXT);
            if ("true".equals(strAttributeValue3)) {
                eVar.m(z10);
            } else if ("false".equals(strAttributeValue3)) {
                eVar.m(false);
            } else {
                if (NumberFormatUtil.toInt(strAttributeValue3) == 0) {
                    z10 = false;
                }
                eVar.m(z10);
            }
        }
        if (element.attributeValue("indent") != null) {
            short s12 = (short) Integer.parseInt(element.attributeValue("indent"));
            eVar.a();
            eVar.f15695c.d = s12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b processFill(Element element) {
        p1.a fVar;
        Element element2 = element.element("patternFill");
        if (element2 != null) {
            b bVar = new b();
            if ("none".equalsIgnoreCase(element2.attributeValue("patternType"))) {
                return null;
            }
            Element element3 = element2.element("fgColor");
            if (element3 != null) {
                bVar.d = this.book.g(getColorIndex(element3), false);
                bVar.f15138c = (byte) 0;
            }
            Element element4 = element2.element("bgColor");
            if (element4 != null) {
                this.book.g(getColorIndex(element4), false);
            }
            return bVar;
        }
        if (element.element("gradientFill") == null) {
            return null;
        }
        Element element5 = element.element("gradientFill");
        List listElements = element5.elements("stop");
        int[] iArr = new int[listElements.size()];
        float[] fArr = new float[listElements.size()];
        for (int i10 = 0; i10 < listElements.size(); i10++) {
            Element element6 = (Element) listElements.get(i10);
            fArr[i10] = Float.parseFloat(element6.attributeValue("position"));
            iArr[i10] = this.book.g(getColorIndex(element6.element("color")), false);
        }
        b bVar2 = new b();
        if ("path".equalsIgnoreCase(element5.attributeValue("type"))) {
            bVar2.f15138c = (byte) 4;
            fVar = new p1.f(getRadialCenterType(element5), iArr, fArr);
        } else {
            bVar2.f15138c = (byte) 7;
            fVar = new p1.d(element5.attributeValue("degree") != null ? Integer.parseInt(element5.attributeValue("degree")) : 0, iArr, fArr);
        }
        bVar2.f15140f = fVar;
        return bVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x002c  */
    public h2.a processFont(Element element) {
        h2.a aVar = new h2.a();
        Element element2 = element.element("fontElement");
        int i10 = 2;
        if (element2 != null) {
            String strAttributeValue = element2.attributeValue("val");
            if (strAttributeValue.equalsIgnoreCase("superscript")) {
                aVar.f11740f = (byte) 1;
            } else if (strAttributeValue.equalsIgnoreCase("subscript")) {
                aVar.f11740f = (byte) 2;
            } else {
                aVar.f11740f = (byte) 0;
            }
        } else {
            aVar.f11740f = (byte) 0;
        }
        Element element3 = element.element("sz");
        aVar.f11737b = element3 != null ? Double.parseDouble(element3.attributeValue("val")) : 12.0d;
        aVar.f11739e = getColorIndex(element.element("color"));
        if (element.element("name") != null) {
            aVar.f11736a = element.element("name").attributeValue("val");
        }
        Element element4 = element.element("b");
        if (element4 != null) {
            aVar.d = element4.attributeValue("val") == null ? true : Boolean.parseBoolean(element4.attributeValue("val"));
        }
        Element element5 = element.element("i");
        if (element5 != null) {
            aVar.f11738c = element5.attributeValue("val") == null ? true : Boolean.parseBoolean(element5.attributeValue("val"));
        }
        Element element6 = element.element("u");
        if (element6 != null) {
            if (element6.attributeValue("val") != null) {
                String strAttributeValue2 = element6.attributeValue("val");
                if (strAttributeValue2.equalsIgnoreCase("none")) {
                    i10 = 0;
                } else if (strAttributeValue2.equalsIgnoreCase("single")) {
                    i10 = 1;
                } else if (!strAttributeValue2.equalsIgnoreCase("double")) {
                    if (strAttributeValue2.equalsIgnoreCase("singleAccounting")) {
                        i10 = 33;
                    } else if (strAttributeValue2.equalsIgnoreCase("doubleAccounting")) {
                        i10 = 34;
                    }
                }
                aVar.f11741g = i10;
            } else {
                aVar.f11741g = 1;
            }
        }
        Element element7 = element.element("strike");
        if (element7 != null) {
            aVar.f11742h = element7.attributeValue("val") != null ? Boolean.parseBoolean(element7.attributeValue("val")) : true;
        }
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int processIndexedColors(Element element) {
        String strAttributeValue = element.attributeValue("rgb");
        if (strAttributeValue.length() > 6) {
            strAttributeValue = strAttributeValue.substring(strAttributeValue.length() - 6);
        }
        return Integer.parseInt(strAttributeValue, 16) | (-16777216);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public f processNumberFormat(Element element) {
        return new f(element.attribute("formatCode").getValue(), (short) Integer.parseInt(element.attribute("numFmtId").getValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processTableFormat(Element element) {
        if (this.tableFormatManager == null) {
            s2.d dVar = new s2.d();
            this.tableFormatManager = dVar;
            this.book.f14705k = dVar;
        }
        r2.e eVar = new r2.e();
        Element element2 = element.element("numFmt");
        if (element2 != null) {
            eVar.f15693a = processNumberFormat(element2);
        }
        Element element3 = element.element(CellUtil.FONT);
        if (element3 != null) {
            e eVar2 = this.book;
            int i10 = this.fontIndex;
            eVar2.d.put(Integer.valueOf(i10), processFont(element3));
            int i11 = this.fontIndex;
            this.fontIndex = i11 + 1;
            eVar.f15694b = (short) i11;
        }
        Element element4 = element.element("fill");
        if (element4 != null) {
            eVar.f15696e = processFill(element4);
        }
        Element element5 = element.element("border");
        if (element5 != null) {
            eVar.d = processBorder(element5);
        }
        Element element6 = element.element(CellUtil.ALIGNMENT);
        if (element6 != null) {
            processCellStyleAlignment(eVar, element6);
        }
        HashMap map = this.tableFormatManager.f15983a;
        map.put(Integer.valueOf(map.size()), eVar);
    }

    public void getWorkBookStyle(PackagePart packagePart, e eVar, k kVar) {
        this.book = eVar;
        this.iReader = kVar;
        this.fontIndex = 0;
        this.fillIndex = 0;
        this.borderIndex = 0;
        this.styleIndex = 0;
        this.indexedColor = 0;
        this.fills = new HashMap(5);
        this.cellBorders = new HashMap(5);
        getBuiltinNumberFormats();
        SAXReader sAXReader = new SAXReader();
        try {
            StyleSaxHandler styleSaxHandler = new StyleSaxHandler();
            sAXReader.addHandler("/styleSheet/numFmts/numFmt", styleSaxHandler);
            sAXReader.addHandler("/styleSheet/fonts/font", styleSaxHandler);
            sAXReader.addHandler("/styleSheet/fills/fill", styleSaxHandler);
            sAXReader.addHandler("/styleSheet/borders/border", styleSaxHandler);
            sAXReader.addHandler("/styleSheet/cellXfs/xf", styleSaxHandler);
            sAXReader.addHandler("/styleSheet/colors/indexedColors/rgbColor", styleSaxHandler);
            sAXReader.addHandler("/styleSheet/dxfs/dxf", styleSaxHandler);
            InputStream inputStream = packagePart.getInputStream();
            sAXReader.read(inputStream);
            inputStream.close();
            dispose();
        } finally {
            sAXReader.resetHandlers();
        }
    }
}
