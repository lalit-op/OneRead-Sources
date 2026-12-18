package androidx.appcompat.widget.wps.fc.dom4j.tree;

import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.Node;

/* JADX INFO: loaded from: classes.dex */
public class FlyweightComment extends AbstractComment {
    protected String text;

    public FlyweightComment(String str) {
        this.text = str;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode
    public Node createXPathResult(Element element) {
        return new DefaultComment(element, getText());
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getText() {
        return this.text;
    }
}
