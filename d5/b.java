package d5;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.Closeable;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public interface b extends Closeable {

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10220a;

        public a(int i10) {
            this.f10220a = i10;
        }

        public static void a(String str) {
            if (str.equalsIgnoreCase(":memory:") || str.trim().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: ".concat(str));
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception e4) {
                Log.w("SupportSQLite", "delete failed: ", e4);
            }
        }

        public abstract void b();

        public abstract void c(e5.a aVar);

        public abstract void d(e5.a aVar, int i10, int i11);

        public abstract void e(e5.a aVar);

        public abstract void f(e5.a aVar, int i10, int i11);
    }

    /* JADX INFO: renamed from: d5.b$b, reason: collision with other inner class name */
    public static class C0097b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f10221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f10222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f10223c;
        public final boolean d;

        public C0097b(Context context, String str, a aVar, boolean z10) {
            this.f10221a = context;
            this.f10222b = str;
            this.f10223c = aVar;
            this.d = z10;
        }
    }

    public interface c {
        b a(C0097b c0097b);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z10);

    d5.a y();
}
