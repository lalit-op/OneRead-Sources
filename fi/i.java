package fi;

import ei.j;
import ei.k;
import java.util.ArrayList;
import java.util.List;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.progress.ProgressMonitor;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends d<a> {
    public final k d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n6.c f11387e;

    public static class a extends i6.k {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<String> f11388c;

        public a(List<String> list, ae.b bVar) {
            super(bVar, 4);
            this.f11388c = list;
        }
    }

    public i(k kVar, n6.c cVar, g.a aVar) {
        super(aVar);
        this.d = kVar;
        this.f11387e = cVar;
    }

    @Override // fi.g
    public final long a(i6.k kVar) {
        return this.d.f10828h.length();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0172 */
    @Override // fi.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(java.lang.Object r23, net.lingala.zip4j.progress.ProgressMonitor r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fi.i.c(java.lang.Object, net.lingala.zip4j.progress.ProgressMonitor):void");
    }

    @Override // fi.g
    public final ProgressMonitor.Task d() {
        return ProgressMonitor.Task.REMOVE_ENTRY;
    }

    public final void i(ArrayList arrayList, ei.f fVar, long j10) throws ZipException {
        k kVar;
        j jVar;
        if (j10 == Long.MIN_VALUE) {
            throw new ArithmeticException("long overflow");
        }
        long j11 = -j10;
        int iH = d.h(arrayList, fVar);
        if (iH == -1) {
            throw new ZipException("Could not locate modified file header in zipModel");
        }
        while (true) {
            iH++;
            int size = arrayList.size();
            kVar = this.d;
            if (iH >= size) {
                break;
            }
            ei.f fVar2 = (ei.f) arrayList.get(iH);
            fVar2.x += j11;
            if (kVar.f10829i && (jVar = fVar2.f10792p) != null) {
                long j12 = jVar.f10820e;
                if (j12 != -1) {
                    jVar.f10820e = j12 + j11;
                }
            }
        }
        ei.d dVar = kVar.f10824c;
        dVar.f10799g -= j10;
        dVar.f10798f--;
        int i10 = dVar.f10797e;
        if (i10 > 0) {
            dVar.f10797e = i10 - 1;
        }
        if (kVar.f10829i) {
            ei.i iVar = kVar.f10825e;
            iVar.f10818k -= j10;
            iVar.f10815h = iVar.f10816i - 1;
            kVar.d.d -= j10;
        }
    }
}
