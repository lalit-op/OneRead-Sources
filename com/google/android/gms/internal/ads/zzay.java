package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class zzay {
    public final Uri zza;
    public final List zze;
    public final zzfqk zzg;

    @Deprecated
    public final List zzh;
    public final Object zzi;
    public final String zzb = null;
    public final zzas zzc = null;
    public final zzai zzd = null;
    public final String zzf = null;

    public /* synthetic */ zzay(Uri uri, String str, zzas zzasVar, zzai zzaiVar, List list, String str2, zzfqk zzfqkVar, Object obj, zzax zzaxVar) {
        this.zza = uri;
        this.zze = list;
        this.zzg = zzfqkVar;
        zzfqh zzfqhVarZzi = zzfqk.zzi();
        if (zzfqkVar.size() > 0) {
            throw null;
        }
        this.zzh = zzfqhVarZzi.zzi();
        this.zzi = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzay)) {
            return false;
        }
        zzay zzayVar = (zzay) obj;
        return this.zza.equals(zzayVar.zza) && zzew.zzU(null, null) && zzew.zzU(null, null) && zzew.zzU(null, null) && this.zze.equals(zzayVar.zze) && zzew.zzU(null, null) && this.zzg.equals(zzayVar.zzg) && zzew.zzU(null, null);
    }

    public final int hashCode() {
        return (((this.zze.hashCode() + (this.zza.hashCode() * 923521)) * 961) + this.zzg.hashCode()) * 31;
    }
}
