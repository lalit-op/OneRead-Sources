package wa;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.BaseAdView;
import com.google.android.gms.internal.ads.zzbaj;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbsf;
import com.google.android.gms.internal.ads.zzbvd;
import com.google.android.gms.internal.ads.zzbza;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17705a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17706b;

    public /* synthetic */ k3(Object obj, int i10) {
        this.f17705a = i10;
        this.f17706b = obj;
    }

    private final void a() {
        synchronized (((zb.p) this.f17706b).f19929b) {
            zb.b bVar = ((zb.p) this.f17706b).f19930c;
            if (bVar != null) {
                bVar.b();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00df  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:57:0x0107  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        switch (this.f17705a) {
            case 0:
                zzbvd zzbvdVar = (zzbvd) this.f17706b;
                if (zzbvdVar != null) {
                    try {
                        zzbvdVar.zze(1);
                        return;
                    } catch (RemoteException e4) {
                        zzbza.zzl("#007 Could not call remote method.", e4);
                        return;
                    }
                }
                return;
            case 1:
                ya.o oVar = (ya.o) this.f17706b;
                oVar.getClass();
                va.q qVar = va.q.B;
                ya.s sVar = qVar.f17169m;
                Context context = oVar.f19192a;
                String str = oVar.d;
                String str2 = oVar.f19195e;
                sVar.getClass();
                zzbaj zzbajVar = zzbar.zzem;
                u uVar = u.d;
                String strJ = ya.s.j(context, sVar.k(context, (String) uVar.f17802c.zzb(zzbajVar), str, str2).toString(), str2);
                if (!TextUtils.isEmpty(strJ)) {
                    try {
                        JSONObject jSONObject = new JSONObject(strJ.trim());
                        String strOptString = jSONObject.optString("gct");
                        sVar.f19218f = jSONObject.optString("status");
                        if (((Boolean) uVar.f17802c.zzb(zzbar.zziu)).booleanValue()) {
                            boolean z11 = "0".equals(sVar.f19218f) || "2".equals(sVar.f19218f);
                            sVar.d(z11);
                            qVar.f17163g.zzh().zzA(!z11 ? "" : str);
                        }
                        synchronized (sVar.f19214a) {
                            sVar.f19216c = strOptString;
                            break;
                        }
                        z10 = true;
                    } catch (JSONException e10) {
                        zzbza.zzk("Fail to get in app preview response json.", e10);
                        z10 = false;
                    }
                    if (!z10) {
                        ya.s.e("In-app preview failed to load because of a system error. Please try again later.", context, true, true);
                        return;
                    }
                    if ("2".equals(sVar.f19218f)) {
                        zzbza.zze("Creative is not pushed for this device.");
                        ya.s.e("There was no creative pushed from DFP to the device.", context, false, false);
                        return;
                    } else if ("1".equals(sVar.f19218f)) {
                        zzbza.zze("The app is not linked for creative preview.");
                        sVar.b(context, str, str2);
                        return;
                    } else {
                        if ("0".equals(sVar.f19218f)) {
                            zzbza.zze("Device is linked for in app preview.");
                            ya.s.e("The device is successfully linked for creative preview.", context, false, true);
                            return;
                        }
                        return;
                    }
                }
                zzbza.zze("Not linked for in app preview.");
                break;
                z10 = false;
                if (!z10) {
                    ya.s.e("In-app preview failed to load because of a system error. Please try again later.", context, true, true);
                    return;
                }
                if ("2".equals(sVar.f19218f)) {
                    zzbza.zze("Creative is not pushed for this device.");
                    ya.s.e("There was no creative pushed from DFP to the device.", context, false, false);
                    return;
                } else if ("1".equals(sVar.f19218f)) {
                    zzbza.zze("The app is not linked for creative preview.");
                    sVar.b(context, str, str2);
                    return;
                } else {
                    if ("0".equals(sVar.f19218f)) {
                        zzbza.zze("Device is linked for in app preview.");
                        ya.s.e("The device is successfully linked for creative preview.", context, false, true);
                        return;
                    }
                    return;
                }
            case 2:
                BaseAdView baseAdView = (BaseAdView) this.f17706b;
                try {
                    s2 s2Var = baseAdView.f7019a;
                    s2Var.getClass();
                    try {
                        n0 n0Var = s2Var.f17785i;
                        if (n0Var != null) {
                            n0Var.zzB();
                        }
                        break;
                    } catch (RemoteException e11) {
                        zzbza.zzl("#007 Could not call remote method.", e11);
                    }
                    return;
                } catch (IllegalStateException e12) {
                    zzbsf.zza(baseAdView.getContext()).zzf(e12, "BaseAdView.resume");
                    return;
                }
            default:
                a();
                return;
        }
    }
}
