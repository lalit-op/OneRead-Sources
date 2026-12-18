package androidx.viewpager2.widget;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ViewPager2.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f4347a = new ArrayList(3);

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void a(int i10) {
        try {
            Iterator it = this.f4347a.iterator();
            while (it.hasNext()) {
                ((ViewPager2.g) it.next()).a(i10);
            }
        } catch (ConcurrentModificationException e4) {
            throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e4);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void b(int i10, float f10, int i11) {
        try {
            Iterator it = this.f4347a.iterator();
            while (it.hasNext()) {
                ((ViewPager2.g) it.next()).b(i10, f10, i11);
            }
        } catch (ConcurrentModificationException e4) {
            throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e4);
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.g
    public final void c(int i10) {
        try {
            Iterator it = this.f4347a.iterator();
            while (it.hasNext()) {
                ((ViewPager2.g) it.next()).c(i10);
            }
        } catch (ConcurrentModificationException e4) {
            throw new IllegalStateException("Adding and removing callbacks during dispatch to callbacks is not supported", e4);
        }
    }
}
