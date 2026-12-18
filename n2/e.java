package n2;

import androidx.appcompat.widget.wps.system.q;
import i2.k;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q f14696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14697b;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public s2.d f14705k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f14706l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ConcurrentHashMap f14698c = new ConcurrentHashMap(5);
    public ConcurrentHashMap d = new ConcurrentHashMap(20);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ConcurrentHashMap f14699e = new ConcurrentHashMap(20);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ConcurrentHashMap f14701g = new ConcurrentHashMap(80);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ConcurrentHashMap f14702h = new ConcurrentHashMap(20);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ConcurrentHashMap f14704j = new ConcurrentHashMap(20);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ConcurrentHashMap f14703i = new ConcurrentHashMap(20);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ConcurrentHashMap f14700f = new ConcurrentHashMap();

    public e(boolean z10) {
        this.f14706l = z10;
    }

    public static boolean n(r2.e eVar) {
        if (eVar == null) {
            return false;
        }
        return eVar.e() > 0 || eVar.g() > 0 || eVar.f() > 0 || eVar.d() > 0 || eVar.h() != -1;
    }

    public final int a(int i10) {
        if (!this.f14699e.containsValue(Integer.valueOf(i10))) {
            int size = this.f14699e.size() - 1;
            while (this.f14699e.get(Integer.valueOf(size)) != null) {
                size++;
            }
            this.f14699e.put(Integer.valueOf(size), Integer.valueOf(i10));
            return size;
        }
        Iterator it = this.f14699e.keySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue = ((Integer) it.next()).intValue();
            if (((Integer) this.f14699e.get(Integer.valueOf(iIntValue))).intValue() == i10) {
                break;
            }
        }
        return iIntValue;
    }

    public final void b(int i10, int i11) {
        this.f14699e.put(Integer.valueOf(i10), Integer.valueOf(i11));
    }

    public final void c(int i10, String str) {
        this.f14704j.put(str, Integer.valueOf(i10));
    }

    public final int d(Object obj) {
        if (obj == null) {
            return -1;
        }
        ConcurrentHashMap concurrentHashMap = this.f14702h;
        concurrentHashMap.put(Integer.valueOf(concurrentHashMap.size()), obj);
        return this.f14702h.size() - 1;
    }

    public final void e(int i10, int i11) {
        this.f14703i.put(Integer.valueOf(i10), Integer.valueOf(i11));
    }

    public final r2.e f(int i10) {
        return (r2.e) this.f14701g.get(Integer.valueOf(i10));
    }

    public final int g(int i10, boolean z10) {
        Integer num = (Integer) this.f14699e.get(Integer.valueOf(i10));
        if (num == null && i10 >= 0 && i10 <= 7) {
            num = (Integer) this.f14699e.get(8);
        }
        if (num == null) {
            return z10 ? -16777216 : -1;
        }
        return num.intValue();
    }

    public final h2.a h(int i10) {
        return (h2.a) this.d.get(Integer.valueOf(i10));
    }

    public final Object i(int i10) {
        return this.f14702h.get(Integer.valueOf(i10));
    }

    public final String j(int i10) {
        Object obj = this.f14702h.get(Integer.valueOf(i10));
        if (obj instanceof k) {
            return ((k) obj).getText();
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final d k(int i10) {
        if (i10 < 0 || i10 >= this.f14698c.size()) {
            return null;
        }
        return (d) this.f14698c.get(Integer.valueOf(i10));
    }

    public final d l(String str) {
        for (d dVar : this.f14698c.values()) {
            if (dVar.f14686m.equals(str)) {
                return dVar;
            }
        }
        return null;
    }

    public int m(d dVar) {
        Iterator it = this.f14698c.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (((d) this.f14698c.get(Integer.valueOf(iIntValue))).equals(dVar)) {
                return iIntValue;
            }
        }
        return -1;
    }
}
