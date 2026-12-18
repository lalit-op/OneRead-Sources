package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfqo extends zzfqd {

    @CheckForNull
    Object[] zzd;
    private int zze;

    public zzfqo() {
        super(4);
    }

    public zzfqo(int i10) {
        super(i10);
        this.zzd = new Object[zzfqp.zzh(i10)];
    }

    @Override // com.google.android.gms.internal.ads.zzfqd, com.google.android.gms.internal.ads.zzfqe
    public final /* bridge */ /* synthetic */ zzfqe zzb(Object obj) {
        zzf(obj);
        return this;
    }

    public final zzfqo zzf(Object obj) {
        obj.getClass();
        if (this.zzd != null) {
            int iZzh = zzfqp.zzh(this.zzb);
            int length = this.zzd.length;
            if (iZzh <= length) {
                int iHashCode = obj.hashCode();
                int iZza = zzfqc.zza(iHashCode);
                while (true) {
                    Object[] objArr = this.zzd;
                    int i10 = iZza & (length - 1);
                    Object obj2 = objArr[i10];
                    if (obj2 != null) {
                        if (obj2.equals(obj)) {
                            break;
                        }
                        iZza = i10 + 1;
                    } else {
                        objArr[i10] = obj;
                        this.zze += iHashCode;
                        super.zza(obj);
                        break;
                    }
                }
                return this;
            }
        }
        this.zzd = null;
        super.zza(obj);
        return this;
    }

    public final zzfqo zzg(Iterable iterable) {
        if (this.zzd != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                zzf(it.next());
            }
        } else {
            super.zzc(iterable);
        }
        return this;
    }

    public final zzfqp zzh() {
        zzfqp zzfqpVarZzs;
        int i10 = this.zzb;
        if (i10 == 0) {
            return zzfrz.zza;
        }
        if (i10 == 1) {
            Object obj = this.zza[0];
            obj.getClass();
            return new zzfsg(obj);
        }
        if (this.zzd == null || zzfqp.zzh(i10) != this.zzd.length) {
            zzfqpVarZzs = zzfqp.zzs(this.zzb, this.zza);
            this.zzb = zzfqpVarZzs.size();
        } else {
            int i11 = this.zzb;
            Object[] objArrCopyOf = this.zza;
            if (zzfqp.zzt(i11, objArrCopyOf.length)) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i11);
            }
            int i12 = this.zze;
            Object[] objArr = this.zzd;
            zzfqpVarZzs = new zzfrz(objArrCopyOf, i12, objArr, objArr.length - 1, this.zzb);
        }
        this.zzc = true;
        this.zzd = null;
        return zzfqpVarZzs;
    }
}
