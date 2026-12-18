package e5;

import a5.l;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.util.Pair;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f10566b = new String[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SQLiteDatabase f10567a;

    /* JADX INFO: renamed from: e5.a$a, reason: collision with other inner class name */
    public class C0104a implements SQLiteDatabase.CursorFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d5.d f10568a;

        public C0104a(d5.d dVar) {
            this.f10568a = dVar;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.f10568a.a(new d(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    public a(SQLiteDatabase sQLiteDatabase) {
        this.f10567a = sQLiteDatabase;
    }

    @Override // d5.a
    public final boolean F() {
        return this.f10567a.inTransaction();
    }

    @Override // d5.a
    public final boolean L() {
        return this.f10567a.isWriteAheadLoggingEnabled();
    }

    @Override // d5.a
    public final Cursor U(d5.d dVar) {
        return this.f10567a.rawQueryWithFactory(new C0104a(dVar), dVar.h(), f10566b, null);
    }

    public final Cursor a(String str) {
        return U(new l(str, (Object) null));
    }

    @Override // d5.a
    public final void c() {
        this.f10567a.beginTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f10567a.close();
    }

    @Override // d5.a
    public final List<Pair<String, String>> g() {
        return this.f10567a.getAttachedDbs();
    }

    @Override // d5.a
    public final void i(String str) {
        this.f10567a.execSQL(str);
    }

    @Override // d5.a
    public final boolean isOpen() {
        return this.f10567a.isOpen();
    }

    @Override // d5.a
    public final d5.e l(String str) {
        return new e(this.f10567a.compileStatement(str));
    }

    @Override // d5.a
    public final void t() {
        this.f10567a.setTransactionSuccessful();
    }

    @Override // d5.a
    public final void v(String str, Object[] objArr) {
        this.f10567a.execSQL(str, objArr);
    }

    @Override // d5.a
    public final void w() {
        this.f10567a.beginTransactionNonExclusive();
    }

    @Override // d5.a
    public final void z() {
        this.f10567a.endTransaction();
    }
}
