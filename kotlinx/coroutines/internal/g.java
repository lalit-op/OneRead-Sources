package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class g<E> {
    private volatile /* synthetic */ Object _next = null;
    private volatile /* synthetic */ long _state = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13591a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f13592b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f13593c;
    public final /* synthetic */ AtomicReferenceArray d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final xg.b f13590g = new xg.b("REMOVE_FROZEN");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f13588e = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_next");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f13589f = AtomicLongFieldUpdater.newUpdater(g.class, "_state");

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f13594a;

        public a(int i10) {
            this.f13594a = i10;
        }
    }

    public g(int i10, boolean z10) {
        this.f13591a = i10;
        this.f13592b = z10;
        int i11 = i10 - 1;
        this.f13593c = i11;
        this.d = new AtomicReferenceArray(i10);
        if (!(i11 <= 1073741823)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!((i10 & i11) == 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final int a(E e4) {
        while (true) {
            long j10 = this._state;
            if ((3458764513820540928L & j10) != 0) {
                return (2305843009213693952L & j10) != 0 ? 2 : 1;
            }
            int i10 = (int) ((1073741823 & j10) >> 0);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            int i12 = this.f13593c;
            if (((i11 + 2) & i12) == (i10 & i12)) {
                return 1;
            }
            if (!this.f13592b && this.d.get(i11 & i12) != null) {
                int i13 = this.f13591a;
                if (i13 < 1024 || ((i11 - i10) & 1073741823) > (i13 >> 1)) {
                    return 1;
                }
            } else if (f13589f.compareAndSet(this, j10, ((-1152921503533105153L) & j10) | (((long) ((i11 + 1) & 1073741823)) << 30))) {
                this.d.set(i11 & i12, e4);
                g<E> gVarE = this;
                while ((gVarE._state & 1152921504606846976L) != 0) {
                    gVarE = gVarE.e();
                    AtomicReferenceArray atomicReferenceArray = gVarE.d;
                    int i14 = gVarE.f13593c & i11;
                    Object obj = atomicReferenceArray.get(i14);
                    if ((obj instanceof a) && ((a) obj).f13594a == i11) {
                        atomicReferenceArray.set(i14, e4);
                    } else {
                        gVarE = null;
                    }
                    if (gVarE == null) {
                        break;
                    }
                }
                return 0;
            }
        }
    }

    public final boolean b() {
        long j10;
        do {
            j10 = this._state;
            if ((j10 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j10) != 0) {
                return false;
            }
        } while (!f13589f.compareAndSet(this, j10, j10 | 2305843009213693952L));
        return true;
    }

    public final int c() {
        long j10 = this._state;
        return 1073741823 & (((int) ((j10 & 1152921503533105152L) >> 30)) - ((int) ((1073741823 & j10) >> 0)));
    }

    public final boolean d() {
        long j10 = this._state;
        return ((int) ((1073741823 & j10) >> 0)) == ((int) ((j10 & 1152921503533105152L) >> 30));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final g<E> e() {
        long j10;
        while (true) {
            j10 = this._state;
            if ((j10 & 1152921504606846976L) != 0) {
                break;
            }
            long j11 = j10 | 1152921504606846976L;
            if (f13589f.compareAndSet(this, j10, j11)) {
                j10 = j11;
                break;
            }
        }
        while (true) {
            g<E> gVar = (g) this._next;
            if (gVar != null) {
                return gVar;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f13588e;
            g gVar2 = new g(this.f13591a * 2, this.f13592b);
            int i10 = (int) ((1073741823 & j10) >> 0);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            while (true) {
                int i12 = this.f13593c;
                int i13 = i10 & i12;
                if (i13 == (i12 & i11)) {
                    break;
                }
                Object aVar = this.d.get(i13);
                if (aVar == null) {
                    aVar = new a(i10);
                }
                gVar2.d.set(gVar2.f13593c & i10, aVar);
                i10++;
            }
            gVar2._state = (-1152921504606846977L) & j10;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, gVar2) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    public final Object f() {
        while (true) {
            long j10 = this._state;
            if ((j10 & 1152921504606846976L) != 0) {
                return f13590g;
            }
            int i10 = (int) ((j10 & 1073741823) >> 0);
            int i11 = this.f13593c;
            int i12 = ((int) ((1152921503533105152L & j10) >> 30)) & i11;
            int i13 = i11 & i10;
            if (i12 == i13) {
                return null;
            }
            Object obj = this.d.get(i13);
            if (obj == null) {
                if (this.f13592b) {
                    return null;
                }
            } else {
                if (obj instanceof a) {
                    return null;
                }
                long j11 = ((long) ((i10 + 1) & 1073741823)) << 0;
                if (f13589f.compareAndSet(this, j10, (j10 & (-1073741824)) | j11)) {
                    this.d.set(this.f13593c & i10, null);
                    return obj;
                }
                if (this.f13592b) {
                    g<E> gVarE = this;
                    while (true) {
                        long j12 = gVarE._state;
                        int i14 = (int) ((j12 & 1073741823) >> 0);
                        if ((j12 & 1152921504606846976L) != 0) {
                            gVarE = gVarE.e();
                        } else {
                            if (f13589f.compareAndSet(gVarE, j12, (j12 & (-1073741824)) | j11)) {
                                gVarE.d.set(gVarE.f13593c & i14, null);
                                gVarE = null;
                            } else {
                                continue;
                            }
                        }
                        if (gVarE == null) {
                            return obj;
                        }
                    }
                }
            }
        }
    }
}
