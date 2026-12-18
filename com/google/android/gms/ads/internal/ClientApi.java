package com.google.android.gms.ads.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbeb;
import com.google.android.gms.internal.ads.zzbim;
import com.google.android.gms.internal.ads.zzbip;
import com.google.android.gms.internal.ads.zzbnf;
import com.google.android.gms.internal.ads.zzbqv;
import com.google.android.gms.internal.ads.zzbrc;
import com.google.android.gms.internal.ads.zzbuw;
import com.google.android.gms.internal.ads.zzbxr;
import com.google.android.gms.internal.ads.zzbzg;
import com.google.android.gms.internal.ads.zzcgd;
import com.google.android.gms.internal.ads.zzdhe;
import com.google.android.gms.internal.ads.zzdqq;
import com.google.android.gms.internal.ads.zzehe;
import com.google.android.gms.internal.ads.zzetc;
import com.google.android.gms.internal.ads.zzeuq;
import com.google.android.gms.internal.ads.zzewh;
import com.google.android.gms.internal.ads.zzexv;
import sb.a;
import sb.b;
import va.p;
import wa.a2;
import wa.e4;
import wa.g3;
import wa.h1;
import wa.j0;
import wa.n0;
import wa.u;
import wa.w0;
import xa.d;
import xa.e;
import xa.m;
import xa.q;

/* JADX INFO: loaded from: classes.dex */
public class ClientApi extends w0 {
    @Override // wa.x0
    public final a2 A(a aVar, zzbnf zzbnfVar, int i10) {
        return zzcgd.zza((Context) b.I(aVar), zzbnfVar, i10).zzk();
    }

    @Override // wa.x0
    public final n0 H(a aVar, e4 e4Var, String str, zzbnf zzbnfVar, int i10) {
        Context context = (Context) b.I(aVar);
        zzewh zzewhVarZzt = zzcgd.zza(context, zzbnfVar, i10).zzt();
        zzewhVarZzt.zzc(context);
        zzewhVarZzt.zza(e4Var);
        zzewhVarZzt.zzb(str);
        return zzewhVarZzt.zzd().zza();
    }

    @Override // wa.x0
    public final n0 e(a aVar, e4 e4Var, String str, zzbnf zzbnfVar, int i10) {
        Context context = (Context) b.I(aVar);
        zzetc zzetcVarZzr = zzcgd.zza(context, zzbnfVar, i10).zzr();
        zzetcVarZzr.zza(str);
        zzetcVarZzr.zzb(context);
        return i10 >= ((Integer) u.d.f17802c.zzb(zzbar.zzeN)).intValue() ? zzetcVarZzr.zzc().zza() : new g3();
    }

    @Override // wa.x0
    public final zzbqv i(a aVar, zzbnf zzbnfVar, int i10) {
        return zzcgd.zza((Context) b.I(aVar), zzbnfVar, i10).zzl();
    }

    @Override // wa.x0
    public final zzbuw m(a aVar, String str, zzbnf zzbnfVar, int i10) {
        Context context = (Context) b.I(aVar);
        zzexv zzexvVarZzu = zzcgd.zza(context, zzbnfVar, i10).zzu();
        zzexvVarZzu.zzb(context);
        zzexvVarZzu.zza(str);
        return zzexvVarZzu.zzc().zza();
    }

    @Override // wa.x0
    public final zzbeb n(a aVar, a aVar2) {
        return new zzdhe((FrameLayout) b.I(aVar), (FrameLayout) b.I(aVar2), ModuleDescriptor.MODULE_VERSION);
    }

    @Override // wa.x0
    public final n0 t(a aVar, e4 e4Var, String str, int i10) {
        return new p((Context) b.I(aVar), e4Var, str, new zzbzg(ModuleDescriptor.MODULE_VERSION, i10, true, false));
    }

    @Override // wa.x0
    public final zzbip w(a aVar, zzbnf zzbnfVar, int i10, zzbim zzbimVar) {
        Context context = (Context) b.I(aVar);
        zzdqq zzdqqVarZzi = zzcgd.zza(context, zzbnfVar, i10).zzi();
        zzdqqVarZzi.zzb(context);
        zzdqqVarZzi.zza(zzbimVar);
        return zzdqqVarZzi.zzc().zzd();
    }

    @Override // wa.x0
    public final zzbxr x(a aVar, zzbnf zzbnfVar, int i10) {
        return zzcgd.zza((Context) b.I(aVar), zzbnfVar, i10).zzo();
    }

    @Override // wa.x0
    public final j0 y(a aVar, String str, zzbnf zzbnfVar, int i10) {
        Context context = (Context) b.I(aVar);
        return new zzehe(zzcgd.zza(context, zzbnfVar, i10), context, str);
    }

    @Override // wa.x0
    public final n0 z(a aVar, e4 e4Var, String str, zzbnf zzbnfVar, int i10) {
        Context context = (Context) b.I(aVar);
        zzeuq zzeuqVarZzs = zzcgd.zza(context, zzbnfVar, i10).zzs();
        zzeuqVarZzs.zzc(context);
        zzeuqVarZzs.zza(e4Var);
        zzeuqVarZzs.zzb(str);
        return zzeuqVarZzs.zzd().zza();
    }

    @Override // wa.x0
    public final h1 zzg(a aVar, int i10) {
        return zzcgd.zza((Context) b.I(aVar), null, i10).zzb();
    }

    @Override // wa.x0
    public final zzbrc zzm(a aVar) {
        AdOverlayInfoParcel adOverlayInfoParcel;
        Activity activity = (Activity) b.I(aVar);
        try {
            Bundle bundleExtra = activity.getIntent().getBundleExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
            bundleExtra.setClassLoader(AdOverlayInfoParcel.class.getClassLoader());
            adOverlayInfoParcel = (AdOverlayInfoParcel) bundleExtra.getParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
        } catch (Exception unused) {
            adOverlayInfoParcel = null;
        }
        if (adOverlayInfoParcel == null) {
            return new xa.b(activity, 1);
        }
        int i10 = adOverlayInfoParcel.f7042k;
        if (i10 == 1) {
            return new m(activity);
        }
        if (i10 == 2) {
            return new d(activity);
        }
        if (i10 == 3) {
            return new e(activity);
        }
        if (i10 != 4) {
            return i10 != 5 ? new xa.b(activity, 1) : new xa.b(activity, 0);
        }
        return new q(activity, adOverlayInfoParcel);
    }
}
