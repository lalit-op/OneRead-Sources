package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadLocal<m> f4125e = new ThreadLocal<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f4126f = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f4128b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f4129c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<RecyclerView> f4127a = new ArrayList<>();
    public final ArrayList<c> d = new ArrayList<>();

    public static class a implements Comparator<c> {
        /* JADX WARN: Code duplicated, block: B:17:0x0022  */
        @Override // java.util.Comparator
        public final int compare(c cVar, c cVar2) {
            c cVar3 = cVar;
            c cVar4 = cVar2;
            RecyclerView recyclerView = cVar3.d;
            int i10 = 1;
            if ((recyclerView == null) == (cVar4.d == null)) {
                boolean z10 = cVar3.f4133a;
                if (z10 == cVar4.f4133a) {
                    int i11 = cVar4.f4134b - cVar3.f4134b;
                    if (i11 != 0) {
                        return i11;
                    }
                    int i12 = cVar3.f4135c - cVar4.f4135c;
                    if (i12 != 0) {
                        return i12;
                    }
                    return 0;
                }
                if (z10) {
                    i10 = -1;
                }
            } else if (recyclerView != null) {
                i10 = -1;
            }
            return i10;
        }
    }

    @SuppressLint({"VisibleForTests"})
    public static class b implements RecyclerView.o.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4130a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4131b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int[] f4132c;
        public int d;

        public final void a(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i12 = this.d * 2;
            int[] iArr = this.f4132c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f4132c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i12 >= iArr.length) {
                int[] iArr3 = new int[i12 * 2];
                this.f4132c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f4132c;
            iArr4[i12] = i10;
            iArr4[i12 + 1] = i11;
            this.d++;
        }

        public final void b(RecyclerView recyclerView, boolean z10) {
            this.d = 0;
            int[] iArr = this.f4132c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.o oVar = recyclerView.mLayout;
            if (recyclerView.mAdapter == null || oVar == null || !oVar.isItemPrefetchEnabled()) {
                return;
            }
            if (z10) {
                if (!recyclerView.mAdapterHelper.g()) {
                    oVar.collectInitialPrefetchPositions(recyclerView.mAdapter.getItemCount(), this);
                }
            } else if (!recyclerView.hasPendingAdapterUpdates()) {
                oVar.collectAdjacentPrefetchPositions(this.f4130a, this.f4131b, recyclerView.mState, this);
            }
            int i10 = this.d;
            if (i10 > oVar.mPrefetchMaxCountObserved) {
                oVar.mPrefetchMaxCountObserved = i10;
                oVar.mPrefetchMaxObservedInInitialPrefetch = z10;
                recyclerView.mRecycler.l();
            }
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f4133a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4134b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4135c;
        public RecyclerView d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4136e;
    }

    public static RecyclerView.d0 c(RecyclerView recyclerView, int i10, long j10) {
        boolean z10;
        int iH = recyclerView.mChildHelper.h();
        int i11 = 0;
        while (true) {
            if (i11 >= iH) {
                z10 = false;
                break;
            }
            RecyclerView.d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(recyclerView.mChildHelper.g(i11));
            if (childViewHolderInt.mPosition == i10 && !childViewHolderInt.isInvalid()) {
                z10 = true;
                break;
            }
            i11++;
        }
        if (z10) {
            return null;
        }
        RecyclerView.v vVar = recyclerView.mRecycler;
        try {
            recyclerView.onEnterLayoutOrScroll();
            RecyclerView.d0 d0VarJ = vVar.j(j10, i10);
            if (d0VarJ != null) {
                if (!d0VarJ.isBound() || d0VarJ.isInvalid()) {
                    vVar.a(d0VarJ, false);
                } else {
                    vVar.g(d0VarJ.itemView);
                }
            }
            return d0VarJ;
        } finally {
            recyclerView.onExitLayoutOrScroll(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow() && this.f4128b == 0) {
            this.f4128b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        b bVar = recyclerView.mPrefetchRegistry;
        bVar.f4130a = i10;
        bVar.f4131b = i11;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x011f  */
    public final void b(long j10) {
        c cVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        c cVar2;
        ArrayList<RecyclerView> arrayList = this.f4127a;
        int size = arrayList.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView3 = arrayList.get(i11);
            if (recyclerView3.getWindowVisibility() == 0) {
                recyclerView3.mPrefetchRegistry.b(recyclerView3, false);
                i10 += recyclerView3.mPrefetchRegistry.d;
            }
        }
        ArrayList<c> arrayList2 = this.d;
        arrayList2.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView4 = arrayList.get(i13);
            if (recyclerView4.getWindowVisibility() == 0) {
                b bVar = recyclerView4.mPrefetchRegistry;
                int iAbs = Math.abs(bVar.f4131b) + Math.abs(bVar.f4130a);
                for (int i14 = 0; i14 < bVar.d * 2; i14 += 2) {
                    if (i12 >= arrayList2.size()) {
                        cVar2 = new c();
                        arrayList2.add(cVar2);
                    } else {
                        cVar2 = arrayList2.get(i12);
                    }
                    int[] iArr = bVar.f4132c;
                    int i15 = iArr[i14 + 1];
                    cVar2.f4133a = i15 <= iAbs;
                    cVar2.f4134b = iAbs;
                    cVar2.f4135c = i15;
                    cVar2.d = recyclerView4;
                    cVar2.f4136e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(arrayList2, f4126f);
        for (int i16 = 0; i16 < arrayList2.size() && (recyclerView = (cVar = arrayList2.get(i16)).d) != null; i16++) {
            RecyclerView.d0 d0VarC = c(recyclerView, cVar.f4136e, cVar.f4133a ? Long.MAX_VALUE : j10);
            if (d0VarC != null && d0VarC.mNestedRecyclerView != null && d0VarC.isBound() && !d0VarC.isInvalid() && (recyclerView2 = d0VarC.mNestedRecyclerView.get()) != null) {
                if (recyclerView2.mDataSetHasChangedAfterLayout && recyclerView2.mChildHelper.h() != 0) {
                    recyclerView2.removeAndRecycleViews();
                }
                b bVar2 = recyclerView2.mPrefetchRegistry;
                bVar2.b(recyclerView2, true);
                if (bVar2.d != 0) {
                    try {
                        int i17 = j4.f.f12759a;
                        Trace.beginSection("RV Nested Prefetch");
                        RecyclerView.a0 a0Var = recyclerView2.mState;
                        RecyclerView.g gVar = recyclerView2.mAdapter;
                        a0Var.d = 1;
                        a0Var.f3935e = gVar.getItemCount();
                        a0Var.f3937g = false;
                        a0Var.f3938h = false;
                        a0Var.f3939i = false;
                        for (int i18 = 0; i18 < bVar2.d * 2; i18 += 2) {
                            c(recyclerView2, bVar2.f4132c[i18], j10);
                        }
                        Trace.endSection();
                    } catch (Throwable th2) {
                        int i19 = j4.f.f12759a;
                        Trace.endSection();
                        throw th2;
                    }
                }
            }
            cVar.f4133a = false;
            cVar.f4134b = 0;
            cVar.f4135c = 0;
            cVar.d = null;
            cVar.f4136e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            int i10 = j4.f.f12759a;
            Trace.beginSection("RV Prefetch");
            ArrayList<RecyclerView> arrayList = this.f4127a;
            if (arrayList.isEmpty()) {
                this.f4128b = 0L;
                return;
            }
            int size = arrayList.size();
            long jMax = 0;
            for (int i11 = 0; i11 < size; i11++) {
                RecyclerView recyclerView = arrayList.get(i11);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                this.f4128b = 0L;
            } else {
                b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f4129c);
                this.f4128b = 0L;
            }
        } finally {
            this.f4128b = 0L;
            int i12 = j4.f.f12759a;
            Trace.endSection();
        }
    }
}
