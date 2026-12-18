package kotlinx.coroutines;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f13607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final lh.l<Throwable, eh.d> f13608c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f13609e;

    /* JADX WARN: Multi-variable type inference failed */
    public m(Object obj, d dVar, lh.l<? super Throwable, eh.d> lVar, Object obj2, Throwable th2) {
        this.f13606a = obj;
        this.f13607b = dVar;
        this.f13608c = lVar;
        this.d = obj2;
        this.f13609e = th2;
    }

    public /* synthetic */ m(Object obj, d dVar, lh.l lVar, CancellationException cancellationException, int i10) {
        this(obj, (i10 & 2) != 0 ? null : dVar, (lh.l<? super Throwable, eh.d>) ((i10 & 4) != 0 ? null : lVar), (Object) null, (i10 & 16) != 0 ? null : cancellationException);
    }

    public static m a(m mVar, d dVar, CancellationException cancellationException, int i10) {
        Object obj = (i10 & 1) != 0 ? mVar.f13606a : null;
        if ((i10 & 2) != 0) {
            dVar = mVar.f13607b;
        }
        d dVar2 = dVar;
        lh.l<Throwable, eh.d> lVar = (i10 & 4) != 0 ? mVar.f13608c : null;
        Object obj2 = (i10 & 8) != 0 ? mVar.d : null;
        Throwable th2 = cancellationException;
        if ((i10 & 16) != 0) {
            th2 = mVar.f13609e;
        }
        mVar.getClass();
        return new m(obj, dVar2, lVar, obj2, th2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.f.a(this.f13606a, mVar.f13606a) && kotlin.jvm.internal.f.a(this.f13607b, mVar.f13607b) && kotlin.jvm.internal.f.a(this.f13608c, mVar.f13608c) && kotlin.jvm.internal.f.a(this.d, mVar.d) && kotlin.jvm.internal.f.a(this.f13609e, mVar.f13609e);
    }

    public final int hashCode() {
        Object obj = this.f13606a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        d dVar = this.f13607b;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        lh.l<Throwable, eh.d> lVar = this.f13608c;
        int iHashCode3 = (iHashCode2 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th2 = this.f13609e;
        return iHashCode4 + (th2 != null ? th2.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f13606a + ", cancelHandler=" + this.f13607b + ", onCancellation=" + this.f13608c + ", idempotentResume=" + this.d + ", cancelCause=" + this.f13609e + ')';
    }
}
