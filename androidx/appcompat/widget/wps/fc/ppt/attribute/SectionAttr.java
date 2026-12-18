package androidx.appcompat.widget.wps.fc.ppt.attribute;

import a.m;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import i2.b;
import i2.e;
import x1.a;

/* JADX INFO: loaded from: classes.dex */
public class SectionAttr {
    public static final int DEFAULT_MARGIN_LEFT_RIGHT = 144;
    public static final int DEFAULT_MARGIN_TOP_BOTTOM = 72;
    public static final int DEFAULT_TABLE_MARGIN = 30;
    private static SectionAttr kit = new SectionAttr();

    public static SectionAttr instance() {
        return kit;
    }

    public e getDefautSectionAttr(e eVar, e eVar2) {
        if (eVar == null && eVar2 == null) {
            return null;
        }
        b bVar = new b();
        if (eVar != null) {
            if (eVar2 != null) {
                if (((b) eVar).b((short) 8194, true) != Integer.MIN_VALUE) {
                    setPageMarginLeft(eVar, bVar);
                } else {
                    setPageMarginLeft(eVar2, bVar);
                }
                if (((b) eVar).b((short) 8195, true) != Integer.MIN_VALUE) {
                    setPageMarginRight(eVar, bVar);
                } else {
                    setPageMarginRight(eVar2, bVar);
                }
                if (((b) eVar).b((short) 8196, true) != Integer.MIN_VALUE) {
                    setPageMarginTop(eVar, bVar);
                } else {
                    setPageMarginTop(eVar2, bVar);
                }
                if (((b) eVar).b((short) 8197, true) != Integer.MIN_VALUE) {
                    setPageMarginBottom(eVar, bVar);
                } else {
                    setPageMarginBottom(eVar2, bVar);
                }
                if (((b) eVar).b((short) 8198, true) != Integer.MIN_VALUE) {
                }
                return bVar;
            }
            setPageMarginLeft(eVar, bVar);
            setPageMarginRight(eVar, bVar);
            setPageMarginTop(eVar, bVar);
            setPageMarginBottom(eVar, bVar);
            setPageVerticalAlign(eVar, bVar);
            return bVar;
        }
        setPageMarginLeft(eVar2, bVar);
        setPageMarginRight(eVar2, bVar);
        setPageMarginTop(eVar2, bVar);
        setPageMarginBottom(eVar2, bVar);
        setPageVerticalAlign(eVar2, bVar);
        return bVar;
    }

    public void setPageMarginBottom(e eVar, e eVar2) {
        if (eVar != null) {
            if (((b) eVar).b((short) 8197, true) != Integer.MIN_VALUE) {
                int iB = ((b) eVar).b((short) 8197, true);
                if (iB == Integer.MIN_VALUE) {
                    iB = 1440;
                }
                ((b) eVar2).e((short) 8197, iB);
            }
        }
    }

    public void setPageMarginLeft(e eVar, e eVar2) {
        if (eVar != null) {
            if (((b) eVar).b((short) 8194, true) != Integer.MIN_VALUE) {
                int iB = ((b) eVar).b((short) 8194, true);
                if (iB == Integer.MIN_VALUE) {
                    iB = 1800;
                }
                ((b) eVar2).e((short) 8194, iB);
            }
        }
    }

    public void setPageMarginRight(e eVar, e eVar2) {
        if (eVar != null) {
            if (((b) eVar).b((short) 8195, true) != Integer.MIN_VALUE) {
                int iB = ((b) eVar).b((short) 8195, true);
                if (iB == Integer.MIN_VALUE) {
                    iB = 1800;
                }
                ((b) eVar2).e((short) 8195, iB);
            }
        }
    }

    public void setPageMarginTop(e eVar, e eVar2) {
        if (eVar != null) {
            if (((b) eVar).b((short) 8196, true) != Integer.MIN_VALUE) {
                int iB = ((b) eVar).b((short) 8196, true);
                if (iB == Integer.MIN_VALUE) {
                    iB = 1440;
                }
                ((b) eVar2).e((short) 8196, iB);
            }
        }
    }

    public void setPageVerticalAlign(e eVar, e eVar2) {
        if (eVar != null) {
            if (((b) eVar).b((short) 8198, true) != Integer.MIN_VALUE) {
                int iB = ((b) eVar).b((short) 8198, true);
                ((b) eVar2).e((short) 8198, iB != Integer.MIN_VALUE ? (byte) iB : (byte) 0);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f6  */
    public void setSectionAttribute(Element element, e eVar, e eVar2, e eVar3, boolean z10) {
        int i10;
        e defautSectionAttr = getDefautSectionAttr(eVar2, eVar3);
        if (element != null) {
            if (element.attribute("lIns") != null) {
                String strAttributeValue = element.attributeValue("lIns");
                if (strAttributeValue != null && strAttributeValue.length() > 0) {
                    float f10 = Integer.parseInt(strAttributeValue);
                    boolean z11 = a.f18666a;
                    ((b) eVar).e((short) 8194, (int) a.a.a(f10, 72.0f, 914400.0f, 20.0f));
                }
            } else {
                setPageMarginLeft(defautSectionAttr, eVar);
            }
            if (element.attribute("rIns") != null) {
                String strAttributeValue2 = element.attributeValue("rIns");
                if (strAttributeValue2 != null && strAttributeValue2.length() > 0) {
                    float f11 = Integer.parseInt(strAttributeValue2);
                    boolean z12 = a.f18666a;
                    ((b) eVar).e((short) 8195, (int) a.a.a(f11, 72.0f, 914400.0f, 20.0f));
                }
            } else {
                setPageMarginRight(defautSectionAttr, eVar);
            }
            if (element.attribute("tIns") != null) {
                String strAttributeValue3 = element.attributeValue("tIns");
                if (strAttributeValue3 != null && strAttributeValue3.length() > 0) {
                    float f12 = Integer.parseInt(strAttributeValue3);
                    boolean z13 = a.f18666a;
                    ((b) eVar).e((short) 8196, (int) a.a.a(f12, 72.0f, 914400.0f, 20.0f));
                }
            } else {
                setPageMarginTop(defautSectionAttr, eVar);
            }
            if (element.attribute("bIns") != null) {
                String strAttributeValue4 = element.attributeValue("bIns");
                if (strAttributeValue4 != null && strAttributeValue4.length() > 0) {
                    float f13 = Integer.parseInt(strAttributeValue4);
                    boolean z14 = a.f18666a;
                    ((b) eVar).e((short) 8197, (int) a.a.a(f13, 72.0f, 914400.0f, 20.0f));
                }
            } else {
                setPageMarginBottom(defautSectionAttr, eVar);
            }
            String strAttributeValue5 = element.attributeValue("anchor");
            if (strAttributeValue5 != null) {
                if (strAttributeValue5.equals("t")) {
                    i10 = 0;
                } else if (strAttributeValue5.equals("ctr")) {
                    i10 = 1;
                } else if (strAttributeValue5.equals("b")) {
                    i10 = 2;
                } else if (strAttributeValue5.equals("just") || strAttributeValue5.equals("dist")) {
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                ((b) eVar).e((short) 8198, i10);
            } else {
                setPageVerticalAlign(defautSectionAttr, eVar);
            }
            String strAttributeValue6 = element.attributeValue("anchorCtr");
            if (strAttributeValue6 != null) {
                if (strAttributeValue6.equals("1")) {
                    ((b) eVar).e((short) 8201, 1);
                }
            } else if (defautSectionAttr != null) {
                b bVar = (b) defautSectionAttr;
                if (bVar.b((short) 8201, true) != Integer.MIN_VALUE) {
                    int iB = bVar.b((short) 8201, true);
                    ((b) eVar).e((short) 8201, iB == Integer.MIN_VALUE ? (byte) 0 : (byte) iB);
                }
            }
        } else if (defautSectionAttr != null) {
            setPageMarginLeft(defautSectionAttr, eVar);
            setPageMarginRight(defautSectionAttr, eVar);
            setPageMarginTop(defautSectionAttr, eVar);
            setPageMarginBottom(defautSectionAttr, eVar);
            setPageVerticalAlign(defautSectionAttr, eVar);
        }
        if (RunAttr.instance().isSlide()) {
            if (!m.Z(eVar, (short) 8194)) {
                if (z10) {
                    ((b) eVar).e((short) 8194, 30);
                } else {
                    ((b) eVar).e((short) 8194, 144);
                }
            }
            if (!m.Z(eVar, (short) 8195)) {
                if (z10) {
                    ((b) eVar).e((short) 8195, 30);
                } else {
                    ((b) eVar).e((short) 8195, 144);
                }
            }
            if (!m.Z(eVar, (short) 8196)) {
                if (z10) {
                    ((b) eVar).e((short) 8196, 30);
                } else {
                    ((b) eVar).e((short) 8196, 72);
                }
            }
            if (m.Z(eVar, (short) 8197)) {
                return;
            }
            if (z10) {
                ((b) eVar).e((short) 8197, 0);
            } else {
                ((b) eVar).e((short) 8197, 72);
            }
        }
    }
}
