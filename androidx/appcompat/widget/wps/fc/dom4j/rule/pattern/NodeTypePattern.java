package androidx.appcompat.widget.wps.fc.dom4j.rule.pattern;

import androidx.appcompat.widget.wps.fc.dom4j.Node;
import androidx.appcompat.widget.wps.fc.dom4j.rule.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class NodeTypePattern implements Pattern {
    public static final NodeTypePattern ANY_ATTRIBUTE = new NodeTypePattern(2);
    public static final NodeTypePattern ANY_COMMENT = new NodeTypePattern(8);
    public static final NodeTypePattern ANY_DOCUMENT = new NodeTypePattern(9);
    public static final NodeTypePattern ANY_ELEMENT = new NodeTypePattern(1);
    public static final NodeTypePattern ANY_PROCESSING_INSTRUCTION = new NodeTypePattern(7);
    public static final NodeTypePattern ANY_TEXT = new NodeTypePattern(3);
    private short nodeType;

    public NodeTypePattern(short s10) {
        this.nodeType = s10;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.rule.Pattern
    public short getMatchType() {
        return this.nodeType;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.rule.Pattern
    public String getMatchesNodeName() {
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.rule.Pattern
    public double getPriority() {
        return 0.5d;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.rule.Pattern
    public Pattern[] getUnionPatterns() {
        return null;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.rule.Pattern, androidx.appcompat.widget.wps.fc.dom4j.NodeFilter
    public boolean matches(Node node) {
        return node.getNodeType() == this.nodeType;
    }
}
