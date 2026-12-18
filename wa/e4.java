package wa;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.gms.internal.ads.zzbyt;

/* JADX INFO: loaded from: classes.dex */
public final class e4 extends nb.a {
    public static final Parcelable.Creator<e4> CREATOR = new f4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f17660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17661c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e4[] f17664g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f17665h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f17666i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f17667j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f17668k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f17669l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f17670m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f17671n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f17672o;

    public e4() {
        this("interstitial_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c2  */
    public e4(Context context, oa.f[] fVarArr) {
        int i10;
        int i11;
        String str;
        int dimensionPixelSize;
        oa.f fVar = fVarArr[0];
        this.d = false;
        int i12 = fVar.f15046a;
        int i13 = fVar.f15047b;
        boolean z10 = i12 == -3 && i13 == -4;
        this.f17666i = z10;
        this.f17670m = false;
        boolean z11 = fVar.d;
        this.f17671n = z11;
        boolean z12 = fVar.f15050f;
        this.f17672o = z12;
        if (z10) {
            oa.f fVar2 = oa.f.f15036h;
            this.f17662e = fVar2.f15046a;
            i13 = fVar2.f15047b;
        } else {
            this.f17662e = i12;
            if (z11) {
                i13 = fVar.f15049e;
            } else if (z12) {
                i13 = fVar.f15051g;
            }
        }
        this.f17660b = i13;
        boolean z13 = this.f17662e == -1;
        boolean z14 = i13 == -2;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (z13) {
            zzbyt zzbytVar = s.f17771f.f17772a;
            if (context.getResources().getConfiguration().orientation != 2) {
                dimensionPixelSize = displayMetrics.widthPixels;
            } else {
                DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                if (((int) (displayMetrics2.heightPixels / displayMetrics2.density)) < 600) {
                    DisplayMetrics displayMetrics3 = context.getResources().getDisplayMetrics();
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    if (windowManager != null) {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        defaultDisplay.getRealMetrics(displayMetrics3);
                        int i14 = displayMetrics3.heightPixels;
                        int i15 = displayMetrics3.widthPixels;
                        defaultDisplay.getMetrics(displayMetrics3);
                        int i16 = displayMetrics3.heightPixels;
                        int i17 = displayMetrics3.widthPixels;
                        if (i16 == i14 && i17 == i15) {
                            int i18 = displayMetrics.widthPixels;
                            int identifier = context.getResources().getIdentifier("navigation_bar_width", "dimen", "android");
                            dimensionPixelSize = i18 - (identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
                        } else {
                            dimensionPixelSize = displayMetrics.widthPixels;
                        }
                    } else {
                        dimensionPixelSize = displayMetrics.widthPixels;
                    }
                } else {
                    dimensionPixelSize = displayMetrics.widthPixels;
                }
            }
            this.f17663f = dimensionPixelSize;
            double d = dimensionPixelSize / displayMetrics.density;
            i10 = (int) d;
            if (d - ((double) i10) >= 0.01d) {
                i10++;
            }
        } else {
            i10 = this.f17662e;
            zzbyt zzbytVar2 = s.f17771f.f17772a;
            this.f17663f = zzbyt.zzq(displayMetrics, i10);
        }
        if (z14) {
            int i19 = (int) (displayMetrics.heightPixels / displayMetrics.density);
            i11 = i19 <= 400 ? 32 : i19 <= 720 ? 50 : 90;
        } else {
            i11 = i13;
        }
        zzbyt zzbytVar3 = s.f17771f.f17772a;
        this.f17661c = zzbyt.zzq(displayMetrics, i11);
        if (z13 || z14) {
            str = i10 + "x" + i11 + "_as";
        } else if (z11 || z12) {
            str = this.f17662e + "x" + i13 + "_as";
        } else {
            str = z10 ? "320x50_mb" : fVar.f15048c;
        }
        this.f17659a = str;
        int length = fVarArr.length;
        if (length > 1) {
            this.f17664g = new e4[length];
            for (int i20 = 0; i20 < fVarArr.length; i20++) {
                this.f17664g[i20] = new e4(fVarArr[i20], context);
            }
        } else {
            this.f17664g = null;
        }
        this.f17665h = false;
        this.f17667j = false;
    }

    public e4(String str, int i10, int i11, boolean z10, int i12, int i13, e4[] e4VarArr, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18) {
        this.f17659a = str;
        this.f17660b = i10;
        this.f17661c = i11;
        this.d = z10;
        this.f17662e = i12;
        this.f17663f = i13;
        this.f17664g = e4VarArr;
        this.f17665h = z11;
        this.f17666i = z12;
        this.f17667j = z13;
        this.f17668k = z14;
        this.f17669l = z15;
        this.f17670m = z16;
        this.f17671n = z17;
        this.f17672o = z18;
    }

    public e4(oa.f fVar, Context context) {
        this(context, new oa.f[]{fVar});
    }

    public static e4 s() {
        return new e4("interstitial_mb", 0, 0, false, 0, 0, null, false, false, false, false, true, false, false, false);
    }

    public static e4 t() {
        return new e4("320x50_mb", 0, 0, false, 0, 0, null, true, false, false, false, false, false, false, false);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iQ0 = a.m.Q0(parcel, 20293);
        a.m.L0(parcel, 2, this.f17659a);
        a.m.I0(parcel, 3, this.f17660b);
        a.m.I0(parcel, 4, this.f17661c);
        a.m.E0(parcel, 5, this.d);
        a.m.I0(parcel, 6, this.f17662e);
        a.m.I0(parcel, 7, this.f17663f);
        a.m.O0(parcel, 8, this.f17664g, i10);
        a.m.E0(parcel, 9, this.f17665h);
        a.m.E0(parcel, 10, this.f17666i);
        a.m.E0(parcel, 11, this.f17667j);
        a.m.E0(parcel, 12, this.f17668k);
        a.m.E0(parcel, 13, this.f17669l);
        a.m.E0(parcel, 14, this.f17670m);
        a.m.E0(parcel, 15, this.f17671n);
        a.m.E0(parcel, 16, this.f17672o);
        a.m.T0(parcel, iQ0);
    }
}
