package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import wa.e4;

/* JADX INFO: loaded from: classes2.dex */
public final class zzejt implements zzepn {
    private final zzepn zza;
    private final zzeyx zzb;
    private final Context zzc;
    private final zzbyj zzd;

    public zzejt(zzelk zzelkVar, zzeyx zzeyxVar, Context context, zzbyj zzbyjVar) {
        this.zza = zzelkVar;
        this.zzb = zzeyxVar;
        this.zzc = context;
        this.zzd = zzbyjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 7;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        return zzfuj.zzl(this.zza.zzb(), new zzfnj() { // from class: com.google.android.gms.internal.ads.zzejs
            @Override // com.google.android.gms.internal.ads.zzfnj
            public final Object apply(Object obj) {
                return this.zza.zzc((zzeps) obj);
            }
        }, zzbzn.zzf);
    }

    public final /* synthetic */ zzeju zzc(zzeps zzepsVar) {
        String str;
        boolean z10;
        String strZzm;
        int i10;
        float f10;
        int i11;
        int i12;
        DisplayMetrics displayMetrics;
        e4 e4Var = this.zzb.zze;
        e4[] e4VarArr = e4Var.f17664g;
        if (e4VarArr != null) {
            str = null;
            boolean z11 = false;
            boolean z12 = false;
            z10 = false;
            for (e4 e4Var2 : e4VarArr) {
                boolean z13 = e4Var2.f17666i;
                if (!z13 && !z11) {
                    str = e4Var2.f17659a;
                    z11 = true;
                }
                if (z13) {
                    if (z12) {
                        z12 = true;
                    } else {
                        z12 = true;
                        z10 = true;
                    }
                }
                if (z11 && z12) {
                    break;
                }
            }
        } else {
            str = e4Var.f17659a;
            z10 = e4Var.f17666i;
        }
        Resources resources = this.zzc.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            strZzm = null;
            i10 = 0;
            f10 = 0.0f;
            i11 = 0;
        } else {
            float f11 = displayMetrics.density;
            int i13 = displayMetrics.widthPixels;
            i10 = displayMetrics.heightPixels;
            strZzm = this.zzd.zzh().zzm();
            i11 = i13;
            f10 = f11;
        }
        StringBuilder sb2 = new StringBuilder();
        e4[] e4VarArr2 = e4Var.f17664g;
        if (e4VarArr2 != null) {
            boolean z14 = false;
            for (e4 e4Var3 : e4VarArr2) {
                if (e4Var3.f17666i) {
                    z14 = true;
                } else {
                    if (sb2.length() != 0) {
                        sb2.append("|");
                    }
                    int i14 = -1;
                    int i15 = e4Var3.f17662e;
                    if (i15 != -1) {
                        i14 = i15;
                    } else if (f10 != 0.0f) {
                        i14 = (int) (e4Var3.f17663f / f10);
                    }
                    sb2.append(i14);
                    sb2.append("x");
                    int i16 = -2;
                    int i17 = e4Var3.f17660b;
                    if (i17 != -2) {
                        i16 = i17;
                    } else if (f10 != 0.0f) {
                        i16 = (int) (e4Var3.f17661c / f10);
                    }
                    sb2.append(i16);
                }
            }
            if (z14) {
                if (sb2.length() != 0) {
                    i12 = 0;
                    sb2.insert(0, "|");
                } else {
                    i12 = 0;
                }
                sb2.insert(i12, "320x50");
            }
        }
        return new zzeju(e4Var, str, z10, sb2.toString(), f10, i11, i10, strZzm, this.zzb.zzp);
    }
}
