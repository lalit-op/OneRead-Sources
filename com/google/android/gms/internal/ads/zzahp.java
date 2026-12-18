package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public final class zzahp implements zzahn {
    private static final double[] zza = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private String zzb;
    private zzabb zzc;
    private final zzajc zzd;
    private final zzen zze;
    private final zzaic zzf;
    private final boolean[] zzg;
    private final zzaho zzh;
    private long zzi;
    private boolean zzj;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private boolean zzp;
    private boolean zzq;

    public zzahp() {
        this(null);
    }

    public zzahp(zzajc zzajcVar) {
        zzen zzenVar;
        this.zzd = zzajcVar;
        this.zzg = new boolean[4];
        this.zzh = new zzaho(128);
        if (zzajcVar != null) {
            this.zzf = new zzaic(ShapeTypes.MATH_MULTIPLY, 128);
            zzenVar = new zzen();
        } else {
            zzenVar = null;
            this.zzf = null;
        }
        this.zze = zzenVar;
        this.zzm = -9223372036854775807L;
        this.zzo = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ac  */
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
    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zza(zzen zzenVar) {
        long j10;
        int i10;
        int i11;
        int i12;
        float f10;
        int i13;
        long j11;
        double d;
        int i14;
        int i15;
        zzdl.zzb(this.zzc);
        int iZzc = zzenVar.zzc();
        int iZzd = zzenVar.zzd();
        byte[] bArrZzH = zzenVar.zzH();
        this.zzi += (long) zzenVar.zza();
        this.zzc.zzq(zzenVar, zzenVar.zza());
        while (true) {
            int iZza = zzaar.zza(bArrZzH, iZzc, iZzd, this.zzg);
            if (iZza == iZzd) {
                break;
            }
            int i16 = iZza + 3;
            int i17 = zzenVar.zzH()[i16] & 255;
            int i18 = iZza - iZzc;
            if (!this.zzk) {
                if (i18 > 0) {
                    this.zzh.zza(bArrZzH, iZzc, iZza);
                }
                if (this.zzh.zzc(i17, i18 < 0 ? -i18 : 0)) {
                    zzaho zzahoVar = this.zzh;
                    String str = this.zzb;
                    str.getClass();
                    byte[] bArrCopyOf = Arrays.copyOf(zzahoVar.zzc, zzahoVar.zza);
                    int i19 = bArrCopyOf[4] & 255;
                    int i20 = bArrCopyOf[5] & 255;
                    int i21 = bArrCopyOf[6] & 255;
                    int i22 = i20 & 15;
                    int i23 = (i20 >> 4) | (i19 << 4);
                    int i24 = (bArrCopyOf[7] & 240) >> 4;
                    int i25 = (i22 << 8) | i21;
                    if (i24 == 2) {
                        i11 = i25 * 4;
                        i12 = i23 * 3;
                    } else if (i24 != 3) {
                        if (i24 != 4) {
                            f10 = 1.0f;
                        } else {
                            i11 = i25 * ShapeTypes.CLOUD;
                            i12 = i23 * 100;
                        }
                        zzad zzadVar = new zzad();
                        zzadVar.zzH(str);
                        zzadVar.zzS("video/mpeg2");
                        zzadVar.zzX(i23);
                        zzadVar.zzF(i25);
                        zzadVar.zzP(f10);
                        zzadVar.zzI(Collections.singletonList(bArrCopyOf));
                        zzaf zzafVarZzY = zzadVar.zzY();
                        i13 = (bArrCopyOf[7] & 15) - 1;
                        j11 = 0;
                        if (i13 >= 0 && i13 < 8) {
                            d = zza[i13];
                            byte b10 = bArrCopyOf[zzahoVar.zzb + 9];
                            i14 = (b10 & 96) >> 5;
                            i15 = b10 & 31;
                            if (i14 != i15) {
                                d *= (((double) i14) + 1.0d) / ((double) (i15 + 1));
                            }
                            j11 = (long) (1000000.0d / d);
                        }
                        Pair pairCreate = Pair.create(zzafVarZzY, Long.valueOf(j11));
                        this.zzc.zzk((zzaf) pairCreate.first);
                        this.zzl = ((Long) pairCreate.second).longValue();
                        this.zzk = true;
                    } else {
                        i11 = i25 * 16;
                        i12 = i23 * 9;
                    }
                    f10 = i11 / i12;
                    zzad zzadVar2 = new zzad();
                    zzadVar2.zzH(str);
                    zzadVar2.zzS("video/mpeg2");
                    zzadVar2.zzX(i23);
                    zzadVar2.zzF(i25);
                    zzadVar2.zzP(f10);
                    zzadVar2.zzI(Collections.singletonList(bArrCopyOf));
                    zzaf zzafVarZzY2 = zzadVar2.zzY();
                    i13 = (bArrCopyOf[7] & 15) - 1;
                    j11 = 0;
                    if (i13 >= 0) {
                        d = zza[i13];
                        byte b11 = bArrCopyOf[zzahoVar.zzb + 9];
                        i14 = (b11 & 96) >> 5;
                        i15 = b11 & 31;
                        if (i14 != i15) {
                            d *= (((double) i14) + 1.0d) / ((double) (i15 + 1));
                        }
                        j11 = (long) (1000000.0d / d);
                    }
                    Pair pairCreate2 = Pair.create(zzafVarZzY2, Long.valueOf(j11));
                    this.zzc.zzk((zzaf) pairCreate2.first);
                    this.zzl = ((Long) pairCreate2.second).longValue();
                    this.zzk = true;
                }
            }
            zzaic zzaicVar = this.zzf;
            if (zzaicVar != null) {
                if (i18 > 0) {
                    zzaicVar.zza(bArrZzH, iZzc, iZza);
                    i10 = 0;
                } else {
                    i10 = -i18;
                }
                if (this.zzf.zzd(i10)) {
                    zzaic zzaicVar2 = this.zzf;
                    int iZzb = zzaar.zzb(zzaicVar2.zza, zzaicVar2.zzb);
                    zzen zzenVar2 = this.zze;
                    int i26 = zzew.zza;
                    zzenVar2.zzD(this.zzf.zza, iZzb);
                    this.zzd.zza(this.zzo, this.zze);
                }
                if (i17 == 178) {
                    if (zzenVar.zzH()[iZza + 2] == 1) {
                        this.zzf.zzc(ShapeTypes.MATH_MULTIPLY);
                    }
                    i17 = ShapeTypes.MATH_MULTIPLY;
                }
            }
            if (i17 == 0 || i17 == 179) {
                int i27 = iZzd - iZza;
                if (this.zzq && this.zzk) {
                    long j12 = this.zzo;
                    if (j12 != -9223372036854775807L) {
                        j10 = -9223372036854775807L;
                        this.zzc.zzs(j12, this.zzp ? 1 : 0, ((int) (this.zzi - this.zzn)) - i27, i27, null);
                    } else {
                        j10 = -9223372036854775807L;
                    }
                } else {
                    j10 = -9223372036854775807L;
                }
                if (!this.zzj || this.zzq) {
                    this.zzn = this.zzi - ((long) i27);
                    long j13 = this.zzm;
                    if (j13 == j10) {
                        long j14 = this.zzo;
                        j13 = j14 != j10 ? j14 + this.zzl : j10;
                    }
                    this.zzo = j13;
                    this.zzp = false;
                    this.zzm = j10;
                    this.zzj = true;
                }
                this.zzq = i17 == 0;
            } else {
                if (i17 == 184) {
                    this.zzp = true;
                }
                iZzd = iZzd;
                bArrZzH = bArrZzH;
            }
            iZzd = iZzd;
            bArrZzH = bArrZzH;
            iZzc = i16;
        }
        if (!this.zzk) {
            this.zzh.zza(bArrZzH, iZzc, iZzd);
        }
        zzaic zzaicVar3 = this.zzf;
        if (zzaicVar3 != null) {
            zzaicVar3.zza(bArrZzH, iZzc, iZzd);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzb(zzzx zzzxVar, zzaiz zzaizVar) {
        zzaizVar.zzc();
        this.zzb = zzaizVar.zzb();
        this.zzc = zzzxVar.zzv(zzaizVar.zza(), 2);
        zzajc zzajcVar = this.zzd;
        if (zzajcVar != null) {
            zzajcVar.zzb(zzzxVar, zzaizVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zzd(long j10, int i10) {
        this.zzm = j10;
    }

    @Override // com.google.android.gms.internal.ads.zzahn
    public final void zze() {
        zzaar.zze(this.zzg);
        this.zzh.zzb();
        zzaic zzaicVar = this.zzf;
        if (zzaicVar != null) {
            zzaicVar.zzb();
        }
        this.zzi = 0L;
        this.zzj = false;
        this.zzm = -9223372036854775807L;
        this.zzo = -9223372036854775807L;
    }
}
