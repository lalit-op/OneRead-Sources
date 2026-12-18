package ve;

import android.util.Log;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f17284c = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f17285a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17286b = new Object();

    /* JADX INFO: renamed from: ve.a$a, reason: collision with other inner class name */
    public static class C0212a {
        public final boolean equals(Object obj) {
            if (!(obj instanceof C0212a)) {
                return false;
            }
            ((C0212a) obj).getClass();
            throw null;
        }

        public final int hashCode() {
            throw null;
        }
    }

    public static class b extends LifecycleCallback {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final ArrayList f17287b;

        public b(mb.f fVar) {
            super(fVar);
            this.f17287b = new ArrayList();
            fVar.f("StorageOnStopCallback", this);
        }

        @Override // com.google.android.gms.common.api.internal.LifecycleCallback
        public final void h() {
            ArrayList<C0212a> arrayList;
            synchronized (this.f17287b) {
                arrayList = new ArrayList(this.f17287b);
                this.f17287b.clear();
            }
            for (C0212a c0212a : arrayList) {
                if (c0212a != null) {
                    Log.d("StorageOnStopCallback", "removing subscription from activity.");
                    c0212a.getClass();
                    throw null;
                }
            }
        }

        public final void i(C0212a c0212a) {
            synchronized (this.f17287b) {
                this.f17287b.remove(c0212a);
            }
        }
    }

    public final void a(Object obj) {
        synchronized (this.f17286b) {
            C0212a c0212a = (C0212a) this.f17285a.get(obj);
            if (c0212a != null) {
                c0212a.getClass();
                mb.f fVarB = LifecycleCallback.b(new mb.e(null));
                b bVar = (b) fVarB.l(b.class, "StorageOnStopCallback");
                if (bVar == null) {
                    bVar = new b(fVarB);
                }
                bVar.i(c0212a);
            }
        }
    }
}
