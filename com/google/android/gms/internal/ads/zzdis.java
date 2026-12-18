package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Looper;
import java.util.concurrent.Executor;
import wa.u;
import ya.d0;
import ya.e0;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdis {
    private final e0 zza;
    private final qb.c zzb;
    private final Executor zzc;

    public zzdis(e0 e0Var, qb.c cVar, Executor executor) {
        this.zza = e0Var;
        this.zzb = cVar;
        this.zzc = executor;
    }

    private final Bitmap zzc(byte[] bArr, BitmapFactory.Options options) {
        long jA = this.zzb.a();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        long jA2 = this.zzb.a();
        if (bitmapDecodeByteArray != null) {
            long j10 = jA2 - jA;
            int width = bitmapDecodeByteArray.getWidth();
            int height = bitmapDecodeByteArray.getHeight();
            int allocationByteCount = bitmapDecodeByteArray.getAllocationByteCount();
            boolean z10 = Looper.getMainLooper().getThread() == Thread.currentThread();
            StringBuilder sbJ = a.a.j("Decoded image w: ", width, " h:", height, " bytes: ");
            sbJ.append(allocationByteCount);
            sbJ.append(" time: ");
            sbJ.append(j10);
            sbJ.append(" on ui thread: ");
            sbJ.append(z10);
            x0.a(sbJ.toString());
        }
        return bitmapDecodeByteArray;
    }

    public final Bitmap zza(double d, boolean z10, zzakk zzakkVar) {
        byte[] bArr = zzakkVar.zzb;
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = (int) (d * 160.0d);
        if (!z10) {
            options.inPreferredConfig = Bitmap.Config.RGB_565;
        }
        zzbaj zzbajVar = zzbar.zzfI;
        u uVar = u.d;
        if (((Boolean) uVar.f17802c.zzb(zzbajVar)).booleanValue()) {
            options.inJustDecodeBounds = true;
            zzc(bArr, options);
            options.inJustDecodeBounds = false;
            int i10 = options.outWidth * options.outHeight;
            if (i10 > 0) {
                options.inSampleSize = 1 << ((33 - Integer.numberOfLeadingZeros((i10 - 1) / ((Integer) uVar.f17802c.zzb(zzbar.zzfJ)).intValue())) / 2);
            }
        }
        return zzc(bArr, options);
    }

    public final zzfut zzb(String str, final double d, final boolean z10) {
        this.zza.getClass();
        zzbzs zzbzsVar = new zzbzs();
        e0.f19147a.zza(new d0(str, zzbzsVar));
        return zzfuj.zzl(zzbzsVar, new zzfnj() { // from class: com.google.android.gms.internal.ads.zzdir
            @Override // com.google.android.gms.internal.ads.zzfnj
            public final Object apply(Object obj) {
                return this.zza.zza(d, z10, (zzakk) obj);
            }
        }, this.zzc);
    }
}
