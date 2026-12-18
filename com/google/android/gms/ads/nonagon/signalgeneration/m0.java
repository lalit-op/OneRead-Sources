package com.google.android.gms.ads.nonagon.signalgeneration;

import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbrr;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzfff;
import com.google.android.gms.internal.ads.zzfuf;
import java.util.ArrayList;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes.dex */
public final class m0 implements zzfuf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zzbrr f7167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f7168b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f7169c;

    public m0(c cVar, zzbrr zzbrrVar, boolean z10) {
        this.f7169c = cVar;
        this.f7167a = zzbrrVar;
        this.f7168b = z10;
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zza(Throwable th2) {
        try {
            this.f7167a.zze("Internal error: " + th2.getMessage());
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zzb(@Nonnull Object obj) {
        c cVar = this.f7169c;
        ArrayList<Uri> arrayList = (ArrayList) obj;
        try {
            this.f7167a.zzf(arrayList);
            boolean z10 = cVar.f7113o;
            zzfff zzfffVar = cVar.f7112n;
            if (z10 || this.f7168b) {
                for (Uri uriN : arrayList) {
                    if (c.M(uriN, cVar.A, cVar.B)) {
                        uriN = c.N(uriN, cVar.x, "1");
                    } else {
                        if (((Boolean) wa.u.d.f17802c.zzb(zzbar.zzgZ)).booleanValue()) {
                        }
                    }
                    zzfffVar.zzc(uriN.toString(), null);
                }
            }
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }
}
