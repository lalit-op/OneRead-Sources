package androidx.appcompat.widget.wps.fc.dom4j.tree;

import androidx.appcompat.widget.wps.fc.dom4j.Text;
import androidx.appcompat.widget.wps.fc.dom4j.Visitor;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractText extends AbstractCharacterData implements Text {
    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public String asXML() {
        return getText();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public short getNodeType() {
        return (short) 3;
    }

    public String toString() {
        return super.toString() + " [Text: \"" + getText() + "\"]";
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.tree.AbstractNode, androidx.appcompat.widget.wps.fc.dom4j.Node
    public void write(Writer writer) throws IOException {
        writer.write(getText());
    }
}
