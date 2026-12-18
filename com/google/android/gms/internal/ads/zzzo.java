package com.google.android.gms.internal.ads;

import java.lang.reflect.Constructor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
final class zzzo {
    private final zzzn zza;
    private final AtomicBoolean zzb = new AtomicBoolean(false);

    public zzzo(zzzn zzznVar) {
        this.zza = zzznVar;
    }

    public final zzzu zza(Object... objArr) {
        Constructor constructorZza;
        synchronized (this.zzb) {
            if (this.zzb.get()) {
                constructorZza = null;
            } else {
                try {
                    constructorZza = this.zza.zza();
                } catch (ClassNotFoundException unused) {
                    this.zzb.set(true);
                    constructorZza = null;
                } catch (Exception e4) {
                    throw new RuntimeException("Error instantiating extension", e4);
                }
            }
        }
        if (constructorZza == null) {
            return null;
        }
        try {
            return (zzzu) constructorZza.newInstance(objArr);
        } catch (Exception e10) {
            throw new IllegalStateException("Unexpected error creating extractor", e10);
        }
    }
}
