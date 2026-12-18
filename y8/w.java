package y8;

import com.google.android.exoplayer2.j0;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public interface w {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19030a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f19031b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f19032c;
        public final int d;

        public a(int i10, byte[] bArr, int i11, int i12) {
            this.f19030a = i10;
            this.f19031b = bArr;
            this.f19032c = i11;
            this.d = i12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f19030a == aVar.f19030a && this.f19032c == aVar.f19032c && this.d == aVar.d && Arrays.equals(this.f19031b, aVar.f19031b);
        }

        public final int hashCode() {
            return ((((Arrays.hashCode(this.f19031b) + (this.f19030a * 31)) * 31) + this.f19032c) * 31) + this.d;
        }
    }

    int a(ja.f fVar, int i10, boolean z10);

    void b(int i10, ka.q qVar);

    void c(long j10, int i10, int i11, int i12, a aVar);

    void d(j0 j0Var);

    void e(ka.q qVar, int i10);
}
