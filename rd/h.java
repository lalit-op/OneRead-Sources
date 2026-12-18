package rd;

import android.annotation.SuppressLint;
import androidx.concurrent.futures.AbstractResolvableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"RestrictedApi"})
public final class h<V> extends AbstractResolvableFuture<V> implements ScheduledFuture<V> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ScheduledFuture<?> f15877h;

    public class a implements b<V> {
        public a() {
        }

        public final void a(Exception exc) {
            h hVar = h.this;
            hVar.getClass();
            if (AbstractResolvableFuture.f2956f.b(hVar, null, new AbstractResolvableFuture.Failure(exc))) {
                AbstractResolvableFuture.d(hVar);
            }
        }
    }

    public interface b<T> {
    }

    public interface c<T> {
        ScheduledFuture a(a aVar);
    }

    public h(c<V> cVar) {
        this.f15877h = cVar.a(new a());
    }

    @Override // androidx.concurrent.futures.AbstractResolvableFuture
    public final void c() {
        ScheduledFuture<?> scheduledFuture = this.f15877h;
        Object obj = this.f2958a;
        scheduledFuture.cancel((obj instanceof AbstractResolvableFuture.b) && ((AbstractResolvableFuture.b) obj).f2963a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f15877h.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f15877h.getDelay(timeUnit);
    }
}
