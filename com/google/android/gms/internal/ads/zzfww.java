package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfww {
    private final Class zza;
    private zzfwx zzc;
    private ConcurrentMap zzb = new ConcurrentHashMap();
    private zzggl zzd = zzggl.zza;

    public /* synthetic */ zzfww(Class cls, zzfwv zzfwvVar) {
        this.zza = cls;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ec  */
    private final zzfww zze(@Nullable Object obj, @Nullable Object obj2, zzglk zzglkVar, boolean z10) throws GeneralSecurityException {
        zzfwx zzfwxVar;
        ByteBuffer byteBufferPut;
        byte[] bArrArray;
        zzfwz zzfwzVar;
        List list;
        if (this.zzb == null) {
            throw new IllegalStateException("addPrimitive cannot be called after build");
        }
        if (obj == null && obj2 == null) {
            throw new GeneralSecurityException("at least one of the `fullPrimitive` or `primitive` must be set");
        }
        if (zzglkVar.zzk() != 3) {
            throw new GeneralSecurityException("only ENABLED key is allowed");
        }
        ConcurrentMap concurrentMap = this.zzb;
        Integer numValueOf = Integer.valueOf(zzglkVar.zza());
        if (zzglkVar.zzf() == zzgme.RAW) {
            numValueOf = null;
        }
        zzfvx zzfvxVarZza = zzgdf.zzb().zza(zzgdz.zza(zzglkVar.zzc().zzg(), zzglkVar.zzc().zzf(), zzglkVar.zzc().zzc(), zzglkVar.zzf(), numValueOf), zzfxg.zza());
        int iOrdinal = zzglkVar.zzf().ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    bArrArray = zzfvt.zza;
                } else if (iOrdinal != 4) {
                    throw new GeneralSecurityException("unknown output prefix type");
                }
                zzfwxVar = new zzfwx(obj, obj2, bArrArray, zzglkVar.zzk(), zzglkVar.zzf(), zzglkVar.zza(), zzglkVar.zzc().zzg(), zzfvxVarZza);
                ArrayList arrayList = new ArrayList();
                arrayList.add(zzfwxVar);
                zzfwzVar = new zzfwz(zzfwxVar.zzg(), null);
                list = (List) concurrentMap.put(zzfwzVar, Collections.unmodifiableList(arrayList));
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.addAll(list);
                    arrayList2.add(zzfwxVar);
                    concurrentMap.put(zzfwzVar, Collections.unmodifiableList(arrayList2));
                }
                if (z10) {
                    if (this.zzc == null) {
                        throw new IllegalStateException("you cannot set two primary primitives");
                    }
                    this.zzc = zzfwxVar;
                }
                return this;
            }
            byteBufferPut = ByteBuffer.allocate(5).put((byte) 0);
        } else {
            byteBufferPut = ByteBuffer.allocate(5).put((byte) 1);
        }
        bArrArray = byteBufferPut.putInt(zzglkVar.zza()).array();
        zzfwxVar = new zzfwx(obj, obj2, bArrArray, zzglkVar.zzk(), zzglkVar.zzf(), zzglkVar.zza(), zzglkVar.zzc().zzg(), zzfvxVarZza);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(zzfwxVar);
        zzfwzVar = new zzfwz(zzfwxVar.zzg(), null);
        list = (List) concurrentMap.put(zzfwzVar, Collections.unmodifiableList(arrayList3));
        if (list != null) {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.addAll(list);
            arrayList4.add(zzfwxVar);
            concurrentMap.put(zzfwzVar, Collections.unmodifiableList(arrayList4));
        }
        if (z10) {
            if (this.zzc == null) {
                throw new IllegalStateException("you cannot set two primary primitives");
            }
            this.zzc = zzfwxVar;
        }
        return this;
    }

    public final zzfww zza(@Nullable Object obj, @Nullable Object obj2, zzglk zzglkVar) {
        zze(obj, obj2, zzglkVar, false);
        return this;
    }

    public final zzfww zzb(@Nullable Object obj, @Nullable Object obj2, zzglk zzglkVar) {
        zze(obj, obj2, zzglkVar, true);
        return this;
    }

    public final zzfww zzc(zzggl zzgglVar) {
        if (this.zzb == null) {
            throw new IllegalStateException("setAnnotations cannot be called after build");
        }
        this.zzd = zzgglVar;
        return this;
    }

    public final zzfxb zzd() {
        ConcurrentMap concurrentMap = this.zzb;
        if (concurrentMap == null) {
            throw new IllegalStateException("build cannot be called twice");
        }
        zzfxb zzfxbVar = new zzfxb(concurrentMap, this.zzc, this.zzd, this.zza, null);
        this.zzb = null;
        return zzfxbVar;
    }
}
