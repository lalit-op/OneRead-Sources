package com.google.android.gms.common.internal;

/* JADX INFO: loaded from: classes.dex */
public abstract class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f7341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f7342b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f7343c;

    public r0(b bVar, Boolean bool) {
        this.f7343c = bVar;
        this.f7341a = bool;
    }

    public abstract void a();

    public abstract void b();

    public final void c() {
        synchronized (this) {
            this.f7341a = null;
        }
    }

    public final void d() {
        c();
        synchronized (this.f7343c.zzt) {
            this.f7343c.zzt.remove(this);
        }
    }
}
