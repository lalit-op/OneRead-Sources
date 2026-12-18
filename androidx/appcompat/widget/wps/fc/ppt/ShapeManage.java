package androidx.appcompat.widget.wps.fc.ppt;

import a.m;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationship;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationshipTypes;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ZipPackage;
import androidx.appcompat.widget.wps.fc.ppt.attribute.ParaAttr;
import androidx.appcompat.widget.wps.fc.ppt.attribute.RunAttr;
import androidx.appcompat.widget.wps.fc.ppt.attribute.SectionAttr;
import androidx.appcompat.widget.wps.fc.ppt.reader.BackgroundReader;
import androidx.appcompat.widget.wps.fc.ppt.reader.PictureReader;
import androidx.appcompat.widget.wps.fc.ppt.reader.ReaderKit;
import androidx.appcompat.widget.wps.fc.ppt.reader.TableReader;
import androidx.appcompat.widget.wps.fc.xls.Reader.drawing.ChartReader;
import androidx.appcompat.widget.wps.java.awt.Rectangle;
import androidx.appcompat.widget.wps.system.g;
import c2.c;
import c2.d;
import c2.f;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p1.b;
import rb.a;
import w1.e;
import w1.h;
import w1.i;
import w1.k;
import w1.n;

/* JADX INFO: loaded from: classes.dex */
public class ShapeManage {
    private static ShapeManage kit = new ShapeManage();

    private b getBackgrouond(g gVar, ZipPackage zipPackage, PackagePart packagePart, d dVar, c cVar, c2.b bVar, f fVar, Element element, int i10, byte b10, String str, int i11) {
        b bVarProcessBackground;
        int i12;
        int i13;
        String strAttributeValue;
        boolean z10 = true;
        if (element.attribute("useBgFill") != null && (strAttributeValue = element.attributeValue("useBgFill")) != null && strAttributeValue.length() > 0 && "1".equals(strAttributeValue)) {
            b bVar2 = fVar.f4854h;
            if (bVar2 == null) {
                if (bVar != null) {
                    bVar2 = bVar.f4825a;
                }
                if (bVar2 == null && cVar != null) {
                    bVar2 = cVar.f4831a;
                }
            }
            if (bVar2 != null) {
                bVar2.f15136a = true;
            }
            return bVar2;
        }
        Element element2 = element.element("spPr");
        String name = element.getName();
        if (element2.element("noFill") != null || name.equals("cxnSp") || ((bVarProcessBackground = BackgroundReader.instance().processBackground(gVar, zipPackage, packagePart, cVar, element2)) == null && i11 != 19 && i11 != 185 && i11 != 85 && i11 != 86 && i11 != 186 && i11 != 87 && i11 != 88 && i11 != 233 && (bVarProcessBackground = BackgroundReader.instance().processBackground(gVar, zipPackage, packagePart, cVar, element.element("style"))) != null && bVarProcessBackground.f15138c == 0 && (bVarProcessBackground.d & 16777215) == 0)) {
            bVarProcessBackground = null;
        }
        if (bVarProcessBackground == null && b10 == 2) {
            if (!"title".equals(str) && !"ctrTitle".equals(str) && !"subTitle".equals(str) && !"body".equals(str)) {
                z10 = false;
            }
            if (z10 && bVar != null && (i13 = bVar.f4829f) >= 0 && i10 >= 0) {
                f fVarC = dVar.c(i13);
                HashMap map = bVar.f4828e;
                Integer num = map != null ? (Integer) map.get(Integer.valueOf(i10)) : null;
                if (num != null) {
                    ArrayList arrayList = fVarC.f4851e;
                    w1.g[] gVarArr = (w1.g[]) arrayList.toArray(new w1.g[arrayList.size()]);
                    for (int i14 = 0; i14 < gVarArr.length; i14++) {
                        if (num.intValue() == gVarArr[i14].c()) {
                            w1.g gVar2 = gVarArr[i14];
                            if (gVar2 instanceof e) {
                                bVarProcessBackground = ((e) gVar2).f17400c;
                                break;
                            }
                        }
                    }
                }
            }
        }
        if (bVarProcessBackground != null || b10 != 2 || cVar == null || (i12 = cVar.f4838i) < 0 || i10 < 0) {
            return bVarProcessBackground;
        }
        ArrayList arrayList2 = dVar.c(i12).f4851e;
        w1.g[] gVarArr2 = (w1.g[]) arrayList2.toArray(new w1.g[arrayList2.size()]);
        HashMap map2 = cVar.f4834e;
        if ((map2 != null ? (Integer) map2.get(Integer.valueOf(i10)) : null) == null) {
            return bVarProcessBackground;
        }
        HashMap map3 = cVar.f4834e;
        Integer num2 = map3 != null ? (Integer) map3.get(Integer.valueOf(i10)) : null;
        if (num2 == null) {
            return bVarProcessBackground;
        }
        for (int i15 = 0; i15 < gVarArr2.length; i15++) {
            if (num2.intValue() == gVarArr2[i15].c()) {
                w1.g gVar3 = gVarArr2[i15];
                if (gVar3 instanceof e) {
                    return ((e) gVar3).f17400c;
                }
            }
        }
        return bVarProcessBackground;
    }

    public static ShapeManage instance() {
        return kit;
    }

    private boolean isRect(String str, int i10) {
        return (str != null && (str.contains("Title") || str.contains("title") || str.contains("ctrTitle") || str.contains("subTitle") || str.contains("body") || str.contains("body") || str.contains("half") || str.contains("dt") || str.contains("ftr") || str.contains("sldNum"))) || i10 > 0;
    }

    private void processGrpRotation(w1.g gVar, w1.g gVar2, Element element) {
        ReaderKit.instance().processRotation(element, gVar2);
    }

    private Rectangle processGrpSpRect(w1.f fVar, Rectangle rectangle) {
        if (fVar != null) {
            rectangle.x += fVar.f17414k;
            rectangle.f2535y += fVar.f17415l;
        }
        return rectangle;
    }

    private void processSmartArt(f fVar, Element element, Rectangle rectangle) {
        if (element != null) {
            try {
                String strAttributeValue = element.element("relIds").attributeValue("dm");
                int i10 = Integer.parseInt(strAttributeValue.substring(3));
                HashMap map = fVar.f4858l;
                k kVar = map != null ? (k) map.remove(strAttributeValue) : null;
                if (kVar != null) {
                    kVar.d = rectangle;
                    for (w1.g gVar : kVar.n()) {
                        gVar.k(i10);
                    }
                    fVar.c(kVar);
                }
            } catch (Exception unused) {
            }
        }
    }

    public i addPicture(g gVar, PackagePart packagePart, f fVar, int i10, Rectangle rectangle, Element element, w1.f fVar2, v1.b bVar) {
        if (packagePart == null) {
            return null;
        }
        i iVar = new i();
        iVar.f17419k = gVar.c().g().c(packagePart);
        iVar.d = rectangle;
        processGrpRotation(fVar2, iVar, element);
        iVar.f17399b = i10;
        iVar.f17420l = bVar;
        if (fVar2 == null) {
            fVar.c(iVar);
            return iVar;
        }
        fVar2.n(iVar);
        return iVar;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00aa  */
    public w1.b processAutoShape(g gVar, ZipPackage zipPackage, PackagePart packagePart, d dVar, c cVar, c2.b bVar, f fVar, Element element, int i10, int i11, Rectangle rectangle, boolean z10, w1.f fVar2, byte b10, String str, boolean z11) {
        int i12;
        Float[] fArr;
        byte b11;
        byte b12;
        Float[] fArr2;
        String strAttributeValue;
        Element element2 = element.element("spPr");
        if (element2 != null) {
            String placeholderName = ReaderKit.instance().getPlaceholderName(element);
            boolean z12 = false;
            int iX = element.getName().equals("cxnSp") ? 32 : (z10 || placeholderName.contains("Text Box") || placeholderName.contains("TextBox")) ? 1 : 0;
            Element element3 = element2.element("prstGeom");
            if (element3 != null) {
                if (element3.attribute("prst") != null && (strAttributeValue = element3.attributeValue("prst")) != null && strAttributeValue.length() > 0) {
                    iX = fd.b.x(strAttributeValue);
                }
                Element element4 = element3.element("avLst");
                if (element4 != null) {
                    List listElements = element4.elements("gd");
                    if (listElements.size() > 0) {
                        fArr2 = new Float[listElements.size()];
                        for (int i13 = 0; i13 < listElements.size(); i13++) {
                            fArr2[i13] = Float.valueOf(Float.parseFloat(((Element) listElements.get(i13)).attributeValue("fmla").substring(4)) / 100000.0f);
                        }
                    } else {
                        fArr2 = null;
                    }
                } else {
                    fArr2 = null;
                }
                i12 = iX;
                fArr = fArr2;
            } else if (element2.element("custGeom") != null) {
                fArr = null;
                i12 = UnknownRecord.BITMAP_00E9;
            } else if (z10) {
                fArr = null;
                i12 = 1;
            } else {
                i12 = iX;
                fArr = null;
            }
            Float[] fArr3 = fArr;
            int i14 = i12;
            b backgrouond = getBackgrouond(gVar, zipPackage, packagePart, dVar, cVar, bVar, fVar, element, i11, b10, str, i14);
            r1.c cVarU = a.u(gVar, zipPackage, packagePart, cVar, element);
            Element element5 = element2.element("ln");
            Element element6 = element.element("style");
            if (element5 == null ? !(element6 == null || element6.element("lnRef") == null) : element5.element("noFill") == null) {
                z12 = true;
            }
            if (i14 == 20 || i14 == 32 || i14 == 33 || i14 == 34 || i14 == 37 || i14 == 38 || i14 == 39 || i14 == 40) {
                if (!z12) {
                    return null;
                }
                h hVar = new h();
                hVar.f17411k = i14;
                hVar.d = rectangle;
                hVar.f17399b = i10;
                hVar.f17404h = z11;
                hVar.f17412l = fArr3;
                hVar.f17405i = cVarU;
                if (element5 != null) {
                    Element element7 = element5.element("headEnd");
                    if (element7 != null && element7.attribute("type") != null && (b12 = w1.d.b(element7.attributeValue("type"))) != 0) {
                        hVar.o(b12, w1.d.a(element7.attributeValue("w")), w1.d.a(element7.attributeValue("len")));
                    }
                    Element element8 = element5.element("tailEnd");
                    if (element8 != null && element8.attribute("type") != null && (b11 = w1.d.b(element8.attributeValue("type"))) != 0) {
                        hVar.n(b11, w1.d.a(element8.attributeValue("w")), w1.d.a(element8.attributeValue("len")));
                    }
                }
                return hVar;
            }
            if (i14 == 233) {
                w1.c cVar2 = new w1.c();
                m.m0(cVar2, element, backgrouond, z12, cVarU != null ? cVarU.f15682b : null, element5, rectangle);
                cVar2.f17411k = i14;
                cVar2.f17399b = i10;
                processGrpRotation(fVar2, cVar2, element2);
                cVar2.f17404h = z11;
                cVar2.f17405i = cVarU;
                return cVar2;
            }
            if (backgrouond != null || cVarU != null) {
                e eVar = new e(i14);
                eVar.d = rectangle;
                eVar.f17399b = i10;
                eVar.f17404h = z11;
                if (backgrouond != null) {
                    eVar.f17400c = backgrouond;
                }
                if (cVarU != null) {
                    eVar.f17405i = cVarU;
                }
                eVar.f17412l = fArr3;
                return eVar;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:21:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0079  */
    /* JADX WARN: Code duplicated, block: B:24:0x007d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    /* JADX WARN: Code duplicated, block: B:27:0x0094  */
    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00da  */
    /* JADX WARN: Code duplicated, block: B:42:0x00de A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:59:0x0111  */
    /* JADX WARN: Code duplicated, block: B:63:0x0126  */
    /* JADX WARN: Code duplicated, block: B:65:0x012c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0135  */
    /* JADX WARN: Code duplicated, block: B:71:0x016e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0174  */
    /* JADX WARN: Code duplicated, block: B:74:0x0178  */
    /* JADX WARN: Code duplicated, block: B:76:0x018d  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a1 A[ADDED_TO_REGION] */
    public int processAutoShapeAndTextShape(g gVar, ZipPackage zipPackage, PackagePart packagePart, d dVar, c cVar, c2.b bVar, c2.g gVar2, f fVar, byte b10, Element element, w1.f fVar2, float f10, float f11, boolean z10) {
        String str;
        int i10;
        Element element2;
        Rectangle rectangleA;
        Rectangle rectangleProcessGrpSpRect;
        boolean z11;
        String str2;
        Rectangle rectangle;
        int i11;
        int i12;
        w1.b bVarProcessAutoShape;
        ShapeManage shapeManage;
        Element element3;
        w1.f fVar3;
        String str3;
        int i13;
        Element element4;
        String str4;
        int i14;
        i2.e eVarB;
        n nVar;
        boolean z12;
        Element element5 = element.element("nvSpPr");
        if (element5 == null) {
            element5 = element.element("nvCxnSpPr");
        }
        int i15 = Integer.parseInt(element5.element("cNvPr").attributeValue(FacebookMediationAdapter.KEY_ID));
        String placeholderType = ReaderKit.instance().getPlaceholderType(element);
        int placeholderIdx = ReaderKit.instance().getPlaceholderIdx(element);
        if (b10 != 1) {
            if (placeholderType == null && cVar != null && placeholderIdx >= 0) {
                HashMap map = bVar.d;
                if (map != null) {
                    placeholderType = (String) map.get(Integer.valueOf(placeholderIdx));
                } else {
                    str = null;
                }
            }
            if (m.i0(str)) {
                i10 = ((b10 != 0 || b10 == 1) && ReaderKit.instance().isUserDrawn(element)) ? 0 : -1;
                element2 = element.element("spPr");
                if (element2 != null) {
                    rectangleA = ReaderKit.instance().getShapeAnchor(element2.element("xfrm"), f10, f11);
                } else {
                    rectangleA = null;
                }
                if (rectangleA == null && bVar != null && (rectangleA = bVar.a(placeholderIdx, str)) == null && cVar != null) {
                    rectangleA = cVar.a(placeholderIdx, str);
                }
                if (rectangleA != null) {
                    return i15;
                }
                rectangleProcessGrpSpRect = processGrpSpRect(fVar2, rectangleA);
                if (z10) {
                    boolean zIsRect = isRect(str, placeholderIdx);
                    if (z10 && m.i0(str)) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    str2 = str;
                    rectangle = rectangleProcessGrpSpRect;
                    i11 = placeholderIdx;
                    i12 = i15;
                    bVarProcessAutoShape = processAutoShape(gVar, zipPackage, packagePart, dVar, cVar, bVar, fVar, element, i12, i11, rectangle, zIsRect, fVar2, b10, str2, z11);
                } else {
                    if (!z10) {
                        if (!"dt".equals(str) || "ftr".equals(str) || "sldNum".equals(str)) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (!z12) {
                            boolean zIsRect2 = isRect(str, placeholderIdx);
                            if (z10) {
                                z11 = false;
                            } else {
                                z11 = false;
                            }
                            str2 = str;
                            rectangle = rectangleProcessGrpSpRect;
                            i11 = placeholderIdx;
                            i12 = i15;
                            bVarProcessAutoShape = processAutoShape(gVar, zipPackage, packagePart, dVar, cVar, bVar, fVar, element, i12, i11, rectangle, zIsRect2, fVar2, b10, str2, z11);
                        }
                    }
                    str2 = str;
                    rectangle = rectangleProcessGrpSpRect;
                    i11 = placeholderIdx;
                    i12 = i15;
                    bVarProcessAutoShape = null;
                }
                if (bVarProcessAutoShape != null) {
                    fVar3 = fVar2;
                    if (fVar3 == null) {
                        fVar.c(bVarProcessAutoShape);
                    } else {
                        fVar3.n(bVarProcessAutoShape);
                    }
                    i13 = i10;
                    bVarProcessAutoShape.f17406j = i13;
                    element3 = element;
                    str3 = "spPr";
                    shapeManage = this;
                    shapeManage.processGrpRotation(fVar3, bVarProcessAutoShape, element3.element(str3));
                } else {
                    shapeManage = this;
                    element3 = element;
                    fVar3 = fVar2;
                    str3 = r3;
                    i13 = i10;
                }
                element4 = element3.element("txBody");
                if (element4 != null || !z10) {
                    return i12;
                }
                n nVar2 = new n();
                Rectangle rectangle2 = rectangle;
                nVar2.d = rectangle2;
                nVar2.f17406j = i13;
                int i16 = i12;
                nVar2.f17399b = i16;
                i2.k kVar = new i2.k();
                kVar.f12264a = 0L;
                nVar2.f17438l = kVar;
                i2.e eVar = kVar.f12266c;
                float f12 = rectangle2.width;
                float f13 = x1.a.f18673i;
                i2.b bVar2 = (i2.b) eVar;
                bVar2.e((short) 8192, (int) (f12 * f13));
                bVar2.e((short) 8193, (int) (rectangle2.height * f13));
                if (bVar != null) {
                    str4 = str2;
                    i14 = i11;
                    eVarB = bVar.b(i14, str4);
                } else {
                    str4 = str2;
                    i14 = i11;
                    eVarB = null;
                }
                SectionAttr.instance().setSectionAttribute(element4.element("bodyPr"), eVar, eVarB, cVar != 0 ? cVar.b(i14, str4) : null, false);
                w1.b bVar3 = bVarProcessAutoShape;
                kVar.f12265b = ParaAttr.instance().processParagraph(gVar, cVar, bVar, gVar2, kVar, element3.element("style"), element4, str4, i14);
                i2.k kVar2 = nVar2.f17438l;
                if (kVar2 == null || kVar2.getText() == null || nVar2.f17438l.getText().length() <= 0 || "\n".equals(nVar2.f17438l.getText())) {
                    nVar = nVar2;
                    if (bVar3 != null) {
                        shapeManage.processGrpRotation(fVar3, bVar3, element3.element(str3));
                    }
                } else {
                    shapeManage.processGrpRotation(fVar3, nVar2, element3.element(str3));
                    if (fVar3 == null) {
                        nVar = nVar2;
                        fVar.c(nVar);
                    } else {
                        nVar = nVar2;
                        fVar3.n(nVar);
                    }
                }
                Element element6 = element4.element("bodyPr");
                if (element6 == null) {
                    return i16;
                }
                String strAttributeValue = element6.attributeValue("wrap");
                nVar.f17437k = strAttributeValue == null || "square".equalsIgnoreCase(strAttributeValue);
                return i16;
            }
            if (b10 == 0) {
                if (cVar.f4834e == null) {
                    cVar.f4834e = new HashMap();
                }
                cVar.f4834e.put(Integer.valueOf(placeholderIdx), Integer.valueOf(placeholderIdx));
            } else if (b10 == 1) {
                if (bVar.f4828e == null) {
                    bVar.f4828e = new HashMap();
                }
                bVar.f4828e.put(Integer.valueOf(placeholderIdx), Integer.valueOf(i15));
            }
            element2 = element.element("spPr");
            if (element2 != null) {
                rectangleA = ReaderKit.instance().getShapeAnchor(element2.element("xfrm"), f10, f11);
            } else {
                rectangleA = null;
            }
            if (rectangleA == null) {
                rectangleA = cVar.a(placeholderIdx, str);
            }
            if (rectangleA != null) {
                return i15;
            }
            rectangleProcessGrpSpRect = processGrpSpRect(fVar2, rectangleA);
            if (z10) {
                boolean zIsRect3 = isRect(str, placeholderIdx);
                if (z10) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                str2 = str;
                rectangle = rectangleProcessGrpSpRect;
                i11 = placeholderIdx;
                i12 = i15;
                bVarProcessAutoShape = processAutoShape(gVar, zipPackage, packagePart, dVar, cVar, bVar, fVar, element, i12, i11, rectangle, zIsRect3, fVar2, b10, str2, z11);
            } else {
                if (!z10) {
                    if ("dt".equals(str)) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    if (!z12) {
                        boolean zIsRect4 = isRect(str, placeholderIdx);
                        if (z10) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        str2 = str;
                        rectangle = rectangleProcessGrpSpRect;
                        i11 = placeholderIdx;
                        i12 = i15;
                        bVarProcessAutoShape = processAutoShape(gVar, zipPackage, packagePart, dVar, cVar, bVar, fVar, element, i12, i11, rectangle, zIsRect4, fVar2, b10, str2, z11);
                    }
                }
                str2 = str;
                rectangle = rectangleProcessGrpSpRect;
                i11 = placeholderIdx;
                i12 = i15;
                bVarProcessAutoShape = null;
            }
            if (bVarProcessAutoShape != null) {
                fVar3 = fVar2;
                if (fVar3 == null) {
                    fVar.c(bVarProcessAutoShape);
                } else {
                    fVar3.n(bVarProcessAutoShape);
                }
                i13 = i10;
                bVarProcessAutoShape.f17406j = i13;
                element3 = element;
                str3 = "spPr";
                shapeManage = this;
                shapeManage.processGrpRotation(fVar3, bVarProcessAutoShape, element3.element(str3));
            } else {
                shapeManage = this;
                element3 = element;
                fVar3 = fVar2;
                str3 = r3;
                i13 = i10;
            }
            element4 = element3.element("txBody");
            if (element4 != null) {
            }
            return i12;
        }
        if (bVar.d == null) {
            bVar.d = new HashMap();
        }
        bVar.d.put(Integer.valueOf(placeholderIdx), placeholderType);
        str = placeholderType;
        if (m.i0(str)) {
            if (b10 != 0) {
            }
            element2 = element.element("spPr");
            if (element2 != null) {
                rectangleA = ReaderKit.instance().getShapeAnchor(element2.element("xfrm"), f10, f11);
            } else {
                rectangleA = null;
            }
            if (rectangleA == null) {
                rectangleA = cVar.a(placeholderIdx, str);
            }
            if (rectangleA != null) {
                return i15;
            }
            rectangleProcessGrpSpRect = processGrpSpRect(fVar2, rectangleA);
            if (z10) {
                boolean zIsRect5 = isRect(str, placeholderIdx);
                if (z10) {
                    z11 = false;
                } else {
                    z11 = false;
                }
                str2 = str;
                rectangle = rectangleProcessGrpSpRect;
                i11 = placeholderIdx;
                i12 = i15;
                bVarProcessAutoShape = processAutoShape(gVar, zipPackage, packagePart, dVar, cVar, bVar, fVar, element, i12, i11, rectangle, zIsRect5, fVar2, b10, str2, z11);
            } else {
                if (!z10) {
                    if ("dt".equals(str)) {
                        z12 = true;
                    } else {
                        z12 = true;
                    }
                    if (!z12) {
                        boolean zIsRect6 = isRect(str, placeholderIdx);
                        if (z10) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        str2 = str;
                        rectangle = rectangleProcessGrpSpRect;
                        i11 = placeholderIdx;
                        i12 = i15;
                        bVarProcessAutoShape = processAutoShape(gVar, zipPackage, packagePart, dVar, cVar, bVar, fVar, element, i12, i11, rectangle, zIsRect6, fVar2, b10, str2, z11);
                    }
                }
                str2 = str;
                rectangle = rectangleProcessGrpSpRect;
                i11 = placeholderIdx;
                i12 = i15;
                bVarProcessAutoShape = null;
            }
            if (bVarProcessAutoShape != null) {
                fVar3 = fVar2;
                if (fVar3 == null) {
                    fVar.c(bVarProcessAutoShape);
                } else {
                    fVar3.n(bVarProcessAutoShape);
                }
                i13 = i10;
                bVarProcessAutoShape.f17406j = i13;
                element3 = element;
                str3 = "spPr";
                shapeManage = this;
                shapeManage.processGrpRotation(fVar3, bVarProcessAutoShape, element3.element(str3));
            } else {
                shapeManage = this;
                element3 = element;
                fVar3 = fVar2;
                str3 = r3;
                i13 = i10;
            }
            element4 = element3.element("txBody");
            if (element4 != null) {
            }
            return i12;
        }
        if (b10 == 0) {
            if (cVar.f4834e == null) {
                cVar.f4834e = new HashMap();
            }
            cVar.f4834e.put(Integer.valueOf(placeholderIdx), Integer.valueOf(placeholderIdx));
        } else if (b10 == 1) {
            if (bVar.f4828e == null) {
                bVar.f4828e = new HashMap();
            }
            bVar.f4828e.put(Integer.valueOf(placeholderIdx), Integer.valueOf(i15));
        }
        element2 = element.element("spPr");
        if (element2 != null) {
            rectangleA = ReaderKit.instance().getShapeAnchor(element2.element("xfrm"), f10, f11);
        } else {
            rectangleA = null;
        }
        if (rectangleA == null) {
            rectangleA = cVar.a(placeholderIdx, str);
        }
        if (rectangleA != null) {
            return i15;
        }
        rectangleProcessGrpSpRect = processGrpSpRect(fVar2, rectangleA);
        if (z10) {
            boolean zIsRect7 = isRect(str, placeholderIdx);
            if (z10) {
                z11 = false;
            } else {
                z11 = false;
            }
            str2 = str;
            rectangle = rectangleProcessGrpSpRect;
            i11 = placeholderIdx;
            i12 = i15;
            bVarProcessAutoShape = processAutoShape(gVar, zipPackage, packagePart, dVar, cVar, bVar, fVar, element, i12, i11, rectangle, zIsRect7, fVar2, b10, str2, z11);
        } else {
            if (!z10) {
                if ("dt".equals(str)) {
                    z12 = true;
                } else {
                    z12 = true;
                }
                if (!z12) {
                    boolean zIsRect8 = isRect(str, placeholderIdx);
                    if (z10) {
                        z11 = false;
                    } else {
                        z11 = false;
                    }
                    str2 = str;
                    rectangle = rectangleProcessGrpSpRect;
                    i11 = placeholderIdx;
                    i12 = i15;
                    bVarProcessAutoShape = processAutoShape(gVar, zipPackage, packagePart, dVar, cVar, bVar, fVar, element, i12, i11, rectangle, zIsRect8, fVar2, b10, str2, z11);
                }
            }
            str2 = str;
            rectangle = rectangleProcessGrpSpRect;
            i11 = placeholderIdx;
            i12 = i15;
            bVarProcessAutoShape = null;
        }
        if (bVarProcessAutoShape != null) {
            fVar3 = fVar2;
            if (fVar3 == null) {
                fVar.c(bVarProcessAutoShape);
            } else {
                fVar3.n(bVarProcessAutoShape);
            }
            i13 = i10;
            bVarProcessAutoShape.f17406j = i13;
            element3 = element;
            str3 = "spPr";
            shapeManage = this;
            shapeManage.processGrpRotation(fVar3, bVarProcessAutoShape, element3.element(str3));
        } else {
            shapeManage = this;
            element3 = element;
            fVar3 = fVar2;
            str3 = r3;
            i13 = i10;
        }
        element4 = element3.element("txBody");
        if (element4 != null) {
        }
        return i12;
    }

    public int processGraphicFrame(g gVar, ZipPackage zipPackage, PackagePart packagePart, d dVar, c cVar, c2.b bVar, f fVar, Element element, w1.f fVar2, float f10, float f11) throws IOException {
        Element element2;
        w1.b table;
        PackageRelationship relationship;
        Element element3;
        Element element4;
        Element element5;
        Element element6;
        Element element7 = element.element("nvGraphicFramePr");
        int i10 = (element7 == null || (element6 = element7.element("cNvPr")) == null) ? 0 : Integer.parseInt(element6.attributeValue(FacebookMediationAdapter.KEY_ID));
        Rectangle shapeAnchor = ReaderKit.instance().getShapeAnchor(element.element("xfrm"), f10, f11);
        if (shapeAnchor == null && bVar != null) {
            String placeholderType = ReaderKit.instance().getPlaceholderType(element);
            int placeholderIdx = ReaderKit.instance().getPlaceholderIdx(element);
            Rectangle rectangleA = bVar.a(placeholderIdx, placeholderType);
            shapeAnchor = (rectangleA != null || cVar == null) ? rectangleA : cVar.a(placeholderIdx, placeholderType);
        }
        if (shapeAnchor != null) {
            Rectangle rectangleProcessGrpSpRect = processGrpSpRect(fVar2, shapeAnchor);
            Element element8 = element.element("graphic");
            if (element8 != null && (element2 = element8.element("graphicData")) != null && element2.attribute("uri") != null) {
                String strAttributeValue = element2.attributeValue("uri");
                if (strAttributeValue.equals(PackageRelationshipTypes.OLE_TYPE)) {
                    Element element9 = element2.element("oleObj");
                    if (element9 == null) {
                        Element element10 = element2.element("AlternateContent");
                        if (element10 != null && (element3 = element10.element("Fallback")) != null && (element4 = element3.element("oleObj")) != null && (element5 = element4.element("pic")) != null) {
                            processPicture(gVar, zipPackage, packagePart, cVar, bVar, fVar, element5, fVar2, f10, f11);
                        }
                    } else if (element9.attribute("spid") != null) {
                        addPicture(gVar, PictureReader.instance().getOLEPart(zipPackage, packagePart, element9.attributeValue("spid"), Boolean.FALSE), fVar, i10, rectangleProcessGrpSpRect, element.element("spPr"), fVar2, null);
                    }
                } else if (strAttributeValue.equals(PackageRelationshipTypes.CHART_TYPE)) {
                    Element element11 = element2.element("chart");
                    if (element11 != null && element11.attribute(FacebookMediationAdapter.KEY_ID) != null && (relationship = packagePart.getRelationship(element11.attributeValue(FacebookMediationAdapter.KEY_ID))) != null) {
                        c3.a aVar = ChartReader.instance().read(gVar, zipPackage, zipPackage.getPart(relationship.getTargetURI()), cVar.f4832b, (byte) 2);
                        if (aVar != null) {
                            w1.a aVar2 = new w1.a();
                            aVar2.f17397k = aVar;
                            aVar2.d = rectangleProcessGrpSpRect;
                            aVar2.f17399b = i10;
                            fVar.c(aVar2);
                        }
                    }
                } else if (strAttributeValue.equals(PackageRelationshipTypes.TABLE_TYPE)) {
                    Element element12 = element2.element("tbl");
                    if (element12 != null && element12.element("tblPr") != null && (table = TableReader.instance().getTable(gVar, zipPackage, packagePart, dVar, cVar, element12, rectangleProcessGrpSpRect)) != null) {
                        table.d = rectangleProcessGrpSpRect;
                        table.f17399b = i10;
                        fVar.c(table);
                    }
                } else if (strAttributeValue.equals(PackageRelationshipTypes.DIAGRAM_TYPE)) {
                    processSmartArt(fVar, element2, rectangleProcessGrpSpRect);
                }
            }
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00e4  */
    public int processPicture(g gVar, ZipPackage zipPackage, PackagePart packagePart, c cVar, c2.b bVar, f fVar, Element element, w1.f fVar2, float f10, float f11) {
        Element element2;
        String strAttributeValue;
        Element element3;
        Element element4;
        Element element5;
        Element element6;
        Element element7 = element.element("nvPicPr");
        int i10 = (element7 == null || (element6 = element7.element("cNvPr")) == null) ? 0 : Integer.parseInt(element6.attributeValue(FacebookMediationAdapter.KEY_ID));
        Element element8 = element.element("blipFill");
        if (element8 == null && (element4 = element.element("AlternateContent")) != null && (element5 = element4.element("Fallback")) != null) {
            element8 = element5.element("blipFill");
        }
        Element element9 = element8;
        if (element9 != null && (element2 = element9.element("blip")) != null && element2.attribute("embed") != null && (strAttributeValue = element2.attributeValue("embed")) != null && (element3 = element.element("spPr")) != null) {
            Rectangle shapeAnchor = ReaderKit.instance().getShapeAnchor(element3.element("xfrm"), f10, f11);
            if (shapeAnchor == null && bVar != null) {
                String placeholderType = ReaderKit.instance().getPlaceholderType(element);
                int placeholderIdx = ReaderKit.instance().getPlaceholderIdx(element);
                Rectangle rectangleA = bVar.a(placeholderIdx, placeholderType);
                shapeAnchor = (rectangleA != null || cVar == null) ? rectangleA : cVar.a(placeholderIdx, placeholderType);
            }
            if (shapeAnchor != null) {
                Rectangle rectangleProcessGrpSpRect = processGrpSpRect(fVar2, shapeAnchor);
                PackageRelationship relationship = packagePart.getRelationship(strAttributeValue);
                if (relationship != null) {
                    b bVarProcessBackground = BackgroundReader.instance().processBackground(gVar, zipPackage, packagePart, cVar, element3);
                    r1.c cVarU = a.u(gVar, zipPackage, packagePart, cVar, element);
                    i iVarAddPicture = addPicture(gVar, zipPackage.getPart(relationship.getTargetURI()), fVar, i10, rectangleProcessGrpSpRect, element.element("spPr"), fVar2, a0.a.A(element9));
                    if (iVarAddPicture != null) {
                        iVarAddPicture.f17400c = bVarProcessBackground;
                        iVarAddPicture.f17405i = cVarU;
                    }
                }
            }
        }
        return i10;
    }

    public Integer processShape(g gVar, ZipPackage zipPackage, PackagePart packagePart, d dVar, c cVar, c2.b bVar, c2.g gVar2, f fVar, byte b10, Element element, w1.f fVar2, float f10, float f11) {
        Element element2;
        w1.f fVar3;
        f fVar4;
        Element element3;
        w1.f fVar5 = fVar2;
        float f12 = f10;
        float f13 = f11;
        float[] anchorFitZoom = null;
        if (ReaderKit.instance().isHidden(element)) {
            return null;
        }
        boolean zContains = packagePart.getPartName().getName().contains("/ppt/slides/");
        char c4 = 0;
        boolean z10 = zContains || (!zContains && ReaderKit.instance().isUserDrawn(element));
        RunAttr.instance().setSlide(z10);
        String name = element.getName();
        if (name.equals("sp") || name.equals("cxnSp")) {
            return Integer.valueOf(processAutoShapeAndTextShape(gVar, zipPackage, packagePart, dVar, cVar, bVar, gVar2, fVar, b10, element, fVar2, f10, f11, z10));
        }
        if (name.equals("pic")) {
            if (z10) {
                return Integer.valueOf(processPicture(gVar, zipPackage, packagePart, cVar, bVar, fVar, element, fVar2, f10, f11));
            }
        } else if (name.equals("graphicFrame")) {
            if (z10) {
                return Integer.valueOf(processGraphicFrame(gVar, zipPackage, packagePart, dVar, cVar, bVar, fVar, element, fVar2, f10, f11));
            }
        } else {
            if (name.equals("grpSp")) {
                Element element4 = element.element("nvGrpSpPr");
                int i10 = (element4 == null || (element3 = element4.element("cNvPr")) == null) ? 0 : Integer.parseInt(element3.attributeValue(FacebookMediationAdapter.KEY_ID));
                Element element5 = element.element("grpSpPr");
                if (element5 != null) {
                    Rectangle rectangleProcessGrpSpRect = processGrpSpRect(fVar5, ReaderKit.instance().getShapeAnchor(element5.element("xfrm"), f12, f13));
                    anchorFitZoom = ReaderKit.instance().getAnchorFitZoom(element5.element("xfrm"));
                    Rectangle childShapeAnchor = ReaderKit.instance().getChildShapeAnchor(element5.element("xfrm"), anchorFitZoom[0] * f12, anchorFitZoom[1] * f13);
                    w1.f fVar6 = new w1.f();
                    int i11 = rectangleProcessGrpSpRect.x - childShapeAnchor.x;
                    int i12 = rectangleProcessGrpSpRect.f2535y - childShapeAnchor.f2535y;
                    fVar6.f17414k = i11;
                    fVar6.f17415l = i12;
                    fVar6.f17399b = i10;
                    fVar6.d = rectangleProcessGrpSpRect;
                    fVar6.f17398a = fVar5;
                    processGrpRotation(fVar5, fVar6, element5);
                    fVar3 = fVar6;
                } else {
                    fVar3 = null;
                }
                ArrayList arrayList = new ArrayList();
                Iterator itElementIterator = element.elementIterator();
                while (itElementIterator.hasNext()) {
                    ArrayList arrayList2 = arrayList;
                    w1.f fVar7 = fVar3;
                    int i13 = i10;
                    w1.f fVar8 = fVar5;
                    Integer numProcessShape = processShape(gVar, zipPackage, packagePart, dVar, cVar, bVar, gVar2, fVar, b10, (Element) itElementIterator.next(), fVar7, anchorFitZoom[c4] * f12, anchorFitZoom[1] * f13);
                    if (numProcessShape != null) {
                        arrayList2.add(numProcessShape);
                    }
                    fVar3 = fVar7;
                    f12 = f10;
                    f13 = f11;
                    fVar5 = fVar8;
                    arrayList = arrayList2;
                    i10 = i13;
                    c4 = 0;
                }
                ArrayList arrayList3 = arrayList;
                w1.f fVar9 = fVar3;
                int i14 = i10;
                w1.f fVar10 = fVar5;
                if (fVar10 == null) {
                    fVar4 = fVar;
                    fVar4.c(fVar9);
                } else {
                    fVar4 = fVar;
                    fVar10.n(fVar9);
                }
                fVar4.a(i14, arrayList3);
                return Integer.valueOf(i14);
            }
            if (name.equals("AlternateContent") && (element2 = element.element("Fallback")) != null) {
                Iterator itElementIterator2 = element2.elementIterator();
                while (itElementIterator2.hasNext()) {
                    processShape(gVar, zipPackage, packagePart, dVar, cVar, bVar, gVar2, fVar, b10, (Element) itElementIterator2.next(), fVar2, f10, f11);
                }
            }
        }
        RunAttr.instance().setSlide(false);
        return null;
    }
}
