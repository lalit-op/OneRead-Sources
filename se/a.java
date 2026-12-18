package se;

import javax.annotation.Nonnull;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16075b;

    public a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f16074a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f16075b = str2;
    }

    @Override // se.d
    @Nonnull
    public final String a() {
        return this.f16074a;
    }

    @Override // se.d
    @Nonnull
    public final String b() {
        return this.f16075b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f16074a.equals(dVar.a()) && this.f16075b.equals(dVar.b());
    }

    public final int hashCode() {
        return ((this.f16074a.hashCode() ^ 1000003) * 1000003) ^ this.f16075b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LibraryVersion{libraryName=");
        sb2.append(this.f16074a);
        sb2.append(", version=");
        return alldocumentreader.office.viewer.filereader.utils.d.e(sb2, this.f16075b, "}");
    }
}
