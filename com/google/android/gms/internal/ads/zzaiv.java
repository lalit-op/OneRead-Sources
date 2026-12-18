package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaiv implements zzzu {
    public static final zzaab zza = new zzaab() { // from class: com.google.android.gms.internal.ads.zzais
        @Override // com.google.android.gms.internal.ads.zzaab
        public final zzzu[] zza() {
            return new zzzu[]{new zzaiv(0)};
        }

        @Override // com.google.android.gms.internal.ads.zzaab
        public final /* synthetic */ zzzu[] zzb(Uri uri, Map map) {
            return zzaaa.zza(this, uri, map);
        }
    };
    private final List zzb;
    private final zzen zzc;
    private final SparseIntArray zzd;
    private final zzaiy zze;
    private final SparseArray zzf;
    private final SparseBooleanArray zzg;
    private final SparseBooleanArray zzh;
    private final zzair zzi;
    private zzaiq zzj;
    private zzzx zzk;
    private int zzl;
    private boolean zzm;
    private boolean zzn;
    private boolean zzo;
    private int zzp;
    private int zzq;

    public zzaiv() {
        this(0);
    }

    public zzaiv(int i10) {
        this(1, new zzeu(0L), new zzahk(0), 112800);
    }

    public zzaiv(int i10, zzeu zzeuVar, zzaiy zzaiyVar, int i11) {
        this.zze = zzaiyVar;
        this.zzb = Collections.singletonList(zzeuVar);
        this.zzc = new zzen(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.zzg = sparseBooleanArray;
        this.zzh = new SparseBooleanArray();
        SparseArray sparseArray = new SparseArray();
        this.zzf = sparseArray;
        this.zzd = new SparseIntArray();
        this.zzi = new zzair(112800);
        this.zzk = zzzx.zza;
        this.zzq = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i12 = 0; i12 < size; i12++) {
            this.zzf.put(sparseArray2.keyAt(i12), (zzaja) sparseArray2.valueAt(i12));
        }
        this.zzf.put(0, new zzain(new zzait(this)));
    }

    /* JADX WARN: Code duplicated, block: B:86:0x018c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    @Override // com.google.android.gms.internal.ads.zzzu
    public final int zza(zzzv zzzvVar, zzaau zzaauVar) {
        ?? r3;
        long j10;
        boolean z10;
        long jZzd = zzzvVar.zzd();
        if (this.zzm) {
            if (jZzd != -1) {
                zzair zzairVar = this.zzi;
                if (!zzairVar.zzd()) {
                    return zzairVar.zza(zzzvVar, zzaauVar, this.zzq);
                }
            }
            if (this.zzn) {
                j10 = 0;
            } else {
                this.zzn = true;
                zzair zzairVar2 = this.zzi;
                if (zzairVar2.zzb() != -9223372036854775807L) {
                    j10 = 0;
                    zzaiq zzaiqVar = new zzaiq(zzairVar2.zzc(), zzairVar2.zzb(), jZzd, this.zzq, 112800);
                    this.zzj = zzaiqVar;
                    this.zzk.zzN(zzaiqVar.zzb());
                } else {
                    j10 = 0;
                    this.zzk.zzN(new zzaaw(zzairVar2.zzb(), 0L));
                }
            }
            if (this.zzo) {
                z10 = false;
                this.zzo = false;
                zzc(j10, j10);
                if (zzzvVar.zzf() != j10) {
                    zzaauVar.zza = j10;
                    return 1;
                }
            } else {
                z10 = false;
            }
            zzaiq zzaiqVar2 = this.zzj;
            r3 = z10;
            if (zzaiqVar2 != null) {
                r3 = z10;
                if (zzaiqVar2.zze()) {
                    return zzaiqVar2.zza(zzzvVar, zzaauVar);
                }
            }
        } else {
            r3 = 0;
        }
        zzen zzenVar = this.zzc;
        byte[] bArrZzH = zzenVar.zzH();
        if (9400 - zzenVar.zzc() < 188) {
            int iZza = zzenVar.zza();
            if (iZza > 0) {
                System.arraycopy(bArrZzH, zzenVar.zzc(), bArrZzH, r3, iZza);
            }
            this.zzc.zzD(bArrZzH, iZza);
        }
        while (true) {
            zzen zzenVar2 = this.zzc;
            if (zzenVar2.zza() >= 188) {
                int iZzc = zzenVar2.zzc();
                int iZzd = zzenVar2.zzd();
                int iZza2 = zzajb.zza(zzenVar2.zzH(), iZzc, iZzd);
                this.zzc.zzF(iZza2);
                int i10 = iZza2 + 188;
                if (i10 > iZzd) {
                    this.zzp = (iZza2 - iZzc) + this.zzp;
                } else {
                    this.zzp = r3;
                }
                zzen zzenVar3 = this.zzc;
                int iZzd2 = zzenVar3.zzd();
                if (i10 > iZzd2) {
                    return r3;
                }
                int iZze = zzenVar3.zze();
                if ((8388608 & iZze) == 0) {
                    int i11 = (4194304 & iZze) != 0 ? 1 : 0;
                    int i12 = iZze & 32;
                    int i13 = (iZze >> 8) & 8191;
                    zzaja zzajaVar = (iZze & 16) != 0 ? (zzaja) this.zzf.get(i13) : null;
                    if (zzajaVar != null) {
                        int i14 = iZze & 15;
                        int i15 = this.zzd.get(i13, i14 - 1);
                        this.zzd.put(i13, i14);
                        if (i15 != i14) {
                            if (i14 != ((i15 + 1) & 15)) {
                                zzajaVar.zzc();
                            }
                            if (i12 != 0) {
                                int iZzk = this.zzc.zzk();
                                i11 |= (this.zzc.zzk() & 64) != 0 ? 2 : 0;
                                this.zzc.zzG(iZzk - 1);
                            }
                            boolean z11 = this.zzm;
                            if (z11 || !this.zzh.get(i13, r3)) {
                                this.zzc.zzE(i10);
                                zzajaVar.zza(this.zzc, i11);
                                this.zzc.zzE(iZzd2);
                                if (!z11) {
                                    if (this.zzm && jZzd != -1) {
                                        this.zzo = true;
                                    }
                                }
                            } else if (this.zzm) {
                                this.zzo = true;
                            }
                        }
                    }
                }
                this.zzc.zzF(i10);
                return r3;
            }
            int iZzd3 = zzenVar2.zzd();
            int iZza3 = zzzvVar.zza(bArrZzH, iZzd3, 9400 - iZzd3);
            if (iZza3 == -1) {
                return -1;
            }
            this.zzc.zzE(iZzd3 + iZza3);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzb(zzzx zzzxVar) {
        this.zzk = zzzxVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    @Override // com.google.android.gms.internal.ads.zzzu
    public final void zzc(long j10, long j11) {
        zzaiq zzaiqVar;
        int size = this.zzb.size();
        for (int i10 = 0; i10 < size; i10++) {
            zzeu zzeuVar = (zzeu) this.zzb.get(i10);
            if (zzeuVar.zze() != -9223372036854775807L) {
                long jZzc = zzeuVar.zzc();
                if (jZzc != -9223372036854775807L && jZzc != 0 && jZzc != j11) {
                    zzeuVar.zzf(j11);
                }
            } else {
                zzeuVar.zzf(j11);
            }
        }
        if (j11 != 0 && (zzaiqVar = this.zzj) != null) {
            zzaiqVar.zzd(j11);
        }
        this.zzc.zzC(0);
        this.zzd.clear();
        for (int i11 = 0; i11 < this.zzf.size(); i11++) {
            ((zzaja) this.zzf.valueAt(i11)).zzc();
        }
        this.zzp = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzzu
    public final boolean zzd(zzzv zzzvVar) throws EOFException, InterruptedIOException {
        byte[] bArrZzH = this.zzc.zzH();
        zzzk zzzkVar = (zzzk) zzzvVar;
        zzzkVar.zzm(bArrZzH, 0, 940, false);
        for (int i10 = 0; i10 < 188; i10++) {
            int i11 = 0;
            while (true) {
                if (i11 >= 5) {
                    zzzkVar.zzo(i10, false);
                    return true;
                }
                if (bArrZzH[(i11 * 188) + i10] != 71) {
                    break;
                }
                i11++;
            }
        }
        return false;
    }
}
