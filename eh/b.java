package eh;

import androidx.appcompat.widget.wps.fc.hssf.formula.eval.FunctionEval;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Comparable<b> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f10771e = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10772a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10773b = 7;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10774c = 10;
    public final int d;

    public b() {
        if (!(new ph.c(0, FunctionEval.FunctionID.EXTERNAL_FUNC).a(1) && new ph.c(0, FunctionEval.FunctionID.EXTERNAL_FUNC).a(7) && new ph.c(0, FunctionEval.FunctionID.EXTERNAL_FUNC).a(10))) {
            throw new IllegalArgumentException("Version components are out of range: 1.7.10".toString());
        }
        this.d = 67338;
    }

    @Override // java.lang.Comparable
    public final int compareTo(b bVar) {
        b other = bVar;
        f.f(other, "other");
        return this.d - other.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        b bVar = obj instanceof b ? (b) obj : null;
        return bVar != null && this.d == bVar.d;
    }

    public final int hashCode() {
        return this.d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f10772a);
        sb2.append('.');
        sb2.append(this.f10773b);
        sb2.append('.');
        sb2.append(this.f10774c);
        return sb2.toString();
    }
}
