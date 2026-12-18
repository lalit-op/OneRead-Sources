package com.google.android.exoplayer2;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public final class g extends Binder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f6105b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableList<Bundle> f6106a;

    static {
        f6105b = ka.z.f13456a >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    public g(ArrayList arrayList) {
        this.f6106a = ImmutableList.copyOf((Collection) arrayList);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            return super.onTransact(i10, parcel, parcel2, i11);
        }
        if (parcel2 == null) {
            return false;
        }
        ImmutableList<Bundle> immutableList = this.f6106a;
        int size = immutableList.size();
        int i12 = parcel.readInt();
        while (i12 < size && parcel2.dataSize() < f6105b) {
            parcel2.writeInt(1);
            parcel2.writeBundle(immutableList.get(i12));
            i12++;
        }
        parcel2.writeInt(i12 < size ? 2 : 0);
        return true;
    }
}
