package ia;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.WindowManager;
import android.view.accessibility.CaptioningManager;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.j0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import com.google.common.primitives.Ints;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.RandomAccess;
import java.util.concurrent.atomic.AtomicReference;
import ka.z;
import u9.e0;
import u9.f0;

/* JADX INFO: loaded from: classes.dex */
public final class d extends ia.h {
    public static final Ordering<Integer> d = Ordering.from(new ha.e(1));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Ordering<Integer> f12486e = Ordering.from(new e.a(2));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ia.f.b f12487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicReference<c> f12488c;

    public static final class a extends g<a> implements Comparable<a> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f12489e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f12490f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f12491g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final c f12492h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f12493i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f12494j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f12495k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f12496l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f12497m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f12498n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f12499o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final boolean f12500p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final int f12501q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final int f12502r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public final int f12503s;
        public final int t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final boolean f12504u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final boolean f12505v;

        public a(int i10, e0 e0Var, int i11, c cVar, int i12, boolean z10) {
            int i13;
            int iC;
            String[] strArrSplit;
            int iC2;
            boolean z11;
            super(i10, i11, e0Var);
            this.f12492h = cVar;
            this.f12491g = d.f(this.d.f6175c);
            int i14 = 0;
            this.f12493i = d.d(i12, false);
            int i15 = 0;
            while (true) {
                int size = cVar.f12567n.size();
                i13 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                if (i15 >= size) {
                    i15 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                    iC = 0;
                    break;
                } else {
                    iC = d.c(this.d, cVar.f12567n.get(i15), false);
                    if (iC > 0) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.f12495k = i15;
            this.f12494j = iC;
            int i16 = this.d.f6176e;
            int i17 = cVar.f12568o;
            this.f12496l = (i16 == 0 || i16 != i17) ? Integer.bitCount(i16 & i17) : com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
            j0 j0Var = this.d;
            int i18 = j0Var.f6176e;
            this.f12497m = i18 == 0 || (i18 & 1) != 0;
            this.f12500p = (j0Var.d & 1) != 0;
            int i19 = j0Var.f6194y;
            this.f12501q = i19;
            this.f12502r = j0Var.f6195z;
            int i20 = j0Var.f6179h;
            this.f12503s = i20;
            this.f12490f = (i20 == -1 || i20 <= cVar.f12570q) && (i19 == -1 || i19 <= cVar.f12569p);
            Configuration configuration = Resources.getSystem().getConfiguration();
            int i21 = z.f13456a;
            if (i21 >= 24) {
                strArrSplit = configuration.getLocales().toLanguageTags().split(",", -1);
            } else {
                String[] strArr = new String[1];
                Locale locale = configuration.locale;
                strArr[0] = i21 >= 21 ? locale.toLanguageTag() : locale.toString();
                strArrSplit = strArr;
            }
            for (int i22 = 0; i22 < strArrSplit.length; i22++) {
                strArrSplit[i22] = z.B(strArrSplit[i22]);
            }
            int i23 = 0;
            while (true) {
                if (i23 >= strArrSplit.length) {
                    i23 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                    iC2 = 0;
                    break;
                } else {
                    iC2 = d.c(this.d, strArrSplit[i23], false);
                    if (iC2 > 0) {
                        break;
                    } else {
                        i23++;
                    }
                }
            }
            this.f12498n = i23;
            this.f12499o = iC2;
            int i24 = 0;
            while (true) {
                ImmutableList<String> immutableList = cVar.f12571r;
                if (i24 >= immutableList.size()) {
                    break;
                }
                String str = this.d.f6183l;
                if (str != null && str.equals(immutableList.get(i24))) {
                    i13 = i24;
                    break;
                }
                i24++;
            }
            this.t = i13;
            this.f12504u = (i12 & 128) == 128;
            this.f12505v = (i12 & 64) == 64;
            c cVar2 = this.f12492h;
            if (d.d(i12, cVar2.K) && ((z11 = this.f12490f) || cVar2.F)) {
                i14 = (!d.d(i12, false) || !z11 || this.d.f6179h == -1 || cVar2.f12575w || cVar2.f12574v || (!cVar2.M && z10)) ? 1 : 2;
            }
            this.f12489e = i14;
        }

        @Override // ia.d.g
        public final int a() {
            return this.f12489e;
        }

        @Override // ia.d.g
        public final boolean b(g gVar) {
            int i10;
            String str;
            int i11;
            a aVar = (a) gVar;
            c cVar = this.f12492h;
            boolean z10 = cVar.I;
            j0 j0Var = aVar.d;
            j0 j0Var2 = this.d;
            if ((z10 || ((i11 = j0Var2.f6194y) != -1 && i11 == j0Var.f6194y)) && ((cVar.G || ((str = j0Var2.f6183l) != null && TextUtils.equals(str, j0Var.f6183l))) && (cVar.H || ((i10 = j0Var2.f6195z) != -1 && i10 == j0Var.f6195z)))) {
                if (!cVar.J) {
                    if (this.f12504u != aVar.f12504u || this.f12505v != aVar.f12505v) {
                    }
                }
                return true;
            }
            return false;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final int compareTo(a aVar) {
            boolean z10 = this.f12493i;
            boolean z11 = this.f12490f;
            Object objReverse = (z11 && z10) ? d.d : d.d.reverse();
            com.google.common.collect.h hVarB = com.google.common.collect.h.f8364a.c(z10, aVar.f12493i).b(Integer.valueOf(this.f12495k), Integer.valueOf(aVar.f12495k), Ordering.natural().reverse()).a(this.f12494j, aVar.f12494j).a(this.f12496l, aVar.f12496l).c(this.f12500p, aVar.f12500p).c(this.f12497m, aVar.f12497m).b(Integer.valueOf(this.f12498n), Integer.valueOf(aVar.f12498n), Ordering.natural().reverse()).a(this.f12499o, aVar.f12499o).c(z11, aVar.f12490f).b(Integer.valueOf(this.t), Integer.valueOf(aVar.t), Ordering.natural().reverse());
            int i10 = this.f12503s;
            Integer numValueOf = Integer.valueOf(i10);
            int i11 = aVar.f12503s;
            com.google.common.collect.h hVarB2 = hVarB.b(numValueOf, Integer.valueOf(i11), this.f12492h.f12574v ? d.d.reverse() : d.f12486e).c(this.f12504u, aVar.f12504u).c(this.f12505v, aVar.f12505v).b(Integer.valueOf(this.f12501q), Integer.valueOf(aVar.f12501q), objReverse).b(Integer.valueOf(this.f12502r), Integer.valueOf(aVar.f12502r), objReverse);
            Integer numValueOf2 = Integer.valueOf(i10);
            Integer numValueOf3 = Integer.valueOf(i11);
            if (!z.a(this.f12491g, aVar.f12491g)) {
                objReverse = d.f12486e;
            }
            return hVarB2.b(numValueOf2, numValueOf3, objReverse).e();
        }
    }

    public static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f12506a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f12507b;

        public b(j0 j0Var, int i10) {
            this.f12506a = (j0Var.d & 1) != 0;
            this.f12507b = d.d(i10, false);
        }

        @Override // java.lang.Comparable
        public final int compareTo(b bVar) {
            b bVar2 = bVar;
            return com.google.common.collect.h.f8364a.c(this.f12507b, bVar2.f12507b).c(this.f12506a, bVar2.f12506a).e();
        }
    }

    public static final class c extends l {
        public static final /* synthetic */ int P = 0;
        public final int A;
        public final boolean B;
        public final boolean C;
        public final boolean D;
        public final boolean E;
        public final boolean F;
        public final boolean G;
        public final boolean H;
        public final boolean I;
        public final boolean J;
        public final boolean K;
        public final boolean L;
        public final boolean M;
        public final SparseArray<Map<f0, e>> N;
        public final SparseBooleanArray O;

        static {
            new c(new C0133d());
        }

        public c(C0133d c0133d) {
            super(c0133d);
            this.B = c0133d.f12508z;
            this.C = c0133d.A;
            this.D = c0133d.B;
            this.E = c0133d.C;
            this.F = c0133d.D;
            this.G = c0133d.E;
            this.H = c0133d.F;
            this.I = c0133d.G;
            this.J = c0133d.H;
            this.A = c0133d.I;
            this.K = c0133d.J;
            this.L = c0133d.K;
            this.M = c0133d.L;
            this.N = c0133d.M;
            this.O = c0133d.N;
        }

        public static String a(int i10) {
            return Integer.toString(i10, 36);
        }

        @Override // ia.l
        public final boolean equals(Object obj) {
            boolean z10;
            boolean z11;
            boolean z12;
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            if (super.equals(cVar) && this.B == cVar.B && this.C == cVar.C && this.D == cVar.D && this.E == cVar.E && this.F == cVar.F && this.G == cVar.G && this.H == cVar.H && this.I == cVar.I && this.J == cVar.J && this.A == cVar.A && this.K == cVar.K && this.L == cVar.L && this.M == cVar.M) {
                SparseBooleanArray sparseBooleanArray = this.O;
                int size = sparseBooleanArray.size();
                SparseBooleanArray sparseBooleanArray2 = cVar.O;
                if (sparseBooleanArray2.size() == size) {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= size) {
                            z10 = true;
                            break;
                        }
                        if (sparseBooleanArray2.indexOfKey(sparseBooleanArray.keyAt(i10)) < 0) {
                            z10 = false;
                            break;
                        }
                        i10++;
                    }
                } else {
                    z10 = false;
                    break;
                }
                if (z10) {
                    SparseArray<Map<f0, e>> sparseArray = this.N;
                    int size2 = sparseArray.size();
                    SparseArray<Map<f0, e>> sparseArray2 = cVar.N;
                    if (sparseArray2.size() != size2) {
                        z11 = false;
                    } else {
                        int i11 = 0;
                        while (true) {
                            if (i11 < size2) {
                                int iIndexOfKey = sparseArray2.indexOfKey(sparseArray.keyAt(i11));
                                if (iIndexOfKey < 0) {
                                    break;
                                }
                                Map<f0, e> mapValueAt = sparseArray.valueAt(i11);
                                Map<f0, e> mapValueAt2 = sparseArray2.valueAt(iIndexOfKey);
                                if (mapValueAt2.size() == mapValueAt.size()) {
                                    Iterator<Map.Entry<f0, e>> it = mapValueAt.entrySet().iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            z12 = true;
                                            break;
                                        }
                                        Map.Entry<f0, e> next = it.next();
                                        f0 key = next.getKey();
                                        if (!mapValueAt2.containsKey(key) || !z.a(next.getValue(), mapValueAt2.get(key))) {
                                            z12 = false;
                                            break;
                                        }
                                    }
                                } else {
                                    z12 = false;
                                    break;
                                }
                                if (!z12) {
                                    break;
                                }
                                i11++;
                            } else {
                                z11 = true;
                            }
                        }
                        z11 = false;
                    }
                    if (z11) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // ia.l
        public final int hashCode() {
            return ((((((((((((((((((((((((((super.hashCode() + 31) * 31) + (this.B ? 1 : 0)) * 31) + (this.C ? 1 : 0)) * 31) + (this.D ? 1 : 0)) * 31) + (this.E ? 1 : 0)) * 31) + (this.F ? 1 : 0)) * 31) + (this.G ? 1 : 0)) * 31) + (this.H ? 1 : 0)) * 31) + (this.I ? 1 : 0)) * 31) + (this.J ? 1 : 0)) * 31) + this.A) * 31) + (this.K ? 1 : 0)) * 31) + (this.L ? 1 : 0)) * 31) + (this.M ? 1 : 0);
        }

        @Override // ia.l, com.google.android.exoplayer2.h
        public final Bundle toBundle() {
            Bundle bundle = super.toBundle();
            bundle.putBoolean(a(1000), this.B);
            bundle.putBoolean(a(1001), this.C);
            bundle.putBoolean(a(1002), this.D);
            bundle.putBoolean(a(1015), this.E);
            bundle.putBoolean(a(PlaybackException.ERROR_CODE_TIMEOUT), this.F);
            bundle.putBoolean(a(PlaybackException.ERROR_CODE_FAILED_RUNTIME_CHECK), this.G);
            bundle.putBoolean(a(1005), this.H);
            bundle.putBoolean(a(1006), this.I);
            bundle.putBoolean(a(1016), this.J);
            bundle.putInt(a(1007), this.A);
            bundle.putBoolean(a(1008), this.K);
            bundle.putBoolean(a(1009), this.L);
            bundle.putBoolean(a(1010), this.M);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray = new SparseArray();
            int i10 = 0;
            while (true) {
                SparseArray<Map<f0, e>> sparseArray2 = this.N;
                if (i10 >= sparseArray2.size()) {
                    break;
                }
                int iKeyAt = sparseArray2.keyAt(i10);
                for (Map.Entry<f0, e> entry : sparseArray2.valueAt(i10).entrySet()) {
                    e value = entry.getValue();
                    if (value != null) {
                        sparseArray.put(arrayList2.size(), value);
                    }
                    arrayList2.add(entry.getKey());
                    arrayList.add(Integer.valueOf(iKeyAt));
                }
                bundle.putIntArray(a(1011), Ints.K(arrayList));
                bundle.putParcelableArrayList(a(1012), ka.b.d(arrayList2));
                String strA = a(1013);
                SparseArray<? extends Parcelable> sparseArray3 = new SparseArray<>(sparseArray.size());
                for (int i11 = 0; i11 < sparseArray.size(); i11++) {
                    sparseArray3.put(sparseArray.keyAt(i11), ((com.google.android.exoplayer2.h) sparseArray.valueAt(i11)).toBundle());
                }
                bundle.putSparseParcelableArray(strA, sparseArray3);
                i10++;
            }
            String strA2 = a(1014);
            SparseBooleanArray sparseBooleanArray = this.O;
            int[] iArr = new int[sparseBooleanArray.size()];
            for (int i12 = 0; i12 < sparseBooleanArray.size(); i12++) {
                iArr[i12] = sparseBooleanArray.keyAt(i12);
            }
            bundle.putIntArray(strA2, iArr);
            return bundle;
        }
    }

    /* JADX INFO: renamed from: ia.d$d, reason: collision with other inner class name */
    public static final class C0133d extends l.a {
        public boolean A;
        public boolean B;
        public boolean C;
        public boolean D;
        public boolean E;
        public boolean F;
        public boolean G;
        public boolean H;
        public int I;
        public boolean J;
        public boolean K;
        public boolean L;
        public final SparseArray<Map<f0, e>> M;
        public final SparseBooleanArray N;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public boolean f12508z;

        @Deprecated
        public C0133d() {
            this.M = new SparseArray<>();
            this.N = new SparseBooleanArray();
            c();
        }

        public C0133d(Context context) {
            d(context);
            e(context);
            this.M = new SparseArray<>();
            this.N = new SparseBooleanArray();
            c();
        }

        @Override // ia.l.a
        public final l.a b(int i10, int i11) {
            super.b(i10, i11);
            return this;
        }

        public final void c() {
            this.f12508z = true;
            this.A = false;
            this.B = true;
            this.C = false;
            this.D = true;
            this.E = false;
            this.F = false;
            this.G = false;
            this.H = false;
            this.I = 0;
            this.J = true;
            this.K = false;
            this.L = true;
        }

        public final void d(Context context) {
            CaptioningManager captioningManager;
            int i10 = z.f13456a;
            if (i10 >= 19) {
                if ((i10 >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                    this.t = 1088;
                    Locale locale = captioningManager.getLocale();
                    if (locale != null) {
                        this.f12594s = ImmutableList.of(i10 >= 21 ? locale.toLanguageTag() : locale.toString());
                    }
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:49:0x00e4  */
        /* JADX WARN: Code duplicated, block: B:51:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:52:0x00fe A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:53:0x0100  */
        /* JADX WARN: Code duplicated, block: B:54:0x0104  */
        public final void e(Context context) {
            Point point;
            DisplayManager displayManager;
            int i10 = z.f13456a;
            String str = null;
            Display display = (i10 < 17 || (displayManager = (DisplayManager) context.getSystemService("display")) == null) ? null : displayManager.getDisplay(0);
            if (display == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                windowManager.getClass();
                display = windowManager.getDefaultDisplay();
            }
            if (display.getDisplayId() == 0 && z.z(context)) {
                String str2 = i10 < 28 ? "sys.display-size" : "vendor.display-size";
                try {
                    Class<?> cls = Class.forName("android.os.SystemProperties");
                    str = (String) cls.getMethod("get", String.class).invoke(cls, str2);
                } catch (Exception e4) {
                    ka.a.g("Util", str2.length() != 0 ? "Failed to read system property ".concat(str2) : new String("Failed to read system property "), e4);
                }
                if (!TextUtils.isEmpty(str)) {
                    try {
                        String[] strArrSplit = str.trim().split("x", -1);
                        if (strArrSplit.length == 2) {
                            int i11 = Integer.parseInt(strArrSplit[0]);
                            int i12 = Integer.parseInt(strArrSplit[1]);
                            if (i11 > 0 && i12 > 0) {
                                point = new Point(i11, i12);
                            }
                        }
                    } catch (NumberFormatException unused) {
                    }
                    String strValueOf = String.valueOf(str);
                    Log.e("Util", strValueOf.length() != 0 ? "Invalid display size: ".concat(strValueOf) : new String("Invalid display size: "));
                    if (!"Sony".equals(z.f13458c) && z.d.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd")) {
                        point = new Point(3840, 2160);
                    } else {
                        point = new Point();
                        if (i10 >= 23) {
                            Display.Mode mode = display.getMode();
                            point.x = mode.getPhysicalWidth();
                            point.y = mode.getPhysicalHeight();
                        } else if (i10 >= 17) {
                            display.getRealSize(point);
                        } else {
                            display.getSize(point);
                        }
                    }
                } else if (!"Sony".equals(z.f13458c)) {
                    point = new Point();
                    if (i10 >= 23) {
                        Display.Mode mode2 = display.getMode();
                        point.x = mode2.getPhysicalWidth();
                        point.y = mode2.getPhysicalHeight();
                    } else if (i10 >= 17) {
                        display.getRealSize(point);
                    } else {
                        display.getSize(point);
                    }
                } else {
                    point = new Point();
                    if (i10 >= 23) {
                        Display.Mode mode3 = display.getMode();
                        point.x = mode3.getPhysicalWidth();
                        point.y = mode3.getPhysicalHeight();
                    } else if (i10 >= 17) {
                        display.getRealSize(point);
                    } else {
                        display.getSize(point);
                    }
                }
            } else {
                point = new Point();
                if (i10 >= 23) {
                    Display.Mode mode4 = display.getMode();
                    point.x = mode4.getPhysicalWidth();
                    point.y = mode4.getPhysicalHeight();
                } else if (i10 >= 17) {
                    display.getRealSize(point);
                } else {
                    display.getSize(point);
                }
            }
            b(point.x, point.y);
        }
    }

    public static final class e implements com.google.android.exoplayer2.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f12510b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f12511c;

        static {
            new a5.c(7);
        }

        public e(int i10, int i11, int[] iArr) {
            this.f12509a = i10;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            this.f12510b = iArrCopyOf;
            this.f12511c = i11;
            Arrays.sort(iArrCopyOf);
        }

        public static String a(int i10) {
            return Integer.toString(i10, 36);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || e.class != obj.getClass()) {
                return false;
            }
            e eVar = (e) obj;
            return this.f12509a == eVar.f12509a && Arrays.equals(this.f12510b, eVar.f12510b) && this.f12511c == eVar.f12511c;
        }

        public final int hashCode() {
            return ((Arrays.hashCode(this.f12510b) + (this.f12509a * 31)) * 31) + this.f12511c;
        }

        @Override // com.google.android.exoplayer2.h
        public final Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putInt(a(0), this.f12509a);
            bundle.putIntArray(a(1), this.f12510b);
            bundle.putInt(a(2), this.f12511c);
            return bundle;
        }
    }

    public static final class f extends g<f> implements Comparable<f> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f12512e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f12513f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f12514g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f12515h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f12516i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f12517j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f12518k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f12519l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f12520m;

        public f(int i10, e0 e0Var, int i11, c cVar, int i12, String str) {
            int iBitCount;
            int iC;
            super(i10, i11, e0Var);
            int i13 = 0;
            this.f12513f = d.d(i12, false);
            int i14 = this.d.d & (~cVar.A);
            this.f12514g = (i14 & 1) != 0;
            this.f12515h = (i14 & 2) != 0;
            ImmutableList<String> immutableList = cVar.f12572s;
            ImmutableList<String> immutableListOf = immutableList.isEmpty() ? ImmutableList.of("") : immutableList;
            int i15 = 0;
            while (true) {
                int size = immutableListOf.size();
                iBitCount = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                if (i15 >= size) {
                    i15 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                    iC = 0;
                    break;
                } else {
                    iC = d.c(this.d, immutableListOf.get(i15), cVar.f12573u);
                    if (iC > 0) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
            this.f12516i = i15;
            this.f12517j = iC;
            int i16 = this.d.f6176e;
            int i17 = cVar.t;
            iBitCount = (i16 == 0 || i16 != i17) ? Integer.bitCount(i16 & i17) : iBitCount;
            this.f12518k = iBitCount;
            this.f12520m = (this.d.f6176e & 1088) != 0;
            int iC2 = d.c(this.d, str, d.f(str) == null);
            this.f12519l = iC2;
            boolean z10 = iC > 0 || (immutableList.isEmpty() && iBitCount > 0) || this.f12514g || (this.f12515h && iC2 > 0);
            if (d.d(i12, cVar.K) && z10) {
                i13 = 1;
            }
            this.f12512e = i13;
        }

        @Override // ia.d.g
        public final int a() {
            return this.f12512e;
        }

        @Override // ia.d.g
        public final /* bridge */ /* synthetic */ boolean b(g gVar) {
            return false;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public final int compareTo(f fVar) {
            com.google.common.collect.h hVarB = com.google.common.collect.h.f8364a.c(this.f12513f, fVar.f12513f).b(Integer.valueOf(this.f12516i), Integer.valueOf(fVar.f12516i), Ordering.natural().reverse());
            int i10 = this.f12517j;
            com.google.common.collect.h hVarA = hVarB.a(i10, fVar.f12517j);
            int i11 = this.f12518k;
            com.google.common.collect.h hVarA2 = hVarA.a(i11, fVar.f12518k).c(this.f12514g, fVar.f12514g).b(Boolean.valueOf(this.f12515h), Boolean.valueOf(fVar.f12515h), i10 == 0 ? Ordering.natural() : Ordering.natural().reverse()).a(this.f12519l, fVar.f12519l);
            if (i11 == 0) {
                hVarA2 = hVarA2.d(this.f12520m, fVar.f12520m);
            }
            return hVarA2.e();
        }
    }

    public static abstract class g<T extends g<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f12521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final e0 f12522b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f12523c;
        public final j0 d;

        public interface a<T extends g<T>> {
            ImmutableList a(int i10, e0 e0Var, int[] iArr);
        }

        public g(int i10, int i11, e0 e0Var) {
            this.f12521a = i10;
            this.f12522b = e0Var;
            this.f12523c = i11;
            this.d = e0Var.f16569c[i11];
        }

        public abstract int a();

        public abstract boolean b(T t);
    }

    public static final class h extends g<h> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f12524e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final c f12525f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f12526g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f12527h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f12528i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f12529j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final int f12530k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public final int f12531l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f12532m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final boolean f12533n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f12534o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final boolean f12535p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final boolean f12536q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final int f12537r;

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:110:0x012f  */
        /* JADX WARN: Code duplicated, block: B:115:0x0138  */
        /* JADX WARN: Code duplicated, block: B:31:0x004b  */
        /* JADX WARN: Code duplicated, block: B:51:0x0079  */
        public h(int i10, e0 e0Var, int i11, c cVar, int i12, int i13, boolean z10) {
            boolean z11;
            boolean z12;
            int i14;
            boolean z13;
            byte b10;
            int i15;
            j0 j0Var;
            int i16;
            int i17;
            int i18;
            j0 j0Var2;
            int i19;
            int i20;
            int i21;
            super(i10, i11, e0Var);
            this.f12525f = cVar;
            int i22 = cVar.D ? 24 : 16;
            int i23 = 0;
            this.f12533n = cVar.C && (i13 & i22) != 0;
            if (!z10 || (((i19 = (j0Var2 = this.d).f6188q) != -1 && i19 > cVar.f12555a) || ((i20 = j0Var2.f6189r) != -1 && i20 > cVar.f12556b))) {
                z11 = false;
            } else {
                float f10 = j0Var2.f6190s;
                if ((f10 == -1.0f || f10 <= cVar.f12557c) && ((i21 = j0Var2.f6179h) == -1 || i21 <= cVar.d)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            this.f12524e = z11;
            if (!z10 || (((i16 = (j0Var = this.d).f6188q) != -1 && i16 < cVar.f12558e) || ((i17 = j0Var.f6189r) != -1 && i17 < cVar.f12559f))) {
                z12 = false;
            } else {
                float f11 = j0Var.f6190s;
                if ((f11 == -1.0f || f11 >= cVar.f12560g) && ((i18 = j0Var.f6179h) == -1 || i18 >= cVar.f12561h)) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            this.f12526g = z12;
            this.f12527h = d.d(i12, false);
            j0 j0Var3 = this.d;
            this.f12528i = j0Var3.f6179h;
            int i24 = j0Var3.f6188q;
            this.f12529j = (i24 == -1 || (i15 = j0Var3.f6189r) == -1) ? -1 : i24 * i15;
            int i25 = j0Var3.f6176e;
            int i26 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
            int i27 = cVar.f12566m;
            this.f12531l = (i25 == 0 || i25 != i27) ? Integer.bitCount(i25 & i27) : com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
            int i28 = this.d.f6176e;
            this.f12532m = i28 == 0 || (i28 & 1) != 0;
            int i29 = 0;
            while (true) {
                ImmutableList<String> immutableList = cVar.f12565l;
                if (i29 < immutableList.size()) {
                    String str = this.d.f6183l;
                    if (str != null && str.equals(immutableList.get(i29))) {
                        i26 = i29;
                        break;
                    }
                    i29++;
                } else {
                    break;
                }
            }
            this.f12530k = i26;
            this.f12535p = (i12 & 128) == 128;
            this.f12536q = (i12 & 64) == 64;
            j0 j0Var4 = this.d;
            String str2 = j0Var4.f6183l;
            if (str2 == null) {
                i14 = 0;
            } else {
                i14 = 3;
                switch (str2) {
                    case "video/av01":
                        b10 = 0;
                        break;
                    case "video/hevc":
                        b10 = 1;
                        break;
                    case "video/avc":
                        b10 = 2;
                        break;
                    case "video/x-vnd.on2.vp9":
                        b10 = 3;
                        break;
                    default:
                        b10 = -1;
                        break;
                }
                if (b10 == 0) {
                    i14 = 4;
                } else if (b10 != 1) {
                    if (b10 == 2) {
                        i14 = 1;
                    } else if (b10 != 3) {
                        i14 = 0;
                    } else {
                        i14 = 2;
                    }
                }
            }
            this.f12537r = i14;
            if ((j0Var4.f6176e & 16384) == 0) {
                c cVar2 = this.f12525f;
                if (d.d(i12, cVar2.K) && ((z13 = this.f12524e) || cVar2.B)) {
                    i23 = (!d.d(i12, false) || !this.f12526g || !z13 || j0Var4.f6179h == -1 || cVar2.f12575w || cVar2.f12574v || (i22 & i12) == 0) ? 1 : 2;
                }
            }
            this.f12534o = i23;
        }

        public static int c(h hVar, h hVar2) {
            com.google.common.collect.h hVarB = com.google.common.collect.h.f8364a.c(hVar.f12527h, hVar2.f12527h).a(hVar.f12531l, hVar2.f12531l).c(hVar.f12532m, hVar2.f12532m).c(hVar.f12524e, hVar2.f12524e).c(hVar.f12526g, hVar2.f12526g).b(Integer.valueOf(hVar.f12530k), Integer.valueOf(hVar2.f12530k), Ordering.natural().reverse());
            boolean z10 = hVar2.f12535p;
            boolean z11 = hVar.f12535p;
            com.google.common.collect.h hVarC = hVarB.c(z11, z10);
            boolean z12 = hVar2.f12536q;
            boolean z13 = hVar.f12536q;
            com.google.common.collect.h hVarC2 = hVarC.c(z13, z12);
            if (z11 && z13) {
                hVarC2 = hVarC2.a(hVar.f12537r, hVar2.f12537r);
            }
            return hVarC2.e();
        }

        public static int d(h hVar, h hVar2) {
            Object objReverse = (hVar.f12524e && hVar.f12527h) ? d.d : d.d.reverse();
            com.google.common.collect.h.a aVar = com.google.common.collect.h.f8364a;
            int i10 = hVar.f12528i;
            return aVar.b(Integer.valueOf(i10), Integer.valueOf(hVar2.f12528i), hVar.f12525f.f12574v ? d.d.reverse() : d.f12486e).b(Integer.valueOf(hVar.f12529j), Integer.valueOf(hVar2.f12529j), objReverse).b(Integer.valueOf(i10), Integer.valueOf(hVar2.f12528i), objReverse).e();
        }

        @Override // ia.d.g
        public final int a() {
            return this.f12534o;
        }

        @Override // ia.d.g
        public final boolean b(g gVar) {
            h hVar = (h) gVar;
            if (this.f12533n || z.a(this.d.f6183l, hVar.d.f6183l)) {
                if (!this.f12525f.E) {
                    if (this.f12535p != hVar.f12535p || this.f12536q != hVar.f12536q) {
                    }
                }
                return true;
            }
            return false;
        }
    }

    public d(Context context) {
        ia.a.b bVar = new ia.a.b();
        int i10 = c.P;
        c cVar = new c(new C0133d(context));
        this.f12487b = bVar;
        this.f12488c = new AtomicReference<>(cVar);
    }

    public static int c(j0 j0Var, String str, boolean z10) {
        if (!TextUtils.isEmpty(str) && str.equals(j0Var.f6175c)) {
            return 4;
        }
        String strF = f(str);
        String strF2 = f(j0Var.f6175c);
        if (strF2 == null || strF == null) {
            return (z10 && strF2 == null) ? 1 : 0;
        }
        if (strF2.startsWith(strF) || strF.startsWith(strF2)) {
            return 3;
        }
        int i10 = z.f13456a;
        return strF2.split("-", 2)[0].equals(strF.split("-", 2)[0]) ? 2 : 0;
    }

    public static boolean d(int i10, boolean z10) {
        int i11 = i10 & 7;
        return i11 == 4 || (z10 && i11 == 3);
    }

    public static void e(SparseArray sparseArray, k.a aVar, int i10) {
        if (aVar == null) {
            return;
        }
        int iH = ka.n.h(aVar.f12552a.f16569c[0].f6183l);
        Pair pair = (Pair) sparseArray.get(iH);
        if (pair == null || ((k.a) pair.first).f12553b.isEmpty()) {
            sparseArray.put(iH, Pair.create(aVar, Integer.valueOf(i10)));
        }
    }

    public static String f(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "und")) {
            return null;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Pair g(int i10, ia.h.a aVar, int[][][] iArr, g.a aVar2, Comparator comparator) {
        f0 f0Var;
        RandomAccess randomAccessOf;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < aVar.f12542a; i11++) {
            if (i10 == aVar.f12543b[i11]) {
                f0 f0Var2 = aVar.f12544c[i11];
                for (int i12 = 0; i12 < f0Var2.f16571a; i12++) {
                    e0 e0VarA = f0Var2.a(i12);
                    ImmutableList immutableListA = aVar2.a(i11, e0VarA, iArr[i11][i12]);
                    boolean[] zArr = new boolean[e0VarA.f16567a];
                    int i13 = 0;
                    while (true) {
                        int i14 = e0VarA.f16567a;
                        if (i13 < i14) {
                            g gVar = (g) immutableListA.get(i13);
                            int iA = gVar.a();
                            if (zArr[i13] || iA == 0) {
                                f0Var = f0Var2;
                            } else {
                                if (iA == 1) {
                                    randomAccessOf = ImmutableList.of(gVar);
                                    f0Var = f0Var2;
                                } else {
                                    ArrayList arrayList2 = new ArrayList();
                                    arrayList2.add(gVar);
                                    int i15 = i13 + 1;
                                    while (i15 < i14) {
                                        g gVar2 = (g) immutableListA.get(i15);
                                        f0 f0Var3 = f0Var2;
                                        if (gVar2.a() == 2 && gVar.b(gVar2)) {
                                            arrayList2.add(gVar2);
                                            zArr[i15] = true;
                                        }
                                        i15++;
                                        f0Var2 = f0Var3;
                                    }
                                    f0Var = f0Var2;
                                    randomAccessOf = arrayList2;
                                }
                                arrayList.add(randomAccessOf);
                            }
                            i13++;
                            f0Var2 = f0Var;
                        }
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        List list = (List) Collections.max(arrayList, comparator);
        int[] iArr2 = new int[list.size()];
        for (int i16 = 0; i16 < list.size(); i16++) {
            iArr2[i16] = ((g) list.get(i16)).f12523c;
        }
        g gVar3 = (g) list.get(0);
        return Pair.create(new ia.f.a(0, gVar3.f12522b, iArr2), Integer.valueOf(gVar3.f12521a));
    }
}
