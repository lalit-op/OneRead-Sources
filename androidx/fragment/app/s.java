package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f3798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b0 f3799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f3800c;
    public final /* synthetic */ Fragment d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f3803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3804h;

    public s(Object obj, b0 b0Var, View view, Fragment fragment, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, Object obj2) {
        this.f3798a = obj;
        this.f3799b = b0Var;
        this.f3800c = view;
        this.d = fragment;
        this.f3801e = arrayList;
        this.f3802f = arrayList2;
        this.f3803g = arrayList3;
        this.f3804h = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0 b0Var = this.f3799b;
        View view = this.f3800c;
        Object obj = this.f3798a;
        if (obj != null) {
            b0Var.l(view, obj);
            this.f3802f.addAll(v.f(b0Var, obj, this.d, this.f3801e, view));
        }
        ArrayList<View> arrayList = this.f3803g;
        if (arrayList != null) {
            Object obj2 = this.f3804h;
            if (obj2 != null) {
                ArrayList<View> arrayList2 = new ArrayList<>();
                arrayList2.add(view);
                b0Var.m(obj2, arrayList, arrayList2);
            }
            arrayList.clear();
            arrayList.add(view);
        }
    }
}
