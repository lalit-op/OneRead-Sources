package kotlinx.coroutines.scheduling;

import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13661b = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "lastScheduledTask");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13662c = AtomicIntegerFieldUpdater.newUpdater(l.class, "producerIndex");
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(l.class, "consumerIndex");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f13663e = AtomicIntegerFieldUpdater.newUpdater(l.class, "blockingTasksInBuffer");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReferenceArray<f> f13664a = new AtomicReferenceArray<>(128);
    private volatile /* synthetic */ Object lastScheduledTask = null;
    private volatile /* synthetic */ int producerIndex = 0;
    private volatile /* synthetic */ int consumerIndex = 0;
    private volatile /* synthetic */ int blockingTasksInBuffer = 0;

    public final f a(f fVar, boolean z10) {
        if (z10) {
            return b(fVar);
        }
        f fVar2 = (f) f13661b.getAndSet(this, fVar);
        if (fVar2 == null) {
            return null;
        }
        return b(fVar2);
    }

    public final f b(f fVar) {
        if (fVar.f13651b.b() == 1) {
            f13663e.incrementAndGet(this);
        }
        if (this.producerIndex - this.consumerIndex == 127) {
            return fVar;
        }
        int i10 = this.producerIndex & ShapeTypes.VERTICAL_SCROLL;
        while (this.f13664a.get(i10) != null) {
            Thread.yield();
        }
        this.f13664a.lazySet(i10, fVar);
        f13662c.incrementAndGet(this);
        return null;
    }

    public final int c() {
        return this.lastScheduledTask != null ? (this.producerIndex - this.consumerIndex) + 1 : this.producerIndex - this.consumerIndex;
    }

    public final f d() {
        f andSet;
        while (true) {
            int i10 = this.consumerIndex;
            if (i10 - this.producerIndex == 0) {
                return null;
            }
            int i11 = i10 & ShapeTypes.VERTICAL_SCROLL;
            if (d.compareAndSet(this, i10, i10 + 1) && (andSet = this.f13664a.getAndSet(i11, null)) != null) {
                if (andSet.f13651b.b() == 1) {
                    f13663e.decrementAndGet(this);
                }
                return andSet;
            }
        }
    }

    public final long e(l lVar) {
        int i10 = lVar.consumerIndex;
        int i11 = lVar.producerIndex;
        AtomicReferenceArray<f> atomicReferenceArray = lVar.f13664a;
        while (true) {
            boolean z10 = true;
            if (i10 == i11) {
                break;
            }
            int i12 = i10 & ShapeTypes.VERTICAL_SCROLL;
            if (lVar.blockingTasksInBuffer == 0) {
                break;
            }
            f fVar = atomicReferenceArray.get(i12);
            if (fVar != null) {
                if (fVar.f13651b.b() == 1) {
                    while (!atomicReferenceArray.compareAndSet(i12, fVar, null)) {
                        if (atomicReferenceArray.get(i12) != fVar) {
                            z10 = false;
                            break;
                        }
                    }
                    if (z10) {
                        f13663e.decrementAndGet(lVar);
                        a(fVar, false);
                        return -1L;
                    }
                } else {
                    continue;
                }
            }
            i10++;
        }
        return f(lVar, true);
    }

    public final long f(l lVar, boolean z10) {
        f fVar;
        boolean z11;
        do {
            fVar = (f) lVar.lastScheduledTask;
            if (fVar == null) {
                return -2L;
            }
            z11 = true;
            if (z10) {
                if (!(fVar.f13651b.b() == 1)) {
                    return -2L;
                }
            }
            j.f13657e.getClass();
            long jNanoTime = System.nanoTime() - fVar.f13650a;
            long j10 = j.f13654a;
            if (jNanoTime < j10) {
                return j10 - jNanoTime;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13661b;
            while (!atomicReferenceFieldUpdater.compareAndSet(lVar, fVar, null)) {
                if (atomicReferenceFieldUpdater.get(lVar) != fVar) {
                    z11 = false;
                    break;
                }
            }
        } while (!z11);
        a(fVar, false);
        return -1L;
    }
}
