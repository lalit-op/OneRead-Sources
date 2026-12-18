package androidx.work;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import p5.f;

/* JADX INFO: loaded from: classes.dex */
public final class OverwritingInputMerger extends f {
    @Override // p5.f
    public final b a(ArrayList arrayList) throws Throwable {
        b.a aVar = new b.a();
        HashMap map = new HashMap();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            map.putAll(Collections.unmodifiableMap(((b) it.next()).f4399a));
        }
        aVar.a(map);
        b bVar = new b(aVar.f4400a);
        b.b(bVar);
        return bVar;
    }
}
