package th;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import lib.zj.pdfeditor.AsyncTask;
import lib.zj.pdfeditor.ZjPDFCore;

/* JADX INFO: loaded from: classes2.dex */
public class b<Params, Result> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f16351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c<Params, Result> f16352b;

    public class a extends AsyncTask<Params, Void, Result> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ c f16353i;

        public a(c cVar) {
            this.f16353i = cVar;
        }

        @Override // lib.zj.pdfeditor.AsyncTask
        public final Result b(Params... paramsArr) {
            lib.zj.pdfeditor.a aVar = (lib.zj.pdfeditor.a) this.f16353i;
            return (Result) aVar.a(aVar.f14206a, paramsArr);
        }

        @Override // lib.zj.pdfeditor.AsyncTask
        public final void e(Result result) {
            b.this.b(result);
            lib.zj.pdfeditor.a aVar = (lib.zj.pdfeditor.a) this.f16353i;
            ZjPDFCore.b bVar = aVar.f14206a;
            if (bVar == null) {
                return;
            }
            ZjPDFCore.this.destroyCookie(bVar.f14204a);
            aVar.f14206a = null;
        }

        @Override // lib.zj.pdfeditor.AsyncTask
        public final void f(Result result) {
            b.this.c(result);
            lib.zj.pdfeditor.a aVar = (lib.zj.pdfeditor.a) this.f16353i;
            ZjPDFCore.b bVar = aVar.f14206a;
            if (bVar == null) {
                return;
            }
            ZjPDFCore.this.destroyCookie(bVar.f14204a);
            aVar.f14206a = null;
        }

        @Override // lib.zj.pdfeditor.AsyncTask
        public final void g() {
            b.this.d();
        }
    }

    public b(c<Params, Result> cVar) {
        if (cVar == null) {
            throw new IllegalArgumentException();
        }
        this.f16352b = cVar;
        this.f16351a = new a(cVar);
    }

    public final void a() {
        a aVar = this.f16351a;
        aVar.a();
        ZjPDFCore.b bVar = ((lib.zj.pdfeditor.a) this.f16352b).f14206a;
        if (bVar != null) {
            ZjPDFCore.this.abortCookie(bVar.f14204a);
        }
        try {
            aVar.f13983b.get();
        } catch (InterruptedException | CancellationException | ExecutionException unused) {
        }
    }

    public void b(Result result) {
    }

    public void c(Result result) {
        throw null;
    }

    public void d() {
    }
}
