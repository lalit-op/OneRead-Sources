package xd;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f18801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final wd.g f18802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18803c;
    public final a d = new a(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f18804e = new a(true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicMarkableReference<String> f18805f = new AtomicMarkableReference<>(null, false);

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicMarkableReference<b> f18806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AtomicReference<Callable<Void>> f18807b = new AtomicReference<>(null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f18808c;

        public a(boolean z10) {
            this.f18808c = z10;
            this.f18806a = new AtomicMarkableReference<>(new b(z10 ? 8192 : 1024), false);
        }
    }

    public j(String str, be.d dVar, wd.g gVar) {
        this.f18803c = str;
        this.f18801a = new e(dVar);
        this.f18802b = gVar;
    }

    public final void a(String str, String str2) {
        a aVar = this.d;
        synchronized (aVar) {
            if (aVar.f18806a.getReference().c(str, str2)) {
                AtomicMarkableReference<b> atomicMarkableReference = aVar.f18806a;
                boolean z10 = true;
                atomicMarkableReference.set(atomicMarkableReference.getReference(), true);
                i iVar = new i(aVar, 0);
                AtomicReference<Callable<Void>> atomicReference = aVar.f18807b;
                while (!atomicReference.compareAndSet(null, iVar)) {
                    if (atomicReference.get() != null) {
                        z10 = false;
                        break;
                    }
                }
                if (z10) {
                    j.this.f18802b.a(iVar);
                }
            }
        }
    }
}
