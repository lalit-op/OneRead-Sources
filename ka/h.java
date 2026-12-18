package ka;

import android.util.SparseBooleanArray;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseBooleanArray f13386a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseBooleanArray f13387a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f13388b;

        public final void a(int i10) {
            ka.a.e(!this.f13388b);
            this.f13387a.append(i10, true);
        }

        public final h b() {
            ka.a.e(!this.f13388b);
            this.f13388b = true;
            return new h(this.f13387a);
        }
    }

    public h(SparseBooleanArray sparseBooleanArray) {
        this.f13386a = sparseBooleanArray;
    }

    public final int a(int i10) {
        ka.a.d(i10, b());
        return this.f13386a.keyAt(i10);
    }

    public final int b() {
        return this.f13386a.size();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (z.f13456a >= 24) {
            return this.f13386a.equals(hVar.f13386a);
        }
        if (b() != hVar.b()) {
            return false;
        }
        for (int i10 = 0; i10 < b(); i10++) {
            if (a(i10) != hVar.a(i10)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        if (z.f13456a >= 24) {
            return this.f13386a.hashCode();
        }
        int iB = b();
        for (int i10 = 0; i10 < b(); i10++) {
            iB = (iB * 31) + a(i10);
        }
        return iB;
    }
}
