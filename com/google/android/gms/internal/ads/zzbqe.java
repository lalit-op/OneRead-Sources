package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import va.q;
import wa.s;
import wa.u;
import ya.h1;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbqe extends zzbqf implements zzbhp {
    DisplayMetrics zza;
    int zzb;
    int zzc;
    int zzd;
    int zze;
    int zzf;
    int zzg;
    private final zzcei zzh;
    private final Context zzi;
    private final WindowManager zzj;
    private final zzbab zzk;
    private float zzl;
    private int zzm;

    public zzbqe(zzcei zzceiVar, Context context, zzbab zzbabVar) {
        super(zzceiVar, "");
        this.zzb = -1;
        this.zzc = -1;
        this.zzd = -1;
        this.zze = -1;
        this.zzf = -1;
        this.zzg = -1;
        this.zzh = zzceiVar;
        this.zzi = context;
        this.zzk = zzbabVar;
        this.zzj = (WindowManager) context.getSystemService("window");
    }

    @Override // com.google.android.gms.internal.ads.zzbhp
    public final void zza(Object obj, Map map) {
        int iZzw;
        JSONObject jSONObjectPut;
        this.zza = new DisplayMetrics();
        Display defaultDisplay = this.zzj.getDefaultDisplay();
        defaultDisplay.getMetrics(this.zza);
        this.zzl = this.zza.density;
        this.zzm = defaultDisplay.getRotation();
        s sVar = s.f17771f;
        zzbyt zzbytVar = sVar.f17772a;
        DisplayMetrics displayMetrics = this.zza;
        this.zzb = zzbyt.zzw(displayMetrics, displayMetrics.widthPixels);
        zzbyt zzbytVar2 = sVar.f17772a;
        DisplayMetrics displayMetrics2 = this.zza;
        this.zzc = zzbyt.zzw(displayMetrics2, displayMetrics2.heightPixels);
        Activity activityZzi = this.zzh.zzi();
        if (activityZzi == null || activityZzi.getWindow() == null) {
            this.zzd = this.zzb;
            iZzw = this.zzc;
        } else {
            h1 h1Var = q.B.f17160c;
            int[] iArrK = h1.k(activityZzi);
            zzbyt zzbytVar3 = sVar.f17772a;
            this.zzd = zzbyt.zzw(this.zza, iArrK[0]);
            zzbyt zzbytVar4 = sVar.f17772a;
            iZzw = zzbyt.zzw(this.zza, iArrK[1]);
        }
        this.zze = iZzw;
        if (this.zzh.zzO().zzi()) {
            this.zzf = this.zzb;
            this.zzg = this.zzc;
        } else {
            this.zzh.measure(0, 0);
        }
        zzi(this.zzb, this.zzc, this.zzd, this.zze, this.zzl, this.zzm);
        zzbqd zzbqdVar = new zzbqd();
        zzbab zzbabVar = this.zzk;
        Intent intent = new Intent("android.intent.action.DIAL");
        intent.setData(Uri.parse("tel:"));
        zzbqdVar.zze(zzbabVar.zza(intent));
        zzbab zzbabVar2 = this.zzk;
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setData(Uri.parse("sms:"));
        zzbqdVar.zzc(zzbabVar2.zza(intent2));
        zzbqdVar.zza(this.zzk.zzb());
        zzbqdVar.zzd(this.zzk.zzc());
        zzbqdVar.zzb(true);
        boolean z10 = zzbqdVar.zza;
        boolean z11 = zzbqdVar.zzb;
        boolean z12 = zzbqdVar.zzc;
        boolean z13 = zzbqdVar.zzd;
        boolean z14 = zzbqdVar.zze;
        zzcei zzceiVar = this.zzh;
        try {
            jSONObjectPut = new JSONObject().put("sms", z10).put("tel", z11).put("calendar", z12).put("storePicture", z13).put("inlineVideo", z14);
        } catch (JSONException e4) {
            zzbza.zzh("Error occurred while obtaining the MRAID capabilities.", e4);
            jSONObjectPut = null;
        }
        zzceiVar.zze("onDeviceFeaturesReceived", jSONObjectPut);
        int[] iArr = new int[2];
        this.zzh.getLocationOnScreen(iArr);
        s sVar2 = s.f17771f;
        zzb(sVar2.f17772a.zzb(this.zzi, iArr[0]), sVar2.f17772a.zzb(this.zzi, iArr[1]));
        if (zzbza.zzm(2)) {
            zzbza.zzi("Dispatching Ready Event.");
        }
        zzh(this.zzh.zzn().zza);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006e A[PHI: r1
  0x006e: PHI (r1v5 int) = (r1v4 int), (r1v10 int) binds: [B:11:0x0045, B:17:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    public final void zzb(int i10, int i11) {
        int i12;
        Context context = this.zzi;
        int i13 = 0;
        if (context instanceof Activity) {
            h1 h1Var = q.B.f17160c;
            i12 = h1.l((Activity) context)[0];
        } else {
            i12 = 0;
        }
        if (this.zzh.zzO() == null || !this.zzh.zzO().zzi()) {
            int width = this.zzh.getWidth();
            int height = this.zzh.getHeight();
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzP)).booleanValue()) {
                if (width == 0) {
                    width = this.zzh.zzO() != null ? this.zzh.zzO().zzb : 0;
                }
                if (height != 0) {
                    i13 = height;
                } else if (this.zzh.zzO() != null) {
                    i13 = this.zzh.zzO().zza;
                }
            } else {
                i13 = height;
            }
            s sVar = s.f17771f;
            this.zzf = sVar.f17772a.zzb(this.zzi, width);
            this.zzg = sVar.f17772a.zzb(this.zzi, i13);
        }
        zzf(i10, i11 - i12, this.zzf, this.zzg);
        this.zzh.zzN().zzB(i10, i11);
    }
}
