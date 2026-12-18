package com.google.android.gms.internal.ads;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzacs {
    private final ByteArrayOutputStream zza;
    private final DataOutputStream zzb;

    public zzacs() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.zza = byteArrayOutputStream;
        this.zzb = new DataOutputStream(byteArrayOutputStream);
    }

    private static void zzb(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public final byte[] zza(zzacr zzacrVar) {
        this.zza.reset();
        try {
            zzb(this.zzb, zzacrVar.zza);
            String str = zzacrVar.zzb;
            if (str == null) {
                str = "";
            }
            zzb(this.zzb, str);
            this.zzb.writeLong(zzacrVar.zzc);
            this.zzb.writeLong(zzacrVar.zzd);
            this.zzb.write(zzacrVar.zze);
            this.zzb.flush();
            return this.zza.toByteArray();
        } catch (IOException e4) {
            throw new RuntimeException(e4);
        }
    }
}
