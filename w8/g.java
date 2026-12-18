package w8;

import a.j;
import android.text.TextUtils;
import com.google.android.exoplayer2.j0;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f17605b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f17606c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f17607e;

    public g(String str, j0 j0Var, j0 j0Var2, int i10, int i11) {
        ka.a.c(i10 == 0 || i11 == 0);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.f17604a = str;
        j0Var.getClass();
        this.f17605b = j0Var;
        j0Var2.getClass();
        this.f17606c = j0Var2;
        this.d = i10;
        this.f17607e = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return this.d == gVar.d && this.f17607e == gVar.f17607e && this.f17604a.equals(gVar.f17604a) && this.f17605b.equals(gVar.f17605b) && this.f17606c.equals(gVar.f17606c);
    }

    public final int hashCode() {
        return this.f17606c.hashCode() + ((this.f17605b.hashCode() + j.g(this.f17604a, (((this.d + 527) * 31) + this.f17607e) * 31, 31)) * 31);
    }
}
