package com.bumptech.glide.load.engine;

import a.m;
import c7.l;

/* JADX INFO: loaded from: classes.dex */
public final class g<Z> implements l<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5527a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5528b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l<Z> f5529c;
    public final a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a7.b f5530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f5531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5532g;

    public interface a {
        void a(a7.b bVar, g<?> gVar);
    }

    public g(l<Z> lVar, boolean z10, boolean z11, a7.b bVar, a aVar) {
        m.q(lVar);
        this.f5529c = lVar;
        this.f5527a = z10;
        this.f5528b = z11;
        this.f5530e = bVar;
        m.q(aVar);
        this.d = aVar;
    }

    public final synchronized void a() {
        if (this.f5532g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f5531f++;
    }

    @Override // c7.l
    public final synchronized void b() {
        if (this.f5531f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f5532g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f5532g = true;
        if (this.f5528b) {
            this.f5529c.b();
        }
    }

    @Override // c7.l
    public final Class<Z> c() {
        return this.f5529c.c();
    }

    public final void d() {
        boolean z10;
        synchronized (this) {
            int i10 = this.f5531f;
            if (i10 <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z10 = true;
            int i11 = i10 - 1;
            this.f5531f = i11;
            if (i11 != 0) {
                z10 = false;
            }
        }
        if (z10) {
            this.d.a(this.f5530e, this);
        }
    }

    @Override // c7.l
    public final Z get() {
        return this.f5529c.get();
    }

    @Override // c7.l
    public final int getSize() {
        return this.f5529c.getSize();
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f5527a + ", listener=" + this.d + ", key=" + this.f5530e + ", acquired=" + this.f5531f + ", isRecycled=" + this.f5532g + ", resource=" + this.f5529c + '}';
    }
}
