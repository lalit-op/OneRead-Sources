package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeje implements zzepn {
    private final zzfuu zza;
    private final zzfuu zzb;
    private final Context zzc;
    private final zzeyx zzd;
    private final View zze;

    public zzeje(zzfuu zzfuuVar, zzfuu zzfuuVar2, Context context, zzeyx zzeyxVar, ViewGroup viewGroup) {
        this.zza = zzfuuVar;
        this.zzb = zzfuuVar2;
        this.zzc = context;
        this.zzd = zzeyxVar;
        this.zze = viewGroup;
    }

    private final List zze() {
        ArrayList arrayList = new ArrayList();
        View view = this.zze;
        while (view != null) {
            Object parent = view.getParent();
            if (parent == null) {
                break;
            }
            int iIndexOfChild = parent instanceof ViewGroup ? ((ViewGroup) parent).indexOfChild(view) : -1;
            Bundle bundle = new Bundle();
            bundle.putString("type", parent.getClass().getName());
            bundle.putInt("index_of_child", iIndexOfChild);
            arrayList.add(bundle);
            if (!(parent instanceof View)) {
                break;
            }
            view = (View) parent;
        }
        return arrayList;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final int zza() {
        return 3;
    }

    @Override // com.google.android.gms.internal.ads.zzepn
    public final zzfut zzb() {
        zzfuu zzfuuVar;
        Callable callable;
        zzbar.zzc(this.zzc);
        if (((Boolean) u.d.f17802c.zzb(zzbar.zzjq)).booleanValue()) {
            zzfuuVar = this.zzb;
            callable = new Callable() { // from class: com.google.android.gms.internal.ads.zzejc
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.zza.zzc();
                }
            };
        } else {
            zzfuuVar = this.zza;
            callable = new Callable() { // from class: com.google.android.gms.internal.ads.zzejd
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.zza.zzd();
                }
            };
        }
        return zzfuuVar.zzb(callable);
    }

    public final /* synthetic */ zzejf zzc() {
        return new zzejf(this.zzc, this.zzd.zze, zze());
    }

    public final /* synthetic */ zzejf zzd() {
        return new zzejf(this.zzc, this.zzd.zze, zze());
    }
}
