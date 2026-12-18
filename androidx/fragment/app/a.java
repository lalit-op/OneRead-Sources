package androidx.fragment.app;

import android.view.animation.DecelerateInterpolator;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class a extends q implements j.h {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final j f3669q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3670r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3671s = -1;

    public a(j jVar) {
        this.f3669q = jVar;
    }

    @Override // androidx.fragment.app.j.h
    public final boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        DecelerateInterpolator decelerateInterpolator = j.F;
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f3781h) {
            return true;
        }
        j jVar = this.f3669q;
        if (jVar.f3712h == null) {
            jVar.f3712h = new ArrayList<>();
        }
        jVar.f3712h.add(this);
        return true;
    }

    public final void c(int i10) {
        if (this.f3781h) {
            DecelerateInterpolator decelerateInterpolator = j.F;
            ArrayList<q.a> arrayList = this.f3775a;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                Fragment fragment = arrayList.get(i11).f3791b;
                if (fragment != null) {
                    fragment.f3646p += i10;
                    DecelerateInterpolator decelerateInterpolator2 = j.F;
                }
            }
        }
    }

    public final int d() {
        return e(true);
    }

    public final int e(boolean z10) {
        if (this.f3670r) {
            throw new IllegalStateException("commit already called");
        }
        DecelerateInterpolator decelerateInterpolator = j.F;
        this.f3670r = true;
        int size = -1;
        if (this.f3781h) {
            j jVar = this.f3669q;
            synchronized (jVar) {
                ArrayList<Integer> arrayList = jVar.f3717m;
                if (arrayList == null || arrayList.size() <= 0) {
                    if (jVar.f3716l == null) {
                        jVar.f3716l = new ArrayList<>();
                    }
                    size = jVar.f3716l.size();
                    jVar.f3716l.add(this);
                } else {
                    ArrayList<Integer> arrayList2 = jVar.f3717m;
                    size = arrayList2.remove(arrayList2.size() - 1).intValue();
                    jVar.f3716l.set(size, this);
                }
            }
        }
        this.f3671s = size;
        this.f3669q.H(this, z10);
        return this.f3671s;
    }

    public final void f(int i10, Fragment fragment, String str) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = fragment.f3652w;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.f3652w + " now " + str);
            }
            fragment.f3652w = str;
        }
        if (i10 != 0) {
            if (i10 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i11 = fragment.f3650u;
            if (i11 != 0 && i11 != i10) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.f3650u + " now " + i10);
            }
            fragment.f3650u = i10;
            fragment.f3651v = i10;
        }
        b(new q.a(1, fragment));
        fragment.f3647q = this.f3669q;
    }

    public final void g(String str, PrintWriter printWriter) {
        String str2;
        printWriter.print(str);
        printWriter.print("mName=");
        printWriter.print(this.f3782i);
        printWriter.print(" mIndex=");
        printWriter.print(this.f3671s);
        printWriter.print(" mCommitted=");
        printWriter.println(this.f3670r);
        if (this.f3779f != 0) {
            printWriter.print(str);
            printWriter.print("mTransition=#");
            printWriter.print(Integer.toHexString(this.f3779f));
            printWriter.print(" mTransitionStyle=#");
            printWriter.println(Integer.toHexString(this.f3780g));
        }
        if (this.f3776b != 0 || this.f3777c != 0) {
            printWriter.print(str);
            printWriter.print("mEnterAnim=#");
            printWriter.print(Integer.toHexString(this.f3776b));
            printWriter.print(" mExitAnim=#");
            printWriter.println(Integer.toHexString(this.f3777c));
        }
        if (this.d != 0 || this.f3778e != 0) {
            printWriter.print(str);
            printWriter.print("mPopEnterAnim=#");
            printWriter.print(Integer.toHexString(this.d));
            printWriter.print(" mPopExitAnim=#");
            printWriter.println(Integer.toHexString(this.f3778e));
        }
        if (this.f3783j != 0 || this.f3784k != null) {
            printWriter.print(str);
            printWriter.print("mBreadCrumbTitleRes=#");
            printWriter.print(Integer.toHexString(this.f3783j));
            printWriter.print(" mBreadCrumbTitleText=");
            printWriter.println(this.f3784k);
        }
        if (this.f3785l != 0 || this.f3786m != null) {
            printWriter.print(str);
            printWriter.print("mBreadCrumbShortTitleRes=#");
            printWriter.print(Integer.toHexString(this.f3785l));
            printWriter.print(" mBreadCrumbShortTitleText=");
            printWriter.println(this.f3786m);
        }
        ArrayList<q.a> arrayList = this.f3775a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            q.a aVar = arrayList.get(i10);
            switch (aVar.f3790a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f3790a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i10);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f3791b);
            if (aVar.f3792c != 0 || aVar.d != 0) {
                printWriter.print(str);
                printWriter.print("enterAnim=#");
                printWriter.print(Integer.toHexString(aVar.f3792c));
                printWriter.print(" exitAnim=#");
                printWriter.println(Integer.toHexString(aVar.d));
            }
            if (aVar.f3793e != 0 || aVar.f3794f != 0) {
                printWriter.print(str);
                printWriter.print("popEnterAnim=#");
                printWriter.print(Integer.toHexString(aVar.f3793e));
                printWriter.print(" popExitAnim=#");
                printWriter.println(Integer.toHexString(aVar.f3794f));
            }
        }
    }

    public final void h() {
        ArrayList<q.a> arrayList = this.f3775a;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            j jVar = this.f3669q;
            if (i10 >= size) {
                if (this.f3789p) {
                    return;
                }
                jVar.W(jVar.f3719o, true);
                return;
            }
            q.a aVar = arrayList.get(i10);
            Fragment fragment = aVar.f3791b;
            if (fragment != null) {
                int i11 = this.f3779f;
                int i12 = this.f3780g;
                if (fragment.H != null || i11 != 0 || i12 != 0) {
                    fragment.v();
                    Fragment.a aVar2 = fragment.H;
                    aVar2.f3659e = i11;
                    aVar2.f3660f = i12;
                }
            }
            switch (aVar.f3790a) {
                case 1:
                    fragment.p0(aVar.f3792c);
                    jVar.e(fragment, false);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f3790a);
                case 3:
                    fragment.p0(aVar.d);
                    jVar.b0(fragment);
                    break;
                case 4:
                    fragment.p0(aVar.d);
                    jVar.getClass();
                    if (!fragment.x) {
                        fragment.x = true;
                        fragment.J = !fragment.J;
                    }
                    break;
                case 5:
                    fragment.p0(aVar.f3792c);
                    jVar.getClass();
                    if (fragment.x) {
                        fragment.x = false;
                        fragment.J = !fragment.J;
                    }
                    break;
                case 6:
                    fragment.p0(aVar.d);
                    jVar.j(fragment);
                    break;
                case 7:
                    fragment.p0(aVar.f3792c);
                    jVar.g(fragment);
                    break;
                case 8:
                    jVar.j0(fragment);
                    break;
                case 9:
                    jVar.j0(null);
                    break;
                case 10:
                    jVar.i0(fragment, aVar.f3796h);
                    break;
            }
            if (!this.f3789p && aVar.f3790a != 1 && fragment != null) {
                jVar.V(fragment);
            }
            i10++;
        }
    }

    public final void i(boolean z10) {
        ArrayList<q.a> arrayList = this.f3775a;
        int size = arrayList.size() - 1;
        while (true) {
            j jVar = this.f3669q;
            if (size < 0) {
                if (this.f3789p || !z10) {
                    return;
                }
                jVar.W(jVar.f3719o, true);
                return;
            }
            q.a aVar = arrayList.get(size);
            Fragment fragment = aVar.f3791b;
            if (fragment != null) {
                int i10 = this.f3779f;
                DecelerateInterpolator decelerateInterpolator = j.F;
                int i11 = 8194;
                if (i10 != 4097) {
                    i11 = i10 != 4099 ? i10 != 8194 ? 0 : 4097 : 4099;
                }
                int i12 = this.f3780g;
                if (fragment.H != null || i11 != 0 || i12 != 0) {
                    fragment.v();
                    Fragment.a aVar2 = fragment.H;
                    aVar2.f3659e = i11;
                    aVar2.f3660f = i12;
                }
            }
            switch (aVar.f3790a) {
                case 1:
                    fragment.p0(aVar.f3794f);
                    jVar.b0(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f3790a);
                case 3:
                    fragment.p0(aVar.f3793e);
                    jVar.e(fragment, false);
                    break;
                case 4:
                    fragment.p0(aVar.f3793e);
                    jVar.getClass();
                    if (fragment.x) {
                        fragment.x = false;
                        fragment.J = !fragment.J;
                    }
                    break;
                case 5:
                    fragment.p0(aVar.f3794f);
                    jVar.getClass();
                    if (!fragment.x) {
                        fragment.x = true;
                        fragment.J = !fragment.J;
                    }
                    break;
                case 6:
                    fragment.p0(aVar.f3793e);
                    jVar.g(fragment);
                    break;
                case 7:
                    fragment.p0(aVar.f3794f);
                    jVar.j(fragment);
                    break;
                case 8:
                    jVar.j0(null);
                    break;
                case 9:
                    jVar.j0(fragment);
                    break;
                case 10:
                    jVar.i0(fragment, aVar.f3795g);
                    break;
            }
            if (!this.f3789p && aVar.f3790a != 3 && fragment != null) {
                jVar.V(fragment);
            }
            size--;
        }
    }

    public final a j(m0.c cVar) {
        j jVar = cVar.f3647q;
        if (jVar == null || jVar == this.f3669q) {
            b(new q.a(4, cVar));
            return this;
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + cVar.toString() + " is already attached to a FragmentManager.");
    }

    public final boolean k(int i10) {
        ArrayList<q.a> arrayList = this.f3775a;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            Fragment fragment = arrayList.get(i11).f3791b;
            int i12 = fragment != null ? fragment.f3651v : 0;
            if (i12 != 0 && i12 == i10) {
                return true;
            }
        }
        return false;
    }

    public final boolean l(ArrayList<a> arrayList, int i10, int i11) {
        if (i11 == i10) {
            return false;
        }
        ArrayList<q.a> arrayList2 = this.f3775a;
        int size = arrayList2.size();
        int i12 = -1;
        for (int i13 = 0; i13 < size; i13++) {
            Fragment fragment = arrayList2.get(i13).f3791b;
            int i14 = fragment != null ? fragment.f3651v : 0;
            if (i14 != 0 && i14 != i12) {
                for (int i15 = i10; i15 < i11; i15++) {
                    a aVar = arrayList.get(i15);
                    int size2 = aVar.f3775a.size();
                    for (int i16 = 0; i16 < size2; i16++) {
                        Fragment fragment2 = aVar.f3775a.get(i16).f3791b;
                        if ((fragment2 != null ? fragment2.f3651v : 0) == i14) {
                            return true;
                        }
                    }
                }
                i12 = i14;
            }
        }
        return false;
    }

    public final a m(Fragment fragment) {
        j jVar = fragment.f3647q;
        if (jVar == null || jVar == this.f3669q) {
            b(new q.a(3, fragment));
            return this;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public final a n(m0.c cVar) {
        j jVar = cVar.f3647q;
        if (jVar == null || jVar == this.f3669q) {
            b(new q.a(5, cVar));
            return this;
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + cVar.toString() + " is already attached to a FragmentManager.");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f3671s >= 0) {
            sb2.append(" #");
            sb2.append(this.f3671s);
        }
        if (this.f3782i != null) {
            sb2.append(" ");
            sb2.append(this.f3782i);
        }
        sb2.append("}");
        return sb2.toString();
    }
}
