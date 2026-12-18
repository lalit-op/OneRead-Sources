package s6;

import c2.e;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements qg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f16018a;

    public c(r6.c cVar) {
        this.f16018a = cVar;
    }

    @Override // qg.b
    public final void a(e eVar) {
        d dVar = this.f16018a;
        dVar.f16014e = false;
        String string = eVar.toString();
        if (string == null) {
            string = "";
        }
        fd.b.t("H3Nn", "oQeALch0");
        a0.a.v(dVar.b() + fd.b.t("V2wXYQYgAGFZbC9kciA=", "7xwxbfPA") + string);
        dVar.f16019g = null;
        Iterator<u6.a> it = dVar.d.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    @Override // qg.a
    public final void b(og.d dVar) {
        fd.b.t("BWQEbgJv", "xn1y8iOA");
        d dVar2 = this.f16018a;
        dVar2.f16014e = false;
        a0.a.v(dVar2.b().concat(fd.b.t("RGwiYQBlKSE=", "XMD4lkfs")));
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j10 = rb.a.f15849z;
        if (jCurrentTimeMillis <= j10) {
            jCurrentTimeMillis = 1 + j10;
        }
        rb.a.f15849z = jCurrentTimeMillis;
        dVar2.f16013c = jCurrentTimeMillis;
        Iterator<u6.a> it = dVar2.d.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    @Override // qg.b
    public final void c(og.d dVar) {
        fd.b.t("ImR9bgNv", "DDC4eR3q");
        d dVar2 = this.f16018a;
        a0.a.v(dVar2.b().concat(fd.b.t("amE+IAhsIWNbIQ==", "WtJZkHc1")));
        Iterator<u6.a> it = dVar2.d.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    @Override // qg.a
    public final void onAdClosed() {
        StringBuilder sb2 = new StringBuilder();
        d dVar = this.f16018a;
        sb2.append(dVar.b());
        sb2.append(fd.b.t("UmEKIAZsNXM1IQ==", "x9Tabjcr"));
        sb2.append("");
        a0.a.v(sb2.toString());
        Iterator<u6.a> it = dVar.d.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }
}
