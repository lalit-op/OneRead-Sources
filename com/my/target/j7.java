package com.my.target;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class j7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q7 f9299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u6 f9300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f9301c;
    public final c8 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9302e = true;

    public j7(q7 q7Var, u6 u6Var, Context context) {
        this.f9299a = q7Var;
        this.f9300b = u6Var;
        this.f9301c = context;
        this.d = c8.a(context);
    }

    public static j7 a(q7 q7Var, u6 u6Var, Context context) {
        return new j7(q7Var, u6Var, context);
    }

    public f4 a(f7 f7Var, List<b3> list, f4.a aVar) {
        f4 f4VarA = c4.a(f7Var, list, aVar);
        ArrayList arrayList = new ArrayList();
        Iterator<b3> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next(), f4VarA));
        }
        f7Var.setAdapter(new j0(arrayList, this));
        return f4VarA;
    }

    public l0 a() {
        return new m0(this.f9301c, this.f9299a, this.d);
    }

    public l7 a(l7.a aVar) {
        return new m7(this.d, this.f9301c, aVar);
    }

    public r7 a(j3 j3Var, View view, View view2, View view3, r7.a aVar) {
        if (j3Var.getInterstitialAdCards().isEmpty()) {
            return j3Var.getVideoBanner() != null ? new v7(view, view2, aVar, view3, this.d, this.f9301c) : new u7(view, view2, aVar, view3, this.d, this.f9301c);
        }
        return new t7(j3Var.getInterstitialAdCards().get(0).isImageOnly(), view, view2, aVar, view3, this.d, this.f9301c);
    }

    public u3 a(k4<VideoData> k4Var, u uVar, z3.a aVar) {
        return z3.a(k4Var, uVar, aVar, this, n4.a(this.f9302e, uVar.getContext()));
    }

    public x3 a(b3 b3Var, x3.a aVar) {
        return y3.a(b3Var, aVar);
    }

    public y6 a(k4<VideoData> k4Var) {
        return y6.a(k4Var, this.f9300b, this.f9301c);
    }

    public void a(boolean z10) {
        this.f9302e = z10;
    }

    public u b() {
        return new u(this.f9301c);
    }

    public f7 c() {
        return new f7(this.f9301c);
    }

    public Handler d() {
        return new Handler(Looper.getMainLooper());
    }

    public n7 e() {
        return new o7(this.f9301c);
    }
}
