package com.bumptech.glide.load.engine;

import android.os.SystemClock;
import android.util.Log;
import c7.o;
import com.bumptech.glide.load.DataSource;
import g7.n;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class i implements c, c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d<?> f5542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c.a f5543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5544c;
    public b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile n.a<?> f5546f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c7.c f5547g;

    public i(d<?> dVar, c.a aVar) {
        this.f5542a = dVar;
        this.f5543b = aVar;
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public final void a(a7.b bVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource) {
        this.f5543b.a(bVar, exc, dVar, this.f5546f.f11516c.d());
    }

    @Override // com.bumptech.glide.load.engine.c
    public final boolean b() {
        Object obj = this.f5545e;
        if (obj != null) {
            this.f5545e = null;
            int i10 = w7.f.f17566b;
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            try {
                a7.a<X> aVarD = this.f5542a.d(obj);
                c7.d dVar = new c7.d(aVarD, obj, this.f5542a.f5464i);
                a7.b bVar = this.f5546f.f11514a;
                d<?> dVar2 = this.f5542a;
                this.f5547g = new c7.c(bVar, dVar2.f5469n);
                ((e.c) dVar2.f5463h).a().d(this.f5547g, dVar);
                if (Log.isLoggable("SourceGenerator", 2)) {
                    Log.v("SourceGenerator", "Finished encoding source to cache, key: " + this.f5547g + ", data: " + obj + ", encoder: " + aVarD + ", duration: " + w7.f.a(jElapsedRealtimeNanos));
                }
                this.f5546f.f11516c.b();
                this.d = new b(Collections.singletonList(this.f5546f.f11514a), this.f5542a, this);
            } catch (Throwable th2) {
                this.f5546f.f11516c.b();
                throw th2;
            }
        }
        b bVar2 = this.d;
        if (bVar2 != null && bVar2.b()) {
            return true;
        }
        this.d = null;
        this.f5546f = null;
        boolean z10 = false;
        while (!z10) {
            if (!(this.f5544c < this.f5542a.b().size())) {
                break;
            }
            ArrayList arrayListB = this.f5542a.b();
            int i11 = this.f5544c;
            this.f5544c = i11 + 1;
            this.f5546f = (n.a) arrayListB.get(i11);
            if (this.f5546f != null) {
                if (!this.f5542a.f5471p.c(this.f5546f.f11516c.d())) {
                    if (this.f5542a.c(this.f5546f.f11516c.a()) != null) {
                    }
                }
                this.f5546f.f11516c.e(this.f5542a.f5470o, new o(this, this.f5546f));
                z10 = true;
            }
        }
        return z10;
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public final void c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.engine.c
    public final void cancel() {
        n.a<?> aVar = this.f5546f;
        if (aVar != null) {
            aVar.f11516c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.c.a
    public final void d(a7.b bVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, DataSource dataSource, a7.b bVar2) {
        this.f5543b.d(bVar, obj, dVar, this.f5546f.f11516c.d(), bVar);
    }
}
