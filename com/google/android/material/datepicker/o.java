package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements Comparable<o>, Parcelable {
    public static final Parcelable.Creator<o> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f7731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7733c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f7734e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f7735f;

    public static class a implements Parcelable.Creator<o> {
        @Override // android.os.Parcelable.Creator
        public final o createFromParcel(Parcel parcel) {
            int i10 = parcel.readInt();
            int i11 = parcel.readInt();
            Calendar calendarC = w.c(null);
            calendarC.set(1, i10);
            calendarC.set(2, i11);
            return new o(calendarC);
        }

        @Override // android.os.Parcelable.Creator
        public final o[] newArray(int i10) {
            return new o[i10];
        }
    }

    public o(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarA = w.a(calendar);
        this.f7731a = calendarA;
        this.f7733c = calendarA.get(2);
        this.d = calendarA.get(1);
        this.f7734e = calendarA.getMaximum(7);
        this.f7735f = calendarA.getActualMaximum(5);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("LLLL, yyyy", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        this.f7732b = simpleDateFormat.format(calendarA.getTime());
        calendarA.getTimeInMillis();
    }

    @Override // java.lang.Comparable
    public final int compareTo(o oVar) {
        return this.f7731a.compareTo(oVar.f7731a);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f7733c == oVar.f7733c && this.d == oVar.d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f7733c), Integer.valueOf(this.d)});
    }

    public final int l() {
        Calendar calendar = this.f7731a;
        int firstDayOfWeek = calendar.get(7) - calendar.getFirstDayOfWeek();
        return firstDayOfWeek < 0 ? firstDayOfWeek + this.f7734e : firstDayOfWeek;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.d);
        parcel.writeInt(this.f7733c);
    }
}
