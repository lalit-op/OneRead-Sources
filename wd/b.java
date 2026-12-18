package wd;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final yd.b0 f18544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final File f18546c;

    public b(yd.b bVar, String str, File file) {
        this.f18544a = bVar;
        if (str == null) {
            throw new NullPointerException("Null sessionId");
        }
        this.f18545b = str;
        this.f18546c = file;
    }

    @Override // wd.z
    public final yd.b0 a() {
        return this.f18544a;
    }

    @Override // wd.z
    public final File b() {
        return this.f18546c;
    }

    @Override // wd.z
    public final String c() {
        return this.f18545b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f18544a.equals(zVar.a()) && this.f18545b.equals(zVar.c()) && this.f18546c.equals(zVar.b());
    }

    public final int hashCode() {
        return ((((this.f18544a.hashCode() ^ 1000003) * 1000003) ^ this.f18545b.hashCode()) * 1000003) ^ this.f18546c.hashCode();
    }

    public final String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f18544a + ", sessionId=" + this.f18545b + ", reportFile=" + this.f18546c + "}";
    }
}
