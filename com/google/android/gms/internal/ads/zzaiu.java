package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzaiu implements zzaim {
    final /* synthetic */ zzaiv zza;
    private final zzem zzb = new zzem(new byte[5], 5);
    private final SparseArray zzc = new SparseArray();
    private final SparseIntArray zzd = new SparseIntArray();
    private final int zze;

    public zzaiu(zzaiv zzaivVar, int i10) {
        this.zza = zzaivVar;
        this.zze = i10;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:35:0x0105  */
    /* JADX WARN: Code duplicated, block: B:41:0x011b  */
    @Override // com.google.android.gms.internal.ads.zzaim
    public final void zza(zzen zzenVar) {
        zzeu zzeuVar;
        int i10;
        int i11;
        if (zzenVar.zzk() != 2) {
            return;
        }
        zzeu zzeuVar2 = (zzeu) this.zza.zzb.get(0);
        if ((zzenVar.zzk() & 128) == 0) {
            return;
        }
        zzenVar.zzG(1);
        int iZzo = zzenVar.zzo();
        int i12 = 3;
        zzenVar.zzG(3);
        zzenVar.zzA(this.zzb, 2);
        this.zzb.zzl(3);
        int i13 = 13;
        this.zza.zzq = this.zzb.zzd(13);
        zzenVar.zzA(this.zzb, 2);
        int i14 = 4;
        this.zzb.zzl(4);
        int i15 = 12;
        zzenVar.zzG(this.zzb.zzd(12));
        this.zzc.clear();
        this.zzd.clear();
        int iZza = zzenVar.zza();
        while (iZza > 0) {
            int i16 = 5;
            zzenVar.zzA(this.zzb, 5);
            int iZzd = this.zzb.zzd(8);
            this.zzb.zzl(i12);
            int iZzd2 = this.zzb.zzd(i13);
            this.zzb.zzl(i14);
            int iZzd3 = this.zzb.zzd(i15);
            int iZzc = zzenVar.zzc();
            int i17 = iZzc + iZzd3;
            ArrayList arrayList = null;
            String strTrim = null;
            int i18 = -1;
            while (zzenVar.zzc() < i17) {
                int iZzk = zzenVar.zzk();
                int iZzc2 = zzenVar.zzc() + zzenVar.zzk();
                if (iZzc2 > i17) {
                    break;
                }
                if (iZzk == i16) {
                    long jZzs = zzenVar.zzs();
                    if (jZzs == 1094921523) {
                        zzeuVar2 = zzeuVar2;
                        i11 = iZzo;
                        i18 = 129;
                    } else if (jZzs == 1161904947) {
                        zzeuVar2 = zzeuVar2;
                        i11 = iZzo;
                        i18 = ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS;
                    } else if (jZzs == 1094921524) {
                        zzeuVar2 = zzeuVar2;
                        i11 = iZzo;
                        i18 = ShapeTypes.ACTION_BUTTON_MOVIE;
                    } else if (jZzs == 1212503619) {
                        zzeuVar2 = zzeuVar2;
                        i11 = iZzo;
                        i18 = 36;
                    } else {
                        i11 = iZzo;
                    }
                } else if (iZzk == 106) {
                    zzeuVar2 = zzeuVar2;
                    i11 = iZzo;
                    i18 = 129;
                } else if (iZzk == 122) {
                    zzeuVar2 = zzeuVar2;
                    i11 = iZzo;
                    i18 = ShapeTypes.FLOW_CHART_PREDEFINED_PROCESS;
                } else if (iZzk == 127) {
                    if (zzenVar.zzk() == 21) {
                        zzeuVar2 = zzeuVar2;
                        i11 = iZzo;
                        i18 = ShapeTypes.ACTION_BUTTON_MOVIE;
                    } else {
                        i11 = iZzo;
                    }
                } else if (iZzk == 123) {
                    zzeuVar2 = zzeuVar2;
                    i11 = iZzo;
                    i18 = ShapeTypes.FLOW_CHART_MULTIDOCUMENT;
                } else if (iZzk == 10) {
                    strTrim = zzenVar.zzx(i12, zzfnh.zzc).trim();
                    i11 = iZzo;
                } else if (iZzk == 89) {
                    ArrayList arrayList2 = new ArrayList();
                    while (zzenVar.zzc() < iZzc2) {
                        String strTrim2 = zzenVar.zzx(i12, zzfnh.zzc).trim();
                        int iZzk2 = zzenVar.zzk();
                        zzeu zzeuVar3 = zzeuVar2;
                        byte[] bArr = new byte[4];
                        zzenVar.zzB(bArr, 0, 4);
                        arrayList2.add(new zzaiw(strTrim2, iZzk2, bArr));
                        zzeuVar2 = zzeuVar3;
                        iZzo = iZzo;
                        i12 = 3;
                    }
                    zzeuVar2 = zzeuVar2;
                    i11 = iZzo;
                    arrayList = arrayList2;
                    i18 = 89;
                } else {
                    zzeuVar2 = zzeuVar2;
                    i11 = iZzo;
                    if (iZzk == 111) {
                        i18 = 257;
                    }
                }
                zzenVar.zzG(iZzc2 - zzenVar.zzc());
                zzeuVar2 = zzeuVar2;
                iZzo = i11;
                i12 = 3;
                i16 = 5;
            }
            zzeu zzeuVar4 = zzeuVar2;
            int i19 = iZzo;
            zzenVar.zzF(i17);
            zzaix zzaixVar = new zzaix(i18, strTrim, arrayList, Arrays.copyOfRange(zzenVar.zzH(), iZzc, i17));
            if (iZzd == 6 || iZzd == 5) {
                iZzd = zzaixVar.zza;
            }
            iZza -= iZzd3 + 5;
            if (!this.zza.zzg.get(iZzd2)) {
                zzaja zzajaVarZza = this.zza.zze.zza(iZzd, zzaixVar);
                this.zzd.put(iZzd2, iZzd2);
                this.zzc.put(iZzd2, zzajaVarZza);
            }
            zzeuVar2 = zzeuVar4;
            iZzo = i19;
            i12 = 3;
            i14 = 4;
            i15 = 12;
            i13 = 13;
        }
        zzeu zzeuVar5 = zzeuVar2;
        int i20 = iZzo;
        int size = this.zzd.size();
        int i21 = 0;
        while (i21 < size) {
            int iKeyAt = this.zzd.keyAt(i21);
            int iValueAt = this.zzd.valueAt(i21);
            this.zza.zzg.put(iKeyAt, true);
            this.zza.zzh.put(iValueAt, true);
            zzaja zzajaVar = (zzaja) this.zzc.valueAt(i21);
            if (zzajaVar != null) {
                zzzx zzzxVar = this.zza.zzk;
                i10 = i20;
                zzaiz zzaizVar = new zzaiz(i10, iKeyAt, 8192);
                zzeuVar = zzeuVar5;
                zzajaVar.zzb(zzeuVar, zzzxVar, zzaizVar);
                this.zza.zzf.put(iValueAt, zzajaVar);
            } else {
                zzeuVar = zzeuVar5;
                i10 = i20;
            }
            i21++;
            zzeuVar5 = zzeuVar;
            i20 = i10;
        }
        this.zza.zzf.remove(this.zze);
        this.zza.zzl = 0;
        zzaiv zzaivVar = this.zza;
        if (zzaivVar.zzl == 0) {
            zzaivVar.zzk.zzC();
            this.zza.zzm = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaim
    public final void zzb(zzeu zzeuVar, zzzx zzzxVar, zzaiz zzaizVar) {
    }
}
