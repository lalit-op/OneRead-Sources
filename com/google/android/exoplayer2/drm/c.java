package com.google.android.exoplayer2.drm;

import a5.o;
import android.os.Handler;
import java.util.concurrent.CopyOnWriteArrayList;
import ka.z;
import u9.n;

/* JADX INFO: loaded from: classes.dex */
public interface c {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f6062a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final n.b f6063b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CopyOnWriteArrayList<C0059a> f6064c;

        /* JADX INFO: renamed from: com.google.android.exoplayer2.drm.c$a$a, reason: collision with other inner class name */
        public static final class C0059a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final Handler f6065a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final c f6066b;

            public C0059a(Handler handler, c cVar) {
                this.f6065a = handler;
                this.f6066b = cVar;
            }
        }

        public a() {
            this(new CopyOnWriteArrayList(), 0, null);
        }

        public a(CopyOnWriteArrayList<C0059a> copyOnWriteArrayList, int i10, n.b bVar) {
            this.f6064c = copyOnWriteArrayList;
            this.f6062a = i10;
            this.f6063b = bVar;
        }

        public final void a() {
            for (C0059a c0059a : this.f6064c) {
                z.D(c0059a.f6065a, new a.b(4, this, c0059a.f6066b));
            }
        }

        public final void b() {
            for (C0059a c0059a : this.f6064c) {
                z.D(c0059a.f6065a, new androidx.appcompat.app.d.a(2, this, c0059a.f6066b));
            }
        }

        public final void c() {
            for (C0059a c0059a : this.f6064c) {
                z.D(c0059a.f6065a, new com.drojian.pdfedit.relation.ui.base.a(3, this, c0059a.f6066b));
            }
        }

        public final void d(final int i10) {
            for (C0059a c0059a : this.f6064c) {
                final c cVar = c0059a.f6066b;
                z.D(c0059a.f6065a, new Runnable() { // from class: x8.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.google.android.exoplayer2.drm.c.a aVar = this.f18732a;
                        int i11 = aVar.f6062a;
                        com.google.android.exoplayer2.drm.c cVar2 = cVar;
                        cVar2.u();
                        cVar2.I(i11, aVar.f6063b, i10);
                    }
                });
            }
        }

        public final void e(Exception exc) {
            for (C0059a c0059a : this.f6064c) {
                z.D(c0059a.f6065a, new o(1, this, c0059a.f6066b, exc));
            }
        }

        public final void f() {
            for (C0059a c0059a : this.f6064c) {
                z.D(c0059a.f6065a, new alldocumentreader.office.viewer.filereader.main.a(6, this, c0059a.f6066b));
            }
        }
    }

    void D(int i10, n.b bVar, Exception exc);

    void E(int i10, n.b bVar);

    void I(int i10, n.b bVar, int i11);

    @Deprecated
    void u();

    void w(int i10, n.b bVar);

    void x(int i10, n.b bVar);

    void z(int i10, n.b bVar);
}
