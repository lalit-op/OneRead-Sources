package androidx.appcompat.widget.wps.fc.ppt.reader;

import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.ElementHandler;
import androidx.appcompat.widget.wps.fc.dom4j.ElementPath;
import androidx.appcompat.widget.wps.fc.dom4j.io.SAXReader;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import c2.d;
import d2.a;
import d2.b;
import d2.c;
import java.io.InputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class TableStyleReader {
    private d pgModel = null;
    private int defaultFontSize = 12;

    public class TableStyleSaxHandler implements ElementHandler {
        public TableStyleSaxHandler() {
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onEnd(ElementPath elementPath) {
            Element current = elementPath.getCurrent();
            try {
                if (current.getName().equals("tblStyle")) {
                    TableStyleReader.this.processTableStyle(current);
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            current.detach();
        }

        @Override // androidx.appcompat.widget.wps.fc.dom4j.ElementHandler
        public void onStart(ElementPath elementPath) {
        }
    }

    private a getTableCellBorders(Element element) {
        a aVar = new a();
        Element element2 = element.element("left");
        if (element2 != null) {
            aVar.f10152a = element2.element("ln");
        }
        Element element3 = element.element("right");
        if (element3 != null) {
            aVar.f10154c = element3.element("ln");
        }
        Element element4 = element.element("top");
        if (element4 != null) {
            aVar.f10153b = element4.element("ln");
        }
        Element element5 = element.element("bottom");
        if (element5 != null) {
            aVar.d = element5.element("ln");
        }
        return aVar;
    }

    private b processTableCellStyle(Element element) {
        b bVar = new b();
        Element element2 = element.element("tcTxStyle");
        if (element2 != null) {
            i2.b bVar2 = new i2.b();
            if ("on".equals(element2.attributeValue("b"))) {
                bVar2.e((short) 4, 1);
            }
            if ("on".equals(element2.attributeValue("i"))) {
                bVar2.e((short) 5, 1);
            }
            bVar2.e((short) 1, this.defaultFontSize);
            bVar.f10157c = bVar2;
        }
        Element element3 = element.element("tcStyle");
        Element element4 = element3.element("tcBdr");
        if (element4 != null) {
            bVar.f10155a = getTableCellBorders(element4);
        }
        bVar.f10156b = element3.element("fill");
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processTableStyle(Element element) {
        c cVar = new c();
        String strAttributeValue = element.attributeValue("styleId");
        Element element2 = element.element("wholeTbl");
        if (element2 != null) {
            cVar.f10158a = processTableCellStyle(element2);
        }
        Element element3 = element.element("band1H");
        if (element3 != null) {
            cVar.f10159b = processTableCellStyle(element3);
        }
        Element element4 = element.element("band2H");
        if (element4 != null) {
            processTableCellStyle(element4);
        }
        Element element5 = element.element("band1V");
        if (element5 != null) {
            cVar.f10160c = processTableCellStyle(element5);
        }
        Element element6 = element.element("band2V");
        if (element6 != null) {
            processTableCellStyle(element6);
        }
        Element element7 = element.element("lastCol");
        if (element7 != null) {
            cVar.f10161e = processTableCellStyle(element7);
        }
        Element element8 = element.element("firstCol");
        if (element8 != null) {
            cVar.d = processTableCellStyle(element8);
        }
        Element element9 = element.element("lastRow");
        if (element9 != null) {
            cVar.f10163g = processTableCellStyle(element9);
        }
        Element element10 = element.element("firstRow");
        if (element10 != null) {
            cVar.f10162f = processTableCellStyle(element10);
        }
        d dVar = this.pgModel;
        if (dVar.f4843f == null) {
            dVar.f4843f = new HashMap();
        }
        if (strAttributeValue != null) {
            dVar.f4843f.put(strAttributeValue, cVar);
        }
    }

    public void read(d dVar, PackagePart packagePart, int i10) {
        this.pgModel = dVar;
        this.defaultFontSize = i10;
        SAXReader sAXReader = new SAXReader();
        try {
            try {
                InputStream inputStream = packagePart.getInputStream();
                sAXReader.addHandler("/tblStyleLst/tblStyle", new TableStyleSaxHandler());
                sAXReader.read(inputStream);
                inputStream.close();
                sAXReader.resetHandlers();
            } catch (Exception e4) {
                throw e4;
            }
        } catch (Throwable th2) {
            sAXReader.resetHandlers();
            throw th2;
        }
    }
}
