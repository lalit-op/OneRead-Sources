package e5;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d5.b.a f10571c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f10572e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f10573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10574g;

    public static class a extends SQLiteOpenHelper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final e5.a[] f10575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final d5.b.a f10576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f10577c;

        /* JADX INFO: renamed from: e5.b$a$a, reason: collision with other inner class name */
        public class C0105a implements DatabaseErrorHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ d5.b.a f10578a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ e5.a[] f10579b;

            public C0105a(d5.b.a aVar, e5.a[] aVarArr) {
                this.f10578a = aVar;
                this.f10579b = aVarArr;
            }

            /* JADX WARN: Code duplicated, block: B:9:0x0010  */
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                e5.a[] aVarArr = this.f10579b;
                e5.a aVar = aVarArr[0];
                if (aVar == null) {
                    aVarArr[0] = new e5.a(sQLiteDatabase);
                } else {
                    if (!(aVar.f10567a == sQLiteDatabase)) {
                        aVarArr[0] = new e5.a(sQLiteDatabase);
                    }
                }
                e5.a aVar2 = aVarArr[0];
                this.f10578a.getClass();
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + aVar2.f10567a.getPath());
                boolean zIsOpen = aVar2.isOpen();
                SQLiteDatabase sQLiteDatabase2 = aVar2.f10567a;
                if (zIsOpen) {
                    List<Pair<String, String>> listG = null;
                    try {
                        try {
                            listG = aVar2.g();
                        } finally {
                            if (listG != null) {
                                Iterator<Pair<String, String>> it = listG.iterator();
                                while (it.hasNext()) {
                                    d5.b.a.a((String) it.next().second);
                                }
                            } else {
                                d5.b.a.a(sQLiteDatabase2.getPath());
                            }
                        }
                    } catch (SQLiteException unused) {
                    }
                    try {
                        aVar2.close();
                    } catch (IOException unused2) {
                    }
                }
            }
        }

        public a(Context context, String str, e5.a[] aVarArr, d5.b.a aVar) {
            super(context, str, null, aVar.f10220a, new C0105a(aVar, aVarArr));
            this.f10576b = aVar;
            this.f10575a = aVarArr;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0010  */
        public final e5.a a(SQLiteDatabase sQLiteDatabase) {
            e5.a[] aVarArr = this.f10575a;
            e5.a aVar = aVarArr[0];
            if (aVar == null) {
                aVarArr[0] = new e5.a(sQLiteDatabase);
            } else {
                if (!(aVar.f10567a == sQLiteDatabase)) {
                    aVarArr[0] = new e5.a(sQLiteDatabase);
                }
            }
            return aVarArr[0];
        }

        public final synchronized d5.a b() {
            this.f10577c = false;
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (!this.f10577c) {
                return a(writableDatabase);
            }
            close();
            return b();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public final synchronized void close() {
            super.close();
            this.f10575a[0] = null;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
            a(sQLiteDatabase);
            this.f10576b.b();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onCreate(SQLiteDatabase sQLiteDatabase) {
            this.f10576b.c(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            this.f10577c = true;
            this.f10576b.d(a(sQLiteDatabase), i10, i11);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onOpen(SQLiteDatabase sQLiteDatabase) {
            if (this.f10577c) {
                return;
            }
            this.f10576b.e(a(sQLiteDatabase));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
            this.f10577c = true;
            this.f10576b.f(a(sQLiteDatabase), i10, i11);
        }
    }

    public b(Context context, String str, d5.b.a aVar, boolean z10) {
        this.f10569a = context;
        this.f10570b = str;
        this.f10571c = aVar;
        this.d = z10;
    }

    public final a a() {
        a aVar;
        synchronized (this.f10572e) {
            if (this.f10573f == null) {
                e5.a[] aVarArr = new e5.a[1];
                if (Build.VERSION.SDK_INT < 23 || this.f10570b == null || !this.d) {
                    this.f10573f = new a(this.f10569a, this.f10570b, aVarArr, this.f10571c);
                } else {
                    this.f10573f = new a(this.f10569a, new File(this.f10569a.getNoBackupFilesDir(), this.f10570b).getAbsolutePath(), aVarArr, this.f10571c);
                }
                this.f10573f.setWriteAheadLoggingEnabled(this.f10574g);
            }
            aVar = this.f10573f;
        }
        return aVar;
    }

    @Override // d5.b, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        a().close();
    }

    @Override // d5.b
    public final String getDatabaseName() {
        return this.f10570b;
    }

    @Override // d5.b
    public final void setWriteAheadLoggingEnabled(boolean z10) {
        synchronized (this.f10572e) {
            a aVar = this.f10573f;
            if (aVar != null) {
                aVar.setWriteAheadLoggingEnabled(z10);
            }
            this.f10574g = z10;
        }
    }

    @Override // d5.b
    public final d5.a y() {
        return a().b();
    }
}
