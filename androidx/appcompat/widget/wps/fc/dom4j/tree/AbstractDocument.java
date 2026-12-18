package androidx.appcompat.widget.wps.fc.dom4j.tree;

import androidx.appcompat.widget.wps.fc.dom4j.Document;
import androidx.appcompat.widget.wps.fc.dom4j.DocumentType;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.IllegalAddException;
import androidx.appcompat.widget.wps.fc.dom4j.Node;
import androidx.appcompat.widget.wps.fc.dom4j.QName;
import androidx.appcompat.widget.wps.fc.dom4j.Visitor;
import androidx.appcompat.widget.wps.fc.dom4j.io.OutputFormat;
import androidx.appcompat.widget.wps.fc.dom4j.io.XMLWriter;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagingURIHelper;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractDocument extends AbstractBranch implements Document {
    protected String encoding;

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public void accept(Visitor visitor) {
        visitor.visit(this);
        DocumentType docType = getDocType();
        if (docType != null) {
            visitor.visit(docType);
        }
        List listContent = content();
        if (listContent != null) {
            for (Object obj : listContent) {
                if (obj instanceof String) {
                    visitor.visit(getDocumentFactory().createText((String) obj));
                } else {
                    ((Node) obj).accept(visitor);
                }
            }
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public void add(Element element) {
        checkAddElementAllowed(element);
        super.add(element);
        rootElementAdded(element);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Document
    public Document addComment(String str) {
        add(getDocumentFactory().createComment(str));
        return this;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public Element addElement(QName qName) {
        Element elementCreateElement = getDocumentFactory().createElement(qName);
        add(elementCreateElement);
        return elementCreateElement;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public Element addElement(String str) {
        Element elementCreateElement = getDocumentFactory().createElement(str);
        add(elementCreateElement);
        return elementCreateElement;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public Element addElement(String str, String str2) {
        Element elementCreateElement = getDocumentFactory().createElement(str, str2);
        add(elementCreateElement);
        return elementCreateElement;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Document
    public Document addProcessingInstruction(String str, String str2) {
        add(getDocumentFactory().createProcessingInstruction(str, str2));
        return this;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Document
    public Document addProcessingInstruction(String str, Map map) {
        add(getDocumentFactory().createProcessingInstruction(str, map));
        return this;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public String asXML() {
        OutputFormat outputFormat = new OutputFormat();
        outputFormat.setEncoding(this.encoding);
        try {
            StringWriter stringWriter = new StringWriter();
            XMLWriter xMLWriter = new XMLWriter(stringWriter, outputFormat);
            xMLWriter.write((Document) this);
            xMLWriter.flush();
            return stringWriter.toString();
        } catch (IOException e4) {
            throw new RuntimeException("IOException while generating textual representation: " + e4.getMessage());
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public Node asXPathResult(Element element) {
        return this;
    }

    public void checkAddElementAllowed(Element element) {
        Element rootElement = getRootElement();
        if (rootElement == null) {
            return;
        }
        throw new IllegalAddException(this, element, "Cannot add another element to this Document as it already has a root element of: " + rootElement.getQualifiedName());
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch
    public void childAdded(Node node) {
        if (node != null) {
            node.setDocument(this);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch
    public void childRemoved(Node node) {
        if (node != null) {
            node.setDocument(null);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public Document getDocument() {
        return this;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public short getNodeType() {
        return (short) 9;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getPath(Element element) {
        return PackagingURIHelper.FORWARD_SLASH_STRING;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getStringValue() {
        Element rootElement = getRootElement();
        return rootElement != null ? rootElement.getStringValue() : "";
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getUniquePath(Element element) {
        return PackagingURIHelper.FORWARD_SLASH_STRING;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Document
    public String getXMLEncoding() {
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Branch
    public void normalize() {
        Element rootElement = getRootElement();
        if (rootElement != null) {
            rootElement.normalize();
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractBranch, androidx.appcompat.widget.wps.fc.dom4j.Branch
    public boolean remove(Element element) {
        boolean zRemove = super.remove(element);
        if (getRootElement() != null && zRemove) {
            setRootElement(null);
        }
        element.setDocument(null);
        return zRemove;
    }

    public abstract void rootElementAdded(Element element);

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Document
    public void setRootElement(Element element) {
        clearContent();
        if (element != null) {
            super.add(element);
            rootElementAdded(element);
        }
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Document
    public void setXMLEncoding(String str) {
        this.encoding = str;
    }

    public String toString() {
        return super.toString() + " [Document: name " + getName() + "]";
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public void write(Writer writer) throws IOException {
        OutputFormat outputFormat = new OutputFormat();
        outputFormat.setEncoding(this.encoding);
        new XMLWriter(writer, outputFormat).write((Document) this);
    }
}
