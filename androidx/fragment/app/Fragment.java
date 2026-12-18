package androidx.fragment.app;

import android.animation.Animator;
import android.annotation.SuppressLint;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, androidx.lifecycle.f, androidx.lifecycle.r, androidx.savedstate.c {
    public static final Object Y = new Object();
    public boolean B;
    public ViewGroup C;
    public View D;
    public View E;
    public boolean F;
    public a H;
    public boolean I;
    public boolean J;
    public float K;
    public boolean L;
    public c0 O;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Bundle f3633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SparseArray<Parcelable> f3634c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bundle f3635e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Fragment f3636f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3638h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3640j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3641k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3642l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3643m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3644n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3645o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3646p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public j f3647q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public h f3648r;
    public Fragment t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3650u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f3651v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f3652w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3653y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f3654z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3632a = 0;
    public String d = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f3637g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f3639i = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j f3649s = new j();
    public final boolean A = true;
    public boolean G = true;
    public Lifecycle.State M = Lifecycle.State.RESUMED;
    public final androidx.lifecycle.k<androidx.lifecycle.f> P = new androidx.lifecycle.k<>();
    public androidx.lifecycle.g N = new androidx.lifecycle.g(this);
    public androidx.savedstate.b X = new androidx.savedstate.b(this);

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$2, reason: invalid class name */
    class AnonymousClass2 implements androidx.lifecycle.d {
        public AnonymousClass2() {
        }

        @Override // androidx.lifecycle.d
        public final void a(androidx.lifecycle.f fVar, Lifecycle.Event event) {
            View view;
            if (event != Lifecycle.Event.ON_STOP || (view = Fragment.this.D) == null) {
                return;
            }
            view.cancelPendingInputEvents();
        }
    }

    public static class InstantiationException extends RuntimeException {
        public InstantiationException(String str, Exception exc) {
            super(str, exc);
        }
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public View f3656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Animator f3657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3658c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f3659e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f3660f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Object f3661g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Object f3662h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final Object f3663i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f3664j;

        public a() {
            Object obj = Fragment.Y;
            this.f3661g = obj;
            this.f3662h = obj;
            this.f3663i = obj;
        }
    }

    public Fragment() {
        this.N.a(new AnonymousClass2());
    }

    public final e A() {
        h hVar = this.f3648r;
        if (hVar == null) {
            return null;
        }
        return (e) hVar.f3703a;
    }

    public final View F() {
        a aVar = this.H;
        if (aVar == null) {
            return null;
        }
        return aVar.f3656a;
    }

    public final Animator I() {
        a aVar = this.H;
        if (aVar == null) {
            return null;
        }
        return aVar.f3657b;
    }

    public final j J() {
        if (this.f3648r != null) {
            return this.f3649s;
        }
        throw new IllegalStateException(a.i.i("Fragment ", this, " has not been attached yet."));
    }

    public final Context K() {
        h hVar = this.f3648r;
        if (hVar == null) {
            return null;
        }
        return hVar.f3704b;
    }

    public final String L(int i10) {
        return m0().getResources().getString(i10);
    }

    public final String M(int i10, Object... objArr) {
        return m0().getResources().getString(i10, objArr);
    }

    public void N(Bundle bundle) {
        this.B = true;
    }

    public void O(int i10, int i11, Intent intent) {
    }

    public void P(Context context) {
        this.B = true;
        h hVar = this.f3648r;
        if ((hVar == null ? null : hVar.f3703a) != null) {
            this.B = true;
        }
    }

    public void Q(Bundle bundle) {
        Parcelable parcelable;
        this.B = true;
        if (bundle != null && (parcelable = bundle.getParcelable("android:support:fragments")) != null) {
            this.f3649s.d0(parcelable);
            j jVar = this.f3649s;
            jVar.f3724u = false;
            jVar.f3725v = false;
            jVar.F(1);
        }
        j jVar2 = this.f3649s;
        if (jVar2.f3719o >= 1) {
            return;
        }
        jVar2.f3724u = false;
        jVar2.f3725v = false;
        jVar2.F(1);
    }

    public View R(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return null;
    }

    public void S() {
        this.B = true;
    }

    public void T() {
        this.B = true;
    }

    public void U() {
        this.B = true;
    }

    public LayoutInflater V(Bundle bundle) {
        h hVar = this.f3648r;
        if (hVar == null) {
            throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
        }
        LayoutInflater layoutInflaterJ = hVar.J();
        j jVar = this.f3649s;
        jVar.getClass();
        layoutInflaterJ.setFactory2(jVar);
        return layoutInflaterJ;
    }

    public void W(boolean z10) {
    }

    public void X() {
        this.B = true;
    }

    public void Y() {
        this.B = true;
    }

    public void Z(Bundle bundle) {
    }

    public void a0() {
        this.B = true;
    }

    public void b0() {
        this.B = true;
    }

    public final void c0(Configuration configuration) {
        onConfigurationChanged(configuration);
        j jVar = this.f3649s;
        int i10 = 0;
        while (true) {
            ArrayList<Fragment> arrayList = jVar.f3710f;
            if (i10 >= arrayList.size()) {
                return;
            }
            Fragment fragment = arrayList.get(i10);
            if (fragment != null) {
                fragment.c0(configuration);
            }
            i10++;
        }
    }

    public final boolean d0() {
        return !this.x && this.f3649s.k();
    }

    public final void e0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f3649s.Y();
        this.f3645o = true;
        this.O = new c0();
        View viewR = R(layoutInflater, viewGroup);
        this.D = viewR;
        if (viewR == null) {
            if (this.O.f3698a != null) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.O = null;
        } else {
            c0 c0Var = this.O;
            if (c0Var.f3698a == null) {
                c0Var.f3698a = new androidx.lifecycle.g(c0Var);
            }
            this.P.c(this.O);
        }
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final void f0() {
        this.B = true;
        j jVar = this.f3649s;
        int i10 = 0;
        while (true) {
            ArrayList<Fragment> arrayList = jVar.f3710f;
            if (i10 >= arrayList.size()) {
                return;
            }
            Fragment fragment = arrayList.get(i10);
            if (fragment != null) {
                fragment.f0();
            }
            i10++;
        }
    }

    public final void g0(boolean z10) {
        ArrayList<Fragment> arrayList = this.f3649s.f3710f;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            Fragment fragment = arrayList.get(size);
            if (fragment != null) {
                fragment.g0(z10);
            }
        }
    }

    @Override // androidx.lifecycle.f
    public final Lifecycle getLifecycle() {
        return this.N;
    }

    @Override // androidx.savedstate.c
    public final androidx.savedstate.a getSavedStateRegistry() {
        return this.X.f4213b;
    }

    @Override // androidx.lifecycle.r
    public final androidx.lifecycle.q getViewModelStore() {
        j jVar = this.f3647q;
        if (jVar == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        HashMap<String, androidx.lifecycle.q> map = jVar.D.d;
        androidx.lifecycle.q qVar = map.get(this.d);
        if (qVar != null) {
            return qVar;
        }
        androidx.lifecycle.q qVar2 = new androidx.lifecycle.q();
        map.put(this.d, qVar2);
        return qVar2;
    }

    public final boolean h0() {
        return !this.x && this.f3649s.B();
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public final void i0() {
        if (this.x) {
            return;
        }
        this.f3649s.C();
    }

    public final void j0(boolean z10) {
        ArrayList<Fragment> arrayList = this.f3649s.f3710f;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            Fragment fragment = arrayList.get(size);
            if (fragment != null) {
                fragment.j0(z10);
            }
        }
    }

    public final boolean k0() {
        if (this.x) {
            return false;
        }
        return false | this.f3649s.E();
    }

    public final void l0(Bundle bundle) {
        Z(bundle);
        this.X.b(bundle);
        n nVarE0 = this.f3649s.e0();
        if (nVarE0 != null) {
            bundle.putParcelable("android:support:fragments", nVarE0);
        }
    }

    public final Context m0() {
        Context contextK = K();
        if (contextK != null) {
            return contextK;
        }
        throw new IllegalStateException(a.i.i("Fragment ", this, " not attached to a context."));
    }

    public final j n0() {
        j jVar = this.f3647q;
        if (jVar != null) {
            return jVar;
        }
        throw new IllegalStateException(a.i.i("Fragment ", this, " not associated with a fragment manager."));
    }

    public final View o0() {
        View view = this.D;
        if (view != null) {
            return view;
        }
        throw new IllegalStateException(a.i.i("Fragment ", this, " did not return a View from onCreateView() or this was called before onCreateView()."));
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.B = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        e eVarA = A();
        if (eVarA == null) {
            throw new IllegalStateException(a.i.i("Fragment ", this, " not attached to an activity."));
        }
        eVarA.onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.B = true;
    }

    public final void p0(int i10) {
        if (this.H == null && i10 == 0) {
            return;
        }
        v().d = i10;
    }

    public final void q0(j.C0025j c0025j) {
        v();
        this.H.getClass();
        if (c0025j == null || c0025j == null) {
            return;
        }
        c0025j.f3742a++;
    }

    public void s(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2;
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.f3650u));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.f3651v));
        printWriter.print(" mTag=");
        printWriter.println(this.f3652w);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.f3632a);
        printWriter.print(" mWho=");
        printWriter.print(this.d);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.f3646p);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.f3640j);
        printWriter.print(" mRemoving=");
        printWriter.print(this.f3641k);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.f3642l);
        printWriter.print(" mInLayout=");
        printWriter.println(this.f3643m);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.x);
        printWriter.print(" mDetached=");
        printWriter.print(this.f3653y);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.A);
        printWriter.print(" mHasMenu=");
        printWriter.println(false);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.f3654z);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.G);
        if (this.f3647q != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.f3647q);
        }
        if (this.f3648r != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.f3648r);
        }
        if (this.t != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.t);
        }
        if (this.f3635e != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.f3635e);
        }
        if (this.f3633b != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.f3633b);
        }
        if (this.f3634c != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.f3634c);
        }
        Fragment fragment = this.f3636f;
        if (fragment == null) {
            j jVar = this.f3647q;
            fragment = (jVar == null || (str2 = this.f3637g) == null) ? null : jVar.f3711g.get(str2);
        }
        if (fragment != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(fragment);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.f3638h);
        }
        a aVar = this.H;
        if ((aVar == null ? 0 : aVar.d) != 0) {
            printWriter.print(str);
            printWriter.print("mNextAnim=");
            a aVar2 = this.H;
            printWriter.println(aVar2 == null ? 0 : aVar2.d);
        }
        if (this.C != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.C);
        }
        if (this.D != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.D);
        }
        if (this.E != null) {
            printWriter.print(str);
            printWriter.print("mInnerView=");
            printWriter.println(this.D);
        }
        if (F() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(F());
            printWriter.print(str);
            printWriter.print("mStateAfterAnimating=");
            a aVar3 = this.H;
            printWriter.println(aVar3 != null ? aVar3.f3658c : 0);
        }
        if (K() != null) {
            w4.a.a(this).b(str, printWriter);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.f3649s + ":");
        this.f3649s.G(androidx.appcompat.widget.wps.fc.codec.a.h(str, "  "), fileDescriptor, printWriter, strArr);
    }

    public final void startActivityForResult(@SuppressLint({"UnknownNullness"}) Intent intent, int i10) {
        h hVar = this.f3648r;
        if (hVar == null) {
            throw new IllegalStateException(a.i.i("Fragment ", this, " not attached to Activity"));
        }
        hVar.N(this, intent, i10);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        a.m.o(sb2, this);
        sb2.append(" (");
        sb2.append(this.d);
        sb2.append(")");
        if (this.f3650u != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.f3650u));
        }
        if (this.f3652w != null) {
            sb2.append(" ");
            sb2.append(this.f3652w);
        }
        sb2.append('}');
        return sb2.toString();
    }

    public final a v() {
        if (this.H == null) {
            this.H = new a();
        }
        return this.H;
    }

    public final Fragment w(String str) {
        return str.equals(this.d) ? this : this.f3649s.N(str);
    }
}
