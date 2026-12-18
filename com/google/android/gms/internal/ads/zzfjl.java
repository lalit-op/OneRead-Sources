package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfjl {
    private static final Object zza = new Object();
    private final Context zzb;
    private final SharedPreferences zzc;
    private final String zzd;
    private final zzfis zze;
    private boolean zzf;

    public zzfjl(Context context, int i10, zzfis zzfisVar, boolean z10) {
        this.zzf = false;
        this.zzb = context;
        this.zzd = Integer.toString(i10 - 1);
        this.zzc = context.getSharedPreferences("pcvmspf", 0);
        this.zze = zzfisVar;
        this.zzf = z10;
    }

    private final File zze(String str) {
        return new File(new File(this.zzb.getDir("pccache", 0), this.zzd), str);
    }

    private static String zzf(zzasr zzasrVar) {
        zzast zzastVarZze = zzasu.zze();
        zzastVarZze.zze(zzasrVar.zzd().zzk());
        zzastVarZze.zza(zzasrVar.zzd().zzj());
        zzastVarZze.zzb(zzasrVar.zzd().zza());
        zzastVarZze.zzd(zzasrVar.zzd().zzd());
        zzastVarZze.zzc(zzasrVar.zzd().zzc());
        return a0.a.k(((zzasu) zzastVarZze.zzal()).zzax());
    }

    private final String zzg() {
        return "FBAMTD".concat(String.valueOf(this.zzd));
    }

    private final String zzh() {
        return "LATMTD".concat(String.valueOf(this.zzd));
    }

    private final void zzi(int i10, long j10) {
        zzfis zzfisVar = this.zze;
        if (zzfisVar != null) {
            zzfisVar.zza(i10, j10);
        }
    }

    private final void zzj(int i10, long j10, String str) {
        zzfis zzfisVar = this.zze;
        if (zzfisVar != null) {
            zzfisVar.zzb(i10, j10, str);
        }
    }

    private final zzasu zzk(int i10) {
        SharedPreferences sharedPreferences;
        String strZzg;
        int i11;
        if (i10 == 1) {
            sharedPreferences = this.zzc;
            strZzg = zzh();
        } else {
            sharedPreferences = this.zzc;
            strZzg = zzg();
        }
        String string = sharedPreferences.getString(strZzg, null);
        if (string == null) {
            return null;
        }
        try {
            return zzasu.zzi(zzgpe.zzv(a0.a.P(string)), this.zzf ? zzgpy.zza() : zzgpy.zzb());
        } catch (zzgqy unused) {
            return null;
        } catch (NullPointerException unused2) {
            i11 = 2029;
            zzi(i11, System.currentTimeMillis());
            return null;
        } catch (RuntimeException unused3) {
            i11 = 2032;
            zzi(i11, System.currentTimeMillis());
            return null;
        }
    }

    public final boolean zza(zzasr zzasrVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zza) {
            if (!zzfjf.zze(new File(zze(zzasrVar.zzd().zzk()), "pcbc"), zzasrVar.zze().zzE())) {
                zzi(4020, jCurrentTimeMillis);
                return false;
            }
            String strZzf = zzf(zzasrVar);
            SharedPreferences.Editor editorEdit = this.zzc.edit();
            editorEdit.putString(zzh(), strZzf);
            boolean zCommit = editorEdit.commit();
            if (zCommit) {
                zzi(5015, jCurrentTimeMillis);
            } else {
                zzi(4021, jCurrentTimeMillis);
            }
            return zCommit;
        }
    }

    public final boolean zzb(zzasr zzasrVar, zzfjk zzfjkVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zza) {
            zzasu zzasuVarZzk = zzk(1);
            String strZzk = zzasrVar.zzd().zzk();
            if (zzasuVarZzk != null && zzasuVarZzk.zzk().equals(strZzk)) {
                zzi(4014, jCurrentTimeMillis);
                return false;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            File fileZze = zze(strZzk);
            if (fileZze.exists()) {
                zzj(4023, jCurrentTimeMillis2, "d:" + (true != fileZze.isDirectory() ? "0" : "1") + ",f:" + (true != fileZze.isFile() ? "0" : "1"));
                zzi(4015, jCurrentTimeMillis2);
            } else if (!fileZze.mkdirs()) {
                zzj(4024, jCurrentTimeMillis2, "cw:".concat(true != fileZze.canWrite() ? "0" : "1"));
                zzi(4015, jCurrentTimeMillis2);
                return false;
            }
            File fileZze2 = zze(strZzk);
            File file = new File(fileZze2, "pcam.jar");
            File file2 = new File(fileZze2, "pcbc");
            if (!zzfjf.zze(file, zzasrVar.zzf().zzE())) {
                zzi(4016, jCurrentTimeMillis);
                return false;
            }
            if (!zzfjf.zze(file2, zzasrVar.zze().zzE())) {
                zzi(4017, jCurrentTimeMillis);
                return false;
            }
            if (zzfjkVar != null && !zzfjkVar.zza(file)) {
                zzi(4018, jCurrentTimeMillis);
                zzfjf.zzd(fileZze2);
                return false;
            }
            String strZzf = zzf(zzasrVar);
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            String string = this.zzc.getString(zzh(), null);
            SharedPreferences.Editor editorEdit = this.zzc.edit();
            editorEdit.putString(zzh(), strZzf);
            if (string != null) {
                editorEdit.putString(zzg(), string);
            }
            if (!editorEdit.commit()) {
                zzi(4019, jCurrentTimeMillis3);
                return false;
            }
            HashSet hashSet = new HashSet();
            zzasu zzasuVarZzk2 = zzk(1);
            if (zzasuVarZzk2 != null) {
                hashSet.add(zzasuVarZzk2.zzk());
            }
            zzasu zzasuVarZzk3 = zzk(2);
            if (zzasuVarZzk3 != null) {
                hashSet.add(zzasuVarZzk3.zzk());
            }
            for (File file3 : new File(this.zzb.getDir("pccache", 0), this.zzd).listFiles()) {
                if (!hashSet.contains(file3.getName())) {
                    zzfjf.zzd(file3);
                }
            }
            zzi(5014, jCurrentTimeMillis);
            return true;
        }
    }

    public final zzfjd zzc(int i10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zza) {
            zzasu zzasuVarZzk = zzk(1);
            if (zzasuVarZzk == null) {
                zzi(4022, jCurrentTimeMillis);
                return null;
            }
            File fileZze = zze(zzasuVarZzk.zzk());
            File file = new File(fileZze, "pcam.jar");
            if (!file.exists()) {
                file = new File(fileZze, "pcam");
            }
            File file2 = new File(fileZze, "pcbc");
            File file3 = new File(fileZze, "pcopt");
            zzi(5016, jCurrentTimeMillis);
            return new zzfjd(zzasuVarZzk, file, file2, file3);
        }
    }

    public final boolean zzd(int i10) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (zza) {
            zzasu zzasuVarZzk = zzk(1);
            if (zzasuVarZzk == null) {
                zzi(4025, jCurrentTimeMillis);
                return false;
            }
            File fileZze = zze(zzasuVarZzk.zzk());
            if (!new File(fileZze, "pcam.jar").exists()) {
                zzi(4026, jCurrentTimeMillis);
                return false;
            }
            if (new File(fileZze, "pcbc").exists()) {
                zzi(5019, jCurrentTimeMillis);
                return true;
            }
            zzi(4027, jCurrentTimeMillis);
            return false;
        }
    }
}
