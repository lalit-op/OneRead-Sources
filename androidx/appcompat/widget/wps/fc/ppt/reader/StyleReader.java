package androidx.appcompat.widget.wps.fc.ppt.reader;

import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.ppt.attribute.ParaAttr;
import androidx.appcompat.widget.wps.fc.ppt.attribute.RunAttr;
import androidx.appcompat.widget.wps.fc.ppt.attribute.SectionAttr;
import androidx.appcompat.widget.wps.fc.ppt.bulletnumber.BulletNumberManage;
import c2.c;
import c2.g;
import i2.b;
import i2.l;
import i2.m;

/* JADX INFO: loaded from: classes.dex */
public class StyleReader {
    private static StyleReader style = new StyleReader();
    private int index;

    public static StyleReader instance() {
        return style;
    }

    private void processSp(g gVar, Element element) {
        Element element2;
        if (element != null) {
            Element element3 = element.element("spPr");
            if (element3 != null) {
                gVar.f4859a = ReaderKit.instance().getShapeAnchor(element3.element("xfrm"), 1.0f, 1.0f);
            }
            Element element4 = element.element("txBody");
            if (element4 == null || (element2 = element4.element("bodyPr")) == null) {
                return;
            }
            b bVar = new b();
            SectionAttr.instance().setSectionAttribute(element2, bVar, null, null, false);
            gVar.f4860b = bVar;
        }
    }

    private void processStyle(androidx.appcompat.widget.wps.system.g gVar, g gVar2, c cVar, Element element) {
        if (element != null) {
            Element element2 = element.element("lvl1pPr");
            if (element2 != null) {
                processStyleAttribute(gVar, gVar2, cVar, element2, 1);
            }
            Element element3 = element.element("lvl2pPr");
            if (element3 != null) {
                processStyleAttribute(gVar, gVar2, cVar, element3, 2);
            }
            Element element4 = element.element("lvl3pPr");
            if (element4 != null) {
                processStyleAttribute(gVar, gVar2, cVar, element4, 3);
            }
            Element element5 = element.element("lvl4pPr");
            if (element5 != null) {
                processStyleAttribute(gVar, gVar2, cVar, element5, 4);
            }
            Element element6 = element.element("lvl5pPr");
            if (element6 != null) {
                processStyleAttribute(gVar, gVar2, cVar, element6, 5);
            }
            Element element7 = element.element("lvl6pPr");
            if (element7 != null) {
                processStyleAttribute(gVar, gVar2, cVar, element7, 6);
            }
            Element element8 = element.element("lvl7pPr");
            if (element8 != null) {
                processStyleAttribute(gVar, gVar2, cVar, element8, 7);
            }
            Element element9 = element.element("lvl8pPr");
            if (element9 != null) {
                processStyleAttribute(gVar, gVar2, cVar, element9, 8);
            }
            Element element10 = element.element("lvl9pPr");
            if (element10 != null) {
                processStyleAttribute(gVar, gVar2, cVar, element10, 9);
            }
        }
    }

    private void processStyleAttribute(androidx.appcompat.widget.wps.system.g gVar, g gVar2, c cVar, Element element, int i10) {
        l lVar = new l();
        lVar.f12278a = this.index;
        ParaAttr paraAttrInstance = ParaAttr.instance();
        b bVar = lVar.f12280c;
        paraAttrInstance.setParaAttribute(gVar, element, bVar, null, -1, -1, 0, false, false);
        RunAttr.instance().setRunAttribute(cVar, element.element("defRPr"), bVar, null, 100, -1, false);
        RunAttr runAttrInstance = RunAttr.instance();
        int iB = bVar.b((short) 1, true);
        if (iB == Integer.MIN_VALUE && (iB = bVar.b((short) 1, true)) == Integer.MIN_VALUE) {
            iB = 12;
        }
        runAttrInstance.setMaxFontSize(iB);
        ParaAttr.instance().processParaWithPct(element, bVar);
        RunAttr.instance().resetMaxFontSize();
        m.f12281b.f12282a.put(Integer.valueOf(lVar.f12278a), lVar);
        gVar2.f4861c.put(Integer.valueOf(i10), Integer.valueOf(this.index));
        BulletNumberManage.instance().addBulletNumber(gVar, this.index, element);
        this.index++;
    }

    public int getStyleIndex() {
        return this.index;
    }

    public g getStyles(androidx.appcompat.widget.wps.system.g gVar, c cVar, Element element, Element element2) {
        g gVar2 = new g();
        processSp(gVar2, element);
        processStyle(gVar, gVar2, cVar, element2);
        return gVar2;
    }

    public void setStyleIndex(int i10) {
        this.index = i10;
    }
}
