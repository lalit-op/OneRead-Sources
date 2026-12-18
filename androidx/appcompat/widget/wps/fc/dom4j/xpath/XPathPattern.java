package androidx.appcompat.widget.wps.fc.dom4j.xpath;

import androidx.appcompat.widget.wps.fc.dom4j.Node;
import androidx.appcompat.widget.wps.fc.dom4j.rule.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class XPathPattern implements Pattern {
    private Pattern pattern;
    private String text;

    public XPathPattern(Pattern pattern) {
    }

    public XPathPattern(String str) {
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.rule.Pattern
    public short getMatchType() {
        return this.pattern.getMatchType();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.rule.Pattern
    public String getMatchesNodeName() {
        return this.pattern.getMatchesNodeName();
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.rule.Pattern
    public double getPriority() {
        return this.pattern.getPriority();
    }

    public String getText() {
        return this.text;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.rule.Pattern
    public Pattern[] getUnionPatterns() {
        Pattern[] unionPatterns = this.pattern.getUnionPatterns();
        if (unionPatterns == null) {
            return null;
        }
        int length = unionPatterns.length;
        XPathPattern[] xPathPatternArr = new XPathPattern[length];
        for (int i10 = 0; i10 < length; i10++) {
            xPathPatternArr[i10] = new XPathPattern(unionPatterns[i10]);
        }
        return xPathPatternArr;
    }

    @Override // androidx.appcompat.widget.wps.fc.dom4j.rule.Pattern, androidx.appcompat.widget.wps.fc.dom4j.NodeFilter
    public boolean matches(Node node) {
        return false;
    }
}
