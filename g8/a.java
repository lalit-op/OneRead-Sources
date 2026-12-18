package g8;

import com.google.android.datatransport.Priority;
import yd.b0;

/* JADX INFO: loaded from: classes.dex */
public final class a<T> extends c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f11554a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f11555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Priority f11556c;

    /* JADX WARN: Multi-variable type inference failed */
    public a(b0 b0Var, Priority priority) {
        if (b0Var == 0) {
            throw new NullPointerException("Null payload");
        }
        this.f11555b = b0Var;
        if (priority == null) {
            throw new NullPointerException("Null priority");
        }
        this.f11556c = priority;
    }

    @Override // g8.c
    public final Integer a() {
        return this.f11554a;
    }

    @Override // g8.c
    public final T b() {
        return this.f11555b;
    }

    @Override // g8.c
    public final Priority c() {
        return this.f11556c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        Integer num = this.f11554a;
        if (num != null ? num.equals(cVar.a()) : cVar.a() == null) {
            if (this.f11555b.equals(cVar.b()) && this.f11556c.equals(cVar.c())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.f11554a;
        return (((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f11555b.hashCode()) * 1000003) ^ this.f11556c.hashCode();
    }

    public final String toString() {
        return "Event{code=" + this.f11554a + ", payload=" + this.f11555b + ", priority=" + this.f11556c + "}";
    }
}
