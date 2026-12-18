package com.google.android.gms.internal.ads;

import android.os.Environment;
import android.os.SystemClock;
import android.util.Base64;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.annotation.concurrent.GuardedBy;
import va.q;
import wa.u;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzawe {
    private final zzawk zza;

    @GuardedBy("this")
    private final zzaxt zzb;
    private final boolean zzc;

    private zzawe() {
        this.zzb = zzaxu.zzd();
        this.zzc = false;
        this.zza = new zzawk();
    }

    public zzawe(zzawk zzawkVar) {
        this.zzb = zzaxu.zzd();
        this.zza = zzawkVar;
        this.zzc = ((Boolean) u.d.f17802c.zzb(zzbar.zzew)).booleanValue();
    }

    public static zzawe zza() {
        return new zzawe();
    }

    private final synchronized String zzd(int i10) {
        q.B.f17166j.getClass();
        return String.format("id=%s,timestamp=%s,event=%s,data=%s\n", this.zzb.zzk(), Long.valueOf(SystemClock.elapsedRealtime()), Integer.valueOf(i10 - 1), Base64.encodeToString(((zzaxu) this.zzb.zzal()).zzax(), 3));
    }

    private final synchronized void zze(int i10) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(externalStorageDirectory, "clearcut_events.txt"), true);
            try {
                try {
                    fileOutputStream.write(zzd(i10).getBytes());
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused) {
                        x0.a("Could not close Clearcut output stream.");
                    }
                } catch (IOException unused2) {
                    x0.a("Could not write Clearcut to file.");
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused3) {
                        x0.a("Could not close Clearcut output stream.");
                    }
                }
            } catch (Throwable th2) {
                try {
                    fileOutputStream.close();
                } catch (IOException unused4) {
                    x0.a("Could not close Clearcut output stream.");
                }
                throw th2;
            }
        } catch (FileNotFoundException unused5) {
            x0.a("Could not find file for Clearcut");
        }
    }

    private final synchronized void zzf(int i10) {
        zzaxt zzaxtVar = this.zzb;
        zzaxtVar.zzd();
        List listZzb = zzbar.zzb();
        ArrayList arrayList = new ArrayList();
        Iterator it = listZzb.iterator();
        while (it.hasNext()) {
            for (String str : ((String) it.next()).split(",")) {
                try {
                    arrayList.add(Long.valueOf(str));
                } catch (NumberFormatException unused) {
                    x0.a("Experiment ID is not a number");
                }
            }
        }
        zzaxtVar.zzc(arrayList);
        zzawj zzawjVar = new zzawj(this.zza, ((zzaxu) this.zzb.zzal()).zzax(), null);
        int i11 = i10 - 1;
        zzawjVar.zza(i11);
        zzawjVar.zzc();
        x0.a("Logging Event with event code : ".concat(String.valueOf(Integer.toString(i11, 10))));
    }

    public final synchronized void zzb(zzawd zzawdVar) {
        if (this.zzc) {
            try {
                zzawdVar.zza(this.zzb);
            } catch (NullPointerException e4) {
                q.B.f17163g.zzu(e4, "AdMobClearcutLogger.modify");
            }
        }
    }

    public final synchronized void zzc(int i10) {
        if (this.zzc) {
            if (((Boolean) u.d.f17802c.zzb(zzbar.zzex)).booleanValue()) {
                zze(i10);
            } else {
                zzf(i10);
            }
        }
    }
}
