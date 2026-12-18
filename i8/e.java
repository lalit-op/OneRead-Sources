package i8;

import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f12421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f12422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ClientInfo f12423c;
    public final Integer d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f12424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List<h> f12425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final QosTier f12426g;

    public e() {
        throw null;
    }

    public e(long j10, long j11, ClientInfo clientInfo, Integer num, String str, List list, QosTier qosTier) {
        this.f12421a = j10;
        this.f12422b = j11;
        this.f12423c = clientInfo;
        this.d = num;
        this.f12424e = str;
        this.f12425f = list;
        this.f12426g = qosTier;
    }

    @Override // i8.i
    public final ClientInfo a() {
        return this.f12423c;
    }

    @Override // i8.i
    public final List<h> b() {
        return this.f12425f;
    }

    @Override // i8.i
    public final Integer c() {
        return this.d;
    }

    @Override // i8.i
    public final String d() {
        return this.f12424e;
    }

    @Override // i8.i
    public final QosTier e() {
        return this.f12426g;
    }

    public final boolean equals(Object obj) {
        ClientInfo clientInfo;
        Integer num;
        String str;
        List<h> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f12421a == iVar.f() && this.f12422b == iVar.g() && ((clientInfo = this.f12423c) != null ? clientInfo.equals(iVar.a()) : iVar.a() == null) && ((num = this.d) != null ? num.equals(iVar.c()) : iVar.c() == null) && ((str = this.f12424e) != null ? str.equals(iVar.d()) : iVar.d() == null) && ((list = this.f12425f) != null ? list.equals(iVar.b()) : iVar.b() == null)) {
            QosTier qosTier = this.f12426g;
            QosTier qosTierE = iVar.e();
            if (qosTier == null) {
                if (qosTierE == null) {
                    return true;
                }
            } else if (qosTier.equals(qosTierE)) {
                return true;
            }
        }
        return false;
    }

    @Override // i8.i
    public final long f() {
        return this.f12421a;
    }

    @Override // i8.i
    public final long g() {
        return this.f12422b;
    }

    public final int hashCode() {
        long j10 = this.f12421a;
        long j11 = this.f12422b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        ClientInfo clientInfo = this.f12423c;
        int iHashCode = (i10 ^ (clientInfo == null ? 0 : clientInfo.hashCode())) * 1000003;
        Integer num = this.d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f12424e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List<h> list = this.f12425f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        QosTier qosTier = this.f12426g;
        return iHashCode4 ^ (qosTier != null ? qosTier.hashCode() : 0);
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f12421a + ", requestUptimeMs=" + this.f12422b + ", clientInfo=" + this.f12423c + ", logSource=" + this.d + ", logSourceName=" + this.f12424e + ", logEvents=" + this.f12425f + ", qosTier=" + this.f12426g + "}";
    }
}
