package g7;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class l extends w7.g<m.a<Object>, Object> {
    public l() {
        super(500L);
    }

    @Override // w7.g
    public final void c(m.a<Object> aVar, Object obj) {
        m.a<Object> aVar2 = aVar;
        aVar2.getClass();
        ArrayDeque arrayDeque = m.a.d;
        synchronized (arrayDeque) {
            arrayDeque.offer(aVar2);
        }
    }
}
