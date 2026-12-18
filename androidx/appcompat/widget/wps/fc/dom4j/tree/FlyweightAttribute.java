package androidx.appcompat.widget.wps.fc.dom4j.tree;

import androidx.appcompat.widget.wps.fc.dom4j.Namespace;
import androidx.appcompat.widget.wps.fc.dom4j.QName;

/* JADX INFO: loaded from: classes.dex */
public class FlyweightAttribute extends AbstractAttribute {
    private QName qname;
    protected String value;

    public FlyweightAttribute(QName qName) {
        this.qname = qName;
    }

    public FlyweightAttribute(QName qName, String str) {
        this.qname = qName;
        this.value = str;
    }

    public FlyweightAttribute(String str, String str2) {
        this.qname = getDocumentFactory().createQName(str);
        this.value = str2;
    }

    public FlyweightAttribute(String str, String str2, Namespace namespace) {
        this.qname = getDocumentFactory().createQName(str, namespace);
        this.value = str2;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Attribute
    public QName getQName() {
        return this.qname;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Attribute
    public String getValue() {
        return this.value;
    }
}
