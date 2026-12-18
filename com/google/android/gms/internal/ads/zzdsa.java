package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdsa {
    private final zzdrk zza;
    private final zzdna zzb;
    private final Object zzc = new Object();
    private final List zzd = new ArrayList();
    private boolean zze;

    public zzdsa(zzdrk zzdrkVar, zzdna zzdnaVar) {
        this.zza = zzdrkVar;
        this.zzb = zzdnaVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzd(List list) {
        zzdmz zzdmzVarZza;
        zzdmz zzdmzVarZza2;
        zzbpq zzbpqVar;
        synchronized (this.zzc) {
            try {
                if (this.zze) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    zzbjl zzbjlVar = (zzbjl) it.next();
                    zzbaj zzbajVar = zzbar.zziz;
                    u uVar = u.d;
                    String string = (!((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue() || (zzdmzVarZza2 = this.zzb.zza(zzbjlVar.zza)) == null || (zzbpqVar = zzdmzVarZza2.zzc) == null) ? "" : zzbpqVar.toString();
                    boolean z10 = ((Boolean) uVar.f17802c.zzb(zzbar.zziA)).booleanValue() && (zzdmzVarZza = this.zzb.zza(zzbjlVar.zza)) != null && zzdmzVarZza.zzd;
                    List list2 = this.zzd;
                    String str = zzbjlVar.zza;
                    list2.add(new zzdrz(str, string, this.zzb.zzc(str), zzbjlVar.zzb ? 1 : 0, zzbjlVar.zzd, zzbjlVar.zzc, z10));
                }
                this.zze = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final JSONArray zza() {
        JSONArray jSONArray = new JSONArray();
        synchronized (this.zzc) {
            if (!this.zze) {
                if (!this.zza.zzt()) {
                    zzc();
                    return jSONArray;
                }
                zzd(this.zza.zzg());
            }
            Iterator it = this.zzd.iterator();
            while (it.hasNext()) {
                jSONArray.put(((zzdrz) it.next()).zza());
            }
            return jSONArray;
        }
    }

    public final void zzc() {
        this.zza.zzs(new zzdry(this));
    }
}
