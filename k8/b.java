package k8;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s8.a f13353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s8.a f13354c;
    public final String d;

    public b(Context context, s8.a aVar, s8.a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f13352a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f13353b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f13354c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.d = str;
    }

    @Override // k8.f
    public final Context a() {
        return this.f13352a;
    }

    @Override // k8.f
    public final String b() {
        return this.d;
    }

    @Override // k8.f
    public final s8.a c() {
        return this.f13354c;
    }

    @Override // k8.f
    public final s8.a d() {
        return this.f13353b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f13352a.equals(fVar.a()) && this.f13353b.equals(fVar.d()) && this.f13354c.equals(fVar.c()) && this.d.equals(fVar.b());
    }

    public final int hashCode() {
        return ((((((this.f13352a.hashCode() ^ 1000003) * 1000003) ^ this.f13353b.hashCode()) * 1000003) ^ this.f13354c.hashCode()) * 1000003) ^ this.d.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CreationContext{applicationContext=");
        sb2.append(this.f13352a);
        sb2.append(", wallClock=");
        sb2.append(this.f13353b);
        sb2.append(", monotonicClock=");
        sb2.append(this.f13354c);
        sb2.append(", backendName=");
        return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, this.d, "}");
    }
}
