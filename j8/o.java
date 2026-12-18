package j8;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final je.e f12968a;

    static {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        je.d dVar = je.e.a.f13175a;
        map.put(o.class, e.f12932a);
        map2.remove(o.class);
        map.put(m8.a.class, a.f12920a);
        map2.remove(m8.a.class);
        map.put(m8.e.class, g.f12937a);
        map2.remove(m8.e.class);
        map.put(m8.c.class, d.f12929a);
        map2.remove(m8.c.class);
        map.put(LogEventDropped.class, c.f12926a);
        map2.remove(LogEventDropped.class);
        map.put(m8.b.class, b.f12924a);
        map2.remove(m8.b.class);
        map.put(m8.d.class, f.f12934a);
        map2.remove(m8.d.class);
        f12968a = new je.e(new HashMap(map), new HashMap(map2), dVar);
    }

    public abstract m8.a a();
}
