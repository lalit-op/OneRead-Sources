package yd;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends b0.e.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19556a;

    public w(String str) {
        this.f19556a = str;
    }

    @Override // yd.b0.e.f
    public final String a() {
        return this.f19556a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b0.e.f) {
            return this.f19556a.equals(((b0.e.f) obj).a());
        }
        return false;
    }

    public final int hashCode() {
        return this.f19556a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder("User{identifier="), this.f19556a, "}");
    }
}
