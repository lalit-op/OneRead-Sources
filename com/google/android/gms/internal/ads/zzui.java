package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzui implements zzabb {
    private boolean zzA;
    private boolean zzB;
    private zzqa zzC;
    private final zzuc zza;
    private final zzpz zzd;
    private final zzpt zze;
    private zzuh zzf;
    private zzaf zzg;
    private int zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private boolean zzv;
    private zzaf zzy;
    private zzaf zzz;
    private final zzue zzb = new zzue();
    private int zzh = 1000;
    private int[] zzi = new int[1000];
    private long[] zzj = new long[1000];
    private long[] zzm = new long[1000];
    private int[] zzl = new int[1000];
    private int[] zzk = new int[1000];
    private zzaba[] zzn = new zzaba[1000];
    private final zzup zzc = new zzup(new zzdp() { // from class: com.google.android.gms.internal.ads.zzud
    });
    private long zzs = Long.MIN_VALUE;
    private long zzt = Long.MIN_VALUE;
    private long zzu = Long.MIN_VALUE;
    private boolean zzx = true;
    private boolean zzw = true;

    public zzui(zzwt zzwtVar, zzpz zzpzVar, zzpt zzptVar, byte[] bArr) {
        this.zzd = zzpzVar;
        this.zze = zzptVar;
        this.zza = new zzuc(zzwtVar, null);
    }

    private final int zzA(int i10) {
        int i11 = this.zzq + i10;
        int i12 = this.zzh;
        return i11 < i12 ? i11 : i11 - i12;
    }

    private final synchronized int zzB(zzjo zzjoVar, zzgr zzgrVar, boolean z10, boolean z11, zzue zzueVar) {
        zzgrVar.zzc = false;
        if (!zzJ()) {
            if (!z11 && !this.zzv) {
                zzaf zzafVar = this.zzz;
                if (zzafVar == null || (!z10 && zzafVar == this.zzg)) {
                    return -3;
                }
                zzG(zzafVar, zzjoVar);
                return -5;
            }
            zzgrVar.zzc(4);
            return -4;
        }
        zzaf zzafVar2 = ((zzug) this.zzc.zza(this.zzp + this.zzr)).zza;
        if (!z10 && zzafVar2 == this.zzg) {
            int iZzA = zzA(this.zzr);
            if (!zzK(iZzA)) {
                zzgrVar.zzc = true;
                return -3;
            }
            zzgrVar.zzc(this.zzl[iZzA]);
            long j10 = this.zzm[iZzA];
            zzgrVar.zzd = j10;
            if (j10 < this.zzs) {
                zzgrVar.zza(Integer.MIN_VALUE);
            }
            zzueVar.zza = this.zzk[iZzA];
            zzueVar.zzb = this.zzj[iZzA];
            zzueVar.zzc = this.zzn[iZzA];
            return -4;
        }
        zzG(zzafVar2, zzjoVar);
        return -5;
    }

    private final synchronized long zzC(long j10, boolean z10, boolean z11) {
        int i10;
        int i11 = this.zzo;
        if (i11 != 0) {
            long[] jArr = this.zzm;
            int i12 = this.zzq;
            if (j10 >= jArr[i12]) {
                if (z11 && (i10 = this.zzr) != i11) {
                    i11 = i10 + 1;
                }
                int iZzz = zzz(i12, i11, j10, false);
                if (iZzz == -1) {
                    return -1L;
                }
                return zzE(iZzz);
            }
        }
        return -1L;
    }

    private final synchronized long zzD() {
        int i10 = this.zzo;
        if (i10 == 0) {
            return -1L;
        }
        return zzE(i10);
    }

    private final long zzE(int i10) {
        long j10 = this.zzt;
        long jMax = Long.MIN_VALUE;
        if (i10 != 0) {
            int iZzA = zzA(i10 - 1);
            for (int i11 = 0; i11 < i10; i11++) {
                jMax = Math.max(jMax, this.zzm[iZzA]);
                if ((this.zzl[iZzA] & 1) != 0) {
                    break;
                }
                iZzA--;
                if (iZzA == -1) {
                    iZzA = this.zzh - 1;
                }
            }
        }
        this.zzt = Math.max(j10, jMax);
        this.zzo -= i10;
        int i12 = this.zzp + i10;
        this.zzp = i12;
        int i13 = this.zzq + i10;
        this.zzq = i13;
        int i14 = this.zzh;
        if (i13 >= i14) {
            this.zzq = i13 - i14;
        }
        int i15 = this.zzr - i10;
        this.zzr = i15;
        if (i15 < 0) {
            this.zzr = 0;
        }
        this.zzc.zze(i12);
        if (this.zzo != 0) {
            return this.zzj[this.zzq];
        }
        int i16 = this.zzq;
        if (i16 == 0) {
            i16 = this.zzh;
        }
        int i17 = i16 - 1;
        return this.zzj[i17] + ((long) this.zzk[i17]);
    }

    private final synchronized void zzF(long j10, int i10, long j11, int i11, zzaba zzabaVar) {
        int i12 = this.zzo;
        if (i12 > 0) {
            int iZzA = zzA(i12 - 1);
            zzdl.zzd(this.zzj[iZzA] + ((long) this.zzk[iZzA]) <= j11);
        }
        this.zzv = (536870912 & i10) != 0;
        this.zzu = Math.max(this.zzu, j10);
        int iZzA2 = zzA(this.zzo);
        this.zzm[iZzA2] = j10;
        this.zzj[iZzA2] = j11;
        this.zzk[iZzA2] = i11;
        this.zzl[iZzA2] = i10;
        this.zzn[iZzA2] = zzabaVar;
        this.zzi[iZzA2] = 0;
        if (this.zzc.zzf() || !((zzug) this.zzc.zzb()).zza.equals(this.zzz)) {
            zzpy zzpyVar = zzpy.zzb;
            zzup zzupVar = this.zzc;
            int i13 = this.zzp + this.zzo;
            zzaf zzafVar = this.zzz;
            zzafVar.getClass();
            zzupVar.zzc(i13, new zzug(zzafVar, zzpyVar, null));
        }
        int i14 = this.zzo + 1;
        this.zzo = i14;
        int i15 = this.zzh;
        if (i14 == i15) {
            int i16 = i15 + 1000;
            int[] iArr = new int[i16];
            long[] jArr = new long[i16];
            long[] jArr2 = new long[i16];
            int[] iArr2 = new int[i16];
            int[] iArr3 = new int[i16];
            zzaba[] zzabaVarArr = new zzaba[i16];
            int i17 = this.zzq;
            int i18 = i15 - i17;
            System.arraycopy(this.zzj, i17, jArr, 0, i18);
            System.arraycopy(this.zzm, this.zzq, jArr2, 0, i18);
            System.arraycopy(this.zzl, this.zzq, iArr2, 0, i18);
            System.arraycopy(this.zzk, this.zzq, iArr3, 0, i18);
            System.arraycopy(this.zzn, this.zzq, zzabaVarArr, 0, i18);
            System.arraycopy(this.zzi, this.zzq, iArr, 0, i18);
            int i19 = this.zzq;
            System.arraycopy(this.zzj, 0, jArr, i18, i19);
            System.arraycopy(this.zzm, 0, jArr2, i18, i19);
            System.arraycopy(this.zzl, 0, iArr2, i18, i19);
            System.arraycopy(this.zzk, 0, iArr3, i18, i19);
            System.arraycopy(this.zzn, 0, zzabaVarArr, i18, i19);
            System.arraycopy(this.zzi, 0, iArr, i18, i19);
            this.zzj = jArr;
            this.zzm = jArr2;
            this.zzl = iArr2;
            this.zzk = iArr3;
            this.zzn = zzabaVarArr;
            this.zzi = iArr;
            this.zzq = 0;
            this.zzh = i16;
        }
    }

    private final void zzG(zzaf zzafVar, zzjo zzjoVar) {
        zzaf zzafVar2 = this.zzg;
        boolean z10 = zzafVar2 == null;
        zzx zzxVar = z10 ? null : zzafVar2.zzp;
        this.zzg = zzafVar;
        zzx zzxVar2 = zzafVar.zzp;
        zzjoVar.zza = zzafVar.zzc(this.zzd.zza(zzafVar));
        zzjoVar.zzb = this.zzC;
        if (z10 || !zzew.zzU(zzxVar, zzxVar2)) {
            zzqa zzqaVar = zzafVar.zzp != null ? new zzqa(new zzpr(new zzqc(1), 6001)) : null;
            this.zzC = zzqaVar;
            zzjoVar.zzb = zzqaVar;
        }
    }

    private final void zzH() {
        if (this.zzC != null) {
            this.zzC = null;
            this.zzg = null;
        }
    }

    private final synchronized void zzI() {
        this.zzr = 0;
        this.zza.zzg();
    }

    private final boolean zzJ() {
        return this.zzr != this.zzo;
    }

    private final boolean zzK(int i10) {
        if (this.zzC != null) {
            return (this.zzl[i10] & 1073741824) != 0 ? false : false;
        }
        return true;
    }

    private final synchronized boolean zzL(zzaf zzafVar) {
        this.zzx = false;
        if (zzew.zzU(zzafVar, this.zzz)) {
            return false;
        }
        if (!this.zzc.zzf() && ((zzug) this.zzc.zzb()).zza.equals(zzafVar)) {
            zzafVar = ((zzug) this.zzc.zzb()).zza;
        }
        this.zzz = zzafVar;
        zzaf zzafVar2 = this.zzz;
        this.zzA = zzbt.zzf(zzafVar2.zzm, zzafVar2.zzj);
        this.zzB = false;
        return true;
    }

    public static /* synthetic */ void zzl(zzug zzugVar) {
        zzpy zzpyVar = zzugVar.zzb;
        int i10 = zzpx.zza;
    }

    private final int zzz(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.zzm[i10];
            if (j11 > j10) {
                break;
            }
            if (!z10 || (this.zzl[i10] & 1) != 0) {
                i12 = i13;
                if (j11 == j10) {
                    break;
                }
            }
            i10++;
            if (i10 == this.zzh) {
                i10 = 0;
            }
        }
        return i12;
    }

    public final int zza() {
        return this.zzp + this.zzr;
    }

    public final synchronized int zzb(long j10, boolean z10) {
        int i10 = this.zzr;
        int iZzA = zzA(i10);
        if (zzJ() && j10 >= this.zzm[iZzA]) {
            if (j10 > this.zzu && z10) {
                return this.zzo - i10;
            }
            int iZzz = zzz(iZzA, this.zzo - i10, j10, true);
            if (iZzz == -1) {
                return 0;
            }
            return iZzz;
        }
        return 0;
    }

    public final int zzc() {
        return this.zzp + this.zzo;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0034, code lost:
    
        if (r9 != 0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int zzd(com.google.android.gms.internal.ads.zzjo r9, com.google.android.gms.internal.ads.zzgr r10, int r11, boolean r12) {
        /*
            r8 = this;
            r0 = r11 & 2
            r1 = 1
            if (r0 == 0) goto L7
            r5 = 1
            goto L9
        L7:
            r0 = 0
            r5 = 0
        L9:
            com.google.android.gms.internal.ads.zzue r7 = r8.zzb
            r2 = r8
            r3 = r9
            r4 = r10
            r6 = r12
            int r9 = r2.zzB(r3, r4, r5, r6, r7)
            r12 = -4
            if (r9 != r12) goto L3e
            boolean r9 = r10.zzg()
            if (r9 != 0) goto L3d
            r9 = r11 & 1
            r11 = r11 & 4
            if (r11 != 0) goto L34
            if (r9 == 0) goto L2c
            com.google.android.gms.internal.ads.zzuc r9 = r8.zza
            com.google.android.gms.internal.ads.zzue r11 = r8.zzb
            r9.zzd(r10, r11)
            goto L3d
        L2c:
            com.google.android.gms.internal.ads.zzuc r9 = r8.zza
            com.google.android.gms.internal.ads.zzue r11 = r8.zzb
            r9.zze(r10, r11)
            goto L37
        L34:
            if (r9 == 0) goto L37
            goto L3d
        L37:
            int r9 = r8.zzr
            int r9 = r9 + r1
            r8.zzr = r9
            return r12
        L3d:
            r9 = -4
        L3e:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzui.zzd(com.google.android.gms.internal.ads.zzjo, com.google.android.gms.internal.ads.zzgr, int, boolean):int");
    }

    @Override // com.google.android.gms.internal.ads.zzabb
    public final /* synthetic */ int zze(zzr zzrVar, int i10, boolean z10) {
        return zzaaz.zza(this, zzrVar, i10, z10);
    }

    @Override // com.google.android.gms.internal.ads.zzabb
    public final int zzf(zzr zzrVar, int i10, boolean z10, int i11) {
        return this.zza.zza(zzrVar, i10, z10);
    }

    public final synchronized long zzg() {
        return this.zzu;
    }

    public final synchronized zzaf zzh() {
        if (this.zzx) {
            return null;
        }
        return this.zzz;
    }

    public final void zzi(long j10, boolean z10, boolean z11) {
        this.zza.zzc(zzC(j10, false, z11));
    }

    public final void zzj() {
        this.zza.zzc(zzD());
    }

    @Override // com.google.android.gms.internal.ads.zzabb
    public final void zzk(zzaf zzafVar) {
        this.zzy = zzafVar;
        boolean zZzL = zzL(zzafVar);
        zzuh zzuhVar = this.zzf;
        if (zzuhVar == null || !zZzL) {
            return;
        }
        zzuhVar.zzL(zzafVar);
    }

    public final void zzm() throws zzpr {
        zzqa zzqaVar = this.zzC;
        if (zzqaVar != null) {
            throw zzqaVar.zza();
        }
    }

    public final void zzn() {
        zzj();
        zzH();
    }

    public final void zzo() {
        zzp(true);
        zzH();
    }

    public final void zzp(boolean z10) {
        this.zza.zzf();
        this.zzo = 0;
        this.zzp = 0;
        this.zzq = 0;
        this.zzr = 0;
        this.zzw = true;
        this.zzs = Long.MIN_VALUE;
        this.zzt = Long.MIN_VALUE;
        this.zzu = Long.MIN_VALUE;
        this.zzv = false;
        this.zzc.zzd();
        if (z10) {
            this.zzy = null;
            this.zzz = null;
            this.zzx = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabb
    public final /* synthetic */ void zzq(zzen zzenVar, int i10) {
        zzaaz.zzb(this, zzenVar, i10);
    }

    @Override // com.google.android.gms.internal.ads.zzabb
    public final void zzr(zzen zzenVar, int i10, int i11) {
        this.zza.zzh(zzenVar, i10);
    }

    @Override // com.google.android.gms.internal.ads.zzabb
    public final void zzs(long j10, int i10, int i11, int i12, zzaba zzabaVar) {
        if (this.zzw) {
            if ((i10 & 1) == 0) {
                return;
            } else {
                this.zzw = false;
            }
        }
        if (this.zzA) {
            if (j10 < this.zzs) {
                return;
            }
            if ((i10 & 1) == 0) {
                if (!this.zzB) {
                    zzee.zze("SampleQueue", "Overriding unexpected non-sync sample for format: ".concat(String.valueOf(this.zzz)));
                    this.zzB = true;
                }
                i10 |= 1;
            }
        }
        zzF(j10, i10, (this.zza.zzb() - ((long) i11)) - ((long) i12), i11, zzabaVar);
    }

    public final void zzt(long j10) {
        this.zzs = j10;
    }

    public final void zzu(zzuh zzuhVar) {
        this.zzf = zzuhVar;
    }

    public final synchronized void zzv(int i10) {
        boolean z10 = false;
        if (i10 >= 0) {
            try {
                if (this.zzr + i10 <= this.zzo) {
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        zzdl.zzd(z10);
        this.zzr += i10;
    }

    public final synchronized boolean zzw() {
        return this.zzv;
    }

    public final synchronized boolean zzx(boolean z10) {
        boolean z11 = true;
        if (zzJ()) {
            if (((zzug) this.zzc.zza(this.zzp + this.zzr)).zza != this.zzg) {
                return true;
            }
            return zzK(zzA(this.zzr));
        }
        if (!z10 && !this.zzv) {
            zzaf zzafVar = this.zzz;
            if (zzafVar == null) {
                z11 = false;
            } else if (zzafVar == this.zzg) {
                return false;
            }
        }
        return z11;
    }

    public final synchronized boolean zzy(long j10, boolean z10) {
        zzI();
        int i10 = this.zzr;
        int iZzA = zzA(i10);
        if (!zzJ() || j10 < this.zzm[iZzA] || (j10 > this.zzu && !z10)) {
            return false;
        }
        int iZzz = zzz(iZzA, this.zzo - i10, j10, true);
        if (iZzz == -1) {
            return false;
        }
        this.zzs = j10;
        this.zzr += iZzz;
        return true;
    }
}
