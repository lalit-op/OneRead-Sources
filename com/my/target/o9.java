package com.my.target;

import android.content.Context;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class o9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<w6> f9560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<g5> f9561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference<View> f9562c;
    public float d = -1.0f;

    public o9(ArrayList<w6> arrayList, ArrayList<g5> arrayList2) {
        this.f9561b = arrayList2;
        this.f9560a = arrayList;
    }

    public static o9 a(x8 x8Var) {
        return new o9(x8Var.b(), x8Var.a());
    }

    public void a() {
        WeakReference<View> weakReference = this.f9562c;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f9561b.clear();
        this.f9560a.clear();
        this.f9562c = null;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    public void a(double d, float f10, float f11, Context context) {
        if (this.f9560a.isEmpty() && this.f9561b.isEmpty()) {
            return;
        }
        if (context == null) {
            Iterator<g5> it = this.f9561b.iterator();
            while (it.hasNext()) {
                it.next().a(-1.0f);
            }
            return;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (this.f9560a.isEmpty()) {
                break;
            }
            int size = this.f9560a.size() - 1;
            if (k1.a(this.f9560a.get(size).e(), f10) == 1) {
                break;
            }
            w6 w6VarRemove = this.f9560a.remove(size);
            int i10 = w6VarRemove.d;
            boolean zF = w6VarRemove.f();
            boolean z10 = ((double) i10) <= d;
            if ((z10 && zF) || (!z10 && !zF)) {
                arrayList.add(w6VarRemove);
            }
        }
        float f12 = f11 - f10;
        Iterator<g5> it2 = this.f9561b.iterator();
        while (it2.hasNext()) {
            g5 next = it2.next();
            int i11 = next.d;
            float fD = next.d();
            boolean z11 = d < ((double) i11);
            boolean z12 = fD < 0.0f;
            if (k1.a(f12, next.f9172e) == -1 && (z11 || z12)) {
                if (!next.f9173f) {
                    arrayList.add(next);
                }
                it2.remove();
            } else if (z11) {
                next.a(-1.0f);
            } else if (z12) {
                next.a(f10);
            } else if (k1.a(f10 - fD, next.f9172e) != -1) {
                if (next.f9173f) {
                    arrayList.add(next);
                }
                it2.remove();
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        y8.a(arrayList, context);
    }

    public void a(float f10, float f11) {
        Context context;
        double dA;
        View view;
        if (k1.a(f10, f11) != -1 || Math.abs(f10 - this.d) >= 1.0f) {
            WeakReference<View> weakReference = this.f9562c;
            if (weakReference == null || (view = weakReference.get()) == null) {
                context = null;
                dA = 0.0d;
            } else {
                dA = n9.a(view);
                context = view.getContext();
            }
            a(dA, f10, f11, context);
            this.d = f10;
        }
    }

    public void a(View view) {
        WeakReference<View> weakReference;
        if (view != null || (weakReference = this.f9562c) == null) {
            this.f9562c = new WeakReference<>(view);
        } else {
            weakReference.clear();
        }
    }
}
