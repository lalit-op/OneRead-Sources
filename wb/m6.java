package wb;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class m6 extends z6 {
    public final HashMap d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t3 f18182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t3 f18183f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t3 f18184g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t3 f18185h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final t3 f18186i;

    public m6(d7 d7Var) {
        super(d7Var);
        this.d = new HashMap();
        w3 w3Var = this.f18367a.f18130h;
        l4.e(w3Var);
        this.f18182e = new t3(w3Var, "last_delete_stale", 0L);
        w3 w3Var2 = this.f18367a.f18130h;
        l4.e(w3Var2);
        this.f18183f = new t3(w3Var2, "backoff", 0L);
        w3 w3Var3 = this.f18367a.f18130h;
        l4.e(w3Var3);
        this.f18184g = new t3(w3Var3, "last_upload", 0L);
        w3 w3Var4 = this.f18367a.f18130h;
        l4.e(w3Var4);
        this.f18185h = new t3(w3Var4, "last_upload_attempt", 0L);
        w3 w3Var5 = this.f18367a.f18130h;
        l4.e(w3Var5);
        this.f18186i = new t3(w3Var5, "midnight_offset", 0L);
    }

    @Override // wb.z6
    public final void f() {
    }

    @Deprecated
    public final Pair g(String str) {
        k6 k6Var;
        AdvertisingIdClient.Info advertisingIdInfo;
        b();
        l4 l4Var = this.f18367a;
        l4Var.f18136n.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = this.d;
        k6 k6Var2 = (k6) map.get(str);
        if (k6Var2 != null && jElapsedRealtime < k6Var2.f18107c) {
            return new Pair(k6Var2.f18105a, Boolean.valueOf(k6Var2.f18106b));
        }
        v2 v2Var = w2.f18378b;
        f fVar = l4Var.f18129g;
        long jH = fVar.h(str, v2Var) + jElapsedRealtime;
        try {
            long jH2 = fVar.h(str, w2.f18380c);
            Context context = l4Var.f18124a;
            if (jH2 > 0) {
                try {
                    advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
                } catch (PackageManager.NameNotFoundException unused) {
                    if (k6Var2 != null && jElapsedRealtime < k6Var2.f18107c + jH2) {
                        return new Pair(k6Var2.f18105a, Boolean.valueOf(k6Var2.f18106b));
                    }
                    advertisingIdInfo = null;
                }
            } else {
                advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(context);
            }
            if (advertisingIdInfo == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String id2 = advertisingIdInfo.getId();
            k6Var = id2 != null ? new k6(jH, id2, advertisingIdInfo.isLimitAdTrackingEnabled()) : new k6(jH, "", advertisingIdInfo.isLimitAdTrackingEnabled());
            map.put(str, k6Var);
            return new Pair(k6Var.f18105a, Boolean.valueOf(k6Var.f18106b));
        } catch (Exception e4) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18042m.b(e4, "Unable to get advertising id");
            k6Var = new k6(jH, "", false);
        }
    }

    @Deprecated
    public final String h(String str, boolean z10) {
        b();
        String str2 = z10 ? (String) g(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestK = k7.k();
        if (messageDigestK == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestK.digest(str2.getBytes())));
    }
}
