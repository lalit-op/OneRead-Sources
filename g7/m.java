package g7;

import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class m<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f11510a = new l();

    public static final class a<A> {
        public static final ArrayDeque d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f11512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public A f11513c;

        static {
            char[] cArr = w7.j.f17576a;
            d = new ArrayDeque(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static a a(Object obj) {
            a aVar;
            ArrayDeque arrayDeque = d;
            synchronized (arrayDeque) {
                aVar = (a) arrayDeque.poll();
            }
            if (aVar == null) {
                aVar = new a();
            }
            aVar.f11513c = obj;
            aVar.f11512b = 0;
            aVar.f11511a = 0;
            return aVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f11512b == aVar.f11512b && this.f11511a == aVar.f11511a && this.f11513c.equals(aVar.f11513c);
        }

        public final int hashCode() {
            return this.f11513c.hashCode() + (((this.f11511a * 31) + this.f11512b) * 31);
        }
    }
}
