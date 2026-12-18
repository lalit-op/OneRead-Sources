package e7;

import android.annotation.SuppressLint;
import c7.l;

/* JADX INFO: loaded from: classes.dex */
public final class g extends w7.g<a7.b, l<?>> implements h {
    public h.a d;

    public g(long j10) {
        super(j10);
    }

    @Override // w7.g
    public final int b(l<?> lVar) {
        l<?> lVar2 = lVar;
        if (lVar2 == null) {
            return 1;
        }
        return lVar2.getSize();
    }

    @Override // w7.g
    public final void c(a7.b bVar, l<?> lVar) {
        l<?> lVar2 = lVar;
        h.a aVar = this.d;
        if (aVar == null || lVar2 == null) {
            return;
        }
        ((com.bumptech.glide.load.engine.e) aVar).f5478e.a(lVar2, true);
    }

    @SuppressLint({"InlinedApi"})
    public final void f(int i10) {
        long j10;
        if (i10 >= 40) {
            e(0L);
        } else if (i10 >= 20 || i10 == 15) {
            synchronized (this) {
                j10 = this.f17568b;
            }
            e(j10 / 2);
        }
    }
}
