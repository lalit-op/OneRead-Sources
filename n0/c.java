package n0;

import java.io.File;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Comparable<c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f14650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14652c;

    public c() {
        this(null, 7);
    }

    public c(File file, int i10) {
        this.f14650a = (i10 & 1) != 0 ? null : file;
        this.f14651b = 0;
        this.f14652c = 0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(c cVar) {
        c other = cVar;
        f.f(other, "other");
        int i10 = this.f14651b;
        int i11 = other.f14651b;
        return i10 == i11 ? other.f14652c - this.f14652c : i11 - i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return f.a(this.f14650a, cVar.f14650a) && this.f14651b == cVar.f14651b && this.f14652c == cVar.f14652c;
    }

    public final int hashCode() {
        File file = this.f14650a;
        return ((((file == null ? 0 : file.hashCode()) * 31) + this.f14651b) * 31) + this.f14652c;
    }

    public final String toString() {
        return "ObserverDirModel(file=" + this.f14650a + ", appSupportFileCount=" + this.f14651b + ", appCanOpenFileCount=" + this.f14652c + ')';
    }
}
