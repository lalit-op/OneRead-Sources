package w7;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class g<T, Y> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f17567a = new LinkedHashMap(100, 0.75f, true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f17568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17569c;

    public static final class a<Y> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Y f17570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f17571b;

        public a(Y y7, int i10) {
            this.f17570a = y7;
            this.f17571b = i10;
        }
    }

    public g(long j10) {
        this.f17568b = j10;
    }

    public final synchronized Y a(T t) {
        a aVar;
        aVar = (a) this.f17567a.get(t);
        return aVar != null ? aVar.f17570a : null;
    }

    public int b(Y y7) {
        return 1;
    }

    public void c(T t, Y y7) {
    }

    public final synchronized Y d(T t, Y y7) {
        int iB = b(y7);
        long j10 = iB;
        if (j10 >= this.f17568b) {
            c(t, y7);
            return null;
        }
        if (y7 != null) {
            this.f17569c += j10;
        }
        a aVar = (a) this.f17567a.put(t, y7 == null ? null : new a(y7, iB));
        if (aVar != null) {
            this.f17569c -= (long) aVar.f17571b;
            if (!aVar.f17570a.equals(y7)) {
                c(t, aVar.f17570a);
            }
        }
        e(this.f17568b);
        return aVar != null ? aVar.f17570a : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized void e(long j10) {
        while (this.f17569c > j10) {
            Iterator it = this.f17567a.entrySet().iterator();
            Map.Entry entry = (Map.Entry) it.next();
            a aVar = (a) entry.getValue();
            this.f17569c -= (long) aVar.f17571b;
            Object key = entry.getKey();
            it.remove();
            c(key, aVar.f17570a);
        }
    }
}
