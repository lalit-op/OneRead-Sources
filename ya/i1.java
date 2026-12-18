package ya;

import android.annotation.TargetApi;
import android.os.Process;
import android.webkit.CookieManager;
import com.google.android.gms.internal.ads.zzbza;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(21)
public class i1 extends a {
    public i1() {
        super(0);
    }

    public final CookieManager h() {
        h1 h1Var = va.q.B.f17160c;
        int iMyUid = Process.myUid();
        if (iMyUid == 0 || iMyUid == 1000) {
            return null;
        }
        try {
            return CookieManager.getInstance();
        } catch (Throwable th2) {
            zzbza.zzh("Failed to obtain CookieManager.", th2);
            va.q.B.f17163g.zzu(th2, "ApiLevelUtil.getCookieManager");
            return null;
        }
    }
}
