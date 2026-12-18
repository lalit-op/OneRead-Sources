package rh;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends kotlin.text.f {
    public static final List V(c cVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = cVar.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        int size = arrayList.size();
        if (size != 0) {
            return size != 1 ? arrayList : fd.b.M(arrayList.get(0));
        }
        return EmptyList.INSTANCE;
    }
}
