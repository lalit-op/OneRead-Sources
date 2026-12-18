package com.my.target;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.my.target.nativeads.views.IconAdView;
import com.my.target.nativeads.views.MediaAdView;
import com.my.target.nativeads.views.PromoCardRecyclerView;
import com.my.target.p6;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class p6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<ViewGroup> f9608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<WeakReference<View>> f9609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference<MediaAdView> f9610c;
    public WeakReference<IconAdView> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WeakReference<i> f9611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WeakReference<g7> f9612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9613g;

    public class a implements Iterator<View> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f9614a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ViewGroup f9615b;

        public a(ViewGroup viewGroup) {
            this.f9615b = viewGroup;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public View next() {
            ViewGroup viewGroup = this.f9615b;
            int i10 = this.f9614a;
            this.f9614a = i10 + 1;
            return viewGroup.getChildAt(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f9614a < this.f9615b.getChildCount();
        }
    }

    public p6(ViewGroup viewGroup, MediaAdView mediaAdView) {
        this.f9613g = false;
        this.f9608a = new WeakReference<>(viewGroup);
        if (mediaAdView != null) {
            this.f9610c = new WeakReference<>(mediaAdView);
        }
        f(viewGroup);
    }

    public p6(ViewGroup viewGroup, List<View> list, MediaAdView mediaAdView, View.OnClickListener onClickListener) {
        this.f9613g = false;
        this.f9608a = new WeakReference<>(viewGroup);
        if (mediaAdView != null) {
            this.f9610c = new WeakReference<>(mediaAdView);
        }
        if (list != null && !list.isEmpty()) {
            this.f9609b = new ArrayList();
            for (View view : list) {
                if (view != null) {
                    this.f9609b.add(new WeakReference<>(view));
                    if (view instanceof MediaAdView) {
                        this.f9613g = true;
                    } else {
                        view.setOnClickListener(onClickListener);
                    }
                }
            }
        }
        b(viewGroup, onClickListener);
    }

    public static p6 a(ViewGroup viewGroup, MediaAdView mediaAdView) {
        return new p6(viewGroup, mediaAdView);
    }

    public static p6 a(ViewGroup viewGroup, List<View> list, View.OnClickListener onClickListener) {
        return new p6(viewGroup, list, null, onClickListener);
    }

    public static p6 a(ViewGroup viewGroup, List<View> list, MediaAdView mediaAdView, View.OnClickListener onClickListener) {
        return new p6(viewGroup, list, mediaAdView, onClickListener);
    }

    public static p6 c(ViewGroup viewGroup) {
        return new p6(viewGroup, null);
    }

    public static Iterable<View> d(final ViewGroup viewGroup) {
        return new Iterable() { // from class: ye.j
            @Override // java.lang.Iterable
            public final Iterator iterator() {
                return p6.e(viewGroup);
            }
        };
    }

    public static /* synthetic */ Iterator e(ViewGroup viewGroup) {
        return new a(viewGroup);
    }

    public void a() {
        WeakReference<MediaAdView> weakReference = this.f9610c;
        if (weakReference != null) {
            weakReference.clear();
            this.f9610c = null;
        }
        List<WeakReference<View>> list = this.f9609b;
        if (list == null) {
            ViewGroup viewGroup = this.f9608a.get();
            if (viewGroup != null) {
                b(viewGroup);
                return;
            }
            return;
        }
        Iterator<WeakReference<View>> it = list.iterator();
        while (it.hasNext()) {
            View view = it.next().get();
            if (view != null) {
                view.setOnClickListener(null);
            }
        }
    }

    public final void a(View view, View.OnClickListener onClickListener) {
        if (this.f9609b == null) {
            view.setOnClickListener(onClickListener);
        }
    }

    public final void a(ViewGroup viewGroup, View.OnClickListener onClickListener) {
        if (a(viewGroup)) {
            return;
        }
        for (View view : d(viewGroup)) {
            a(view, onClickListener);
            if (!a(view) && (view instanceof ViewGroup)) {
                a((ViewGroup) view, onClickListener);
            }
        }
    }

    public final boolean a(View view) {
        if (!(view instanceof IconAdView)) {
            return false;
        }
        this.d = new WeakReference<>((IconAdView) view);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean a(ViewGroup viewGroup) {
        if (viewGroup instanceof PromoCardRecyclerView) {
            this.f9612f = new WeakReference<>((g7) viewGroup);
            return true;
        }
        if (this.f9610c != null || !(viewGroup instanceof MediaAdView)) {
            return false;
        }
        this.f9610c = new WeakReference<>((MediaAdView) viewGroup);
        return true;
    }

    public i b() {
        WeakReference<i> weakReference = this.f9611e;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void b(ViewGroup viewGroup) {
        for (View view : d(viewGroup)) {
            if (!(view instanceof RecyclerView) && !(view instanceof MediaAdView) && !(view instanceof i)) {
                view.setOnClickListener(null);
                if (view instanceof ViewGroup) {
                    b((ViewGroup) view);
                }
            }
        }
    }

    public final void b(ViewGroup viewGroup, View.OnClickListener onClickListener) {
        if (a(viewGroup)) {
            return;
        }
        a((View) viewGroup, onClickListener);
        for (View view : d(viewGroup)) {
            if (!b(view) && !a(view)) {
                a(view, onClickListener);
                if (view instanceof ViewGroup) {
                    a((ViewGroup) view, onClickListener);
                }
            }
        }
    }

    public final boolean b(View view) {
        if (!(view instanceof i)) {
            return false;
        }
        this.f9611e = new WeakReference<>((i) view);
        return true;
    }

    public Context c() {
        ViewGroup viewGroup = this.f9608a.get();
        if (viewGroup != null) {
            return viewGroup.getContext();
        }
        return null;
    }

    public IconAdView d() {
        WeakReference<IconAdView> weakReference = this.d;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public MediaAdView e() {
        WeakReference<MediaAdView> weakReference = this.f9610c;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public g7 f() {
        WeakReference<g7> weakReference = this.f9612f;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final boolean f(ViewGroup viewGroup) {
        if (this.f9610c == null && (viewGroup instanceof MediaAdView)) {
            this.f9610c = new WeakReference<>((MediaAdView) viewGroup);
        } else if (viewGroup instanceof IconAdView) {
            this.d = new WeakReference<>((IconAdView) viewGroup);
        } else {
            for (View view : d(viewGroup)) {
                if ((view instanceof ViewGroup) && f((ViewGroup) view)) {
                    return true;
                }
            }
        }
        return (this.f9610c == null || this.d == null) ? false : true;
    }

    public ViewGroup g() {
        return this.f9608a.get();
    }

    public boolean h() {
        return this.f9609b == null || this.f9613g;
    }
}
