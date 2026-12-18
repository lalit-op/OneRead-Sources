package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfqn implements Map, Serializable {

    @CheckForNull
    private transient zzfqp zza;

    @CheckForNull
    private transient zzfqp zzb;

    @CheckForNull
    private transient zzfqf zzc;

    public static zzfqn zzc(Map map) {
        Set setEntrySet = map.entrySet();
        zzfqm zzfqmVar = new zzfqm(setEntrySet instanceof Collection ? setEntrySet.size() : 4);
        zzfqmVar.zzb(setEntrySet);
        return zzfqmVar.zzc();
    }

    public static zzfqn zzd() {
        return zzfry.zza;
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public final boolean containsKey(@CheckForNull Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public final boolean containsValue(@CheckForNull Object obj) {
        return values().contains(obj);
    }

    @Override // java.util.Map
    public final boolean equals(@CheckForNull Object obj) {
        return zzfrf.zzb(this, obj);
    }

    @Override // java.util.Map
    @CheckForNull
    public abstract Object get(@CheckForNull Object obj);

    @Override // java.util.Map
    @CheckForNull
    public final Object getOrDefault(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Object obj3 = get(obj);
        return obj3 != null ? obj3 : obj2;
    }

    @Override // java.util.Map
    public final int hashCode() {
        return zzfsf.zza(entrySet());
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    @CheckForNull
    @Deprecated
    public final Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @CheckForNull
    @Deprecated
    public final Object remove(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public final String toString() {
        int size = size();
        zzfpj.zza(size, "size");
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size) * 8, 1073741824L));
        sb2.append('{');
        boolean z10 = true;
        for (Map.Entry entry : entrySet()) {
            if (!z10) {
                sb2.append(", ");
            }
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
            z10 = false;
        }
        sb2.append('}');
        return sb2.toString();
    }

    public abstract zzfqf zza();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final zzfqf values() {
        zzfqf zzfqfVar = this.zzc;
        if (zzfqfVar != null) {
            return zzfqfVar;
        }
        zzfqf zzfqfVarZza = zza();
        this.zzc = zzfqfVarZza;
        return zzfqfVarZza;
    }

    public abstract zzfqp zze();

    public abstract zzfqp zzf();

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final zzfqp entrySet() {
        zzfqp zzfqpVar = this.zza;
        if (zzfqpVar != null) {
            return zzfqpVar;
        }
        zzfqp zzfqpVarZze = zze();
        this.zza = zzfqpVarZze;
        return zzfqpVarZze;
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: zzh, reason: merged with bridge method [inline-methods] */
    public final zzfqp keySet() {
        zzfqp zzfqpVar = this.zzb;
        if (zzfqpVar != null) {
            return zzfqpVar;
        }
        zzfqp zzfqpVarZzf = zzf();
        this.zzb = zzfqpVarZzf;
        return zzfqpVarZzf;
    }
}
