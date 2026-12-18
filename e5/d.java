package e5;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: loaded from: classes.dex */
public class d implements d5.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteProgram f10580a;

    public d(SQLiteProgram sQLiteProgram) {
        this.f10580a = sQLiteProgram;
    }

    @Override // d5.c
    public final void C(double d, int i10) {
        this.f10580a.bindDouble(i10, d);
    }

    @Override // d5.c
    public final void E(int i10) {
        this.f10580a.bindNull(i10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f10580a.close();
    }

    @Override // d5.c
    public final void j(int i10, String str) {
        this.f10580a.bindString(i10, str);
    }

    @Override // d5.c
    public final void s(int i10, long j10) {
        this.f10580a.bindLong(i10, j10);
    }

    @Override // d5.c
    public final void x(int i10, byte[] bArr) {
        this.f10580a.bindBlob(i10, bArr);
    }
}
