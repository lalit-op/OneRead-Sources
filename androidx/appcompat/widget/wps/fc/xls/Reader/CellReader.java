package androidx.appcompat.widget.wps.fc.xls.Reader;

import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.ppt.attribute.ParaAttr;
import androidx.appcompat.widget.wps.fc.ppt.attribute.RunAttr;
import com.google.ads.ADRequestList;
import i2.b;
import i2.h;
import i2.i;
import i2.k;
import java.util.List;
import n2.d;
import n2.e;
import rb.a;

/* JADX INFO: loaded from: classes.dex */
public class CellReader {
    private static final short CELLTYPE_BOOLEAN = 0;
    private static final short CELLTYPE_ERROR = 2;
    private static final short CELLTYPE_INLINESTRING = 5;
    private static final short CELLTYPE_NUMBER = 1;
    private static final short CELLTYPE_SHAREDSTRING = 3;
    private static final short CELLTYPE_STRING = 4;
    private static CellReader reader = new CellReader();
    private b attrLayout;
    private h leaf;
    private int offset;
    private i paraElem;

    private short getCellType(String str) {
        if (str == null || str.equalsIgnoreCase(ADRequestList.ORDER_NULL)) {
            return (short) 1;
        }
        if (str.equalsIgnoreCase("b")) {
            return (short) 0;
        }
        if (str.equalsIgnoreCase(ADRequestList.SELF)) {
            return (short) 3;
        }
        if (str.equalsIgnoreCase("str")) {
            return (short) 4;
        }
        return str.equalsIgnoreCase("inlineStr") ? (short) 5 : (short) 2;
    }

    public static CellReader instance() {
        return reader;
    }

    private boolean isValidateCell(d dVar, Element element) {
        if (element.attributeValue("t") != null || element.element("v") != null) {
            return true;
        }
        e eVar = dVar.f14675a;
        if (element.attributeValue(ADRequestList.SELF) != null) {
            return e.n(eVar.f(Integer.parseInt(element.attributeValue(ADRequestList.SELF))));
        }
        String strAttributeValue = element.attributeValue(ADRequestList.ORDER_R);
        int iB = a.B(strAttributeValue);
        n2.b bVarH = dVar.h(a.J(strAttributeValue));
        return (bVarH != null && e.n(eVar.f(bVarH.f14669e))) || e.n(eVar.f(iB));
    }

    private void processBreakLine(n2.a aVar, k kVar, int i10, Element element, String str) {
        String strSubstring;
        e eVar = aVar.f14660a.f14675a;
        if (str == null || str.length() == 0) {
            return;
        }
        int length = str.length();
        int i11 = 1;
        if (str.charAt(0) == '\n') {
            h hVar = this.leaf;
            if (hVar != null) {
                hVar.a(this.leaf.getText() + "\n");
                this.offset = this.offset + 1;
            } else {
                this.leaf = new h("\n");
                RunAttr.instance().setRunAttribute(eVar, i10, element.element("rPr"), this.leaf.f12266c, this.attrLayout);
                h hVar2 = this.leaf;
                int i12 = this.offset;
                hVar2.f12264a = i12;
                int i13 = i12 + 1;
                this.offset = i13;
                hVar2.f12265b = i13;
                this.paraElem.a(hVar2);
            }
            i iVar = this.paraElem;
            iVar.f12265b = this.offset;
            kVar.a(iVar);
            this.leaf = null;
            strSubstring = str.substring(1);
            i iVar2 = new i();
            this.paraElem = iVar2;
            iVar2.f12264a = this.offset;
            this.attrLayout = new b();
            ParaAttr.instance().setParaAttribute(aVar.c(), this.paraElem.f12266c, this.attrLayout);
        } else if (str.charAt(length - 1) == '\n') {
            this.leaf = new h(str.substring(0, str.indexOf("\n") + 1));
            RunAttr.instance().setRunAttribute(eVar, i10, element.element("rPr"), this.leaf.f12266c, this.attrLayout);
            h hVar3 = this.leaf;
            int i14 = this.offset;
            hVar3.f12264a = i14;
            int length2 = hVar3.getText().length() + i14;
            this.offset = length2;
            h hVar4 = this.leaf;
            hVar4.f12265b = length2;
            this.paraElem.a(hVar4);
            i iVar3 = this.paraElem;
            iVar3.f12265b = this.offset;
            kVar.a(iVar3);
            strSubstring = str.substring(str.indexOf("\n") + 1);
        } else {
            String[] strArrSplit = str.split("\n");
            int length3 = strArrSplit.length;
            String strE = alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder(), strArrSplit[0], "\n");
            this.leaf = new h(strE);
            RunAttr.instance().setRunAttribute(eVar, i10, element.element("rPr"), this.leaf.f12266c, this.attrLayout);
            h hVar5 = this.leaf;
            int i15 = this.offset;
            hVar5.f12264a = i15;
            int length4 = strE.length() + i15;
            this.offset = length4;
            h hVar6 = this.leaf;
            hVar6.f12265b = length4;
            this.paraElem.a(hVar6);
            i iVar4 = this.paraElem;
            iVar4.f12265b = this.offset;
            kVar.a(iVar4);
            while (true) {
                int i16 = length3 - 1;
                if (i11 >= i16) {
                    i iVar5 = new i();
                    this.paraElem = iVar5;
                    iVar5.f12264a = this.offset;
                    this.attrLayout = new b();
                    ParaAttr.instance().setParaAttribute(aVar.c(), this.paraElem.f12266c, this.attrLayout);
                    String str2 = strArrSplit[i16];
                    this.leaf = new h(str2);
                    RunAttr.instance().setRunAttribute(eVar, i10, element.element("rPr"), this.leaf.f12266c, this.attrLayout);
                    h hVar7 = this.leaf;
                    int i17 = this.offset;
                    hVar7.f12264a = i17;
                    int length5 = str2.length() + i17;
                    this.offset = length5;
                    h hVar8 = this.leaf;
                    hVar8.f12265b = length5;
                    this.paraElem.a(hVar8);
                    return;
                }
                i iVar6 = new i();
                this.paraElem = iVar6;
                iVar6.f12264a = this.offset;
                this.attrLayout = new b();
                ParaAttr.instance().setParaAttribute(aVar.c(), this.paraElem.f12266c, this.attrLayout);
                String strE2 = alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder(), strArrSplit[i11], "\n");
                this.leaf = new h(strE2);
                RunAttr.instance().setRunAttribute(eVar, i10, element.element("rPr"), this.leaf.f12266c, this.attrLayout);
                h hVar9 = this.leaf;
                int i18 = this.offset;
                hVar9.f12264a = i18;
                int length6 = strE2.length() + i18;
                this.offset = length6;
                h hVar10 = this.leaf;
                hVar10.f12265b = length6;
                this.paraElem.a(hVar10);
                i iVar7 = this.paraElem;
                iVar7.f12265b = this.offset;
                kVar.a(iVar7);
                i11++;
            }
        }
        processBreakLine(aVar, kVar, i10, element, strSubstring);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0043  */
    private k processComplexSST(n2.a aVar, Element element) {
        int i10;
        k kVar = new k();
        kVar.f12264a = 0L;
        i2.e eVar = kVar.f12266c;
        float f10 = x1.a.f18673i * 2.0f;
        b bVar = (b) eVar;
        bVar.e((short) 8194, Math.round(f10));
        bVar.e((short) 8195, Math.round(f10));
        bVar.e((short) 8196, 0);
        bVar.e((short) 8197, 0);
        short sK = aVar.c().k();
        if (sK != 0) {
            i10 = 1;
            if (sK != 1) {
                i10 = 2;
                if (sK != 2) {
                    i10 = 3;
                    if (sK != 3) {
                        i10 = 0;
                    }
                }
            }
        } else {
            i10 = 0;
        }
        bVar.e((short) 8198, i10);
        short s10 = aVar.c().f15694b;
        this.offset = 0;
        i iVar = new i();
        this.paraElem = iVar;
        iVar.f12264a = this.offset;
        this.attrLayout = new b();
        ParaAttr.instance().setParaAttribute(aVar.c(), this.paraElem.f12266c, this.attrLayout);
        i iVarProcessRun = processRun(aVar, kVar, element, s10);
        this.paraElem = iVarProcessRun;
        iVarProcessRun.f12265b = this.offset;
        kVar.a(iVarProcessRun);
        kVar.f12265b = this.offset;
        this.offset = 0;
        this.paraElem = null;
        this.attrLayout = null;
        this.leaf = null;
        return kVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00f7  */
    private i processRun(n2.a aVar, k kVar, Element element, int i10) {
        Element element2;
        int length;
        e eVar = aVar.f14660a.f14675a;
        List<Element> listElements = element.elements();
        boolean z10 = !aVar.c().l();
        String str = "\n";
        if (listElements.size() == 0) {
            this.leaf = new h("\n");
            RunAttr.instance().setRunAttribute(eVar, i10, null, this.leaf.f12266c, this.attrLayout);
            h hVar = this.leaf;
            int i11 = this.offset;
            hVar.f12264a = i11;
            int i12 = i11 + 1;
            this.offset = i12;
            hVar.f12265b = i12;
            this.paraElem.a(hVar);
            return this.paraElem;
        }
        for (Element element3 : listElements) {
            if (element3.getName().equalsIgnoreCase(ADRequestList.ORDER_R) && (element2 = element3.element("t")) != null) {
                String text = element2.getText();
                if (text.length() > 0) {
                    if (z10) {
                        String strReplace = text.replace(str, "");
                        this.leaf = new h(strReplace);
                        RunAttr.instance().setRunAttribute(eVar, i10, element3.element("rPr"), this.leaf.f12266c, this.attrLayout);
                        h hVar2 = this.leaf;
                        int i13 = this.offset;
                        hVar2.f12264a = i13;
                        length = strReplace.length() + i13;
                    } else if (text.contains(str)) {
                        processBreakLine(aVar, kVar, i10, element3, text);
                    } else {
                        this.leaf = new h(text);
                        RunAttr.instance().setRunAttribute(eVar, i10, element3.element("rPr"), this.leaf.f12266c, this.attrLayout);
                        h hVar3 = this.leaf;
                        int i14 = this.offset;
                        hVar3.f12264a = i14;
                        length = text.length() + i14;
                    }
                    this.offset = length;
                    h hVar4 = this.leaf;
                    hVar4.f12265b = length;
                    this.paraElem.a(hVar4);
                }
            }
            str = str;
        }
        String str2 = str;
        h hVar5 = this.leaf;
        if (hVar5 != null) {
            hVar5.a(this.leaf.getText() + str2);
            this.offset = this.offset + 1;
        }
        return this.paraElem;
    }

    public n2.a getCell(d dVar, Element element) {
        n2.a aVar;
        Object objValueOf;
        if (!isValidateCell(dVar, element)) {
            return null;
        }
        short cellType = getCellType(element.attributeValue("t"));
        if (cellType == 0) {
            aVar = new n2.a((short) 4);
        } else if (cellType != 1) {
            aVar = (cellType == 2 || cellType == 3 || cellType == 4 || cellType == 5) ? new n2.a((short) 1) : new n2.a((short) 3);
        } else {
            aVar = new n2.a((short) 0);
        }
        String strAttributeValue = element.attributeValue(ADRequestList.ORDER_R);
        aVar.d = a.B(strAttributeValue);
        aVar.f14662c = a.J(strAttributeValue);
        e eVar = dVar.f14675a;
        aVar.f14663e = element.attributeValue(ADRequestList.SELF) != null ? Integer.parseInt(element.attributeValue(ADRequestList.SELF)) : dVar.f(aVar.d);
        Element element2 = element.element("v");
        if (element2 != null) {
            String text = element2.getText();
            if (cellType == 3) {
                int iD = Integer.parseInt(text);
                Object objI = eVar.i(iD);
                if (objI instanceof Element) {
                    aVar.f14660a = dVar;
                    iD = eVar.d(processComplexSST(aVar, (Element) objI));
                }
                objValueOf = Integer.valueOf(iD);
            } else if (cellType == 4 || cellType == 2) {
                objValueOf = Integer.valueOf(eVar.d(text));
            } else if (cellType == 1) {
                objValueOf = Double.valueOf(Double.parseDouble(text));
            } else if (cellType == 0) {
                objValueOf = Boolean.valueOf(Integer.parseInt(text) != 0);
            } else {
                aVar.f14664f = text;
            }
            aVar.f14664f = objValueOf;
        }
        return aVar;
    }

    public boolean searchContent(Element element, String str) {
        Element element2 = element.element("v");
        return (element2 == null || getCellType(element.attributeValue("t")) == 3 || !element2.getText().toLowerCase().contains(str)) ? false : true;
    }
}
