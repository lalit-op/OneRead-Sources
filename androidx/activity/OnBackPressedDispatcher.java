package androidx.activity;

import androidx.fragment.app.j;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.d;
import androidx.lifecycle.f;
import androidx.lifecycle.g;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f1598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque<b> f1599b = new ArrayDeque<>();

    public class LifecycleOnBackPressedCancellable implements d, androidx.activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Lifecycle f1600a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b f1601b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public a f1602c;

        public LifecycleOnBackPressedCancellable(Lifecycle lifecycle, j.a aVar) {
            this.f1600a = lifecycle;
            this.f1601b = aVar;
            lifecycle.a(this);
        }

        @Override // androidx.lifecycle.d
        public final void a(f fVar, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START) {
                OnBackPressedDispatcher onBackPressedDispatcher = OnBackPressedDispatcher.this;
                ArrayDeque<b> arrayDeque = onBackPressedDispatcher.f1599b;
                b bVar = this.f1601b;
                arrayDeque.add(bVar);
                a aVar = onBackPressedDispatcher.new a(bVar);
                bVar.f1606b.add(aVar);
                this.f1602c = aVar;
                return;
            }
            if (event != Lifecycle.Event.ON_STOP) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    cancel();
                }
            } else {
                a aVar2 = this.f1602c;
                if (aVar2 != null) {
                    aVar2.cancel();
                }
            }
        }

        @Override // androidx.activity.a
        public final void cancel() {
            this.f1600a.b(this);
            this.f1601b.f1606b.remove(this);
            a aVar = this.f1602c;
            if (aVar != null) {
                aVar.cancel();
                this.f1602c = null;
            }
        }
    }

    public class a implements androidx.activity.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b f1603a;

        public a(b bVar) {
            this.f1603a = bVar;
        }

        @Override // androidx.activity.a
        public final void cancel() {
            ArrayDeque<b> arrayDeque = OnBackPressedDispatcher.this.f1599b;
            b bVar = this.f1603a;
            arrayDeque.remove(bVar);
            bVar.f1606b.remove(this);
        }
    }

    public OnBackPressedDispatcher(ComponentActivity.a aVar) {
        this.f1598a = aVar;
    }

    public final void a(f fVar, j.a aVar) {
        Lifecycle lifecycle = fVar.getLifecycle();
        if (((g) lifecycle).f3874b == Lifecycle.State.DESTROYED) {
            return;
        }
        aVar.f1606b.add(new LifecycleOnBackPressedCancellable(lifecycle, aVar));
    }

    public final void b() {
        Iterator<b> itDescendingIterator = this.f1599b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            b next = itDescendingIterator.next();
            if (next.f1605a) {
                next.a();
                return;
            }
        }
        Runnable runnable = this.f1598a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
