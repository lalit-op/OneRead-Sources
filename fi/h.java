package fi;

import ci.m;
import ei.j;
import i6.k;
import java.io.IOException;
import java.util.List;
import net.lingala.zip4j.progress.ProgressMonitor;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends b<a> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final char[] f11384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ci.h f11385g;

    public static class a extends k {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f11386c;

        public a(String str, ae.b bVar) {
            super(bVar, 4);
            this.f11386c = str;
        }
    }

    public h(ei.k kVar, char[] cArr, fd.b bVar, g.a aVar) {
        super(kVar, bVar, aVar);
        this.f11384f = cArr;
    }

    @Override // fi.g
    public final long a(k kVar) {
        long j10 = 0;
        for (ei.f fVar : (List) this.d.f10823b.f16148b) {
            j jVar = fVar.f10792p;
            if (jVar != null) {
                long j11 = jVar.d;
                if (j11 > 0) {
                    j10 += j11;
                }
            }
            j10 += fVar.f10785i;
        }
        return j10;
    }

    @Override // fi.g
    public final void c(Object obj, ProgressMonitor progressMonitor) throws IOException {
        a aVar = (a) obj;
        try {
            ci.k kVarG = g((ae.b) aVar.f12388b);
            try {
                for (ei.f fVar : (List) this.d.f10823b.f16148b) {
                    if (fVar.f10788l.startsWith("__MACOSX")) {
                        progressMonitor.a(fVar.f10785i);
                    } else {
                        ci.h hVar = this.f11385g;
                        if (hVar.f5164c) {
                            int i10 = hVar.d;
                            int i11 = fVar.f10805v;
                            if (i10 != i11) {
                                hVar.b(i11);
                                hVar.d = fVar.f10805v;
                            }
                        }
                        hVar.f5162a.seek(fVar.x);
                        f(kVarG, fVar, aVar.f11386c, progressMonitor, new byte[((ae.b) aVar.f12388b).f270b]);
                        e();
                    }
                }
                kVarG.close();
                ci.h hVar2 = this.f11385g;
                if (hVar2 != null) {
                    hVar2.close();
                }
            } catch (Throwable th2) {
                try {
                    kVarG.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            ci.h hVar3 = this.f11385g;
            if (hVar3 != null) {
                hVar3.close();
            }
            throw th4;
        }
    }

    public final ci.k g(ae.b bVar) throws IOException {
        List list;
        ei.k kVar = this.d;
        this.f11385g = kVar.f10828h.getName().endsWith(".zip.001") ? new ci.f(kVar.f10828h, kVar.f10824c.f10796c) : new m(kVar.f10828h, kVar.f10826f, kVar.f10824c.f10796c);
        t1.b bVar2 = kVar.f10823b;
        ei.f fVar = (bVar2 == null || (list = (List) bVar2.f16148b) == null || list.size() == 0) ? null : (ei.f) ((List) kVar.f10823b.f16148b).get(0);
        if (fVar != null) {
            ci.h hVar = this.f11385g;
            if (hVar.f5164c) {
                int i10 = hVar.d;
                int i11 = fVar.f10805v;
                if (i10 != i11) {
                    hVar.b(i11);
                    hVar.d = fVar.f10805v;
                }
            }
            hVar.f5162a.seek(fVar.x);
        }
        return new ci.k(this.f11385g, this.f11384f, bVar);
    }
}
