package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgwr {
    public static final zzgwr zza = new zzgwr(1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final zzgwr zzb = new zzgwr(0.0d, 1.0d, -1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final zzgwr zzc = new zzgwr(-1.0d, 0.0d, 0.0d, -1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final zzgwr zzd = new zzgwr(0.0d, -1.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public final double zze;
    public final double zzf;
    public final double zzg;
    public final double zzh;
    public final double zzi;
    public final double zzj;
    public final double zzk;
    public final double zzl;
    public final double zzm;

    public zzgwr(double d, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
        this.zze = d13;
        this.zzf = d14;
        this.zzg = d15;
        this.zzh = d;
        this.zzi = d10;
        this.zzj = d11;
        this.zzk = d12;
        this.zzl = d16;
        this.zzm = d17;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzgwr.class != obj.getClass()) {
            return false;
        }
        zzgwr zzgwrVar = (zzgwr) obj;
        return Double.compare(zzgwrVar.zzh, this.zzh) == 0 && Double.compare(zzgwrVar.zzi, this.zzi) == 0 && Double.compare(zzgwrVar.zzj, this.zzj) == 0 && Double.compare(zzgwrVar.zzk, this.zzk) == 0 && Double.compare(zzgwrVar.zzl, this.zzl) == 0 && Double.compare(zzgwrVar.zzm, this.zzm) == 0 && Double.compare(zzgwrVar.zze, this.zze) == 0 && Double.compare(zzgwrVar.zzf, this.zzf) == 0 && Double.compare(zzgwrVar.zzg, this.zzg) == 0;
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.zze);
        long j10 = jDoubleToLongBits ^ (jDoubleToLongBits >>> 32);
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.zzf);
        long j11 = jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32);
        long jDoubleToLongBits3 = Double.doubleToLongBits(this.zzg);
        long j12 = jDoubleToLongBits3 ^ (jDoubleToLongBits3 >>> 32);
        long jDoubleToLongBits4 = Double.doubleToLongBits(this.zzh);
        long j13 = jDoubleToLongBits4 ^ (jDoubleToLongBits4 >>> 32);
        long jDoubleToLongBits5 = Double.doubleToLongBits(this.zzi);
        long j14 = jDoubleToLongBits5 ^ (jDoubleToLongBits5 >>> 32);
        long jDoubleToLongBits6 = Double.doubleToLongBits(this.zzj);
        long j15 = jDoubleToLongBits6 ^ (jDoubleToLongBits6 >>> 32);
        long jDoubleToLongBits7 = Double.doubleToLongBits(this.zzk);
        long j16 = jDoubleToLongBits7 ^ (jDoubleToLongBits7 >>> 32);
        long jDoubleToLongBits8 = Double.doubleToLongBits(this.zzl);
        long j17 = jDoubleToLongBits8 ^ (jDoubleToLongBits8 >>> 32);
        long jDoubleToLongBits9 = Double.doubleToLongBits(this.zzm);
        return (((((((((((((((((int) j10) * 31) + ((int) j11)) * 31) + ((int) j12)) * 31) + ((int) j13)) * 31) + ((int) j14)) * 31) + ((int) j15)) * 31) + ((int) j16)) * 31) + ((int) j17)) * 31) + ((int) (jDoubleToLongBits9 ^ (jDoubleToLongBits9 >>> 32)));
    }

    public final String toString() {
        if (equals(zza)) {
            return "Rotate 0°";
        }
        if (equals(zzb)) {
            return "Rotate 90°";
        }
        if (equals(zzc)) {
            return "Rotate 180°";
        }
        if (equals(zzd)) {
            return "Rotate 270°";
        }
        double d = this.zze;
        double d10 = this.zzf;
        double d11 = this.zzg;
        double d12 = this.zzh;
        double d13 = this.zzi;
        double d14 = this.zzj;
        double d15 = this.zzk;
        double d16 = this.zzl;
        double d17 = this.zzm;
        StringBuilder sb2 = new StringBuilder(260);
        sb2.append("Matrix{u=");
        sb2.append(d);
        sb2.append(", v=");
        sb2.append(d10);
        sb2.append(", w=");
        sb2.append(d11);
        sb2.append(", a=");
        sb2.append(d12);
        sb2.append(", b=");
        sb2.append(d13);
        sb2.append(", c=");
        sb2.append(d14);
        sb2.append(", d=");
        sb2.append(d15);
        sb2.append(", tx=");
        sb2.append(d16);
        sb2.append(", ty=");
        sb2.append(d17);
        sb2.append("}");
        return sb2.toString();
    }
}
