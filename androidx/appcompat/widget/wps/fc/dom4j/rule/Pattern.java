package androidx.appcompat.widget.wps.fc.dom4j.rule;

import androidx.appcompat.widget.wps.fc.dom4j.Node;
import androidx.appcompat.widget.wps.fc.dom4j.NodeFilter;

/* JADX INFO: loaded from: classes.dex */
public interface Pattern extends NodeFilter {
    public static final short ANY_NODE = 0;
    public static final double DEFAULT_PRIORITY = 0.5d;
    public static final short NONE = 9999;
    public static final short NUMBER_OF_TYPES = 14;

    short getMatchType();

    String getMatchesNodeName();

    double getPriority();

    Pattern[] getUnionPatterns();

    @Override // androidx.appcompat.widget.wps.fc.dom4j.NodeFilter
    boolean matches(Node node);
}
