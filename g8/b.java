package g8;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11557a;

    public b(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f11557a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f11557a.equals(((b) obj).f11557a);
    }

    public final int hashCode() {
        return this.f11557a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder("Encoding{name=\""), this.f11557a, "\"}");
    }
}
