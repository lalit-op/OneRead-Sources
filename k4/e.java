package k4;

import android.util.Base64;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f13225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f13227c;
    public final List<List<byte[]>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f13228e;

    public e(String str, String str2, String str3, List<List<byte[]>> list) {
        this.f13225a = str;
        this.f13226b = str2;
        this.f13227c = str3;
        list.getClass();
        this.d = list;
        this.f13228e = str + "-" + str2 + "-" + str3;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("FontRequest {mProviderAuthority: " + this.f13225a + ", mProviderPackage: " + this.f13226b + ", mQuery: " + this.f13227c + ", mCertificates:");
        int i10 = 0;
        while (true) {
            List<List<byte[]>> list = this.d;
            if (i10 >= list.size()) {
                sb2.append("}mCertificatesArray: 0");
                return sb2.toString();
            }
            sb2.append(" [");
            List<byte[]> list2 = list.get(i10);
            for (int i11 = 0; i11 < list2.size(); i11++) {
                sb2.append(" \"");
                sb2.append(Base64.encodeToString(list2.get(i11), 0));
                sb2.append("\"");
            }
            sb2.append(" ]");
            i10++;
        }
    }
}
