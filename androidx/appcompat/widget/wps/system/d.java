package androidx.appcompat.widget.wps.system;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public k f2829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public g f2830b;

    public d(k kVar, g gVar) {
        this.f2829a = kVar;
        this.f2830b = gVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        this.f2830b.h(24, Boolean.TRUE);
        while (!this.f2829a.isReaderFinish()) {
            try {
                this.f2829a.backReader();
            } catch (Exception e4) {
                e = e4;
                Log.d("exception", "BackReaderThread Exception: " + e);
                if (this.f2829a.isAborted()) {
                    return;
                }
                this.f2830b.c().c().a(true, e);
                this.f2830b.h(23, Boolean.TRUE);
                this.f2830b = null;
                this.f2829a = null;
                return;
            } catch (OutOfMemoryError e10) {
                e = e10;
                Log.d("exception", "BackReaderThread OutOfMemoryError: " + e);
                this.f2830b.c().c().a(true, e);
                this.f2830b.h(23, Boolean.TRUE);
                this.f2830b = null;
                this.f2829a = null;
                return;
            }
        }
        this.f2830b.h(23, Boolean.TRUE);
        this.f2830b = null;
        this.f2829a = null;
    }
}
