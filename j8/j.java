package j8;

import com.google.android.datatransport.Priority;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class j extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f12955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Priority f12956c;

    public static final class a extends r.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f12957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public byte[] f12958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Priority f12959c;

        public final j a() {
            String strConcat = this.f12957a == null ? " backendName" : "";
            if (this.f12959c == null) {
                strConcat = strConcat.concat(" priority");
            }
            if (strConcat.isEmpty()) {
                return new j(this.f12957a, this.f12958b, this.f12959c);
            }
            throw new IllegalStateException("Missing required properties:".concat(strConcat));
        }

        public final a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f12957a = str;
            return this;
        }

        public final a c(Priority priority) {
            if (priority == null) {
                throw new NullPointerException("Null priority");
            }
            this.f12959c = priority;
            return this;
        }
    }

    public j(String str, byte[] bArr, Priority priority) {
        this.f12954a = str;
        this.f12955b = bArr;
        this.f12956c = priority;
    }

    @Override // j8.r
    public final String b() {
        return this.f12954a;
    }

    @Override // j8.r
    public final byte[] c() {
        return this.f12955b;
    }

    @Override // j8.r
    public final Priority d() {
        return this.f12956c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (this.f12954a.equals(rVar.b())) {
            if (Arrays.equals(this.f12955b, rVar instanceof j ? ((j) rVar).f12955b : rVar.c()) && this.f12956c.equals(rVar.d())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f12954a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f12955b)) * 1000003) ^ this.f12956c.hashCode();
    }
}
