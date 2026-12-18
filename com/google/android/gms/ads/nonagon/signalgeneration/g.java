package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzawo;
import com.google.android.gms.internal.ads.zzgwy;
import com.google.android.gms.internal.ads.zzgxg;

/* JADX INFO: loaded from: classes.dex */
public final class g implements zzgwy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f7142a;

    public g(f fVar) {
        this.f7142a = fVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    @Override // com.google.android.gms.internal.ads.zzgxl
    public final Object zzb() {
        byte b10;
        zzawo zzawoVar;
        switch (this.f7142a.f7138a) {
            case "NATIVE":
                b10 = 2;
                break;
            case "INTERSTITIAL":
                b10 = 1;
                break;
            case "REWARDED":
                b10 = 3;
                break;
            case "BANNER":
                b10 = 0;
                break;
            default:
                b10 = -1;
                break;
        }
        if (b10 == 0) {
            zzawoVar = zzawo.BANNER;
        } else if (b10 == 1) {
            zzawoVar = zzawo.INTERSTITIAL;
        } else if (b10 != 2) {
            zzawoVar = b10 != 3 ? zzawo.AD_INITIATER_UNSPECIFIED : zzawo.REWARD_BASED_VIDEO_AD;
        } else {
            zzawoVar = zzawo.AD_LOADER;
        }
        zzgxg.zzb(zzawoVar);
        return zzawoVar;
    }
}
