package gc;

import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.MenuItem;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.r;
import com.google.android.material.bottomnavigation.BottomNavigationMenuView;
import j5.l;
import qc.e;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public BottomNavigationMenuView f11622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11623b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11624c;

    public static class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0125a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11625a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public e f11626b;

        /* JADX INFO: renamed from: gc.b$a$a, reason: collision with other inner class name */
        public static class C0125a implements Parcelable.Creator<a> {
            @Override // android.os.Parcelable.Creator
            public final a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final a[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a() {
        }

        public a(Parcel parcel) {
            this.f11625a = parcel.readInt();
            this.f11626b = (e) parcel.readParcelable(a.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f11625a);
            parcel.writeParcelable(this.f11626b, 0);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public final void b(g gVar, boolean z10) {
    }

    @Override // androidx.appcompat.view.menu.m
    public final void c(boolean z10) {
        if (this.f11623b) {
            return;
        }
        if (z10) {
            this.f11622a.a();
            return;
        }
        BottomNavigationMenuView bottomNavigationMenuView = this.f11622a;
        g gVar = bottomNavigationMenuView.f7528y;
        if (gVar == null || bottomNavigationMenuView.f7516k == null) {
            return;
        }
        int size = gVar.size();
        if (size != bottomNavigationMenuView.f7516k.length) {
            bottomNavigationMenuView.a();
            return;
        }
        int i10 = bottomNavigationMenuView.f7517l;
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = bottomNavigationMenuView.f7528y.getItem(i11);
            if (item.isChecked()) {
                bottomNavigationMenuView.f7517l = item.getItemId();
                bottomNavigationMenuView.f7518m = i11;
            }
        }
        if (i10 != bottomNavigationMenuView.f7517l) {
            l.a(bottomNavigationMenuView, bottomNavigationMenuView.f7507a);
        }
        int i12 = bottomNavigationMenuView.f7515j;
        boolean z11 = i12 != -1 ? i12 == 0 : bottomNavigationMenuView.f7528y.l().size() > 3;
        for (int i13 = 0; i13 < size; i13++) {
            bottomNavigationMenuView.x.f11623b = true;
            bottomNavigationMenuView.f7516k[i13].setLabelVisibilityMode(bottomNavigationMenuView.f7515j);
            bottomNavigationMenuView.f7516k[i13].setShifting(z11);
            bottomNavigationMenuView.f7516k[i13].d((i) bottomNavigationMenuView.f7528y.getItem(i13));
            bottomNavigationMenuView.x.f11623b = false;
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean d() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean f(i iVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public final void g(Context context, g gVar) {
        this.f11622a.f7528y = gVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public final int getId() {
        return this.f11624c;
    }

    @Override // androidx.appcompat.view.menu.m
    public final void h(Parcelable parcelable) {
        int iMax;
        if (parcelable instanceof a) {
            BottomNavigationMenuView bottomNavigationMenuView = this.f11622a;
            a aVar = (a) parcelable;
            int i10 = aVar.f11625a;
            int size = bottomNavigationMenuView.f7528y.size();
            for (int i11 = 0; i11 < size; i11++) {
                MenuItem item = bottomNavigationMenuView.f7528y.getItem(i11);
                if (i10 == item.getItemId()) {
                    bottomNavigationMenuView.f7517l = i10;
                    bottomNavigationMenuView.f7518m = i11;
                    item.setChecked(true);
                    break;
                }
            }
            Context context = this.f11622a.getContext();
            e eVar = aVar.f11626b;
            SparseArray<dc.a> sparseArray = new SparseArray<>(eVar.size());
            for (int i12 = 0; i12 < eVar.size(); i12++) {
                int iKeyAt = eVar.keyAt(i12);
                dc.a.C0101a c0101a = (dc.a.C0101a) eVar.valueAt(i12);
                if (c0101a == null) {
                    throw new IllegalArgumentException("BadgeDrawable's savedState cannot be null");
                }
                dc.a aVar2 = new dc.a(context);
                aVar2.g(c0101a.f10385e);
                int i13 = c0101a.d;
                qc.g gVar = aVar2.f10369c;
                dc.a.C0101a c0101a2 = aVar2.f10373h;
                if (i13 != -1 && c0101a2.d != (iMax = Math.max(0, i13))) {
                    c0101a2.d = iMax;
                    gVar.d = true;
                    aVar2.h();
                    aVar2.invalidateSelf();
                }
                int i14 = c0101a.f10382a;
                c0101a2.f10382a = i14;
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(i14);
                vc.g gVar2 = aVar2.f10368b;
                if (gVar2.f17187a.f17210c != colorStateListValueOf) {
                    gVar2.l(colorStateListValueOf);
                    aVar2.invalidateSelf();
                }
                int i15 = c0101a.f10383b;
                c0101a2.f10383b = i15;
                if (gVar.f15572a.getColor() != i15) {
                    gVar.f15572a.setColor(i15);
                    aVar2.invalidateSelf();
                }
                aVar2.f(c0101a.f10389i);
                c0101a2.f10390j = c0101a.f10390j;
                aVar2.h();
                c0101a2.f10391k = c0101a.f10391k;
                aVar2.h();
                sparseArray.put(iKeyAt, aVar2);
            }
            this.f11622a.setBadgeDrawables(sparseArray);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean j(r rVar) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public final Parcelable k() {
        a aVar = new a();
        aVar.f11625a = this.f11622a.getSelectedItemId();
        SparseArray<dc.a> badgeDrawables = this.f11622a.getBadgeDrawables();
        e eVar = new e();
        for (int i10 = 0; i10 < badgeDrawables.size(); i10++) {
            int iKeyAt = badgeDrawables.keyAt(i10);
            dc.a aVarValueAt = badgeDrawables.valueAt(i10);
            if (aVarValueAt == null) {
                throw new IllegalArgumentException("badgeDrawable cannot be null");
            }
            eVar.put(iKeyAt, aVarValueAt.f10373h);
        }
        aVar.f11626b = eVar;
        return aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public final boolean l(i iVar) {
        return false;
    }
}
