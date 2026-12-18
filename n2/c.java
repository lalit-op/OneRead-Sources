package n2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f14674b;

    public c(int i10) {
        this.f14673a = i10;
        if (i10 != 1) {
            this.f14674b = new HashMap();
        } else {
            this.f14674b = new HashMap(20);
        }
    }

    public final int a(w1.b bVar) {
        HashMap map = this.f14674b;
        int size = map.size();
        map.put(Integer.valueOf(size), bVar);
        return size;
    }

    public final void b() {
        Collection collectionValues;
        HashMap map = this.f14674b;
        switch (this.f14673a) {
            case 0:
                List<t2.b> list = (List) map.get((short) 3);
                if (list != null) {
                    for (t2.b bVar : list) {
                        bVar.f16157a = null;
                        bVar.f16158b = null;
                    }
                }
                break;
            default:
                if (map != null && (collectionValues = map.values()) != null) {
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        ((w1.b) it.next()).dispose();
                    }
                    map.clear();
                    break;
                }
                break;
        }
    }

    public final void c(short s10, Object obj) {
        HashMap map = this.f14674b;
        if (s10 != 3) {
            map.put(Short.valueOf(s10), obj);
            return;
        }
        List arrayList = (List) map.get((short) 3);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map.put(Short.valueOf(s10), arrayList);
        }
        arrayList.add((t2.b) obj);
    }
}
