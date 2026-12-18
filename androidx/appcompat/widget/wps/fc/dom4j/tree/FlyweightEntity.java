package androidx.appcompat.widget.wps.fc.dom4j.tree;

import androidx.appcompat.widget.wps.fc.dom4j.Element;
import androidx.appcompat.widget.wps.fc.dom4j.Node;

/* JADX INFO: loaded from: classes.dex */
public class FlyweightEntity extends AbstractEntity {
    protected String name;
    protected String text;

    public FlyweightEntity() {
    }

    public FlyweightEntity(String str) {
        this.name = str;
    }

    public FlyweightEntity(String str, String str2) {
        this.name = str;
        this.text = str2;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode
    public Node createXPathResult(Element element) {
        return new DefaultEntity(element, getName(), getText());
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getName() {
        return this.name;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getText() {
        return this.text;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public void setText(String str) {
        if (this.text == null) {
            throw new UnsupportedOperationException("This Entity is read-only. It cannot be modified");
        }
        this.text = str;
    }
}
