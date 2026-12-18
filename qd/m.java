package qd;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r<?> f15622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f15624c;

    public m(int i10, int i11, Class cls) {
        this((r<?>) r.a(cls), i10, i11);
    }

    public m(r<?> rVar, int i10, int i11) {
        this.f15622a = rVar;
        this.f15623b = i10;
        this.f15624c = i11;
    }

    public static m a(Class<?> cls) {
        return new m(1, 0, cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f15622a.equals(mVar.f15622a) && this.f15623b == mVar.f15623b && this.f15624c == mVar.f15624c;
    }

    public final int hashCode() {
        return ((((this.f15622a.hashCode() ^ 1000003) * 1000003) ^ this.f15623b) * 1000003) ^ this.f15624c;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder("Dependency{anInterface=");
        sb2.append(this.f15622a);
        sb2.append(", type=");
        int i10 = this.f15623b;
        if (i10 == 1) {
            str = "required";
        } else {
            str = i10 == 0 ? "optional" : "set";
        }
        sb2.append(str);
        sb2.append(", injection=");
        int i11 = this.f15624c;
        if (i11 == 0) {
            str2 = "direct";
        } else if (i11 == 1) {
            str2 = "provider";
        } else {
            if (i11 != 2) {
                throw new AssertionError(alldocumentreader.office.viewer.filereader.utils.d.b("Unsupported injection: ", i11));
            }
            str2 = "deferred";
        }
        return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, str2, "}");
    }
}
