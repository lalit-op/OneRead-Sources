package m0;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends Fragment implements e {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final /* synthetic */ int f14262f0 = 0;
    public View Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f14263a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f14264b0;
    public long c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Handler f14265d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final defpackage.a f14266e0;

    public c() {
        new LinkedHashMap();
        this.f14265d0 = new Handler(Looper.getMainLooper());
        this.f14266e0 = new defpackage.a(this, 11);
    }

    @Override // m0.e
    public final Handler C() {
        return this.f14265d0;
    }

    @Override // m0.e
    public final boolean D() {
        return this.f14264b0;
    }

    @Override // m0.d
    public final void H() {
        if (u()) {
            G();
        } else {
            t(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View R(LayoutInflater inflater, ViewGroup viewGroup) {
        f.f(inflater, "inflater");
        androidx.fragment.app.e eVarA = A();
        if (eVarA != null) {
            e.a.d(this, eVarA);
        }
        View viewInflate = inflater.inflate(t0(), viewGroup, false);
        f.e(viewInflate, "inflater.inflate(getLayoutResId(), container, false)");
        this.Z = viewInflate;
        androidx.fragment.app.e eVarA2 = A();
        if (eVarA2 != null) {
            v0(eVarA2);
            w0(eVarA2);
        }
        View view = this.Z;
        if (view != null) {
            return view;
        }
        f.k("rootView");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public void T() {
        this.B = true;
        androidx.fragment.app.e eVarA = A();
        if (eVarA != null) {
            e.a.e(this, eVarA);
            fd.b.f11340n = false;
        }
        r0();
    }

    @Override // androidx.fragment.app.Fragment
    public final void W(boolean z10) {
        boolean z11 = !z10;
        this.f14263a0 = z11;
        androidx.fragment.app.e eVarA = A();
        if (eVarA != null && z11) {
            u0(eVarA);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void X() {
        if (!this.x) {
            this.f14263a0 = false;
            A();
        }
        this.B = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Y() {
        if (!this.x) {
            this.f14263a0 = true;
            androidx.fragment.app.e eVarA = A();
            if (eVarA != null) {
                u0(eVarA);
            }
        }
        this.B = true;
    }

    @Override // m0.e
    public final void k(long j10) {
        this.c0 = j10;
    }

    @Override // m0.e
    public final Runnable p() {
        return this.f14266e0;
    }

    public abstract void r0();

    public final View s0(int i10) {
        View view = this.Z;
        if (view == null) {
            f.k("rootView");
            throw null;
        }
        View viewFindViewById = view.findViewById(i10);
        f.e(viewFindViewById, "rootView.findViewById(viewResId)");
        return viewFindViewById;
    }

    @Override // m0.e
    public final void t(boolean z10) {
        this.f14264b0 = z10;
    }

    public abstract int t0();

    @Override // m0.e
    public final boolean u() {
        return this.f14263a0;
    }

    public abstract void u0(androidx.fragment.app.e eVar);

    public abstract void v0(androidx.fragment.app.e eVar);

    public abstract void w0(androidx.fragment.app.e eVar);

    @Override // m0.e
    public final long y() {
        return this.c0;
    }

    @Override // m0.d
    public final void z() {
        e.a.c(this);
    }
}
