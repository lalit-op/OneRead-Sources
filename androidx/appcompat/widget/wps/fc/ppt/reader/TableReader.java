package androidx.appcompat.widget.wps.fc.ppt.reader;

import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ZipPackage;
import androidx.appcompat.widget.wps.fc.ppt.attribute.ParaAttr;
import androidx.appcompat.widget.wps.fc.ppt.attribute.RunAttr;
import androidx.appcompat.widget.wps.fc.ppt.attribute.SectionAttr;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.system.g;
import c2.d;
import com.google.ads.ADRequestList;
import d2.a;
import d2.b;
import d2.c;
import i2.e;
import i2.i;
import i2.k;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import w1.l;
import w1.m;
import w1.n;

/* JADX INFO: loaded from: classes.dex */
public class TableReader {
    public static final int DEFAULT_CELL_HEIGHT = 40;
    public static final int DEFAULT_CELL_WIDTH = 100;
    private static TableReader kit = new TableReader();

    private b getTableCellBorders(c cVar, int i10, int i11, m mVar) {
        if (cVar == null) {
            return null;
        }
        boolean z10 = mVar.f17431n;
        if (z10 && mVar.f17433p) {
            return getTableCellBorders_FirstRowFirstColumn(cVar, i10, i11, mVar);
        }
        if (z10 && !mVar.f17433p) {
            return getTableCellBorders_FirstRow(cVar, i10, i11, mVar);
        }
        if (!z10 && mVar.f17433p) {
            return getTableCellBorders_FirstColumn(cVar, i10, i11, mVar);
        }
        if (z10 || mVar.f17433p) {
            return null;
        }
        return getTableCellBorders_NotFirstRowFirstColumn(cVar, i10, i11, mVar);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0032  */
    /* JADX WARN: Code duplicated, block: B:29:0x003e  */
    private b getTableCellBorders_FirstColumn(c cVar, int i10, int i11, m mVar) {
        b bVar;
        if (mVar.f17432o && i10 == mVar.f17429l - 1) {
            bVar = cVar.f10163g;
        } else if (i11 == 0) {
            bVar = cVar.d;
        } else if (mVar.f17434q && i11 == mVar.f17430m - 1) {
            bVar = cVar.f10161e;
        } else if (mVar.f17435r) {
            if (i10 % 2 == 0) {
                bVar = cVar.f10159b;
            } else if (!mVar.f17436s || i11 % 2 == 0) {
                bVar = null;
            } else {
                bVar = cVar.f10160c;
            }
        } else if (!mVar.f17436s || i11 % 2 == 0) {
            bVar = null;
        } else {
            bVar = cVar.f10160c;
        }
        return bVar == null ? cVar.f10158a : bVar;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0032  */
    /* JADX WARN: Code duplicated, block: B:29:0x003e  */
    private b getTableCellBorders_FirstRow(c cVar, int i10, int i11, m mVar) {
        b bVar;
        if (i10 == 0) {
            bVar = cVar.f10162f;
        } else if (mVar.f17432o && i10 == mVar.f17429l - 1) {
            bVar = cVar.f10163g;
        } else if (mVar.f17434q && i11 == mVar.f17430m - 1) {
            bVar = cVar.f10161e;
        } else if (mVar.f17435r) {
            if (i10 % 2 != 0) {
                bVar = cVar.f10159b;
            } else if (mVar.f17436s && i11 % 2 == 0) {
                bVar = cVar.f10160c;
            } else {
                bVar = null;
            }
        } else if (mVar.f17436s && i11 % 2 == 0) {
            bVar = cVar.f10160c;
        } else {
            bVar = null;
        }
        return bVar == null ? cVar.f10158a : bVar;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0037  */
    /* JADX WARN: Code duplicated, block: B:31:0x0043  */
    private b getTableCellBorders_FirstRowFirstColumn(c cVar, int i10, int i11, m mVar) {
        b bVar;
        if (i10 == 0) {
            bVar = cVar.f10162f;
        } else if (mVar.f17432o && i10 == mVar.f17429l - 1) {
            bVar = cVar.f10163g;
        } else if (i11 == 0) {
            bVar = cVar.d;
        } else if (mVar.f17434q && i11 == mVar.f17430m - 1) {
            bVar = cVar.f10161e;
        } else if (mVar.f17435r) {
            if (i10 % 2 != 0) {
                bVar = cVar.f10159b;
            } else if (!mVar.f17436s || i11 % 2 == 0) {
                bVar = null;
            } else {
                bVar = cVar.f10160c;
            }
        } else if (!mVar.f17436s || i11 % 2 == 0) {
            bVar = null;
        } else {
            bVar = cVar.f10160c;
        }
        return bVar == null ? cVar.f10158a : bVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0039  */
    private b getTableCellBorders_NotFirstRowFirstColumn(c cVar, int i10, int i11, m mVar) {
        b bVar;
        if (mVar.f17432o && i10 == mVar.f17429l - 1) {
            bVar = cVar.f10163g;
        } else if (mVar.f17434q && i11 == mVar.f17430m - 1) {
            bVar = cVar.f10161e;
        } else if (mVar.f17435r) {
            if (i10 % 2 == 0) {
                bVar = cVar.f10159b;
            } else if (mVar.f17436s && i11 % 2 == 0) {
                bVar = cVar.f10160c;
            } else {
                bVar = null;
            }
        } else if (mVar.f17436s && i11 % 2 == 0) {
            bVar = cVar.f10160c;
        } else {
            bVar = null;
        }
        return bVar == null ? cVar.f10158a : bVar;
    }

    private int getTableCellBottomBorderColor(ZipPackage zipPackage, PackagePart packagePart, c2.c cVar, c cVar2, b bVar) {
        Element element;
        Element element2;
        try {
            a aVar = bVar.f10155a;
            if (aVar == null || (element = aVar.d) == null) {
                a aVar2 = cVar2.f10158a.f10155a;
                element2 = aVar2.d;
            } else {
                element2 = element;
            }
            return BackgroundReader.instance().getBackgroundColor(zipPackage, packagePart, cVar, element2, true);
        } catch (Exception unused) {
            return -16777216;
        }
    }

    private p1.b getTableCellFill(g gVar, ZipPackage zipPackage, PackagePart packagePart, c2.c cVar, c cVar2, b bVar) {
        try {
            Element element = bVar.f10156b;
            if (element == null) {
                element = cVar2.f10158a.f10156b;
            }
            return BackgroundReader.instance().processBackground(gVar, zipPackage, packagePart, cVar, element, true);
        } catch (Exception unused) {
            return null;
        }
    }

    private int getTableCellLeftBorderColor(ZipPackage zipPackage, PackagePart packagePart, c2.c cVar, c cVar2, b bVar) {
        Element element;
        Element element2;
        try {
            a aVar = bVar.f10155a;
            if (aVar == null || (element = aVar.f10152a) == null) {
                a aVar2 = cVar2.f10158a.f10155a;
                element2 = aVar2.f10152a;
            } else {
                element2 = element;
            }
            return BackgroundReader.instance().getBackgroundColor(zipPackage, packagePart, cVar, element2, true);
        } catch (Exception unused) {
            return -16777216;
        }
    }

    private int getTableCellRightBorderColor(ZipPackage zipPackage, PackagePart packagePart, c2.c cVar, c cVar2, b bVar) {
        Element element;
        Element element2;
        try {
            a aVar = bVar.f10155a;
            if (aVar == null || (element = aVar.f10154c) == null) {
                a aVar2 = cVar2.f10158a.f10155a;
                element2 = aVar2.f10154c;
            } else {
                element2 = element;
            }
            return BackgroundReader.instance().getBackgroundColor(zipPackage, packagePart, cVar, element2, true);
        } catch (Exception unused) {
            return -16777216;
        }
    }

    private int getTableCellTopBorderColor(ZipPackage zipPackage, PackagePart packagePart, c2.c cVar, c cVar2, b bVar) {
        Element element;
        Element element2;
        try {
            a aVar = bVar.f10155a;
            if (aVar == null || (element = aVar.f10153b) == null) {
                a aVar2 = cVar2.f10158a.f10155a;
                element2 = aVar2.f10153b;
            } else {
                element2 = element;
            }
            return BackgroundReader.instance().getBackgroundColor(zipPackage, packagePart, cVar, element2, true);
        } catch (Exception unused) {
            return -16777216;
        }
    }

    public static TableReader instance() {
        return kit;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0055 A[Catch: Exception -> 0x0068, TryCatch #0 {Exception -> 0x0068, blocks: (B:4:0x0006, B:6:0x000e, B:8:0x0014, B:10:0x002d, B:12:0x0035, B:16:0x0045, B:18:0x005c, B:17:0x0055), top: B:22:0x0006 }] */
    /* JADX WARN: Multi-variable type inference failed */
    private r1.c processLine(g gVar, ZipPackage zipPackage, PackagePart packagePart, c2.c cVar, c cVar2, Element element, int i10) {
        int iRound;
        p1.b bVarProcessBackground;
        int i11 = 1;
        boolean z10 = 0;
        if (element != null) {
            try {
                if (element.element("noFill") == null) {
                    if (element.attributeValue("w") != null) {
                        float f10 = Integer.parseInt(element.attributeValue("w"));
                        boolean z11 = x1.a.f18666a;
                        iRound = Math.round((f10 * 96.0f) / 914400.0f);
                    } else {
                        iRound = 1;
                    }
                    Element element2 = element.element("prstDash");
                    if (element2 == null || "solid".equalsIgnoreCase(element2.attributeValue("val"))) {
                        i11 = 0;
                    }
                    bVarProcessBackground = BackgroundReader.instance().processBackground(gVar, zipPackage, packagePart, cVar, element);
                    z10 = i11;
                    i11 = iRound;
                } else {
                    bVarProcessBackground = new p1.b();
                    bVarProcessBackground.d = i10;
                }
            } catch (Exception unused) {
                return null;
            }
        } else {
            bVarProcessBackground = new p1.b();
            bVarProcessBackground.d = i10;
        }
        r1.c cVar3 = new r1.c();
        cVar3.f15682b = bVarProcessBackground;
        cVar3.f15680a = i11;
        cVar3.f15683c = z10;
        return cVar3;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0249  */
    private void processTable(g gVar, ZipPackage zipPackage, PackagePart packagePart, c2.c cVar, List<Element> list, Rectangle rectangle, m mVar, int[] iArr, int[] iArr2, c cVar2) {
        int i10;
        Iterator<Element> it;
        Element element;
        androidx.appcompat.widget.wps.java.awt.a aVar;
        Element element2;
        l lVar;
        b bVar;
        r1.c cVarProcessLine;
        Element element3;
        p1.b bVarProcessBackground;
        b bVar2;
        b bVar3;
        Iterator<Element> it2 = list.iterator();
        int i11 = 0;
        while (it2.hasNext()) {
            int i12 = 0;
            for (Element element4 : it2.next().elements("tc")) {
                if (element4.attribute("hMerge") == null && element4.attribute("vMerge") == null) {
                    l lVar2 = new l();
                    androidx.appcompat.widget.wps.java.awt.a aVar2 = new androidx.appcompat.widget.wps.java.awt.a(rectangle.x, rectangle.f2535y);
                    for (int i13 = 0; i13 < i12; i13++) {
                        aVar2.f2536a += iArr[i13];
                    }
                    for (int i14 = 0; i14 < i11; i14++) {
                        aVar2.f2537b += iArr2[i14];
                    }
                    int i15 = iArr[i12];
                    int i16 = iArr2[i11];
                    if (element4.attribute("rowSpan") != null) {
                        int i17 = Integer.parseInt(element4.attributeValue("rowSpan"));
                        for (int i18 = 1; i18 < i17; i18++) {
                            i16 += iArr2[i11 + i18];
                        }
                    }
                    if (element4.attribute("gridSpan") != null) {
                        int i19 = Integer.parseInt(element4.attributeValue("gridSpan"));
                        for (int i20 = 1; i20 < i19; i20++) {
                            i15 += iArr[i12 + i20];
                        }
                    }
                    aVar2.f2538c = i15;
                    aVar2.d = i16;
                    lVar2.f17426f = aVar2;
                    b tableCellBorders = getTableCellBorders(cVar2, i11, i12, mVar);
                    Element element5 = element4.element("tcPr");
                    if (element5 != null) {
                        element = element5;
                        bVar = tableCellBorders;
                        aVar = aVar2;
                        it = it2;
                        lVar = lVar2;
                        element2 = element4;
                        i10 = i12;
                        lVar.f17422a = processLine(gVar, zipPackage, packagePart, cVar, cVar2, element5.element("lnL"), getTableCellLeftBorderColor(zipPackage, packagePart, cVar, cVar2, bVar));
                        lVar.f17423b = processLine(gVar, zipPackage, packagePart, cVar, cVar2, element.element("lnR"), getTableCellRightBorderColor(zipPackage, packagePart, cVar, cVar2, bVar));
                        lVar.f17424c = processLine(gVar, zipPackage, packagePart, cVar, cVar2, element.element("lnT"), getTableCellTopBorderColor(zipPackage, packagePart, cVar, cVar2, bVar));
                        element3 = element.element("lnB");
                    } else {
                        element = element5;
                        aVar = aVar2;
                        element2 = element4;
                        i10 = i12;
                        it = it2;
                        lVar = lVar2;
                        if (tableCellBorders != null) {
                            bVar = tableCellBorders;
                            lVar.f17422a = processLine(gVar, zipPackage, packagePart, cVar, cVar2, null, getTableCellLeftBorderColor(zipPackage, packagePart, cVar, cVar2, tableCellBorders));
                            lVar.f17423b = processLine(gVar, zipPackage, packagePart, cVar, cVar2, null, getTableCellRightBorderColor(zipPackage, packagePart, cVar, cVar2, bVar));
                            lVar.f17424c = processLine(gVar, zipPackage, packagePart, cVar, cVar2, null, getTableCellTopBorderColor(zipPackage, packagePart, cVar, cVar2, bVar));
                            element3 = null;
                        } else {
                            bVar = tableCellBorders;
                            cVarProcessLine = processLine(gVar, zipPackage, packagePart, cVar, cVar2, null, -16777216);
                            lVar.f17422a = cVarProcessLine;
                            lVar.f17423b = cVarProcessLine;
                            lVar.f17424c = cVarProcessLine;
                        }
                        lVar.d = cVarProcessLine;
                        bVarProcessBackground = BackgroundReader.instance().processBackground(gVar, zipPackage, packagePart, cVar, element);
                        bVar2 = bVar;
                        if (bVarProcessBackground == null && bVar2 != null) {
                            bVarProcessBackground = getTableCellFill(gVar, zipPackage, packagePart, cVar, cVar2, bVar2);
                        }
                        lVar.f17427g = bVarProcessBackground;
                        n nVar = new n();
                        Rectangle rectangle2 = new Rectangle((int) aVar.f2536a, (int) aVar.f2537b, (int) aVar.f2538c, (int) aVar.d);
                        nVar.d = rectangle2;
                        if (cVar2 == null && (bVar2 == null || bVar2.f10157c == null)) {
                            bVar3 = cVar2.f10158a;
                        } else {
                            bVar3 = bVar2;
                        }
                        processCellSection(gVar, cVar, nVar, rectangle2, element2, bVar3);
                        lVar.f17425e = nVar;
                        mVar.f17428k[(iArr.length * i11) + i10] = lVar;
                    }
                    cVarProcessLine = processLine(gVar, zipPackage, packagePart, cVar, cVar2, element3, getTableCellBottomBorderColor(zipPackage, packagePart, cVar, cVar2, bVar));
                    lVar.d = cVarProcessLine;
                    bVarProcessBackground = BackgroundReader.instance().processBackground(gVar, zipPackage, packagePart, cVar, element);
                    bVar2 = bVar;
                    if (bVarProcessBackground == null) {
                        bVarProcessBackground = getTableCellFill(gVar, zipPackage, packagePart, cVar, cVar2, bVar2);
                    }
                    lVar.f17427g = bVarProcessBackground;
                    n nVar2 = new n();
                    Rectangle rectangle3 = new Rectangle((int) aVar.f2536a, (int) aVar.f2537b, (int) aVar.f2538c, (int) aVar.d);
                    nVar2.d = rectangle3;
                    if (cVar2 == null) {
                        bVar3 = bVar2;
                    } else {
                        bVar3 = bVar2;
                    }
                    processCellSection(gVar, cVar, nVar2, rectangle3, element2, bVar3);
                    lVar.f17425e = nVar2;
                    mVar.f17428k[(iArr.length * i11) + i10] = lVar;
                } else {
                    i10 = i12;
                    it = it2;
                }
                i12 = i10 + 1;
                rectangle = rectangle;
                it2 = it;
            }
            i11++;
        }
    }

    public m getTable(g gVar, ZipPackage zipPackage, PackagePart packagePart, d dVar, c2.c cVar, Element element, Rectangle rectangle) {
        RunAttr.instance().setTable(true);
        Element element2 = element.element("tblGrid");
        m mVar = null;
        cVar = null;
        cVar = null;
        c cVar2 = null;
        if (element2 != null) {
            List listElements = element2.elements("gridCol");
            int size = listElements.size();
            int[] iArr = new int[size];
            Iterator it = listElements.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                float f10 = Integer.parseInt(((Element) it.next()).attributeValue("w"));
                boolean z10 = x1.a.f18666a;
                int i11 = (int) ((f10 * 96.0f) / 914400.0f);
                int i12 = i10 + 1;
                if (i11 > 0) {
                    iArr[i10] = i11;
                } else {
                    iArr[i10] = (int) (x1.a.f18670f * 100.0f);
                }
                i10 = i12;
            }
            List listElements2 = element.elements("tr");
            int size2 = listElements2.size();
            int[] iArr2 = new int[size2];
            Iterator<Element> it2 = listElements2.iterator();
            int i13 = 0;
            while (it2.hasNext()) {
                float f11 = Integer.parseInt(it2.next().attributeValue(ADRequestList.ORDER_H));
                boolean z11 = x1.a.f18666a;
                int i14 = (int) ((f11 * 96.0f) / 914400.0f);
                int i15 = i13 + 1;
                if (i14 > 0) {
                    iArr2[i13] = i14;
                } else {
                    iArr2[i13] = (int) (x1.a.f18670f * 40.0f);
                }
                i13 = i15;
            }
            m mVar2 = new m(size2, size);
            Element element3 = element.element("tblPr");
            Element element4 = element3.element("tableStyleId");
            if (element4 != null) {
                String text = element4.getText();
                HashMap map = dVar.f4843f;
                if (map != null && text != null) {
                    cVar2 = (c) map.get(text);
                }
                mVar2.f17431n = "1".equalsIgnoreCase(element3.attributeValue("firstRow"));
                mVar2.f17432o = "1".equalsIgnoreCase(element3.attributeValue("lastRow"));
                mVar2.f17433p = "1".equalsIgnoreCase(element3.attributeValue("firstCol"));
                mVar2.f17434q = "1".equalsIgnoreCase(element3.attributeValue("lastCol"));
                mVar2.f17435r = "1".equalsIgnoreCase(element3.attributeValue("bandRow"));
                mVar2.f17436s = "1".equalsIgnoreCase(element3.attributeValue("bandCol"));
            }
            processTable(gVar, zipPackage, packagePart, cVar, listElements2, rectangle, mVar2, iArr, iArr2, cVar2);
            mVar = mVar2;
        }
        RunAttr.instance().setTable(false);
        return mVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0110  */
    /* JADX WARN: Code duplicated, block: B:37:0x0112  */
    public void processCellSection(g gVar, c2.c cVar, n nVar, Rectangle rectangle, Element element, b bVar) {
        int i10;
        k kVar = new k();
        kVar.f12264a = 0L;
        nVar.f17438l = kVar;
        e eVar = kVar.f12266c;
        float f10 = rectangle.width;
        float f11 = x1.a.f18673i;
        ((i2.b) eVar).e((short) 8192, (int) (f10 * f11));
        ((i2.b) eVar).e((short) 8193, (int) (rectangle.height * f11));
        Element element2 = element.element("txBody");
        if (element2 != null) {
            SectionAttr.instance().setSectionAttribute(element2.element("bodyPr"), eVar, null, null, true);
            Element element3 = element.element("tcPr");
            if (element3 != null) {
                int iA = element3.attributeValue("marL") != null ? (int) a.a.a(Integer.parseInt(element3.attributeValue("marL")), 96.0f, 914400.0f, f11) : 144;
                int iA2 = element3.attributeValue("marT") != null ? (int) a.a.a(Integer.parseInt(element3.attributeValue("marT")), 96.0f, 914400.0f, f11) : 72;
                int iA3 = element3.attributeValue("marR") != null ? (int) a.a.a(Integer.parseInt(element3.attributeValue("marR")), 96.0f, 914400.0f, f11) : 144;
                int iA4 = element3.attributeValue("marB") != null ? (int) a.a.a(Integer.parseInt(element3.attributeValue("marB")), 96.0f, 914400.0f, f11) : 72;
                ((i2.b) eVar).e((short) 8196, iA2);
                ((i2.b) eVar).e((short) 8197, iA4);
                ((i2.b) eVar).e((short) 8194, iA);
                ((i2.b) eVar).e((short) 8195, iA3);
                String strAttributeValue = element3.attributeValue("anchor");
                if (strAttributeValue != null) {
                    if (strAttributeValue.equals("t")) {
                        i10 = 0;
                    } else if (strAttributeValue.equals("ctr")) {
                        i10 = 1;
                    } else if (strAttributeValue.equals("b")) {
                        i10 = 2;
                    } else if (strAttributeValue.equals("just") || strAttributeValue.equals("dist")) {
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    ((i2.b) eVar).e((short) 8198, i10);
                }
                String strAttributeValue2 = element3.attributeValue("anchorCtr");
                if (strAttributeValue2 != null && strAttributeValue2.equals("1")) {
                    ((i2.b) eVar).e((short) 8201, 1);
                }
            }
            Element element4 = element2.element("bodyPr");
            if (element4 != null) {
                String strAttributeValue3 = element4.attributeValue("wrap");
                nVar.f17437k = strAttributeValue3 == null || "square".equalsIgnoreCase(strAttributeValue3);
            }
            kVar.f12265b = processParagraph(gVar, cVar, kVar, element2, bVar);
        }
    }

    public int processParagraph(g gVar, c2.c cVar, k kVar, Element element, b bVar) {
        Element element2;
        String strAttributeValue;
        Element element3 = element.element("bodyPr");
        int i10 = (element3 == null || (element2 = element3.element("normAutofit")) == null || element2.attribute("lnSpcReduction") == null || (strAttributeValue = element2.attributeValue("lnSpcReduction")) == null || strAttributeValue.length() <= 0) ? 0 : Integer.parseInt(strAttributeValue);
        List listElements = element.elements("p");
        int iProcessRun = 0;
        for (int i11 = 0; i11 < listElements.size(); i11++) {
            Element element4 = (Element) listElements.get(i11);
            i iVar = new i();
            iVar.f12264a = iProcessRun;
            ParaAttr.instance().setParaAttribute(gVar, element4.element("pPr"), iVar.f12266c, null, -1, -1, i10, true, false);
            iProcessRun = RunAttr.instance().processRun(cVar, iVar, element4, bVar != null ? bVar.f10157c : null, iProcessRun, 100, -1);
            ParaAttr.instance().processParaWithPct(element4.element("pPr"), iVar.f12266c);
            if (i11 == 0) {
                ((i2.b) iVar.f12266c).e((short) 4100, 0);
            } else if (i11 == listElements.size() - 1) {
                ((i2.b) iVar.f12266c).e((short) 4101, 0);
            }
            iVar.f12265b = iProcessRun;
            kVar.a(iVar);
        }
        return iProcessRun;
    }
}
