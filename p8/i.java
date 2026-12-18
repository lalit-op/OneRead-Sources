package p8;

import alldocumentreader.office.viewer.filereader.viewer.pdf.g0;
import android.content.Context;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import j8.o;
import j8.r;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k8.d f15275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q8.d f15276c;
    public final l d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Executor f15277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r8.a f15278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s8.a f15279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s8.a f15280h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q8.c f15281i;

    public i(Context context, k8.d dVar, q8.d dVar2, l lVar, Executor executor, r8.a aVar, s8.a aVar2, s8.a aVar3, q8.c cVar) {
        this.f15274a = context;
        this.f15275b = dVar;
        this.f15276c = dVar2;
        this.d = lVar;
        this.f15277e = executor;
        this.f15278f = aVar;
        this.f15279g = aVar2;
        this.f15280h = aVar3;
        this.f15281i = cVar;
    }

    public final void a(final r rVar, int i10) {
        com.google.android.datatransport.runtime.backends.a aVarB;
        k8.j jVarA = this.f15275b.a(rVar.b());
        new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.OK, 0L);
        final long jMax = 0;
        while (true) {
            int i11 = 0;
            e eVar = new e(i11, this, rVar);
            r8.a aVar = this.f15278f;
            if (!((Boolean) aVar.a(eVar)).booleanValue()) {
                aVar.a(new r8.a.InterfaceC0188a() { // from class: p8.h
                    @Override // r8.a.InterfaceC0188a
                    public final Object c() {
                        i iVar = this.f15271a;
                        iVar.f15276c.A(iVar.f15279g.a() + jMax, rVar);
                        return null;
                    }
                });
                return;
            }
            int i12 = 1;
            Iterable iterable = (Iterable) aVar.a(new a5.g(i12, this, rVar));
            if (!iterable.iterator().hasNext()) {
                return;
            }
            if (jVarA == null) {
                n8.a.a(rVar, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                aVarB = new com.google.android.datatransport.runtime.backends.a(BackendResponse.Status.FATAL_ERROR, -1L);
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((q8.i) it.next()).a());
                }
                if (rVar.c() != null) {
                    q8.c cVar = this.f15281i;
                    Objects.requireNonNull(cVar);
                    m8.a aVar2 = (m8.a) aVar.a(new g0(cVar, 3));
                    j8.h.a aVar3 = new j8.h.a();
                    aVar3.f12949f = new HashMap();
                    aVar3.d = Long.valueOf(this.f15279g.a());
                    aVar3.f12948e = Long.valueOf(this.f15280h.a());
                    aVar3.d("GDT_CLIENT_METRICS");
                    g8.b bVar = new g8.b("proto");
                    aVar2.getClass();
                    je.e eVar2 = o.f12968a;
                    eVar2.getClass();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        eVar2.a(aVar2, byteArrayOutputStream);
                    } catch (IOException unused) {
                    }
                    aVar3.c(new j8.l(bVar, byteArrayOutputStream.toByteArray()));
                    arrayList.add(jVarA.a(aVar3.b()));
                }
                aVarB = jVarA.b(new k8.a(arrayList, rVar.c()));
            }
            if (aVarB.f5775a == BackendResponse.Status.TRANSIENT_ERROR) {
                aVar.a(new f(this, iterable, rVar, jMax));
                this.d.b(rVar, i10 + 1, true);
                return;
            }
            aVar.a(new a5.e(i12, this, iterable));
            BackendResponse.Status status = BackendResponse.Status.OK;
            BackendResponse.Status status2 = aVarB.f5775a;
            if (status2 == status) {
                jMax = Math.max(jMax, aVarB.f5776b);
                if ((rVar.c() != null ? 1 : 0) != 0) {
                    aVar.a(new s6.b(this, 2));
                }
            } else if (status2 == BackendResponse.Status.INVALID_PAYLOAD) {
                HashMap map = new HashMap();
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    String strG = ((q8.i) it2.next()).a().g();
                    map.put(strG, !map.containsKey(strG) ? 1 : Integer.valueOf(((Integer) map.get(strG)).intValue() + 1));
                }
                aVar.a(new g(i11, this, map));
            }
        }
    }
}
