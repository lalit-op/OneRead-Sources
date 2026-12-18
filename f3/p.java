package f3;

import android.text.TextUtils;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbzn;
import com.google.android.gms.internal.ads.zzfmb;
import com.google.android.gms.internal.ads.zzfmc;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class p implements zzfmc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f10931b;

    public p(int i10) {
        this.f10930a = i10;
        if (i10 != 5) {
            this.f10931b = new ArrayList();
        } else {
            this.f10931b = new k2.c(9);
        }
    }

    public final String toString() {
        switch (this.f10930a) {
            case 0:
                return "  BitmapInfo\n" + ((q) this.f10931b).toString();
            default:
                return super.toString();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfmc
    public final void zza(zzfmb zzfmbVar) {
        String str;
        xa.o oVar = (xa.o) this.f10931b;
        oVar.getClass();
        if (!TextUtils.isEmpty(zzfmbVar.zzb())) {
            if (!((Boolean) wa.u.d.f17802c.zzb(zzbar.zzjD)).booleanValue()) {
                oVar.f18762a = zzfmbVar.zzb();
            }
        }
        switch (zzfmbVar.zza()) {
            case 8152:
                str = "onLMDOverlayOpened";
                break;
            case 8153:
                str = "onLMDOverlayClicked";
                break;
            case 8154:
            case 8156:
            case 8158:
            case 8159:
            default:
                return;
            case 8155:
                str = "onLMDOverlayClose";
                break;
            case 8157:
                oVar.f18762a = null;
                oVar.f18763b = null;
                oVar.f18765e = false;
                return;
            case 8160:
            case 8161:
            case 8162:
                HashMap map = new HashMap();
                map.put("error", String.valueOf(zzfmbVar.zza()));
                zzbzn.zze.execute(new xa.n(oVar, "onLMDOverlayFailedToOpen", map));
                return;
        }
        oVar.a(str);
    }

    public p(e3.c cVar) {
        this.f10930a = 0;
        this.f10931b = new q(cVar);
    }

    public /* synthetic */ p(Object obj, int i10) {
        this.f10930a = i10;
        this.f10931b = obj;
    }
}
