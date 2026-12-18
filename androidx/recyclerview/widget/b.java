package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0029b f4048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f4049b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f4050c = new ArrayList();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f4051a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f4052b;

        public final void a(int i10) {
            if (i10 < 64) {
                this.f4051a &= ~(1 << i10);
                return;
            }
            a aVar = this.f4052b;
            if (aVar != null) {
                aVar.a(i10 - 64);
            }
        }

        public final int b(int i10) {
            long j10;
            a aVar = this.f4052b;
            if (aVar == null) {
                if (i10 >= 64) {
                    j10 = this.f4051a;
                }
                return Long.bitCount(j10);
            }
            if (i10 >= 64) {
                return Long.bitCount(this.f4051a) + aVar.b(i10 - 64);
            }
            j10 = this.f4051a & ((1 << i10) - 1);
            return Long.bitCount(j10);
        }

        public final void c() {
            if (this.f4052b == null) {
                this.f4052b = new a();
            }
        }

        public final boolean d(int i10) {
            if (i10 < 64) {
                return (this.f4051a & (1 << i10)) != 0;
            }
            c();
            return this.f4052b.d(i10 - 64);
        }

        public final void e(int i10, boolean z10) {
            if (i10 >= 64) {
                c();
                this.f4052b.e(i10 - 64, z10);
                return;
            }
            long j10 = this.f4051a;
            boolean z11 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.f4051a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                h(i10);
            } else {
                a(i10);
            }
            if (z11 || this.f4052b != null) {
                c();
                this.f4052b.e(0, z11);
            }
        }

        public final boolean f(int i10) {
            if (i10 >= 64) {
                c();
                return this.f4052b.f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f4051a;
            boolean z10 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.f4051a = j12;
            long j13 = j10 - 1;
            this.f4051a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f4052b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f4052b.f(0);
            }
            return z10;
        }

        public final void g() {
            this.f4051a = 0L;
            a aVar = this.f4052b;
            if (aVar != null) {
                aVar.g();
            }
        }

        public final void h(int i10) {
            if (i10 < 64) {
                this.f4051a |= 1 << i10;
            } else {
                c();
                this.f4052b.h(i10 - 64);
            }
        }

        public final String toString() {
            if (this.f4052b == null) {
                return Long.toBinaryString(this.f4051a);
            }
            return this.f4052b.toString() + "xx" + Long.toBinaryString(this.f4051a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    public interface InterfaceC0029b {
    }

    public b(RecyclerView.e eVar) {
        this.f4048a = eVar;
    }

    public final void a(View view, int i10, boolean z10) {
        InterfaceC0029b interfaceC0029b = this.f4048a;
        int iA = i10 < 0 ? ((RecyclerView.e) interfaceC0029b).a() : f(i10);
        this.f4049b.e(iA, z10);
        if (z10) {
            i(view);
        }
        RecyclerView recyclerView = RecyclerView.this;
        recyclerView.addView(view, iA);
        recyclerView.dispatchChildAttached(view);
    }

    public final void b(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        InterfaceC0029b interfaceC0029b = this.f4048a;
        int iA = i10 < 0 ? ((RecyclerView.e) interfaceC0029b).a() : f(i10);
        this.f4049b.e(iA, z10);
        if (z10) {
            i(view);
        }
        RecyclerView.e eVar = (RecyclerView.e) interfaceC0029b;
        eVar.getClass();
        RecyclerView.d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        RecyclerView recyclerView = RecyclerView.this;
        if (childViewHolderInt != null) {
            if (!childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                StringBuilder sb2 = new StringBuilder("Called attach on a child which is not detached: ");
                sb2.append(childViewHolderInt);
                throw new IllegalArgumentException(androidx.appcompat.widget.wps.fc.codec.a.g(recyclerView, sb2));
            }
            childViewHolderInt.clearTmpDetachFlag();
        }
        recyclerView.attachViewToParent(view, iA, layoutParams);
    }

    public final void c(int i10) {
        RecyclerView.d0 childViewHolderInt;
        int iF = f(i10);
        this.f4049b.f(iF);
        RecyclerView.e eVar = (RecyclerView.e) this.f4048a;
        View childAt = RecyclerView.this.getChildAt(iF);
        RecyclerView recyclerView = RecyclerView.this;
        if (childAt != null && (childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt)) != null) {
            if (childViewHolderInt.isTmpDetached() && !childViewHolderInt.shouldIgnore()) {
                StringBuilder sb2 = new StringBuilder("called detach on an already detached child ");
                sb2.append(childViewHolderInt);
                throw new IllegalArgumentException(androidx.appcompat.widget.wps.fc.codec.a.g(recyclerView, sb2));
            }
            childViewHolderInt.addFlags(256);
        }
        recyclerView.detachViewFromParent(iF);
    }

    public final View d(int i10) {
        return RecyclerView.this.getChildAt(f(i10));
    }

    public final int e() {
        return ((RecyclerView.e) this.f4048a).a() - this.f4050c.size();
    }

    public final int f(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int iA = ((RecyclerView.e) this.f4048a).a();
        int i11 = i10;
        while (i11 < iA) {
            a aVar = this.f4049b;
            int iB = i10 - (i11 - aVar.b(i11));
            if (iB == 0) {
                while (aVar.d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += iB;
        }
        return -1;
    }

    public final View g(int i10) {
        return RecyclerView.this.getChildAt(i10);
    }

    public final int h() {
        return ((RecyclerView.e) this.f4048a).a();
    }

    public final void i(View view) {
        this.f4050c.add(view);
        RecyclerView.e eVar = (RecyclerView.e) this.f4048a;
        eVar.getClass();
        RecyclerView.d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            childViewHolderInt.onEnteredHiddenState(RecyclerView.this);
        }
    }

    public final int j(View view) {
        int iIndexOfChild = RecyclerView.this.indexOfChild(view);
        if (iIndexOfChild == -1) {
            return -1;
        }
        a aVar = this.f4049b;
        if (aVar.d(iIndexOfChild)) {
            return -1;
        }
        return iIndexOfChild - aVar.b(iIndexOfChild);
    }

    public final boolean k(View view) {
        return this.f4050c.contains(view);
    }

    public final void l(int i10) {
        int iF = f(i10);
        RecyclerView.e eVar = (RecyclerView.e) this.f4048a;
        View childAt = RecyclerView.this.getChildAt(iF);
        if (childAt == null) {
            return;
        }
        if (this.f4049b.f(iF)) {
            m(childAt);
        }
        eVar.b(iF);
    }

    public final void m(View view) {
        if (this.f4050c.remove(view)) {
            RecyclerView.e eVar = (RecyclerView.e) this.f4048a;
            eVar.getClass();
            RecyclerView.d0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (childViewHolderInt != null) {
                childViewHolderInt.onLeftHiddenState(RecyclerView.this);
            }
        }
    }

    public final String toString() {
        return this.f4049b.toString() + ", hidden list:" + this.f4050c.size();
    }
}
