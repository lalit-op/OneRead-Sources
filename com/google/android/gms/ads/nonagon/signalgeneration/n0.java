package com.google.android.gms.ads.nonagon.signalgeneration;

import android.net.Uri;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbar;
import com.google.android.gms.internal.ads.zzbrr;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzfff;
import com.google.android.gms.internal.ads.zzfuf;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements zzfuf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zzbrr f7173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f7174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f7175c;

    public n0(c cVar, zzbrr zzbrrVar, boolean z10) {
        this.f7175c = cVar;
        this.f7173a = zzbrrVar;
        this.f7174b = z10;
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zza(Throwable th2) {
        try {
            this.f7173a.zze("Internal error: " + th2.getMessage());
        } catch (RemoteException e4) {
            zzbza.zzh("", e4);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfuf
    public final void zzb(@Nonnull Object obj) {
        c cVar;
        List<Uri> list = (List) obj;
        try {
            Iterator it = list.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                cVar = this.f7175c;
                if (zHasNext) {
                    if (c.M((Uri) it.next(), cVar.f7121y, cVar.f7122z)) {
                        cVar.f7118u.getAndIncrement();
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f7173a.zzf(list);
            boolean z10 = cVar.f7114p;
            zzfff zzfffVar = cVar.f7112n;
            if (z10 || this.f7174b) {
                for (Uri uriN : list) {
                    if (c.M(uriN, cVar.f7121y, cVar.f7122z)) {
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
