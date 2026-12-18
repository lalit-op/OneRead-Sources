package androidx.appcompat.widget.wps.fc.dom4j.io;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.SAXParserFactory;
import org.w3c.dom.Document;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: classes.dex */
class JAXPHelper {
    public static Document createDocument(boolean z10, boolean z11) {
        DocumentBuilderFactory documentBuilderFactoryNewInstance = DocumentBuilderFactory.newInstance();
        documentBuilderFactoryNewInstance.setValidating(z10);
        documentBuilderFactoryNewInstance.setNamespaceAware(z11);
        return documentBuilderFactoryNewInstance.newDocumentBuilder().newDocument();
    }

    public static XMLReader createXMLReader(boolean z10, boolean z11) {
        SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
        sAXParserFactoryNewInstance.setValidating(z10);
        sAXParserFactoryNewInstance.setNamespaceAware(z11);
        return sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
    }
}
