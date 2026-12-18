package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.o implements RecyclerView.z.b {
    public final boolean A;
    public int[] B;
    public final a C;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public f[] f3992i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public t f3993j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public t f3994k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3995l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3996m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final n f3997n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3998o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public BitSet f4000q;
    public final d t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f4003u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4004v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4005w;
    public e x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Rect f4006y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final b f4007z;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f3999p = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4001r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4002s = Integer.MIN_VALUE;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            StaggeredGridLayoutManager.this.l();
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4009a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4010b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f4011c;
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4012e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int[] f4013f;

        public b() {
            a();
        }

        public final void a() {
            this.f4009a = -1;
            this.f4010b = Integer.MIN_VALUE;
            this.f4011c = false;
            this.d = false;
            this.f4012e = false;
            int[] iArr = this.f4013f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }
    }

    public static class c extends RecyclerView.p {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public f f4015e;

        public c(int i10, int i11) {
            super(i10, i11);
        }

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int[] f4016a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public List<a> f4017b;

        @SuppressLint({"BanParcelableUsage"})
        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0027a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f4018a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f4019b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public int[] f4020c;
            public boolean d;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            public static class C0027a implements Parcelable.Creator<a> {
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
                this.f4018a = parcel.readInt();
                this.f4019b = parcel.readInt();
                this.d = parcel.readInt() == 1;
                int i10 = parcel.readInt();
                if (i10 > 0) {
                    int[] iArr = new int[i10];
                    this.f4020c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final String toString() {
                return "FullSpanItem{mPosition=" + this.f4018a + ", mGapDir=" + this.f4019b + ", mHasUnwantedGapAfter=" + this.d + ", mGapPerSpan=" + Arrays.toString(this.f4020c) + '}';
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f4018a);
                parcel.writeInt(this.f4019b);
                parcel.writeInt(this.d ? 1 : 0);
                int[] iArr = this.f4020c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f4020c);
                }
            }
        }

        public final void a(int i10) {
            int[] iArr = this.f4016a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f4016a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int length = iArr.length;
                while (length <= i10) {
                    length *= 2;
                }
                int[] iArr3 = new int[length];
                this.f4016a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f4016a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* JADX WARN: Code duplicated, block: B:31:0x005e  */
        public final int b(int i10) {
            int i11;
            int[] iArr = this.f4016a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            List<a> list = this.f4017b;
            if (list == null) {
                i11 = -1;
            } else {
                a aVar = null;
                if (list != null) {
                    for (int size = list.size() - 1; size >= 0; size--) {
                        a aVar2 = this.f4017b.get(size);
                        if (aVar2.f4018a == i10) {
                            aVar = aVar2;
                            break;
                        }
                    }
                }
                if (aVar != null) {
                    this.f4017b.remove(aVar);
                }
                int size2 = this.f4017b.size();
                int i12 = 0;
                while (true) {
                    if (i12 >= size2) {
                        i12 = -1;
                        break;
                    }
                    if (this.f4017b.get(i12).f4018a >= i10) {
                        break;
                    }
                    i12++;
                }
                if (i12 != -1) {
                    a aVar3 = this.f4017b.get(i12);
                    this.f4017b.remove(i12);
                    i11 = aVar3.f4018a;
                } else {
                    i11 = -1;
                }
            }
            if (i11 == -1) {
                int[] iArr2 = this.f4016a;
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.f4016a.length;
            }
            int i13 = i11 + 1;
            Arrays.fill(this.f4016a, i10, i13, -1);
            return i13;
        }

        public final void c(int i10, int i11) {
            int[] iArr = this.f4016a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            a(i12);
            int[] iArr2 = this.f4016a;
            System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
            Arrays.fill(this.f4016a, i10, i12, -1);
            List<a> list = this.f4017b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f4017b.get(size);
                int i13 = aVar.f4018a;
                if (i13 >= i10) {
                    aVar.f4018a = i13 + i11;
                }
            }
        }

        public final void d(int i10, int i11) {
            int[] iArr = this.f4016a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            a(i12);
            int[] iArr2 = this.f4016a;
            System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
            int[] iArr3 = this.f4016a;
            Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
            List<a> list = this.f4017b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = this.f4017b.get(size);
                int i13 = aVar.f4018a;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.f4017b.remove(size);
                    } else {
                        aVar.f4018a = i13 - i11;
                    }
                }
            }
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4021a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4022b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4023c;
        public int[] d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4024e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int[] f4025f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public List<d.a> f4026g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f4027h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f4028i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f4029j;

        public static class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public final e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final e[] newArray(int i10) {
                return new e[i10];
            }
        }

        public e() {
        }

        public e(Parcel parcel) {
            this.f4021a = parcel.readInt();
            this.f4022b = parcel.readInt();
            int i10 = parcel.readInt();
            this.f4023c = i10;
            if (i10 > 0) {
                int[] iArr = new int[i10];
                this.d = iArr;
                parcel.readIntArray(iArr);
            }
            int i11 = parcel.readInt();
            this.f4024e = i11;
            if (i11 > 0) {
                int[] iArr2 = new int[i11];
                this.f4025f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f4027h = parcel.readInt() == 1;
            this.f4028i = parcel.readInt() == 1;
            this.f4029j = parcel.readInt() == 1;
            this.f4026g = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f4023c = eVar.f4023c;
            this.f4021a = eVar.f4021a;
            this.f4022b = eVar.f4022b;
            this.d = eVar.d;
            this.f4024e = eVar.f4024e;
            this.f4025f = eVar.f4025f;
            this.f4027h = eVar.f4027h;
            this.f4028i = eVar.f4028i;
            this.f4029j = eVar.f4029j;
            this.f4026g = eVar.f4026g;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f4021a);
            parcel.writeInt(this.f4022b);
            parcel.writeInt(this.f4023c);
            if (this.f4023c > 0) {
                parcel.writeIntArray(this.d);
            }
            parcel.writeInt(this.f4024e);
            if (this.f4024e > 0) {
                parcel.writeIntArray(this.f4025f);
            }
            parcel.writeInt(this.f4027h ? 1 : 0);
            parcel.writeInt(this.f4028i ? 1 : 0);
            parcel.writeInt(this.f4029j ? 1 : 0);
            parcel.writeList(this.f4026g);
        }
    }

    public class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList<View> f4030a = new ArrayList<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4031b = Integer.MIN_VALUE;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4032c = Integer.MIN_VALUE;
        public int d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f4033e;

        public f(int i10) {
            this.f4033e = i10;
        }

        public static c h(View view) {
            return (c) view.getLayoutParams();
        }

        public final void a() {
            ArrayList<View> arrayList = this.f4030a;
            View view = arrayList.get(arrayList.size() - 1);
            c cVarH = h(view);
            this.f4032c = StaggeredGridLayoutManager.this.f3993j.b(view);
            cVarH.getClass();
        }

        public final void b() {
            this.f4030a.clear();
            this.f4031b = Integer.MIN_VALUE;
            this.f4032c = Integer.MIN_VALUE;
            this.d = 0;
        }

        public final int c() {
            boolean z10 = StaggeredGridLayoutManager.this.f3998o;
            ArrayList<View> arrayList = this.f4030a;
            return z10 ? e(arrayList.size() - 1, -1) : e(0, arrayList.size());
        }

        public final int d() {
            boolean z10 = StaggeredGridLayoutManager.this.f3998o;
            ArrayList<View> arrayList = this.f4030a;
            return z10 ? e(0, arrayList.size()) : e(arrayList.size() - 1, -1);
        }

        public final int e(int i10, int i11) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            int iK = staggeredGridLayoutManager.f3993j.k();
            int iG = staggeredGridLayoutManager.f3993j.g();
            int i12 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = this.f4030a.get(i10);
                int iE = staggeredGridLayoutManager.f3993j.e(view);
                int iB = staggeredGridLayoutManager.f3993j.b(view);
                boolean z10 = iE <= iG;
                boolean z11 = iB >= iK;
                if (z10 && z11 && (iE < iK || iB > iG)) {
                    return staggeredGridLayoutManager.getPosition(view);
                }
                i10 += i12;
            }
            return -1;
        }

        public final int f(int i10) {
            int i11 = this.f4032c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f4030a.size() == 0) {
                return i10;
            }
            a();
            return this.f4032c;
        }

        public final View g(int i10, int i11) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            ArrayList<View> arrayList = this.f4030a;
            View view = null;
            if (i11 != -1) {
                int size = arrayList.size() - 1;
                while (size >= 0) {
                    View view2 = arrayList.get(size);
                    if ((staggeredGridLayoutManager.f3998o && staggeredGridLayoutManager.getPosition(view2) >= i10) || ((!staggeredGridLayoutManager.f3998o && staggeredGridLayoutManager.getPosition(view2) <= i10) || !view2.hasFocusable())) {
                        break;
                    }
                    size--;
                    view = view2;
                }
            } else {
                int size2 = arrayList.size();
                int i12 = 0;
                while (i12 < size2) {
                    View view3 = arrayList.get(i12);
                    if ((staggeredGridLayoutManager.f3998o && staggeredGridLayoutManager.getPosition(view3) <= i10) || ((!staggeredGridLayoutManager.f3998o && staggeredGridLayoutManager.getPosition(view3) >= i10) || !view3.hasFocusable())) {
                        break;
                    }
                    i12++;
                    view = view3;
                }
            }
            return view;
        }

        public final int i(int i10) {
            int i11 = this.f4031b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            ArrayList<View> arrayList = this.f4030a;
            if (arrayList.size() == 0) {
                return i10;
            }
            View view = arrayList.get(0);
            c cVarH = h(view);
            this.f4031b = StaggeredGridLayoutManager.this.f3993j.e(view);
            cVarH.getClass();
            return this.f4031b;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f3991h = -1;
        this.f3998o = false;
        d dVar = new d();
        this.t = dVar;
        this.f4003u = 2;
        this.f4006y = new Rect();
        this.f4007z = new b();
        this.A = true;
        this.C = new a();
        RecyclerView.o.d properties = RecyclerView.o.getProperties(context, attributeSet, i10, i11);
        int i12 = properties.f3965a;
        if (i12 != 0 && i12 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        assertNotInLayoutOrScroll(null);
        if (i12 != this.f3995l) {
            this.f3995l = i12;
            t tVar = this.f3993j;
            this.f3993j = this.f3994k;
            this.f3994k = tVar;
            requestLayout();
        }
        int i13 = properties.f3966b;
        assertNotInLayoutOrScroll(null);
        if (i13 != this.f3991h) {
            int[] iArr = dVar.f4016a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            dVar.f4017b = null;
            requestLayout();
            this.f3991h = i13;
            this.f4000q = new BitSet(this.f3991h);
            this.f3992i = new f[this.f3991h];
            for (int i14 = 0; i14 < this.f3991h; i14++) {
                this.f3992i[i14] = new f(i14);
            }
            requestLayout();
        }
        boolean z10 = properties.f3967c;
        assertNotInLayoutOrScroll(null);
        e eVar = this.x;
        if (eVar != null && eVar.f4027h != z10) {
            eVar.f4027h = z10;
        }
        this.f3998o = z10;
        requestLayout();
        this.f3997n = new n();
        this.f3993j = t.a(this, this.f3995l);
        this.f3994k = t.a(this, 1 - this.f3995l);
    }

    public static int G(int i10, int i11, int i12) {
        if (i11 == 0 && i12 == 0) {
            return i10;
        }
        int mode = View.MeasureSpec.getMode(i10);
        return (mode == Integer.MIN_VALUE || mode == 1073741824) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0011, code lost:
    
        if (r6.f4140e == (-1)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A(androidx.recyclerview.widget.RecyclerView.v r5, androidx.recyclerview.widget.n r6) {
        /*
            r4 = this;
            boolean r0 = r6.f4137a
            if (r0 == 0) goto L7c
            boolean r0 = r6.f4144i
            if (r0 == 0) goto La
            goto L7c
        La:
            int r0 = r6.f4138b
            r1 = -1
            if (r0 != 0) goto L1f
            int r0 = r6.f4140e
            if (r0 != r1) goto L19
        L13:
            int r6 = r6.f4142g
        L15:
            r4.B(r6, r5)
            goto L7c
        L19:
            int r6 = r6.f4141f
        L1b:
            r4.C(r6, r5)
            goto L7c
        L1f:
            int r0 = r6.f4140e
            r2 = 0
            r3 = 1
            if (r0 != r1) goto L50
            int r0 = r6.f4141f
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r1 = r4.f3992i
            r1 = r1[r2]
            int r1 = r1.i(r0)
        L2f:
            int r2 = r4.f3991h
            if (r3 >= r2) goto L41
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r2 = r4.f3992i
            r2 = r2[r3]
            int r2 = r2.i(r0)
            if (r2 <= r1) goto L3e
            r1 = r2
        L3e:
            int r3 = r3 + 1
            goto L2f
        L41:
            int r0 = r0 - r1
            if (r0 >= 0) goto L45
            goto L13
        L45:
            int r1 = r6.f4142g
            int r6 = r6.f4138b
            int r6 = java.lang.Math.min(r0, r6)
            int r6 = r1 - r6
            goto L15
        L50:
            int r0 = r6.f4142g
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r1 = r4.f3992i
            r1 = r1[r2]
            int r1 = r1.f(r0)
        L5a:
            int r2 = r4.f3991h
            if (r3 >= r2) goto L6c
            androidx.recyclerview.widget.StaggeredGridLayoutManager$f[] r2 = r4.f3992i
            r2 = r2[r3]
            int r2 = r2.f(r0)
            if (r2 >= r1) goto L69
            r1 = r2
        L69:
            int r3 = r3 + 1
            goto L5a
        L6c:
            int r0 = r6.f4142g
            int r1 = r1 - r0
            if (r1 >= 0) goto L72
            goto L19
        L72:
            int r0 = r6.f4141f
            int r6 = r6.f4138b
            int r6 = java.lang.Math.min(r1, r6)
            int r6 = r6 + r0
            goto L1b
        L7c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.A(androidx.recyclerview.widget.RecyclerView$v, androidx.recyclerview.widget.n):void");
    }

    public final void B(int i10, RecyclerView.v vVar) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (this.f3993j.e(childAt) < i10 || this.f3993j.o(childAt) < i10) {
                return;
            }
            c cVar = (c) childAt.getLayoutParams();
            cVar.getClass();
            if (cVar.f4015e.f4030a.size() == 1) {
                return;
            }
            f fVar = cVar.f4015e;
            ArrayList<View> arrayList = fVar.f4030a;
            int size = arrayList.size();
            View viewRemove = arrayList.remove(size - 1);
            c cVarH = f.h(viewRemove);
            cVarH.f4015e = null;
            if (cVarH.t() || cVarH.s()) {
                fVar.d -= StaggeredGridLayoutManager.this.f3993j.c(viewRemove);
            }
            if (size == 1) {
                fVar.f4031b = Integer.MIN_VALUE;
            }
            fVar.f4032c = Integer.MIN_VALUE;
            removeAndRecycleView(childAt, vVar);
        }
    }

    public final void C(int i10, RecyclerView.v vVar) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f3993j.b(childAt) > i10 || this.f3993j.n(childAt) > i10) {
                return;
            }
            c cVar = (c) childAt.getLayoutParams();
            cVar.getClass();
            if (cVar.f4015e.f4030a.size() == 1) {
                return;
            }
            f fVar = cVar.f4015e;
            ArrayList<View> arrayList = fVar.f4030a;
            View viewRemove = arrayList.remove(0);
            c cVarH = f.h(viewRemove);
            cVarH.f4015e = null;
            if (arrayList.size() == 0) {
                fVar.f4032c = Integer.MIN_VALUE;
            }
            if (cVarH.t() || cVarH.s()) {
                fVar.d -= StaggeredGridLayoutManager.this.f3993j.c(viewRemove);
            }
            fVar.f4031b = Integer.MIN_VALUE;
            removeAndRecycleView(childAt, vVar);
        }
    }

    public final void D(int i10) {
        n nVar = this.f3997n;
        nVar.f4140e = i10;
        nVar.d = this.f3999p != (i10 == -1) ? -1 : 1;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    public final void E(int i10, RecyclerView.a0 a0Var) {
        int iL;
        int iL2;
        int i11;
        n nVar = this.f3997n;
        boolean z10 = false;
        nVar.f4138b = 0;
        nVar.f4139c = i10;
        if (isSmoothScrolling() && (i11 = a0Var.f3932a) != -1) {
            if (this.f3999p == (i11 < i10)) {
                iL = this.f3993j.l();
            } else {
                iL2 = this.f3993j.l();
                iL = 0;
            }
            if (getClipToPadding()) {
                nVar.f4141f = this.f3993j.k() - iL2;
                nVar.f4142g = this.f3993j.g() + iL;
            } else {
                nVar.f4142g = this.f3993j.f() + iL;
                nVar.f4141f = -iL2;
            }
            nVar.f4143h = false;
            nVar.f4137a = true;
            if (this.f3993j.i() == 0 && this.f3993j.f() == 0) {
                z10 = true;
            }
            nVar.f4144i = z10;
        }
        iL = 0;
        iL2 = 0;
        if (getClipToPadding()) {
            nVar.f4141f = this.f3993j.k() - iL2;
            nVar.f4142g = this.f3993j.g() + iL;
        } else {
            nVar.f4142g = this.f3993j.f() + iL;
            nVar.f4141f = -iL2;
        }
        nVar.f4143h = false;
        nVar.f4137a = true;
        if (this.f3993j.i() == 0) {
            z10 = true;
        }
        nVar.f4144i = z10;
    }

    public final void F(f fVar, int i10, int i11) {
        int i12 = fVar.d;
        if (i10 == -1) {
            int i13 = fVar.f4031b;
            if (i13 == Integer.MIN_VALUE) {
                View view = fVar.f4030a.get(0);
                c cVarH = f.h(view);
                fVar.f4031b = StaggeredGridLayoutManager.this.f3993j.e(view);
                cVarH.getClass();
                i13 = fVar.f4031b;
            }
            if (i13 + i12 > i11) {
                return;
            }
        } else {
            int i14 = fVar.f4032c;
            if (i14 == Integer.MIN_VALUE) {
                fVar.a();
                i14 = fVar.f4032c;
            }
            if (i14 - i12 < i11) {
                return;
            }
        }
        this.f4000q.set(fVar.f4033e, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void assertNotInLayoutOrScroll(String str) {
        if (this.x == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final boolean canScrollHorizontally() {
        return this.f3995l == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final boolean canScrollVertically() {
        return this.f3995l == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final boolean checkLayoutParams(RecyclerView.p pVar) {
        return pVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void collectAdjacentPrefetchPositions(int i10, int i11, RecyclerView.a0 a0Var, RecyclerView.o.c cVar) {
        n nVar;
        int iF;
        int i12;
        if (this.f3995l != 0) {
            i10 = i11;
        }
        if (getChildCount() == 0 || i10 == 0) {
            return;
        }
        z(i10, a0Var);
        int[] iArr = this.B;
        if (iArr == null || iArr.length < this.f3991h) {
            this.B = new int[this.f3991h];
        }
        int i13 = 0;
        int i14 = 0;
        while (true) {
            int i15 = this.f3991h;
            nVar = this.f3997n;
            if (i13 >= i15) {
                break;
            }
            if (nVar.d == -1) {
                iF = nVar.f4141f;
                i12 = this.f3992i[i13].i(iF);
            } else {
                iF = this.f3992i[i13].f(nVar.f4142g);
                i12 = nVar.f4142g;
            }
            int i16 = iF - i12;
            if (i16 >= 0) {
                this.B[i14] = i16;
                i14++;
            }
            i13++;
        }
        Arrays.sort(this.B, 0, i14);
        for (int i17 = 0; i17 < i14; i17++) {
            int i18 = nVar.f4139c;
            if (!(i18 >= 0 && i18 < a0Var.b())) {
                return;
            }
            ((m.b) cVar).a(nVar.f4139c, this.B[i17]);
            nVar.f4139c += nVar.d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int computeHorizontalScrollExtent(RecyclerView.a0 a0Var) {
        return computeScrollExtent(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int computeHorizontalScrollOffset(RecyclerView.a0 a0Var) {
        return computeScrollOffset(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int computeHorizontalScrollRange(RecyclerView.a0 a0Var) {
        return computeScrollRange(a0Var);
    }

    public final int computeScrollExtent(RecyclerView.a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        t tVar = this.f3993j;
        boolean z10 = this.A;
        return w.a(a0Var, tVar, o(!z10), n(!z10), this, this.A);
    }

    public final int computeScrollOffset(RecyclerView.a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        t tVar = this.f3993j;
        boolean z10 = this.A;
        return w.b(a0Var, tVar, o(!z10), n(!z10), this, this.A, this.f3999p);
    }

    public final int computeScrollRange(RecyclerView.a0 a0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        t tVar = this.f3993j;
        boolean z10 = this.A;
        return w.c(a0Var, tVar, o(!z10), n(!z10), this, this.A);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public final PointF computeScrollVectorForPosition(int i10) {
        int iK = k(i10);
        PointF pointF = new PointF();
        if (iK == 0) {
            return null;
        }
        if (this.f3995l == 0) {
            pointF.x = iK;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = iK;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int computeVerticalScrollExtent(RecyclerView.a0 a0Var) {
        return computeScrollExtent(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int computeVerticalScrollOffset(RecyclerView.a0 a0Var) {
        return computeScrollOffset(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int computeVerticalScrollRange(RecyclerView.a0 a0Var) {
        return computeScrollRange(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final RecyclerView.p generateDefaultLayoutParams() {
        return this.f3995l == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final RecyclerView.p generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final RecyclerView.p generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int getColumnCountForAccessibility(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return this.f3995l == 1 ? this.f3991h : super.getColumnCountForAccessibility(vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int getRowCountForAccessibility(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return this.f3995l == 0 ? this.f3991h : super.getRowCountForAccessibility(vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final boolean isAutoMeasureEnabled() {
        return this.f4003u != 0;
    }

    public final boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public final int k(int i10) {
        if (getChildCount() == 0) {
            return this.f3999p ? 1 : -1;
        }
        return (i10 < r()) != this.f3999p ? -1 : 1;
    }

    public final boolean l() {
        int iR;
        if (getChildCount() != 0 && this.f4003u != 0 && isAttachedToWindow()) {
            if (this.f3999p) {
                iR = s();
                r();
            } else {
                iR = r();
                s();
            }
            if (iR == 0 && w() != null) {
                d dVar = this.t;
                int[] iArr = dVar.f4016a;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                dVar.f4017b = null;
                requestSimpleAnimationsInNextLayout();
                requestLayout();
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v38 */
    public final int m(RecyclerView.v vVar, n nVar, RecyclerView.a0 a0Var) {
        f fVar;
        ?? r3;
        int childMeasureSpec;
        int childMeasureSpec2;
        int i10;
        int iC;
        int iK;
        int iC2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        RecyclerView.v vVar2 = vVar;
        int i16 = 1;
        this.f4000q.set(0, this.f3991h, true);
        n nVar2 = this.f3997n;
        int i17 = nVar2.f4144i ? nVar.f4140e == 1 ? com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER : Integer.MIN_VALUE : nVar.f4140e == 1 ? nVar.f4142g + nVar.f4138b : nVar.f4141f - nVar.f4138b;
        int i18 = nVar.f4140e;
        for (int i19 = 0; i19 < this.f3991h; i19++) {
            if (!this.f3992i[i19].f4030a.isEmpty()) {
                F(this.f3992i[i19], i18, i17);
            }
        }
        int iG = this.f3999p ? this.f3993j.g() : this.f3993j.k();
        boolean z10 = false;
        while (true) {
            int i20 = nVar.f4139c;
            int i21 = -1;
            if (!(i20 >= 0 && i20 < a0Var.b()) || (!nVar2.f4144i && this.f4000q.isEmpty())) {
                break;
            }
            View view = vVar2.j(Long.MAX_VALUE, nVar.f4139c).itemView;
            nVar.f4139c += nVar.d;
            c cVar = (c) view.getLayoutParams();
            int iL = cVar.l();
            d dVar = this.t;
            int[] iArr = dVar.f4016a;
            int i22 = (iArr == null || iL >= iArr.length) ? -1 : iArr[iL];
            if (i22 == -1) {
                if (y(nVar.f4140e)) {
                    i15 = this.f3991h - i16;
                    i14 = -1;
                } else {
                    i21 = this.f3991h;
                    i14 = 1;
                    i15 = 0;
                }
                f fVar2 = null;
                if (nVar.f4140e == i16) {
                    int iK2 = this.f3993j.k();
                    int i23 = com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER;
                    while (i15 != i21) {
                        f fVar3 = this.f3992i[i15];
                        int iF = fVar3.f(iK2);
                        if (iF < i23) {
                            i23 = iF;
                            fVar2 = fVar3;
                        }
                        i15 += i14;
                    }
                } else {
                    int iG2 = this.f3993j.g();
                    int i24 = Integer.MIN_VALUE;
                    while (i15 != i21) {
                        f fVar4 = this.f3992i[i15];
                        int i25 = fVar4.i(iG2);
                        if (i25 > i24) {
                            fVar2 = fVar4;
                            i24 = i25;
                        }
                        i15 += i14;
                    }
                }
                fVar = fVar2;
                dVar.a(iL);
                dVar.f4016a[iL] = fVar.f4033e;
            } else {
                fVar = this.f3992i[i22];
            }
            f fVar5 = fVar;
            cVar.f4015e = fVar5;
            if (nVar.f4140e == 1) {
                addView(view);
                r3 = 0;
            } else {
                r3 = 0;
                addView(view, 0);
            }
            if (this.f3995l == 1) {
                childMeasureSpec = RecyclerView.o.getChildMeasureSpec(this.f3996m, getWidthMode(), r3, ((ViewGroup.MarginLayoutParams) cVar).width, r3);
                childMeasureSpec2 = RecyclerView.o.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingBottom() + getPaddingTop(), ((ViewGroup.MarginLayoutParams) cVar).height, true);
            } else {
                childMeasureSpec = RecyclerView.o.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingRight() + getPaddingLeft(), ((ViewGroup.MarginLayoutParams) cVar).width, true);
                childMeasureSpec2 = RecyclerView.o.getChildMeasureSpec(this.f3996m, getHeightMode(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false);
            }
            Rect rect = this.f4006y;
            calculateItemDecorationsForChild(view, rect);
            c cVar2 = (c) view.getLayoutParams();
            int iG3 = G(childMeasureSpec, ((ViewGroup.MarginLayoutParams) cVar2).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) cVar2).rightMargin + rect.right);
            int iG4 = G(childMeasureSpec2, ((ViewGroup.MarginLayoutParams) cVar2).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) cVar2).bottomMargin + rect.bottom);
            if (shouldMeasureChild(view, iG3, iG4, cVar2)) {
                view.measure(iG3, iG4);
            }
            if (nVar.f4140e == 1) {
                iC = fVar5.f(iG);
                i10 = this.f3993j.c(view) + iC;
            } else {
                i10 = fVar5.i(iG);
                iC = i10 - this.f3993j.c(view);
            }
            int i26 = nVar.f4140e;
            f fVar6 = cVar.f4015e;
            fVar6.getClass();
            if (i26 == 1) {
                c cVar3 = (c) view.getLayoutParams();
                cVar3.f4015e = fVar6;
                ArrayList<View> arrayList = fVar6.f4030a;
                arrayList.add(view);
                fVar6.f4032c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    fVar6.f4031b = Integer.MIN_VALUE;
                }
                if (cVar3.t() || cVar3.s()) {
                    fVar6.d = StaggeredGridLayoutManager.this.f3993j.c(view) + fVar6.d;
                }
            } else {
                c cVar4 = (c) view.getLayoutParams();
                cVar4.f4015e = fVar6;
                ArrayList<View> arrayList2 = fVar6.f4030a;
                arrayList2.add(0, view);
                fVar6.f4031b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    fVar6.f4032c = Integer.MIN_VALUE;
                }
                if (cVar4.t() || cVar4.s()) {
                    fVar6.d = StaggeredGridLayoutManager.this.f3993j.c(view) + fVar6.d;
                }
            }
            if (isLayoutRTL() && this.f3995l == 1) {
                iC2 = this.f3994k.g() - (((this.f3991h - 1) - fVar5.f4033e) * this.f3996m);
                iK = iC2 - this.f3994k.c(view);
            } else {
                iK = this.f3994k.k() + (fVar5.f4033e * this.f3996m);
                iC2 = this.f3994k.c(view) + iK;
            }
            i16 = 1;
            if (this.f3995l == 1) {
                i12 = iC2;
                i11 = i10;
                i13 = iK;
                iK = iC;
            } else {
                i11 = iC2;
                i12 = i10;
                i13 = iC;
            }
            layoutDecoratedWithMargins(view, i13, iK, i12, i11);
            F(fVar5, nVar2.f4140e, i17);
            A(vVar, nVar2);
            if (nVar2.f4143h && view.hasFocusable()) {
                this.f4000q.set(fVar5.f4033e, false);
            }
            vVar2 = vVar;
            z10 = true;
        }
        RecyclerView.v vVar3 = vVar2;
        if (!z10) {
            A(vVar3, nVar2);
        }
        int iK3 = nVar2.f4140e == -1 ? this.f3993j.k() - u(this.f3993j.k()) : t(this.f3993j.g()) - this.f3993j.g();
        if (iK3 > 0) {
            return Math.min(nVar.f4138b, iK3);
        }
        return 0;
    }

    public final View n(boolean z10) {
        int iK = this.f3993j.k();
        int iG = this.f3993j.g();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int iE = this.f3993j.e(childAt);
            int iB = this.f3993j.b(childAt);
            if (iB > iK && iE < iG) {
                if (iB <= iG || !z10) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final View o(boolean z10) {
        int iK = this.f3993j.k();
        int iG = this.f3993j.g();
        int childCount = getChildCount();
        View view = null;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int iE = this.f3993j.e(childAt);
            if (this.f3993j.b(childAt) > iK && iE < iG) {
                if (iE >= iK || !z10) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void offsetChildrenHorizontal(int i10) {
        super.offsetChildrenHorizontal(i10);
        for (int i11 = 0; i11 < this.f3991h; i11++) {
            f fVar = this.f3992i[i11];
            int i12 = fVar.f4031b;
            if (i12 != Integer.MIN_VALUE) {
                fVar.f4031b = i12 + i10;
            }
            int i13 = fVar.f4032c;
            if (i13 != Integer.MIN_VALUE) {
                fVar.f4032c = i13 + i10;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void offsetChildrenVertical(int i10) {
        super.offsetChildrenVertical(i10);
        for (int i11 = 0; i11 < this.f3991h; i11++) {
            f fVar = this.f3992i[i11];
            int i12 = fVar.f4031b;
            if (i12 != Integer.MIN_VALUE) {
                fVar.f4031b = i12 + i10;
            }
            int i13 = fVar.f4032c;
            if (i13 != Integer.MIN_VALUE) {
                fVar.f4032c = i13 + i10;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.onDetachedFromWindow(recyclerView, vVar);
        removeCallbacks(this.C);
        for (int i10 = 0; i10 < this.f3991h; i10++) {
            this.f3992i[i10].b();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0030  */
    /* JADX WARN: Code duplicated, block: B:30:0x003e  */
    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final View onFocusSearchFailed(View view, int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        View viewFindContainingItemView;
        int i11;
        if (getChildCount() == 0 || (viewFindContainingItemView = findContainingItemView(view)) == null) {
            return null;
        }
        resolveShouldLayoutReverse();
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 17) {
                    if (i10 != 33) {
                        if (i10 == 66 ? this.f3995l == 0 : !(i10 != 130 || this.f3995l != 1)) {
                            i11 = 1;
                        }
                    } else if (this.f3995l == 1) {
                        i11 = -1;
                    }
                    i11 = Integer.MIN_VALUE;
                } else if (this.f3995l == 0) {
                    i11 = -1;
                } else {
                    i11 = Integer.MIN_VALUE;
                }
            } else if (this.f3995l != 1 && isLayoutRTL()) {
                i11 = -1;
            } else {
                i11 = 1;
            }
        } else if (this.f3995l != 1 && isLayoutRTL()) {
            i11 = 1;
        } else {
            i11 = -1;
        }
        if (i11 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewFindContainingItemView.getLayoutParams();
        cVar.getClass();
        f fVar = cVar.f4015e;
        int iS = i11 == 1 ? s() : r();
        E(iS, a0Var);
        D(i11);
        n nVar = this.f3997n;
        nVar.f4139c = nVar.d + iS;
        nVar.f4138b = (int) (this.f3993j.l() * 0.33333334f);
        nVar.f4143h = true;
        nVar.f4137a = false;
        m(vVar, nVar, a0Var);
        this.f4004v = this.f3999p;
        View viewG = fVar.g(iS, i11);
        if (viewG != null && viewG != viewFindContainingItemView) {
            return viewG;
        }
        if (y(i11)) {
            for (int i12 = this.f3991h - 1; i12 >= 0; i12--) {
                View viewG2 = this.f3992i[i12].g(iS, i11);
                if (viewG2 != null && viewG2 != viewFindContainingItemView) {
                    return viewG2;
                }
            }
        } else {
            for (int i13 = 0; i13 < this.f3991h; i13++) {
                View viewG3 = this.f3992i[i13].g(iS, i11);
                if (viewG3 != null && viewG3 != viewFindContainingItemView) {
                    return viewG3;
                }
            }
        }
        boolean z10 = (this.f3998o ^ true) == (i11 == -1);
        View viewFindViewByPosition = findViewByPosition(z10 ? fVar.c() : fVar.d());
        if (viewFindViewByPosition != null && viewFindViewByPosition != viewFindContainingItemView) {
            return viewFindViewByPosition;
        }
        if (y(i11)) {
            for (int i14 = this.f3991h - 1; i14 >= 0; i14--) {
                if (i14 != fVar.f4033e) {
                    f[] fVarArr = this.f3992i;
                    View viewFindViewByPosition2 = findViewByPosition(z10 ? fVarArr[i14].c() : fVarArr[i14].d());
                    if (viewFindViewByPosition2 != null && viewFindViewByPosition2 != viewFindContainingItemView) {
                        return viewFindViewByPosition2;
                    }
                }
            }
        } else {
            for (int i15 = 0; i15 < this.f3991h; i15++) {
                f[] fVarArr2 = this.f3992i;
                View viewFindViewByPosition3 = findViewByPosition(z10 ? fVarArr2[i15].c() : fVarArr2[i15].d());
                if (viewFindViewByPosition3 != null && viewFindViewByPosition3 != viewFindContainingItemView) {
                    return viewFindViewByPosition3;
                }
            }
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View viewO = o(false);
            View viewN = n(false);
            if (viewO == null || viewN == null) {
                return;
            }
            int position = getPosition(viewO);
            int position2 = getPosition(viewN);
            if (position < position2) {
                accessibilityEvent.setFromIndex(position);
                accessibilityEvent.setToIndex(position2);
            } else {
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onInitializeAccessibilityNodeInfoForItem(RecyclerView.v vVar, RecyclerView.a0 a0Var, View view, o4.b bVar) {
        int i10;
        int i11;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof c)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, bVar);
            return;
        }
        c cVar = (c) layoutParams;
        int i12 = 1;
        int i13 = -1;
        if (this.f3995l == 0) {
            f fVar = cVar.f4015e;
            i11 = fVar == null ? -1 : fVar.f4033e;
            i10 = -1;
        } else {
            f fVar2 = cVar.f4015e;
            i10 = fVar2 == null ? -1 : fVar2.f4033e;
            i11 = -1;
            i12 = -1;
            i13 = 1;
        }
        bVar.h(o4.b.c.a(i11, i12, i10, i13, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onItemsAdded(RecyclerView recyclerView, int i10, int i11) {
        v(i10, i11, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onItemsChanged(RecyclerView recyclerView) {
        d dVar = this.t;
        int[] iArr = dVar.f4016a;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        dVar.f4017b = null;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onItemsMoved(RecyclerView recyclerView, int i10, int i11, int i12) {
        v(i10, i11, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onItemsRemoved(RecyclerView recyclerView, int i10, int i11) {
        v(i10, i11, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onItemsUpdated(RecyclerView recyclerView, int i10, int i11, Object obj) {
        v(i10, i11, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onLayoutChildren(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        x(vVar, a0Var, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onLayoutCompleted(RecyclerView.a0 a0Var) {
        super.onLayoutCompleted(a0Var);
        this.f4001r = -1;
        this.f4002s = Integer.MIN_VALUE;
        this.x = null;
        this.f4007z.a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof e) {
            this.x = (e) parcelable;
            requestLayout();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final Parcelable onSaveInstanceState() {
        int i10;
        int iK;
        int[] iArr;
        e eVar = this.x;
        if (eVar != null) {
            return new e(eVar);
        }
        e eVar2 = new e();
        eVar2.f4027h = this.f3998o;
        eVar2.f4028i = this.f4004v;
        eVar2.f4029j = this.f4005w;
        d dVar = this.t;
        if (dVar == null || (iArr = dVar.f4016a) == null) {
            eVar2.f4024e = 0;
        } else {
            eVar2.f4025f = iArr;
            eVar2.f4024e = iArr.length;
            eVar2.f4026g = dVar.f4017b;
        }
        if (getChildCount() > 0) {
            eVar2.f4021a = this.f4004v ? s() : r();
            View viewN = this.f3999p ? n(true) : o(true);
            eVar2.f4022b = viewN != null ? getPosition(viewN) : -1;
            int i11 = this.f3991h;
            eVar2.f4023c = i11;
            eVar2.d = new int[i11];
            for (int i12 = 0; i12 < this.f3991h; i12++) {
                if (this.f4004v) {
                    i10 = this.f3992i[i12].f(Integer.MIN_VALUE);
                    if (i10 != Integer.MIN_VALUE) {
                        iK = this.f3993j.g();
                        i10 -= iK;
                    }
                } else {
                    i10 = this.f3992i[i12].i(Integer.MIN_VALUE);
                    if (i10 != Integer.MIN_VALUE) {
                        iK = this.f3993j.k();
                        i10 -= iK;
                    }
                }
                eVar2.d[i12] = i10;
            }
        } else {
            eVar2.f4021a = -1;
            eVar2.f4022b = -1;
            eVar2.f4023c = 0;
        }
        return eVar2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void onScrollStateChanged(int i10) {
        if (i10 == 0) {
            l();
        }
    }

    public final void p(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        int iG;
        int iT = t(Integer.MIN_VALUE);
        if (iT != Integer.MIN_VALUE && (iG = this.f3993j.g() - iT) > 0) {
            int i10 = iG - (-scrollBy(-iG, vVar, a0Var));
            if (!z10 || i10 <= 0) {
                return;
            }
            this.f3993j.p(i10);
        }
    }

    public final void q(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        int iK;
        int iU = u(com.google.android.gms.common.api.a.d.API_PRIORITY_OTHER);
        if (iU != Integer.MAX_VALUE && (iK = iU - this.f3993j.k()) > 0) {
            int iScrollBy = iK - scrollBy(iK, vVar, a0Var);
            if (!z10 || iScrollBy <= 0) {
                return;
            }
            this.f3993j.p(-iScrollBy);
        }
    }

    public final int r() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    public final void resolveShouldLayoutReverse() {
        this.f3999p = (this.f3995l == 1 || !isLayoutRTL()) ? this.f3998o : !this.f3998o;
    }

    public final int s() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    public final int scrollBy(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (getChildCount() == 0 || i10 == 0) {
            return 0;
        }
        z(i10, a0Var);
        n nVar = this.f3997n;
        int iM = m(vVar, nVar, a0Var);
        if (nVar.f4138b >= iM) {
            i10 = i10 < 0 ? -iM : iM;
        }
        this.f3993j.p(-i10);
        this.f4004v = this.f3999p;
        nVar.f4138b = 0;
        A(vVar, nVar);
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int scrollHorizontallyBy(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return scrollBy(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void scrollToPosition(int i10) {
        e eVar = this.x;
        if (eVar != null && eVar.f4021a != i10) {
            eVar.d = null;
            eVar.f4023c = 0;
            eVar.f4021a = -1;
            eVar.f4022b = -1;
        }
        this.f4001r = i10;
        this.f4002s = Integer.MIN_VALUE;
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final int scrollVerticallyBy(int i10, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        return scrollBy(i10, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void setMeasuredDimension(Rect rect, int i10, int i11) {
        int iChooseSize;
        int iChooseSize2;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.f3995l == 1) {
            iChooseSize2 = RecyclerView.o.chooseSize(i11, rect.height() + paddingBottom, getMinimumHeight());
            iChooseSize = RecyclerView.o.chooseSize(i10, (this.f3996m * this.f3991h) + paddingRight, getMinimumWidth());
        } else {
            iChooseSize = RecyclerView.o.chooseSize(i10, rect.width() + paddingRight, getMinimumWidth());
            iChooseSize2 = RecyclerView.o.chooseSize(i11, (this.f3996m * this.f3991h) + paddingBottom, getMinimumHeight());
        }
        setMeasuredDimension(iChooseSize, iChooseSize2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i10) {
        o oVar = new o(recyclerView.getContext());
        oVar.setTargetPosition(i10);
        startSmoothScroll(oVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final boolean supportsPredictiveItemAnimations() {
        return this.x == null;
    }

    public final int t(int i10) {
        int iF = this.f3992i[0].f(i10);
        for (int i11 = 1; i11 < this.f3991h; i11++) {
            int iF2 = this.f3992i[i11].f(i10);
            if (iF2 > iF) {
                iF = iF2;
            }
        }
        return iF;
    }

    public final int u(int i10) {
        int i11 = this.f3992i[0].i(i10);
        for (int i12 = 1; i12 < this.f3991h; i12++) {
            int i13 = this.f3992i[i12].i(i10);
            if (i13 < i11) {
                i11 = i13;
            }
        }
        return i11;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0025  */
    /* JADX WARN: Code duplicated, block: B:17:0x0028 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0032  */
    /* JADX WARN: Code duplicated, block: B:21:0x0036  */
    /* JADX WARN: Code duplicated, block: B:23:0x003b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x003c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0040  */
    /* JADX WARN: Code duplicated, block: B:27:0x0045  */
    /* JADX WARN: Code duplicated, block: B:29:0x004b  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    public final void v(int i10, int i11, int i12) {
        int i13;
        int i14;
        d dVar;
        int iS;
        int iS2 = this.f3999p ? s() : r();
        if (i12 == 8) {
            if (i10 < i11) {
                i13 = i11 + 1;
            } else {
                i13 = i10 + 1;
                i14 = i11;
            }
            dVar = this.t;
            dVar.b(i14);
            if (i12 != 1) {
                dVar.c(i10, i11);
            } else if (i12 != 2) {
                dVar.d(i10, i11);
            } else if (i12 == 8) {
                dVar.d(i10, 1);
                dVar.c(i11, 1);
            }
            if (i13 <= iS2) {
                return;
            }
            if (this.f3999p) {
                iS = r();
            } else {
                iS = s();
            }
            if (i14 <= iS) {
                requestLayout();
            }
        }
        i13 = i10 + i11;
        i14 = i10;
        dVar = this.t;
        dVar.b(i14);
        if (i12 != 1) {
            dVar.c(i10, i11);
        } else if (i12 != 2) {
            dVar.d(i10, i11);
        } else if (i12 == 8) {
            dVar.d(i10, 1);
            dVar.c(i11, 1);
        }
        if (i13 <= iS2) {
            return;
        }
        if (this.f3999p) {
            iS = r();
        } else {
            iS = s();
        }
        if (i14 <= iS) {
            requestLayout();
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00df  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e1  */
    public final View w() {
        int i10;
        boolean z10;
        View view;
        boolean z11;
        int childCount = getChildCount() - 1;
        BitSet bitSet = new BitSet(this.f3991h);
        bitSet.set(0, this.f3991h, true);
        byte b10 = (this.f3995l == 1 && isLayoutRTL()) ? (byte) 1 : (byte) -1;
        if (this.f3999p) {
            i10 = -1;
        } else {
            i10 = childCount + 1;
            childCount = 0;
        }
        int i11 = childCount < i10 ? 1 : -1;
        while (childCount != i10) {
            View childAt = getChildAt(childCount);
            c cVar = (c) childAt.getLayoutParams();
            if (bitSet.get(cVar.f4015e.f4033e)) {
                f fVar = cVar.f4015e;
                if (this.f3999p) {
                    int i12 = fVar.f4032c;
                    if (i12 == Integer.MIN_VALUE) {
                        fVar.a();
                        i12 = fVar.f4032c;
                    }
                    if (i12 < this.f3993j.g()) {
                        ArrayList<View> arrayList = fVar.f4030a;
                        view = arrayList.get(arrayList.size() - 1);
                        fVar.getClass();
                        f.h(view).getClass();
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                } else {
                    int i13 = fVar.f4031b;
                    if (i13 == Integer.MIN_VALUE) {
                        View view2 = fVar.f4030a.get(0);
                        c cVarH = f.h(view2);
                        fVar.f4031b = StaggeredGridLayoutManager.this.f3993j.e(view2);
                        cVarH.getClass();
                        i13 = fVar.f4031b;
                    }
                    if (i13 > this.f3993j.k()) {
                        view = fVar.f4030a.get(0);
                        fVar.getClass();
                        f.h(view).getClass();
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                }
                if (z11) {
                    return childAt;
                }
                bitSet.clear(cVar.f4015e.f4033e);
            }
            childCount += i11;
            if (childCount != i10) {
                View childAt2 = getChildAt(childCount);
                if (this.f3999p) {
                    int iB = this.f3993j.b(childAt);
                    int iB2 = this.f3993j.b(childAt2);
                    if (iB < iB2) {
                        return childAt;
                    }
                    if (iB == iB2) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                } else {
                    int iE = this.f3993j.e(childAt);
                    int iE2 = this.f3993j.e(childAt2);
                    if (iE > iE2) {
                        return childAt;
                    }
                    if (iE == iE2) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                if (z10) {
                    if ((cVar.f4015e.f4033e - ((c) childAt2.getLayoutParams()).f4015e.f4033e < 0) != (b10 < 0)) {
                        return childAt;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:255:0x03f5  */
    public final void x(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z10) {
        boolean z11;
        e eVar;
        boolean z12;
        int position;
        int i10;
        int iG;
        int iG2;
        int iK;
        int iE;
        boolean z13;
        e eVar2 = this.x;
        b bVar = this.f4007z;
        if (!(eVar2 == null && this.f4001r == -1) && a0Var.b() == 0) {
            removeAndRecycleAllViews(vVar);
            bVar.a();
            return;
        }
        boolean z14 = (bVar.f4012e && this.f4001r == -1 && this.x == null) ? false : true;
        StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
        d dVar = this.t;
        if (z14) {
            bVar.a();
            e eVar3 = this.x;
            if (eVar3 != null) {
                int i11 = eVar3.f4023c;
                if (i11 > 0) {
                    if (i11 == this.f3991h) {
                        for (int i12 = 0; i12 < this.f3991h; i12++) {
                            this.f3992i[i12].b();
                            e eVar4 = this.x;
                            int iG3 = eVar4.d[i12];
                            if (iG3 != Integer.MIN_VALUE) {
                                iG3 += eVar4.f4028i ? this.f3993j.g() : this.f3993j.k();
                            }
                            f fVar = this.f3992i[i12];
                            fVar.f4031b = iG3;
                            fVar.f4032c = iG3;
                        }
                    } else {
                        eVar3.d = null;
                        eVar3.f4023c = 0;
                        eVar3.f4024e = 0;
                        eVar3.f4025f = null;
                        eVar3.f4026g = null;
                        eVar3.f4021a = eVar3.f4022b;
                    }
                }
                e eVar5 = this.x;
                this.f4005w = eVar5.f4029j;
                boolean z15 = eVar5.f4027h;
                assertNotInLayoutOrScroll(null);
                e eVar6 = this.x;
                if (eVar6 != null && eVar6.f4027h != z15) {
                    eVar6.f4027h = z15;
                }
                this.f3998o = z15;
                requestLayout();
                resolveShouldLayoutReverse();
                e eVar7 = this.x;
                int i13 = eVar7.f4021a;
                if (i13 != -1) {
                    this.f4001r = i13;
                    z13 = eVar7.f4028i;
                } else {
                    z13 = this.f3999p;
                }
                bVar.f4011c = z13;
                if (eVar7.f4024e > 1) {
                    dVar.f4016a = eVar7.f4025f;
                    dVar.f4017b = eVar7.f4026g;
                }
            } else {
                resolveShouldLayoutReverse();
                bVar.f4011c = this.f3999p;
            }
            if (a0Var.f3937g || (i10 = this.f4001r) == -1) {
                z12 = false;
            } else if (i10 < 0 || i10 >= a0Var.b()) {
                this.f4001r = -1;
                this.f4002s = Integer.MIN_VALUE;
                z12 = false;
            } else {
                e eVar8 = this.x;
                if (eVar8 == null || eVar8.f4021a == -1 || eVar8.f4023c < 1) {
                    View viewFindViewByPosition = findViewByPosition(this.f4001r);
                    if (viewFindViewByPosition != null) {
                        bVar.f4009a = this.f3999p ? s() : r();
                        if (this.f4002s != Integer.MIN_VALUE) {
                            if (bVar.f4011c) {
                                iK = this.f3993j.g() - this.f4002s;
                                iE = this.f3993j.b(viewFindViewByPosition);
                            } else {
                                iK = this.f3993j.k() + this.f4002s;
                                iE = this.f3993j.e(viewFindViewByPosition);
                            }
                            iG = iK - iE;
                        } else {
                            if (this.f3993j.c(viewFindViewByPosition) > this.f3993j.l()) {
                                iG2 = bVar.f4011c ? this.f3993j.g() : this.f3993j.k();
                            } else {
                                int iE2 = this.f3993j.e(viewFindViewByPosition) - this.f3993j.k();
                                if (iE2 < 0) {
                                    iG2 = -iE2;
                                } else {
                                    iG = this.f3993j.g() - this.f3993j.b(viewFindViewByPosition);
                                    if (iG >= 0) {
                                        bVar.f4010b = Integer.MIN_VALUE;
                                    }
                                }
                            }
                            bVar.f4010b = iG2;
                        }
                        bVar.f4010b = iG;
                    } else {
                        int i14 = this.f4001r;
                        bVar.f4009a = i14;
                        int i15 = this.f4002s;
                        if (i15 == Integer.MIN_VALUE) {
                            boolean z16 = k(i14) == 1;
                            bVar.f4011c = z16;
                            bVar.f4010b = z16 ? staggeredGridLayoutManager.f3993j.g() : staggeredGridLayoutManager.f3993j.k();
                        } else {
                            bVar.f4010b = bVar.f4011c ? staggeredGridLayoutManager.f3993j.g() - i15 : staggeredGridLayoutManager.f3993j.k() + i15;
                        }
                        bVar.d = true;
                    }
                } else {
                    bVar.f4010b = Integer.MIN_VALUE;
                    bVar.f4009a = this.f4001r;
                }
                z12 = true;
            }
            if (!z12) {
                boolean z17 = this.f4004v;
                int iB = a0Var.b();
                if (z17) {
                    int childCount = getChildCount();
                    while (true) {
                        childCount--;
                        if (childCount < 0) {
                            position = 0;
                            break;
                        }
                        position = getPosition(getChildAt(childCount));
                        if (position >= 0 && position < iB) {
                            break;
                        }
                    }
                } else {
                    int childCount2 = getChildCount();
                    int i16 = 0;
                    while (true) {
                        if (i16 >= childCount2) {
                            position = 0;
                            break;
                        }
                        int position2 = getPosition(getChildAt(i16));
                        if (position2 >= 0 && position2 < iB) {
                            position = position2;
                            break;
                        }
                        i16++;
                    }
                }
                bVar.f4009a = position;
                bVar.f4010b = Integer.MIN_VALUE;
            }
            bVar.f4012e = true;
        }
        if (this.x == null && this.f4001r == -1 && (bVar.f4011c != this.f4004v || isLayoutRTL() != this.f4005w)) {
            int[] iArr = dVar.f4016a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            dVar.f4017b = null;
            bVar.d = true;
        }
        if (getChildCount() > 0 && ((eVar = this.x) == null || eVar.f4023c < 1)) {
            if (bVar.d) {
                for (int i17 = 0; i17 < this.f3991h; i17++) {
                    this.f3992i[i17].b();
                    int i18 = bVar.f4010b;
                    if (i18 != Integer.MIN_VALUE) {
                        f fVar2 = this.f3992i[i17];
                        fVar2.f4031b = i18;
                        fVar2.f4032c = i18;
                    }
                }
            } else if (z14 || bVar.f4013f == null) {
                for (int i19 = 0; i19 < this.f3991h; i19++) {
                    f fVar3 = this.f3992i[i19];
                    boolean z18 = this.f3999p;
                    int i20 = bVar.f4010b;
                    int iF = z18 ? fVar3.f(Integer.MIN_VALUE) : fVar3.i(Integer.MIN_VALUE);
                    fVar3.b();
                    if (iF != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                        if ((!z18 || iF >= staggeredGridLayoutManager2.f3993j.g()) && (z18 || iF <= staggeredGridLayoutManager2.f3993j.k())) {
                            if (i20 != Integer.MIN_VALUE) {
                                iF += i20;
                            }
                            fVar3.f4032c = iF;
                            fVar3.f4031b = iF;
                        }
                    }
                }
                f[] fVarArr = this.f3992i;
                int length = fVarArr.length;
                int[] iArr2 = bVar.f4013f;
                if (iArr2 == null || iArr2.length < length) {
                    bVar.f4013f = new int[staggeredGridLayoutManager.f3992i.length];
                }
                for (int i21 = 0; i21 < length; i21++) {
                    bVar.f4013f[i21] = fVarArr[i21].i(Integer.MIN_VALUE);
                }
            } else {
                for (int i22 = 0; i22 < this.f3991h; i22++) {
                    f fVar4 = this.f3992i[i22];
                    fVar4.b();
                    int i23 = bVar.f4013f[i22];
                    fVar4.f4031b = i23;
                    fVar4.f4032c = i23;
                }
            }
        }
        detachAndScrapAttachedViews(vVar);
        n nVar = this.f3997n;
        nVar.f4137a = false;
        int iL = this.f3994k.l();
        this.f3996m = iL / this.f3991h;
        View.MeasureSpec.makeMeasureSpec(iL, this.f3994k.i());
        E(bVar.f4009a, a0Var);
        if (bVar.f4011c) {
            D(-1);
            m(vVar, nVar, a0Var);
            D(1);
        } else {
            D(1);
            m(vVar, nVar, a0Var);
            D(-1);
        }
        nVar.f4139c = bVar.f4009a + nVar.d;
        m(vVar, nVar, a0Var);
        if (this.f3994k.i() != 1073741824) {
            int childCount3 = getChildCount();
            float fMax = 0.0f;
            for (int i24 = 0; i24 < childCount3; i24++) {
                View childAt = getChildAt(i24);
                float fC = this.f3994k.c(childAt);
                if (fC >= fMax) {
                    ((c) childAt.getLayoutParams()).getClass();
                    fMax = Math.max(fMax, fC);
                }
            }
            int i25 = this.f3996m;
            int iRound = Math.round(fMax * this.f3991h);
            if (this.f3994k.i() == Integer.MIN_VALUE) {
                iRound = Math.min(iRound, this.f3994k.l());
            }
            this.f3996m = iRound / this.f3991h;
            View.MeasureSpec.makeMeasureSpec(iRound, this.f3994k.i());
            if (this.f3996m != i25) {
                for (int i26 = 0; i26 < childCount3; i26++) {
                    View childAt2 = getChildAt(i26);
                    c cVar = (c) childAt2.getLayoutParams();
                    cVar.getClass();
                    if (isLayoutRTL() && this.f3995l == 1) {
                        int i27 = this.f3991h;
                        int i28 = cVar.f4015e.f4033e;
                        childAt2.offsetLeftAndRight(((-((i27 - 1) - i28)) * this.f3996m) - ((-((i27 - 1) - i28)) * i25));
                    } else {
                        int i29 = cVar.f4015e.f4033e;
                        int i30 = this.f3995l;
                        int i31 = (this.f3996m * i29) - (i29 * i25);
                        if (i30 == 1) {
                            childAt2.offsetLeftAndRight(i31);
                        } else {
                            childAt2.offsetTopAndBottom(i31);
                        }
                    }
                }
            }
        }
        if (getChildCount() > 0) {
            if (this.f3999p) {
                p(vVar, a0Var, true);
                q(vVar, a0Var, false);
            } else {
                q(vVar, a0Var, true);
                p(vVar, a0Var, false);
            }
        }
        if (z10 && !a0Var.f3937g) {
            if ((this.f4003u == 0 || getChildCount() <= 0 || w() == null) ? false : true) {
                removeCallbacks(this.C);
                z11 = l();
            }
        }
        if (a0Var.f3937g) {
            bVar.a();
        }
        this.f4004v = bVar.f4011c;
        this.f4005w = isLayoutRTL();
        if (z11) {
            bVar.a();
            x(vVar, a0Var, false);
        }
    }

    public final boolean y(int i10) {
        if (this.f3995l == 0) {
            return (i10 == -1) != this.f3999p;
        }
        return ((i10 == -1) == this.f3999p) == isLayoutRTL();
    }

    public final void z(int i10, RecyclerView.a0 a0Var) {
        int iR;
        int i11;
        if (i10 > 0) {
            iR = s();
            i11 = 1;
        } else {
            iR = r();
            i11 = -1;
        }
        n nVar = this.f3997n;
        nVar.f4137a = true;
        E(iR, a0Var);
        D(i11);
        nVar.f4139c = iR + nVar.d;
        nVar.f4138b = Math.abs(i10);
    }
}
