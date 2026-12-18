package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.widget.wps.fc.openxml4j.opc.ContentTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.annotation.ParametersAreNonnullByDefault;
import javax.annotation.concurrent.GuardedBy;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import va.q;
import ya.c0;
import ya.e0;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public final class zzbvw implements zzbwb {
    public static final /* synthetic */ int zzb = 0;
    private static final List zzc = Collections.synchronizedList(new ArrayList());
    boolean zza;

    @GuardedBy("lock")
    private final zzgul zzd;

    @GuardedBy("lock")
    private final LinkedHashMap zze;
    private final Context zzh;
    private final zzbvy zzi;
    private final zzbvx zzn;

    @GuardedBy("lock")
    private final List zzf = new ArrayList();

    @GuardedBy("lock")
    private final List zzg = new ArrayList();
    private final Object zzj = new Object();
    private HashSet zzk = new HashSet();
    private boolean zzl = false;
    private boolean zzm = false;

    public zzbvw(Context context, zzbzg zzbzgVar, zzbvy zzbvyVar, String str, zzbvx zzbvxVar, byte[] bArr) {
        if (zzbvyVar == null) {
            throw new NullPointerException("SafeBrowsing config is not present.");
        }
        this.zzh = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.zze = new LinkedHashMap();
        this.zzn = zzbvxVar;
        this.zzi = zzbvyVar;
        Iterator it = zzbvyVar.zze.iterator();
        while (it.hasNext()) {
            this.zzk.add(((String) it.next()).toLowerCase(Locale.ENGLISH));
        }
        this.zzk.remove("cookie".toLowerCase(Locale.ENGLISH));
        zzgul zzgulVarZza = zzgvu.zza();
        zzgulVarZza.zzn(9);
        zzgulVarZza.zzj(str);
        zzgulVarZza.zzh(str);
        zzgum zzgumVarZza = zzgun.zza();
        String str2 = this.zzi.zza;
        if (str2 != null) {
            zzgumVarZza.zza(str2);
        }
        zzgulVarZza.zzg((zzgun) zzgumVarZza.zzal());
        zzgvp zzgvpVarZza = zzgvq.zza();
        zzgvpVarZza.zzc(rb.c.a(this.zzh).c());
        String str3 = zzbzgVar.zza;
        if (str3 != null) {
            zzgvpVarZza.zza(str3);
        }
        lb.f fVar = lb.f.f13924b;
        Context context2 = this.zzh;
        fVar.getClass();
        long jA = lb.f.a(context2);
        if (jA > 0) {
            zzgvpVarZza.zzb(jA);
        }
        zzgulVarZza.zzf((zzgvq) zzgvpVarZza.zzal());
        this.zzd = zzgulVarZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbwb
    public final zzbvy zza() {
        return this.zzi;
    }

    public final /* synthetic */ zzfut zzb(Map map) {
        zzgvn zzgvnVar;
        zzfut zzfutVarZzl;
        if (map != null) {
            try {
                for (String str : map.keySet()) {
                    JSONArray jSONArrayOptJSONArray = new JSONObject((String) map.get(str)).optJSONArray("matches");
                    if (jSONArrayOptJSONArray != null) {
                        synchronized (this.zzj) {
                            int length = jSONArrayOptJSONArray.length();
                            synchronized (this.zzj) {
                                try {
                                    zzgvnVar = (zzgvn) this.zze.get(str);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                            if (zzgvnVar == null) {
                                zzbwa.zza("Cannot find the corresponding resource object for " + str);
                            } else {
                                for (int i10 = 0; i10 < length; i10++) {
                                    zzgvnVar.zza(jSONArrayOptJSONArray.getJSONObject(i10).getString("threat_type"));
                                }
                                this.zza = (length > 0) | this.zza;
                            }
                        }
                    }
                }
            } catch (JSONException e4) {
                if (((Boolean) zzbcs.zzb.zze()).booleanValue()) {
                    zzbza.zzf("Failed to get SafeBrowsing metadata", e4);
                }
                return zzfuj.zzg(new Exception("Safebrowsing report transmission failed."));
            }
        }
        if (this.zza) {
            synchronized (this.zzj) {
                this.zzd.zzn(10);
            }
        }
        boolean z10 = this.zza;
        if (!(z10 && this.zzi.zzg) && (!(this.zzm && this.zzi.zzf) && (z10 || !this.zzi.zzd))) {
            return zzfuj.zzh(null);
        }
        synchronized (this.zzj) {
            Iterator it = this.zze.values().iterator();
            while (it.hasNext()) {
                this.zzd.zzc((zzgvo) ((zzgvn) it.next()).zzal());
            }
            this.zzd.zza(this.zzf);
            this.zzd.zzb(this.zzg);
            if (zzbwa.zzb()) {
                StringBuilder sb2 = new StringBuilder("Sending SB report\n  url: " + this.zzd.zzl() + "\n  clickUrl: " + this.zzd.zzk() + "\n  resources: \n");
                for (zzgvo zzgvoVar : this.zzd.zzm()) {
                    sb2.append("    [");
                    sb2.append(zzgvoVar.zza());
                    sb2.append("] ");
                    sb2.append(zzgvoVar.zze());
                }
                zzbwa.zza(sb2.toString());
            }
            byte[] bArrZzax = ((zzgvu) this.zzd.zzal()).zzax();
            String str2 = this.zzi.zzb;
            new e0(this.zzh);
            c0 c0VarA = e0.a(1, str2, null, bArrZzax);
            if (zzbwa.zzb()) {
                c0VarA.zzc(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbvr
                    @Override // java.lang.Runnable
                    public final void run() {
                        zzbwa.zza("Pinged SB successfully.");
                    }
                }, zzbzn.zza);
            }
            zzfutVarZzl = zzfuj.zzl(c0VarA, new zzfnj() { // from class: com.google.android.gms.internal.ads.zzbvs
                @Override // com.google.android.gms.internal.ads.zzfnj
                public final Object apply(Object obj) {
                    int i11 = zzbvw.zzb;
                    return null;
                }
            }, zzbzn.zzf);
        }
        return zzfutVarZzl;
    }

    @Override // com.google.android.gms.internal.ads.zzbwb
    public final void zzd(String str, Map map, int i10) {
        int iZza;
        synchronized (this.zzj) {
            if (i10 == 3) {
                this.zzm = true;
            }
            if (this.zze.containsKey(str)) {
                if (i10 == 3 && (iZza = zzgvm.zza(3)) != 0) {
                    ((zzgvn) this.zze.get(str)).zze(iZza);
                }
                return;
            }
            zzgvn zzgvnVarZzc = zzgvo.zzc();
            int iZza2 = zzgvm.zza(i10);
            if (iZza2 != 0) {
                zzgvnVarZzc.zze(iZza2);
            }
            zzgvnVarZzc.zzb(this.zze.size());
            zzgvnVarZzc.zzd(str);
            zzguy zzguyVarZza = zzgvb.zza();
            if (!this.zzk.isEmpty() && map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = entry.getKey() != null ? (String) entry.getKey() : "";
                    String str3 = entry.getValue() != null ? (String) entry.getValue() : "";
                    if (this.zzk.contains(str2.toLowerCase(Locale.ENGLISH))) {
                        zzguw zzguwVarZza = zzgux.zza();
                        zzguwVarZza.zza(zzgpe.zzx(str2));
                        zzguwVarZza.zzb(zzgpe.zzx(str3));
                        zzguyVarZza.zza((zzgux) zzguwVarZza.zzal());
                    }
                }
            }
            zzgvnVarZzc.zzc((zzgvb) zzguyVarZza.zzal());
            this.zze.put(str, zzgvnVarZzc);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwb
    public final void zze() {
        synchronized (this.zzj) {
            this.zze.keySet();
            zzfut zzfutVarZzh = zzfuj.zzh(Collections.emptyMap());
            zzftq zzftqVar = new zzftq() { // from class: com.google.android.gms.internal.ads.zzbvt
                @Override // com.google.android.gms.internal.ads.zzftq
                public final zzfut zza(Object obj) {
                    return this.zza.zzb((Map) obj);
                }
            };
            zzfuu zzfuuVar = zzbzn.zzf;
            zzfut zzfutVarZzm = zzfuj.zzm(zzfutVarZzh, zzftqVar, zzfuuVar);
            zzfut zzfutVarZzn = zzfuj.zzn(zzfutVarZzm, 10L, TimeUnit.SECONDS, zzbzn.zzd);
            zzfuj.zzq(zzfutVarZzm, new zzbvv(this, zzfutVarZzn), zzfuuVar);
            zzc.add(zzfutVarZzn);
        }
    }

    public final /* synthetic */ void zzf(Bitmap bitmap) {
        zzgpb zzgpbVarZzt = zzgpe.zzt();
        bitmap.compress(Bitmap.CompressFormat.PNG, 0, zzgpbVarZzt);
        synchronized (this.zzj) {
            zzgul zzgulVar = this.zzd;
            zzgvg zzgvgVarZza = zzgvi.zza();
            zzgvgVarZza.zza(zzgpbVarZzt.zzb());
            zzgvgVarZza.zzb(ContentTypes.IMAGE_PNG);
            zzgvgVarZza.zzc(2);
            zzgulVar.zzi((zzgvi) zzgvgVarZza.zzal());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwb
    public final void zzg(View view) {
        Bitmap bitmapCreateBitmap;
        if (this.zzi.zzc && !this.zzl) {
            h1 h1Var = q.B.f17160c;
            final Bitmap bitmap = null;
            if (view != null) {
                try {
                    boolean zIsDrawingCacheEnabled = view.isDrawingCacheEnabled();
                    view.setDrawingCacheEnabled(true);
                    Bitmap drawingCache = view.getDrawingCache();
                    bitmapCreateBitmap = drawingCache != null ? Bitmap.createBitmap(drawingCache) : null;
                    try {
                        view.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
                    } catch (RuntimeException e4) {
                        e = e4;
                        zzbza.zzh("Fail to capture the web view", e);
                    }
                } catch (RuntimeException e10) {
                    e = e10;
                    bitmapCreateBitmap = null;
                }
                if (bitmapCreateBitmap == null) {
                    try {
                        int width = view.getWidth();
                        int height = view.getHeight();
                        if (width == 0 || height == 0) {
                            zzbza.zzj("Width or height of view is zero");
                        } else {
                            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                            Canvas canvas = new Canvas(bitmapCreateBitmap2);
                            view.layout(0, 0, width, height);
                            view.draw(canvas);
                            bitmap = bitmapCreateBitmap2;
                        }
                    } catch (RuntimeException e11) {
                        zzbza.zzh("Fail to capture the webview", e11);
                    }
                } else {
                    bitmap = bitmapCreateBitmap;
                }
            }
            if (bitmap == null) {
                zzbwa.zza("Failed to capture the webview bitmap.");
                return;
            }
            this.zzl = true;
            Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzbvu
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zzf(bitmap);
                }
            };
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                runnable.run();
            } else {
                zzbzn.zza.execute(runnable);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwb
    public final void zzh(String str) {
        synchronized (this.zzj) {
            try {
                if (str == null) {
                    this.zzd.zzd();
                } else {
                    this.zzd.zze(str);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbwb
    public final boolean zzi() {
        return this.zzi.zzc && !this.zzl;
    }
}
