package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import k8.h;
import va.q;
import wa.s;
import wa.u;
import ya.h1;
import ya.x0;
import ya.y;
import ya.z;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcbk {
    private final Context zza;
    private final String zzb;
    private final zzbzg zzc;
    private final zzbbg zzd;
    private final zzbbj zze;
    private final z zzf;
    private final long[] zzg;
    private final String[] zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;
    private zzcap zzn;
    private boolean zzo;
    private boolean zzp;
    private long zzq;

    public zzcbk(Context context, zzbzg zzbzgVar, String str, zzbbj zzbbjVar, zzbbg zzbbgVar) {
        h hVar = new h();
        hVar.a("min_1", Double.MIN_VALUE, 1.0d);
        hVar.a("1_5", 1.0d, 5.0d);
        hVar.a("5_10", 5.0d, 10.0d);
        hVar.a("10_20", 10.0d, 20.0d);
        hVar.a("20_30", 20.0d, 30.0d);
        hVar.a("30_max", 30.0d, Double.MAX_VALUE);
        this.zzf = new z(hVar);
        this.zzi = false;
        this.zzj = false;
        this.zzk = false;
        this.zzl = false;
        this.zzq = -1L;
        this.zza = context;
        this.zzc = zzbzgVar;
        this.zzb = str;
        this.zze = zzbbjVar;
        this.zzd = zzbbgVar;
        String str2 = (String) u.d.f17802c.zzb(zzbar.zzy);
        if (str2 == null) {
            this.zzh = new String[0];
            this.zzg = new long[0];
            return;
        }
        String[] strArrSplit = TextUtils.split(str2, ",");
        int length = strArrSplit.length;
        this.zzh = new String[length];
        this.zzg = new long[length];
        for (int i10 = 0; i10 < strArrSplit.length; i10++) {
            try {
                this.zzg[i10] = Long.parseLong(strArrSplit[i10]);
            } catch (NumberFormatException e4) {
                zzbza.zzk("Unable to parse frame hash target time number.", e4);
                this.zzg[i10] = -1;
            }
        }
    }

    public final void zza(zzcap zzcapVar) {
        zzbbb.zza(this.zze, this.zzd, "vpc2");
        this.zzi = true;
        this.zze.zzd("vpn", zzcapVar.zzj());
        this.zzn = zzcapVar;
    }

    public final void zzb() {
        if (!this.zzi || this.zzj) {
            return;
        }
        zzbbb.zza(this.zze, this.zzd, "vfr2");
        this.zzj = true;
    }

    public final void zzc() {
        this.zzm = true;
        if (!this.zzj || this.zzk) {
            return;
        }
        zzbbb.zza(this.zze, this.zzd, "vfp2");
        this.zzk = true;
    }

    public final void zzd() {
        if (!((Boolean) zzbcz.zza.zze()).booleanValue() || this.zzo) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("type", "native-player-metrics");
        bundle.putString("request", this.zzb);
        bundle.putString("player", this.zzn.zzj());
        z zVar = this.zzf;
        zVar.getClass();
        String[] strArr = zVar.f19242a;
        ArrayList<y> arrayList = new ArrayList(strArr.length);
        int i10 = 0;
        while (i10 < strArr.length) {
            String str = strArr[i10];
            double d = zVar.f19244c[i10];
            double d10 = zVar.f19243b[i10];
            int i11 = zVar.d[i10];
            arrayList.add(new y(str, d, d10, ((double) i11) / ((double) zVar.f19245e), i11));
            i10++;
            bundle = bundle;
        }
        Bundle bundle2 = bundle;
        for (y yVar : arrayList) {
            String strValueOf = String.valueOf(yVar.f19238a);
            bundle2.putString("fps_c_".concat(strValueOf), Integer.toString(yVar.f19241e));
            String strValueOf2 = String.valueOf(yVar.f19238a);
            bundle2.putString("fps_p_".concat(strValueOf2), Double.toString(yVar.d));
        }
        int i12 = 0;
        while (true) {
            long[] jArr = this.zzg;
            if (i12 >= jArr.length) {
                h1 h1Var = q.B.f17160c;
                Context context = this.zza;
                String str2 = this.zzc.zza;
                bundle2.putString("device", h1.C());
                bundle2.putString("eids", TextUtils.join(",", zzbar.zza()));
                zzbyt zzbytVar = s.f17771f.f17772a;
                zzbyt.zzx(context, str2, "gmob-apps", bundle2, true, new h2.c(context, str2));
                this.zzo = true;
                return;
            }
            String str3 = this.zzh[i12];
            if (str3 != null) {
                bundle2.putString("fh_".concat(Long.valueOf(jArr[i12]).toString()), str3);
            }
            i12++;
        }
    }

    public final void zze() {
        this.zzm = false;
    }

    public final void zzf(zzcap zzcapVar) {
        if (this.zzk && !this.zzl) {
            if (x0.c() && !this.zzl) {
                x0.a("VideoMetricsMixin first frame");
            }
            zzbbb.zza(this.zze, this.zzd, "vff2");
            this.zzl = true;
        }
        q.B.f17166j.getClass();
        long jNanoTime = System.nanoTime();
        if (this.zzm && this.zzp && this.zzq != -1) {
            double nanos = TimeUnit.SECONDS.toNanos(1L);
            long j10 = jNanoTime - this.zzq;
            z zVar = this.zzf;
            double d = nanos / j10;
            zVar.f19245e++;
            int i10 = 0;
            while (true) {
                double[] dArr = zVar.f19244c;
                if (i10 >= dArr.length) {
                    break;
                }
                double d10 = dArr[i10];
                if (d10 <= d && d < zVar.f19243b[i10]) {
                    int[] iArr = zVar.d;
                    iArr[i10] = iArr[i10] + 1;
                }
                if (d < d10) {
                    break;
                } else {
                    i10++;
                }
            }
        }
        this.zzp = this.zzm;
        this.zzq = jNanoTime;
        long jLongValue = ((Long) u.d.f17802c.zzb(zzbar.zzz)).longValue();
        long jZza = zzcapVar.zza();
        int i11 = 0;
        while (true) {
            String[] strArr = this.zzh;
            if (i11 >= strArr.length) {
                return;
            }
            if (strArr[i11] == null && jLongValue > Math.abs(jZza - this.zzg[i11])) {
                String[] strArr2 = this.zzh;
                int i12 = 8;
                Bitmap bitmap = zzcapVar.getBitmap(8, 8);
                long j11 = 63;
                long j12 = 0;
                int i13 = 0;
                while (i13 < i12) {
                    int i14 = 0;
                    while (i14 < i12) {
                        int pixel = bitmap.getPixel(i14, i13);
                        j12 |= (Color.green(pixel) + (Color.red(pixel) + Color.blue(pixel)) > 128 ? 1L : 0L) << ((int) j11);
                        j11--;
                        i14++;
                        i12 = 8;
                    }
                    i13++;
                    i12 = 8;
                }
                strArr2[i11] = String.format("%016X", Long.valueOf(j12));
                return;
            }
            i11++;
        }
    }
}
