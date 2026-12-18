package com.google.android.gms.internal.ads;

import a.j;
import com.google.android.gms.internal.ads.zzgom;
import com.google.android.gms.internal.ads.zzgon;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzgon<MessageType extends zzgon<MessageType, BuilderType>, BuilderType extends zzgom<MessageType, BuilderType>> implements zzgrw {
    protected int zza = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static void zzav(Iterable iterable, List list) {
        zzgqw.zze(iterable);
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(iterable.size() + list.size());
        }
        int size = list.size();
        for (Object obj : iterable) {
            if (obj == null) {
                String strH = j.h("Element at index ", list.size() - size, " is null.");
                int size2 = list.size();
                while (true) {
                    size2--;
                    if (size2 < size) {
                        throw new NullPointerException(strH);
                    }
                    list.remove(size2);
                }
            } else {
                list.add(obj);
            }
        }
    }

    public int zzat(zzgsp zzgspVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzgrw
    public final zzgpe zzau() {
        try {
            int iZzaz = zzaz();
            zzgpe zzgpeVar = zzgpe.zzb;
            byte[] bArr = new byte[iZzaz];
            zzgpt zzgptVarZzG = zzgpt.zzG(bArr);
            zzaV(zzgptVarZzG);
            zzgptVarZzG.zzI();
            return new zzgpa(bArr);
        } catch (IOException e4) {
            throw new RuntimeException(androidx.appcompat.widget.wps.fc.codec.a.i("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e4);
        }
    }

    public final void zzaw(OutputStream outputStream) {
        zzgpt zzgptVarZzH = zzgpt.zzH(outputStream, zzgpt.zzB(zzaz()));
        zzaV(zzgptVarZzH);
        zzgptVarZzH.zzN();
    }

    @Override // com.google.android.gms.internal.ads.zzgrw
    public final byte[] zzax() {
        try {
            byte[] bArr = new byte[zzaz()];
            zzgpt zzgptVarZzG = zzgpt.zzG(bArr);
            zzaV(zzgptVarZzG);
            zzgptVarZzG.zzI();
            return bArr;
        } catch (IOException e4) {
            throw new RuntimeException(androidx.appcompat.widget.wps.fc.codec.a.i("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e4);
        }
    }
}
