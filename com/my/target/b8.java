package com.my.target;

import android.content.Context;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class b8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference<View> f8827b;
    public long d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f8828c = -1.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<a8> f8826a = new ArrayList<>();

    public b8(x8 x8Var) {
        for (g5 g5Var : x8Var.a()) {
            if (g5Var instanceof a8) {
                this.f8826a.add((a8) g5Var);
            }
        }
    }

    public static b8 a(x8 x8Var) {
        return new b8(x8Var);
    }

    public final void a() {
        Iterator<a8> it = this.f8826a.iterator();
        while (it.hasNext()) {
            it.next().a(-1.0f);
        }
    }

    public final void a(double d, int i10, Context context) {
        float f10;
        ArrayList arrayList = new ArrayList();
        Iterator<a8> it = this.f8826a.iterator();
        while (it.hasNext()) {
            a8 next = it.next();
            int iF = next.f();
            int iE = next.e();
            if (!(iF <= i10 && (iE == 0 || iE >= i10)) || next.d > d) {
                f10 = -1.0f;
                next.a(f10);
            } else {
                if (next.d() >= 0.0f) {
                    float f11 = i10;
                    if (f11 > next.d()) {
                        if (f11 - next.d() >= next.f9172e) {
                            arrayList.add(next);
                            it.remove();
                        }
                    }
                }
                f10 = i10;
                next.a(f10);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        y8.a(arrayList, context);
    }

    public void a(View view) {
        WeakReference<View> weakReference;
        if (view != null || (weakReference = this.f8827b) == null) {
            this.f8827b = new WeakReference<>(view);
        } else {
            weakReference.clear();
        }
    }

    public final boolean a(int i10) {
        float f10 = i10;
        float f11 = this.f8828c;
        if (f10 < f11) {
            return false;
        }
        return this.d <= 0 || (((long) (f10 - f11)) * 1000) - (System.currentTimeMillis() - this.d) <= 1000;
    }

    public final void b(double d, int i10, Context context) {
        if (this.f8826a.isEmpty()) {
            return;
        }
        if (context != null) {
            a(d, i10, context);
            return;
        }
        Iterator<a8> it = this.f8826a.iterator();
        while (it.hasNext()) {
            it.next().a(-1.0f);
        }
    }

    public void b(int i10) {
        Context context;
        double dA;
        View view;
        float f10 = i10;
        if (f10 == this.f8828c) {
            return;
        }
        if (!a(i10)) {
            a();
        }
        WeakReference<View> weakReference = this.f8827b;
        if (weakReference == null || (view = weakReference.get()) == null) {
            context = null;
            dA = 0.0d;
        } else {
            dA = n9.a(view);
            context = view.getContext();
        }
        b(dA, i10, context);
        this.f8828c = f10;
        this.d = System.currentTimeMillis();
    }
}
