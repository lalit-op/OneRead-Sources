package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfje {
    final File zza;
    private final File zzb;
    private final SharedPreferences zzc;
    private final int zzd;

    public zzfje(Context context, int i10) {
        this.zzc = context.getSharedPreferences("pcvmspf", 0);
        File dir = context.getDir("pccache", 0);
        zzfjf.zza(dir, false);
        this.zzb = dir;
        File dir2 = context.getDir("tmppccache", 0);
        zzfjf.zza(dir2, true);
        this.zza = dir2;
        this.zzd = i10;
    }

    private final File zzd() {
        File file = new File(this.zzb, Integer.toString(this.zzd - 1));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    private final String zze() {
        return alldocumentreader.office.viewer.filereader.utils.d.b("FBAMTD", this.zzd - 1);
    }

    private final String zzf() {
        return alldocumentreader.office.viewer.filereader.utils.d.b("LATMTD", this.zzd - 1);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0087  */
    public final boolean zza(zzasr zzasrVar, zzfjk zzfjkVar) {
        boolean z10;
        String strZzk = zzasrVar.zzd().zzk();
        byte[] bArrZzE = zzasrVar.zzf().zzE();
        byte[] bArrZzE2 = zzasrVar.zze().zzE();
        if (!TextUtils.isEmpty(strZzk) && bArrZzE2 != null && bArrZzE2.length != 0) {
            zzfjf.zzd(this.zza);
            this.zza.mkdirs();
            zzfjf.zzc(strZzk, this.zza).mkdirs();
            File fileZzb = zzfjf.zzb(strZzk, "pcam.jar", this.zza);
            if ((bArrZzE == null || bArrZzE.length <= 0 || zzfjf.zze(fileZzb, bArrZzE)) && zzfjf.zze(zzfjf.zzb(strZzk, "pcbc", this.zza), bArrZzE2)) {
                File fileZzb2 = zzfjf.zzb(zzasrVar.zzd().zzk(), "pcam.jar", this.zza);
                if (fileZzb2.exists() && zzfjkVar != null && !zzfjkVar.zza(fileZzb2)) {
                    return false;
                }
                String strZzk2 = zzasrVar.zzd().zzk();
                if (TextUtils.isEmpty(strZzk2)) {
                    z10 = false;
                } else {
                    File fileZzb3 = zzfjf.zzb(strZzk2, "pcam.jar", this.zza);
                    File fileZzb4 = zzfjf.zzb(strZzk2, "pcbc", this.zza);
                    File fileZzb5 = zzfjf.zzb(strZzk2, "pcam.jar", zzd());
                    File fileZzb6 = zzfjf.zzb(strZzk2, "pcbc", zzd());
                    if ((!fileZzb3.exists() || fileZzb3.renameTo(fileZzb5)) && fileZzb4.exists() && fileZzb4.renameTo(fileZzb6)) {
                        zzast zzastVarZze = zzasu.zze();
                        zzastVarZze.zze(zzasrVar.zzd().zzk());
                        zzastVarZze.zza(zzasrVar.zzd().zzj());
                        zzastVarZze.zzb(zzasrVar.zzd().zza());
                        zzastVarZze.zzd(zzasrVar.zzd().zzd());
                        zzastVarZze.zzc(zzasrVar.zzd().zzc());
                        zzasu zzasuVar = (zzasu) zzastVarZze.zzal();
                        zzasu zzasuVarZzb = zzb(1);
                        SharedPreferences.Editor editorEdit = this.zzc.edit();
                        if (zzasuVarZzb != null && !zzasuVar.zzk().equals(zzasuVarZzb.zzk())) {
                            editorEdit.putString(zze(), a0.a.k(zzasuVarZzb.zzax()));
                        }
                        editorEdit.putString(zzf(), a0.a.k(zzasuVar.zzax()));
                        if (editorEdit.commit()) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                }
                HashSet hashSet = new HashSet();
                zzasu zzasuVarZzb2 = zzb(1);
                if (zzasuVarZzb2 != null) {
                    hashSet.add(zzasuVarZzb2.zzk());
                }
                zzasu zzasuVarZzb3 = zzb(2);
                if (zzasuVarZzb3 != null) {
                    hashSet.add(zzasuVarZzb3.zzk());
                }
                for (File file : zzd().listFiles()) {
                    String name = file.getName();
                    if (!hashSet.contains(name)) {
                        zzfjf.zzd(zzfjf.zzc(name, zzd()));
                    }
                }
                return z10;
            }
        }
        return false;
    }

    public final zzasu zzb(int i10) {
        SharedPreferences sharedPreferences;
        String strZze;
        if (i10 == 1) {
            sharedPreferences = this.zzc;
            strZze = zzf();
        } else {
            sharedPreferences = this.zzc;
            strZze = zze();
        }
        String string = sharedPreferences.getString(strZze, null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            zzasu zzasuVarZzh = zzasu.zzh(zzgpe.zzv(a0.a.P(string)));
            String strZzk = zzasuVarZzh.zzk();
            File fileZzb = zzfjf.zzb(strZzk, "pcam.jar", zzd());
            if (!fileZzb.exists()) {
                fileZzb = zzfjf.zzb(strZzk, "pcam", zzd());
            }
            File fileZzb2 = zzfjf.zzb(strZzk, "pcbc", zzd());
            if (fileZzb.exists() && fileZzb2.exists()) {
                return zzasuVarZzh;
            }
            return null;
        } catch (zzgqy unused) {
        }
    }

    public final zzfjd zzc(int i10) {
        zzasu zzasuVarZzb = zzb(1);
        if (zzasuVarZzb == null) {
            return null;
        }
        String strZzk = zzasuVarZzb.zzk();
        File fileZzb = zzfjf.zzb(strZzk, "pcam.jar", zzd());
        if (!fileZzb.exists()) {
            fileZzb = zzfjf.zzb(strZzk, "pcam", zzd());
        }
        return new zzfjd(zzasuVarZzb, fileZzb, zzfjf.zzb(strZzk, "pcbc", zzd()), zzfjf.zzb(strZzk, "pcopt", zzd()));
    }
}
