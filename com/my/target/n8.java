package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.my.target.ads.MyTargetView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class n8 implements a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u6 f9503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final MyTargetView f9504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l8 f9505c;
    public final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u8.a f9506e = new c(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<a7> f9507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n9 f9508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.my.target.d f9509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final y4.a f9510i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public u8 f9511j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a2.a f9512k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f9513l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public y4 f9514m;

    public class a extends n9.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.my.target.b f9515a;

        public a(com.my.target.b bVar) {
            this.f9515a = bVar;
        }

        @Override // com.my.target.n9.a
        public void a() {
            c9.a("StandardAdEngine: Ad shown, banner Id = " + this.f9515a.getId());
            if (n8.this.f9514m != null) {
                n8.this.f9514m.b();
                n8.this.f9514m.b(n8.this.d);
            }
            if (n8.this.f9512k != null) {
                n8.this.f9512k.c();
            }
        }
    }

    public class b implements com.my.target.d.a {
        public b() {
        }

        @Override // com.my.target.d.a
        public void a(Context context) {
            n8.this.g();
        }
    }

    public static class c implements u8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n8 f9518a;

        public c(n8 n8Var) {
            this.f9518a = n8Var;
        }

        @Override // com.my.target.u8.a
        public void a(WebView webView) {
            this.f9518a.a(webView);
        }

        @Override // com.my.target.u8.a
        public void a(com.my.target.b bVar) {
            this.f9518a.a(bVar);
        }

        @Override // com.my.target.u8.a
        public void a(com.my.target.b bVar, String str) {
            this.f9518a.a(bVar, str);
        }

        @Override // com.my.target.u8.a
        public void a(i4 i4Var) {
            this.f9518a.a(i4Var);
        }
    }

    public static class d implements v8.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n8 f9519a;

        public d(n8 n8Var) {
            this.f9519a = n8Var;
        }

        @Override // com.my.target.v8.a
        public void onLoad() {
            this.f9519a.k();
        }

        @Override // com.my.target.v8.a
        public void onNoAd(String str) {
            this.f9519a.a(str);
        }
    }

    public static class e implements d5.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final n8 f9520a;

        public e(n8 n8Var) {
            this.f9520a = n8Var;
        }

        @Override // com.my.target.d5.c
        public void a() {
            this.f9520a.h();
        }

        @Override // com.my.target.d5.c
        public void a(float f10, float f11, l8 l8Var, Context context) {
            this.f9520a.a(f10, f11, context);
        }

        @Override // com.my.target.d5.c
        public void a(String str, l8 l8Var, Context context) {
            this.f9520a.a(str, l8Var, context);
        }

        @Override // com.my.target.d5.c
        public void b() {
            this.f9520a.j();
        }

        @Override // com.my.target.d5.c
        public void onLoad() {
            this.f9520a.k();
        }

        @Override // com.my.target.d5.c
        public void onNoAd(String str) {
            this.f9520a.a(str);
        }
    }

    public n8(MyTargetView myTargetView, l8 l8Var, y4.a aVar) {
        this.f9504b = myTargetView;
        this.f9505c = l8Var;
        this.d = myTargetView.getContext();
        this.f9510i = aVar;
        ArrayList<a7> arrayList = new ArrayList<>();
        this.f9507f = arrayList;
        arrayList.addAll(l8Var.getStatHolder().c());
        this.f9508g = n9.a(l8Var.getViewability(), l8Var.getStatHolder());
        this.f9509h = com.my.target.d.a(l8Var.getAdChoices());
        this.f9503a = u6.a(l8Var, 1, null, myTargetView.getContext());
    }

    public static n8 a(MyTargetView myTargetView, l8 l8Var, y4.a aVar) {
        return new n8(myTargetView, l8Var, aVar);
    }

    @Override // com.my.target.a2
    public void a() {
        u8 u8Var = this.f9511j;
        if (u8Var != null) {
            u8Var.a();
        }
        this.f9513l = true;
        this.f9508g.b(this.f9504b);
    }

    public void a(float f10, float f11, Context context) {
        if (this.f9507f.isEmpty()) {
            return;
        }
        float f12 = f11 - f10;
        ArrayList arrayList = new ArrayList();
        Iterator<a7> it = this.f9507f.iterator();
        while (it.hasNext()) {
            a7 next = it.next();
            float fE = next.e();
            if (fE < 0.0f && next.d() >= 0.0f) {
                fE = (f11 / 100.0f) * next.d();
            }
            if (fE >= 0.0f && fE <= f12) {
                arrayList.add(next);
                it.remove();
            }
        }
        y8.a(arrayList, context);
    }

    public void a(WebView webView) {
        u8 u8Var;
        if (this.f9503a == null || (u8Var = this.f9511j) == null) {
            return;
        }
        this.f9503a.a(webView, new u6.c(u8Var.getView().getAdChoicesView(), 3));
        this.f9503a.c();
    }

    public final void a(a1 a1Var) {
        if (this.f9511j != null) {
            MyTargetView.AdSize size = this.f9504b.getSize();
            this.f9511j.getView().a(size.getWidthPixels(), size.getHeightPixels());
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        a1Var.setLayoutParams(layoutParams);
        this.f9504b.removeAllViews();
        this.f9504b.addView(a1Var);
        if (this.f9505c.getAdChoices() == null) {
            return;
        }
        this.f9509h.a(a1Var.getAdChoicesView(), new b());
    }

    @Override // com.my.target.a2
    public void a(a2.a aVar) {
        this.f9512k = aVar;
    }

    @Override // com.my.target.a2
    public void a(MyTargetView.AdSize adSize) {
        u8 u8Var = this.f9511j;
        if (u8Var == null) {
            return;
        }
        u8Var.getView().a(adSize.getWidthPixels(), adSize.getHeightPixels());
    }

    public void a(com.my.target.b bVar) {
        this.f9508g.h();
        this.f9508g.a(new a(bVar));
        if (this.f9513l) {
            this.f9508g.b(this.f9504b);
        }
        y8.a(bVar.getStatHolder().b("playbackStarted"), this.f9504b.getContext());
    }

    public void a(com.my.target.b bVar, String str) {
        a2.a aVar = this.f9512k;
        if (aVar != null) {
            aVar.onClick();
        }
        u0 u0VarA = u0.a();
        if (TextUtils.isEmpty(str)) {
            u0VarA.a(bVar, this.f9504b.getContext());
        } else {
            u0VarA.a(bVar, str, this.f9504b.getContext());
        }
    }

    public void a(i4 i4Var) {
        a2.a aVar = this.f9512k;
        if (aVar == null) {
            return;
        }
        aVar.a(i4Var);
    }

    public void a(String str) {
        a2.a aVar = this.f9512k;
        if (aVar != null) {
            aVar.onNoAd(str);
        }
    }

    public void a(String str, l8 l8Var, Context context) {
        y8.a(l8Var.getStatHolder().b(str), context);
    }

    @Override // com.my.target.a2
    public void b() {
        u8 u8Var = this.f9511j;
        if (u8Var != null) {
            u8Var.b();
        }
        this.f9513l = false;
        this.f9508g.h();
    }

    @Override // com.my.target.a2
    public String c() {
        return "myTarget";
    }

    @Override // com.my.target.a2
    public float d() {
        return 0.0f;
    }

    @Override // com.my.target.a2
    public void destroy() {
        this.f9508g.h();
        this.f9509h.a();
        u6 u6Var = this.f9503a;
        if (u6Var != null) {
            u6Var.a();
        }
        u8 u8Var = this.f9511j;
        if (u8Var != null) {
            u8Var.a(this.f9503a != null ? 7000 : 0);
            this.f9511j = null;
        }
    }

    @Override // com.my.target.a2
    public void e() {
        u8 u8Var = this.f9511j;
        if (u8Var != null) {
            u8Var.a(this.f9503a == null);
        }
    }

    @Override // com.my.target.a2
    public void f() {
        this.f9513l = true;
        u8 u8Var = this.f9511j;
        if (u8Var != null) {
            u8Var.f();
        }
    }

    public void g() {
        y8.a(this.f9505c.getStatHolder().b("closedByUser"), this.d);
        a2.a aVar = this.f9512k;
        if (aVar == null) {
            return;
        }
        aVar.d();
    }

    public void h() {
        a2.a aVar = this.f9512k;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // com.my.target.a2
    public void i() {
        this.f9514m = this.f9510i.b();
        if ("mraid".equals(this.f9505c.getType())) {
            l();
        } else {
            m();
        }
    }

    public void j() {
        a2.a aVar = this.f9512k;
        if (aVar != null) {
            aVar.b();
        }
    }

    public void k() {
        a2.a aVar = this.f9512k;
        if (aVar != null) {
            aVar.onLoad();
        }
    }

    public final void l() {
        d5 d5VarA;
        u8 u8Var = this.f9511j;
        if (u8Var instanceof d5) {
            d5VarA = (d5) u8Var;
        } else {
            if (u8Var != null) {
                u8Var.a((u8.a) null);
                this.f9511j.a(this.f9503a != null ? 7000 : 0);
            }
            d5VarA = d5.a(this.f9504b);
            d5VarA.a(this.f9506e);
            this.f9511j = d5VarA;
            a(d5VarA.getView());
        }
        d5VarA.a(new e(this));
        d5VarA.a(this.f9505c);
    }

    public final void m() {
        v8 v8VarA;
        u8 u8Var = this.f9511j;
        if (u8Var instanceof s9) {
            v8VarA = (v8) u8Var;
        } else {
            if (u8Var != null) {
                u8Var.a((u8.a) null);
                this.f9511j.a(this.f9503a != null ? 7000 : 0);
            }
            v8VarA = s9.a(this.d);
            v8VarA.a(this.f9506e);
            this.f9511j = v8VarA;
            a(v8VarA.getView());
        }
        v8VarA.a(new d(this));
        v8VarA.a(this.f9505c);
    }
}
