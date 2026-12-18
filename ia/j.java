package ia;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i[] f12546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12547b;

    public j(i... iVarArr) {
        this.f12546a = iVarArr;
        int length = iVarArr.length;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || j.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f12546a, ((j) obj).f12546a);
    }

    public final int hashCode() {
        if (this.f12547b == 0) {
            this.f12547b = 527 + Arrays.hashCode(this.f12546a);
        }
        return this.f12547b;
    }
}
