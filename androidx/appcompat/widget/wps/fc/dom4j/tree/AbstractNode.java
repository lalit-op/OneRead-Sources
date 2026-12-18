package androidx.appcompat.widget.wps.fc.dom4j.tree;

import androidx.appcompat.widget.wps.fc.dom4j.Branch;
import androidx.appcompat.widget.wps.fc.dom4j.Document;
import androidx.appcompat.widget.wps.fc.dom4j.DocumentFactory;
import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.Node;
import androidx.appcompat.widget.wps.fc.dom4j.NodeFilter;
import androidx.appcompat.widget.wps.fc.dom4j.XPath;
import androidx.appcompat.widget.wps.fc.dom4j.rule.Pattern;
import java.io.IOException;
import java.io.Serializable;
import java.io.Writer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractNode implements Node, Cloneable, Serializable {
    protected static final String[] NODE_TYPE_NAMES = {"Node", "Element", "Attribute", "Text", "CDATA", "Entity", "Entity", "ProcessingInstruction", "Comment", "Document", "DocumentType", "DocumentFragment", "Notation", "Namespace", "Unknown"};
    private static final DocumentFactory DOCUMENT_FACTORY = DocumentFactory.getInstance();

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public Node asXPathResult(Element element) {
        return supportsParent() ? this : createXPathResult(element);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public Object clone() {
        if (isReadOnly()) {
            return this;
        }
        try {
            Node node = (Node) super.clone();
            node.setParent(null);
            node.setDocument(null);
            return node;
        } catch (CloneNotSupportedException e4) {
            throw new RuntimeException("This should never happen. Caught: " + e4);
        }
    }

    public Pattern createPattern(String str) {
        return getDocumentFactory().createPattern(str);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public XPath createXPath(String str) {
        return getDocumentFactory().createXPath(str);
    }

    public NodeFilter createXPathFilter(String str) {
        return getDocumentFactory().createXPathFilter(str);
    }

    public Node createXPathResult(Element element) {
        throw new RuntimeException("asXPathResult() not yet implemented fully for: " + this);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public Node detach() {
        Branch parent = getParent();
        if (parent != null || (parent = getDocument()) != null) {
            parent.remove(this);
        }
        setParent(null);
        setDocument(null);
        return this;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public Document getDocument() {
        Element parent = getParent();
        if (parent != null) {
            return parent.getDocument();
        }
        return null;
    }

    public DocumentFactory getDocumentFactory() {
        return DOCUMENT_FACTORY;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getName() {
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public short getNodeType() {
        return (short) 14;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getNodeTypeName() {
        short nodeType = getNodeType();
        if (nodeType < 0) {
            return "Unknown";
        }
        String[] strArr = NODE_TYPE_NAMES;
        return nodeType >= strArr.length ? "Unknown" : strArr[nodeType];
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public Element getParent() {
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getPath() {
        return getPath(null);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getStringValue() {
        return getText();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getText() {
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getUniquePath() {
        return getUniquePath(null);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public boolean hasContent() {
        return false;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public boolean isReadOnly() {
        return true;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public boolean matches(String str) {
        return createXPathFilter(str).matches(this);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public Number numberValueOf(String str) {
        return createXPath(str).numberValueOf(this);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public List selectNodes(String str) {
        return createXPath(str).selectNodes(this);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public List selectNodes(String str, String str2) {
        return selectNodes(str, str2, false);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public List selectNodes(String str, String str2, boolean z10) {
        return createXPath(str).selectNodes(this, createXPath(str2), z10);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public Object selectObject(String str) {
        return createXPath(str).evaluate(this);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public Node selectSingleNode(String str) {
        return createXPath(str).selectSingleNode(this);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public void setDocument(Document document) {
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public void setName(String str) {
        throw new UnsupportedOperationException("This node cannot be modified");
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public void setParent(Element element) {
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public void setText(String str) {
        throw new UnsupportedOperationException("This node cannot be modified");
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public boolean supportsParent() {
        return false;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public String valueOf(String str) {
        return createXPath(str).valueOf(this);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public void write(Writer writer) throws IOException {
        writer.write(asXML());
    }
}
