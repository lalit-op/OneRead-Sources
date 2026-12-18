package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.RemoteException;
import android.view.ViewGroup;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.common.internal.l;
import java.util.HashMap;
import java.util.Map;
import oa.j;
import oa.o;
import oa.q;
import wa.e2;
import wa.e3;
import wa.f3;
import wa.j0;
import wa.s;
import wa.u;
import wa.v3;
import wa.z1;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdsz extends z1 {
    final Map zza = new HashMap();
    private final Context zzb;
    private final zzdsn zzc;
    private final zzfuu zzd;
    private final zzdta zze;
    private zzdsf zzf;

    public zzdsz(Context context, zzdsn zzdsnVar, zzdta zzdtaVar, zzfuu zzfuuVar) {
        this.zzb = context;
        this.zzc = zzdsnVar;
        this.zzd = zzfuuVar;
        this.zze = zzdtaVar;
    }

    private static oa.e zzj() {
        return new oa.e(new oa.e.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zzk(Object obj) {
        q responseInfo;
        e2 e2Var;
        if (obj instanceof j) {
            responseInfo = ((j) obj).f15056e;
        } else if (obj instanceof qa.a) {
            responseInfo = ((qa.a) obj).getResponseInfo();
        } else if (obj instanceof za.a) {
            responseInfo = ((za.a) obj).getResponseInfo();
        } else if (obj instanceof fb.c) {
            responseInfo = ((fb.c) obj).getResponseInfo();
        } else if (obj instanceof gb.a) {
            responseInfo = ((gb.a) obj).getResponseInfo();
        } else {
            if (!(obj instanceof AdView)) {
                if (obj instanceof db.a) {
                    responseInfo = ((db.a) obj).getResponseInfo();
                }
                return "";
            }
            responseInfo = ((AdView) obj).getResponseInfo();
        }
        if (responseInfo == null || (e2Var = responseInfo.f15064a) == null) {
            return "";
        }
        try {
            return e2Var.zzh();
        } catch (RemoteException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void zzl(String str, String str2) {
        try {
            zzfuj.zzq(this.zzf.zzb(str), new zzdsx(this, str2), this.zzd);
        } catch (NullPointerException e4) {
            va.q.B.f17163g.zzu(e4, "OutOfContextTester.setAdAsOutOfContext");
            this.zzc.zzk(str2);
        }
    }

    private final synchronized void zzm(String str, String str2) {
        try {
            zzfuj.zzq(this.zzf.zzb(str), new zzdsy(this, str2), this.zzd);
        } catch (NullPointerException e4) {
            va.q.B.f17163g.zzu(e4, "OutOfContextTester.setAdAsShown");
            this.zzc.zzk(str2);
        }
    }

    @Override // wa.a2
    public final void zze(String str, sb.a aVar, sb.a aVar2) {
        Context context = (Context) sb.b.I(aVar);
        ViewGroup viewGroup = (ViewGroup) sb.b.I(aVar2);
        if (context == null || viewGroup == null) {
            return;
        }
        Object obj = this.zza.get(str);
        if (obj != null) {
            this.zza.remove(str);
        }
        if (obj instanceof AdView) {
            zzdta.zza(context, viewGroup, (AdView) obj);
        } else if (obj instanceof db.a) {
            zzdta.zzb(context, viewGroup, (db.a) obj);
        }
    }

    public final void zzf(zzdsf zzdsfVar) {
        this.zzf = zzdsfVar;
    }

    public final synchronized void zzg(String str, Object obj, String str2) {
        this.zza.put(str, obj);
        zzl(zzk(obj), str2);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004b  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final synchronized void zzh(final String str, String str2, final String str3) {
        byte b10;
        oa.d dVar;
        switch (str2.hashCode()) {
            case -1999289321:
                if (!str2.equals("NATIVE")) {
                    b10 = -1;
                } else {
                    b10 = 3;
                }
                break;
            case -1372958932:
                if (!str2.equals("INTERSTITIAL")) {
                    b10 = -1;
                } else {
                    b10 = 2;
                }
                break;
            case -428325382:
                if (!str2.equals("APP_OPEN_AD")) {
                    b10 = -1;
                } else {
                    b10 = 0;
                }
                break;
            case 543046670:
                if (!str2.equals("REWARDED")) {
                    b10 = -1;
                } else {
                    b10 = 4;
                }
                break;
            case 1854800829:
                if (!str2.equals("REWARDED_INTERSTITIAL")) {
                    b10 = -1;
                } else {
                    b10 = 5;
                }
                break;
            case 1951953708:
                if (!str2.equals("BANNER")) {
                    b10 = -1;
                } else {
                    b10 = 1;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        if (b10 == 0) {
            qa.a.load(this.zzb, str, zzj(), 1, new zzdsr(this, str, str3));
            return;
        }
        if (b10 == 1) {
            AdView adView = new AdView(this.zzb);
            adView.setAdSize(oa.f.f15036h);
            adView.setAdUnitId(str);
            adView.setAdListener(new zzdss(this, str, adView, str3));
            adView.a(zzj());
            return;
        }
        if (b10 == 2) {
            za.a.load(this.zzb, str, zzj(), new zzdst(this, str, str3));
            return;
        }
        if (b10 != 3) {
            if (b10 == 4) {
                fb.c.load(this.zzb, str, zzj(), new zzdsu(this, str, str3));
                return;
            } else {
                if (b10 != 5) {
                    return;
                }
                gb.a.load(this.zzb, str, zzj(), new zzdsv(this, str, str3));
                return;
            }
        }
        Context context = this.zzb;
        l.i(context, "context cannot be null");
        wa.q qVar = s.f17771f.f17773b;
        zzbnc zzbncVar = new zzbnc();
        qVar.getClass();
        j0 j0Var = (j0) new wa.l(qVar, context, str, zzbncVar).d(context, false);
        try {
            j0Var.zzk(new zzbqr(new db.a.c() { // from class: com.google.android.gms.internal.ads.zzdsq
                @Override // db.a.c
                public final void onNativeAdLoaded(db.a aVar) {
                    this.zza.zzg(str, aVar, str3);
                }
            }));
        } catch (RemoteException e4) {
            zzbza.zzk("Failed to add google native ad listener", e4);
        }
        try {
            j0Var.zzl(new v3(new zzdsw(this, str3)));
        } catch (RemoteException e10) {
            zzbza.zzk("Failed to set AdListener.", e10);
        }
        try {
            dVar = new oa.d(context, j0Var.zze());
        } catch (RemoteException e11) {
            zzbza.zzh("Failed to build AdLoader.", e11);
            dVar = new oa.d(context, new e3(new f3()));
        }
        dVar.a(zzj());
    }

    public final synchronized void zzi(String str, String str2) {
        Activity activityZzg = this.zzc.zzg();
        if (activityZzg == null) {
            return;
        }
        Object obj = this.zza.get(str);
        if (obj == null) {
            return;
        }
        zzbaj zzbajVar = zzbar.zziC;
        u uVar = u.d;
        if (!((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() || (obj instanceof qa.a) || (obj instanceof za.a) || (obj instanceof fb.c) || (obj instanceof gb.a)) {
            this.zza.remove(str);
        }
        zzm(zzk(obj), str2);
        if (obj instanceof qa.a) {
            ((qa.a) obj).show(activityZzg);
            return;
        }
        if (obj instanceof za.a) {
            ((za.a) obj).show(activityZzg);
            return;
        }
        if (obj instanceof fb.c) {
            ((fb.c) obj).show(activityZzg, new o() { // from class: com.google.android.gms.internal.ads.zzdso
                @Override // oa.o
                public final void onUserEarnedReward(fb.b bVar) {
                }
            });
            return;
        }
        if (obj instanceof gb.a) {
            ((gb.a) obj).show(activityZzg, new o() { // from class: com.google.android.gms.internal.ads.zzdsp
                @Override // oa.o
                public final void onUserEarnedReward(fb.b bVar) {
                }
            });
            return;
        }
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() && ((obj instanceof AdView) || (obj instanceof db.a))) {
            Intent intent = new Intent();
            intent.setClassName(this.zzb, "com.google.android.gms.ads.OutOfContextTestingActivity");
            intent.putExtra("adUnit", str);
            h1 h1Var = va.q.B.f17160c;
            h1.n(this.zzb, intent);
        }
    }
}
