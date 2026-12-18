package com.google.android.gms.ads;

import android.app.IntentService;
import android.content.Intent;
import android.os.RemoteException;
import com.google.android.gms.internal.ads.zzbnc;
import com.google.android.gms.internal.ads.zzbqv;
import com.google.android.gms.internal.ads.zzbza;
import wa.e;
import wa.q;
import wa.s;

/* JADX INFO: loaded from: classes.dex */
public class AdService extends IntentService {
    public AdService() {
        super("AdService");
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        try {
            q qVar = s.f17771f.f17773b;
            zzbnc zzbncVar = new zzbnc();
            qVar.getClass();
            ((zzbqv) new e(this, zzbncVar).d(this, false)).zze(intent);
        } catch (RemoteException e4) {
            zzbza.zzg("RemoteException calling handleNotificationIntent: ".concat(e4.toString()));
        }
    }
}
