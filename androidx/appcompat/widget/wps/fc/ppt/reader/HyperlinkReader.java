package androidx.appcompat.widget.wps.fc.ppt.reader;

import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackagePart;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationship;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.PackageRelationshipTypes;
import androidx.appcompat.widget.wps.system.g;
import java.util.Hashtable;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class HyperlinkReader {
    private static HyperlinkReader hyperlink = new HyperlinkReader();
    private Map<String, Integer> link;

    public static HyperlinkReader instance() {
        return hyperlink;
    }

    public void disposs() {
        Map<String, Integer> map = this.link;
        if (map != null) {
            map.clear();
            this.link = null;
        }
    }

    public void getHyperlinkList(g gVar, PackagePart packagePart) {
        this.link = new Hashtable();
        for (PackageRelationship packageRelationship : packagePart.getRelationshipsByType(PackageRelationshipTypes.HYPERLINK_PART)) {
            String id2 = packageRelationship.getId();
            if (getLinkIndex(id2) < 0) {
                this.link.put(id2, Integer.valueOf(gVar.c().d().b(1, packageRelationship.getTargetURI().toString())));
            }
        }
    }

    public int getLinkIndex(String str) {
        Integer num;
        Map<String, Integer> map = this.link;
        if (map == null || map.size() <= 0 || (num = this.link.get(str)) == null) {
            return -1;
        }
        return num.intValue();
    }
}
