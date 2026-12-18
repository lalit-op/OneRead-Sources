package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbze {
    public static Context zza(Context context) {
        return zzc(context).f7377a;
    }

    public static Object zzb(Context context, String str, zzbzc zzbzcVar) throws zzbzd {
        try {
            return zzbzcVar.zza(zzc(context).b(str));
        } catch (Exception e4) {
            throw new zzbzd(e4);
        }
    }

    private static DynamiteModule zzc(Context context) throws zzbzd {
        try {
            return DynamiteModule.c(context, DynamiteModule.f7365b, ModuleDescriptor.MODULE_ID);
        } catch (Exception e4) {
            throw new zzbzd(e4);
        }
    }
}
