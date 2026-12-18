package com.google.android.gms.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.internal.l;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbci;
import com.google.android.gms.internal.ads.zzbnc;
import com.google.android.gms.internal.ads.zzbyp;
import com.google.android.gms.internal.ads.zzbza;
import mg.a;
import oa.p;
import wa.o3;
import wa.t2;
import wa.u;
import wa.u2;
import wa.v2;
import wa.w2;

/* JADX INFO: loaded from: classes.dex */
public class MobileAds {
    /* JADX WARN: Code duplicated, block: B:35:0x009c A[Catch: all -> 0x0059, TryCatch #2 {, blocks: (B:17:0x002c, B:19:0x004a, B:30:0x0069, B:32:0x007a, B:34:0x008c, B:41:0x00cf, B:35:0x009c, B:37:0x00aa, B:39:0x00bc, B:40:0x00c7, B:21:0x004e, B:26:0x005d, B:29:0x0064), top: B:50:0x002c, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa A[Catch: all -> 0x0059, TryCatch #2 {, blocks: (B:17:0x002c, B:19:0x004a, B:30:0x0069, B:32:0x007a, B:34:0x008c, B:41:0x00cf, B:35:0x009c, B:37:0x00aa, B:39:0x00bc, B:40:0x00c7, B:21:0x004e, B:26:0x005d, B:29:0x0064), top: B:50:0x002c, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00bc A[Catch: all -> 0x0059, TryCatch #2 {, blocks: (B:17:0x002c, B:19:0x004a, B:30:0x0069, B:32:0x007a, B:34:0x008c, B:41:0x00cf, B:35:0x009c, B:37:0x00aa, B:39:0x00bc, B:40:0x00c7, B:21:0x004e, B:26:0x005d, B:29:0x0064), top: B:50:0x002c, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00c7 A[Catch: all -> 0x0059, TryCatch #2 {, blocks: (B:17:0x002c, B:19:0x004a, B:30:0x0069, B:32:0x007a, B:34:0x008c, B:41:0x00cf, B:35:0x009c, B:37:0x00aa, B:39:0x00bc, B:40:0x00c7, B:21:0x004e, B:26:0x005d, B:29:0x0064), top: B:50:0x002c, inners: #0 }] */
    public static void a(Context context, a.C0165a c0165a) {
        w2 w2VarB = w2.b();
        synchronized (w2VarB.f17810a) {
            if (w2VarB.f17812c) {
                w2VarB.f17811b.add(c0165a);
            } else {
                if (!w2VarB.d) {
                    w2VarB.f17812c = true;
                    w2VarB.f17811b.add(c0165a);
                    if (context == null) {
                        throw new IllegalArgumentException("Context cannot be null.");
                    }
                    synchronized (w2VarB.f17813e) {
                        try {
                            w2VarB.e(context);
                            w2VarB.f17814f.zzs(new v2(w2VarB));
                            w2VarB.f17814f.zzo(new zzbnc());
                            p pVar = w2VarB.f17815g;
                            if (pVar.f15058a != -1 || pVar.f15059b != -1) {
                                try {
                                    w2VarB.f17814f.zzu(new o3(pVar));
                                } catch (RemoteException e4) {
                                    zzbza.zzh("Unable to set request configuration parcel.", e4);
                                }
                            }
                        } catch (RemoteException e10) {
                            zzbza.zzk("MobileAdsSettingManager initialization failed", e10);
                        }
                        zzbar.zzc(context);
                        if (((Boolean) zzbci.zza.zze()).booleanValue()) {
                            if (((Boolean) u.d.f17802c.zzb(zzbar.zzjv)).booleanValue()) {
                                zzbza.zze("Initializing on bg thread");
                                zzbyp.zza.execute(new t2(w2VarB, context));
                            } else if (((Boolean) zzbci.zzb.zze()).booleanValue()) {
                                if (((Boolean) u.d.f17802c.zzb(zzbar.zzjv)).booleanValue()) {
                                    zzbyp.zzb.execute(new u2(w2VarB, context));
                                } else {
                                    zzbza.zze("Initializing on calling thread");
                                    w2VarB.d(context);
                                }
                            } else {
                                zzbza.zze("Initializing on calling thread");
                                w2VarB.d(context);
                            }
                        } else if (((Boolean) zzbci.zzb.zze()).booleanValue()) {
                            if (((Boolean) u.d.f17802c.zzb(zzbar.zzjv)).booleanValue()) {
                                zzbyp.zzb.execute(new u2(w2VarB, context));
                            } else {
                                zzbza.zze("Initializing on calling thread");
                                w2VarB.d(context);
                            }
                        } else {
                            zzbza.zze("Initializing on calling thread");
                            w2VarB.d(context);
                        }
                    }
                    return;
                }
                w2VarB.a();
                c0165a.a();
            }
        }
    }

    private static void setPlugin(String str) {
        w2 w2VarB = w2.b();
        synchronized (w2VarB.f17813e) {
            l.j("MobileAds.initialize() must be called prior to setting the plugin.", w2VarB.f17814f != null);
            try {
                w2VarB.f17814f.zzt(str);
            } catch (RemoteException e4) {
                zzbza.zzh("Unable to set plugin.", e4);
            }
        }
    }
}
