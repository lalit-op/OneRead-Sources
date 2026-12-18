package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zzjm implements Handler.Callback, zzsp, zzwj, zzkf, zzhg, zzki {
    private boolean zzA;
    private boolean zzD;
    private boolean zzE;
    private boolean zzF;
    private int zzG;
    private zzjl zzH;
    private long zzI;
    private int zzJ;
    private boolean zzK;
    private zzhj zzL;
    private final zzip zzN;
    private final zzhe zzO;
    private final zzkn[] zza;
    private final Set zzb;
    private final zzko[] zzc;
    private final zzwk zzd;
    private final zzwl zze;
    private final zzjp zzf;
    private final zzws zzg;
    private final zzdv zzh;
    private final HandlerThread zzi;
    private final Looper zzj;
    private final zzcm zzk;
    private final zzck zzl;
    private final long zzm;
    private final zzhh zzn;
    private final ArrayList zzo;
    private final zzdm zzp;
    private final zzju zzq;
    private final zzkg zzr;
    private final long zzs;
    private zzkq zzt;
    private zzkh zzu;
    private zzjk zzv;
    private boolean zzw;
    private boolean zzy;
    private boolean zzz;
    private int zzB = 0;
    private boolean zzC = false;
    private boolean zzx = false;
    private long zzM = -9223372036854775807L;

    public zzjm(zzkn[] zzknVarArr, zzwk zzwkVar, zzwl zzwlVar, zzjp zzjpVar, zzws zzwsVar, int i10, boolean z10, zzlb zzlbVar, zzkq zzkqVar, zzhe zzheVar, long j10, boolean z11, Looper looper, zzdm zzdmVar, zzip zzipVar, zzno zznoVar, Looper looper2, byte[] bArr) {
        this.zzN = zzipVar;
        this.zza = zzknVarArr;
        this.zzd = zzwkVar;
        this.zze = zzwlVar;
        this.zzf = zzjpVar;
        this.zzg = zzwsVar;
        this.zzt = zzkqVar;
        this.zzO = zzheVar;
        this.zzs = j10;
        this.zzp = zzdmVar;
        this.zzm = zzjpVar.zza();
        zzjpVar.zzf();
        zzkh zzkhVarZzg = zzkh.zzg(zzwlVar);
        this.zzu = zzkhVarZzg;
        this.zzv = new zzjk(zzkhVarZzg);
        int length = zzknVarArr.length;
        this.zzc = new zzko[2];
        for (int i11 = 0; i11 < 2; i11++) {
            zzknVarArr[i11].zzq(i11, zznoVar);
            this.zzc[i11] = zzknVarArr[i11].zzj();
        }
        this.zzn = new zzhh(this, zzdmVar);
        this.zzo = new ArrayList();
        this.zzb = Collections.newSetFromMap(new IdentityHashMap());
        this.zzk = new zzcm();
        this.zzl = new zzck();
        zzwkVar.zzq(this, zzwsVar);
        this.zzK = true;
        zzdv zzdvVarZzb = zzdmVar.zzb(looper, null);
        this.zzq = new zzju(zzlbVar, zzdvVarZzb);
        this.zzr = new zzkg(this, zzlbVar, zzdvVarZzb, zznoVar);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.zzi = handlerThread;
        handlerThread.start();
        Looper looper3 = handlerThread.getLooper();
        this.zzj = looper3;
        this.zzh = zzdmVar.zzb(looper3, this);
    }

    private final void zzA(zzkn zzknVar) {
        if (zzac(zzknVar)) {
            this.zzn.zzd(zzknVar);
            zzaj(zzknVar);
            zzknVar.zzn();
            this.zzG--;
        }
    }

    private final void zzB() throws zzhj {
        int length = this.zza.length;
        zzC(new boolean[2]);
    }

    private final void zzC(boolean[] zArr) throws zzhj {
        zzjr zzjrVarZze = this.zzq.zze();
        zzwl zzwlVarZzi = zzjrVarZze.zzi();
        int i10 = 0;
        while (true) {
            int length = this.zza.length;
            if (i10 >= 2) {
                break;
            }
            if (!zzwlVarZzi.zzb(i10) && this.zzb.remove(this.zza[i10])) {
                this.zza[i10].zzA();
            }
            i10++;
        }
        int i11 = 0;
        while (true) {
            int length2 = this.zza.length;
            if (i11 >= 2) {
                zzjrVarZze.zzg = true;
                return;
            }
            if (zzwlVarZzi.zzb(i11)) {
                boolean z10 = zArr[i11];
                zzkn zzknVar = this.zza[i11];
                if (!zzac(zzknVar)) {
                    zzjr zzjrVarZze2 = this.zzq.zze();
                    boolean z11 = zzjrVarZze2 == this.zzq.zzd();
                    zzwl zzwlVarZzi2 = zzjrVarZze2.zzi();
                    zzkp zzkpVar = zzwlVarZzi2.zzb[i11];
                    zzaf[] zzafVarArrZzah = zzah(zzwlVarZzi2.zzc[i11]);
                    boolean z12 = zzaf() && this.zzu.zze == 3;
                    boolean z13 = !z10 && z12;
                    this.zzG++;
                    this.zzb.add(zzknVar);
                    zzknVar.zzo(zzkpVar, zzafVarArrZzah, zzjrVarZze2.zzc[i11], this.zzI, z13, z11, zzjrVarZze2.zzf(), zzjrVarZze2.zze());
                    zzknVar.zzp(11, new zzjf(this));
                    this.zzn.zze(zzknVar);
                    if (z12) {
                        zzknVar.zzE();
                    }
                }
            }
            i11++;
        }
    }

    private final void zzD(IOException iOException, int i10) {
        zzhj zzhjVarZzc = zzhj.zzc(iOException, i10);
        zzjr zzjrVarZzd = this.zzq.zzd();
        if (zzjrVarZzd != null) {
            zzhjVarZzc = zzhjVarZzc.zza(zzjrVarZzd.zzf.zza);
        }
        zzee.zzc("ExoPlayerImplInternal", "Playback error", zzhjVarZzc);
        zzU(false, false);
        this.zzu = this.zzu.zzd(zzhjVarZzc);
    }

    private final void zzE(boolean z10) {
        zzjr zzjrVarZzc = this.zzq.zzc();
        zzss zzssVar = zzjrVarZzc == null ? this.zzu.zzb : zzjrVarZzc.zzf.zza;
        boolean z11 = !this.zzu.zzk.equals(zzssVar);
        if (z11) {
            this.zzu = this.zzu.zza(zzssVar);
        }
        zzkh zzkhVar = this.zzu;
        zzkhVar.zzp = zzjrVarZzc == null ? zzkhVar.zzr : zzjrVarZzc.zzc();
        this.zzu.zzq = zzt();
        if ((z11 || z10) && zzjrVarZzc != null && zzjrVarZzc.zzd) {
            zzX(zzjrVarZzc.zzh(), zzjrVarZzc.zzi());
        }
    }

    /* JADX WARN: Code duplicated, block: B:183:0x033a  */
    /* JADX WARN: Code duplicated, block: B:184:0x033d  */
    /* JADX WARN: Code duplicated, block: B:187:0x0348  */
    /* JADX WARN: Code duplicated, block: B:189:0x0350  */
    /* JADX WARN: Code duplicated, block: B:191:0x035a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:197:0x036d  */
    /* JADX WARN: Code duplicated, block: B:200:0x0379  */
    /* JADX WARN: Code duplicated, block: B:201:0x037c  */
    /* JADX WARN: Code duplicated, block: B:205:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:50:0x013e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0159  */
    /* JADX WARN: Code duplicated, block: B:54:0x0164  */
    /* JADX WARN: Code duplicated, block: B:59:0x016d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0176  */
    /* JADX WARN: Code duplicated, block: B:68:0x0186  */
    /* JADX WARN: Code duplicated, block: B:71:0x018d  */
    /* JADX WARN: Code duplicated, block: B:78:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:90:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r14v0, types: [com.google.android.gms.internal.ads.zzck] */
    /* JADX WARN: Type inference failed for: r14v1, types: [com.google.android.gms.internal.ads.zzjl] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r15v12, types: [com.google.android.gms.internal.ads.zzjm] */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.google.android.gms.internal.ads.zzcn] */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v12 */
    /* JADX WARN: Type inference failed for: r25v13 */
    /* JADX WARN: Type inference failed for: r25v14 */
    /* JADX WARN: Type inference failed for: r25v2, types: [long] */
    /* JADX WARN: Type inference failed for: r25v3 */
    /* JADX WARN: Type inference failed for: r25v4, types: [long] */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6 */
    /* JADX WARN: Type inference failed for: r25v7 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r28v0, types: [com.google.android.gms.internal.ads.zzjm] */
    /* JADX WARN: Type inference failed for: r29v0, types: [com.google.android.gms.internal.ads.zzcn] */
    /* JADX WARN: Type inference failed for: r5v17, types: [long] */
    /* JADX WARN: Type inference failed for: r5v20, types: [long] */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [boolean] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void zzF(zzcn zzcnVar, boolean z10) throws Throwable {
        zzss zzssVar;
        zzju zzjuVar;
        int i10;
        int i11;
        boolean z11;
        boolean z12;
        boolean z13;
        int iZzg;
        int iZzg2;
        boolean z14;
        long jLongValue;
        zzss zzssVarZzh;
        int i12;
        boolean z15;
        boolean z16;
        zzck zzckVarZzn;
        ?? r13;
        zzss zzssVarZzh2;
        boolean z17;
        boolean z18;
        ?? r15;
        long jZzv;
        boolean z19;
        int i13;
        int i14;
        boolean z20;
        int iZzg3;
        boolean z21;
        boolean z22;
        int i15;
        ?? r25;
        long j10;
        Object obj;
        ?? r10;
        int i16;
        boolean z23;
        boolean z24;
        zzjl zzjlVar;
        ?? r26;
        long jMax;
        zzkh zzkhVar = this.zzu;
        zzjl zzjlVar2 = this.zzH;
        zzju zzjuVar2 = this.zzq;
        int i17 = this.zzB;
        boolean z25 = this.zzC;
        zzcm zzcmVar = this.zzk;
        ?? r14 = this.zzl;
        boolean z26 = true;
        if (zzcnVar.zzo()) {
            zzssVarZzh2 = zzkh.zzh();
            r15 = this;
            r13 = -9223372036854775807;
            z17 = false;
            z19 = true;
            z18 = false;
            i15 = -1;
            jZzv = 0;
        } else {
            zzss zzssVar2 = zzkhVar.zzb;
            Object obj2 = zzssVar2.zza;
            boolean zZzae = zzae(zzkhVar, r14);
            long jLongValue2 = (zzkhVar.zzb.zzb() || zZzae) ? zzkhVar.zzc : zzkhVar.zzr;
            if (zzjlVar2 != null) {
                zzssVar = zzssVar2;
                zzjuVar = zzjuVar2;
                i14 = -1;
                Pair pairZzy = zzy(zzcnVar, zzjlVar2, true, i17, z25, zzcmVar, r14);
                if (pairZzy == null) {
                    iZzg3 = zzcnVar.zzg(z25);
                    jLongValue2 = jLongValue2;
                    z14 = true;
                    z21 = false;
                    z22 = false;
                } else {
                    if (zzjlVar2.zzc == -9223372036854775807L) {
                        iZzg3 = zzcnVar.zzn(pairZzy.first, r14).zzd;
                        jLongValue2 = jLongValue2;
                        z20 = false;
                    } else {
                        obj2 = pairZzy.first;
                        jLongValue2 = ((Long) pairZzy.second).longValue();
                        z20 = true;
                        iZzg3 = -1;
                    }
                    z21 = zzkhVar.zze == 4;
                    z22 = z20;
                    z14 = false;
                }
                z11 = z21;
                i11 = iZzg3;
                z13 = z22;
            } else {
                zzssVar = zzssVar2;
                zzjuVar = zzjuVar2;
                i10 = -1;
                i10 = -1;
                i14 = -1;
                if (zzkhVar.zza.zzo()) {
                    iZzg = zzcnVar.zzg(z25);
                } else {
                    if (zzcnVar.zza(obj2) == -1) {
                        Object objZze = zze(zzcmVar, r14, i17, z25, obj2, zzkhVar.zza, zzcnVar);
                        if (objZze == null) {
                            iZzg2 = zzcnVar.zzg(z25);
                            z14 = true;
                        } else {
                            iZzg2 = zzcnVar.zzn(objZze, r14).zzd;
                            z14 = false;
                        }
                        i11 = iZzg2;
                        jLongValue2 = jLongValue2;
                        z11 = false;
                        z13 = false;
                    } else if (jLongValue2 == -9223372036854775807L) {
                        iZzg = zzcnVar.zzn(obj2, r14).zzd;
                    } else if (zZzae) {
                        zzkhVar.zza.zzn(zzssVar.zza, r14);
                        if (zzkhVar.zza.zze(r14.zzd, zzcmVar, 0L).zzo == zzkhVar.zza.zza(zzssVar.zza)) {
                            Pair pairZzl = zzcnVar.zzl(zzcmVar, r14, zzcnVar.zzn(obj2, r14).zzd, jLongValue2);
                            obj2 = pairZzl.first;
                            jLongValue2 = ((Long) pairZzl.second).longValue();
                        } else {
                            jLongValue2 = jLongValue2;
                        }
                        obj2 = obj2;
                        i11 = -1;
                        z11 = false;
                        z12 = false;
                        z13 = true;
                    } else {
                        i11 = -1;
                        z11 = false;
                        z12 = false;
                        z13 = false;
                    }
                    if (i11 != i10) {
                        Pair pairZzl2 = zzcnVar.zzl(zzcmVar, r14, i11, -9223372036854775807L);
                        obj2 = pairZzl2.first;
                        jLongValue = ((Long) pairZzl2.second).longValue();
                        jLongValue2 = -9223372036854775807L;
                    } else {
                        jLongValue = jLongValue2;
                    }
                    zzssVarZzh = zzjuVar.zzh(zzcnVar, obj2, jLongValue);
                    i12 = zzssVarZzh.zze;
                    if (i12 != i10 || ((i13 = zzssVar.zze) != i10 && i12 >= i13)) {
                        z15 = true;
                    } else {
                        z15 = false;
                    }
                    if (zzssVar.zza.equals(obj2) || zzssVar.zzb() || zzssVarZzh.zzb() || !z15) {
                        z16 = false;
                    } else {
                        z16 = true;
                    }
                    zzckVarZzn = zzcnVar.zzn(obj2, r14);
                    if (!zZzae && jLongValue2 == jLongValue2 && zzssVar.zza.equals(zzssVarZzh.zza)) {
                        if (zzssVar.zzb()) {
                            zzckVarZzn.zzl(zzssVar.zzb);
                        }
                        if (zzssVarZzh.zzb()) {
                            zzckVarZzn.zzl(zzssVarZzh.zzb);
                        }
                    }
                    if (true == z16) {
                        zzssVarZzh = zzssVar;
                    }
                    if (zzssVarZzh.zzb()) {
                        if (zzssVarZzh.equals(zzssVar)) {
                            jLongValue = zzkhVar.zzr;
                        } else {
                            zzcnVar.zzn(zzssVarZzh.zza, r14);
                            if (zzssVarZzh.zzc == r14.zze(zzssVarZzh.zzb)) {
                                r14.zzi();
                            }
                            jLongValue = 0;
                        }
                    }
                    r13 = jLongValue2;
                    zzssVarZzh2 = zzssVarZzh;
                    z17 = z11;
                    z26 = z12;
                    z18 = z13;
                    r15 = this;
                    jZzv = jLongValue;
                    z19 = true;
                    i15 = i10;
                }
                i11 = iZzg;
                z11 = false;
                z12 = false;
                z13 = false;
                if (i11 != i10) {
                    Pair pairZzl3 = zzcnVar.zzl(zzcmVar, r14, i11, -9223372036854775807L);
                    obj2 = pairZzl3.first;
                    jLongValue = ((Long) pairZzl3.second).longValue();
                    jLongValue2 = -9223372036854775807L;
                } else {
                    jLongValue = jLongValue2;
                }
                zzssVarZzh = zzjuVar.zzh(zzcnVar, obj2, jLongValue);
                i12 = zzssVarZzh.zze;
                if (i12 != i10) {
                    z15 = true;
                } else {
                    z15 = true;
                }
                if (zzssVar.zza.equals(obj2)) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                zzckVarZzn = zzcnVar.zzn(obj2, r14);
                if (!zZzae) {
                    if (zzssVar.zzb()) {
                        zzckVarZzn.zzl(zzssVar.zzb);
                    }
                    if (zzssVarZzh.zzb()) {
                        zzckVarZzn.zzl(zzssVarZzh.zzb);
                    }
                }
                if (true == z16) {
                    zzssVarZzh = zzssVar;
                }
                if (zzssVarZzh.zzb()) {
                    if (zzssVarZzh.equals(zzssVar)) {
                        jLongValue = zzkhVar.zzr;
                    } else {
                        zzcnVar.zzn(zzssVarZzh.zza, r14);
                        if (zzssVarZzh.zzc == r14.zze(zzssVarZzh.zzb)) {
                            r14.zzi();
                        }
                        jLongValue = 0;
                    }
                }
                r13 = jLongValue2;
                zzssVarZzh2 = zzssVarZzh;
                z17 = z11;
                z26 = z12;
                z18 = z13;
                r15 = this;
                jZzv = jLongValue;
                z19 = true;
                i15 = i10;
            }
            Object obj3 = obj2;
            z12 = z14;
            obj2 = obj3;
            i10 = i14;
            if (i11 != i10) {
                Pair pairZzl4 = zzcnVar.zzl(zzcmVar, r14, i11, -9223372036854775807L);
                obj2 = pairZzl4.first;
                jLongValue = ((Long) pairZzl4.second).longValue();
                jLongValue2 = -9223372036854775807L;
            } else {
                jLongValue = jLongValue2;
            }
            zzssVarZzh = zzjuVar.zzh(zzcnVar, obj2, jLongValue);
            i12 = zzssVarZzh.zze;
            if (i12 != i10) {
                z15 = true;
            } else {
                z15 = true;
            }
            if (zzssVar.zza.equals(obj2)) {
                z16 = false;
            } else {
                z16 = false;
            }
            zzckVarZzn = zzcnVar.zzn(obj2, r14);
            if (!zZzae) {
                if (zzssVar.zzb()) {
                    zzckVarZzn.zzl(zzssVar.zzb);
                }
                if (zzssVarZzh.zzb()) {
                    zzckVarZzn.zzl(zzssVarZzh.zzb);
                }
            }
            if (true == z16) {
                zzssVarZzh = zzssVar;
            }
            if (zzssVarZzh.zzb()) {
                if (zzssVarZzh.equals(zzssVar)) {
                    jLongValue = zzkhVar.zzr;
                } else {
                    zzcnVar.zzn(zzssVarZzh.zza, r14);
                    if (zzssVarZzh.zzc == r14.zze(zzssVarZzh.zzb)) {
                        r14.zzi();
                    }
                    jLongValue = 0;
                }
            }
            r13 = jLongValue2;
            zzssVarZzh2 = zzssVarZzh;
            z17 = z11;
            z26 = z12;
            z18 = z13;
            r15 = this;
            jZzv = jLongValue;
            z19 = true;
            i15 = i10;
        }
        boolean z27 = (r15.zzu.zzb.equals(zzssVarZzh2) && jZzv == r15.zzu.zzr) ? false : true;
        if (z26) {
            try {
                if (r15.zzu.zze != z19) {
                    r15.zzS(4);
                }
                r15.zzK(false, false, false, z19);
            } catch (Throwable th2) {
                th = th2;
                r25 = r13;
                i15 = 1;
                r13 = 0;
                r14 = 0;
                zzkh zzkhVar2 = r15.zzu;
                zzcn zzcnVar2 = zzkhVar2.zza;
                zzss zzssVar3 = zzkhVar2.zzb;
                if (i15 != z18) {
                    j10 = -9223372036854775807L;
                } else {
                    j10 = jZzv;
                }
                zzZ(zzcnVar, zzssVarZzh2, zzcnVar2, zzssVar3, j10);
                if (z27) {
                    zzkh zzkhVar3 = r15.zzu;
                    obj = zzkhVar3.zzb.zza;
                    zzcn zzcnVar3 = zzkhVar3.zza;
                    if (z27) {
                        r10 = 0;
                    } else {
                        r10 = 0;
                    }
                    long j11 = r15.zzu.zzd;
                    if (zzcnVar.zza(obj) == -1) {
                        i16 = 4;
                    } else {
                        i16 = 3;
                    }
                    r15.zzu = zzz(zzssVarZzh2, jZzv, r25, j11, r10, i16);
                } else {
                    zzkh zzkhVar4 = r15.zzu;
                    obj = zzkhVar4.zzb.zza;
                    zzcn zzcnVar4 = zzkhVar4.zza;
                    if (z27) {
                        r10 = 0;
                    } else {
                        r10 = 0;
                    }
                    long j12 = r15.zzu.zzd;
                    if (zzcnVar.zza(obj) == -1) {
                        i16 = 4;
                    } else {
                        i16 = 3;
                    }
                    r15.zzu = zzz(zzssVarZzh2, jZzv, r25, j12, r10, i16);
                }
                zzL();
                r15.zzN(zzcnVar, r15.zzu.zza);
                r15.zzu = r15.zzu.zzf(zzcnVar);
                if (!zzcnVar.zzo()) {
                    r15.zzH = r14;
                }
                r15.zzE(r13);
                throw th;
            }
        }
        try {
            if (z27) {
                ?? r27 = r13;
                z23 = true;
                z24 = false;
                zzjlVar = null;
                r26 = r27;
                if (!zzcnVar.zzo()) {
                    for (zzjr zzjrVarZzd = r15.zzq.zzd(); zzjrVarZzd != null; zzjrVarZzd = zzjrVarZzd.zzg()) {
                        if (zzjrVarZzd.zzf.zza.equals(zzssVarZzh2)) {
                            zzjrVarZzd.zzf = r15.zzq.zzg(zzcnVar, zzjrVarZzd.zzf);
                            zzjrVarZzd.zzq();
                        }
                    }
                    jZzv = r15.zzv(zzssVarZzh2, jZzv, z17);
                    r26 = r27;
                }
            } else {
                zzju zzjuVar3 = r15.zzq;
                long j13 = r15.zzI;
                zzjr zzjrVarZze = zzjuVar3.zze();
                if (zzjrVarZze != null) {
                    long jZze = zzjrVarZze.zze();
                    if (zzjrVarZze.zzd) {
                        jMax = jZze;
                        int i18 = 0;
                        r13 = r13;
                        while (true) {
                            zzkn[] zzknVarArr = r15.zza;
                            r25 = r13;
                            try {
                                int length = zzknVarArr.length;
                                if (i18 >= 2) {
                                    break;
                                }
                                if (zzac(zzknVarArr[i18]) && r15.zza[i18].zzm() == zzjrVarZze.zzc[i18]) {
                                    long jZzf = r15.zza[i18].zzf();
                                    jZze = Long.MIN_VALUE;
                                    if (jZzf == Long.MIN_VALUE) {
                                        r25 = r25;
                                    } else {
                                        jMax = Math.max(jZzf, jMax);
                                    }
                                }
                                i18++;
                                r13 = r25;
                            } catch (Throwable th3) {
                                th = th3;
                                i15 = 1;
                                r13 = 0;
                                r14 = 0;
                                zzkh zzkhVar5 = r15.zzu;
                                zzcn zzcnVar5 = zzkhVar5.zza;
                                zzss zzssVar4 = zzkhVar5.zzb;
                                if (i15 != z18) {
                                    j10 = -9223372036854775807L;
                                } else {
                                    j10 = jZzv;
                                }
                                zzZ(zzcnVar, zzssVarZzh2, zzcnVar5, zzssVar4, j10);
                                if (z27) {
                                    zzkh zzkhVar6 = r15.zzu;
                                    obj = zzkhVar6.zzb.zza;
                                    zzcn zzcnVar6 = zzkhVar6.zza;
                                    if (z27) {
                                        r10 = 0;
                                    } else {
                                        r10 = 0;
                                    }
                                    long j14 = r15.zzu.zzd;
                                    if (zzcnVar.zza(obj) == -1) {
                                        i16 = 4;
                                    } else {
                                        i16 = 3;
                                    }
                                    r15.zzu = zzz(zzssVarZzh2, jZzv, r25, j14, r10, i16);
                                } else {
                                    zzkh zzkhVar7 = r15.zzu;
                                    obj = zzkhVar7.zzb.zza;
                                    zzcn zzcnVar7 = zzkhVar7.zza;
                                    if (z27) {
                                        r10 = 0;
                                    } else {
                                        r10 = 0;
                                    }
                                    long j15 = r15.zzu.zzd;
                                    if (zzcnVar.zza(obj) == -1) {
                                        i16 = 4;
                                    } else {
                                        i16 = 3;
                                    }
                                    r15.zzu = zzz(zzssVarZzh2, jZzv, r25, j15, r10, i16);
                                }
                                zzL();
                                r15.zzN(zzcnVar, r15.zzu.zza);
                                r15.zzu = r15.zzu.zzf(zzcnVar);
                                if (!zzcnVar.zzo()) {
                                    r15.zzH = r14;
                                }
                                r15.zzE(r13);
                                throw th;
                            }
                        }
                    } else {
                        r25 = r13;
                    }
                    jMax = jZze;
                    break;
                } else {
                    r25 = r13;
                    jMax = 0;
                }
                z24 = false;
                z23 = true;
                zzjlVar = null;
                r26 = r25;
                if (!zzjuVar3.zzo(zzcnVar, j13, jMax)) {
                    r15.zzP(false);
                    r26 = r25;
                }
            }
            zzkh zzkhVar8 = r15.zzu;
            zzZ(zzcnVar, zzssVarZzh2, zzkhVar8.zza, zzkhVar8.zzb, z23 != z18 ? -9223372036854775807L : jZzv);
            if (z27 || r26 != r15.zzu.zzc) {
                zzkh zzkhVar9 = r15.zzu;
                Object obj4 = zzkhVar9.zzb.zza;
                zzcn zzcnVar8 = zzkhVar9.zza;
                if (!z27 || !z10 || zzcnVar8.zzo() || zzcnVar8.zzn(obj4, r15.zzl).zzg) {
                    z23 = false;
                }
                r15.zzu = zzz(zzssVarZzh2, jZzv, r26, r15.zzu.zzd, z23, zzcnVar.zza(obj4) == -1 ? 4 : 3);
            }
            zzL();
            r15.zzN(zzcnVar, r15.zzu.zza);
            r15.zzu = r15.zzu.zzf(zzcnVar);
            if (!zzcnVar.zzo()) {
                r15.zzH = zzjlVar;
            }
            r15.zzE(z24);
        } catch (Throwable th4) {
            th = th4;
            zzkh zzkhVar10 = r15.zzu;
            zzcn zzcnVar9 = zzkhVar10.zza;
            zzss zzssVar5 = zzkhVar10.zzb;
            if (i15 != z18) {
                j10 = -9223372036854775807L;
            } else {
                j10 = jZzv;
            }
            zzZ(zzcnVar, zzssVarZzh2, zzcnVar9, zzssVar5, j10);
            if (z27 || r25 != r15.zzu.zzc) {
                zzkh zzkhVar11 = r15.zzu;
                obj = zzkhVar11.zzb.zza;
                zzcn zzcnVar10 = zzkhVar11.zza;
                if (z27 || !z10 || zzcnVar10.zzo()) {
                    r10 = 0;
                } else {
                    r10 = i15;
                    if (zzcnVar10.zzn(obj, r15.zzl).zzg) {
                        r10 = 0;
                    }
                }
                long j16 = r15.zzu.zzd;
                if (zzcnVar.zza(obj) == -1) {
                    i16 = 4;
                } else {
                    i16 = 3;
                }
                r15.zzu = zzz(zzssVarZzh2, jZzv, r25, j16, r10, i16);
            }
            zzL();
            r15.zzN(zzcnVar, r15.zzu.zza);
            r15.zzu = r15.zzu.zzf(zzcnVar);
            if (!zzcnVar.zzo()) {
                r15.zzH = r14;
            }
            r15.zzE(r13);
            throw th;
        }
    }

    private final void zzG(zzby zzbyVar, boolean z10) {
        zzH(zzbyVar, zzbyVar.zzc, true, z10);
    }

    private final void zzH(zzby zzbyVar, float f10, boolean z10, boolean z11) {
        int i10;
        zzjm zzjmVar = this;
        if (z10) {
            if (z11) {
                zzjmVar.zzv.zza(1);
            }
            zzkh zzkhVar = zzjmVar.zzu;
            zzjmVar = this;
            zzjmVar.zzu = new zzkh(zzkhVar.zza, zzkhVar.zzb, zzkhVar.zzc, zzkhVar.zzd, zzkhVar.zze, zzkhVar.zzf, zzkhVar.zzg, zzkhVar.zzh, zzkhVar.zzi, zzkhVar.zzj, zzkhVar.zzk, zzkhVar.zzl, zzkhVar.zzm, zzbyVar, zzkhVar.zzp, zzkhVar.zzq, zzkhVar.zzr, zzkhVar.zzo);
        }
        float f11 = zzbyVar.zzc;
        zzjr zzjrVarZzd = zzjmVar.zzq.zzd();
        while (true) {
            i10 = 0;
            if (zzjrVarZzd == null) {
                break;
            }
            zzwe[] zzweVarArr = zzjrVarZzd.zzi().zzc;
            int length = zzweVarArr.length;
            while (i10 < length) {
                zzwe zzweVar = zzweVarArr[i10];
                i10++;
            }
            zzjrVarZzd = zzjrVarZzd.zzg();
        }
        zzkn[] zzknVarArr = zzjmVar.zza;
        int length2 = zzknVarArr.length;
        while (i10 < 2) {
            zzkn zzknVar = zzknVarArr[i10];
            if (zzknVar != null) {
                zzknVar.zzD(f10, zzbyVar.zzc);
            }
            i10++;
        }
    }

    private final void zzI() {
        long jZze;
        long jZze2;
        boolean zZzg = false;
        if (zzab()) {
            zzjr zzjrVarZzc = this.zzq.zzc();
            long jZzu = zzu(zzjrVarZzc.zzd());
            if (zzjrVarZzc == this.zzq.zzd()) {
                jZze = this.zzI;
                jZze2 = zzjrVarZzc.zze();
            } else {
                jZze = this.zzI - zzjrVarZzc.zze();
                jZze2 = zzjrVarZzc.zzf.zzb;
            }
            long j10 = jZze - jZze2;
            boolean zZzg2 = this.zzf.zzg(j10, jZzu, this.zzn.zzc().zzc);
            if (zZzg2 || jZzu >= 500000 || this.zzm <= 0) {
                zZzg = zZzg2;
            } else {
                this.zzq.zzd().zza.zzj(this.zzu.zzr, false);
                zZzg = this.zzf.zzg(j10, jZzu, this.zzn.zzc().zzc);
            }
        }
        this.zzA = zZzg;
        if (zZzg) {
            this.zzq.zzc().zzk(this.zzI);
        }
        zzW();
    }

    private final void zzJ() {
        this.zzv.zzc(this.zzu);
        if (this.zzv.zzg) {
            zzip zzipVar = this.zzN;
            zzipVar.zza.zzab(this.zzv);
            this.zzv = new zzjk(this.zzu);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a7 A[PHI: r2 r5 r7
  0x00a7: PHI (r2v2 com.google.android.gms.internal.ads.zzss) = (r2v1 com.google.android.gms.internal.ads.zzss), (r2v6 com.google.android.gms.internal.ads.zzss) binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x00a7: PHI (r5v3 long) = (r5v2 long), (r5v5 long) binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]
  0x00a7: PHI (r7v3 long) = (r7v2 long), (r7v5 long) binds: [B:30:0x0079, B:32:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    private final void zzK(boolean z10, boolean z11, boolean z12, boolean z13) {
        zzss zzssVar;
        long j10;
        long j11;
        boolean z14;
        this.zzh.zzf(2);
        this.zzL = null;
        this.zzz = false;
        this.zzn.zzi();
        this.zzI = 1000000000000L;
        zzkn[] zzknVarArr = this.zza;
        int length = zzknVarArr.length;
        for (int i10 = 0; i10 < 2; i10++) {
            try {
                zzA(zzknVarArr[i10]);
            } catch (zzhj | RuntimeException e4) {
                zzee.zzc("ExoPlayerImplInternal", "Disable failed.", e4);
            }
        }
        if (z10) {
            zzkn[] zzknVarArr2 = this.zza;
            int length2 = zzknVarArr2.length;
            for (int i11 = 0; i11 < 2; i11++) {
                zzkn zzknVar = zzknVarArr2[i11];
                if (this.zzb.remove(zzknVar)) {
                    try {
                        zzknVar.zzA();
                    } catch (RuntimeException e10) {
                        zzee.zzc("ExoPlayerImplInternal", "Reset failed.", e10);
                    }
                }
            }
        }
        this.zzG = 0;
        zzkh zzkhVar = this.zzu;
        zzss zzssVar2 = zzkhVar.zzb;
        long jLongValue = zzkhVar.zzr;
        long j12 = (this.zzu.zzb.zzb() || zzae(this.zzu, this.zzl)) ? this.zzu.zzc : this.zzu.zzr;
        if (z11) {
            this.zzH = null;
            Pair pairZzx = zzx(this.zzu.zza);
            zzssVar2 = (zzss) pairZzx.first;
            jLongValue = ((Long) pairZzx.second).longValue();
            j12 = -9223372036854775807L;
            if (zzssVar2.equals(this.zzu.zzb)) {
                zzssVar = zzssVar2;
                j10 = jLongValue;
                j11 = j12;
                z14 = false;
            } else {
                z14 = true;
                zzssVar = zzssVar2;
                j10 = jLongValue;
                j11 = -9223372036854775807L;
            }
        } else {
            zzssVar = zzssVar2;
            j10 = jLongValue;
            j11 = j12;
            z14 = false;
        }
        this.zzq.zzi();
        this.zzA = false;
        zzkh zzkhVar2 = this.zzu;
        zzcn zzcnVar = zzkhVar2.zza;
        int i12 = zzkhVar2.zze;
        zzhj zzhjVar = z13 ? null : zzkhVar2.zzf;
        zzur zzurVar = z14 ? zzur.zza : zzkhVar2.zzh;
        zzwl zzwlVar = z14 ? this.zze : zzkhVar2.zzi;
        List listZzo = z14 ? zzfqk.zzo() : zzkhVar2.zzj;
        zzkh zzkhVar3 = this.zzu;
        this.zzu = new zzkh(zzcnVar, zzssVar, j11, j10, i12, zzhjVar, false, zzurVar, zzwlVar, listZzo, zzssVar, zzkhVar3.zzl, zzkhVar3.zzm, zzkhVar3.zzn, j10, 0L, j10, false);
        if (z12) {
            this.zzr.zzg();
        }
    }

    private final void zzL() {
        zzjr zzjrVarZzd = this.zzq.zzd();
        boolean z10 = false;
        if (zzjrVarZzd != null && zzjrVarZzd.zzf.zzh && this.zzx) {
            z10 = true;
        }
        this.zzy = z10;
    }

    private final void zzM(long j10) {
        zzjr zzjrVarZzd = this.zzq.zzd();
        long jZze = j10 + (zzjrVarZzd == null ? 1000000000000L : zzjrVarZzd.zze());
        this.zzI = jZze;
        this.zzn.zzf(jZze);
        zzkn[] zzknVarArr = this.zza;
        int length = zzknVarArr.length;
        for (int i10 = 0; i10 < 2; i10++) {
            zzkn zzknVar = zzknVarArr[i10];
            if (zzac(zzknVar)) {
                zzknVar.zzB(this.zzI);
            }
        }
        for (zzjr zzjrVarZzd2 = this.zzq.zzd(); zzjrVarZzd2 != null; zzjrVarZzd2 = zzjrVarZzd2.zzg()) {
            for (zzwe zzweVar : zzjrVarZzd2.zzi().zzc) {
            }
        }
    }

    private final void zzN(zzcn zzcnVar, zzcn zzcnVar2) {
        if (zzcnVar.zzo() && zzcnVar2.zzo()) {
            return;
        }
        int size = this.zzo.size() - 1;
        if (size < 0) {
            Collections.sort(this.zzo);
        } else {
            Object obj = ((zzjj) this.zzo.get(size)).zzb;
            int i10 = zzew.zza;
            throw null;
        }
    }

    private final void zzO(long j10, long j11) {
        this.zzh.zzj(2, j10 + j11);
    }

    private final void zzP(boolean z10) throws zzhj {
        zzss zzssVar = this.zzq.zzd().zzf.zza;
        long jZzw = zzw(zzssVar, this.zzu.zzr, true, false);
        if (jZzw != this.zzu.zzr) {
            zzkh zzkhVar = this.zzu;
            this.zzu = zzz(zzssVar, jZzw, zzkhVar.zzc, zzkhVar.zzd, z10, 5);
        }
    }

    private final void zzQ(zzkk zzkkVar) {
        if (zzkkVar.zzb() != this.zzj) {
            this.zzh.zzc(15, zzkkVar).zza();
            return;
        }
        zzai(zzkkVar);
        int i10 = this.zzu.zze;
        if (i10 == 3 || i10 == 2) {
            this.zzh.zzi(2);
        }
    }

    private final void zzR(boolean z10, int i10, boolean z11, int i11) {
        this.zzv.zza(z11 ? 1 : 0);
        this.zzv.zzb(i11);
        this.zzu = this.zzu.zzc(z10, i10);
        this.zzz = false;
        for (zzjr zzjrVarZzd = this.zzq.zzd(); zzjrVarZzd != null; zzjrVarZzd = zzjrVarZzd.zzg()) {
            for (zzwe zzweVar : zzjrVarZzd.zzi().zzc) {
            }
        }
        if (!zzaf()) {
            zzV();
            zzY();
            return;
        }
        int i12 = this.zzu.zze;
        if (i12 == 3) {
            zzT();
            this.zzh.zzi(2);
        } else if (i12 == 2) {
            this.zzh.zzi(2);
        }
    }

    private final void zzS(int i10) {
        zzkh zzkhVar = this.zzu;
        if (zzkhVar.zze != i10) {
            if (i10 != 2) {
                this.zzM = -9223372036854775807L;
            }
            this.zzu = zzkhVar.zze(i10);
        }
    }

    private final void zzT() {
        this.zzz = false;
        this.zzn.zzh();
        zzkn[] zzknVarArr = this.zza;
        int length = zzknVarArr.length;
        for (int i10 = 0; i10 < 2; i10++) {
            zzkn zzknVar = zzknVarArr[i10];
            if (zzac(zzknVar)) {
                zzknVar.zzE();
            }
        }
    }

    private final void zzU(boolean z10, boolean z11) {
        zzK(z10 || !this.zzD, false, true, false);
        this.zzv.zza(z11 ? 1 : 0);
        this.zzf.zzd();
        zzS(1);
    }

    private final void zzV() {
        this.zzn.zzi();
        zzkn[] zzknVarArr = this.zza;
        int length = zzknVarArr.length;
        for (int i10 = 0; i10 < 2; i10++) {
            zzkn zzknVar = zzknVarArr[i10];
            if (zzac(zzknVar)) {
                zzaj(zzknVar);
            }
        }
    }

    private final void zzW() {
        zzjr zzjrVarZzc = this.zzq.zzc();
        boolean z10 = this.zzA || (zzjrVarZzc != null && zzjrVarZzc.zza.zzp());
        zzkh zzkhVar = this.zzu;
        if (z10 != zzkhVar.zzg) {
            this.zzu = new zzkh(zzkhVar.zza, zzkhVar.zzb, zzkhVar.zzc, zzkhVar.zzd, zzkhVar.zze, zzkhVar.zzf, z10, zzkhVar.zzh, zzkhVar.zzi, zzkhVar.zzj, zzkhVar.zzk, zzkhVar.zzl, zzkhVar.zzm, zzkhVar.zzn, zzkhVar.zzp, zzkhVar.zzq, zzkhVar.zzr, zzkhVar.zzo);
        }
    }

    private final void zzX(zzur zzurVar, zzwl zzwlVar) {
        this.zzf.zze(this.zza, zzurVar, zzwlVar.zzc);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a1 A[LOOP:0: B:29:0x0091->B:36:0x00a1, LOOP_END] */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0091, code lost:
    
        r7 = (com.google.android.gms.internal.ads.zzjj) r11.zzo.get(r5 - 1);
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x009f -> B:37:0x00ac). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void zzY() {
        /*
            Method dump skipped, instruction units count: 317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzjm.zzY():void");
    }

    private final void zzZ(zzcn zzcnVar, zzss zzssVar, zzcn zzcnVar2, zzss zzssVar2, long j10) {
        if (!zzag(zzcnVar, zzssVar)) {
            zzby zzbyVar = zzssVar.zzb() ? zzby.zza : this.zzu.zzn;
            if (this.zzn.zzc().equals(zzbyVar)) {
                return;
            }
            this.zzn.zzg(zzbyVar);
            return;
        }
        zzcnVar.zze(zzcnVar.zzn(zzssVar.zza, this.zzl).zzd, this.zzk, 0L);
        zzhe zzheVar = this.zzO;
        zzaw zzawVar = this.zzk.zzk;
        int i10 = zzew.zza;
        zzheVar.zzd(zzawVar);
        if (j10 != -9223372036854775807L) {
            this.zzO.zze(zzs(zzcnVar, zzssVar.zza, j10));
            return;
        }
        if (zzew.zzU(!zzcnVar2.zzo() ? zzcnVar2.zze(zzcnVar2.zzn(zzssVar2.zza, this.zzl).zzd, this.zzk, 0L).zzc : null, this.zzk.zzc)) {
            return;
        }
        this.zzO.zze(-9223372036854775807L);
    }

    private final synchronized void zzaa(zzfok zzfokVar, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j10;
        boolean z10 = false;
        while (!Boolean.valueOf(((zzjd) zzfokVar).zza.zzw).booleanValue() && j10 > 0) {
            try {
                wait(j10);
            } catch (InterruptedException unused) {
                z10 = true;
            }
            j10 = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    private final boolean zzab() {
        zzjr zzjrVarZzc = this.zzq.zzc();
        return (zzjrVarZzc == null || zzjrVarZzc.zzd() == Long.MIN_VALUE) ? false : true;
    }

    private static boolean zzac(zzkn zzknVar) {
        return zzknVar.zzbc() != 0;
    }

    private final boolean zzad() {
        zzjr zzjrVarZzd = this.zzq.zzd();
        long j10 = zzjrVarZzd.zzf.zze;
        if (zzjrVarZzd.zzd) {
            return j10 == -9223372036854775807L || this.zzu.zzr < j10 || !zzaf();
        }
        return false;
    }

    private static boolean zzae(zzkh zzkhVar, zzck zzckVar) {
        zzss zzssVar = zzkhVar.zzb;
        zzcn zzcnVar = zzkhVar.zza;
        return zzcnVar.zzo() || zzcnVar.zzn(zzssVar.zza, zzckVar).zzg;
    }

    private final boolean zzaf() {
        zzkh zzkhVar = this.zzu;
        return zzkhVar.zzl && zzkhVar.zzm == 0;
    }

    private final boolean zzag(zzcn zzcnVar, zzss zzssVar) {
        if (!zzssVar.zzb() && !zzcnVar.zzo()) {
            zzcnVar.zze(zzcnVar.zzn(zzssVar.zza, this.zzl).zzd, this.zzk, 0L);
            if (this.zzk.zzb()) {
                zzcm zzcmVar = this.zzk;
                if (zzcmVar.zzi && zzcmVar.zzf != -9223372036854775807L) {
                    return true;
                }
            }
        }
        return false;
    }

    private static zzaf[] zzah(zzwe zzweVar) {
        int iZzc = zzweVar != null ? zzweVar.zzc() : 0;
        zzaf[] zzafVarArr = new zzaf[iZzc];
        for (int i10 = 0; i10 < iZzc; i10++) {
            zzafVarArr[i10] = zzweVar.zzd(i10);
        }
        return zzafVarArr;
    }

    private static final void zzai(zzkk zzkkVar) {
        zzkkVar.zzj();
        try {
            zzkkVar.zzc().zzp(zzkkVar.zza(), zzkkVar.zzg());
        } finally {
            zzkkVar.zzh(true);
        }
    }

    private static final void zzaj(zzkn zzknVar) {
        if (zzknVar.zzbc() == 2) {
            zzknVar.zzF();
        }
    }

    private static final void zzak(zzkn zzknVar, long j10) {
        zzknVar.zzC();
        if (zzknVar instanceof zzuv) {
            throw null;
        }
    }

    public static Object zze(zzcm zzcmVar, zzck zzckVar, int i10, boolean z10, Object obj, zzcn zzcnVar, zzcn zzcnVar2) {
        int iZza = zzcnVar.zza(obj);
        int iZzb = zzcnVar.zzb();
        int iZzi = iZza;
        int iZza2 = -1;
        for (int i11 = 0; i11 < iZzb && iZza2 == -1; i11++) {
            iZzi = zzcnVar.zzi(iZzi, zzckVar, zzcmVar, i10, z10);
            if (iZzi == -1) {
                iZza2 = -1;
                break;
            }
            iZza2 = zzcnVar2.zza(zzcnVar.zzf(iZzi));
        }
        if (iZza2 == -1) {
            return null;
        }
        return zzcnVar2.zzf(iZza2);
    }

    public static final /* synthetic */ void zzr(zzkk zzkkVar) {
        try {
            zzai(zzkkVar);
        } catch (zzhj e4) {
            zzee.zzc("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e4);
            throw new RuntimeException(e4);
        }
    }

    private final long zzs(zzcn zzcnVar, Object obj, long j10) {
        zzcnVar.zze(zzcnVar.zzn(obj, this.zzl).zzd, this.zzk, 0L);
        zzcm zzcmVar = this.zzk;
        if (zzcmVar.zzf != -9223372036854775807L && zzcmVar.zzb()) {
            zzcm zzcmVar2 = this.zzk;
            if (zzcmVar2.zzi) {
                return zzew.zzv(zzew.zzt(zzcmVar2.zzg) - this.zzk.zzf) - j10;
            }
        }
        return -9223372036854775807L;
    }

    private final long zzt() {
        return zzu(this.zzu.zzp);
    }

    private final long zzu(long j10) {
        zzjr zzjrVarZzc = this.zzq.zzc();
        if (zzjrVarZzc == null) {
            return 0L;
        }
        return Math.max(0L, j10 - (this.zzI - zzjrVarZzc.zze()));
    }

    private final long zzv(zzss zzssVar, long j10, boolean z10) {
        return zzw(zzssVar, j10, this.zzq.zzd() != this.zzq.zze(), z10);
    }

    private final long zzw(zzss zzssVar, long j10, boolean z10, boolean z11) throws zzhj {
        zzV();
        this.zzz = false;
        if (z11 || this.zzu.zze == 3) {
            zzS(2);
        }
        zzjr zzjrVarZzd = this.zzq.zzd();
        zzjr zzjrVarZzg = zzjrVarZzd;
        while (zzjrVarZzg != null && !zzssVar.equals(zzjrVarZzg.zzf.zza)) {
            zzjrVarZzg = zzjrVarZzg.zzg();
        }
        if (z10 || zzjrVarZzd != zzjrVarZzg || (zzjrVarZzg != null && zzjrVarZzg.zze() + j10 < 0)) {
            zzkn[] zzknVarArr = this.zza;
            int length = zzknVarArr.length;
            for (int i10 = 0; i10 < 2; i10++) {
                zzA(zzknVarArr[i10]);
            }
            if (zzjrVarZzg != null) {
                while (this.zzq.zzd() != zzjrVarZzg) {
                    this.zzq.zza();
                }
                this.zzq.zzm(zzjrVarZzg);
                zzjrVarZzg.zzp(1000000000000L);
                zzB();
            }
        }
        zzju zzjuVar = this.zzq;
        if (zzjrVarZzg != null) {
            zzjuVar.zzm(zzjrVarZzg);
            if (!zzjrVarZzg.zzd) {
                zzjrVarZzg.zzf = zzjrVarZzg.zzf.zzb(j10);
            } else if (zzjrVarZzg.zze) {
                j10 = zzjrVarZzg.zza.zze(j10);
                zzjrVarZzg.zza.zzj(j10 - this.zzm, false);
            }
            zzM(j10);
            zzI();
        } else {
            zzjuVar.zzi();
            zzM(j10);
        }
        zzE(false);
        this.zzh.zzi(2);
        return j10;
    }

    private final Pair zzx(zzcn zzcnVar) {
        long j10 = 0;
        if (zzcnVar.zzo()) {
            return Pair.create(zzkh.zzh(), 0L);
        }
        Pair pairZzl = zzcnVar.zzl(this.zzk, this.zzl, zzcnVar.zzg(this.zzC), -9223372036854775807L);
        zzss zzssVarZzh = this.zzq.zzh(zzcnVar, pairZzl.first, 0L);
        long jLongValue = ((Long) pairZzl.second).longValue();
        if (zzssVarZzh.zzb()) {
            zzcnVar.zzn(zzssVarZzh.zza, this.zzl);
            if (zzssVarZzh.zzc == this.zzl.zze(zzssVarZzh.zzb)) {
                this.zzl.zzi();
            }
        } else {
            j10 = jLongValue;
        }
        return Pair.create(zzssVarZzh, Long.valueOf(j10));
    }

    private static Pair zzy(zzcn zzcnVar, zzjl zzjlVar, boolean z10, int i10, boolean z11, zzcm zzcmVar, zzck zzckVar) {
        int i11;
        long j10;
        zzcn zzcnVar2 = zzjlVar.zza;
        if (zzcnVar.zzo()) {
            return null;
        }
        zzcn zzcnVar3 = true == zzcnVar2.zzo() ? zzcnVar : zzcnVar2;
        try {
            Pair pairZzl = zzcnVar3.zzl(zzcmVar, zzckVar, zzjlVar.zzb, zzjlVar.zzc);
            if (zzcnVar.equals(zzcnVar3)) {
                return pairZzl;
            }
            if (zzcnVar.zza(pairZzl.first) == -1) {
                Object objZze = zze(zzcmVar, zzckVar, i10, z11, pairZzl.first, zzcnVar3, zzcnVar);
                if (objZze != null) {
                    i11 = zzcnVar.zzn(objZze, zzckVar).zzd;
                    j10 = -9223372036854775807L;
                }
                return null;
            }
            if (!zzcnVar3.zzn(pairZzl.first, zzckVar).zzg || zzcnVar3.zze(zzckVar.zzd, zzcmVar, 0L).zzo != zzcnVar3.zza(pairZzl.first)) {
                return pairZzl;
            }
            i11 = zzcnVar.zzn(pairZzl.first, zzckVar).zzd;
            j10 = zzjlVar.zzc;
            return zzcnVar.zzl(zzcmVar, zzckVar, i11, j10);
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00bd  */
    private final zzkh zzz(zzss zzssVar, long j10, long j11, long j12, boolean z10, int i10) {
        List listZzo;
        zzur zzurVar;
        zzwl zzwlVar;
        this.zzK = (!this.zzK && j10 == this.zzu.zzr && zzssVar.equals(this.zzu.zzb)) ? false : true;
        zzL();
        zzkh zzkhVar = this.zzu;
        zzur zzurVarZzh = zzkhVar.zzh;
        zzwl zzwlVarZzi = zzkhVar.zzi;
        List list = zzkhVar.zzj;
        if (!this.zzr.zzi()) {
            if (zzssVar.equals(this.zzu.zzb)) {
                listZzo = list;
            } else {
                zzurVar = zzur.zza;
                zzwlVar = this.zze;
                listZzo = zzfqk.zzo();
            }
            if (z10) {
                this.zzv.zzd(i10);
            }
            return this.zzu.zzb(zzssVar, j10, j11, j12, zzt(), zzurVar, zzwlVar, listZzo);
        }
        zzjr zzjrVarZzd = this.zzq.zzd();
        zzurVarZzh = zzjrVarZzd == null ? zzur.zza : zzjrVarZzd.zzh();
        zzwlVarZzi = zzjrVarZzd == null ? this.zze : zzjrVarZzd.zzi();
        zzwe[] zzweVarArr = zzwlVarZzi.zzc;
        zzfqh zzfqhVar = new zzfqh();
        boolean z11 = false;
        for (zzwe zzweVar : zzweVarArr) {
            if (zzweVar != null) {
                zzbq zzbqVar = zzweVar.zzd(0).zzk;
                if (zzbqVar == null) {
                    zzfqhVar.zzf(new zzbq(-9223372036854775807L, new zzbp[0]));
                } else {
                    zzfqhVar.zzf(zzbqVar);
                    z11 = true;
                }
            }
        }
        zzfqk zzfqkVarZzi = z11 ? zzfqhVar.zzi() : zzfqk.zzo();
        if (zzjrVarZzd != null) {
            zzjs zzjsVar = zzjrVarZzd.zzf;
            if (zzjsVar.zzc != j11) {
                zzjrVarZzd.zzf = zzjsVar.zza(j11);
            }
        }
        listZzo = zzfqkVarZzi;
        zzurVar = zzurVarZzh;
        zzwlVar = zzwlVarZzi;
        if (z10) {
            this.zzv.zzd(i10);
        }
        return this.zzu.zzb(zzssVar, j10, j11, j12, zzt(), zzurVar, zzwlVar, listZzo);
    }

    /* JADX WARN: Code duplicated, block: B:252:0x056c  */
    /* JADX WARN: Code duplicated, block: B:370:0x076e  */
    /* JADX WARN: Code duplicated, block: B:436:0x087b A[Catch: RuntimeException -> 0x0aab, IOException -> 0x0ad6, zzru -> 0x0adb, zzfh -> 0x0ae0, zzbu -> 0x0ae5, zzpr -> 0x0afc, zzhj -> 0x0b05, TryCatch #9 {zzbu -> 0x0ae5, zzfh -> 0x0ae0, zzhj -> 0x0b05, zzpr -> 0x0afc, zzru -> 0x0adb, IOException -> 0x0ad6, RuntimeException -> 0x0aab, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x001b, B:12:0x0022, B:14:0x0026, B:16:0x002a, B:18:0x0030, B:19:0x0037, B:23:0x003e, B:25:0x0047, B:27:0x0055, B:28:0x0058, B:29:0x005d, B:30:0x0068, B:31:0x0077, B:32:0x007c, B:33:0x0090, B:34:0x00a2, B:36:0x00b1, B:37:0x00b5, B:38:0x00c2, B:40:0x00d1, B:41:0x00ed, B:42:0x00fd, B:43:0x0106, B:45:0x0118, B:46:0x0124, B:47:0x0134, B:48:0x013d, B:52:0x0144, B:54:0x014c, B:56:0x0150, B:58:0x0156, B:60:0x015e, B:62:0x0166, B:63:0x0169, B:65:0x016e, B:72:0x017b, B:73:0x017c, B:77:0x0183, B:79:0x0191, B:80:0x0196, B:82:0x01a6, B:83:0x01ab, B:85:0x01c2, B:87:0x01c6, B:89:0x01d4, B:93:0x01de, B:95:0x01e3, B:97:0x01e9, B:101:0x01f1, B:103:0x01f9, B:105:0x021f, B:109:0x0228, B:111:0x024a, B:112:0x024d, B:113:0x0253, B:115:0x0258, B:117:0x0268, B:119:0x026e, B:120:0x0272, B:122:0x0276, B:123:0x027b, B:124:0x0280, B:128:0x02a1, B:130:0x02ac, B:125:0x0284, B:127:0x028e, B:131:0x02b9, B:133:0x02c5, B:134:0x02cc, B:135:0x02d1, B:137:0x02dd, B:139:0x0305, B:140:0x0326, B:142:0x0337, B:143:0x033a, B:151:0x0346, B:152:0x0347, B:153:0x034e, B:154:0x0356, B:155:0x036b, B:157:0x0397, B:222:0x04b9, B:207:0x0485, B:206:0x0481, B:231:0x04d0, B:232:0x04e0, B:158:0x03ba, B:162:0x03cd, B:164:0x03dd, B:166:0x03f4, B:168:0x03fe, B:233:0x04e1, B:235:0x04f6, B:238:0x0500, B:240:0x050f, B:242:0x051b, B:244:0x054a, B:245:0x054f, B:246:0x0553, B:248:0x0557, B:250:0x0564, B:319:0x069d, B:321:0x06a5, B:323:0x06ad, B:326:0x06b2, B:327:0x06be, B:329:0x06c4, B:331:0x06cc, B:334:0x06dc, B:336:0x06e2, B:337:0x06fc, B:339:0x0702, B:341:0x0707, B:343:0x070c, B:345:0x0710, B:347:0x0716, B:349:0x071a, B:351:0x0722, B:353:0x0728, B:355:0x0732, B:358:0x0738, B:359:0x073b, B:361:0x0744, B:363:0x0756, B:365:0x075e, B:367:0x0766, B:371:0x076f, B:374:0x079a, B:379:0x07a6, B:381:0x07b2, B:382:0x07b7, B:384:0x07c7, B:385:0x07dd, B:387:0x07e3, B:389:0x07eb, B:391:0x07f2, B:395:0x07fb, B:400:0x080a, B:406:0x0817, B:408:0x081d, B:418:0x0830, B:419:0x0833, B:421:0x0842, B:423:0x0848, B:427:0x0855, B:429:0x085d, B:431:0x0861, B:432:0x086c, B:434:0x0872, B:435:0x0876, B:487:0x0950, B:490:0x0958, B:492:0x095d, B:494:0x0965, B:496:0x0973, B:497:0x097a, B:498:0x097e, B:500:0x0984, B:502:0x098d, B:504:0x0993, B:506:0x099e, B:507:0x09a2, B:514:0x09c1, B:516:0x09c7, B:520:0x09d0, B:522:0x09d4, B:527:0x09dd, B:529:0x09e3, B:531:0x0a3f, B:533:0x0a44, B:542:0x0a55, B:544:0x0a59, B:545:0x0a61, B:546:0x0a68, B:508:0x09a5, B:511:0x09b3, B:512:0x09ba, B:436:0x087b, B:470:0x090c, B:472:0x0912, B:474:0x0916, B:478:0x091f, B:480:0x092d, B:482:0x0935, B:484:0x093f, B:485:0x0944, B:486:0x0949, B:439:0x0884, B:441:0x0888, B:467:0x08fc, B:469:0x0908, B:445:0x0892, B:447:0x0896, B:449:0x08a8, B:451:0x08b6, B:453:0x08c2, B:457:0x08cb, B:459:0x08d5, B:465:0x08e0, B:420:0x083b, B:253:0x0571, B:255:0x0577, B:258:0x057d, B:261:0x0588, B:263:0x058e, B:266:0x059c, B:268:0x05a2, B:269:0x05aa, B:270:0x05ad, B:272:0x05b5, B:274:0x05c3, B:276:0x05f6, B:278:0x0600, B:281:0x060b, B:283:0x0613, B:284:0x0616, B:286:0x061a, B:288:0x0620, B:290:0x062a, B:292:0x0634, B:294:0x0645, B:296:0x064b, B:297:0x0656, B:298:0x0659, B:300:0x0662, B:303:0x0667, B:305:0x066d, B:307:0x0675, B:309:0x067b, B:311:0x0681, B:315:0x068f, B:317:0x0697, B:318:0x069a, B:249:0x0561, B:547:0x0a6d, B:551:0x0a74, B:552:0x0a7c, B:556:0x0a9a), top: B:617:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:438:0x0882  */
    /* JADX WARN: Code duplicated, block: B:439:0x0884 A[Catch: RuntimeException -> 0x0aab, IOException -> 0x0ad6, zzru -> 0x0adb, zzfh -> 0x0ae0, zzbu -> 0x0ae5, zzpr -> 0x0afc, zzhj -> 0x0b05, TryCatch #9 {zzbu -> 0x0ae5, zzfh -> 0x0ae0, zzhj -> 0x0b05, zzpr -> 0x0afc, zzru -> 0x0adb, IOException -> 0x0ad6, RuntimeException -> 0x0aab, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x001b, B:12:0x0022, B:14:0x0026, B:16:0x002a, B:18:0x0030, B:19:0x0037, B:23:0x003e, B:25:0x0047, B:27:0x0055, B:28:0x0058, B:29:0x005d, B:30:0x0068, B:31:0x0077, B:32:0x007c, B:33:0x0090, B:34:0x00a2, B:36:0x00b1, B:37:0x00b5, B:38:0x00c2, B:40:0x00d1, B:41:0x00ed, B:42:0x00fd, B:43:0x0106, B:45:0x0118, B:46:0x0124, B:47:0x0134, B:48:0x013d, B:52:0x0144, B:54:0x014c, B:56:0x0150, B:58:0x0156, B:60:0x015e, B:62:0x0166, B:63:0x0169, B:65:0x016e, B:72:0x017b, B:73:0x017c, B:77:0x0183, B:79:0x0191, B:80:0x0196, B:82:0x01a6, B:83:0x01ab, B:85:0x01c2, B:87:0x01c6, B:89:0x01d4, B:93:0x01de, B:95:0x01e3, B:97:0x01e9, B:101:0x01f1, B:103:0x01f9, B:105:0x021f, B:109:0x0228, B:111:0x024a, B:112:0x024d, B:113:0x0253, B:115:0x0258, B:117:0x0268, B:119:0x026e, B:120:0x0272, B:122:0x0276, B:123:0x027b, B:124:0x0280, B:128:0x02a1, B:130:0x02ac, B:125:0x0284, B:127:0x028e, B:131:0x02b9, B:133:0x02c5, B:134:0x02cc, B:135:0x02d1, B:137:0x02dd, B:139:0x0305, B:140:0x0326, B:142:0x0337, B:143:0x033a, B:151:0x0346, B:152:0x0347, B:153:0x034e, B:154:0x0356, B:155:0x036b, B:157:0x0397, B:222:0x04b9, B:207:0x0485, B:206:0x0481, B:231:0x04d0, B:232:0x04e0, B:158:0x03ba, B:162:0x03cd, B:164:0x03dd, B:166:0x03f4, B:168:0x03fe, B:233:0x04e1, B:235:0x04f6, B:238:0x0500, B:240:0x050f, B:242:0x051b, B:244:0x054a, B:245:0x054f, B:246:0x0553, B:248:0x0557, B:250:0x0564, B:319:0x069d, B:321:0x06a5, B:323:0x06ad, B:326:0x06b2, B:327:0x06be, B:329:0x06c4, B:331:0x06cc, B:334:0x06dc, B:336:0x06e2, B:337:0x06fc, B:339:0x0702, B:341:0x0707, B:343:0x070c, B:345:0x0710, B:347:0x0716, B:349:0x071a, B:351:0x0722, B:353:0x0728, B:355:0x0732, B:358:0x0738, B:359:0x073b, B:361:0x0744, B:363:0x0756, B:365:0x075e, B:367:0x0766, B:371:0x076f, B:374:0x079a, B:379:0x07a6, B:381:0x07b2, B:382:0x07b7, B:384:0x07c7, B:385:0x07dd, B:387:0x07e3, B:389:0x07eb, B:391:0x07f2, B:395:0x07fb, B:400:0x080a, B:406:0x0817, B:408:0x081d, B:418:0x0830, B:419:0x0833, B:421:0x0842, B:423:0x0848, B:427:0x0855, B:429:0x085d, B:431:0x0861, B:432:0x086c, B:434:0x0872, B:435:0x0876, B:487:0x0950, B:490:0x0958, B:492:0x095d, B:494:0x0965, B:496:0x0973, B:497:0x097a, B:498:0x097e, B:500:0x0984, B:502:0x098d, B:504:0x0993, B:506:0x099e, B:507:0x09a2, B:514:0x09c1, B:516:0x09c7, B:520:0x09d0, B:522:0x09d4, B:527:0x09dd, B:529:0x09e3, B:531:0x0a3f, B:533:0x0a44, B:542:0x0a55, B:544:0x0a59, B:545:0x0a61, B:546:0x0a68, B:508:0x09a5, B:511:0x09b3, B:512:0x09ba, B:436:0x087b, B:470:0x090c, B:472:0x0912, B:474:0x0916, B:478:0x091f, B:480:0x092d, B:482:0x0935, B:484:0x093f, B:485:0x0944, B:486:0x0949, B:439:0x0884, B:441:0x0888, B:467:0x08fc, B:469:0x0908, B:445:0x0892, B:447:0x0896, B:449:0x08a8, B:451:0x08b6, B:453:0x08c2, B:457:0x08cb, B:459:0x08d5, B:465:0x08e0, B:420:0x083b, B:253:0x0571, B:255:0x0577, B:258:0x057d, B:261:0x0588, B:263:0x058e, B:266:0x059c, B:268:0x05a2, B:269:0x05aa, B:270:0x05ad, B:272:0x05b5, B:274:0x05c3, B:276:0x05f6, B:278:0x0600, B:281:0x060b, B:283:0x0613, B:284:0x0616, B:286:0x061a, B:288:0x0620, B:290:0x062a, B:292:0x0634, B:294:0x0645, B:296:0x064b, B:297:0x0656, B:298:0x0659, B:300:0x0662, B:303:0x0667, B:305:0x066d, B:307:0x0675, B:309:0x067b, B:311:0x0681, B:315:0x068f, B:317:0x0697, B:318:0x069a, B:249:0x0561, B:547:0x0a6d, B:551:0x0a74, B:552:0x0a7c, B:556:0x0a9a), top: B:617:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:441:0x0888 A[Catch: RuntimeException -> 0x0aab, IOException -> 0x0ad6, zzru -> 0x0adb, zzfh -> 0x0ae0, zzbu -> 0x0ae5, zzpr -> 0x0afc, zzhj -> 0x0b05, TryCatch #9 {zzbu -> 0x0ae5, zzfh -> 0x0ae0, zzhj -> 0x0b05, zzpr -> 0x0afc, zzru -> 0x0adb, IOException -> 0x0ad6, RuntimeException -> 0x0aab, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x001b, B:12:0x0022, B:14:0x0026, B:16:0x002a, B:18:0x0030, B:19:0x0037, B:23:0x003e, B:25:0x0047, B:27:0x0055, B:28:0x0058, B:29:0x005d, B:30:0x0068, B:31:0x0077, B:32:0x007c, B:33:0x0090, B:34:0x00a2, B:36:0x00b1, B:37:0x00b5, B:38:0x00c2, B:40:0x00d1, B:41:0x00ed, B:42:0x00fd, B:43:0x0106, B:45:0x0118, B:46:0x0124, B:47:0x0134, B:48:0x013d, B:52:0x0144, B:54:0x014c, B:56:0x0150, B:58:0x0156, B:60:0x015e, B:62:0x0166, B:63:0x0169, B:65:0x016e, B:72:0x017b, B:73:0x017c, B:77:0x0183, B:79:0x0191, B:80:0x0196, B:82:0x01a6, B:83:0x01ab, B:85:0x01c2, B:87:0x01c6, B:89:0x01d4, B:93:0x01de, B:95:0x01e3, B:97:0x01e9, B:101:0x01f1, B:103:0x01f9, B:105:0x021f, B:109:0x0228, B:111:0x024a, B:112:0x024d, B:113:0x0253, B:115:0x0258, B:117:0x0268, B:119:0x026e, B:120:0x0272, B:122:0x0276, B:123:0x027b, B:124:0x0280, B:128:0x02a1, B:130:0x02ac, B:125:0x0284, B:127:0x028e, B:131:0x02b9, B:133:0x02c5, B:134:0x02cc, B:135:0x02d1, B:137:0x02dd, B:139:0x0305, B:140:0x0326, B:142:0x0337, B:143:0x033a, B:151:0x0346, B:152:0x0347, B:153:0x034e, B:154:0x0356, B:155:0x036b, B:157:0x0397, B:222:0x04b9, B:207:0x0485, B:206:0x0481, B:231:0x04d0, B:232:0x04e0, B:158:0x03ba, B:162:0x03cd, B:164:0x03dd, B:166:0x03f4, B:168:0x03fe, B:233:0x04e1, B:235:0x04f6, B:238:0x0500, B:240:0x050f, B:242:0x051b, B:244:0x054a, B:245:0x054f, B:246:0x0553, B:248:0x0557, B:250:0x0564, B:319:0x069d, B:321:0x06a5, B:323:0x06ad, B:326:0x06b2, B:327:0x06be, B:329:0x06c4, B:331:0x06cc, B:334:0x06dc, B:336:0x06e2, B:337:0x06fc, B:339:0x0702, B:341:0x0707, B:343:0x070c, B:345:0x0710, B:347:0x0716, B:349:0x071a, B:351:0x0722, B:353:0x0728, B:355:0x0732, B:358:0x0738, B:359:0x073b, B:361:0x0744, B:363:0x0756, B:365:0x075e, B:367:0x0766, B:371:0x076f, B:374:0x079a, B:379:0x07a6, B:381:0x07b2, B:382:0x07b7, B:384:0x07c7, B:385:0x07dd, B:387:0x07e3, B:389:0x07eb, B:391:0x07f2, B:395:0x07fb, B:400:0x080a, B:406:0x0817, B:408:0x081d, B:418:0x0830, B:419:0x0833, B:421:0x0842, B:423:0x0848, B:427:0x0855, B:429:0x085d, B:431:0x0861, B:432:0x086c, B:434:0x0872, B:435:0x0876, B:487:0x0950, B:490:0x0958, B:492:0x095d, B:494:0x0965, B:496:0x0973, B:497:0x097a, B:498:0x097e, B:500:0x0984, B:502:0x098d, B:504:0x0993, B:506:0x099e, B:507:0x09a2, B:514:0x09c1, B:516:0x09c7, B:520:0x09d0, B:522:0x09d4, B:527:0x09dd, B:529:0x09e3, B:531:0x0a3f, B:533:0x0a44, B:542:0x0a55, B:544:0x0a59, B:545:0x0a61, B:546:0x0a68, B:508:0x09a5, B:511:0x09b3, B:512:0x09ba, B:436:0x087b, B:470:0x090c, B:472:0x0912, B:474:0x0916, B:478:0x091f, B:480:0x092d, B:482:0x0935, B:484:0x093f, B:485:0x0944, B:486:0x0949, B:439:0x0884, B:441:0x0888, B:467:0x08fc, B:469:0x0908, B:445:0x0892, B:447:0x0896, B:449:0x08a8, B:451:0x08b6, B:453:0x08c2, B:457:0x08cb, B:459:0x08d5, B:465:0x08e0, B:420:0x083b, B:253:0x0571, B:255:0x0577, B:258:0x057d, B:261:0x0588, B:263:0x058e, B:266:0x059c, B:268:0x05a2, B:269:0x05aa, B:270:0x05ad, B:272:0x05b5, B:274:0x05c3, B:276:0x05f6, B:278:0x0600, B:281:0x060b, B:283:0x0613, B:284:0x0616, B:286:0x061a, B:288:0x0620, B:290:0x062a, B:292:0x0634, B:294:0x0645, B:296:0x064b, B:297:0x0656, B:298:0x0659, B:300:0x0662, B:303:0x0667, B:305:0x066d, B:307:0x0675, B:309:0x067b, B:311:0x0681, B:315:0x068f, B:317:0x0697, B:318:0x069a, B:249:0x0561, B:547:0x0a6d, B:551:0x0a74, B:552:0x0a7c, B:556:0x0a9a), top: B:617:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:443:0x088e  */
    /* JADX WARN: Code duplicated, block: B:444:0x0890  */
    /* JADX WARN: Code duplicated, block: B:445:0x0892 A[Catch: RuntimeException -> 0x0aab, IOException -> 0x0ad6, zzru -> 0x0adb, zzfh -> 0x0ae0, zzbu -> 0x0ae5, zzpr -> 0x0afc, zzhj -> 0x0b05, TryCatch #9 {zzbu -> 0x0ae5, zzfh -> 0x0ae0, zzhj -> 0x0b05, zzpr -> 0x0afc, zzru -> 0x0adb, IOException -> 0x0ad6, RuntimeException -> 0x0aab, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x001b, B:12:0x0022, B:14:0x0026, B:16:0x002a, B:18:0x0030, B:19:0x0037, B:23:0x003e, B:25:0x0047, B:27:0x0055, B:28:0x0058, B:29:0x005d, B:30:0x0068, B:31:0x0077, B:32:0x007c, B:33:0x0090, B:34:0x00a2, B:36:0x00b1, B:37:0x00b5, B:38:0x00c2, B:40:0x00d1, B:41:0x00ed, B:42:0x00fd, B:43:0x0106, B:45:0x0118, B:46:0x0124, B:47:0x0134, B:48:0x013d, B:52:0x0144, B:54:0x014c, B:56:0x0150, B:58:0x0156, B:60:0x015e, B:62:0x0166, B:63:0x0169, B:65:0x016e, B:72:0x017b, B:73:0x017c, B:77:0x0183, B:79:0x0191, B:80:0x0196, B:82:0x01a6, B:83:0x01ab, B:85:0x01c2, B:87:0x01c6, B:89:0x01d4, B:93:0x01de, B:95:0x01e3, B:97:0x01e9, B:101:0x01f1, B:103:0x01f9, B:105:0x021f, B:109:0x0228, B:111:0x024a, B:112:0x024d, B:113:0x0253, B:115:0x0258, B:117:0x0268, B:119:0x026e, B:120:0x0272, B:122:0x0276, B:123:0x027b, B:124:0x0280, B:128:0x02a1, B:130:0x02ac, B:125:0x0284, B:127:0x028e, B:131:0x02b9, B:133:0x02c5, B:134:0x02cc, B:135:0x02d1, B:137:0x02dd, B:139:0x0305, B:140:0x0326, B:142:0x0337, B:143:0x033a, B:151:0x0346, B:152:0x0347, B:153:0x034e, B:154:0x0356, B:155:0x036b, B:157:0x0397, B:222:0x04b9, B:207:0x0485, B:206:0x0481, B:231:0x04d0, B:232:0x04e0, B:158:0x03ba, B:162:0x03cd, B:164:0x03dd, B:166:0x03f4, B:168:0x03fe, B:233:0x04e1, B:235:0x04f6, B:238:0x0500, B:240:0x050f, B:242:0x051b, B:244:0x054a, B:245:0x054f, B:246:0x0553, B:248:0x0557, B:250:0x0564, B:319:0x069d, B:321:0x06a5, B:323:0x06ad, B:326:0x06b2, B:327:0x06be, B:329:0x06c4, B:331:0x06cc, B:334:0x06dc, B:336:0x06e2, B:337:0x06fc, B:339:0x0702, B:341:0x0707, B:343:0x070c, B:345:0x0710, B:347:0x0716, B:349:0x071a, B:351:0x0722, B:353:0x0728, B:355:0x0732, B:358:0x0738, B:359:0x073b, B:361:0x0744, B:363:0x0756, B:365:0x075e, B:367:0x0766, B:371:0x076f, B:374:0x079a, B:379:0x07a6, B:381:0x07b2, B:382:0x07b7, B:384:0x07c7, B:385:0x07dd, B:387:0x07e3, B:389:0x07eb, B:391:0x07f2, B:395:0x07fb, B:400:0x080a, B:406:0x0817, B:408:0x081d, B:418:0x0830, B:419:0x0833, B:421:0x0842, B:423:0x0848, B:427:0x0855, B:429:0x085d, B:431:0x0861, B:432:0x086c, B:434:0x0872, B:435:0x0876, B:487:0x0950, B:490:0x0958, B:492:0x095d, B:494:0x0965, B:496:0x0973, B:497:0x097a, B:498:0x097e, B:500:0x0984, B:502:0x098d, B:504:0x0993, B:506:0x099e, B:507:0x09a2, B:514:0x09c1, B:516:0x09c7, B:520:0x09d0, B:522:0x09d4, B:527:0x09dd, B:529:0x09e3, B:531:0x0a3f, B:533:0x0a44, B:542:0x0a55, B:544:0x0a59, B:545:0x0a61, B:546:0x0a68, B:508:0x09a5, B:511:0x09b3, B:512:0x09ba, B:436:0x087b, B:470:0x090c, B:472:0x0912, B:474:0x0916, B:478:0x091f, B:480:0x092d, B:482:0x0935, B:484:0x093f, B:485:0x0944, B:486:0x0949, B:439:0x0884, B:441:0x0888, B:467:0x08fc, B:469:0x0908, B:445:0x0892, B:447:0x0896, B:449:0x08a8, B:451:0x08b6, B:453:0x08c2, B:457:0x08cb, B:459:0x08d5, B:465:0x08e0, B:420:0x083b, B:253:0x0571, B:255:0x0577, B:258:0x057d, B:261:0x0588, B:263:0x058e, B:266:0x059c, B:268:0x05a2, B:269:0x05aa, B:270:0x05ad, B:272:0x05b5, B:274:0x05c3, B:276:0x05f6, B:278:0x0600, B:281:0x060b, B:283:0x0613, B:284:0x0616, B:286:0x061a, B:288:0x0620, B:290:0x062a, B:292:0x0634, B:294:0x0645, B:296:0x064b, B:297:0x0656, B:298:0x0659, B:300:0x0662, B:303:0x0667, B:305:0x066d, B:307:0x0675, B:309:0x067b, B:311:0x0681, B:315:0x068f, B:317:0x0697, B:318:0x069a, B:249:0x0561, B:547:0x0a6d, B:551:0x0a74, B:552:0x0a7c, B:556:0x0a9a), top: B:617:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:447:0x0896 A[Catch: RuntimeException -> 0x0aab, IOException -> 0x0ad6, zzru -> 0x0adb, zzfh -> 0x0ae0, zzbu -> 0x0ae5, zzpr -> 0x0afc, zzhj -> 0x0b05, TryCatch #9 {zzbu -> 0x0ae5, zzfh -> 0x0ae0, zzhj -> 0x0b05, zzpr -> 0x0afc, zzru -> 0x0adb, IOException -> 0x0ad6, RuntimeException -> 0x0aab, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x001b, B:12:0x0022, B:14:0x0026, B:16:0x002a, B:18:0x0030, B:19:0x0037, B:23:0x003e, B:25:0x0047, B:27:0x0055, B:28:0x0058, B:29:0x005d, B:30:0x0068, B:31:0x0077, B:32:0x007c, B:33:0x0090, B:34:0x00a2, B:36:0x00b1, B:37:0x00b5, B:38:0x00c2, B:40:0x00d1, B:41:0x00ed, B:42:0x00fd, B:43:0x0106, B:45:0x0118, B:46:0x0124, B:47:0x0134, B:48:0x013d, B:52:0x0144, B:54:0x014c, B:56:0x0150, B:58:0x0156, B:60:0x015e, B:62:0x0166, B:63:0x0169, B:65:0x016e, B:72:0x017b, B:73:0x017c, B:77:0x0183, B:79:0x0191, B:80:0x0196, B:82:0x01a6, B:83:0x01ab, B:85:0x01c2, B:87:0x01c6, B:89:0x01d4, B:93:0x01de, B:95:0x01e3, B:97:0x01e9, B:101:0x01f1, B:103:0x01f9, B:105:0x021f, B:109:0x0228, B:111:0x024a, B:112:0x024d, B:113:0x0253, B:115:0x0258, B:117:0x0268, B:119:0x026e, B:120:0x0272, B:122:0x0276, B:123:0x027b, B:124:0x0280, B:128:0x02a1, B:130:0x02ac, B:125:0x0284, B:127:0x028e, B:131:0x02b9, B:133:0x02c5, B:134:0x02cc, B:135:0x02d1, B:137:0x02dd, B:139:0x0305, B:140:0x0326, B:142:0x0337, B:143:0x033a, B:151:0x0346, B:152:0x0347, B:153:0x034e, B:154:0x0356, B:155:0x036b, B:157:0x0397, B:222:0x04b9, B:207:0x0485, B:206:0x0481, B:231:0x04d0, B:232:0x04e0, B:158:0x03ba, B:162:0x03cd, B:164:0x03dd, B:166:0x03f4, B:168:0x03fe, B:233:0x04e1, B:235:0x04f6, B:238:0x0500, B:240:0x050f, B:242:0x051b, B:244:0x054a, B:245:0x054f, B:246:0x0553, B:248:0x0557, B:250:0x0564, B:319:0x069d, B:321:0x06a5, B:323:0x06ad, B:326:0x06b2, B:327:0x06be, B:329:0x06c4, B:331:0x06cc, B:334:0x06dc, B:336:0x06e2, B:337:0x06fc, B:339:0x0702, B:341:0x0707, B:343:0x070c, B:345:0x0710, B:347:0x0716, B:349:0x071a, B:351:0x0722, B:353:0x0728, B:355:0x0732, B:358:0x0738, B:359:0x073b, B:361:0x0744, B:363:0x0756, B:365:0x075e, B:367:0x0766, B:371:0x076f, B:374:0x079a, B:379:0x07a6, B:381:0x07b2, B:382:0x07b7, B:384:0x07c7, B:385:0x07dd, B:387:0x07e3, B:389:0x07eb, B:391:0x07f2, B:395:0x07fb, B:400:0x080a, B:406:0x0817, B:408:0x081d, B:418:0x0830, B:419:0x0833, B:421:0x0842, B:423:0x0848, B:427:0x0855, B:429:0x085d, B:431:0x0861, B:432:0x086c, B:434:0x0872, B:435:0x0876, B:487:0x0950, B:490:0x0958, B:492:0x095d, B:494:0x0965, B:496:0x0973, B:497:0x097a, B:498:0x097e, B:500:0x0984, B:502:0x098d, B:504:0x0993, B:506:0x099e, B:507:0x09a2, B:514:0x09c1, B:516:0x09c7, B:520:0x09d0, B:522:0x09d4, B:527:0x09dd, B:529:0x09e3, B:531:0x0a3f, B:533:0x0a44, B:542:0x0a55, B:544:0x0a59, B:545:0x0a61, B:546:0x0a68, B:508:0x09a5, B:511:0x09b3, B:512:0x09ba, B:436:0x087b, B:470:0x090c, B:472:0x0912, B:474:0x0916, B:478:0x091f, B:480:0x092d, B:482:0x0935, B:484:0x093f, B:485:0x0944, B:486:0x0949, B:439:0x0884, B:441:0x0888, B:467:0x08fc, B:469:0x0908, B:445:0x0892, B:447:0x0896, B:449:0x08a8, B:451:0x08b6, B:453:0x08c2, B:457:0x08cb, B:459:0x08d5, B:465:0x08e0, B:420:0x083b, B:253:0x0571, B:255:0x0577, B:258:0x057d, B:261:0x0588, B:263:0x058e, B:266:0x059c, B:268:0x05a2, B:269:0x05aa, B:270:0x05ad, B:272:0x05b5, B:274:0x05c3, B:276:0x05f6, B:278:0x0600, B:281:0x060b, B:283:0x0613, B:284:0x0616, B:286:0x061a, B:288:0x0620, B:290:0x062a, B:292:0x0634, B:294:0x0645, B:296:0x064b, B:297:0x0656, B:298:0x0659, B:300:0x0662, B:303:0x0667, B:305:0x066d, B:307:0x0675, B:309:0x067b, B:311:0x0681, B:315:0x068f, B:317:0x0697, B:318:0x069a, B:249:0x0561, B:547:0x0a6d, B:551:0x0a74, B:552:0x0a7c, B:556:0x0a9a), top: B:617:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:449:0x08a8 A[Catch: RuntimeException -> 0x0aab, IOException -> 0x0ad6, zzru -> 0x0adb, zzfh -> 0x0ae0, zzbu -> 0x0ae5, zzpr -> 0x0afc, zzhj -> 0x0b05, TryCatch #9 {zzbu -> 0x0ae5, zzfh -> 0x0ae0, zzhj -> 0x0b05, zzpr -> 0x0afc, zzru -> 0x0adb, IOException -> 0x0ad6, RuntimeException -> 0x0aab, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x001b, B:12:0x0022, B:14:0x0026, B:16:0x002a, B:18:0x0030, B:19:0x0037, B:23:0x003e, B:25:0x0047, B:27:0x0055, B:28:0x0058, B:29:0x005d, B:30:0x0068, B:31:0x0077, B:32:0x007c, B:33:0x0090, B:34:0x00a2, B:36:0x00b1, B:37:0x00b5, B:38:0x00c2, B:40:0x00d1, B:41:0x00ed, B:42:0x00fd, B:43:0x0106, B:45:0x0118, B:46:0x0124, B:47:0x0134, B:48:0x013d, B:52:0x0144, B:54:0x014c, B:56:0x0150, B:58:0x0156, B:60:0x015e, B:62:0x0166, B:63:0x0169, B:65:0x016e, B:72:0x017b, B:73:0x017c, B:77:0x0183, B:79:0x0191, B:80:0x0196, B:82:0x01a6, B:83:0x01ab, B:85:0x01c2, B:87:0x01c6, B:89:0x01d4, B:93:0x01de, B:95:0x01e3, B:97:0x01e9, B:101:0x01f1, B:103:0x01f9, B:105:0x021f, B:109:0x0228, B:111:0x024a, B:112:0x024d, B:113:0x0253, B:115:0x0258, B:117:0x0268, B:119:0x026e, B:120:0x0272, B:122:0x0276, B:123:0x027b, B:124:0x0280, B:128:0x02a1, B:130:0x02ac, B:125:0x0284, B:127:0x028e, B:131:0x02b9, B:133:0x02c5, B:134:0x02cc, B:135:0x02d1, B:137:0x02dd, B:139:0x0305, B:140:0x0326, B:142:0x0337, B:143:0x033a, B:151:0x0346, B:152:0x0347, B:153:0x034e, B:154:0x0356, B:155:0x036b, B:157:0x0397, B:222:0x04b9, B:207:0x0485, B:206:0x0481, B:231:0x04d0, B:232:0x04e0, B:158:0x03ba, B:162:0x03cd, B:164:0x03dd, B:166:0x03f4, B:168:0x03fe, B:233:0x04e1, B:235:0x04f6, B:238:0x0500, B:240:0x050f, B:242:0x051b, B:244:0x054a, B:245:0x054f, B:246:0x0553, B:248:0x0557, B:250:0x0564, B:319:0x069d, B:321:0x06a5, B:323:0x06ad, B:326:0x06b2, B:327:0x06be, B:329:0x06c4, B:331:0x06cc, B:334:0x06dc, B:336:0x06e2, B:337:0x06fc, B:339:0x0702, B:341:0x0707, B:343:0x070c, B:345:0x0710, B:347:0x0716, B:349:0x071a, B:351:0x0722, B:353:0x0728, B:355:0x0732, B:358:0x0738, B:359:0x073b, B:361:0x0744, B:363:0x0756, B:365:0x075e, B:367:0x0766, B:371:0x076f, B:374:0x079a, B:379:0x07a6, B:381:0x07b2, B:382:0x07b7, B:384:0x07c7, B:385:0x07dd, B:387:0x07e3, B:389:0x07eb, B:391:0x07f2, B:395:0x07fb, B:400:0x080a, B:406:0x0817, B:408:0x081d, B:418:0x0830, B:419:0x0833, B:421:0x0842, B:423:0x0848, B:427:0x0855, B:429:0x085d, B:431:0x0861, B:432:0x086c, B:434:0x0872, B:435:0x0876, B:487:0x0950, B:490:0x0958, B:492:0x095d, B:494:0x0965, B:496:0x0973, B:497:0x097a, B:498:0x097e, B:500:0x0984, B:502:0x098d, B:504:0x0993, B:506:0x099e, B:507:0x09a2, B:514:0x09c1, B:516:0x09c7, B:520:0x09d0, B:522:0x09d4, B:527:0x09dd, B:529:0x09e3, B:531:0x0a3f, B:533:0x0a44, B:542:0x0a55, B:544:0x0a59, B:545:0x0a61, B:546:0x0a68, B:508:0x09a5, B:511:0x09b3, B:512:0x09ba, B:436:0x087b, B:470:0x090c, B:472:0x0912, B:474:0x0916, B:478:0x091f, B:480:0x092d, B:482:0x0935, B:484:0x093f, B:485:0x0944, B:486:0x0949, B:439:0x0884, B:441:0x0888, B:467:0x08fc, B:469:0x0908, B:445:0x0892, B:447:0x0896, B:449:0x08a8, B:451:0x08b6, B:453:0x08c2, B:457:0x08cb, B:459:0x08d5, B:465:0x08e0, B:420:0x083b, B:253:0x0571, B:255:0x0577, B:258:0x057d, B:261:0x0588, B:263:0x058e, B:266:0x059c, B:268:0x05a2, B:269:0x05aa, B:270:0x05ad, B:272:0x05b5, B:274:0x05c3, B:276:0x05f6, B:278:0x0600, B:281:0x060b, B:283:0x0613, B:284:0x0616, B:286:0x061a, B:288:0x0620, B:290:0x062a, B:292:0x0634, B:294:0x0645, B:296:0x064b, B:297:0x0656, B:298:0x0659, B:300:0x0662, B:303:0x0667, B:305:0x066d, B:307:0x0675, B:309:0x067b, B:311:0x0681, B:315:0x068f, B:317:0x0697, B:318:0x069a, B:249:0x0561, B:547:0x0a6d, B:551:0x0a74, B:552:0x0a7c, B:556:0x0a9a), top: B:617:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:450:0x08b1  */
    /* JADX WARN: Code duplicated, block: B:456:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:462:0x08db  */
    /* JADX WARN: Code duplicated, block: B:469:0x0908 A[Catch: RuntimeException -> 0x0aab, IOException -> 0x0ad6, zzru -> 0x0adb, zzfh -> 0x0ae0, zzbu -> 0x0ae5, zzpr -> 0x0afc, zzhj -> 0x0b05, TryCatch #9 {zzbu -> 0x0ae5, zzfh -> 0x0ae0, zzhj -> 0x0b05, zzpr -> 0x0afc, zzru -> 0x0adb, IOException -> 0x0ad6, RuntimeException -> 0x0aab, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x001b, B:12:0x0022, B:14:0x0026, B:16:0x002a, B:18:0x0030, B:19:0x0037, B:23:0x003e, B:25:0x0047, B:27:0x0055, B:28:0x0058, B:29:0x005d, B:30:0x0068, B:31:0x0077, B:32:0x007c, B:33:0x0090, B:34:0x00a2, B:36:0x00b1, B:37:0x00b5, B:38:0x00c2, B:40:0x00d1, B:41:0x00ed, B:42:0x00fd, B:43:0x0106, B:45:0x0118, B:46:0x0124, B:47:0x0134, B:48:0x013d, B:52:0x0144, B:54:0x014c, B:56:0x0150, B:58:0x0156, B:60:0x015e, B:62:0x0166, B:63:0x0169, B:65:0x016e, B:72:0x017b, B:73:0x017c, B:77:0x0183, B:79:0x0191, B:80:0x0196, B:82:0x01a6, B:83:0x01ab, B:85:0x01c2, B:87:0x01c6, B:89:0x01d4, B:93:0x01de, B:95:0x01e3, B:97:0x01e9, B:101:0x01f1, B:103:0x01f9, B:105:0x021f, B:109:0x0228, B:111:0x024a, B:112:0x024d, B:113:0x0253, B:115:0x0258, B:117:0x0268, B:119:0x026e, B:120:0x0272, B:122:0x0276, B:123:0x027b, B:124:0x0280, B:128:0x02a1, B:130:0x02ac, B:125:0x0284, B:127:0x028e, B:131:0x02b9, B:133:0x02c5, B:134:0x02cc, B:135:0x02d1, B:137:0x02dd, B:139:0x0305, B:140:0x0326, B:142:0x0337, B:143:0x033a, B:151:0x0346, B:152:0x0347, B:153:0x034e, B:154:0x0356, B:155:0x036b, B:157:0x0397, B:222:0x04b9, B:207:0x0485, B:206:0x0481, B:231:0x04d0, B:232:0x04e0, B:158:0x03ba, B:162:0x03cd, B:164:0x03dd, B:166:0x03f4, B:168:0x03fe, B:233:0x04e1, B:235:0x04f6, B:238:0x0500, B:240:0x050f, B:242:0x051b, B:244:0x054a, B:245:0x054f, B:246:0x0553, B:248:0x0557, B:250:0x0564, B:319:0x069d, B:321:0x06a5, B:323:0x06ad, B:326:0x06b2, B:327:0x06be, B:329:0x06c4, B:331:0x06cc, B:334:0x06dc, B:336:0x06e2, B:337:0x06fc, B:339:0x0702, B:341:0x0707, B:343:0x070c, B:345:0x0710, B:347:0x0716, B:349:0x071a, B:351:0x0722, B:353:0x0728, B:355:0x0732, B:358:0x0738, B:359:0x073b, B:361:0x0744, B:363:0x0756, B:365:0x075e, B:367:0x0766, B:371:0x076f, B:374:0x079a, B:379:0x07a6, B:381:0x07b2, B:382:0x07b7, B:384:0x07c7, B:385:0x07dd, B:387:0x07e3, B:389:0x07eb, B:391:0x07f2, B:395:0x07fb, B:400:0x080a, B:406:0x0817, B:408:0x081d, B:418:0x0830, B:419:0x0833, B:421:0x0842, B:423:0x0848, B:427:0x0855, B:429:0x085d, B:431:0x0861, B:432:0x086c, B:434:0x0872, B:435:0x0876, B:487:0x0950, B:490:0x0958, B:492:0x095d, B:494:0x0965, B:496:0x0973, B:497:0x097a, B:498:0x097e, B:500:0x0984, B:502:0x098d, B:504:0x0993, B:506:0x099e, B:507:0x09a2, B:514:0x09c1, B:516:0x09c7, B:520:0x09d0, B:522:0x09d4, B:527:0x09dd, B:529:0x09e3, B:531:0x0a3f, B:533:0x0a44, B:542:0x0a55, B:544:0x0a59, B:545:0x0a61, B:546:0x0a68, B:508:0x09a5, B:511:0x09b3, B:512:0x09ba, B:436:0x087b, B:470:0x090c, B:472:0x0912, B:474:0x0916, B:478:0x091f, B:480:0x092d, B:482:0x0935, B:484:0x093f, B:485:0x0944, B:486:0x0949, B:439:0x0884, B:441:0x0888, B:467:0x08fc, B:469:0x0908, B:445:0x0892, B:447:0x0896, B:449:0x08a8, B:451:0x08b6, B:453:0x08c2, B:457:0x08cb, B:459:0x08d5, B:465:0x08e0, B:420:0x083b, B:253:0x0571, B:255:0x0577, B:258:0x057d, B:261:0x0588, B:263:0x058e, B:266:0x059c, B:268:0x05a2, B:269:0x05aa, B:270:0x05ad, B:272:0x05b5, B:274:0x05c3, B:276:0x05f6, B:278:0x0600, B:281:0x060b, B:283:0x0613, B:284:0x0616, B:286:0x061a, B:288:0x0620, B:290:0x062a, B:292:0x0634, B:294:0x0645, B:296:0x064b, B:297:0x0656, B:298:0x0659, B:300:0x0662, B:303:0x0667, B:305:0x066d, B:307:0x0675, B:309:0x067b, B:311:0x0681, B:315:0x068f, B:317:0x0697, B:318:0x069a, B:249:0x0561, B:547:0x0a6d, B:551:0x0a74, B:552:0x0a7c, B:556:0x0a9a), top: B:617:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:472:0x0912 A[Catch: RuntimeException -> 0x0aab, IOException -> 0x0ad6, zzru -> 0x0adb, zzfh -> 0x0ae0, zzbu -> 0x0ae5, zzpr -> 0x0afc, zzhj -> 0x0b05, TryCatch #9 {zzbu -> 0x0ae5, zzfh -> 0x0ae0, zzhj -> 0x0b05, zzpr -> 0x0afc, zzru -> 0x0adb, IOException -> 0x0ad6, RuntimeException -> 0x0aab, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x001b, B:12:0x0022, B:14:0x0026, B:16:0x002a, B:18:0x0030, B:19:0x0037, B:23:0x003e, B:25:0x0047, B:27:0x0055, B:28:0x0058, B:29:0x005d, B:30:0x0068, B:31:0x0077, B:32:0x007c, B:33:0x0090, B:34:0x00a2, B:36:0x00b1, B:37:0x00b5, B:38:0x00c2, B:40:0x00d1, B:41:0x00ed, B:42:0x00fd, B:43:0x0106, B:45:0x0118, B:46:0x0124, B:47:0x0134, B:48:0x013d, B:52:0x0144, B:54:0x014c, B:56:0x0150, B:58:0x0156, B:60:0x015e, B:62:0x0166, B:63:0x0169, B:65:0x016e, B:72:0x017b, B:73:0x017c, B:77:0x0183, B:79:0x0191, B:80:0x0196, B:82:0x01a6, B:83:0x01ab, B:85:0x01c2, B:87:0x01c6, B:89:0x01d4, B:93:0x01de, B:95:0x01e3, B:97:0x01e9, B:101:0x01f1, B:103:0x01f9, B:105:0x021f, B:109:0x0228, B:111:0x024a, B:112:0x024d, B:113:0x0253, B:115:0x0258, B:117:0x0268, B:119:0x026e, B:120:0x0272, B:122:0x0276, B:123:0x027b, B:124:0x0280, B:128:0x02a1, B:130:0x02ac, B:125:0x0284, B:127:0x028e, B:131:0x02b9, B:133:0x02c5, B:134:0x02cc, B:135:0x02d1, B:137:0x02dd, B:139:0x0305, B:140:0x0326, B:142:0x0337, B:143:0x033a, B:151:0x0346, B:152:0x0347, B:153:0x034e, B:154:0x0356, B:155:0x036b, B:157:0x0397, B:222:0x04b9, B:207:0x0485, B:206:0x0481, B:231:0x04d0, B:232:0x04e0, B:158:0x03ba, B:162:0x03cd, B:164:0x03dd, B:166:0x03f4, B:168:0x03fe, B:233:0x04e1, B:235:0x04f6, B:238:0x0500, B:240:0x050f, B:242:0x051b, B:244:0x054a, B:245:0x054f, B:246:0x0553, B:248:0x0557, B:250:0x0564, B:319:0x069d, B:321:0x06a5, B:323:0x06ad, B:326:0x06b2, B:327:0x06be, B:329:0x06c4, B:331:0x06cc, B:334:0x06dc, B:336:0x06e2, B:337:0x06fc, B:339:0x0702, B:341:0x0707, B:343:0x070c, B:345:0x0710, B:347:0x0716, B:349:0x071a, B:351:0x0722, B:353:0x0728, B:355:0x0732, B:358:0x0738, B:359:0x073b, B:361:0x0744, B:363:0x0756, B:365:0x075e, B:367:0x0766, B:371:0x076f, B:374:0x079a, B:379:0x07a6, B:381:0x07b2, B:382:0x07b7, B:384:0x07c7, B:385:0x07dd, B:387:0x07e3, B:389:0x07eb, B:391:0x07f2, B:395:0x07fb, B:400:0x080a, B:406:0x0817, B:408:0x081d, B:418:0x0830, B:419:0x0833, B:421:0x0842, B:423:0x0848, B:427:0x0855, B:429:0x085d, B:431:0x0861, B:432:0x086c, B:434:0x0872, B:435:0x0876, B:487:0x0950, B:490:0x0958, B:492:0x095d, B:494:0x0965, B:496:0x0973, B:497:0x097a, B:498:0x097e, B:500:0x0984, B:502:0x098d, B:504:0x0993, B:506:0x099e, B:507:0x09a2, B:514:0x09c1, B:516:0x09c7, B:520:0x09d0, B:522:0x09d4, B:527:0x09dd, B:529:0x09e3, B:531:0x0a3f, B:533:0x0a44, B:542:0x0a55, B:544:0x0a59, B:545:0x0a61, B:546:0x0a68, B:508:0x09a5, B:511:0x09b3, B:512:0x09ba, B:436:0x087b, B:470:0x090c, B:472:0x0912, B:474:0x0916, B:478:0x091f, B:480:0x092d, B:482:0x0935, B:484:0x093f, B:485:0x0944, B:486:0x0949, B:439:0x0884, B:441:0x0888, B:467:0x08fc, B:469:0x0908, B:445:0x0892, B:447:0x0896, B:449:0x08a8, B:451:0x08b6, B:453:0x08c2, B:457:0x08cb, B:459:0x08d5, B:465:0x08e0, B:420:0x083b, B:253:0x0571, B:255:0x0577, B:258:0x057d, B:261:0x0588, B:263:0x058e, B:266:0x059c, B:268:0x05a2, B:269:0x05aa, B:270:0x05ad, B:272:0x05b5, B:274:0x05c3, B:276:0x05f6, B:278:0x0600, B:281:0x060b, B:283:0x0613, B:284:0x0616, B:286:0x061a, B:288:0x0620, B:290:0x062a, B:292:0x0634, B:294:0x0645, B:296:0x064b, B:297:0x0656, B:298:0x0659, B:300:0x0662, B:303:0x0667, B:305:0x066d, B:307:0x0675, B:309:0x067b, B:311:0x0681, B:315:0x068f, B:317:0x0697, B:318:0x069a, B:249:0x0561, B:547:0x0a6d, B:551:0x0a74, B:552:0x0a7c, B:556:0x0a9a), top: B:617:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:474:0x0916 A[Catch: RuntimeException -> 0x0aab, IOException -> 0x0ad6, zzru -> 0x0adb, zzfh -> 0x0ae0, zzbu -> 0x0ae5, zzpr -> 0x0afc, zzhj -> 0x0b05, TryCatch #9 {zzbu -> 0x0ae5, zzfh -> 0x0ae0, zzhj -> 0x0b05, zzpr -> 0x0afc, zzru -> 0x0adb, IOException -> 0x0ad6, RuntimeException -> 0x0aab, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x001b, B:12:0x0022, B:14:0x0026, B:16:0x002a, B:18:0x0030, B:19:0x0037, B:23:0x003e, B:25:0x0047, B:27:0x0055, B:28:0x0058, B:29:0x005d, B:30:0x0068, B:31:0x0077, B:32:0x007c, B:33:0x0090, B:34:0x00a2, B:36:0x00b1, B:37:0x00b5, B:38:0x00c2, B:40:0x00d1, B:41:0x00ed, B:42:0x00fd, B:43:0x0106, B:45:0x0118, B:46:0x0124, B:47:0x0134, B:48:0x013d, B:52:0x0144, B:54:0x014c, B:56:0x0150, B:58:0x0156, B:60:0x015e, B:62:0x0166, B:63:0x0169, B:65:0x016e, B:72:0x017b, B:73:0x017c, B:77:0x0183, B:79:0x0191, B:80:0x0196, B:82:0x01a6, B:83:0x01ab, B:85:0x01c2, B:87:0x01c6, B:89:0x01d4, B:93:0x01de, B:95:0x01e3, B:97:0x01e9, B:101:0x01f1, B:103:0x01f9, B:105:0x021f, B:109:0x0228, B:111:0x024a, B:112:0x024d, B:113:0x0253, B:115:0x0258, B:117:0x0268, B:119:0x026e, B:120:0x0272, B:122:0x0276, B:123:0x027b, B:124:0x0280, B:128:0x02a1, B:130:0x02ac, B:125:0x0284, B:127:0x028e, B:131:0x02b9, B:133:0x02c5, B:134:0x02cc, B:135:0x02d1, B:137:0x02dd, B:139:0x0305, B:140:0x0326, B:142:0x0337, B:143:0x033a, B:151:0x0346, B:152:0x0347, B:153:0x034e, B:154:0x0356, B:155:0x036b, B:157:0x0397, B:222:0x04b9, B:207:0x0485, B:206:0x0481, B:231:0x04d0, B:232:0x04e0, B:158:0x03ba, B:162:0x03cd, B:164:0x03dd, B:166:0x03f4, B:168:0x03fe, B:233:0x04e1, B:235:0x04f6, B:238:0x0500, B:240:0x050f, B:242:0x051b, B:244:0x054a, B:245:0x054f, B:246:0x0553, B:248:0x0557, B:250:0x0564, B:319:0x069d, B:321:0x06a5, B:323:0x06ad, B:326:0x06b2, B:327:0x06be, B:329:0x06c4, B:331:0x06cc, B:334:0x06dc, B:336:0x06e2, B:337:0x06fc, B:339:0x0702, B:341:0x0707, B:343:0x070c, B:345:0x0710, B:347:0x0716, B:349:0x071a, B:351:0x0722, B:353:0x0728, B:355:0x0732, B:358:0x0738, B:359:0x073b, B:361:0x0744, B:363:0x0756, B:365:0x075e, B:367:0x0766, B:371:0x076f, B:374:0x079a, B:379:0x07a6, B:381:0x07b2, B:382:0x07b7, B:384:0x07c7, B:385:0x07dd, B:387:0x07e3, B:389:0x07eb, B:391:0x07f2, B:395:0x07fb, B:400:0x080a, B:406:0x0817, B:408:0x081d, B:418:0x0830, B:419:0x0833, B:421:0x0842, B:423:0x0848, B:427:0x0855, B:429:0x085d, B:431:0x0861, B:432:0x086c, B:434:0x0872, B:435:0x0876, B:487:0x0950, B:490:0x0958, B:492:0x095d, B:494:0x0965, B:496:0x0973, B:497:0x097a, B:498:0x097e, B:500:0x0984, B:502:0x098d, B:504:0x0993, B:506:0x099e, B:507:0x09a2, B:514:0x09c1, B:516:0x09c7, B:520:0x09d0, B:522:0x09d4, B:527:0x09dd, B:529:0x09e3, B:531:0x0a3f, B:533:0x0a44, B:542:0x0a55, B:544:0x0a59, B:545:0x0a61, B:546:0x0a68, B:508:0x09a5, B:511:0x09b3, B:512:0x09ba, B:436:0x087b, B:470:0x090c, B:472:0x0912, B:474:0x0916, B:478:0x091f, B:480:0x092d, B:482:0x0935, B:484:0x093f, B:485:0x0944, B:486:0x0949, B:439:0x0884, B:441:0x0888, B:467:0x08fc, B:469:0x0908, B:445:0x0892, B:447:0x0896, B:449:0x08a8, B:451:0x08b6, B:453:0x08c2, B:457:0x08cb, B:459:0x08d5, B:465:0x08e0, B:420:0x083b, B:253:0x0571, B:255:0x0577, B:258:0x057d, B:261:0x0588, B:263:0x058e, B:266:0x059c, B:268:0x05a2, B:269:0x05aa, B:270:0x05ad, B:272:0x05b5, B:274:0x05c3, B:276:0x05f6, B:278:0x0600, B:281:0x060b, B:283:0x0613, B:284:0x0616, B:286:0x061a, B:288:0x0620, B:290:0x062a, B:292:0x0634, B:294:0x0645, B:296:0x064b, B:297:0x0656, B:298:0x0659, B:300:0x0662, B:303:0x0667, B:305:0x066d, B:307:0x0675, B:309:0x067b, B:311:0x0681, B:315:0x068f, B:317:0x0697, B:318:0x069a, B:249:0x0561, B:547:0x0a6d, B:551:0x0a74, B:552:0x0a7c, B:556:0x0a9a), top: B:617:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:476:0x091c  */
    /* JADX WARN: Code duplicated, block: B:477:0x091d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:480:0x092d A[Catch: RuntimeException -> 0x0aab, IOException -> 0x0ad6, zzru -> 0x0adb, zzfh -> 0x0ae0, zzbu -> 0x0ae5, zzpr -> 0x0afc, zzhj -> 0x0b05, TryCatch #9 {zzbu -> 0x0ae5, zzfh -> 0x0ae0, zzhj -> 0x0b05, zzpr -> 0x0afc, zzru -> 0x0adb, IOException -> 0x0ad6, RuntimeException -> 0x0aab, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x001b, B:12:0x0022, B:14:0x0026, B:16:0x002a, B:18:0x0030, B:19:0x0037, B:23:0x003e, B:25:0x0047, B:27:0x0055, B:28:0x0058, B:29:0x005d, B:30:0x0068, B:31:0x0077, B:32:0x007c, B:33:0x0090, B:34:0x00a2, B:36:0x00b1, B:37:0x00b5, B:38:0x00c2, B:40:0x00d1, B:41:0x00ed, B:42:0x00fd, B:43:0x0106, B:45:0x0118, B:46:0x0124, B:47:0x0134, B:48:0x013d, B:52:0x0144, B:54:0x014c, B:56:0x0150, B:58:0x0156, B:60:0x015e, B:62:0x0166, B:63:0x0169, B:65:0x016e, B:72:0x017b, B:73:0x017c, B:77:0x0183, B:79:0x0191, B:80:0x0196, B:82:0x01a6, B:83:0x01ab, B:85:0x01c2, B:87:0x01c6, B:89:0x01d4, B:93:0x01de, B:95:0x01e3, B:97:0x01e9, B:101:0x01f1, B:103:0x01f9, B:105:0x021f, B:109:0x0228, B:111:0x024a, B:112:0x024d, B:113:0x0253, B:115:0x0258, B:117:0x0268, B:119:0x026e, B:120:0x0272, B:122:0x0276, B:123:0x027b, B:124:0x0280, B:128:0x02a1, B:130:0x02ac, B:125:0x0284, B:127:0x028e, B:131:0x02b9, B:133:0x02c5, B:134:0x02cc, B:135:0x02d1, B:137:0x02dd, B:139:0x0305, B:140:0x0326, B:142:0x0337, B:143:0x033a, B:151:0x0346, B:152:0x0347, B:153:0x034e, B:154:0x0356, B:155:0x036b, B:157:0x0397, B:222:0x04b9, B:207:0x0485, B:206:0x0481, B:231:0x04d0, B:232:0x04e0, B:158:0x03ba, B:162:0x03cd, B:164:0x03dd, B:166:0x03f4, B:168:0x03fe, B:233:0x04e1, B:235:0x04f6, B:238:0x0500, B:240:0x050f, B:242:0x051b, B:244:0x054a, B:245:0x054f, B:246:0x0553, B:248:0x0557, B:250:0x0564, B:319:0x069d, B:321:0x06a5, B:323:0x06ad, B:326:0x06b2, B:327:0x06be, B:329:0x06c4, B:331:0x06cc, B:334:0x06dc, B:336:0x06e2, B:337:0x06fc, B:339:0x0702, B:341:0x0707, B:343:0x070c, B:345:0x0710, B:347:0x0716, B:349:0x071a, B:351:0x0722, B:353:0x0728, B:355:0x0732, B:358:0x0738, B:359:0x073b, B:361:0x0744, B:363:0x0756, B:365:0x075e, B:367:0x0766, B:371:0x076f, B:374:0x079a, B:379:0x07a6, B:381:0x07b2, B:382:0x07b7, B:384:0x07c7, B:385:0x07dd, B:387:0x07e3, B:389:0x07eb, B:391:0x07f2, B:395:0x07fb, B:400:0x080a, B:406:0x0817, B:408:0x081d, B:418:0x0830, B:419:0x0833, B:421:0x0842, B:423:0x0848, B:427:0x0855, B:429:0x085d, B:431:0x0861, B:432:0x086c, B:434:0x0872, B:435:0x0876, B:487:0x0950, B:490:0x0958, B:492:0x095d, B:494:0x0965, B:496:0x0973, B:497:0x097a, B:498:0x097e, B:500:0x0984, B:502:0x098d, B:504:0x0993, B:506:0x099e, B:507:0x09a2, B:514:0x09c1, B:516:0x09c7, B:520:0x09d0, B:522:0x09d4, B:527:0x09dd, B:529:0x09e3, B:531:0x0a3f, B:533:0x0a44, B:542:0x0a55, B:544:0x0a59, B:545:0x0a61, B:546:0x0a68, B:508:0x09a5, B:511:0x09b3, B:512:0x09ba, B:436:0x087b, B:470:0x090c, B:472:0x0912, B:474:0x0916, B:478:0x091f, B:480:0x092d, B:482:0x0935, B:484:0x093f, B:485:0x0944, B:486:0x0949, B:439:0x0884, B:441:0x0888, B:467:0x08fc, B:469:0x0908, B:445:0x0892, B:447:0x0896, B:449:0x08a8, B:451:0x08b6, B:453:0x08c2, B:457:0x08cb, B:459:0x08d5, B:465:0x08e0, B:420:0x083b, B:253:0x0571, B:255:0x0577, B:258:0x057d, B:261:0x0588, B:263:0x058e, B:266:0x059c, B:268:0x05a2, B:269:0x05aa, B:270:0x05ad, B:272:0x05b5, B:274:0x05c3, B:276:0x05f6, B:278:0x0600, B:281:0x060b, B:283:0x0613, B:284:0x0616, B:286:0x061a, B:288:0x0620, B:290:0x062a, B:292:0x0634, B:294:0x0645, B:296:0x064b, B:297:0x0656, B:298:0x0659, B:300:0x0662, B:303:0x0667, B:305:0x066d, B:307:0x0675, B:309:0x067b, B:311:0x0681, B:315:0x068f, B:317:0x0697, B:318:0x069a, B:249:0x0561, B:547:0x0a6d, B:551:0x0a74, B:552:0x0a7c, B:556:0x0a9a), top: B:617:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:482:0x0935 A[Catch: RuntimeException -> 0x0aab, IOException -> 0x0ad6, zzru -> 0x0adb, zzfh -> 0x0ae0, zzbu -> 0x0ae5, zzpr -> 0x0afc, zzhj -> 0x0b05, TryCatch #9 {zzbu -> 0x0ae5, zzfh -> 0x0ae0, zzhj -> 0x0b05, zzpr -> 0x0afc, zzru -> 0x0adb, IOException -> 0x0ad6, RuntimeException -> 0x0aab, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x001b, B:12:0x0022, B:14:0x0026, B:16:0x002a, B:18:0x0030, B:19:0x0037, B:23:0x003e, B:25:0x0047, B:27:0x0055, B:28:0x0058, B:29:0x005d, B:30:0x0068, B:31:0x0077, B:32:0x007c, B:33:0x0090, B:34:0x00a2, B:36:0x00b1, B:37:0x00b5, B:38:0x00c2, B:40:0x00d1, B:41:0x00ed, B:42:0x00fd, B:43:0x0106, B:45:0x0118, B:46:0x0124, B:47:0x0134, B:48:0x013d, B:52:0x0144, B:54:0x014c, B:56:0x0150, B:58:0x0156, B:60:0x015e, B:62:0x0166, B:63:0x0169, B:65:0x016e, B:72:0x017b, B:73:0x017c, B:77:0x0183, B:79:0x0191, B:80:0x0196, B:82:0x01a6, B:83:0x01ab, B:85:0x01c2, B:87:0x01c6, B:89:0x01d4, B:93:0x01de, B:95:0x01e3, B:97:0x01e9, B:101:0x01f1, B:103:0x01f9, B:105:0x021f, B:109:0x0228, B:111:0x024a, B:112:0x024d, B:113:0x0253, B:115:0x0258, B:117:0x0268, B:119:0x026e, B:120:0x0272, B:122:0x0276, B:123:0x027b, B:124:0x0280, B:128:0x02a1, B:130:0x02ac, B:125:0x0284, B:127:0x028e, B:131:0x02b9, B:133:0x02c5, B:134:0x02cc, B:135:0x02d1, B:137:0x02dd, B:139:0x0305, B:140:0x0326, B:142:0x0337, B:143:0x033a, B:151:0x0346, B:152:0x0347, B:153:0x034e, B:154:0x0356, B:155:0x036b, B:157:0x0397, B:222:0x04b9, B:207:0x0485, B:206:0x0481, B:231:0x04d0, B:232:0x04e0, B:158:0x03ba, B:162:0x03cd, B:164:0x03dd, B:166:0x03f4, B:168:0x03fe, B:233:0x04e1, B:235:0x04f6, B:238:0x0500, B:240:0x050f, B:242:0x051b, B:244:0x054a, B:245:0x054f, B:246:0x0553, B:248:0x0557, B:250:0x0564, B:319:0x069d, B:321:0x06a5, B:323:0x06ad, B:326:0x06b2, B:327:0x06be, B:329:0x06c4, B:331:0x06cc, B:334:0x06dc, B:336:0x06e2, B:337:0x06fc, B:339:0x0702, B:341:0x0707, B:343:0x070c, B:345:0x0710, B:347:0x0716, B:349:0x071a, B:351:0x0722, B:353:0x0728, B:355:0x0732, B:358:0x0738, B:359:0x073b, B:361:0x0744, B:363:0x0756, B:365:0x075e, B:367:0x0766, B:371:0x076f, B:374:0x079a, B:379:0x07a6, B:381:0x07b2, B:382:0x07b7, B:384:0x07c7, B:385:0x07dd, B:387:0x07e3, B:389:0x07eb, B:391:0x07f2, B:395:0x07fb, B:400:0x080a, B:406:0x0817, B:408:0x081d, B:418:0x0830, B:419:0x0833, B:421:0x0842, B:423:0x0848, B:427:0x0855, B:429:0x085d, B:431:0x0861, B:432:0x086c, B:434:0x0872, B:435:0x0876, B:487:0x0950, B:490:0x0958, B:492:0x095d, B:494:0x0965, B:496:0x0973, B:497:0x097a, B:498:0x097e, B:500:0x0984, B:502:0x098d, B:504:0x0993, B:506:0x099e, B:507:0x09a2, B:514:0x09c1, B:516:0x09c7, B:520:0x09d0, B:522:0x09d4, B:527:0x09dd, B:529:0x09e3, B:531:0x0a3f, B:533:0x0a44, B:542:0x0a55, B:544:0x0a59, B:545:0x0a61, B:546:0x0a68, B:508:0x09a5, B:511:0x09b3, B:512:0x09ba, B:436:0x087b, B:470:0x090c, B:472:0x0912, B:474:0x0916, B:478:0x091f, B:480:0x092d, B:482:0x0935, B:484:0x093f, B:485:0x0944, B:486:0x0949, B:439:0x0884, B:441:0x0888, B:467:0x08fc, B:469:0x0908, B:445:0x0892, B:447:0x0896, B:449:0x08a8, B:451:0x08b6, B:453:0x08c2, B:457:0x08cb, B:459:0x08d5, B:465:0x08e0, B:420:0x083b, B:253:0x0571, B:255:0x0577, B:258:0x057d, B:261:0x0588, B:263:0x058e, B:266:0x059c, B:268:0x05a2, B:269:0x05aa, B:270:0x05ad, B:272:0x05b5, B:274:0x05c3, B:276:0x05f6, B:278:0x0600, B:281:0x060b, B:283:0x0613, B:284:0x0616, B:286:0x061a, B:288:0x0620, B:290:0x062a, B:292:0x0634, B:294:0x0645, B:296:0x064b, B:297:0x0656, B:298:0x0659, B:300:0x0662, B:303:0x0667, B:305:0x066d, B:307:0x0675, B:309:0x067b, B:311:0x0681, B:315:0x068f, B:317:0x0697, B:318:0x069a, B:249:0x0561, B:547:0x0a6d, B:551:0x0a74, B:552:0x0a7c, B:556:0x0a9a), top: B:617:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:484:0x093f A[Catch: RuntimeException -> 0x0aab, IOException -> 0x0ad6, zzru -> 0x0adb, zzfh -> 0x0ae0, zzbu -> 0x0ae5, zzpr -> 0x0afc, zzhj -> 0x0b05, LOOP:9: B:483:0x093d->B:484:0x093f, LOOP_END, TryCatch #9 {zzbu -> 0x0ae5, zzfh -> 0x0ae0, zzhj -> 0x0b05, zzpr -> 0x0afc, zzru -> 0x0adb, IOException -> 0x0ad6, RuntimeException -> 0x0aab, blocks: (B:3:0x0006, B:4:0x0011, B:7:0x0016, B:8:0x001b, B:12:0x0022, B:14:0x0026, B:16:0x002a, B:18:0x0030, B:19:0x0037, B:23:0x003e, B:25:0x0047, B:27:0x0055, B:28:0x0058, B:29:0x005d, B:30:0x0068, B:31:0x0077, B:32:0x007c, B:33:0x0090, B:34:0x00a2, B:36:0x00b1, B:37:0x00b5, B:38:0x00c2, B:40:0x00d1, B:41:0x00ed, B:42:0x00fd, B:43:0x0106, B:45:0x0118, B:46:0x0124, B:47:0x0134, B:48:0x013d, B:52:0x0144, B:54:0x014c, B:56:0x0150, B:58:0x0156, B:60:0x015e, B:62:0x0166, B:63:0x0169, B:65:0x016e, B:72:0x017b, B:73:0x017c, B:77:0x0183, B:79:0x0191, B:80:0x0196, B:82:0x01a6, B:83:0x01ab, B:85:0x01c2, B:87:0x01c6, B:89:0x01d4, B:93:0x01de, B:95:0x01e3, B:97:0x01e9, B:101:0x01f1, B:103:0x01f9, B:105:0x021f, B:109:0x0228, B:111:0x024a, B:112:0x024d, B:113:0x0253, B:115:0x0258, B:117:0x0268, B:119:0x026e, B:120:0x0272, B:122:0x0276, B:123:0x027b, B:124:0x0280, B:128:0x02a1, B:130:0x02ac, B:125:0x0284, B:127:0x028e, B:131:0x02b9, B:133:0x02c5, B:134:0x02cc, B:135:0x02d1, B:137:0x02dd, B:139:0x0305, B:140:0x0326, B:142:0x0337, B:143:0x033a, B:151:0x0346, B:152:0x0347, B:153:0x034e, B:154:0x0356, B:155:0x036b, B:157:0x0397, B:222:0x04b9, B:207:0x0485, B:206:0x0481, B:231:0x04d0, B:232:0x04e0, B:158:0x03ba, B:162:0x03cd, B:164:0x03dd, B:166:0x03f4, B:168:0x03fe, B:233:0x04e1, B:235:0x04f6, B:238:0x0500, B:240:0x050f, B:242:0x051b, B:244:0x054a, B:245:0x054f, B:246:0x0553, B:248:0x0557, B:250:0x0564, B:319:0x069d, B:321:0x06a5, B:323:0x06ad, B:326:0x06b2, B:327:0x06be, B:329:0x06c4, B:331:0x06cc, B:334:0x06dc, B:336:0x06e2, B:337:0x06fc, B:339:0x0702, B:341:0x0707, B:343:0x070c, B:345:0x0710, B:347:0x0716, B:349:0x071a, B:351:0x0722, B:353:0x0728, B:355:0x0732, B:358:0x0738, B:359:0x073b, B:361:0x0744, B:363:0x0756, B:365:0x075e, B:367:0x0766, B:371:0x076f, B:374:0x079a, B:379:0x07a6, B:381:0x07b2, B:382:0x07b7, B:384:0x07c7, B:385:0x07dd, B:387:0x07e3, B:389:0x07eb, B:391:0x07f2, B:395:0x07fb, B:400:0x080a, B:406:0x0817, B:408:0x081d, B:418:0x0830, B:419:0x0833, B:421:0x0842, B:423:0x0848, B:427:0x0855, B:429:0x085d, B:431:0x0861, B:432:0x086c, B:434:0x0872, B:435:0x0876, B:487:0x0950, B:490:0x0958, B:492:0x095d, B:494:0x0965, B:496:0x0973, B:497:0x097a, B:498:0x097e, B:500:0x0984, B:502:0x098d, B:504:0x0993, B:506:0x099e, B:507:0x09a2, B:514:0x09c1, B:516:0x09c7, B:520:0x09d0, B:522:0x09d4, B:527:0x09dd, B:529:0x09e3, B:531:0x0a3f, B:533:0x0a44, B:542:0x0a55, B:544:0x0a59, B:545:0x0a61, B:546:0x0a68, B:508:0x09a5, B:511:0x09b3, B:512:0x09ba, B:436:0x087b, B:470:0x090c, B:472:0x0912, B:474:0x0916, B:478:0x091f, B:480:0x092d, B:482:0x0935, B:484:0x093f, B:485:0x0944, B:486:0x0949, B:439:0x0884, B:441:0x0888, B:467:0x08fc, B:469:0x0908, B:445:0x0892, B:447:0x0896, B:449:0x08a8, B:451:0x08b6, B:453:0x08c2, B:457:0x08cb, B:459:0x08d5, B:465:0x08e0, B:420:0x083b, B:253:0x0571, B:255:0x0577, B:258:0x057d, B:261:0x0588, B:263:0x058e, B:266:0x059c, B:268:0x05a2, B:269:0x05aa, B:270:0x05ad, B:272:0x05b5, B:274:0x05c3, B:276:0x05f6, B:278:0x0600, B:281:0x060b, B:283:0x0613, B:284:0x0616, B:286:0x061a, B:288:0x0620, B:290:0x062a, B:292:0x0634, B:294:0x0645, B:296:0x064b, B:297:0x0656, B:298:0x0659, B:300:0x0662, B:303:0x0667, B:305:0x066d, B:307:0x0675, B:309:0x067b, B:311:0x0681, B:315:0x068f, B:317:0x0697, B:318:0x069a, B:249:0x0561, B:547:0x0a6d, B:551:0x0a74, B:552:0x0a7c, B:556:0x0a9a), top: B:617:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:513:0x09bb  */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x091d, code lost:
    
        if (r3 == false) goto L478;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:482:0x0935, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v27, types: [com.google.android.gms.internal.ads.zzgi, com.google.android.gms.internal.ads.zzws] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean handleMessage(android.os.Message r54) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2982
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzjm.handleMessage(android.os.Message):boolean");
    }

    @Override // com.google.android.gms.internal.ads.zzhg
    public final void zza(zzby zzbyVar) {
        this.zzh.zzc(16, zzbyVar).zza();
    }

    public final Looper zzb() {
        return this.zzj;
    }

    public final /* synthetic */ Boolean zzd() {
        return Boolean.valueOf(this.zzw);
    }

    @Override // com.google.android.gms.internal.ads.zzuk
    public final /* bridge */ /* synthetic */ void zzg(zzul zzulVar) {
        this.zzh.zzc(9, (zzsq) zzulVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzkf
    public final void zzh() {
        this.zzh.zzi(22);
    }

    @Override // com.google.android.gms.internal.ads.zzsp
    public final void zzi(zzsq zzsqVar) {
        this.zzh.zzc(8, zzsqVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzwj
    public final void zzj() {
        this.zzh.zzi(10);
    }

    public final void zzk() {
        this.zzh.zzb(0).zza();
    }

    public final void zzl(zzcn zzcnVar, int i10, long j10) {
        this.zzh.zzc(3, new zzjl(zzcnVar, i10, j10)).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzki
    public final synchronized void zzm(zzkk zzkkVar) {
        if (!this.zzw && this.zzj.getThread().isAlive()) {
            this.zzh.zzc(14, zzkkVar).zza();
            return;
        }
        zzee.zze("ExoPlayerImplInternal", "Ignoring messages sent after release.");
        zzkkVar.zzh(false);
    }

    public final void zzn(boolean z10, int i10) {
        this.zzh.zzd(1, z10 ? 1 : 0, i10).zza();
    }

    public final void zzo() {
        this.zzh.zzb(6).zza();
    }

    public final synchronized boolean zzp() {
        if (!this.zzw && this.zzj.getThread().isAlive()) {
            this.zzh.zzi(7);
            zzaa(new zzjd(this), this.zzs);
            return this.zzw;
        }
        return true;
    }

    public final void zzq(List list, int i10, long j10, zzum zzumVar) {
        this.zzh.zzc(17, new zzjh(list, zzumVar, i10, j10, null, null)).zza();
    }
}
