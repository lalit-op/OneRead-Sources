package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class e8 implements i8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h8 f9041a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference<Context> f9042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final n9 f9043c;
    public final n9.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WeakReference<i8> f9044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f9045f;

    public class a extends n9.a {
        public a() {
        }

        @Override // com.my.target.n9.a
        public void a() {
            c9.a("ShoppableAdPresenter: shoppable ad is shown, id=" + e8.this.f9041a.getId());
            b bVar = e8.this.f9045f;
            if (bVar != null) {
                bVar.c();
            }
        }

        @Override // com.my.target.n9.a
        public void a(boolean z10) {
            c9.a("ShoppableAdPresenter: shoppable ad has changed visibility to ".concat(z10 ? "visible" : "gone"));
        }
    }

    public interface b {
        void a(String str);

        void b(String str);

        void c();
    }

    @SuppressLint({"SetJavaScriptEnabled", "ClickableViewAccessibility"})
    public e8(h8 h8Var, Context context) {
        a aVar = new a();
        this.d = aVar;
        c9.a("ShoppableAdPresenter: create presenter");
        this.f9041a = h8Var;
        this.f9042b = new WeakReference<>(context);
        n9 n9VarA = n9.a(h8Var.getViewability(), h8Var.getStatHolder());
        this.f9043c = n9VarA;
        n9VarA.a(aVar);
    }

    public void a() {
        i8 i8Var;
        c9.a("ShoppableAdPresenter: destroy presenter");
        this.f9043c.a((n9.a) null);
        this.f9043c.h();
        WeakReference<i8> weakReference = this.f9044e;
        if (weakReference != null && (i8Var = weakReference.get()) != null) {
            i8Var.setListener(null);
        }
        this.f9044e = null;
    }

    @Override // com.my.target.i8.a
    public void a(int i10, String str, String str2) {
        b bVar = this.f9045f;
        if (bVar == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("WebView error - ");
        sb2.append(i10);
        if (!TextUtils.isEmpty(str)) {
            sb2.append(", ");
            sb2.append(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            sb2.append(", ");
            sb2.append(str2);
        }
        bVar.a(sb2.toString());
    }

    public void a(b bVar) {
        this.f9045f = bVar;
    }

    @Override // com.my.target.i8.a
    public void a(String str) {
        c9.a("ShoppableAdPresenter: on shoppable view click, url - " + str);
        b bVar = this.f9045f;
        if (bVar != null) {
            bVar.b(str);
        }
    }

    public long b() {
        i8 i8Var;
        WeakReference<i8> weakReference = this.f9044e;
        if (weakReference == null || (i8Var = weakReference.get()) == null) {
            return 0L;
        }
        return i8Var.getAndResetInteractionEnd();
    }

    public View c() {
        i8 i8Var;
        WeakReference<i8> weakReference = this.f9044e;
        if (weakReference != null && (i8Var = weakReference.get()) != null) {
            return i8Var;
        }
        Context context = this.f9042b.get();
        if (context == null) {
            c9.a("ShoppableAdPresenter: context is null");
            return null;
        }
        i8 i8Var2 = new i8(context);
        i8Var2.setListener(this);
        this.f9043c.b(i8Var2);
        i8Var2.a(null, this.f9041a.getSource(), "text/html", "utf-8", null);
        this.f9044e = new WeakReference<>(i8Var2);
        return i8Var2;
    }
}
