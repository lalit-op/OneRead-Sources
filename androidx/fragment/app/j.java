package androidx.fragment.app;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.ScaleAnimation;
import android.view.animation.Transformation;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment.AnonymousClass2;
import androidx.lifecycle.Lifecycle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j extends androidx.fragment.app.i implements LayoutInflater.Factory2 {
    public static final DecelerateInterpolator F = new DecelerateInterpolator(2.5f);
    public static final DecelerateInterpolator G = new DecelerateInterpolator(1.5f);
    public ArrayList<Fragment> A;
    public o D;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList<h> f3708c;
    public boolean d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ArrayList<androidx.fragment.app.a> f3712h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList<Fragment> f3713i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public OnBackPressedDispatcher f3714j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ArrayList<androidx.fragment.app.a> f3716l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ArrayList<Integer> f3717m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public androidx.fragment.app.h f3720p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public androidx.appcompat.widget.wps.system.b f3721q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Fragment f3722r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Fragment f3723s;
    public boolean t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3724u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3725v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3726w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayList<androidx.fragment.app.a> f3727y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ArrayList<Boolean> f3728z;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3709e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<Fragment> f3710f = new ArrayList<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap<String, Fragment> f3711g = new HashMap<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f3715k = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CopyOnWriteArrayList<f> f3718n = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f3719o = 0;
    public Bundle B = null;
    public SparseArray<Parcelable> C = null;
    public final b E = new b();

    public class a extends androidx.activity.b {
        public a() {
        }

        @Override // androidx.activity.b
        public final void a() {
            j jVar = j.this;
            jVar.J();
            if (jVar.f3715k.f1605a) {
                jVar.Z();
            } else {
                jVar.f3714j.b();
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            j.this.J();
        }
    }

    public class c extends androidx.fragment.app.g {
        public c() {
        }

        @Override // androidx.fragment.app.g
        public final Fragment a(ClassLoader classLoader, String str) {
            androidx.fragment.app.h hVar = j.this.f3720p;
            Context context = hVar.f3704b;
            hVar.getClass();
            Object obj = Fragment.Y;
            try {
                return androidx.fragment.app.g.b(context.getClassLoader(), str).getConstructor(new Class[0]).newInstance(new Object[0]);
            } catch (IllegalAccessException e4) {
                throw new Fragment.InstantiationException(androidx.appcompat.widget.wps.fc.codec.a.i("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e4);
            } catch (InstantiationException e10) {
                throw new Fragment.InstantiationException(androidx.appcompat.widget.wps.fc.codec.a.i("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), e10);
            } catch (NoSuchMethodException e11) {
                throw new Fragment.InstantiationException(androidx.appcompat.widget.wps.fc.codec.a.i("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), e11);
            } catch (InvocationTargetException e12) {
                throw new Fragment.InstantiationException(androidx.appcompat.widget.wps.fc.codec.a.i("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), e12);
            }
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Animation f3732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Animator f3733b;

        public d(Animator animator) {
            this.f3732a = null;
            this.f3733b = animator;
        }

        public d(Animation animation) {
            this.f3732a = animation;
            this.f3733b = null;
        }
    }

    public static class e extends AnimationSet implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ViewGroup f3734a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f3735b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f3736c;
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f3737e;

        public e(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.f3737e = true;
            this.f3734a = viewGroup;
            this.f3735b = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public final boolean getTransformation(long j10, Transformation transformation) {
            this.f3737e = true;
            if (this.f3736c) {
                return !this.d;
            }
            if (!super.getTransformation(j10, transformation)) {
                this.f3736c = true;
                n4.k.a(this.f3734a, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public final boolean getTransformation(long j10, Transformation transformation, float f10) {
            this.f3737e = true;
            if (this.f3736c) {
                return !this.d;
            }
            if (!super.getTransformation(j10, transformation, f10)) {
                this.f3736c = true;
                n4.k.a(this.f3734a, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public final void run() {
            boolean z10 = this.f3736c;
            ViewGroup viewGroup = this.f3734a;
            if (z10 || !this.f3737e) {
                viewGroup.endViewTransition(this.f3735b);
                this.d = true;
            } else {
                this.f3737e = false;
                viewGroup.post(this);
            }
        }
    }

    public static final class f {
    }

    public static class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int[] f3738a = {R.attr.name, R.attr.id, R.attr.tag};
    }

    public interface h {
        boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    public class i implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f3739a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f3740b = 1;

        public i(int i10) {
            this.f3739a = i10;
        }

        @Override // androidx.fragment.app.j.h
        public final boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            j jVar = j.this;
            Fragment fragment = jVar.f3723s;
            int i10 = this.f3739a;
            if (fragment == null || i10 >= 0 || !fragment.J().Z()) {
                return jVar.a0(arrayList, arrayList2, i10, this.f3740b);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.j$j, reason: collision with other inner class name */
    public static class C0025j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f3742a;

        public final void a() {
            throw null;
        }

        public final void b() {
            throw null;
        }
    }

    public static boolean P(Fragment fragment) {
        fragment.getClass();
        boolean zP = false;
        for (Fragment fragment2 : fragment.f3649s.f3711g.values()) {
            if (fragment2 != null) {
                zP = P(fragment2);
            }
            if (zP) {
                return true;
            }
        }
        return false;
    }

    public static boolean Q(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        j jVar = fragment.f3647q;
        return fragment == jVar.f3723s && Q(jVar.f3722r);
    }

    public static d U(float f10, float f11, float f12, float f13) {
        AnimationSet animationSet = new AnimationSet(false);
        ScaleAnimation scaleAnimation = new ScaleAnimation(f10, f11, f10, f11, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setInterpolator(F);
        scaleAnimation.setDuration(220L);
        animationSet.addAnimation(scaleAnimation);
        AlphaAnimation alphaAnimation = new AlphaAnimation(f12, f13);
        alphaAnimation.setInterpolator(G);
        alphaAnimation.setDuration(220L);
        animationSet.addAnimation(alphaAnimation);
        return new d(animationSet);
    }

    public final void A(boolean z10) {
        Fragment fragment = this.f3722r;
        if (fragment != null) {
            j jVar = fragment.f3647q;
            if (jVar instanceof j) {
                jVar.A(true);
            }
        }
        Iterator<f> it = this.f3718n.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z10) {
                throw null;
            }
        }
    }

    public final boolean B() {
        if (this.f3719o < 1) {
            return false;
        }
        int i10 = 0;
        while (true) {
            ArrayList<Fragment> arrayList = this.f3710f;
            if (i10 >= arrayList.size()) {
                return false;
            }
            Fragment fragment = arrayList.get(i10);
            if (fragment != null && fragment.h0()) {
                return true;
            }
            i10++;
        }
    }

    public final void C() {
        if (this.f3719o < 1) {
            return;
        }
        int i10 = 0;
        while (true) {
            ArrayList<Fragment> arrayList = this.f3710f;
            if (i10 >= arrayList.size()) {
                return;
            }
            Fragment fragment = arrayList.get(i10);
            if (fragment != null) {
                fragment.i0();
            }
            i10++;
        }
    }

    public final void D(Fragment fragment) {
        if (fragment == null || this.f3711g.get(fragment.d) != fragment) {
            return;
        }
        fragment.f3647q.getClass();
        boolean zQ = Q(fragment);
        Boolean bool = fragment.f3639i;
        if (bool == null || bool.booleanValue() != zQ) {
            fragment.f3639i = Boolean.valueOf(zQ);
            j jVar = fragment.f3649s;
            jVar.m0();
            jVar.D(jVar.f3723s);
        }
    }

    public final boolean E() {
        int i10 = 0;
        if (this.f3719o < 1) {
            return false;
        }
        boolean z10 = false;
        while (true) {
            ArrayList<Fragment> arrayList = this.f3710f;
            if (i10 >= arrayList.size()) {
                return z10;
            }
            Fragment fragment = arrayList.get(i10);
            if (fragment != null && fragment.k0()) {
                z10 = true;
            }
            i10++;
        }
    }

    public final void F(int i10) {
        try {
            this.d = true;
            W(i10, false);
            this.d = false;
            J();
        } catch (Throwable th2) {
            this.d = false;
            throw th2;
        }
    }

    public final void G(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        int size3;
        int size4;
        String strH = androidx.appcompat.widget.wps.fc.codec.a.h(str, "    ");
        if (!this.f3711g.isEmpty()) {
            printWriter.print(str);
            printWriter.print("Active Fragments in ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(":");
            for (Fragment fragment : this.f3711g.values()) {
                printWriter.print(str);
                printWriter.println(fragment);
                if (fragment != null) {
                    fragment.s(strH, fileDescriptor, printWriter, strArr);
                }
            }
        }
        int size5 = this.f3710f.size();
        if (size5 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i10 = 0; i10 < size5; i10++) {
                Fragment fragment2 = this.f3710f.get(i10);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList<Fragment> arrayList = this.f3713i;
        if (arrayList != null && (size4 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i11 = 0; i11 < size4; i11++) {
                Fragment fragment3 = this.f3713i.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList2 = this.f3712h;
        if (arrayList2 != null && (size3 = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i12 = 0; i12 < size3; i12++) {
                androidx.fragment.app.a aVar = this.f3712h.get(i12);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i12);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.g(strH, printWriter);
            }
        }
        synchronized (this) {
            ArrayList<androidx.fragment.app.a> arrayList3 = this.f3716l;
            if (arrayList3 != null && (size2 = arrayList3.size()) > 0) {
                printWriter.print(str);
                printWriter.println("Back Stack Indices:");
                for (int i13 = 0; i13 < size2; i13++) {
                    Object obj = (androidx.fragment.app.a) this.f3716l.get(i13);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i13);
                    printWriter.print(": ");
                    printWriter.println(obj);
                }
            }
            ArrayList<Integer> arrayList4 = this.f3717m;
            if (arrayList4 != null && arrayList4.size() > 0) {
                printWriter.print(str);
                printWriter.print("mAvailBackStackIndices: ");
                printWriter.println(Arrays.toString(this.f3717m.toArray()));
            }
        }
        ArrayList<h> arrayList5 = this.f3708c;
        if (arrayList5 != null && (size = arrayList5.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Pending Actions:");
            for (int i14 = 0; i14 < size; i14++) {
                Object obj2 = (h) this.f3708c.get(i14);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i14);
                printWriter.print(": ");
                printWriter.println(obj2);
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f3720p);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f3721q);
        if (this.f3722r != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f3722r);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f3719o);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.f3724u);
        printWriter.print(" mStopped=");
        printWriter.print(this.f3725v);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.f3726w);
        if (this.t) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.t);
        }
    }

    public final void H(h hVar, boolean z10) {
        if (!z10 && R()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        synchronized (this) {
            if (!this.f3726w && this.f3720p != null) {
                if (this.f3708c == null) {
                    this.f3708c = new ArrayList<>();
                }
                this.f3708c.add(hVar);
                g0();
                return;
            }
            if (!z10) {
                throw new IllegalStateException("Activity has been destroyed");
            }
        }
    }

    public final void I() {
        if (this.d) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.f3720p == null) {
            throw new IllegalStateException("Fragment host has been destroyed");
        }
        if (Looper.myLooper() != this.f3720p.f3705c.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (this.f3727y == null) {
            this.f3727y = new ArrayList<>();
            this.f3728z = new ArrayList<>();
        }
        this.d = true;
        try {
            L(null, null);
        } finally {
            this.d = false;
        }
    }

    public final boolean J() {
        boolean zA;
        I();
        boolean z10 = false;
        while (true) {
            ArrayList<androidx.fragment.app.a> arrayList = this.f3727y;
            ArrayList<Boolean> arrayList2 = this.f3728z;
            synchronized (this) {
                ArrayList<h> arrayList3 = this.f3708c;
                if (arrayList3 == null || arrayList3.size() == 0) {
                    zA = false;
                } else {
                    int size = this.f3708c.size();
                    zA = false;
                    for (int i10 = 0; i10 < size; i10++) {
                        zA |= this.f3708c.get(i10).a(arrayList, arrayList2);
                    }
                    this.f3708c.clear();
                    this.f3720p.f3705c.removeCallbacks(this.E);
                }
            }
            if (!zA) {
                break;
            }
            z10 = true;
            this.d = true;
            try {
                c0(this.f3727y, this.f3728z);
                h();
            } catch (Throwable th2) {
                h();
                throw th2;
            }
        }
        m0();
        if (this.x) {
            this.x = false;
            k0();
        }
        this.f3711g.values().removeAll(Collections.singleton(null));
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x0131  */
    public final void K(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        Fragment fragment;
        ArrayList<androidx.fragment.app.a> arrayList3 = arrayList;
        boolean z10 = arrayList3.get(i10).f3789p;
        ArrayList<Fragment> arrayList4 = this.A;
        if (arrayList4 == null) {
            this.A = new ArrayList<>();
        } else {
            arrayList4.clear();
        }
        this.A.addAll(this.f3710f);
        Fragment fragment2 = this.f3723s;
        int i15 = i10;
        boolean z11 = false;
        while (true) {
            int i16 = 1;
            if (i15 >= i11) {
                this.A.clear();
                if (!z10) {
                    v.j(this, arrayList, arrayList2, i10, i11, false);
                }
                int i17 = i10;
                while (i17 < i11) {
                    androidx.fragment.app.a aVar = arrayList.get(i17);
                    if (arrayList2.get(i17).booleanValue()) {
                        aVar.c(-1);
                        aVar.i(i17 == i11 + (-1));
                    } else {
                        aVar.c(1);
                        aVar.h();
                    }
                    i17++;
                }
                if (z10) {
                    t3.d<Fragment> dVar = new t3.d<>();
                    d(dVar);
                    i12 = i10;
                    for (int i18 = i11 - 1; i18 >= i12; i18--) {
                        androidx.fragment.app.a aVar2 = arrayList.get(i18);
                        arrayList2.get(i18).booleanValue();
                        int i19 = 0;
                        while (true) {
                            ArrayList<q.a> arrayList5 = aVar2.f3775a;
                            if (i19 < arrayList5.size()) {
                                Fragment fragment3 = arrayList5.get(i19).f3791b;
                                i19++;
                            }
                        }
                    }
                    int i20 = dVar.f16189c;
                    for (int i21 = 0; i21 < i20; i21++) {
                        Fragment fragment4 = (Fragment) dVar.f16188b[i21];
                        if (!fragment4.f3640j) {
                            View viewO0 = fragment4.o0();
                            fragment4.K = viewO0.getAlpha();
                            viewO0.setAlpha(0.0f);
                        }
                    }
                } else {
                    i12 = i10;
                }
                if (i11 != i12 && z10) {
                    v.j(this, arrayList, arrayList2, i10, i11, true);
                    W(this.f3719o, true);
                }
                while (i12 < i11) {
                    androidx.fragment.app.a aVar3 = arrayList.get(i12);
                    if (arrayList2.get(i12).booleanValue() && (i13 = aVar3.f3671s) >= 0) {
                        synchronized (this) {
                            this.f3716l.set(i13, null);
                            if (this.f3717m == null) {
                                this.f3717m = new ArrayList<>();
                            }
                            this.f3717m.add(Integer.valueOf(i13));
                        }
                        aVar3.f3671s = -1;
                    }
                    aVar3.getClass();
                    i12++;
                }
                return;
            }
            androidx.fragment.app.a aVar4 = arrayList3.get(i15);
            if (arrayList2.get(i15).booleanValue()) {
                int i22 = 1;
                ArrayList<Fragment> arrayList6 = this.A;
                ArrayList<q.a> arrayList7 = aVar4.f3775a;
                int size = arrayList7.size() - 1;
                while (size >= 0) {
                    q.a aVar5 = arrayList7.get(size);
                    int i23 = aVar5.f3790a;
                    if (i23 != i22) {
                        if (i23 != 3) {
                            switch (i23) {
                                case 6:
                                    arrayList6.add(aVar5.f3791b);
                                    break;
                                case 8:
                                    fragment2 = null;
                                    break;
                                case 9:
                                    fragment2 = aVar5.f3791b;
                                    break;
                                case 10:
                                    aVar5.f3796h = aVar5.f3795g;
                                    break;
                            }
                        } else {
                            arrayList6.add(aVar5.f3791b);
                        }
                        size--;
                        i22 = 1;
                    }
                    arrayList6.remove(aVar5.f3791b);
                    size--;
                    i22 = 1;
                }
            } else {
                ArrayList<Fragment> arrayList8 = this.A;
                int i24 = 0;
                while (true) {
                    ArrayList<q.a> arrayList9 = aVar4.f3775a;
                    if (i24 < arrayList9.size()) {
                        q.a aVar6 = arrayList9.get(i24);
                        int i25 = aVar6.f3790a;
                        if (i25 == i16) {
                            i14 = 1;
                            fragment = aVar6.f3791b;
                            arrayList8.add(fragment);
                        } else if (i25 != 2) {
                            if (i25 == 3 || i25 == 6) {
                                arrayList8.remove(aVar6.f3791b);
                                Fragment fragment5 = aVar6.f3791b;
                                if (fragment5 == fragment2) {
                                    arrayList9.add(i24, new q.a(9, fragment5));
                                    i24++;
                                    i14 = 1;
                                    fragment2 = null;
                                }
                            } else {
                                if (i25 != 7) {
                                    if (i25 == 8) {
                                        arrayList9.add(i24, new q.a(9, fragment2));
                                        i24++;
                                        fragment2 = aVar6.f3791b;
                                    }
                                }
                                i14 = 1;
                                fragment = aVar6.f3791b;
                                arrayList8.add(fragment);
                            }
                            i14 = 1;
                        } else {
                            fragment = aVar6.f3791b;
                            int i26 = fragment.f3651v;
                            boolean z12 = false;
                            for (int size2 = arrayList8.size() - 1; size2 >= 0; size2--) {
                                Fragment fragment6 = arrayList8.get(size2);
                                if (fragment6.f3651v == i26) {
                                    if (fragment6 == fragment) {
                                        z12 = true;
                                    } else {
                                        if (fragment6 == fragment2) {
                                            arrayList9.add(i24, new q.a(9, fragment6));
                                            i24++;
                                            fragment2 = null;
                                        }
                                        q.a aVar7 = new q.a(3, fragment6);
                                        aVar7.f3792c = aVar6.f3792c;
                                        aVar7.f3793e = aVar6.f3793e;
                                        aVar7.d = aVar6.d;
                                        aVar7.f3794f = aVar6.f3794f;
                                        arrayList9.add(i24, aVar7);
                                        arrayList8.remove(fragment6);
                                        i24++;
                                        fragment2 = fragment2;
                                    }
                                }
                            }
                            i14 = 1;
                            if (z12) {
                                arrayList9.remove(i24);
                                i24--;
                            } else {
                                aVar6.f3790a = 1;
                                arrayList8.add(fragment);
                            }
                        }
                        i24 += i14;
                        i16 = 1;
                    }
                }
            }
            z11 = z11 || aVar4.f3781h;
            i15++;
            arrayList3 = arrayList;
        }
    }

    public final void L(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
    }

    public final Fragment M(int i10) {
        ArrayList<Fragment> arrayList = this.f3710f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Fragment fragment = arrayList.get(size);
            if (fragment != null && fragment.f3650u == i10) {
                return fragment;
            }
        }
        for (Fragment fragment2 : this.f3711g.values()) {
            if (fragment2 != null && fragment2.f3650u == i10) {
                return fragment2;
            }
        }
        return null;
    }

    public final Fragment N(String str) {
        Fragment fragmentW;
        for (Fragment fragment : this.f3711g.values()) {
            if (fragment != null && (fragmentW = fragment.w(str)) != null) {
                return fragmentW;
            }
        }
        return null;
    }

    public final androidx.fragment.app.g O() {
        androidx.fragment.app.g gVar = this.f3707a;
        androidx.fragment.app.g gVar2 = androidx.fragment.app.i.f3706b;
        if (gVar == null) {
            this.f3707a = gVar2;
        }
        if (this.f3707a == gVar2) {
            Fragment fragment = this.f3722r;
            if (fragment != null) {
                return fragment.f3647q.O();
            }
            this.f3707a = new c();
        }
        if (this.f3707a == null) {
            this.f3707a = gVar2;
        }
        return this.f3707a;
    }

    public final boolean R() {
        return this.f3724u || this.f3725v;
    }

    public final d S(Fragment fragment, int i10, boolean z10, int i11) {
        Fragment.a aVar = fragment.H;
        boolean z11 = false;
        int i12 = aVar == null ? 0 : aVar.d;
        fragment.p0(0);
        ViewGroup viewGroup = fragment.C;
        if (viewGroup != null && viewGroup.getLayoutTransition() != null) {
            return null;
        }
        byte b10 = 1;
        if (i12 != 0) {
            boolean zEquals = "anim".equals(this.f3720p.f3704b.getResources().getResourceTypeName(i12));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.f3720p.f3704b, i12);
                    if (animationLoadAnimation != null) {
                        return new d(animationLoadAnimation);
                    }
                    z11 = true;
                } catch (Resources.NotFoundException e4) {
                    throw e4;
                } catch (RuntimeException unused) {
                }
            }
            if (!z11) {
                try {
                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(this.f3720p.f3704b, i12);
                    if (animatorLoadAnimator != null) {
                        return new d(animatorLoadAnimator);
                    }
                } catch (RuntimeException e10) {
                    if (zEquals) {
                        throw e10;
                    }
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this.f3720p.f3704b, i12);
                    if (animationLoadAnimation2 != null) {
                        return new d(animationLoadAnimation2);
                    }
                }
            }
        }
        if (i10 == 0) {
            return null;
        }
        if (i10 != 4097) {
            if (i10 == 4099) {
                b10 = z10 ? (byte) 5 : (byte) 6;
            } else if (i10 != 8194) {
                b10 = -1;
            } else {
                b10 = z10 ? (byte) 3 : (byte) 4;
            }
        } else if (!z10) {
            b10 = 2;
        }
        if (b10 < 0) {
            return null;
        }
        DecelerateInterpolator decelerateInterpolator = G;
        switch (b10) {
            case 1:
                return U(1.125f, 1.0f, 0.0f, 1.0f);
            case 2:
                return U(1.0f, 0.975f, 1.0f, 0.0f);
            case 3:
                return U(0.975f, 1.0f, 0.0f, 1.0f);
            case 4:
                return U(1.0f, 1.075f, 1.0f, 0.0f);
            case 5:
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setInterpolator(decelerateInterpolator);
                alphaAnimation.setDuration(220L);
                return new d(alphaAnimation);
            case 6:
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation2.setInterpolator(decelerateInterpolator);
                alphaAnimation2.setDuration(220L);
                return new d(alphaAnimation2);
            default:
                if (i11 == 0 && this.f3720p.L()) {
                    this.f3720p.K();
                }
                return null;
        }
    }

    public final void T(Fragment fragment) {
        HashMap<String, Fragment> map = this.f3711g;
        if (map.get(fragment.d) != null) {
            return;
        }
        map.put(fragment.d, fragment);
    }

    /* JADX WARN: Code duplicated, block: B:97:0x012e  */
    public final void V(Fragment fragment) {
        int i10;
        Animator animator;
        Fragment fragment2;
        if (fragment != null && this.f3711g.containsKey(fragment.d)) {
            int iMin = this.f3719o;
            if (fragment.f3641k) {
                iMin = fragment.f3646p > 0 ? Math.min(iMin, 1) : Math.min(iMin, 0);
            }
            int i11 = iMin;
            Fragment.a aVar = fragment.H;
            X(fragment, i11, aVar == null ? 0 : aVar.f3659e, aVar == null ? 0 : aVar.f3660f, false);
            if (fragment.D != null) {
                ViewGroup viewGroup = fragment.C;
                if (viewGroup == null) {
                    fragment2 = null;
                    break;
                }
                ArrayList<Fragment> arrayList = this.f3710f;
                int iIndexOf = arrayList.indexOf(fragment);
                while (true) {
                    iIndexOf--;
                    if (iIndexOf < 0) {
                        fragment2 = null;
                        break;
                    }
                    fragment2 = arrayList.get(iIndexOf);
                    if (fragment2.C == viewGroup && fragment2.D != null) {
                        break;
                    }
                }
                if (fragment2 != null) {
                    View view = fragment2.D;
                    ViewGroup viewGroup2 = fragment.C;
                    int iIndexOfChild = viewGroup2.indexOfChild(view);
                    int iIndexOfChild2 = viewGroup2.indexOfChild(fragment.D);
                    if (iIndexOfChild2 < iIndexOfChild) {
                        viewGroup2.removeViewAt(iIndexOfChild2);
                        viewGroup2.addView(fragment.D, iIndexOfChild);
                    }
                }
                if (fragment.I && fragment.C != null) {
                    float f10 = fragment.K;
                    if (f10 > 0.0f) {
                        fragment.D.setAlpha(f10);
                    }
                    fragment.K = 0.0f;
                    fragment.I = false;
                    Fragment.a aVar2 = fragment.H;
                    d dVarS = S(fragment, aVar2 == null ? 0 : aVar2.f3659e, true, aVar2 == null ? 0 : aVar2.f3660f);
                    if (dVarS != null) {
                        Animation animation = dVarS.f3732a;
                        if (animation != null) {
                            fragment.D.startAnimation(animation);
                        } else {
                            View view2 = fragment.D;
                            Animator animator2 = dVarS.f3733b;
                            animator2.setTarget(view2);
                            animator2.start();
                        }
                    }
                }
            }
            if (fragment.J) {
                if (fragment.D != null) {
                    Fragment.a aVar3 = fragment.H;
                    d dVarS2 = S(fragment, aVar3 == null ? 0 : aVar3.f3659e, !fragment.x, aVar3 == null ? 0 : aVar3.f3660f);
                    if (dVarS2 == null || (animator = dVarS2.f3733b) == null) {
                        if (dVarS2 != null) {
                            View view3 = fragment.D;
                            Animation animation2 = dVarS2.f3732a;
                            view3.startAnimation(animation2);
                            animation2.start();
                        }
                        if (fragment.x) {
                            Fragment.a aVar4 = fragment.H;
                            if (aVar4 == null ? false : aVar4.f3664j) {
                                i10 = 0;
                            } else {
                                i10 = 8;
                            }
                        } else {
                            i10 = 0;
                        }
                        fragment.D.setVisibility(i10);
                        Fragment.a aVar5 = fragment.H;
                        if (aVar5 == null ? false : aVar5.f3664j) {
                            fragment.v().f3664j = false;
                        }
                    } else {
                        animator.setTarget(fragment.D);
                        if (fragment.x) {
                            Fragment.a aVar6 = fragment.H;
                            if (aVar6 == null ? false : aVar6.f3664j) {
                                fragment.v().f3664j = false;
                            } else {
                                ViewGroup viewGroup3 = fragment.C;
                                View view4 = fragment.D;
                                viewGroup3.startViewTransition(view4);
                                animator.addListener(new m(viewGroup3, view4, fragment));
                            }
                        } else {
                            fragment.D.setVisibility(0);
                        }
                        animator.start();
                    }
                }
                if (fragment.f3640j && P(fragment)) {
                    this.t = true;
                }
                fragment.J = false;
                fragment.W(fragment.x);
            }
        }
    }

    public final void W(int i10, boolean z10) {
        androidx.fragment.app.h hVar;
        if (this.f3720p == null && i10 != 0) {
            throw new IllegalStateException("No activity");
        }
        if (z10 || i10 != this.f3719o) {
            this.f3719o = i10;
            ArrayList<Fragment> arrayList = this.f3710f;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                V(arrayList.get(i11));
            }
            for (Fragment fragment : this.f3711g.values()) {
                if (fragment != null && (fragment.f3641k || fragment.f3653y)) {
                    if (!fragment.I) {
                        V(fragment);
                    }
                }
            }
            k0();
            if (this.t && (hVar = this.f3720p) != null && this.f3719o == 4) {
                hVar.O();
                this.t = false;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:183:0x0339  */
    /* JADX WARN: Code duplicated, block: B:185:0x034f  */
    /* JADX WARN: Code duplicated, block: B:187:0x035a  */
    /* JADX WARN: Code duplicated, block: B:189:0x036d  */
    /* JADX WARN: Code duplicated, block: B:193:0x037c  */
    /* JADX WARN: Code duplicated, block: B:195:0x0392  */
    /* JADX WARN: Code duplicated, block: B:197:0x039d  */
    /* JADX WARN: Code duplicated, block: B:199:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:22:0x002c  */
    /* JADX WARN: Code duplicated, block: B:275:0x0539  */
    /* JADX WARN: Code duplicated, block: B:277:0x053d  */
    /* JADX WARN: Code duplicated, block: B:279:0x0543  */
    /* JADX WARN: Code duplicated, block: B:280:0x0551  */
    /* JADX WARN: Code duplicated, block: B:282:0x0557  */
    /* JADX WARN: Code duplicated, block: B:296:0x0581  */
    /* JADX WARN: Code duplicated, block: B:308:0x059d  */
    /* JADX WARN: Code duplicated, block: B:310:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:311:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:313:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:314:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:317:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:319:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:322:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:325:0x0601  */
    /* JADX WARN: Code duplicated, block: B:349:0x0652  */
    /* JADX WARN: Code duplicated, block: B:352:0x065c  */
    /* JADX WARN: Code duplicated, block: B:355:0x066a  */
    /* JADX WARN: Code duplicated, block: B:363:0x068d  */
    /* JADX WARN: Code duplicated, block: B:366:0x0698  */
    /* JADX WARN: Code duplicated, block: B:370:0x06f0  */
    /* JADX WARN: Code duplicated, block: B:376:0x0708  */
    /* JADX WARN: Code duplicated, block: B:388:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:376:0x0708, please report this as an issue */
    public final void X(Fragment fragment, int i10, int i11, int i12, boolean z10) {
        int i13;
        boolean z11;
        androidx.fragment.app.h hVar;
        Context context;
        boolean z12;
        HashMap<String, o> map;
        o oVar;
        HashMap<String, androidx.lifecycle.q> map2;
        androidx.lifecycle.q qVar;
        String str;
        Fragment fragment2;
        ViewGroup viewGroup;
        Parcelable parcelable;
        Fragment fragment3;
        ViewGroup viewGroup2;
        String resourceName;
        Lifecycle.Event event;
        Lifecycle.Event event2;
        int i14;
        int i15 = 1;
        z = true;
        boolean z13 = true;
        if (!fragment.f3640j || fragment.f3653y) {
            i13 = i10;
            if (i13 > 1) {
                i13 = 1;
            }
        } else {
            i13 = i10;
        }
        if (fragment.f3641k && i13 > (i14 = fragment.f3632a)) {
            if (i14 != 0) {
                i13 = i14;
            } else if (fragment.f3646p > 0) {
                i13 = 1;
            } else {
                i13 = i14;
            }
        }
        if (fragment.F && fragment.f3632a < 3 && i13 > 2) {
            i13 = 2;
        }
        Lifecycle.State state = fragment.M;
        int iMin = state == Lifecycle.State.CREATED ? Math.min(i13, 1) : Math.min(i13, state.ordinal());
        int i16 = fragment.f3632a;
        HashMap<String, Fragment> map3 = this.f3711g;
        if (i16 > iMin) {
            if (i16 > iMin) {
                if (i16 != 1) {
                    if (i16 != 2) {
                        if (i16 != 3) {
                            if (i16 == 4) {
                                if (iMin < 4) {
                                    fragment.f3649s.F(3);
                                    if (fragment.D != null) {
                                        fragment.O.a(Lifecycle.Event.ON_PAUSE);
                                    }
                                    fragment.N.e(Lifecycle.Event.ON_PAUSE);
                                    fragment.f3632a = 3;
                                    fragment.B = false;
                                    fragment.X();
                                    if (!fragment.B) {
                                        throw new SuperNotCalledException(a.i.i("Fragment ", fragment, " did not call through to super.onPause()"));
                                    }
                                    s(false);
                                }
                            }
                        }
                        if (iMin < 3) {
                            j jVar = fragment.f3649s;
                            jVar.f3725v = true;
                            jVar.F(2);
                            if (fragment.D != null) {
                                fragment.O.a(Lifecycle.Event.ON_STOP);
                            }
                            fragment.N.e(Lifecycle.Event.ON_STOP);
                            fragment.f3632a = 2;
                            fragment.B = false;
                            fragment.b0();
                            if (!fragment.B) {
                                throw new SuperNotCalledException(a.i.i("Fragment ", fragment, " did not call through to super.onStop()"));
                            }
                            y(false);
                        }
                    }
                    if (iMin < 2) {
                        if (fragment.D != null && this.f3720p.M() && fragment.f3634c == null) {
                            f0(fragment);
                        }
                        fragment.f3649s.F(1);
                        if (fragment.D != null) {
                            fragment.O.a(Lifecycle.Event.ON_DESTROY);
                        }
                        fragment.f3632a = 1;
                        fragment.B = false;
                        fragment.T();
                        if (!fragment.B) {
                            throw new SuperNotCalledException(a.i.i("Fragment ", fragment, " did not call through to super.onDestroyView()"));
                        }
                        t3.i<w4.b.a> iVar = w4.a.a(fragment).f17498b.f17500b;
                        int iF = iVar.f();
                        for (int i17 = 0; i17 < iF; i17++) {
                            iVar.g(i17).getClass();
                        }
                        fragment.f3645o = false;
                        A(false);
                        View view = fragment.D;
                        if (view != null && (viewGroup = fragment.C) != null) {
                            viewGroup.endViewTransition(view);
                            fragment.D.clearAnimation();
                            Fragment fragment4 = fragment.t;
                            if (fragment4 == null || !fragment4.f3641k) {
                                d dVarS = (this.f3719o <= 0 || this.f3726w || fragment.D.getVisibility() != 0 || fragment.K < 0.0f) ? null : S(fragment, i11, false, i12);
                                fragment.K = 0.0f;
                                if (dVarS != null) {
                                    View view2 = fragment.D;
                                    ViewGroup viewGroup3 = fragment.C;
                                    viewGroup3.startViewTransition(view2);
                                    fragment.v().f3658c = iMin;
                                    Animation animation = dVarS.f3732a;
                                    if (animation != null) {
                                        e eVar = new e(animation, viewGroup3, view2);
                                        fragment.v().f3656a = fragment.D;
                                        eVar.setAnimationListener(new k(this, viewGroup3, fragment));
                                        fragment.D.startAnimation(eVar);
                                    } else {
                                        Fragment.a aVarV = fragment.v();
                                        Animator animator = dVarS.f3733b;
                                        aVarV.f3657b = animator;
                                        animator.addListener(new l(this, viewGroup3, view2, fragment));
                                        animator.setTarget(fragment.D);
                                        animator.start();
                                    }
                                }
                                fragment.C.removeView(fragment.D);
                            }
                        }
                        fragment.C = null;
                        fragment.D = null;
                        fragment.O = null;
                        fragment.P.c(null);
                        fragment.E = null;
                        fragment.f3643m = false;
                    }
                    if (iMin >= 1) {
                        if (this.f3726w) {
                            if (fragment.F() != null) {
                                View viewF = fragment.F();
                                fragment.v().f3656a = null;
                                viewF.clearAnimation();
                            } else if (fragment.I() != null) {
                                Animator animatorI = fragment.I();
                                fragment.v().f3657b = null;
                                animatorI.cancel();
                            }
                        }
                        if (fragment.F() == null) {
                        }
                        fragment.v().f3658c = iMin;
                    }
                } else if (iMin >= 1) {
                    if (this.f3726w) {
                        if (fragment.F() != null) {
                            View viewF2 = fragment.F();
                            fragment.v().f3656a = null;
                            viewF2.clearAnimation();
                        } else if (fragment.I() != null) {
                            Animator animatorI2 = fragment.I();
                            fragment.v().f3657b = null;
                            animatorI2.cancel();
                        }
                    }
                    if (fragment.F() == null || fragment.I() != null) {
                        fragment.v().f3658c = iMin;
                    } else {
                        if (!fragment.f3641k) {
                            z11 = false;
                        } else if (fragment.f3646p > 0) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (z11) {
                            hVar = this.f3720p;
                            if (hVar instanceof androidx.lifecycle.r) {
                                z12 = this.D.f3761f;
                            } else {
                                context = hVar.f3704b;
                                if (context instanceof Activity) {
                                    z12 = !((Activity) context).isChangingConfigurations();
                                } else {
                                    z12 = true;
                                }
                            }
                            if (z11) {
                                o oVar2 = this.D;
                                oVar2.getClass();
                                map = oVar2.f3759c;
                                oVar = map.get(fragment.d);
                                if (oVar != null) {
                                    oVar.a();
                                    map.remove(fragment.d);
                                }
                                map2 = oVar2.d;
                                qVar = map2.get(fragment.d);
                                if (qVar != null) {
                                    qVar.a();
                                    map2.remove(fragment.d);
                                }
                            } else {
                                o oVar3 = this.D;
                                oVar3.getClass();
                                map = oVar3.f3759c;
                                oVar = map.get(fragment.d);
                                if (oVar != null) {
                                    oVar.a();
                                    map.remove(fragment.d);
                                }
                                map2 = oVar3.d;
                                qVar = map2.get(fragment.d);
                                if (qVar != null) {
                                    qVar.a();
                                    map2.remove(fragment.d);
                                }
                            }
                            fragment.f3649s.m();
                            fragment.N.e(Lifecycle.Event.ON_DESTROY);
                            fragment.f3632a = 0;
                            fragment.B = false;
                            fragment.L = false;
                            fragment.S();
                            if (fragment.B) {
                                throw new SuperNotCalledException(a.i.i("Fragment ", fragment, " did not call through to super.onDestroy()"));
                            }
                            q(false);
                        } else {
                            o oVar4 = this.D;
                            if ((oVar4.f3758b.contains(fragment) && oVar4.f3760e) ? oVar4.f3761f : true) {
                                hVar = this.f3720p;
                                if (hVar instanceof androidx.lifecycle.r) {
                                    z12 = this.D.f3761f;
                                } else {
                                    context = hVar.f3704b;
                                    if (context instanceof Activity) {
                                        z12 = !((Activity) context).isChangingConfigurations();
                                    } else {
                                        z12 = true;
                                    }
                                }
                                if (z11 || z12) {
                                    o oVar5 = this.D;
                                    oVar5.getClass();
                                    map = oVar5.f3759c;
                                    oVar = map.get(fragment.d);
                                    if (oVar != null) {
                                        oVar.a();
                                        map.remove(fragment.d);
                                    }
                                    map2 = oVar5.d;
                                    qVar = map2.get(fragment.d);
                                    if (qVar != null) {
                                        qVar.a();
                                        map2.remove(fragment.d);
                                    }
                                }
                                fragment.f3649s.m();
                                fragment.N.e(Lifecycle.Event.ON_DESTROY);
                                fragment.f3632a = 0;
                                fragment.B = false;
                                fragment.L = false;
                                fragment.S();
                                if (fragment.B) {
                                    throw new SuperNotCalledException(a.i.i("Fragment ", fragment, " did not call through to super.onDestroy()"));
                                }
                                q(false);
                            } else {
                                fragment.f3632a = 0;
                            }
                        }
                        fragment.B = false;
                        fragment.U();
                        if (!fragment.B) {
                            throw new SuperNotCalledException(a.i.i("Fragment ", fragment, " did not call through to super.onDetach()"));
                        }
                        j jVar2 = fragment.f3649s;
                        if (!jVar2.f3726w) {
                            jVar2.m();
                            fragment.f3649s = new j();
                        }
                        r(false);
                        if (!z10) {
                            if (!z11) {
                                o oVar6 = this.D;
                                if (oVar6.f3758b.contains(fragment) && oVar6.f3760e) {
                                    z13 = oVar6.f3761f;
                                }
                                if (!z13) {
                                    fragment.f3648r = null;
                                    fragment.t = null;
                                    fragment.f3647q = null;
                                    String str2 = fragment.f3637g;
                                    if (str2 != null && (fragment2 = map3.get(str2)) != null && fragment2.f3654z) {
                                        fragment.f3636f = fragment2;
                                    }
                                } else if (map3.get(fragment.d) != null) {
                                    for (Fragment fragment5 : map3.values()) {
                                        if (fragment5 == null && fragment.d.equals(fragment5.f3637g)) {
                                            fragment5.f3636f = fragment;
                                            fragment5.f3637g = null;
                                        }
                                    }
                                    map3.put(fragment.d, null);
                                    if (!R()) {
                                        this.D.f3758b.remove(fragment);
                                    }
                                    str = fragment.f3637g;
                                    if (str != null) {
                                        fragment.f3636f = map3.get(str);
                                    }
                                    fragment.N = new androidx.lifecycle.g(fragment);
                                    fragment.X = new androidx.savedstate.b(fragment);
                                    fragment.N.a(fragment.new AnonymousClass2());
                                    fragment.d = UUID.randomUUID().toString();
                                    fragment.f3640j = false;
                                    fragment.f3641k = false;
                                    fragment.f3642l = false;
                                    fragment.f3643m = false;
                                    fragment.f3644n = false;
                                    fragment.f3646p = 0;
                                    fragment.f3647q = null;
                                    fragment.f3649s = new j();
                                    fragment.f3648r = null;
                                    fragment.f3650u = 0;
                                    fragment.f3651v = 0;
                                    fragment.f3652w = null;
                                    fragment.x = false;
                                    fragment.f3653y = false;
                                }
                            } else if (map3.get(fragment.d) != null) {
                                while (r0.hasNext()) {
                                    if (fragment5 == null) {
                                    }
                                }
                                map3.put(fragment.d, null);
                                if (!R()) {
                                    this.D.f3758b.remove(fragment);
                                }
                                str = fragment.f3637g;
                                if (str != null) {
                                    fragment.f3636f = map3.get(str);
                                }
                                fragment.N = new androidx.lifecycle.g(fragment);
                                fragment.X = new androidx.savedstate.b(fragment);
                                fragment.N.a(fragment.new AnonymousClass2());
                                fragment.d = UUID.randomUUID().toString();
                                fragment.f3640j = false;
                                fragment.f3641k = false;
                                fragment.f3642l = false;
                                fragment.f3643m = false;
                                fragment.f3644n = false;
                                fragment.f3646p = 0;
                                fragment.f3647q = null;
                                fragment.f3649s = new j();
                                fragment.f3648r = null;
                                fragment.f3650u = 0;
                                fragment.f3651v = 0;
                                fragment.f3652w = null;
                                fragment.x = false;
                                fragment.f3653y = false;
                            }
                        }
                    }
                }
            }
            if (fragment.f3632a != i15) {
                Log.w("FragmentManager", "moveToState: Fragment state for " + fragment + " not updated inline; expected state " + i15 + " found " + fragment.f3632a);
                fragment.f3632a = i15;
            }
        }
        if (fragment.f3642l && !fragment.f3643m) {
            return;
        }
        if (fragment.F() != null || fragment.I() != null) {
            fragment.v().f3656a = null;
            fragment.v().f3657b = null;
            Fragment.a aVar = fragment.H;
            X(fragment, aVar == null ? 0 : aVar.f3658c, 0, 0, true);
        }
        int i18 = fragment.f3632a;
        if (i18 != 0) {
            if (i18 != 1) {
                if (i18 != 2) {
                    if (i18 == 3) {
                    }
                }
                if (iMin > 3) {
                    fragment.f3649s.Y();
                    fragment.f3649s.J();
                    fragment.f3632a = 4;
                    fragment.B = false;
                    fragment.Y();
                    if (!fragment.B) {
                        throw new SuperNotCalledException(a.i.i("Fragment ", fragment, " did not call through to super.onResume()"));
                    }
                    androidx.lifecycle.g gVar = fragment.N;
                    event2 = Lifecycle.Event.ON_RESUME;
                    gVar.e(event2);
                    if (fragment.D != null) {
                        fragment.O.a(event2);
                    }
                    j jVar3 = fragment.f3649s;
                    jVar3.f3724u = false;
                    jVar3.f3725v = false;
                    jVar3.F(4);
                    fragment.f3649s.J();
                    v(false);
                    fragment.f3633b = null;
                    fragment.f3634c = null;
                }
            }
            if (iMin > 2) {
                fragment.f3649s.Y();
                fragment.f3649s.J();
                fragment.f3632a = 3;
                fragment.B = false;
                fragment.a0();
                if (fragment.B) {
                    throw new SuperNotCalledException(a.i.i("Fragment ", fragment, " did not call through to super.onStart()"));
                }
                androidx.lifecycle.g gVar2 = fragment.N;
                event = Lifecycle.Event.ON_START;
                gVar2.e(event);
                if (fragment.D != null) {
                    fragment.O.a(event);
                }
                j jVar4 = fragment.f3649s;
                jVar4.f3724u = false;
                jVar4.f3725v = false;
                jVar4.F(3);
                x(false);
            }
            if (iMin > 3) {
                fragment.f3649s.Y();
                fragment.f3649s.J();
                fragment.f3632a = 4;
                fragment.B = false;
                fragment.Y();
                if (!fragment.B) {
                    throw new SuperNotCalledException(a.i.i("Fragment ", fragment, " did not call through to super.onResume()"));
                }
                androidx.lifecycle.g gVar3 = fragment.N;
                event2 = Lifecycle.Event.ON_RESUME;
                gVar3.e(event2);
                if (fragment.D != null) {
                    fragment.O.a(event2);
                }
                j jVar5 = fragment.f3649s;
                jVar5.f3724u = false;
                jVar5.f3725v = false;
                jVar5.F(4);
                fragment.f3649s.J();
                v(false);
                fragment.f3633b = null;
                fragment.f3634c = null;
            }
        } else if (iMin > 0) {
            Bundle bundle = fragment.f3633b;
            if (bundle != null) {
                bundle.setClassLoader(this.f3720p.f3704b.getClassLoader());
                fragment.f3634c = fragment.f3633b.getSparseParcelableArray("android:view_state");
                String string = fragment.f3633b.getString("android:target_state");
                if (string == null) {
                    fragment3 = null;
                } else {
                    fragment3 = map3.get(string);
                    if (fragment3 == null) {
                        l0(new IllegalStateException("Fragment no longer exists for key android:target_state: unique id ".concat(string)));
                        throw null;
                    }
                }
                String str3 = fragment3 != null ? fragment3.d : null;
                fragment.f3637g = str3;
                if (str3 != null) {
                    fragment.f3638h = fragment.f3633b.getInt("android:target_req_state", 0);
                }
                boolean z14 = fragment.f3633b.getBoolean("android:user_visible_hint", true);
                fragment.G = z14;
                if (!z14) {
                    fragment.F = true;
                    if (iMin > 2) {
                        iMin = 2;
                    }
                }
            }
            androidx.fragment.app.h hVar2 = this.f3720p;
            fragment.f3648r = hVar2;
            Fragment fragment6 = this.f3722r;
            fragment.t = fragment6;
            fragment.f3647q = fragment6 != null ? fragment6.f3649s : hVar2.d;
            Fragment fragment7 = fragment.f3636f;
            if (fragment7 != null) {
                Fragment fragment8 = map3.get(fragment7.d);
                Fragment fragment9 = fragment.f3636f;
                if (fragment8 != fragment9) {
                    throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.f3636f + " that does not belong to this FragmentManager!");
                }
                if (fragment9.f3632a < 1) {
                    X(fragment9, 1, 0, 0, true);
                }
                fragment.f3637g = fragment.f3636f.d;
                fragment.f3636f = null;
            }
            String str4 = fragment.f3637g;
            if (str4 != null) {
                Fragment fragment10 = map3.get(str4);
                if (fragment10 == null) {
                    StringBuilder sb2 = new StringBuilder("Fragment ");
                    sb2.append(fragment);
                    sb2.append(" declared target fragment ");
                    throw new IllegalStateException(alldocumentreader.office.viewer.filereader.utils.d.e(sb2, fragment.f3637g, " that does not belong to this FragmentManager!"));
                }
                if (fragment10.f3632a < 1) {
                    X(fragment10, 1, 0, 0, true);
                }
            }
            Context context2 = this.f3720p.f3704b;
            t(false);
            fragment.f3649s.f(fragment.f3648r, new androidx.fragment.app.d(fragment), fragment);
            fragment.B = false;
            fragment.P(fragment.f3648r.f3704b);
            if (!fragment.B) {
                throw new SuperNotCalledException(a.i.i("Fragment ", fragment, " did not call through to super.onAttach()"));
            }
            if (fragment.t == null) {
                this.f3720p.G(fragment);
            }
            Context context3 = this.f3720p.f3704b;
            o(false);
            if (fragment.L) {
                Bundle bundle2 = fragment.f3633b;
                if (bundle2 != null && (parcelable = bundle2.getParcelable("android:support:fragments")) != null) {
                    fragment.f3649s.d0(parcelable);
                    j jVar6 = fragment.f3649s;
                    jVar6.f3724u = false;
                    jVar6.f3725v = false;
                    jVar6.F(1);
                }
                fragment.f3632a = 1;
            } else {
                u(false);
                Bundle bundle3 = fragment.f3633b;
                fragment.f3649s.Y();
                fragment.f3632a = 1;
                fragment.B = false;
                fragment.X.a(bundle3);
                fragment.Q(bundle3);
                fragment.L = true;
                if (!fragment.B) {
                    throw new SuperNotCalledException(a.i.i("Fragment ", fragment, " did not call through to super.onCreate()"));
                }
                fragment.N.e(Lifecycle.Event.ON_CREATE);
                p(false);
            }
        }
        if (iMin > 0 && fragment.f3642l && !fragment.f3645o) {
            fragment.e0(fragment.V(fragment.f3633b), null, fragment.f3633b);
            View view3 = fragment.D;
            if (view3 != null) {
                fragment.E = view3;
                view3.setSaveFromParentEnabled(false);
                if (fragment.x) {
                    fragment.D.setVisibility(8);
                }
                z(false);
            } else {
                fragment.E = null;
            }
        }
        if (iMin > 1) {
            if (!fragment.f3642l) {
                int i19 = fragment.f3651v;
                if (i19 == 0) {
                    viewGroup2 = null;
                } else {
                    if (i19 == -1) {
                        l0(new IllegalArgumentException(a.i.i("Cannot create fragment ", fragment, " for a container view with no id")));
                        throw null;
                    }
                    viewGroup2 = (ViewGroup) this.f3721q.A(i19);
                    if (viewGroup2 == null && !fragment.f3644n) {
                        try {
                            resourceName = fragment.m0().getResources().getResourceName(fragment.f3651v);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        l0(new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.f3651v) + " (" + resourceName + ") for fragment " + fragment));
                        throw null;
                    }
                }
                fragment.C = viewGroup2;
                fragment.e0(fragment.V(fragment.f3633b), viewGroup2, fragment.f3633b);
                View view4 = fragment.D;
                if (view4 != null) {
                    fragment.E = view4;
                    view4.setSaveFromParentEnabled(false);
                    if (viewGroup2 != null) {
                        viewGroup2.addView(fragment.D);
                    }
                    if (fragment.x) {
                        fragment.D.setVisibility(8);
                    }
                    z(false);
                    fragment.I = fragment.D.getVisibility() == 0 && fragment.C != null;
                } else {
                    fragment.E = null;
                }
            }
            Bundle bundle4 = fragment.f3633b;
            fragment.f3649s.Y();
            fragment.f3632a = 2;
            fragment.B = false;
            fragment.N(bundle4);
            if (!fragment.B) {
                throw new SuperNotCalledException(a.i.i("Fragment ", fragment, " did not call through to super.onActivityCreated()"));
            }
            j jVar7 = fragment.f3649s;
            jVar7.f3724u = false;
            jVar7.f3725v = false;
            jVar7.F(2);
            n(false);
            if (fragment.D != null) {
                SparseArray<Parcelable> sparseArray = fragment.f3634c;
                if (sparseArray != null) {
                    fragment.E.restoreHierarchyState(sparseArray);
                    fragment.f3634c = null;
                }
                fragment.B = true;
                if (fragment.D != null) {
                    fragment.O.a(Lifecycle.Event.ON_CREATE);
                }
            }
            fragment.f3633b = null;
        }
        if (iMin > 2) {
            fragment.f3649s.Y();
            fragment.f3649s.J();
            fragment.f3632a = 3;
            fragment.B = false;
            fragment.a0();
            if (fragment.B) {
                throw new SuperNotCalledException(a.i.i("Fragment ", fragment, " did not call through to super.onStart()"));
            }
            androidx.lifecycle.g gVar4 = fragment.N;
            event = Lifecycle.Event.ON_START;
            gVar4.e(event);
            if (fragment.D != null) {
                fragment.O.a(event);
            }
            j jVar8 = fragment.f3649s;
            jVar8.f3724u = false;
            jVar8.f3725v = false;
            jVar8.F(3);
            x(false);
        }
        if (iMin > 3) {
            fragment.f3649s.Y();
            fragment.f3649s.J();
            fragment.f3632a = 4;
            fragment.B = false;
            fragment.Y();
            if (!fragment.B) {
                throw new SuperNotCalledException(a.i.i("Fragment ", fragment, " did not call through to super.onResume()"));
            }
            androidx.lifecycle.g gVar5 = fragment.N;
            event2 = Lifecycle.Event.ON_RESUME;
            gVar5.e(event2);
            if (fragment.D != null) {
                fragment.O.a(event2);
            }
            j jVar9 = fragment.f3649s;
            jVar9.f3724u = false;
            jVar9.f3725v = false;
            jVar9.F(4);
            fragment.f3649s.J();
            v(false);
            fragment.f3633b = null;
            fragment.f3634c = null;
        }
        i15 = iMin;
        if (fragment.f3632a != i15) {
            Log.w("FragmentManager", "moveToState: Fragment state for " + fragment + " not updated inline; expected state " + i15 + " found " + fragment.f3632a);
            fragment.f3632a = i15;
        }
    }

    public final void Y() {
        this.f3724u = false;
        this.f3725v = false;
        ArrayList<Fragment> arrayList = this.f3710f;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Fragment fragment = arrayList.get(i10);
            if (fragment != null) {
                fragment.f3649s.Y();
            }
        }
    }

    public final boolean Z() {
        if (R()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        J();
        I();
        Fragment fragment = this.f3723s;
        if (fragment != null && fragment.J().Z()) {
            return true;
        }
        boolean zA0 = a0(this.f3727y, this.f3728z, -1, 0);
        if (zA0) {
            this.d = true;
            try {
                c0(this.f3727y, this.f3728z);
                h();
            } catch (Throwable th2) {
                h();
                throw th2;
            }
        }
        m0();
        if (this.x) {
            this.x = false;
            k0();
        }
        this.f3711g.values().removeAll(Collections.singleton(null));
        return zA0;
    }

    @Override // androidx.fragment.app.i
    public final androidx.fragment.app.a a() {
        return new androidx.fragment.app.a(this);
    }

    public final boolean a0(ArrayList arrayList, ArrayList arrayList2, int i10, int i11) {
        androidx.fragment.app.a aVar;
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f3712h;
        if (arrayList3 == null) {
            return false;
        }
        if (i10 >= 0 || (i11 & 1) != 0) {
            int i12 = -1;
            if (i10 >= 0) {
                int size = arrayList3.size() - 1;
                while (size >= 0) {
                    androidx.fragment.app.a aVar2 = this.f3712h.get(size);
                    if (i10 >= 0 && i10 == aVar2.f3671s) {
                        break;
                    }
                    size--;
                }
                if (size < 0) {
                    return false;
                }
                if ((i11 & 1) != 0) {
                    do {
                        size--;
                        if (size < 0) {
                            break;
                        }
                        aVar = this.f3712h.get(size);
                        if (i10 < 0) {
                            break;
                        }
                    } while (i10 == aVar.f3671s);
                }
                i12 = size;
            }
            if (i12 == this.f3712h.size() - 1) {
                return false;
            }
            for (int size2 = this.f3712h.size() - 1; size2 > i12; size2--) {
                arrayList.add(this.f3712h.remove(size2));
                arrayList2.add(Boolean.TRUE);
            }
        } else {
            int size3 = arrayList3.size() - 1;
            if (size3 < 0) {
                return false;
            }
            arrayList.add(this.f3712h.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    @Override // androidx.fragment.app.i
    public final Fragment b(String str) {
        if (str != null) {
            ArrayList<Fragment> arrayList = this.f3710f;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Fragment fragment = arrayList.get(size);
                if (fragment != null && str.equals(fragment.f3652w)) {
                    return fragment;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (Fragment fragment2 : this.f3711g.values()) {
            if (fragment2 != null && str.equals(fragment2.f3652w)) {
                return fragment2;
            }
        }
        return null;
    }

    public final void b0(Fragment fragment) {
        boolean z10 = !(fragment.f3646p > 0);
        if (!fragment.f3653y || z10) {
            synchronized (this.f3710f) {
                this.f3710f.remove(fragment);
            }
            if (P(fragment)) {
                this.t = true;
            }
            fragment.f3640j = false;
            fragment.f3641k = true;
        }
    }

    @Override // androidx.fragment.app.i
    public final List<Fragment> c() {
        List<Fragment> list;
        if (this.f3710f.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f3710f) {
            list = (List) this.f3710f.clone();
        }
        return list;
    }

    public final void c0(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        if (arrayList2 == null || arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        L(arrayList, arrayList2);
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            if (!arrayList.get(i10).f3789p) {
                if (i11 != i10) {
                    K(arrayList, arrayList2, i11, i10);
                }
                i11 = i10 + 1;
                if (arrayList2.get(i10).booleanValue()) {
                    while (i11 < size && arrayList2.get(i11).booleanValue() && !arrayList.get(i11).f3789p) {
                        i11++;
                    }
                }
                K(arrayList, arrayList2, i10, i11);
                i10 = i11 - 1;
            }
            i10++;
        }
        if (i11 != size) {
            K(arrayList, arrayList2, i11, size);
        }
    }

    public final void d(t3.d<Fragment> dVar) {
        int i10 = this.f3719o;
        if (i10 < 1) {
            return;
        }
        int iMin = Math.min(i10, 3);
        ArrayList<Fragment> arrayList = this.f3710f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            Fragment fragment = arrayList.get(i11);
            if (fragment.f3632a < iMin) {
                Fragment.a aVar = fragment.H;
                X(fragment, iMin, aVar == null ? 0 : aVar.d, aVar == null ? 0 : aVar.f3659e, false);
                if (fragment.D != null && !fragment.x && fragment.I) {
                    dVar.add(fragment);
                }
            }
        }
    }

    public final void d0(Parcelable parcelable) {
        Fragment fragment;
        Bundle bundle;
        p next;
        if (parcelable == null) {
            return;
        }
        n nVar = (n) parcelable;
        if (nVar.f3753a == null) {
            return;
        }
        for (Fragment fragment2 : this.D.f3758b) {
            Iterator<p> it = nVar.f3753a.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!next.f3763b.equals(fragment2.d));
            if (next == null) {
                X(fragment2, 1, 0, 0, false);
                fragment2.f3641k = true;
                X(fragment2, 0, 0, 0, false);
            } else {
                next.f3774n = fragment2;
                fragment2.f3634c = null;
                fragment2.f3646p = 0;
                fragment2.f3643m = false;
                fragment2.f3640j = false;
                Fragment fragment3 = fragment2.f3636f;
                fragment2.f3637g = fragment3 != null ? fragment3.d : null;
                fragment2.f3636f = null;
                Bundle bundle2 = next.f3773m;
                if (bundle2 != null) {
                    bundle2.setClassLoader(this.f3720p.f3704b.getClassLoader());
                    fragment2.f3634c = next.f3773m.getSparseParcelableArray("android:view_state");
                    fragment2.f3633b = next.f3773m;
                }
            }
        }
        this.f3711g.clear();
        for (p pVar : nVar.f3753a) {
            if (pVar != null) {
                ClassLoader classLoader = this.f3720p.f3704b.getClassLoader();
                androidx.fragment.app.g gVarO = O();
                if (pVar.f3774n == null) {
                    Bundle bundle3 = pVar.f3770j;
                    if (bundle3 != null) {
                        bundle3.setClassLoader(classLoader);
                    }
                    Fragment fragmentA = gVarO.a(classLoader, pVar.f3762a);
                    pVar.f3774n = fragmentA;
                    j jVar = fragmentA.f3647q;
                    if (jVar != null && jVar.R()) {
                        throw new IllegalStateException("Fragment already added and state has been saved");
                    }
                    fragmentA.f3635e = bundle3;
                    Bundle bundle4 = pVar.f3773m;
                    if (bundle4 != null) {
                        bundle4.setClassLoader(classLoader);
                        fragment = pVar.f3774n;
                        bundle = pVar.f3773m;
                    } else {
                        fragment = pVar.f3774n;
                        bundle = new Bundle();
                    }
                    fragment.f3633b = bundle;
                    Fragment fragment4 = pVar.f3774n;
                    fragment4.d = pVar.f3763b;
                    fragment4.f3642l = pVar.f3764c;
                    fragment4.f3644n = true;
                    fragment4.f3650u = pVar.d;
                    fragment4.f3651v = pVar.f3765e;
                    fragment4.f3652w = pVar.f3766f;
                    fragment4.f3654z = pVar.f3767g;
                    fragment4.f3641k = pVar.f3768h;
                    fragment4.f3653y = pVar.f3769i;
                    fragment4.x = pVar.f3771k;
                    fragment4.M = Lifecycle.State.values()[pVar.f3772l];
                }
                Fragment fragment5 = pVar.f3774n;
                fragment5.f3647q = this;
                this.f3711g.put(fragment5.d, fragment5);
                pVar.f3774n = null;
            }
        }
        this.f3710f.clear();
        ArrayList<String> arrayList = nVar.f3754b;
        if (arrayList != null) {
            for (String str : arrayList) {
                Fragment fragment6 = this.f3711g.get(str);
                if (fragment6 == null) {
                    l0(new IllegalStateException(androidx.appcompat.widget.wps.fc.codec.a.i("No instantiated fragment for (", str, ")")));
                    throw null;
                }
                fragment6.f3640j = true;
                if (this.f3710f.contains(fragment6)) {
                    throw new IllegalStateException("Already added " + fragment6);
                }
                synchronized (this.f3710f) {
                    this.f3710f.add(fragment6);
                }
            }
        }
        if (nVar.f3755c != null) {
            this.f3712h = new ArrayList<>(nVar.f3755c.length);
            int i10 = 0;
            while (true) {
                androidx.fragment.app.b[] bVarArr = nVar.f3755c;
                if (i10 >= bVarArr.length) {
                    break;
                }
                androidx.fragment.app.b bVar = bVarArr[i10];
                bVar.getClass();
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(this);
                int i11 = 0;
                int i12 = 0;
                while (true) {
                    int[] iArr = bVar.f3674a;
                    if (i11 >= iArr.length) {
                        break;
                    }
                    q.a aVar2 = new q.a();
                    int i13 = i11 + 1;
                    aVar2.f3790a = iArr[i11];
                    String str2 = bVar.f3675b.get(i12);
                    aVar2.f3791b = str2 != null ? this.f3711g.get(str2) : null;
                    aVar2.f3795g = Lifecycle.State.values()[bVar.f3676c[i12]];
                    aVar2.f3796h = Lifecycle.State.values()[bVar.d[i12]];
                    int i14 = i13 + 1;
                    int i15 = iArr[i13];
                    aVar2.f3792c = i15;
                    int i16 = i14 + 1;
                    int i17 = iArr[i14];
                    aVar2.d = i17;
                    int i18 = i16 + 1;
                    int i19 = iArr[i16];
                    aVar2.f3793e = i19;
                    int i20 = iArr[i18];
                    aVar2.f3794f = i20;
                    aVar.f3776b = i15;
                    aVar.f3777c = i17;
                    aVar.d = i19;
                    aVar.f3778e = i20;
                    aVar.b(aVar2);
                    i12++;
                    i11 = i18 + 1;
                }
                aVar.f3779f = bVar.f3677e;
                aVar.f3780g = bVar.f3678f;
                aVar.f3782i = bVar.f3679g;
                aVar.f3671s = bVar.f3680h;
                aVar.f3781h = true;
                aVar.f3783j = bVar.f3681i;
                aVar.f3784k = bVar.f3682j;
                aVar.f3785l = bVar.f3683k;
                aVar.f3786m = bVar.f3684l;
                aVar.f3787n = bVar.f3685m;
                aVar.f3788o = bVar.f3686n;
                aVar.f3789p = bVar.f3687o;
                aVar.c(1);
                this.f3712h.add(aVar);
                int i21 = aVar.f3671s;
                if (i21 >= 0) {
                    h0(i21, aVar);
                }
                i10++;
            }
        } else {
            this.f3712h = null;
        }
        String str3 = nVar.d;
        if (str3 != null) {
            Fragment fragment7 = this.f3711g.get(str3);
            this.f3723s = fragment7;
            D(fragment7);
        }
        this.f3709e = nVar.f3756e;
    }

    public final void e(Fragment fragment, boolean z10) {
        T(fragment);
        if (fragment.f3653y) {
            return;
        }
        if (this.f3710f.contains(fragment)) {
            throw new IllegalStateException("Fragment already added: " + fragment);
        }
        synchronized (this.f3710f) {
            this.f3710f.add(fragment);
        }
        fragment.f3640j = true;
        fragment.f3641k = false;
        if (fragment.D == null) {
            fragment.J = false;
        }
        if (P(fragment)) {
            this.t = true;
        }
        if (z10) {
            X(fragment, this.f3719o, 0, 0, false);
        }
    }

    public final n e0() {
        androidx.fragment.app.b[] bVarArr;
        ArrayList<String> arrayList;
        int size;
        Bundle bundle;
        HashMap<String, Fragment> map = this.f3711g;
        Iterator<Fragment> it = map.values().iterator();
        while (true) {
            bVarArr = null;
            if (!it.hasNext()) {
                break;
            }
            Fragment next = it.next();
            if (next != null) {
                if (next.F() != null) {
                    Fragment.a aVar = next.H;
                    int i10 = aVar == null ? 0 : aVar.f3658c;
                    View viewF = next.F();
                    Animation animation = viewF.getAnimation();
                    if (animation != null) {
                        animation.cancel();
                        viewF.clearAnimation();
                    }
                    next.v().f3656a = null;
                    X(next, i10, 0, 0, false);
                } else if (next.I() != null) {
                    next.I().end();
                }
            }
        }
        J();
        this.f3724u = true;
        if (map.isEmpty()) {
            return null;
        }
        ArrayList<p> arrayList2 = new ArrayList<>(map.size());
        boolean z10 = false;
        for (Fragment fragment : map.values()) {
            if (fragment != null) {
                if (fragment.f3647q != this) {
                    l0(new IllegalStateException(a.i.i("Failure saving state: active ", fragment, " was removed from the FragmentManager")));
                    throw null;
                }
                p pVar = new p(fragment);
                arrayList2.add(pVar);
                if (fragment.f3632a <= 0 || pVar.f3773m != null) {
                    pVar.f3773m = fragment.f3633b;
                } else {
                    if (this.B == null) {
                        this.B = new Bundle();
                    }
                    fragment.l0(this.B);
                    w(false);
                    if (this.B.isEmpty()) {
                        bundle = null;
                    } else {
                        bundle = this.B;
                        this.B = null;
                    }
                    if (fragment.D != null) {
                        f0(fragment);
                    }
                    if (fragment.f3634c != null) {
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        bundle.putSparseParcelableArray("android:view_state", fragment.f3634c);
                    }
                    if (!fragment.G) {
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        bundle.putBoolean("android:user_visible_hint", fragment.G);
                    }
                    pVar.f3773m = bundle;
                    String str = fragment.f3637g;
                    if (str != null) {
                        Fragment fragment2 = map.get(str);
                        if (fragment2 == null) {
                            l0(new IllegalStateException("Failure saving state: " + fragment + " has target not in fragment manager: " + fragment.f3637g));
                            throw null;
                        }
                        if (pVar.f3773m == null) {
                            pVar.f3773m = new Bundle();
                        }
                        Bundle bundle2 = pVar.f3773m;
                        if (fragment2.f3647q != this) {
                            l0(new IllegalStateException(a.i.i("Fragment ", fragment2, " is not currently in the FragmentManager")));
                            throw null;
                        }
                        bundle2.putString("android:target_state", fragment2.d);
                        int i11 = fragment.f3638h;
                        if (i11 != 0) {
                            pVar.f3773m.putInt("android:target_req_state", i11);
                        }
                    }
                }
                z10 = true;
            }
        }
        if (!z10) {
            return null;
        }
        ArrayList<Fragment> arrayList3 = this.f3710f;
        int size2 = arrayList3.size();
        if (size2 > 0) {
            arrayList = new ArrayList<>(size2);
            for (Fragment fragment3 : arrayList3) {
                arrayList.add(fragment3.d);
                if (fragment3.f3647q != this) {
                    l0(new IllegalStateException(a.i.i("Failure saving state: active ", fragment3, " was removed from the FragmentManager")));
                    throw null;
                }
            }
        } else {
            arrayList = null;
        }
        ArrayList<androidx.fragment.app.a> arrayList4 = this.f3712h;
        if (arrayList4 != null && (size = arrayList4.size()) > 0) {
            bVarArr = new androidx.fragment.app.b[size];
            for (int i12 = 0; i12 < size; i12++) {
                bVarArr[i12] = new androidx.fragment.app.b(this.f3712h.get(i12));
            }
        }
        n nVar = new n();
        nVar.f3753a = arrayList2;
        nVar.f3754b = arrayList;
        nVar.f3755c = bVarArr;
        Fragment fragment4 = this.f3723s;
        if (fragment4 != null) {
            nVar.d = fragment4.d;
        }
        nVar.f3756e = this.f3709e;
        return nVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(androidx.fragment.app.h hVar, androidx.appcompat.widget.wps.system.b bVar, Fragment fragment) {
        if (this.f3720p != null) {
            throw new IllegalStateException("Already attached");
        }
        this.f3720p = hVar;
        this.f3721q = bVar;
        this.f3722r = fragment;
        if (fragment != null) {
            m0();
        }
        if (hVar instanceof androidx.activity.c) {
            androidx.activity.c cVar = (androidx.activity.c) hVar;
            OnBackPressedDispatcher onBackPressedDispatcher = cVar.getOnBackPressedDispatcher();
            this.f3714j = onBackPressedDispatcher;
            androidx.lifecycle.f fVar = cVar;
            if (fragment != null) {
                fVar = fragment;
            }
            onBackPressedDispatcher.a(fVar, this.f3715k);
        }
        if (fragment != null) {
            o oVar = fragment.f3647q.D;
            HashMap<String, o> map = oVar.f3759c;
            o oVar2 = map.get(fragment.d);
            if (oVar2 == null) {
                oVar2 = new o(oVar.f3760e);
                map.put(fragment.d, oVar2);
            }
            this.D = oVar2;
            return;
        }
        if (!(hVar instanceof androidx.lifecycle.r)) {
            this.D = new o(false);
            return;
        }
        androidx.lifecycle.q viewModelStore = ((androidx.lifecycle.r) hVar).getViewModelStore();
        o.a aVar = o.f3757g;
        String canonicalName = o.class.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        String strConcat = "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName);
        androidx.lifecycle.o oVarA = viewModelStore.f3892a.get(strConcat);
        if (!o.class.isInstance(oVarA)) {
            oVarA = aVar instanceof androidx.lifecycle.p ? ((androidx.lifecycle.p) aVar).a() : aVar.a();
            androidx.lifecycle.o oVarPut = viewModelStore.f3892a.put(strConcat, oVarA);
            if (oVarPut != null) {
                oVarPut.a();
            }
        }
        this.D = (o) oVarA;
    }

    public final void f0(Fragment fragment) {
        if (fragment.E == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = this.C;
        if (sparseArray == null) {
            this.C = new SparseArray<>();
        } else {
            sparseArray.clear();
        }
        fragment.E.saveHierarchyState(this.C);
        if (this.C.size() > 0) {
            fragment.f3634c = this.C;
            this.C = null;
        }
    }

    public final void g(Fragment fragment) {
        if (fragment.f3653y) {
            fragment.f3653y = false;
            if (fragment.f3640j) {
                return;
            }
            if (this.f3710f.contains(fragment)) {
                throw new IllegalStateException("Fragment already added: " + fragment);
            }
            synchronized (this.f3710f) {
                this.f3710f.add(fragment);
            }
            fragment.f3640j = true;
            if (P(fragment)) {
                this.t = true;
            }
        }
    }

    public final void g0() {
        synchronized (this) {
            boolean z10 = false;
            ArrayList<h> arrayList = this.f3708c;
            if (arrayList != null && arrayList.size() == 1) {
                z10 = true;
            }
            if (z10) {
                this.f3720p.f3705c.removeCallbacks(this.E);
                this.f3720p.f3705c.post(this.E);
                m0();
            }
        }
    }

    public final void h() {
        this.d = false;
        this.f3728z.clear();
        this.f3727y.clear();
    }

    public final void h0(int i10, androidx.fragment.app.a aVar) {
        synchronized (this) {
            if (this.f3716l == null) {
                this.f3716l = new ArrayList<>();
            }
            int size = this.f3716l.size();
            if (i10 < size) {
                this.f3716l.set(i10, aVar);
            } else {
                while (size < i10) {
                    this.f3716l.add(null);
                    if (this.f3717m == null) {
                        this.f3717m = new ArrayList<>();
                    }
                    this.f3717m.add(Integer.valueOf(size));
                    size++;
                }
                this.f3716l.add(aVar);
            }
        }
    }

    public final void i(androidx.fragment.app.a aVar, boolean z10, boolean z11, boolean z12) {
        if (z10) {
            aVar.i(z12);
        } else {
            aVar.h();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z10));
        if (z11) {
            v.j(this, arrayList, arrayList2, 0, 1, true);
        }
        if (z12) {
            W(this.f3719o, true);
        }
        for (Fragment fragment : this.f3711g.values()) {
            if (fragment != null && fragment.D != null && fragment.I && aVar.k(fragment.f3651v)) {
                float f10 = fragment.K;
                if (f10 > 0.0f) {
                    fragment.D.setAlpha(f10);
                }
                if (z12) {
                    fragment.K = 0.0f;
                } else {
                    fragment.K = -1.0f;
                    fragment.I = false;
                }
            }
        }
    }

    public final void i0(Fragment fragment, Lifecycle.State state) {
        if (this.f3711g.get(fragment.d) == fragment && (fragment.f3648r == null || fragment.f3647q == this)) {
            fragment.M = state;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public final void j(Fragment fragment) {
        if (fragment.f3653y) {
            return;
        }
        fragment.f3653y = true;
        if (fragment.f3640j) {
            synchronized (this.f3710f) {
                this.f3710f.remove(fragment);
            }
            if (P(fragment)) {
                this.t = true;
            }
            fragment.f3640j = false;
        }
    }

    public final void j0(Fragment fragment) {
        if (fragment == null || (this.f3711g.get(fragment.d) == fragment && (fragment.f3648r == null || fragment.f3647q == this))) {
            Fragment fragment2 = this.f3723s;
            this.f3723s = fragment;
            D(fragment2);
            D(this.f3723s);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public final boolean k() {
        if (this.f3719o < 1) {
            return false;
        }
        int i10 = 0;
        while (true) {
            ArrayList<Fragment> arrayList = this.f3710f;
            if (i10 >= arrayList.size()) {
                return false;
            }
            Fragment fragment = arrayList.get(i10);
            if (fragment != null && fragment.d0()) {
                return true;
            }
            i10++;
        }
    }

    public final void k0() {
        for (Fragment fragment : this.f3711g.values()) {
            if (fragment != null && fragment.F) {
                if (this.d) {
                    this.x = true;
                } else {
                    fragment.F = false;
                    X(fragment, this.f3719o, 0, 0, false);
                }
            }
        }
    }

    public final boolean l() {
        if (this.f3719o < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            ArrayList<Fragment> arrayList2 = this.f3710f;
            if (i10 >= arrayList2.size()) {
                break;
            }
            Fragment fragment = arrayList2.get(i10);
            if (fragment != null) {
                if (!fragment.x ? fragment.f3649s.l() | false : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    arrayList.add(fragment);
                    z10 = true;
                }
            }
            i10++;
        }
        if (this.f3713i != null) {
            for (int i11 = 0; i11 < this.f3713i.size(); i11++) {
                Fragment fragment2 = this.f3713i.get(i11);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.getClass();
                }
            }
        }
        this.f3713i = arrayList;
        return z10;
    }

    public final void l0(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new m4.b());
        androidx.fragment.app.h hVar = this.f3720p;
        try {
            if (hVar != null) {
                hVar.H(printWriter, new String[0]);
            } else {
                G("  ", null, printWriter, new String[0]);
            }
            throw runtimeException;
        } catch (Exception e4) {
            Log.e("FragmentManager", "Failed dumping state", e4);
            throw runtimeException;
        }
    }

    public final void m() {
        this.f3726w = true;
        J();
        F(0);
        this.f3720p = null;
        this.f3721q = null;
        this.f3722r = null;
        if (this.f3714j != null) {
            Iterator<androidx.activity.a> it = this.f3715k.f1606b.iterator();
            while (it.hasNext()) {
                it.next().cancel();
            }
            this.f3714j = null;
        }
    }

    public final void m0() {
        ArrayList<h> arrayList = this.f3708c;
        a aVar = this.f3715k;
        if (arrayList != null && !arrayList.isEmpty()) {
            aVar.f1605a = true;
        } else {
            ArrayList<androidx.fragment.app.a> arrayList2 = this.f3712h;
            aVar.f1605a = (arrayList2 != null ? arrayList2.size() : 0) > 0 && Q(this.f3722r);
        }
    }

    public final void n(boolean z10) {
        Fragment fragment = this.f3722r;
        if (fragment != null) {
            j jVar = fragment.f3647q;
            if (jVar instanceof j) {
                jVar.n(true);
            }
        }
        Iterator<f> it = this.f3718n.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z10) {
                throw null;
            }
        }
    }

    public final void o(boolean z10) {
        Fragment fragment = this.f3722r;
        if (fragment != null) {
            j jVar = fragment.f3647q;
            if (jVar instanceof j) {
                jVar.o(true);
            }
        }
        Iterator<f> it = this.f3718n.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z10) {
                throw null;
            }
        }
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        if (!"fragment".equals(str)) {
            return null;
        }
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f3738a);
        if (attributeValue == null) {
            attributeValue = typedArrayObtainStyledAttributes.getString(0);
        }
        String str2 = attributeValue;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        String string = typedArrayObtainStyledAttributes.getString(2);
        typedArrayObtainStyledAttributes.recycle();
        if (str2 != null) {
            ClassLoader classLoader = context.getClassLoader();
            try {
                t3.h<String, Class<?>> hVar = androidx.fragment.app.g.f3702a;
                Class<?> orDefault = hVar.getOrDefault(str2, null);
                if (orDefault == null) {
                    orDefault = Class.forName(str2, false, classLoader);
                    hVar.put(str2, orDefault);
                }
                zIsAssignableFrom = Fragment.class.isAssignableFrom(orDefault);
            } catch (ClassNotFoundException unused) {
                zIsAssignableFrom = false;
            }
            if (zIsAssignableFrom) {
                int id2 = view != null ? view.getId() : 0;
                if (id2 == -1 && resourceId == -1 && string == null) {
                    throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + str2);
                }
                Fragment fragmentM = resourceId != -1 ? M(resourceId) : null;
                if (fragmentM == null && string != null) {
                    fragmentM = b(string);
                }
                if (fragmentM == null && id2 != -1) {
                    fragmentM = M(id2);
                }
                if (fragmentM == null) {
                    fragmentM = O().a(context.getClassLoader(), str2);
                    fragmentM.f3642l = true;
                    fragmentM.f3650u = resourceId != 0 ? resourceId : id2;
                    fragmentM.f3651v = id2;
                    fragmentM.f3652w = string;
                    fragmentM.f3643m = true;
                    fragmentM.f3647q = this;
                    androidx.fragment.app.h hVar2 = this.f3720p;
                    fragmentM.f3648r = hVar2;
                    Context context2 = hVar2.f3704b;
                    fragmentM.B = true;
                    if ((hVar2 != null ? hVar2.f3703a : null) != null) {
                        fragmentM.B = true;
                    }
                    e(fragmentM, true);
                } else {
                    if (fragmentM.f3643m) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + str2);
                    }
                    fragmentM.f3643m = true;
                    androidx.fragment.app.h hVar3 = this.f3720p;
                    fragmentM.f3648r = hVar3;
                    Context context3 = hVar3.f3704b;
                    fragmentM.B = true;
                    if ((hVar3 != null ? hVar3.f3703a : null) != null) {
                        fragmentM.B = true;
                    }
                }
                Fragment fragment = fragmentM;
                int i10 = this.f3719o;
                if (i10 >= 1 || !fragment.f3642l) {
                    X(fragment, i10, 0, 0, false);
                } else {
                    X(fragment, 1, 0, 0, false);
                }
                View view2 = fragment.D;
                if (view2 == null) {
                    throw new IllegalStateException(androidx.appcompat.widget.wps.fc.codec.a.i("Fragment ", str2, " did not create a view."));
                }
                if (resourceId != 0) {
                    view2.setId(resourceId);
                }
                if (fragment.D.getTag() == null) {
                    fragment.D.setTag(string);
                }
                return fragment.D;
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    public final void p(boolean z10) {
        Fragment fragment = this.f3722r;
        if (fragment != null) {
            j jVar = fragment.f3647q;
            if (jVar instanceof j) {
                jVar.p(true);
            }
        }
        Iterator<f> it = this.f3718n.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z10) {
                throw null;
            }
        }
    }

    public final void q(boolean z10) {
        Fragment fragment = this.f3722r;
        if (fragment != null) {
            j jVar = fragment.f3647q;
            if (jVar instanceof j) {
                jVar.q(true);
            }
        }
        Iterator<f> it = this.f3718n.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z10) {
                throw null;
            }
        }
    }

    public final void r(boolean z10) {
        Fragment fragment = this.f3722r;
        if (fragment != null) {
            j jVar = fragment.f3647q;
            if (jVar instanceof j) {
                jVar.r(true);
            }
        }
        Iterator<f> it = this.f3718n.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z10) {
                throw null;
            }
        }
    }

    public final void s(boolean z10) {
        Fragment fragment = this.f3722r;
        if (fragment != null) {
            j jVar = fragment.f3647q;
            if (jVar instanceof j) {
                jVar.s(true);
            }
        }
        Iterator<f> it = this.f3718n.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z10) {
                throw null;
            }
        }
    }

    public final void t(boolean z10) {
        Fragment fragment = this.f3722r;
        if (fragment != null) {
            j jVar = fragment.f3647q;
            if (jVar instanceof j) {
                jVar.t(true);
            }
        }
        Iterator<f> it = this.f3718n.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z10) {
                throw null;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Object obj = this.f3722r;
        if (obj == null) {
            obj = this.f3720p;
        }
        a.m.o(sb2, obj);
        sb2.append("}}");
        return sb2.toString();
    }

    public final void u(boolean z10) {
        Fragment fragment = this.f3722r;
        if (fragment != null) {
            j jVar = fragment.f3647q;
            if (jVar instanceof j) {
                jVar.u(true);
            }
        }
        Iterator<f> it = this.f3718n.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z10) {
                throw null;
            }
        }
    }

    public final void v(boolean z10) {
        Fragment fragment = this.f3722r;
        if (fragment != null) {
            j jVar = fragment.f3647q;
            if (jVar instanceof j) {
                jVar.v(true);
            }
        }
        Iterator<f> it = this.f3718n.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z10) {
                throw null;
            }
        }
    }

    public final void w(boolean z10) {
        Fragment fragment = this.f3722r;
        if (fragment != null) {
            j jVar = fragment.f3647q;
            if (jVar instanceof j) {
                jVar.w(true);
            }
        }
        Iterator<f> it = this.f3718n.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z10) {
                throw null;
            }
        }
    }

    public final void x(boolean z10) {
        Fragment fragment = this.f3722r;
        if (fragment != null) {
            j jVar = fragment.f3647q;
            if (jVar instanceof j) {
                jVar.x(true);
            }
        }
        Iterator<f> it = this.f3718n.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z10) {
                throw null;
            }
        }
    }

    public final void y(boolean z10) {
        Fragment fragment = this.f3722r;
        if (fragment != null) {
            j jVar = fragment.f3647q;
            if (jVar instanceof j) {
                jVar.y(true);
            }
        }
        Iterator<f> it = this.f3718n.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z10) {
                throw null;
            }
        }
    }

    public final void z(boolean z10) {
        Fragment fragment = this.f3722r;
        if (fragment != null) {
            j jVar = fragment.f3647q;
            if (jVar instanceof j) {
                jVar.z(true);
            }
        }
        Iterator<f> it = this.f3718n.iterator();
        while (it.hasNext()) {
            it.next().getClass();
            if (!z10) {
                throw null;
            }
        }
    }
}
