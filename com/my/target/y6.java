package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class y6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u6 f10050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Set<a7> f10051c;
    public x8 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Context f10052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f10054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10056i;

    public interface a {
        void a();
    }

    public y6(k4 k4Var, u6 u6Var, Context context) {
        this.f10056i = true;
        this.f10050b = u6Var;
        if (context != null) {
            this.f10052e = context.getApplicationContext();
        }
        if (k4Var == null) {
            return;
        }
        this.d = k4Var.getStatHolder();
        this.f10051c = k4Var.getStatHolder().c();
        this.f10053f = k4Var.getId();
        this.f10055h = k4Var.getDuration();
        this.f10056i = k4Var.isLogErrors();
    }

    public static y6 a(k4 k4Var, u6 u6Var, Context context) {
        return new y6(k4Var, u6Var, context);
    }

    public static y6 b() {
        return new y6(null, null, null);
    }

    public void a(float f10, float f11) {
        if (a()) {
            return;
        }
        if (!this.f10049a) {
            y8.a(this.d.b("playbackStarted"), this.f10052e);
            a aVar = this.f10054g;
            if (aVar != null) {
                aVar.a();
            }
            this.f10049a = true;
        }
        if (!this.f10051c.isEmpty()) {
            Iterator<a7> it = this.f10051c.iterator();
            while (it.hasNext()) {
                a7 next = it.next();
                if (k1.a(next.e(), f10) != 1) {
                    y8.a(next, this.f10052e);
                    it.remove();
                }
            }
        }
        u6 u6Var = this.f10050b;
        if (u6Var != null) {
            u6Var.b(f10, f11);
        }
        if (this.f10055h <= 0.0f || f11 <= 0.0f || TextUtils.isEmpty(this.f10053f) || !this.f10056i || Math.abs(f11 - this.f10055h) <= 1.5f) {
            return;
        }
        i4.a("Bad value").e("Media duration error: expected " + this.f10055h + ", but was " + f11).c(this.f10053f).b(this.f10052e);
        this.f10056i = false;
    }

    public void a(Context context) {
        this.f10052e = context;
    }

    public void a(k4 k4Var) {
        if (k4Var != null) {
            if (k4Var.getStatHolder() != this.d) {
                this.f10049a = false;
            }
            this.d = k4Var.getStatHolder();
            this.f10051c = k4Var.getStatHolder().c();
            this.f10056i = k4Var.isLogErrors();
        } else {
            this.d = null;
            this.f10051c = null;
        }
        this.f10053f = null;
        this.f10055h = 0.0f;
    }

    public void a(u6 u6Var) {
        this.f10050b = u6Var;
    }

    public void a(a aVar) {
        this.f10054g = aVar;
    }

    public void a(boolean z10) {
        if (a()) {
            return;
        }
        y8.a(this.d.b(z10 ? "fullscreenOn" : "fullscreenOff"), this.f10052e);
        u6 u6Var = this.f10050b;
        if (u6Var != null) {
            u6Var.a(z10);
        }
    }

    public final boolean a() {
        return this.f10052e == null || this.d == null || this.f10051c == null;
    }

    public void b(float f10, float f11) {
        x8 x8Var;
        String str;
        if (k1.a(f10, f11) == 0) {
            return;
        }
        if (!a()) {
            if (k1.a(0.0f, f10) == 0) {
                x8Var = this.d;
                str = "volumeOn";
            } else if (k1.a(0.0f, f11) == 0) {
                x8Var = this.d;
                str = "volumeOff";
            }
            y8.a(x8Var.b(str), this.f10052e);
        }
        u6 u6Var = this.f10050b;
        if (u6Var != null) {
            u6Var.a(f11);
        }
    }

    public void b(boolean z10) {
        if (a()) {
            return;
        }
        y8.a(this.d.b(z10 ? "volumeOn" : "volumeOff"), this.f10052e);
        u6 u6Var = this.f10050b;
        if (u6Var != null) {
            u6Var.a(z10 ? 1.0f : 0.0f);
        }
    }

    public void c() {
        if (a()) {
            return;
        }
        this.f10051c = this.d.c();
        this.f10049a = false;
    }

    public void d() {
        if (a()) {
            return;
        }
        y8.a(this.d.b("closedByUser"), this.f10052e);
    }

    public void e() {
        if (a()) {
            return;
        }
        y8.a(this.d.b("playbackPaused"), this.f10052e);
        u6 u6Var = this.f10050b;
        if (u6Var != null) {
            u6Var.a(0);
        }
    }

    public void f() {
        if (a()) {
            return;
        }
        y8.a(this.d.b("playbackError"), this.f10052e);
        u6 u6Var = this.f10050b;
        if (u6Var != null) {
            u6Var.a(3);
        }
    }

    public void g() {
        if (a()) {
            return;
        }
        y8.a(this.d.b("playbackTimeout"), this.f10052e);
    }

    public void h() {
        if (a()) {
            return;
        }
        y8.a(this.d.b("playbackResumed"), this.f10052e);
        u6 u6Var = this.f10050b;
        if (u6Var != null) {
            u6Var.a(1);
        }
    }

    public void i() {
        if (a()) {
            return;
        }
        y8.a(this.d.b("playbackStopped"), this.f10052e);
    }
}
