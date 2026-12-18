package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f3844b;

    public z(ArrayList arrayList, t3.b bVar) {
        this.f3843a = arrayList;
        this.f3844b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        ArrayList arrayList = this.f3843a;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view = (View) arrayList.get(i10);
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            String strK = n4.n.h.k(view);
            if (strK != null) {
                Iterator it = this.f3844b.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = null;
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    if (strK.equals(entry.getValue())) {
                        str = (String) entry.getKey();
                        break;
                    }
                }
                n4.n.h.v(view, str);
            }
        }
    }
}
