package androidx.appcompat.widget.wps.fc.dom4j;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface ProcessingInstruction extends Node {
    String getTarget();

    @Override // androidx.appcompat.widget.wps.fc.dom4j.Node
    String getText();

    String getValue(String str);

    Map getValues();

    boolean removeValue(String str);

    void setTarget(String str);

    void setValue(String str, String str2);

    void setValues(Map map);
}
