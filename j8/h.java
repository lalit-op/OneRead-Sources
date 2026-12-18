package j8;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class h extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f12941b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f12942c;
    public final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f12943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<String, String> f12944f;

    public static final class a extends m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f12945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f12946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public l f12947c;
        public Long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Long f12948e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Map<String, String> f12949f;

        public final h b() {
            String strH = this.f12945a == null ? " transportName" : "";
            if (this.f12947c == null) {
                strH = strH.concat(" encodedPayload");
            }
            if (this.d == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " eventMillis");
            }
            if (this.f12948e == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " uptimeMillis");
            }
            if (this.f12949f == null) {
                strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, " autoMetadata");
            }
            if (strH.isEmpty()) {
                return new h(this.f12945a, this.f12946b, this.f12947c, this.d.longValue(), this.f12948e.longValue(), this.f12949f);
            }
            throw new IllegalStateException("Missing required properties:".concat(strH));
        }

        public final a c(l lVar) {
            if (lVar == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f12947c = lVar;
            return this;
        }

        public final a d(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f12945a = str;
            return this;
        }
    }

    public h(String str, Integer num, l lVar, long j10, long j11, Map map) {
        this.f12940a = str;
        this.f12941b = num;
        this.f12942c = lVar;
        this.d = j10;
        this.f12943e = j11;
        this.f12944f = map;
    }

    @Override // j8.m
    public final Map<String, String> b() {
        return this.f12944f;
    }

    @Override // j8.m
    public final Integer c() {
        return this.f12941b;
    }

    @Override // j8.m
    public final l d() {
        return this.f12942c;
    }

    @Override // j8.m
    public final long e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f12940a.equals(mVar.g()) && ((num = this.f12941b) != null ? num.equals(mVar.c()) : mVar.c() == null) && this.f12942c.equals(mVar.d()) && this.d == mVar.e() && this.f12943e == mVar.h() && this.f12944f.equals(mVar.b());
    }

    @Override // j8.m
    public final String g() {
        return this.f12940a;
    }

    @Override // j8.m
    public final long h() {
        return this.f12943e;
    }

    public final int hashCode() {
        int iHashCode = (this.f12940a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f12941b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f12942c.hashCode()) * 1000003;
        long j10 = this.d;
        int i10 = (iHashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f12943e;
        return ((i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f12944f.hashCode();
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f12940a + ", code=" + this.f12941b + ", encodedPayload=" + this.f12942c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.f12943e + ", autoMetadata=" + this.f12944f + "}";
    }
}
