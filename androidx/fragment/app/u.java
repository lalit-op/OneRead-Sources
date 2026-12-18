package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f3810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ t3.b f3811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3812c;
    public final /* synthetic */ v.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3813e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f3814f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Fragment f3815g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Fragment f3816h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f3817i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3818j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f3819k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Rect f3820l;

    public u(b0 b0Var, t3.b bVar, Object obj, v.a aVar, ArrayList arrayList, View view, Fragment fragment, Fragment fragment2, boolean z10, ArrayList arrayList2, Object obj2, Rect rect) {
        this.f3810a = b0Var;
        this.f3811b = bVar;
        this.f3812c = obj;
        this.d = aVar;
        this.f3813e = arrayList;
        this.f3814f = view;
        this.f3815g = fragment;
        this.f3816h = fragment2;
        this.f3817i = z10;
        this.f3818j = arrayList2;
        this.f3819k = obj2;
        this.f3820l = rect;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0 b0Var = this.f3810a;
        t3.b bVar = this.f3811b;
        Object obj = this.f3812c;
        v.a aVar = this.d;
        t3.b<String, View> bVarC = v.c(b0Var, bVar, obj, aVar);
        ArrayList<View> arrayList = this.f3813e;
        if (bVarC != null) {
            arrayList.addAll(bVarC.values());
            arrayList.add(this.f3814f);
        }
        boolean z10 = this.f3817i;
        (z10 ? this.f3816h : this.f3815g).getClass();
        if (obj != null) {
            b0Var.s(obj, this.f3818j, arrayList);
            View viewG = v.g(bVarC, aVar, this.f3819k, z10);
            if (viewG != null) {
                b0.i(viewG, this.f3820l);
            }
        }
    }
}
