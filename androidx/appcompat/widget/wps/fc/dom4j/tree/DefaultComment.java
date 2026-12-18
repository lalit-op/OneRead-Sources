package androidx.appcompat.widget.wps.fc.dom4j.tree;

import androidx.appcompat.widget.wps.fc.dom4j.Element;

/* JADX INFO: loaded from: classes.dex */
public class DefaultComment extends FlyweightComment {
    private Element parent;

    public DefaultComment(Element element, String str) {
        super(str);
        this.parent = element;
    }

    public DefaultComment(String str) {
        super(str);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public Element getParent() {
        return this.parent;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public boolean isReadOnly() {
        return false;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public void setParent(Element element) {
        this.parent = element;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public void setText(String str) {
        this.text = str;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public boolean supportsParent() {
        return true;
    }
}
