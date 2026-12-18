package ya;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzbza;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19153b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f19152a = i10;
        this.f19153b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f19152a) {
            case 0:
                o oVar = (o) this.f19153b;
                oVar.getClass();
                s sVar = va.q.B.f17169m;
                Context context = oVar.f19192a;
                String str = oVar.d;
                String str2 = oVar.f19195e;
                String str3 = oVar.f19196f;
                boolean zH = sVar.h();
                boolean zF = sVar.f(context, str, str2);
                synchronized (sVar.f19214a) {
                    sVar.d = zF;
                    break;
                }
                if (!sVar.h()) {
                    sVar.b(context, str, str2);
                    return;
                }
                if (!zH && !TextUtils.isEmpty(str3)) {
                    sVar.c(context, str2, str3, str);
                }
                zzbza.zze("Device is linked for debug signals.");
                s.e("The device is successfully linked for troubleshooting.", context, false, true);
                return;
            default:
                ((b1) this.f19153b).zzg();
                return;
        }
    }
}
