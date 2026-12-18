package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f13615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final lh.l<Throwable, eh.d> f13616b;

    /* JADX WARN: Multi-variable type inference failed */
    public o(Object obj, lh.l<? super Throwable, eh.d> lVar) {
        this.f13615a = obj;
        this.f13616b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.jvm.internal.f.a(this.f13615a, oVar.f13615a) && kotlin.jvm.internal.f.a(this.f13616b, oVar.f13616b);
    }

    public final int hashCode() {
        Object obj = this.f13615a;
        return this.f13616b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.f13615a + ", onCancellation=" + this.f13616b + ')';
    }
}
