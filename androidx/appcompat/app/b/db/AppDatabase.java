package androidx.appcompat.app.b.db;

import android.content.Context;
import androidx.room.RoomDatabase;
import d0.g;
import d0.i;
import d0.k;
import d0.m;
import kotlin.jvm.internal.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class AppDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile AppDatabase f1667l;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final e f1666k = new e();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f1668m = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final b f1669n = new b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final c f1670o = new c();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d f1671p = new d();

    public static final class a extends b5.a {
        public a() {
            super(3, 4);
        }

        @Override // b5.a
        public final void a(e5.a database) {
            f.f(database, "database");
            database.i("CREATE TABLE t_cfom (id INTEGER NOT NULL DEFAULT 0, filePath TEXT NOT NULL DEFAULT \"\",  fileCount INTEGER NOT NULL DEFAULT 0, bl_1 INTEGER NOT NULL DEFAULT 0, bl_2 INTEGER NOT NULL DEFAULT 0, bs_1 TEXT NOT NULL DEFAULT \"\", bs_2 TEXT NOT NULL DEFAULT \"\", PRIMARY KEY(id))");
        }
    }

    public static final class b extends b5.a {
        public b() {
            super(4, 5);
        }

        @Override // b5.a
        public final void a(e5.a database) {
            f.f(database, "database");
            database.i("CREATE TABLE t_ufpm (id INTEGER NOT NULL DEFAULT 0, filePath TEXT NOT NULL DEFAULT \"\",  bl_1 INTEGER NOT NULL DEFAULT 0, bl_2 INTEGER NOT NULL DEFAULT 0, bs_1 TEXT NOT NULL DEFAULT \"\", bs_2 TEXT NOT NULL DEFAULT \"\", PRIMARY KEY(id))");
        }
    }

    public static final class c extends b5.a {
        public c() {
            super(5, 6);
        }

        @Override // b5.a
        public final void a(e5.a database) {
            f.f(database, "database");
            database.i("CREATE TABLE t_spfm (id INTEGER NOT NULL DEFAULT 0, filePath TEXT NOT NULL DEFAULT \"\",  currentPage INTEGER NOT NULL DEFAULT 0, updateTimestamp INTEGER NOT NULL DEFAULT 0, bl_1 INTEGER NOT NULL DEFAULT 0, bl_2 INTEGER NOT NULL DEFAULT 0, bs_1 TEXT NOT NULL DEFAULT \"\", bs_2 TEXT NOT NULL DEFAULT \"\", PRIMARY KEY(id))");
        }
    }

    public static final class d extends b5.a {
        public d() {
            super(6, 7);
        }

        @Override // b5.a
        public final void a(e5.a database) {
            f.f(database, "database");
            database.i("CREATE TABLE t_rcfm (id INTEGER NOT NULL DEFAULT 0, modifiedTimestamp INTEGER NOT NULL DEFAULT 0, fileName TEXT NOT NULL DEFAULT \"\", filePath TEXT NOT NULL DEFAULT \"\", fileLength INTEGER NOT NULL DEFAULT 0, recentOpenTimestamp INTEGER NOT NULL DEFAULT 0, favoriteTimestamp INTEGER NOT NULL DEFAULT 0, pwdState INTEGER NOT NULL DEFAULT 0, recycleTimestamp INTEGER NOT NULL DEFAULT 0, recyclePath TEXT NOT NULL DEFAULT \"\", bi_1 INTEGER NOT NULL DEFAULT 0, bi_2 INTEGER NOT NULL DEFAULT 0, bl_1 INTEGER NOT NULL DEFAULT 0, bl_2 INTEGER NOT NULL DEFAULT 0, bs_1 TEXT NOT NULL DEFAULT \"\", bs_2 TEXT NOT NULL DEFAULT \"\", PRIMARY KEY(id))");
        }
    }

    public static final class e {
        public final AppDatabase a(Context context) {
            f.f(context, "context");
            AppDatabase appDatabase = AppDatabase.f1667l;
            if (appDatabase == null) {
                synchronized (this) {
                    appDatabase = AppDatabase.f1667l;
                    if (appDatabase == null) {
                        RoomDatabase.a aVarA = androidx.room.b.a(context.getApplicationContext(), "data_db", AppDatabase.class);
                        aVarA.a(AppDatabase.f1668m);
                        aVarA.a(AppDatabase.f1669n);
                        aVarA.a(AppDatabase.f1670o);
                        aVarA.a(AppDatabase.f1671p);
                        aVarA.f4187j = false;
                        aVarA.f4188k = true;
                        AppDatabase appDatabase2 = (AppDatabase) aVarA.b();
                        AppDatabase.f1667l = appDatabase2;
                        appDatabase = appDatabase2;
                    }
                }
            }
            return appDatabase;
        }
    }

    public abstract d0.a l();

    public abstract d0.c m();

    public abstract d0.e n();

    public abstract g o();

    public abstract i p();

    public abstract k q();

    public abstract m r();
}
