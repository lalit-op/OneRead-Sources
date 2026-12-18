package androidx.appcompat.widget.wps.fc.dom4j.rule.pattern;

import androidx.appcompat.widget.wps.fc.dom4j.Node;
import androidx.appcompat.widget.wps.fc.dom4j.NodeFilter;
import androidx.appcompat.widget.wps.fc.dom4j.rule.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class DefaultPattern implements Pattern {
    private NodeFilter filter;

    public DefaultPattern(NodeFilter nodeFilter) {
        this.filter = nodeFilter;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.rule.Pattern
    public short getMatchType() {
        return (short) 0;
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
        return this.filter.matches(node);
    }
}
