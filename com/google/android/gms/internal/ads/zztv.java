package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Handler;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes2.dex */
final class zztv implements zzsq, zzzx, zzwy, zzxd, zzuh {
    private static final Map zzb;
    private static final zzaf zzc;
    private boolean zzA;
    private boolean zzC;
    private boolean zzD;
    private int zzE;
    private boolean zzF;
    private long zzG;
    private boolean zzI;
    private int zzJ;
    private boolean zzK;
    private boolean zzL;
    private final zzwx zzM;
    private final zzwt zzN;
    private final Uri zzd;
    private final zzfg zze;
    private final zzpz zzf;
    private final zztb zzg;
    private final zzpt zzh;
    private final zztr zzi;
    private final long zzj;
    private final zztl zzl;
    private zzsp zzq;
    private zzacy zzr;
    private boolean zzu;
    private boolean zzv;
    private boolean zzw;
    private zztu zzx;
    private zzaax zzy;
    private final zzxg zzk = new zzxg("ProgressiveMediaPeriod");
    private final zzdo zzm = new zzdo(zzdm.zza);
    private final Runnable zzn = new Runnable() { // from class: com.google.android.gms.internal.ads.zztm
        @Override // java.lang.Runnable
        public final void run() {
            this.zza.zzT();
        }
    };
    private final Runnable zzo = new Runnable() { // from class: com.google.android.gms.internal.ads.zztn
        @Override // java.lang.Runnable
        public final void run() {
            this.zza.zzD();
        }
    };
    private final Handler zzp = zzew.zzD(null);
    private zztt[] zzt = new zztt[0];
    private zzui[] zzs = new zzui[0];
    private long zzH = -9223372036854775807L;
    private long zzz = -9223372036854775807L;
    private int zzB = 1;

    static {
        HashMap map = new HashMap();
        map.put("Icy-MetaData", "1");
        zzb = Collections.unmodifiableMap(map);
        zzad zzadVar = new zzad();
        zzadVar.zzH("icy");
        zzadVar.zzS("application/x-icy");
        zzc = zzadVar.zzY();
    }

    public zztv(Uri uri, zzfg zzfgVar, zztl zztlVar, zzpz zzpzVar, zzpt zzptVar, zzwx zzwxVar, zztb zztbVar, zztr zztrVar, zzwt zzwtVar, String str, int i10, byte[] bArr) {
        this.zzd = uri;
        this.zze = zzfgVar;
        this.zzf = zzpzVar;
        this.zzh = zzptVar;
        this.zzM = zzwxVar;
        this.zzg = zztbVar;
        this.zzi = zztrVar;
        this.zzN = zzwtVar;
        this.zzj = i10;
        this.zzl = zztlVar;
    }

    public static /* bridge */ /* synthetic */ void zzB(final zztv zztvVar) {
        zztvVar.zzp.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzto
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzE();
            }
        });
    }

    private final int zzP() {
        int iZzc = 0;
        for (zzui zzuiVar : this.zzs) {
            iZzc += zzuiVar.zzc();
        }
        return iZzc;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0015  */
    private final long zzQ(boolean z10) {
        int i10 = 0;
        long jMax = Long.MIN_VALUE;
        while (true) {
            zzui[] zzuiVarArr = this.zzs;
            if (i10 >= zzuiVarArr.length) {
                return jMax;
            }
            if (z10) {
                jMax = Math.max(jMax, zzuiVarArr[i10].zzg());
            } else {
                zztu zztuVar = this.zzx;
                zztuVar.getClass();
                if (zztuVar.zzc[i10]) {
                    jMax = Math.max(jMax, zzuiVarArr[i10].zzg());
                }
            }
            i10++;
        }
    }

    private final zzabb zzR(zztt zzttVar) {
        int length = this.zzs.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (zzttVar.equals(this.zzt[i10])) {
                return this.zzs[i10];
            }
        }
        zzui zzuiVar = new zzui(this.zzN, this.zzf, this.zzh, null);
        zzuiVar.zzu(this);
        int i11 = length + 1;
        zztt[] zzttVarArr = (zztt[]) Arrays.copyOf(this.zzt, i11);
        zzttVarArr[length] = zzttVar;
        this.zzt = (zztt[]) zzew.zzad(zzttVarArr);
        zzui[] zzuiVarArr = (zzui[]) Arrays.copyOf(this.zzs, i11);
        zzuiVarArr[length] = zzuiVar;
        this.zzs = (zzui[]) zzew.zzad(zzuiVarArr);
        return zzuiVar;
    }

    @EnsuresNonNull({"trackState", "seekMap"})
    private final void zzS() {
        zzdl.zzf(this.zzv);
        this.zzx.getClass();
        this.zzy.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzT() {
        int i10;
        if (this.zzL || this.zzv || !this.zzu || this.zzy == null) {
            return;
        }
        for (zzui zzuiVar : this.zzs) {
            if (zzuiVar.zzh() == null) {
                return;
            }
        }
        this.zzm.zzc();
        int length = this.zzs.length;
        zzcp[] zzcpVarArr = new zzcp[length];
        boolean[] zArr = new boolean[length];
        for (int i11 = 0; i11 < length; i11++) {
            zzaf zzafVarZzh = this.zzs[i11].zzh();
            zzafVarZzh.getClass();
            String str = zzafVarZzh.zzm;
            boolean zZzg = zzbt.zzg(str);
            boolean z10 = zZzg || zzbt.zzh(str);
            zArr[i11] = z10;
            this.zzw = z10 | this.zzw;
            zzacy zzacyVar = this.zzr;
            if (zzacyVar != null) {
                if (zZzg || this.zzt[i11].zzb) {
                    zzbq zzbqVar = zzafVarZzh.zzk;
                    zzbq zzbqVar2 = zzbqVar == null ? new zzbq(-9223372036854775807L, zzacyVar) : zzbqVar.zzc(zzacyVar);
                    zzad zzadVarZzb = zzafVarZzh.zzb();
                    zzadVarZzb.zzM(zzbqVar2);
                    zzafVarZzh = zzadVarZzb.zzY();
                }
                if (zZzg && zzafVarZzh.zzg == -1 && zzafVarZzh.zzh == -1 && (i10 = zzacyVar.zza) != -1) {
                    zzad zzadVarZzb2 = zzafVarZzh.zzb();
                    zzadVarZzb2.zzv(i10);
                    zzafVarZzh = zzadVarZzb2.zzY();
                }
            }
            zzcpVarArr[i11] = new zzcp(Integer.toString(i11), zzafVarZzh.zzc(this.zzf.zza(zzafVarZzh)));
        }
        this.zzx = new zztu(new zzur(zzcpVarArr), zArr);
        this.zzv = true;
        zzsp zzspVar = this.zzq;
        zzspVar.getClass();
        zzspVar.zzi(this);
    }

    private final void zzU(int i10) {
        zzS();
        zztu zztuVar = this.zzx;
        boolean[] zArr = zztuVar.zzd;
        if (zArr[i10]) {
            return;
        }
        zzaf zzafVarZzb = zztuVar.zza.zzb(i10).zzb(0);
        this.zzg.zzd(zzbt.zzb(zzafVarZzb.zzm), zzafVarZzb, 0, null, this.zzG);
        zArr[i10] = true;
    }

    private final void zzV(int i10) {
        zzS();
        boolean[] zArr = this.zzx.zzb;
        if (this.zzI && zArr[i10] && !this.zzs[i10].zzx(false)) {
            this.zzH = 0L;
            this.zzI = false;
            this.zzD = true;
            this.zzG = 0L;
            this.zzJ = 0;
            for (zzui zzuiVar : this.zzs) {
                zzuiVar.zzp(false);
            }
            zzsp zzspVar = this.zzq;
            zzspVar.getClass();
            zzspVar.zzg(this);
        }
    }

    private final void zzW() {
        zztq zztqVar = new zztq(this, this.zzd, this.zze, this.zzl, this, this.zzm);
        if (this.zzv) {
            zzdl.zzf(zzX());
            long j10 = this.zzz;
            if (j10 != -9223372036854775807L && this.zzH > j10) {
                this.zzK = true;
                this.zzH = -9223372036854775807L;
                return;
            }
            zzaax zzaaxVar = this.zzy;
            zzaaxVar.getClass();
            zztq.zzf(zztqVar, zzaaxVar.zzg(this.zzH).zza.zzc, this.zzH);
            for (zzui zzuiVar : this.zzs) {
                zzuiVar.zzt(this.zzH);
            }
            this.zzH = -9223372036854775807L;
        }
        this.zzJ = zzP();
        long jZza = this.zzk.zza(zztqVar, this, zzwx.zza(this.zzB));
        zzfl zzflVar = zztqVar.zzl;
        this.zzg.zzl(new zzsj(zztqVar.zzb, zzflVar, zzflVar.zza, Collections.emptyMap(), jZza, 0L, 0L), 1, -1, null, 0, null, zztqVar.zzk, this.zzz);
    }

    private final boolean zzX() {
        return this.zzH != -9223372036854775807L;
    }

    private final boolean zzY() {
        return this.zzD || zzX();
    }

    public static /* bridge */ /* synthetic */ long zzq(zztv zztvVar, boolean z10) {
        return zztvVar.zzQ(true);
    }

    @Override // com.google.android.gms.internal.ads.zzzx
    public final void zzC() {
        this.zzu = true;
        this.zzp.post(this.zzn);
    }

    public final /* synthetic */ void zzD() {
        if (this.zzL) {
            return;
        }
        zzsp zzspVar = this.zzq;
        zzspVar.getClass();
        zzspVar.zzg(this);
    }

    public final /* synthetic */ void zzE() {
        this.zzF = true;
    }

    public final /* synthetic */ void zzF(zzaax zzaaxVar) {
        this.zzy = this.zzr == null ? zzaaxVar : new zzaaw(-9223372036854775807L, 0L);
        this.zzz = zzaaxVar.zze();
        boolean z10 = false;
        if (!this.zzF && zzaaxVar.zze() == -9223372036854775807L) {
            z10 = true;
        }
        this.zzA = z10;
        this.zzB = true == z10 ? 7 : 1;
        this.zzi.zza(this.zzz, zzaaxVar.zzh(), this.zzA);
        if (this.zzv) {
            return;
        }
        zzT();
    }

    public final void zzG() throws IOException {
        this.zzk.zzi(zzwx.zza(this.zzB));
    }

    public final void zzH(int i10) {
        this.zzs[i10].zzm();
        zzG();
    }

    @Override // com.google.android.gms.internal.ads.zzwy
    public final /* bridge */ /* synthetic */ void zzI(zzxc zzxcVar, long j10, long j11, boolean z10) {
        zztq zztqVar = (zztq) zzxcVar;
        zzgh zzghVar = zztqVar.zzd;
        zzsj zzsjVar = new zzsj(zztqVar.zzb, zztqVar.zzl, zzghVar.zzh(), zzghVar.zzi(), j10, j11, zzghVar.zzg());
        long unused = zztqVar.zzb;
        this.zzg.zzf(zzsjVar, 1, -1, null, 0, null, zztqVar.zzk, this.zzz);
        if (z10) {
            return;
        }
        for (zzui zzuiVar : this.zzs) {
            zzuiVar.zzp(false);
        }
        if (this.zzE > 0) {
            zzsp zzspVar = this.zzq;
            zzspVar.getClass();
            zzspVar.zzg(this);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzwy
    public final /* bridge */ /* synthetic */ void zzJ(zzxc zzxcVar, long j10, long j11) {
        zzaax zzaaxVar;
        if (this.zzz == -9223372036854775807L && (zzaaxVar = this.zzy) != null) {
            boolean zZzh = zzaaxVar.zzh();
            long jZzQ = zzQ(true);
            long j12 = jZzQ == Long.MIN_VALUE ? 0L : jZzQ + 10000;
            this.zzz = j12;
            this.zzi.zza(j12, zZzh, this.zzA);
        }
        zztq zztqVar = (zztq) zzxcVar;
        zzgh zzghVar = zztqVar.zzd;
        zzsj zzsjVar = new zzsj(zztqVar.zzb, zztqVar.zzl, zzghVar.zzh(), zzghVar.zzi(), j10, j11, zzghVar.zzg());
        long unused = zztqVar.zzb;
        this.zzg.zzh(zzsjVar, 1, -1, null, 0, null, zztqVar.zzk, this.zzz);
        this.zzK = true;
        zzsp zzspVar = this.zzq;
        zzspVar.getClass();
        zzspVar.zzg(this);
    }

    @Override // com.google.android.gms.internal.ads.zzxd
    public final void zzK() {
        for (zzui zzuiVar : this.zzs) {
            zzuiVar.zzo();
        }
        this.zzl.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzuh
    public final void zzL(zzaf zzafVar) {
        this.zzp.post(this.zzn);
    }

    public final void zzM() {
        if (this.zzv) {
            for (zzui zzuiVar : this.zzs) {
                zzuiVar.zzn();
            }
        }
        this.zzk.zzj(this);
        this.zzp.removeCallbacksAndMessages(null);
        this.zzq = null;
        this.zzL = true;
    }

    @Override // com.google.android.gms.internal.ads.zzzx
    public final void zzN(final zzaax zzaaxVar) {
        this.zzp.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zztp
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzF(zzaaxVar);
            }
        });
    }

    public final boolean zzO(int i10) {
        return !zzY() && this.zzs[i10].zzx(this.zzK);
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final long zza(long j10, zzkq zzkqVar) {
        long j11;
        zzS();
        if (!this.zzy.zzh()) {
            return 0L;
        }
        zzaav zzaavVarZzg = this.zzy.zzg(j10);
        long j12 = zzaavVarZzg.zza.zzb;
        long j13 = zzaavVarZzg.zzb.zzb;
        long j14 = zzkqVar.zzf;
        if (j14 != 0) {
            j11 = j14;
        } else {
            if (zzkqVar.zzg == 0) {
                return j10;
            }
            j11 = 0;
        }
        long jZzx = zzew.zzx(j10, j11, Long.MIN_VALUE);
        long jZzq = zzew.zzq(j10, zzkqVar.zzg, Long.MAX_VALUE);
        boolean z10 = jZzx <= j12 && j12 <= jZzq;
        boolean z11 = jZzx <= j13 && j13 <= jZzq;
        if (z10 && z11) {
            if (Math.abs(j12 - j10) > Math.abs(j13 - j10)) {
                return j13;
            }
        } else if (!z10) {
            return z11 ? j13 : jZzx;
        }
        return j12;
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final long zzb() {
        long jZzQ;
        zzS();
        if (this.zzK || this.zzE == 0) {
            return Long.MIN_VALUE;
        }
        if (zzX()) {
            return this.zzH;
        }
        if (this.zzw) {
            int length = this.zzs.length;
            jZzQ = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                zztu zztuVar = this.zzx;
                if (zztuVar.zzb[i10] && zztuVar.zzc[i10] && !this.zzs[i10].zzw()) {
                    jZzQ = Math.min(jZzQ, this.zzs[i10].zzg());
                }
            }
        } else {
            jZzQ = Long.MAX_VALUE;
        }
        if (jZzQ == Long.MAX_VALUE) {
            jZzQ = zzQ(false);
        }
        return jZzQ == Long.MIN_VALUE ? this.zzG : jZzQ;
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final long zzc() {
        return zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final long zzd() {
        if (!this.zzD) {
            return -9223372036854775807L;
        }
        if (!this.zzK && zzP() <= this.zzJ) {
            return -9223372036854775807L;
        }
        this.zzD = false;
        return this.zzG;
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final long zze(long j10) {
        zzS();
        boolean[] zArr = this.zzx.zzb;
        if (true != this.zzy.zzh()) {
            j10 = 0;
        }
        this.zzD = false;
        this.zzG = j10;
        if (zzX()) {
            this.zzH = j10;
            return j10;
        }
        if (this.zzB != 7) {
            int length = this.zzs.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (this.zzs[i10].zzy(j10, false) || (!zArr[i10] && this.zzw)) {
                }
            }
            return j10;
        }
        this.zzI = false;
        this.zzH = j10;
        this.zzK = false;
        zzxg zzxgVar = this.zzk;
        if (zzxgVar.zzl()) {
            for (zzui zzuiVar : this.zzs) {
                zzuiVar.zzj();
            }
            this.zzk.zzg();
        } else {
            zzxgVar.zzh();
            for (zzui zzuiVar2 : this.zzs) {
                zzuiVar2.zzp(false);
            }
        }
        return j10;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    @Override // com.google.android.gms.internal.ads.zzsq
    public final long zzf(zzwe[] zzweVarArr, boolean[] zArr, zzuj[] zzujVarArr, boolean[] zArr2, long j10) {
        boolean z10;
        zzwe zzweVar;
        zzS();
        zztu zztuVar = this.zzx;
        zzur zzurVar = zztuVar.zza;
        boolean[] zArr3 = zztuVar.zzc;
        int i10 = this.zzE;
        int i11 = 0;
        for (int i12 = 0; i12 < zzweVarArr.length; i12++) {
            zzuj zzujVar = zzujVarArr[i12];
            if (zzujVar != null && (zzweVarArr[i12] == null || !zArr[i12])) {
                int i13 = ((zzts) zzujVar).zzb;
                zzdl.zzf(zArr3[i13]);
                this.zzE--;
                zArr3[i13] = false;
                zzujVarArr[i12] = null;
            }
        }
        if (this.zzC) {
            if (i10 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else if (j10 != 0) {
            z10 = true;
        } else {
            j10 = 0;
            z10 = false;
        }
        for (int i14 = 0; i14 < zzweVarArr.length; i14++) {
            if (zzujVarArr[i14] == null && (zzweVar = zzweVarArr[i14]) != null) {
                zzdl.zzf(zzweVar.zzc() == 1);
                zzdl.zzf(zzweVar.zza(0) == 0);
                int iZza = zzurVar.zza(zzweVar.zze());
                zzdl.zzf(!zArr3[iZza]);
                this.zzE++;
                zArr3[iZza] = true;
                zzujVarArr[i14] = new zzts(this, iZza);
                zArr2[i14] = true;
                if (!z10) {
                    zzui zzuiVar = this.zzs[iZza];
                    z10 = (zzuiVar.zzy(j10, true) || zzuiVar.zza() == 0) ? false : true;
                }
            }
        }
        if (this.zzE == 0) {
            this.zzI = false;
            this.zzD = false;
            if (this.zzk.zzl()) {
                zzui[] zzuiVarArr = this.zzs;
                int length = zzuiVarArr.length;
                while (i11 < length) {
                    zzuiVarArr[i11].zzj();
                    i11++;
                }
                this.zzk.zzg();
            } else {
                for (zzui zzuiVar2 : this.zzs) {
                    zzuiVar2.zzp(false);
                }
            }
        } else if (z10) {
            j10 = zze(j10);
            while (i11 < zzujVarArr.length) {
                if (zzujVarArr[i11] != null) {
                    zArr2[i11] = true;
                }
                i11++;
            }
        }
        this.zzC = true;
        return j10;
    }

    public final int zzg(int i10, zzjo zzjoVar, zzgr zzgrVar, int i11) {
        if (zzY()) {
            return -3;
        }
        zzU(i10);
        int iZzd = this.zzs[i10].zzd(zzjoVar, zzgrVar, i11, this.zzK);
        if (iZzd == -3) {
            zzV(i10);
        }
        return iZzd;
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final zzur zzh() {
        zzS();
        return this.zzx.zza;
    }

    public final int zzi(int i10, long j10) {
        if (zzY()) {
            return 0;
        }
        zzU(i10);
        zzui zzuiVar = this.zzs[i10];
        int iZzb = zzuiVar.zzb(j10, this.zzK);
        zzuiVar.zzv(iZzb);
        if (iZzb != 0) {
            return iZzb;
        }
        zzV(i10);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final void zzj(long j10, boolean z10) {
        zzS();
        if (zzX()) {
            return;
        }
        boolean[] zArr = this.zzx.zzc;
        int length = this.zzs.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.zzs[i10].zzi(j10, false, zArr[i10]);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final void zzk() throws IOException {
        zzG();
        if (this.zzK && !this.zzv) {
            throw zzbu.zza("Loading finished before preparation is complete.", null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzsq
    public final void zzl(zzsp zzspVar, long j10) {
        this.zzq = zzspVar;
        this.zzm.zze();
        zzW();
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final void zzm(long j10) {
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final boolean zzo(long j10) {
        if (this.zzK || this.zzk.zzk() || this.zzI) {
            return false;
        }
        if (this.zzv && this.zzE == 0) {
            return false;
        }
        boolean zZze = this.zzm.zze();
        if (this.zzk.zzl()) {
            return zZze;
        }
        zzW();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzsq, com.google.android.gms.internal.ads.zzul
    public final boolean zzp() {
        return this.zzk.zzl() && this.zzm.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzwy
    public final /* bridge */ /* synthetic */ zzxa zzt(zzxc zzxcVar, long j10, long j11, IOException iOException, int i10) {
        long jMin;
        zzxa zzxaVarZzb;
        zzaax zzaaxVar;
        zztq zztqVar = (zztq) zzxcVar;
        zzgh zzghVar = zztqVar.zzd;
        zzsj zzsjVar = new zzsj(zztqVar.zzb, zztqVar.zzl, zzghVar.zzh(), zzghVar.zzi(), j10, j11, zzghVar.zzg());
        long unused = zztqVar.zzk;
        int i11 = zzew.zza;
        if ((iOException instanceof zzbu) || (iOException instanceof FileNotFoundException) || (iOException instanceof zzfy) || (iOException instanceof zzxf)) {
            jMin = -9223372036854775807L;
            break;
        }
        Throwable cause = iOException;
        while (true) {
            if (cause == null) {
                jMin = Math.min((i10 - 1) * 1000, 5000);
                break;
            }
            if ((cause instanceof zzfh) && ((zzfh) cause).zza == 2008) {
                jMin = -9223372036854775807L;
                break;
            }
            cause = cause.getCause();
        }
        if (jMin == -9223372036854775807L) {
            zzxaVarZzb = zzxg.zzd;
        } else {
            int iZzP = zzP();
            boolean z10 = iZzP > this.zzJ;
            if (this.zzF || !((zzaaxVar = this.zzy) == null || zzaaxVar.zze() == -9223372036854775807L)) {
                this.zzJ = iZzP;
            } else {
                boolean z11 = this.zzv;
                if (!z11 || zzY()) {
                    this.zzD = z11;
                    this.zzG = 0L;
                    this.zzJ = 0;
                    for (zzui zzuiVar : this.zzs) {
                        zzuiVar.zzp(false);
                    }
                    zztq.zzf(zztqVar, 0L, 0L);
                } else {
                    this.zzI = true;
                    zzxaVarZzb = zzxg.zzc;
                }
            }
            zzxaVarZzb = zzxg.zzb(z10, jMin);
        }
        zzxa zzxaVar = zzxaVarZzb;
        boolean z12 = !zzxaVar.zzc();
        this.zzg.zzj(zzsjVar, 1, -1, null, 0, null, zztqVar.zzk, this.zzz, iOException, z12);
        if (z12) {
            long unused2 = zztqVar.zzb;
        }
        return zzxaVar;
    }

    public final zzabb zzu() {
        return zzR(new zztt(0, true));
    }

    @Override // com.google.android.gms.internal.ads.zzzx
    public final zzabb zzv(int i10, int i11) {
        return zzR(new zztt(i10, false));
    }
}
