package androidx.appcompat.widget.wps.fc.dom4j;

import androidx.appcompat.widget.wps.fc.dom4j.io.SAXReader;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.io.StringReader;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import org.xml.sax.InputSource;

/* JADX INFO: loaded from: classes.dex */
public final class DocumentHelper {
    private DocumentHelper() {
    }

    public static Attribute createAttribute(Element element, QName qName, String str) {
        return getDocumentFactory().createAttribute(element, qName, str);
    }

    public static Attribute createAttribute(Element element, String str, String str2) {
        return getDocumentFactory().createAttribute(element, str, str2);
    }

    public static CDATA createCDATA(String str) {
        return DocumentFactory.getInstance().createCDATA(str);
    }

    public static Comment createComment(String str) {
        return DocumentFactory.getInstance().createComment(str);
    }

    public static Document createDocument() {
        return getDocumentFactory().createDocument();
    }

    public static Document createDocument(Element element) {
        return getDocumentFactory().createDocument(element);
    }

    public static Element createElement(QName qName) {
        return getDocumentFactory().createElement(qName);
    }

    public static Element createElement(String str) {
        return getDocumentFactory().createElement(str);
    }

    public static Entity createEntity(String str, String str2) {
        return DocumentFactory.getInstance().createEntity(str, str2);
    }

    public static Namespace createNamespace(String str, String str2) {
        return DocumentFactory.getInstance().createNamespace(str, str2);
    }

    public static ProcessingInstruction createProcessingInstruction(String str, String str2) {
        return getDocumentFactory().createProcessingInstruction(str, str2);
    }

    public static ProcessingInstruction createProcessingInstruction(String str, Map map) {
        return getDocumentFactory().createProcessingInstruction(str, map);
    }

    public static QName createQName(String str) {
        return getDocumentFactory().createQName(str);
    }

    public static QName createQName(String str, Namespace namespace) {
        return getDocumentFactory().createQName(str, namespace);
    }

    public static Text createText(String str) {
        return DocumentFactory.getInstance().createText(str);
    }

    public static XPath createXPath(String str) {
        return getDocumentFactory().createXPath(str);
    }

    public static NodeFilter createXPathFilter(String str) {
        return getDocumentFactory().createXPathFilter(str);
    }

    private static DocumentFactory getDocumentFactory() {
        return DocumentFactory.getInstance();
    }

    private static String getEncoding(String str) {
        String strTrim = str.trim();
        if (strTrim.startsWith("<?xml")) {
            StringTokenizer stringTokenizer = new StringTokenizer(strTrim.substring(0, strTrim.indexOf("?>")), " =\"'");
            while (stringTokenizer.hasMoreTokens()) {
                if ("encoding".equals(stringTokenizer.nextToken())) {
                    if (!stringTokenizer.hasMoreTokens()) {
                        break;
                    }
                    return stringTokenizer.nextToken();
                }
            }
        }
        return null;
    }

    public static Element makeElement(Branch branch, String str) {
        Element elementAddElement;
        StringTokenizer stringTokenizer = new StringTokenizer(str, PackagingURIHelper.FORWARD_SLASH_STRING);
        if (branch instanceof Document) {
            Document document = (Document) branch;
            elementAddElement = document.getRootElement();
            String strNextToken = stringTokenizer.nextToken();
            if (elementAddElement == null) {
                elementAddElement = document.addElement(strNextToken);
            }
        } else {
            elementAddElement = (Element) branch;
        }
        Element element = null;
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken2 = stringTokenizer.nextToken();
            Element element2 = strNextToken2.indexOf(58) > 0 ? elementAddElement.element(elementAddElement.getQName(strNextToken2)) : elementAddElement.element(strNextToken2);
            elementAddElement = element2 == null ? elementAddElement.addElement(strNextToken2) : element2;
            element = elementAddElement;
        }
        return element;
    }

    public static Document parseText(String str) {
        SAXReader sAXReader = new SAXReader();
        String encoding = getEncoding(str);
        InputSource inputSource = new InputSource(new StringReader(str));
        inputSource.setEncoding(encoding);
        Document document = sAXReader.read(inputSource);
        if (document.getXMLEncoding() == null) {
            document.setXMLEncoding(encoding);
        }
        return document;
    }

    public static List selectNodes(String str, Node node) {
        return createXPath(str).selectNodes(node);
    }

    public static List selectNodes(String str, List list) {
        return createXPath(str).selectNodes(list);
    }

    public static void sort(List list, String str) {
        createXPath(str).sort(list);
    }

    public static void sort(List list, String str, boolean z10) {
        createXPath(str).sort(list, z10);
    }
}
