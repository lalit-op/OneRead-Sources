package androidx.appcompat.widget.wps.fc.dom4j.tree;

import androidx.appcompat.widget.wps.fc.dom4j.Element;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DefaultProcessingInstruction extends FlyweightProcessingInstruction {
    private Element parent;

    public DefaultProcessingInstruction(Element element, String str, String str2) {
        super(str, str2);
        this.parent = element;
    }

    public DefaultProcessingInstruction(String str, String str2) {
        super(str, str2);
    }

    public DefaultProcessingInstruction(String str, Map map) {
        super(str, map);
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

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.FlyweightProcessingInstruction, androidx.appcompat.widget.wps.fc.dom4j.ProcessingInstruction
    public void setTarget(String str) {
        this.target = str;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public void setText(String str) {
        this.text = str;
        this.values = parseValues(str);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractProcessingInstruction, androidx.appcompat.widget.wps.fc.dom4j.ProcessingInstruction
    public void setValue(String str, String str2) {
        this.values.put(str, str2);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractProcessingInstruction, androidx.appcompat.widget.wps.fc.dom4j.ProcessingInstruction
    public void setValues(Map map) {
        this.values = map;
        this.text = toString(map);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public boolean supportsParent() {
        return true;
    }
}
