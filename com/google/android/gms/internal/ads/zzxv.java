package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.view.Surface;

/* JADX INFO: loaded from: classes2.dex */
public final class zzxv extends Surface {
    private static int zzb;
    private static boolean zzc;
    public final boolean zza;
    private final zzxt zzd;
    private boolean zze;

    public /* synthetic */ zzxv(zzxt zzxtVar, SurfaceTexture surfaceTexture, boolean z10, zzxu zzxuVar) {
        super(surfaceTexture);
        this.zzd = zzxtVar;
        this.zza = z10;
    }

    public static zzxv zza(Context context, boolean z10) {
        boolean z11 = true;
        if (z10 && !zzb(context)) {
            z11 = false;
        }
        zzdl.zzf(z11);
        return new zzxt().zza(z10 ? zzb : 0);
    }

    public static synchronized boolean zzb(Context context) {
        String strEglQueryString;
        int i10;
        if (!zzc) {
            int i11 = zzew.zza;
            if (i11 >= 24 && ((i11 >= 26 || !("samsung".equals(zzew.zzc) || "XT1650".equals(zzew.zzd))) && ((i11 >= 26 || context.getPackageManager().hasSystemFeature("android.hardware.vr.high_performance")) && (strEglQueryString = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373)) != null && strEglQueryString.contains("EGL_EXT_protected_content")))) {
                String strEglQueryString2 = EGL14.eglQueryString(EGL14.eglGetDisplay(0), 12373);
                i10 = 2;
                if (strEglQueryString2 != null && strEglQueryString2.contains("EGL_KHR_surfaceless_context")) {
                    i10 = 1;
                }
            } else {
                i10 = 0;
            }
            zzb = i10;
            zzc = true;
        }
        return zzb != 0;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.zzd) {
            if (!this.zze) {
                this.zzd.zzb();
                this.zze = true;
            }
        }
    }
}
