package ei;

import java.util.Objects;
import net.lingala.zip4j.headers.HeaderSignature;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends b {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f10804u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f10805v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public byte[] f10806w;
    public long x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f10807y;

    public f() {
        this.f12388b = HeaderSignature.CENTRAL_DIRECTORY;
    }

    @Override // ei.b
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        f fVar = (f) obj;
        j jVar = this.f10792p;
        long j10 = jVar != null ? jVar.f10820e : this.x;
        j jVar2 = fVar.f10792p;
        return j10 == (jVar2 != null ? jVar2.f10820e : fVar.x);
    }

    public final int hashCode() {
        Object[] objArr = new Object[2];
        objArr[0] = this.f10788l;
        j jVar = this.f10792p;
        objArr[1] = Long.valueOf(jVar != null ? jVar.f10820e : this.x);
        return Objects.hash(objArr);
    }

    @Override // i6.k
    public final String toString() {
        return this.f10788l;
    }
}
