package y8;

/* JADX INFO: loaded from: classes.dex */
public interface u {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v f19023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final v f19024b;

        public a() {
            throw null;
        }

        public a(v vVar, v vVar2) {
            this.f19023a = vVar;
            this.f19024b = vVar2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f19023a.equals(aVar.f19023a) && this.f19024b.equals(aVar.f19024b);
        }

        public final int hashCode() {
            return this.f19024b.hashCode() + (this.f19023a.hashCode() * 31);
        }

        public final String toString() {
            String string;
            v vVar = this.f19023a;
            String strValueOf = String.valueOf(vVar);
            v vVar2 = this.f19024b;
            if (vVar.equals(vVar2)) {
                string = "";
            } else {
                String strValueOf2 = String.valueOf(vVar2);
                StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 2);
                sb2.append(", ");
                sb2.append(strValueOf2);
                string = sb2.toString();
            }
            StringBuilder sb3 = new StringBuilder(a.j.f(string, strValueOf.length() + 2));
            sb3.append("[");
            sb3.append(strValueOf);
            sb3.append(string);
            sb3.append("]");
            return sb3.toString();
        }
    }

    public static class b implements u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f19025a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final a f19026b;

        public b(long j10) {
            this(j10, 0L);
        }

        public b(long j10, long j11) {
            this.f19025a = j10;
            v vVar = j11 == 0 ? v.f19027c : new v(0L, j11);
            this.f19026b = new a(vVar, vVar);
        }

        @Override // y8.u
        public final boolean c() {
            return false;
        }

        @Override // y8.u
        public final a h(long j10) {
            return this.f19026b;
        }

        @Override // y8.u
        public final long i() {
            return this.f19025a;
        }
    }

    boolean c();

    a h(long j10);

    long i();
}
