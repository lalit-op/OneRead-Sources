package i8;

import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f12410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f12411c;
    public final byte[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f12412e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f12413f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final NetworkConnectionInfo f12414g;

    public static final class a extends h.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Long f12415a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Integer f12416b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Long f12417c;
        public byte[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f12418e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Long f12419f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public NetworkConnectionInfo f12420g;
    }

    public d(long j10, Integer num, long j11, byte[] bArr, String str, long j12, NetworkConnectionInfo networkConnectionInfo) {
        this.f12409a = j10;
        this.f12410b = num;
        this.f12411c = j11;
        this.d = bArr;
        this.f12412e = str;
        this.f12413f = j12;
        this.f12414g = networkConnectionInfo;
    }

    @Override // i8.h
    public final Integer a() {
        return this.f12410b;
    }

    @Override // i8.h
    public final long b() {
        return this.f12409a;
    }

    @Override // i8.h
    public final long c() {
        return this.f12411c;
    }

    @Override // i8.h
    public final NetworkConnectionInfo d() {
        return this.f12414g;
    }

    @Override // i8.h
    public final byte[] e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        Integer num;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f12409a == hVar.b() && ((num = this.f12410b) != null ? num.equals(hVar.a()) : hVar.a() == null) && this.f12411c == hVar.c()) {
            if (Arrays.equals(this.d, hVar instanceof d ? ((d) hVar).d : hVar.e()) && ((str = this.f12412e) != null ? str.equals(hVar.f()) : hVar.f() == null) && this.f12413f == hVar.g()) {
                NetworkConnectionInfo networkConnectionInfo = this.f12414g;
                NetworkConnectionInfo networkConnectionInfoD = hVar.d();
                if (networkConnectionInfo == null) {
                    if (networkConnectionInfoD == null) {
                        return true;
                    }
                } else if (networkConnectionInfo.equals(networkConnectionInfoD)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // i8.h
    public final String f() {
        return this.f12412e;
    }

    @Override // i8.h
    public final long g() {
        return this.f12413f;
    }

    public final int hashCode() {
        long j10 = this.f12409a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f12410b;
        int iHashCode = (i10 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        long j11 = this.f12411c;
        int iHashCode2 = (((iHashCode ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.d)) * 1000003;
        String str = this.f12412e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j12 = this.f12413f;
        int i11 = (iHashCode3 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        NetworkConnectionInfo networkConnectionInfo = this.f12414g;
        return i11 ^ (networkConnectionInfo != null ? networkConnectionInfo.hashCode() : 0);
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f12409a + ", eventCode=" + this.f12410b + ", eventUptimeMs=" + this.f12411c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.f12412e + ", timezoneOffsetSeconds=" + this.f12413f + ", networkConnectionInfo=" + this.f12414g + "}";
    }
}
