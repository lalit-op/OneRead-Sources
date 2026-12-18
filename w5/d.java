package w5;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import p5.h;

/* JADX INFO: loaded from: classes.dex */
public abstract class d<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f17506f = h.e("ConstraintTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a6.a f17507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f17508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f17509c = new Object();
    public final LinkedHashSet d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public T f17510e;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List f17511a;

        public a(ArrayList arrayList) {
            this.f17511a = arrayList;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Iterator it = this.f17511a.iterator();
            while (it.hasNext()) {
                ((u5.a) it.next()).a(d.this.f17510e);
            }
        }
    }

    public d(Context context, a6.a aVar) {
        this.f17508b = context.getApplicationContext();
        this.f17507a = aVar;
    }

    public abstract T a();

    public final void b(v5.c cVar) {
        synchronized (this.f17509c) {
            if (this.d.remove(cVar) && this.d.isEmpty()) {
                e();
            }
        }
    }

    public final void c(T t) {
        synchronized (this.f17509c) {
            T t10 = this.f17510e;
            if (t10 != t && (t10 == null || !t10.equals(t))) {
                this.f17510e = t;
                ((a6.b) this.f17507a).f165c.execute(new a(new ArrayList(this.d)));
            }
        }
    }

    public abstract void d();

    public abstract void e();
}
