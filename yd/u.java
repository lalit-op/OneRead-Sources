package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends b0.e.d.AbstractC0234d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19549a;

    public u(String str) {
        this.f19549a = str;
    }

    @Override // yd.b0.e.d.AbstractC0234d
    public final String a() {
        return this.f19549a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b0.e.d.AbstractC0234d) {
            return this.f19549a.equals(((b0.e.d.AbstractC0234d) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f19549a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder("Log{content="), this.f19549a, "}");
    }
}
