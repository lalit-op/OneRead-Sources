package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.GregorianCalendar;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0078a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f7704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f7705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f7706c;
    public final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7707e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7708f;

    /* JADX INFO: renamed from: com.google.android.material.datepicker.a$a, reason: collision with other inner class name */
    public static class C0078a implements Parcelable.Creator<a> {
        @Override // android.os.Parcelable.Creator
        public final a createFromParcel(Parcel parcel) {
            return new a((o) parcel.readParcelable(o.class.getClassLoader()), (o) parcel.readParcelable(o.class.getClassLoader()), (o) parcel.readParcelable(o.class.getClassLoader()), (b) parcel.readParcelable(b.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        public final a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public interface b extends Parcelable {
        boolean isValid();
    }

    public a(o oVar, o oVar2, o oVar3, b bVar) {
        this.f7704a = oVar;
        this.f7705b = oVar2;
        this.f7706c = oVar3;
        this.d = bVar;
        if (oVar.f7731a.compareTo(oVar3.f7731a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (oVar3.f7731a.compareTo(oVar2.f7731a) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (!(oVar.f7731a instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        int i10 = oVar2.d;
        int i11 = oVar.d;
        this.f7708f = (oVar2.f7733c - oVar.f7733c) + ((i10 - i11) * 12) + 1;
        this.f7707e = (i10 - i11) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f7704a.equals(aVar.f7704a) && this.f7705b.equals(aVar.f7705b) && this.f7706c.equals(aVar.f7706c) && this.d.equals(aVar.d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f7704a, this.f7705b, this.f7706c, this.d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f7704a, 0);
        parcel.writeParcelable(this.f7705b, 0);
        parcel.writeParcelable(this.f7706c, 0);
        parcel.writeParcelable(this.d, 0);
    }
}
