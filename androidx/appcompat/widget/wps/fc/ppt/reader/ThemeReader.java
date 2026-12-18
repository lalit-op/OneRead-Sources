package androidx.appcompat.widget.wps.fc.ppt.reader;

import android.graphics.Color;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.io.SAXReader;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ThemeReader {
    private static ThemeReader themeReader = new ThemeReader();

    public static ThemeReader instance() {
        return themeReader;
    }

    public Map<String, Integer> getThemeColorMap(PackagePart packagePart) throws IOException {
        Element element;
        int color;
        String str;
        SAXReader sAXReader = new SAXReader();
        InputStream inputStream = packagePart.getInputStream();
        Element rootElement = sAXReader.read(inputStream).getRootElement();
        if (rootElement == null || (element = rootElement.element("themeElements")) == null) {
            inputStream.close();
            return null;
        }
        Element element2 = element.element("clrScheme");
        HashMap map = new HashMap();
        Iterator itElementIterator = element2.elementIterator();
        while (itElementIterator.hasNext()) {
            Element element3 = (Element) itElementIterator.next();
            String name = element3.getName();
            Element element4 = element3.element("srgbClr");
            Element element5 = element3.element("sysClr");
            if (element4 != null) {
                str = "#" + element4.attributeValue("val");
            } else {
                if (element5 != null) {
                    str = "#" + element5.attributeValue("lastClr");
                } else {
                    color = -1;
                }
                map.put(name, Integer.valueOf(color));
            }
            color = Color.parseColor(str);
            map.put(name, Integer.valueOf(color));
        }
        return map;
    }
}
