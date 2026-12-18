package com.bumptech.glide.load.engine;

import androidx.appcompat.widget.r;
import c7.m;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import g7.n;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class h implements c, com.bumptech.glide.load.data.d.a<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c.a f5533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d<?> f5534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f5535c;
    public int d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a7.b f5536e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<n<File, ?>> f5537f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5538g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile n.a<?> f5539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public File f5540i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public m f5541j;

    public h(d<?> dVar, c.a aVar) {
        this.f5534b = dVar;
        this.f5533a = aVar;
    }

    @Override // com.bumptech.glide.load.engine.c
    public final boolean b() {
        List list;
        ArrayList arrayListA = this.f5534b.a();
        if (arrayListA.isEmpty()) {
            return false;
        }
        d<?> dVar = this.f5534b;
        Registry registry = dVar.f5459c.f5351b;
        Class<?> cls = dVar.d.getClass();
        Class<?> cls2 = dVar.f5462g;
        Class<?> cls3 = dVar.f5466k;
        r rVar = registry.f5337h;
        w7.i iVar = (w7.i) ((AtomicReference) rVar.f2473a).getAndSet(null);
        if (iVar == null) {
            iVar = new w7.i(cls, cls2, cls3);
        } else {
            iVar.f17573a = cls;
            iVar.f17574b = cls2;
            iVar.f17575c = cls3;
        }
        synchronized (((t3.b) rVar.f2474b)) {
            list = (List) ((t3.b) rVar.f2474b).getOrDefault(iVar, null);
        }
        ((AtomicReference) rVar.f2473a).set(iVar);
        List list2 = list;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = registry.f5331a.a(cls).iterator();
            while (it.hasNext()) {
                for (Class cls4 : registry.f5333c.b((Class) it.next(), cls2)) {
                    if (!registry.f5335f.b(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                        arrayList.add(cls4);
                    }
                }
            }
            registry.f5337h.b(cls, cls2, cls3, Collections.unmodifiableList(arrayList));
            list2 = arrayList;
        }
        if (list2.isEmpty()) {
            if (File.class.equals(this.f5534b.f5466k)) {
                return false;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.f5534b.d.getClass() + " to " + this.f5534b.f5466k);
        }
        while (true) {
            List<n<File, ?>> list3 = this.f5537f;
            if (list3 != null) {
                if (this.f5538g < list3.size()) {
                    this.f5539h = null;
                    boolean z10 = false;
                    while (!z10) {
                        if (!(this.f5538g < this.f5537f.size())) {
                            break;
                        }
                        List<n<File, ?>> list4 = this.f5537f;
                        int i10 = this.f5538g;
                        this.f5538g = i10 + 1;
                        n<File, ?> nVar = list4.get(i10);
                        File file = this.f5540i;
                        d<?> dVar2 = this.f5534b;
                        this.f5539h = nVar.b(file, dVar2.f5460e, dVar2.f5461f, dVar2.f5464i);
                        if (this.f5539h != null) {
                            if (this.f5534b.c(this.f5539h.f11516c.a()) != null) {
                                this.f5539h.f11516c.e(this.f5534b.f5470o, this);
                                z10 = true;
                            }
                        }
                    }
                    return z10;
                }
            }
            int i11 = this.d + 1;
            this.d = i11;
            if (i11 >= list2.size()) {
                int i12 = this.f5535c + 1;
                this.f5535c = i12;
                if (i12 >= arrayListA.size()) {
                    return false;
                }
                this.d = 0;
            }
            a7.b bVar = (a7.b) arrayListA.get(this.f5535c);
            Class cls5 = (Class) list2.get(this.d);
            a7.h<Z> hVarE = this.f5534b.e(cls5);
            d<?> dVar3 = this.f5534b;
            this.f5541j = new m(dVar3.f5459c.f5350a, bVar, dVar3.f5469n, dVar3.f5460e, dVar3.f5461f, hVarE, cls5, dVar3.f5464i);
            File fileC = ((e.c) dVar3.f5463h).a().c(this.f5541j);
            this.f5540i = fileC;
            if (fileC != null) {
                this.f5536e = bVar;
                this.f5537f = this.f5534b.f5459c.f5351b.g(fileC);
                this.f5538g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void c(Exception exc) {
        this.f5533a.a(this.f5541j, exc, this.f5539h.f11516c, DataSource.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.c
    public final void cancel() {
        n.a<?> aVar = this.f5539h;
        if (aVar != null) {
            aVar.f11516c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void f(Object obj) {
        this.f5533a.d(this.f5536e, obj, this.f5539h.f11516c, DataSource.RESOURCE_DISK_CACHE, this.f5541j);
    }
}
