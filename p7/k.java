package p7;

import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class k extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p7.a f15229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashSet f15231c;
    public com.bumptech.glide.j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f15232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Fragment f15233f;

    public class a implements m {
        public a() {
        }

        public final String toString() {
            return super.toString() + "{fragment=" + k.this + "}";
        }
    }

    public k() {
        p7.a aVar = new p7.a();
        this.f15230b = new a();
        this.f15231c = new HashSet();
        this.f15229a = aVar;
    }

    public final void a(Activity activity) {
        k kVar = this.f15232e;
        if (kVar != null) {
            kVar.f15231c.remove(this);
            this.f15232e = null;
        }
        l lVar = com.bumptech.glide.b.b(activity).f5346f;
        lVar.getClass();
        k kVarH = lVar.h(activity.getFragmentManager(), null);
        this.f15232e = kVarH;
        if (equals(kVarH)) {
            return;
        }
        this.f15232e.f15231c.add(this);
    }

    @Override // android.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            a(activity);
        } catch (IllegalStateException e4) {
            if (Log.isLoggable("RMFragment", 5)) {
                Log.w("RMFragment", "Unable to register fragment with root", e4);
            }
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.f15229a.c();
        k kVar = this.f15232e;
        if (kVar != null) {
            kVar.f15231c.remove(this);
            this.f15232e = null;
        }
    }

    @Override // android.app.Fragment
    public final void onDetach() {
        super.onDetach();
        k kVar = this.f15232e;
        if (kVar != null) {
            kVar.f15231c.remove(this);
            this.f15232e = null;
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        this.f15229a.d();
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f15229a.e();
    }

    @Override // android.app.Fragment
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{parent=");
        Fragment parentFragment = getParentFragment();
        if (parentFragment == null) {
            parentFragment = this.f15233f;
        }
        sb2.append(parentFragment);
        sb2.append("}");
        return sb2.toString();
    }
}
