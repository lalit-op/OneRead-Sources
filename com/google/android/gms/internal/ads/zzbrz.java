package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbrz {

    @Nonnull
    private final View zza;
    private final Map zzb;
    private final zzbxr zzc;

    public zzbrz(zzbry zzbryVar) {
        View view = zzbryVar.zza;
        this.zza = view;
        Map map = zzbryVar.zzb;
        this.zzb = map;
        zzbxr zzbxrVarZza = zzbrt.zza(zzbryVar.zza.getContext());
        this.zzc = zzbxrVarZza;
        if (zzbxrVarZza == null || map.isEmpty()) {
            return;
        }
        try {
            zzbxrVarZza.zzf(new zzbsa(new sb.b(view).asBinder(), new sb.b(map).asBinder()));
        } catch (RemoteException unused) {
            zzbza.zzg("Failed to call remote method.");
        }
    }

    public final void zza(List list) {
        if (list == null || list.isEmpty()) {
            zzbza.zzj("No click urls were passed to recordClick");
            return;
        }
        if (this.zzc == null) {
            zzbza.zzj("Failed to get internal reporting info generator in recordClick.");
        }
        try {
            this.zzc.zzg(list, new sb.b(this.zza), new zzbrx(this, list));
        } catch (RemoteException e4) {
            zzbza.zzg("RemoteException recording click: ".concat(e4.toString()));
        }
    }

    public final void zzb(List list) {
        if (list == null || list.isEmpty()) {
            zzbza.zzj("No impression urls were passed to recordImpression");
            return;
        }
        zzbxr zzbxrVar = this.zzc;
        if (zzbxrVar == null) {
            zzbza.zzj("Failed to get internal reporting info generator from recordImpression.");
            return;
        }
        try {
            zzbxrVar.zzh(list, new sb.b(this.zza), new zzbrw(this, list));
        } catch (RemoteException e4) {
            zzbza.zzg("RemoteException recording impression urls: ".concat(e4.toString()));
        }
    }

    public final void zzc(MotionEvent motionEvent) {
        zzbxr zzbxrVar = this.zzc;
        if (zzbxrVar == null) {
            zzbza.zze("Failed to get internal reporting info generator.");
            return;
        }
        try {
            zzbxrVar.zzj(new sb.b(motionEvent));
        } catch (RemoteException unused) {
            zzbza.zzg("Failed to call remote method.");
        }
    }

    public final void zzd(Uri uri, eb.c cVar) {
        zzbxr zzbxrVar = this.zzc;
        zzbxrVar.getClass();
        try {
            zzbxrVar.zzk(new ArrayList(Arrays.asList(uri)), new sb.b(this.zza), new zzbrv(this, cVar));
        } catch (RemoteException e4) {
            "Internal error: ".concat(e4.toString());
            throw null;
        }
    }

    public final void zze(List list, eb.d dVar) {
        zzbxr zzbxrVar = this.zzc;
        zzbxrVar.getClass();
        try {
            zzbxrVar.zzl(list, new sb.b(this.zza), new zzbru(this, dVar));
        } catch (RemoteException e4) {
            "Internal error: ".concat(e4.toString());
            throw null;
        }
    }
}
