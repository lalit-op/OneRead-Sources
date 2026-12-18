package com.google.android.gms.ads.nonagon.signalgeneration;

import com.google.android.gms.internal.ads.zzbxv;
import com.google.android.gms.internal.measurement.zzu;
import java.util.concurrent.Callable;
import wb.c4;
import wb.f4;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f0 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7139a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7140b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7141c;

    public /* synthetic */ f0(int i10, Object obj, Object obj2) {
        this.f7139a = i10;
        this.f7140b = obj;
        this.f7141c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i10 = this.f7139a;
        Object obj = this.f7141c;
        Object obj2 = this.f7140b;
        switch (i10) {
            case 0:
                c cVar = (c) obj2;
                zzbxv zzbxvVar = (zzbxv) obj;
                return cVar.I(cVar.f7101b, zzbxvVar.zza, zzbxvVar.zzb, zzbxvVar.zzc, zzbxvVar.zzd);
            default:
                return new zzu("internal.appMetadata", new c4(0, (String) obj, (f4) obj2));
        }
    }
}
