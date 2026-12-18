package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import wa.u;

/* JADX INFO: loaded from: classes2.dex */
public final class zzarm extends zzasm {
    private static final zzasn zzi = new zzasn();
    private final Context zzj;

    public zzarm(zzaqx zzaqxVar, String str, String str2, zzamv zzamvVar, int i10, int i11, Context context, zzamo zzamoVar) {
        super(zzaqxVar, "zOES1C/X3KjGUl735PWTCIIeaiX8ogaBw1coqgLpdTjY6Symxbx5mbEMtlABs9zo", "hsHYBstzTMhc90xao/PTJuPT724yCZ6q03cV54fb+14=", zzamvVar, i10, 27);
        this.zzj = context;
    }

    private final String zzc() {
        try {
            if (this.zzb.zzl() != null) {
                this.zzb.zzl().get();
            }
            zzans zzansVarZzc = this.zzb.zzc();
            if (zzansVarZzc == null || !zzansVarZzc.zzaj()) {
                return null;
            }
            return zzansVarZzc.zzh();
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzasm
    public final void zza() {
        int i10;
        zzaoi zzaoiVar;
        AtomicReference atomicReferenceZza = zzi.zza(this.zzj.getPackageName());
        synchronized (atomicReferenceZza) {
            zzaoi zzaoiVar2 = (zzaoi) atomicReferenceZza.get();
            if (zzaoiVar2 == null || zzarb.zzg(zzaoiVar2.zza) || zzaoiVar2.zza.equals("E") || zzaoiVar2.zza.equals("0000000000000000000000000000000000000000000000000000000000000000")) {
                if (zzarb.zzg(null)) {
                    zzarb.zzg(null);
                    Boolean.FALSE.booleanValue();
                    i10 = 3;
                } else {
                    i10 = 5;
                }
                Boolean boolValueOf = Boolean.valueOf(i10 == 3);
                zzbaj zzbajVar = zzbar.zzca;
                u uVar = u.d;
                Boolean bool = (Boolean) uVar.f17802c.zzb(zzbajVar);
                String strZzb = ((Boolean) uVar.f17802c.zzb(zzbar.zzbZ)).booleanValue() ? zzb() : null;
                if (bool.booleanValue() && this.zzb.zzp() && zzarb.zzg(strZzb)) {
                    strZzb = zzc();
                }
                zzaoi zzaoiVar3 = new zzaoi((String) this.zzf.invoke(null, this.zzj, boolValueOf, strZzb));
                if (zzarb.zzg(zzaoiVar3.zza) || zzaoiVar3.zza.equals("E")) {
                    int i11 = i10 - 1;
                    if (i11 == 3) {
                        String strZzc = zzc();
                        if (!zzarb.zzg(strZzc)) {
                            zzaoiVar3.zza = strZzc;
                        }
                    } else if (i11 == 4) {
                        throw null;
                    }
                }
                atomicReferenceZza.set(zzaoiVar3);
            }
            zzaoiVar = (zzaoi) atomicReferenceZza.get();
        }
        synchronized (this.zze) {
            if (zzaoiVar != null) {
                this.zze.zzx(zzaoiVar.zza);
                this.zze.zzX(zzaoiVar.zzb);
                this.zze.zzZ(zzaoiVar.zzc);
                this.zze.zzi(zzaoiVar.zzd);
                this.zze.zzw(zzaoiVar.zze);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [com.google.android.gms.internal.ads.zzaso] */
    public final String zzb() {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            zzbaj zzbajVar = zzbar.zzcb;
            u uVar = u.d;
            byte[] bArrZzi = zzarb.zzi((String) uVar.f17802c.zzb(zzbajVar));
            ArrayList arrayList = new ArrayList();
            arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(bArrZzi)));
            if (!Build.TYPE.equals("user")) {
                arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(zzarb.zzi((String) uVar.f17802c.zzb(zzbar.zzcc)))));
            }
            Context context = this.zzj;
            String packageName = context.getPackageName();
            this.zzb.zzk();
            if (Build.VERSION.SDK_INT > 30 || Build.VERSION.CODENAME.equals("S")) {
                final zzfvc zzfvcVarZzf = zzfvc.zzf();
                context.getPackageManager().requestChecksums(packageName, false, 8, arrayList, new PackageManager.OnChecksumsReadyListener() { // from class: com.google.android.gms.internal.ads.zzaso
                    @Override // android.content.pm.PackageManager.OnChecksumsReadyListener
                    public final void onChecksumsReady(List list) {
                        zzfvc zzfvcVar = zzfvcVarZzf;
                        if (list == null) {
                            zzfvcVar.zzd(null);
                            return;
                        }
                        try {
                            int size = list.size();
                            for (int i10 = 0; i10 < size; i10++) {
                                ApkChecksum apkChecksum = (ApkChecksum) list.get(i10);
                                if (apkChecksum.getType() == 8) {
                                    zzfvcVar.zzd(zzarb.zzc(apkChecksum.getValue()));
                                    return;
                                }
                            }
                            zzfvcVar.zzd(null);
                        } catch (Throwable unused) {
                            zzfvcVar.zzd(null);
                        }
                    }
                });
                return (String) zzfvcVarZzf.get();
            }
        } catch (PackageManager.NameNotFoundException | InterruptedException | NoClassDefFoundError | CertificateEncodingException | CertificateException | ExecutionException unused) {
        }
        return null;
    }
}
