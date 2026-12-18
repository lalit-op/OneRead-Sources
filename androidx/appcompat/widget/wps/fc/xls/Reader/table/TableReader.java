package androidx.appcompat.widget.wps.fc.xls.Reader.table;

import androidx.appcompat.widget.wps.fc.dom4j.Document;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.io.SAXReader;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.system.g;
import java.io.InputStream;
import java.util.ArrayList;
import n2.d;
import s2.a;

/* JADX INFO: loaded from: classes.dex */
public class TableReader {
    private static TableReader reader = new TableReader();

    public static TableReader instance() {
        return reader;
    }

    public void read(g gVar, PackagePart packagePart, d dVar) {
        SAXReader sAXReader = new SAXReader();
        try {
            try {
                InputStream inputStream = packagePart.getInputStream();
                Document document = sAXReader.read(inputStream);
                inputStream.close();
                a aVar = new a();
                Element rootElement = document.getRootElement();
                String[] strArrSplit = rootElement.attributeValue("ref").split(":");
                if (strArrSplit != null && strArrSplit.length == 2) {
                    aVar.f15960a = new l2.a(rb.a.J(strArrSplit[0]), rb.a.B(strArrSplit[0]), rb.a.J(strArrSplit[1]), rb.a.B(strArrSplit[1]));
                }
                String strAttributeValue = rootElement.attributeValue("totalsRowDxfId");
                if (strAttributeValue != null) {
                    aVar.f15970l = Integer.parseInt(strAttributeValue);
                }
                String strAttributeValue2 = rootElement.attributeValue("totalsRowBorderDxfId");
                if (strAttributeValue2 != null) {
                    aVar.f15971m = Integer.parseInt(strAttributeValue2);
                }
                String strAttributeValue3 = rootElement.attributeValue("headerRowDxfId");
                if (strAttributeValue3 != null) {
                    aVar.f15968j = Integer.parseInt(strAttributeValue3);
                }
                String strAttributeValue4 = rootElement.attributeValue("headerRowBorderDxfId");
                if (strAttributeValue4 != null) {
                    aVar.f15969k = Integer.parseInt(strAttributeValue4);
                }
                String strAttributeValue5 = rootElement.attributeValue("tableBorderDxfId");
                if (strAttributeValue5 != null) {
                    aVar.f15967i = Integer.parseInt(strAttributeValue5);
                }
                if ("0".equalsIgnoreCase(rootElement.attributeValue("headerRowCount"))) {
                    aVar.f15961b = false;
                }
                String strAttributeValue6 = rootElement.attributeValue("totalsRowCount");
                if (strAttributeValue6 == null) {
                    strAttributeValue6 = "0";
                }
                if (!"0".equalsIgnoreCase(rootElement.attributeValue("totalsRowShown")) && "1".equalsIgnoreCase(strAttributeValue6)) {
                    aVar.f15962c = true;
                }
                Element element = rootElement.element("tableStyleInfo");
                if (element != null) {
                    aVar.d = element.attributeValue("name");
                    if (!"0".equalsIgnoreCase(element.attributeValue("showFirstColumn"))) {
                        aVar.f15963e = true;
                    }
                    if (!"0".equalsIgnoreCase(element.attributeValue("showLastColumn"))) {
                        aVar.f15964f = true;
                    }
                    if (!"0".equalsIgnoreCase(element.attributeValue("showRowStripes"))) {
                        aVar.f15965g = true;
                    }
                    if (!"0".equalsIgnoreCase(element.attributeValue("showColumnStripes"))) {
                        aVar.f15966h = true;
                    }
                    if (dVar.x == null) {
                        dVar.x = new ArrayList();
                    }
                    dVar.x.add(aVar);
                }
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
