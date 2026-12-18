package androidx.appcompat.widget.wps.fc.xls.Reader.shared;

import androidx.appcompat.widget.wps.fc.dom4j.Document;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.io.SAXReader;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import java.io.IOException;
import java.io.InputStream;
import n2.e;

/* JADX INFO: loaded from: classes.dex */
public class ThemeColorReader {
    private static ThemeColorReader reader = new ThemeColorReader();

    private int getColorIndex(Element element, e eVar) {
        int i10;
        Element element2;
        String str;
        if (element.element("srgbClr") == null) {
            if (element.element("sysClr") != null) {
                element2 = element.element("sysClr");
                str = "lastClr";
            } else {
                i10 = -16777216;
            }
            return eVar.a(i10 | (-16777216));
        }
        element2 = element.element("srgbClr");
        str = "val";
        i10 = Integer.parseInt(element2.attributeValue(str), 16);
        return eVar.a(i10 | (-16777216));
    }

    public static ThemeColorReader instance() {
        return reader;
    }

    public void getThemeColor(PackagePart packagePart, e eVar) throws IOException {
        SAXReader sAXReader = new SAXReader();
        InputStream inputStream = packagePart.getInputStream();
        Document document = sAXReader.read(inputStream);
        inputStream.close();
        Element element = document.getRootElement().element("themeElements").element("clrScheme");
        int colorIndex = getColorIndex(element.element("lt1"), eVar);
        eVar.c(colorIndex, "lt1");
        eVar.c(colorIndex, "bg1");
        eVar.e(0, colorIndex);
        int colorIndex2 = getColorIndex(element.element("dk1"), eVar);
        eVar.c(colorIndex2, "dk1");
        eVar.c(colorIndex2, "tx1");
        eVar.e(1, colorIndex2);
        int colorIndex3 = getColorIndex(element.element("lt2"), eVar);
        eVar.c(colorIndex3, "lt2");
        eVar.c(colorIndex3, "bg2");
        eVar.e(2, colorIndex3);
        int colorIndex4 = getColorIndex(element.element("dk2"), eVar);
        eVar.c(colorIndex4, "dk2");
        eVar.c(colorIndex4, "tx2");
        eVar.e(3, colorIndex4);
        int colorIndex5 = getColorIndex(element.element("accent1"), eVar);
        eVar.c(colorIndex5, "accent1");
        eVar.e(4, colorIndex5);
        int colorIndex6 = getColorIndex(element.element("accent2"), eVar);
        eVar.c(colorIndex6, "accent2");
        eVar.e(5, colorIndex6);
        int colorIndex7 = getColorIndex(element.element("accent3"), eVar);
        eVar.c(colorIndex7, "accent3");
        eVar.e(6, colorIndex7);
        int colorIndex8 = getColorIndex(element.element("accent4"), eVar);
        eVar.c(colorIndex8, "accent4");
        eVar.e(7, colorIndex8);
        int colorIndex9 = getColorIndex(element.element("accent5"), eVar);
        eVar.c(colorIndex9, "accent5");
        eVar.e(8, colorIndex9);
        int colorIndex10 = getColorIndex(element.element("accent6"), eVar);
        eVar.c(colorIndex10, "accent6");
        eVar.e(9, colorIndex10);
        int colorIndex11 = getColorIndex(element.element("hlink"), eVar);
        eVar.c(colorIndex11, "hlink");
        eVar.e(10, colorIndex11);
        int colorIndex12 = getColorIndex(element.element("folHlink"), eVar);
        eVar.c(colorIndex12, "folHlink");
        eVar.e(11, colorIndex12);
    }
}
