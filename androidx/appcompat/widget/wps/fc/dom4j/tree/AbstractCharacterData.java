package androidx.appcompat.widget.wps.fc.dom4j.tree;

import androidx.appcompat.widget.wps.fc.dom4j.CharacterData;
import androidx.appcompat.widget.wps.fc.dom4j.Element;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractCharacterData extends AbstractNode implements CharacterData {
    @Override // androidx.appcompat.widget.wps.fc.dom4j.CharacterData
    public void appendText(String str) {
        setText(getText() + str);
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getPath(Element element) {
        Element parent = getParent();
        if (parent == null || parent == element) {
            return "text()";
        }
        return parent.getPath(element) + "/text()";
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    public String getUniquePath(Element element) {
        Element parent = getParent();
        if (parent == null || parent == element) {
            return "text()";
        }
        return parent.getUniquePath(element) + "/text()";
    }
}
