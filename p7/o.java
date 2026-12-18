package p7;

import android.content.Context;
import android.util.Log;
import androidx.fragment.app.Fragment;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class o extends Fragment {
    public final p7.a Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final a f15247a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final HashSet f15248b0;
    public o c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public com.bumptech.glide.j f15249d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Fragment f15250e0;

    public class a implements m {
        public a() {
        }

        public final String toString() {
            return super.toString() + "{fragment=" + o.this + "}";
        }
    }

    public o() {
        p7.a aVar = new p7.a();
        this.f15247a0 = new a();
        this.f15248b0 = new HashSet();
        this.Z = aVar;
    }

    @Override // androidx.fragment.app.Fragment
    public final void P(Context context) {
        super.P(context);
        Fragment fragment = this;
        while (true) {
            Fragment fragment2 = fragment.t;
            if (fragment2 == null) {
                break;
            } else {
                fragment = fragment2;
            }
        }
        androidx.fragment.app.j jVar = fragment.f3647q;
        if (jVar == null) {
            if (Log.isLoggable("SupportRMFragment", 5)) {
                Log.w("SupportRMFragment", "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                r0(K(), jVar);
            } catch (IllegalStateException e4) {
                if (Log.isLoggable("SupportRMFragment", 5)) {
                    Log.w("SupportRMFragment", "Unable to register fragment with root", e4);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void S() {
        this.B = true;
        this.Z.c();
        o oVar = this.c0;
        if (oVar != null) {
            oVar.f15248b0.remove(this);
            this.c0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void U() {
        this.B = true;
        this.f15250e0 = null;
        o oVar = this.c0;
        if (oVar != null) {
            oVar.f15248b0.remove(this);
            this.c0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void a0() {
        this.B = true;
        this.Z.d();
    }

    @Override // androidx.fragment.app.Fragment
    public final void b0() {
        this.B = true;
        this.Z.e();
    }

    public final void r0(Context context, androidx.fragment.app.j jVar) {
        o oVar = this.c0;
        if (oVar != null) {
            oVar.f15248b0.remove(this);
            this.c0 = null;
        }
        o oVarI = com.bumptech.glide.b.b(context).f5346f.i(jVar, null);
        this.c0 = oVarI;
        if (equals(oVarI)) {
            return;
        }
        this.c0.f15248b0.add(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{parent=");
        Fragment fragment = this.t;
        if (fragment == null) {
            fragment = this.f15250e0;
        }
        sb2.append(fragment);
        sb2.append("}");
        return sb2.toString();
    }
}
