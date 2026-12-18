package u1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.appcompat.widget.wps.system.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f16389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f16390b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f16391c = new HashMap();
    public final HashMap d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final HashMap f16392e = new HashMap();

    public b(g gVar) {
        this.f16389a = gVar;
    }

    public final void a(byte b10, String str, String str2, int i10, int i11, boolean z10) {
        Bitmap bitmapA;
        HashMap map = this.f16391c;
        try {
            if (b10 == 3) {
                bitmapA = BitmapFactory.decodeFile(str2);
            } else {
                bitmapA = b10 == 2 ? h3.a.a(i10, i11, str, str2) : null;
            }
            if (this.f16389a == null || !(map.get(str2) == null || this.f16389a.getView() == null)) {
                if (bitmapA == null) {
                    d(str2);
                    return;
                }
                this.f16389a.c().g().a(str2, bitmapA);
                d(str2);
                if (z10) {
                    return;
                }
                this.f16389a.h(-268435456, null);
            }
        } catch (Exception e4) {
            if (this.f16389a == null || !(map.get(str2) == null || this.f16389a.getView() == null)) {
                this.f16389a.c().c().a(false, e4);
                d(str2);
            }
        } catch (OutOfMemoryError e10) {
            this.f16389a.c().g().getClass();
            if (e.f16400g.size() > 0) {
                this.f16389a.c().g().g();
                a(b10, str, str2, i10, i11, z10);
            } else {
                this.f16389a.c().c().a(false, e10);
                d(str2);
            }
        }
    }

    public final synchronized void b() {
        HashMap map = this.f16391c;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                try {
                    ((Thread) it.next()).interrupt();
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            this.f16391c.clear();
            this.d.clear();
            this.f16392e.clear();
        }
    }

    public final boolean c(String str) {
        boolean zContainsKey;
        synchronized (this.f16389a) {
            zContainsKey = this.d.containsKey(str);
        }
        return zContainsKey;
    }

    public final void d(String str) {
        Thread thread;
        synchronized (this.f16389a) {
            HashMap map = this.f16391c;
            if (map != null) {
                this.f16390b.remove((Thread) map.remove(str));
                List list = (List) this.d.remove(str);
                ArrayList arrayList = null;
                for (int i10 = 0; i10 < list.size(); i10++) {
                    int iIntValue = ((Integer) list.get(i10)).intValue();
                    List list2 = (List) this.f16392e.get(Integer.valueOf(iIntValue));
                    list2.remove(str);
                    if (list2.size() == 0) {
                        this.f16392e.remove(Integer.valueOf(iIntValue));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(Integer.valueOf(iIntValue));
                    }
                }
                if (this.f16390b.size() > 0) {
                    List list3 = (List) this.f16392e.get(Integer.valueOf(this.f16389a.p()));
                    if (list3 == null || list3.size() <= 0) {
                        ArrayList arrayList2 = this.f16390b;
                        thread = (Thread) arrayList2.get(arrayList2.size() - 1);
                        if (thread != null) {
                            thread.start();
                        }
                    } else {
                        thread = (Thread) this.f16391c.get(list3.get(0));
                        if (thread != null) {
                            thread.start();
                        }
                    }
                }
                if (arrayList != null && arrayList.size() > 0) {
                    if (arrayList.contains(Integer.valueOf(this.f16389a.p()))) {
                        this.f16389a.h(536870922, null);
                    }
                    this.f16389a.h(27, arrayList);
                }
                if (this.f16391c.size() == 0) {
                    this.f16389a.h(26, Boolean.FALSE);
                }
            }
        }
    }
}
