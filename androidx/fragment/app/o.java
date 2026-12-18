package androidx.fragment.app;

import android.view.animation.DecelerateInterpolator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class o extends androidx.lifecycle.o {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f3757g = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f3760e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet<Fragment> f3758b = new HashSet<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap<String, o> f3759c = new HashMap<>();
    public final HashMap<String, androidx.lifecycle.q> d = new HashMap<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3761f = false;

    public static class a {
        public final androidx.lifecycle.o a() {
            return new o(true);
        }
    }

    public o(boolean z10) {
        this.f3760e = z10;
    }

    @Override // androidx.lifecycle.o
    public final void a() {
        DecelerateInterpolator decelerateInterpolator = j.F;
        this.f3761f = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o.class != obj.getClass()) {
            return false;
        }
        o oVar = (o) obj;
        return this.f3758b.equals(oVar.f3758b) && this.f3759c.equals(oVar.f3759c) && this.d.equals(oVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.f3759c.hashCode() + (this.f3758b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FragmentManagerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} Fragments (");
        Iterator<Fragment> it = this.f3758b.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            if (it.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") Child Non Config (");
        Iterator<String> it2 = this.f3759c.keySet().iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            if (it2.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(") ViewModelStores (");
        Iterator<String> it3 = this.d.keySet().iterator();
        while (it3.hasNext()) {
            sb2.append(it3.next());
            if (it3.hasNext()) {
                sb2.append(", ");
            }
        }
        sb2.append(')');
        return sb2.toString();
    }
}
