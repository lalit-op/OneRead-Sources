package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import g7.n;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c, com.bumptech.glide.load.data.d.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<a7.b> f5449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d<?> f5450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c.a f5451c;
    public int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a7.b f5452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<n<File, ?>> f5453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5454g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile n.a<?> f5455h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public File f5456i;

    public b(List<a7.b> list, d<?> dVar, c.a aVar) {
        this.f5449a = list;
        this.f5450b = dVar;
        this.f5451c = aVar;
    }

    @Override // com.bumptech.glide.load.engine.c
    public final boolean b() {
        while (true) {
            List<n<File, ?>> list = this.f5453f;
            if (list != null) {
                if (this.f5454g < list.size()) {
                    this.f5455h = null;
                    boolean z10 = false;
                    while (!z10) {
                        if (!(this.f5454g < this.f5453f.size())) {
                            break;
                        }
                        List<n<File, ?>> list2 = this.f5453f;
                        int i10 = this.f5454g;
                        this.f5454g = i10 + 1;
                        n<File, ?> nVar = list2.get(i10);
                        File file = this.f5456i;
                        d<?> dVar = this.f5450b;
                        this.f5455h = nVar.b(file, dVar.f5460e, dVar.f5461f, dVar.f5464i);
                        if (this.f5455h != null) {
                            if (this.f5450b.c(this.f5455h.f11516c.a()) != null) {
                                this.f5455h.f11516c.e(this.f5450b.f5470o, this);
                                z10 = true;
                            }
                        }
                    }
                    return z10;
                }
            }
            int i11 = this.d + 1;
            this.d = i11;
            if (i11 >= this.f5449a.size()) {
                return false;
            }
            a7.b bVar = this.f5449a.get(this.d);
            d<?> dVar2 = this.f5450b;
            File fileC = ((e.c) dVar2.f5463h).a().c(new c7.c(bVar, dVar2.f5469n));
            this.f5456i = fileC;
            if (fileC != null) {
                this.f5452e = bVar;
                this.f5453f = this.f5450b.f5459c.f5351b.g(fileC);
                this.f5454g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void c(Exception exc) {
        this.f5451c.a(this.f5452e, exc, this.f5455h.f11516c, DataSource.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.c
    public final void cancel() {
        n.a<?> aVar = this.f5455h;
        if (aVar != null) {
            aVar.f11516c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void f(Object obj) {
        this.f5451c.d(this.f5452e, obj, this.f5455h.f11516c, DataSource.DATA_DISK_CACHE, this.f5452e);
    }
}
