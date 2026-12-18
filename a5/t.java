package a5;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class t implements d5.b, h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.room.a f158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f159b;

    public final void a(File file) {
        throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
    }

    public final void b(boolean z10) {
        getDatabaseName();
        throw null;
    }

    @Override // d5.b, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        throw null;
    }

    @Override // d5.b
    public final String getDatabaseName() {
        throw null;
    }

    @Override // a5.h
    public final d5.b getDelegate() {
        return null;
    }

    @Override // d5.b
    public final void setWriteAheadLoggingEnabled(boolean z10) {
        throw null;
    }

    @Override // d5.b
    public final synchronized d5.a y() {
        if (!this.f159b) {
            b(true);
            this.f159b = true;
        }
        throw null;
    }
}
