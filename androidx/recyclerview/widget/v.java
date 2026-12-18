package androidx.recyclerview.widget;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class v extends n4.a {
    public final RecyclerView d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f4152e;

    public static class a extends n4.a {
        public final v d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final WeakHashMap f4153e = new WeakHashMap();

        public a(v vVar) {
            this.d = vVar;
        }

        @Override // n4.a
        public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
            n4.a aVar = (n4.a) this.f4153e.get(view);
            return aVar != null ? aVar.a(view, accessibilityEvent) : super.a(view, accessibilityEvent);
        }

        @Override // n4.a
        public final o4.c b(View view) {
            n4.a aVar = (n4.a) this.f4153e.get(view);
            return aVar != null ? aVar.b(view) : super.b(view);
        }

        @Override // n4.a
        public final void c(View view, AccessibilityEvent accessibilityEvent) {
            n4.a aVar = (n4.a) this.f4153e.get(view);
            if (aVar != null) {
                aVar.c(view, accessibilityEvent);
            } else {
                super.c(view, accessibilityEvent);
            }
        }

        @Override // n4.a
        public final void d(View view, o4.b bVar) {
            v vVar = this.d;
            if (!vVar.d.hasPendingAdapterUpdates()) {
                RecyclerView recyclerView = vVar.d;
                if (recyclerView.getLayoutManager() != null) {
                    recyclerView.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, bVar);
                    n4.a aVar = (n4.a) this.f4153e.get(view);
                    if (aVar != null) {
                        aVar.d(view, bVar);
                        return;
                    }
                }
            }
            this.f14715a.onInitializeAccessibilityNodeInfo(view, bVar.f14968a);
        }

        @Override // n4.a
        public final void e(View view, AccessibilityEvent accessibilityEvent) {
            n4.a aVar = (n4.a) this.f4153e.get(view);
            if (aVar != null) {
                aVar.e(view, accessibilityEvent);
            } else {
                super.e(view, accessibilityEvent);
            }
        }

        @Override // n4.a
        public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            n4.a aVar = (n4.a) this.f4153e.get(viewGroup);
            return aVar != null ? aVar.f(viewGroup, view, accessibilityEvent) : super.f(viewGroup, view, accessibilityEvent);
        }

        @Override // n4.a
        public final boolean g(View view, int i10, Bundle bundle) {
            v vVar = this.d;
            if (!vVar.d.hasPendingAdapterUpdates()) {
                RecyclerView recyclerView = vVar.d;
                if (recyclerView.getLayoutManager() != null) {
                    n4.a aVar = (n4.a) this.f4153e.get(view);
                    if (aVar != null) {
                        if (aVar.g(view, i10, bundle)) {
                            return true;
                        }
                    } else if (super.g(view, i10, bundle)) {
                        return true;
                    }
                    return recyclerView.getLayoutManager().performAccessibilityActionForItem(view, i10, bundle);
                }
            }
            return super.g(view, i10, bundle);
        }

        @Override // n4.a
        public final void h(View view, int i10) {
            n4.a aVar = (n4.a) this.f4153e.get(view);
            if (aVar != null) {
                aVar.h(view, i10);
            } else {
                super.h(view, i10);
            }
        }

        @Override // n4.a
        public final void i(View view, AccessibilityEvent accessibilityEvent) {
            n4.a aVar = (n4.a) this.f4153e.get(view);
            if (aVar != null) {
                aVar.i(view, accessibilityEvent);
            } else {
                super.i(view, accessibilityEvent);
            }
        }
    }

    public v(RecyclerView recyclerView) {
        this.d = recyclerView;
        a aVar = this.f4152e;
        this.f4152e = aVar == null ? new a(this) : aVar;
    }

    @Override // n4.a
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        super.c(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || this.d.hasPendingAdapterUpdates()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    @Override // n4.a
    public void d(View view, o4.b bVar) {
        this.f14715a.onInitializeAccessibilityNodeInfo(view, bVar.f14968a);
        RecyclerView recyclerView = this.d;
        if (recyclerView.hasPendingAdapterUpdates() || recyclerView.getLayoutManager() == null) {
            return;
        }
        recyclerView.getLayoutManager().onInitializeAccessibilityNodeInfo(bVar);
    }

    @Override // n4.a
    public final boolean g(View view, int i10, Bundle bundle) {
        if (super.g(view, i10, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.d;
        if (recyclerView.hasPendingAdapterUpdates() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        return recyclerView.getLayoutManager().performAccessibilityAction(i10, bundle);
    }
}
