package androidx.appcompat.widget.wps.fc.ppt.reader;

import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationship;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ZipPackage;
import androidx.appcompat.widget.wps.system.g;
import c2.c;
import com.google.ads.ADRequestList;
import java.util.List;
import p1.a;
import p1.b;
import p1.d;
import p1.f;

/* JADX INFO: loaded from: classes.dex */
public class BackgroundReader {
    private static BackgroundReader bgReader = new BackgroundReader();

    public static BackgroundReader instance() {
        return bgReader;
    }

    public b getBackground(g gVar, ZipPackage zipPackage, PackagePart packagePart, c cVar, Element element) {
        if (element == null) {
            return null;
        }
        Element element2 = element.element("bgPr");
        Element element3 = element.element("bgRef");
        if (element3 == null) {
            return processBackground(gVar, zipPackage, packagePart, cVar, element2);
        }
        b bVar = new b();
        bVar.f15138c = (byte) 0;
        bVar.d = ReaderKit.instance().getColor(cVar, element3);
        return bVar;
    }

    public int getBackgroundColor(ZipPackage zipPackage, PackagePart packagePart, c cVar, Element element, boolean z10) {
        if (element == null) {
            return 0;
        }
        Element element2 = element.element("solidFill");
        if (element2 != null) {
            return ReaderKit.instance().getColor(cVar, element2, z10);
        }
        Element element3 = element.element("gradFill");
        if (element3 != null) {
            Element element4 = element3.element("gsLst");
            if (element4 != null) {
                return ReaderKit.instance().getColor(cVar, element4.element("gs"));
            }
            return 0;
        }
        Element element5 = element.element("fillRef");
        if (element5 != null) {
            return ReaderKit.instance().getColor(cVar, element5);
        }
        Element element6 = element.element("pattFill");
        if (element6 == null) {
            return 0;
        }
        return ReaderKit.instance().getColor(cVar, element6.element("bgClr"));
    }

    public b processBackground(g gVar, ZipPackage zipPackage, PackagePart packagePart, c cVar, Element element) {
        return processBackground(gVar, zipPackage, packagePart, cVar, element, false);
    }

    public b processBackground(g gVar, ZipPackage zipPackage, PackagePart packagePart, c cVar, Element element, boolean z10) {
        String strAttributeValue;
        PackageRelationship relationship;
        PackagePart part;
        String strAttributeValue2;
        Element element2;
        a fVar = null;
        if (element != null) {
            b bVar = new b();
            Element element3 = element.element("solidFill");
            int i10 = 0;
            if (element3 != null) {
                bVar.f15138c = (byte) 0;
                bVar.d = ReaderKit.instance().getColor(cVar, element3, z10);
                return bVar;
            }
            Element element4 = element.element("blipFill");
            if (element4 != null) {
                Element element5 = element4.element("blip");
                if (element5 != null && element5.attribute("embed") != null && (strAttributeValue = element5.attributeValue("embed")) != null && (relationship = packagePart.getRelationship(strAttributeValue)) != null && (part = zipPackage.getPart(relationship.getTargetURI())) != null) {
                    Element element6 = element4.element("tile");
                    if (element6 == null) {
                        bVar.f15138c = (byte) 3;
                        Element element7 = element4.element("stretch");
                        if (element7 != null && (element2 = element7.element("fillRect")) != null) {
                            v1.c cVar2 = new v1.c();
                            String strAttributeValue3 = element2.attributeValue("l");
                            int i11 = 1;
                            if (strAttributeValue3 != null) {
                                cVar2.f16812a = Float.parseFloat(strAttributeValue3) / 100000.0f;
                                i10 = 1;
                            }
                            String strAttributeValue4 = element2.attributeValue(ADRequestList.ORDER_R);
                            if (strAttributeValue4 != null) {
                                cVar2.f16813b = Float.parseFloat(strAttributeValue4) / 100000.0f;
                                i10 = 1;
                            }
                            String strAttributeValue5 = element2.attributeValue("t");
                            if (strAttributeValue5 != null) {
                                cVar2.f16814c = Float.parseFloat(strAttributeValue5) / 100000.0f;
                                i10 = 1;
                            }
                            String strAttributeValue6 = element2.attributeValue("b");
                            if (strAttributeValue6 != null) {
                                cVar2.d = Float.parseFloat(strAttributeValue6) / 100000.0f;
                            } else {
                                i11 = i10;
                            }
                            if (i11 != 0) {
                                bVar.f15137b = cVar2;
                            }
                        }
                        bVar.f15139e = gVar.c().g().c(part);
                    } else {
                        int iC = gVar.c().g().c(part);
                        bVar.f15138c = (byte) 2;
                        p1.g gVarL = a0.a.L(gVar.c().g().i(iC), element6);
                        Element element8 = element5.element("alphaModFix");
                        if (element8 != null && (strAttributeValue2 = element8.attributeValue("amt")) != null) {
                            gVarL.f15134a = Math.round((Integer.parseInt(strAttributeValue2) / 100000.0f) * 255.0f);
                        }
                        bVar.f15140f = gVarL;
                    }
                    return bVar;
                }
            } else {
                Element element9 = element.element("gradFill");
                if (element9 == null) {
                    Element element10 = element.element("fillRef");
                    if (element10 != null) {
                        bVar.f15138c = (byte) 0;
                        bVar.d = ReaderKit.instance().getColor(cVar, element10);
                        return bVar;
                    }
                    Element element11 = element.element("pattFill");
                    if (element11 != null) {
                        Element element12 = element11.element("bgClr");
                        bVar.f15138c = (byte) 0;
                        bVar.d = ReaderKit.instance().getColor(cVar, element12);
                        return bVar;
                    }
                } else if (element9.element("gsLst") != null) {
                    bVar.f15138c = a0.a.y(element9);
                    List listElements = element9.element("gsLst").elements("gs");
                    if (listElements != null && listElements.size() != 0) {
                        int size = listElements.size();
                        int[] iArr = new int[size];
                        float[] fArr = new float[size];
                        while (i10 < size) {
                            Element element13 = (Element) listElements.get(i10);
                            fArr[i10] = Integer.parseInt(element13.attributeValue("pos")) / 100000.0f;
                            iArr[i10] = ReaderKit.instance().getColor(cVar, element13);
                            i10++;
                        }
                        Element element14 = element9.element("lin");
                        if (element14 != null) {
                            fVar = new d(Integer.parseInt(element14.attributeValue("ang")) / 60000, iArr, fArr);
                        } else {
                            Element element15 = element9.element("path");
                            if (element15 != null) {
                                byte bY = a0.a.y(element9);
                                int iC2 = a0.a.C(element15.element("fillToRect"));
                                if (bY == 4 || bY == 5 || bY == 6) {
                                    fVar = new f(iC2, iArr, fArr);
                                }
                            }
                        }
                    }
                    bVar.f15140f = fVar;
                    return bVar;
                }
            }
        }
        return null;
    }
}
