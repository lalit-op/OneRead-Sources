package androidx.appcompat.app.b.db;

import a5.m;
import android.content.Context;
import androidx.room.RoomDatabase;
import androidx.room.c;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import d0.b;
import d0.d;
import d0.e;
import d0.f;
import d0.g;
import d0.h;
import d0.i;
import d0.j;
import d0.k;
import d0.l;
import d0.n;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class AppDatabase_Impl extends AppDatabase {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile f f1672q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile h f1673r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile b f1674s;
    public volatile d t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public volatile n f1675u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile l f1676v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public volatile j f1677w;

    public class a extends c.a {
        public a() {
            super(7);
        }

        @Override // androidx.room.c.a
        public final void a(e5.a aVar) {
            aVar.i("CREATE TABLE IF NOT EXISTS `t_ffm` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `favoriteTimestamp` INTEGER NOT NULL, `recentOpenTimestamp` INTEGER NOT NULL, `modifiedTimestamp` INTEGER NOT NULL, `fileName` TEXT NOT NULL, `filePath` TEXT NOT NULL, `fileLength` INTEGER NOT NULL, `bl_1` INTEGER NOT NULL, `bl_2` INTEGER NOT NULL, `bs_1` TEXT NOT NULL, `bs_2` TEXT NOT NULL)");
            aVar.i("CREATE TABLE IF NOT EXISTS `t_rfm` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `favoriteTimestamp` INTEGER NOT NULL, `recentOpenTimestamp` INTEGER NOT NULL, `modifiedTimestamp` INTEGER NOT NULL, `fileName` TEXT NOT NULL, `filePath` TEXT NOT NULL, `fileLength` INTEGER NOT NULL, `bl_1` INTEGER NOT NULL, `bl_2` INTEGER NOT NULL, `bs_1` TEXT NOT NULL, `bs_2` TEXT NOT NULL)");
            aVar.i("CREATE TABLE IF NOT EXISTS `t_cfm` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `modifiedTimestamp` INTEGER NOT NULL, `fileName` TEXT NOT NULL, `filePath` TEXT NOT NULL, `fileLength` INTEGER NOT NULL, `bl_1` INTEGER NOT NULL, `bl_2` INTEGER NOT NULL, `bs_1` TEXT NOT NULL, `bs_2` TEXT NOT NULL)");
            aVar.i("CREATE TABLE IF NOT EXISTS `t_cfom` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `filePath` TEXT NOT NULL, `fileCount` INTEGER NOT NULL, `bl_1` INTEGER NOT NULL, `bl_2` INTEGER NOT NULL, `bs_1` TEXT NOT NULL, `bs_2` TEXT NOT NULL)");
            aVar.i("CREATE TABLE IF NOT EXISTS `t_ufpm` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `filePath` TEXT NOT NULL, `bl_1` INTEGER NOT NULL, `bl_2` INTEGER NOT NULL, `bs_1` TEXT NOT NULL, `bs_2` TEXT NOT NULL)");
            aVar.i("CREATE TABLE IF NOT EXISTS `t_spfm` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `filePath` TEXT NOT NULL, `currentPage` INTEGER NOT NULL, `updateTimestamp` INTEGER NOT NULL, `bl_1` INTEGER NOT NULL, `bl_2` INTEGER NOT NULL, `bs_1` TEXT NOT NULL, `bs_2` TEXT NOT NULL)");
            aVar.i("CREATE TABLE IF NOT EXISTS `t_rcfm` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `modifiedTimestamp` INTEGER NOT NULL, `fileName` TEXT NOT NULL, `filePath` TEXT NOT NULL, `fileLength` INTEGER NOT NULL, `recentOpenTimestamp` INTEGER NOT NULL, `favoriteTimestamp` INTEGER NOT NULL, `pwdState` INTEGER NOT NULL, `recycleTimestamp` INTEGER NOT NULL, `recyclePath` TEXT NOT NULL, `bi_1` INTEGER NOT NULL, `bi_2` INTEGER NOT NULL, `bl_1` INTEGER NOT NULL, `bl_2` INTEGER NOT NULL, `bs_1` TEXT NOT NULL, `bs_2` TEXT NOT NULL)");
            aVar.i("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            aVar.i("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '4db550d219f3b4c641837b235f132674')");
        }

        @Override // androidx.room.c.a
        public final void b(e5.a aVar) {
            aVar.i("DROP TABLE IF EXISTS `t_ffm`");
            aVar.i("DROP TABLE IF EXISTS `t_rfm`");
            aVar.i("DROP TABLE IF EXISTS `t_cfm`");
            aVar.i("DROP TABLE IF EXISTS `t_cfom`");
            aVar.i("DROP TABLE IF EXISTS `t_ufpm`");
            aVar.i("DROP TABLE IF EXISTS `t_spfm`");
            aVar.i("DROP TABLE IF EXISTS `t_rcfm`");
            AppDatabase_Impl appDatabase_Impl = AppDatabase_Impl.this;
            List<RoomDatabase.b> list = appDatabase_Impl.f4174g;
            if (list != null) {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    appDatabase_Impl.f4174g.get(i10).getClass();
                }
            }
        }

        @Override // androidx.room.c.a
        public final void c() {
            AppDatabase_Impl appDatabase_Impl = AppDatabase_Impl.this;
            List<RoomDatabase.b> list = appDatabase_Impl.f4174g;
            if (list != null) {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    appDatabase_Impl.f4174g.get(i10).getClass();
                }
            }
        }

        @Override // androidx.room.c.a
        public final void d(e5.a aVar) {
            AppDatabase_Impl.this.f4169a = aVar;
            AppDatabase_Impl.this.h(aVar);
            List<RoomDatabase.b> list = AppDatabase_Impl.this.f4174g;
            if (list != null) {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    AppDatabase_Impl.this.f4174g.get(i10).a(aVar);
                }
            }
        }

        @Override // androidx.room.c.a
        public final void e() {
        }

        @Override // androidx.room.c.a
        public final void f(e5.a aVar) {
            c5.c.a(aVar);
        }

        @Override // androidx.room.c.a
        public final c.b g(e5.a aVar) {
            HashMap map = new HashMap(11);
            map.put(FacebookMediationAdapter.KEY_ID, new c5.d.a(1, FacebookMediationAdapter.KEY_ID, "INTEGER", null, true, 1));
            map.put("favoriteTimestamp", new c5.d.a(0, "favoriteTimestamp", "INTEGER", null, true, 1));
            map.put("recentOpenTimestamp", new c5.d.a(0, "recentOpenTimestamp", "INTEGER", null, true, 1));
            map.put("modifiedTimestamp", new c5.d.a(0, "modifiedTimestamp", "INTEGER", null, true, 1));
            map.put("fileName", new c5.d.a(0, "fileName", "TEXT", null, true, 1));
            map.put("filePath", new c5.d.a(0, "filePath", "TEXT", null, true, 1));
            map.put("fileLength", new c5.d.a(0, "fileLength", "INTEGER", null, true, 1));
            map.put("bl_1", new c5.d.a(0, "bl_1", "INTEGER", null, true, 1));
            map.put("bl_2", new c5.d.a(0, "bl_2", "INTEGER", null, true, 1));
            map.put("bs_1", new c5.d.a(0, "bs_1", "TEXT", null, true, 1));
            map.put("bs_2", new c5.d.a(0, "bs_2", "TEXT", null, true, 1));
            c5.d dVar = new c5.d("t_ffm", map, new HashSet(0), new HashSet(0));
            c5.d dVarA = c5.d.a(aVar, "t_ffm");
            if (!dVar.equals(dVarA)) {
                return new c.b(false, "t_ffm(androidx.appcompat.app.b.model.FavoriteFileModel).\n Expected:\n" + dVar + "\n Found:\n" + dVarA);
            }
            HashMap map2 = new HashMap(11);
            map2.put(FacebookMediationAdapter.KEY_ID, new c5.d.a(1, FacebookMediationAdapter.KEY_ID, "INTEGER", null, true, 1));
            map2.put("favoriteTimestamp", new c5.d.a(0, "favoriteTimestamp", "INTEGER", null, true, 1));
            map2.put("recentOpenTimestamp", new c5.d.a(0, "recentOpenTimestamp", "INTEGER", null, true, 1));
            map2.put("modifiedTimestamp", new c5.d.a(0, "modifiedTimestamp", "INTEGER", null, true, 1));
            map2.put("fileName", new c5.d.a(0, "fileName", "TEXT", null, true, 1));
            map2.put("filePath", new c5.d.a(0, "filePath", "TEXT", null, true, 1));
            map2.put("fileLength", new c5.d.a(0, "fileLength", "INTEGER", null, true, 1));
            map2.put("bl_1", new c5.d.a(0, "bl_1", "INTEGER", null, true, 1));
            map2.put("bl_2", new c5.d.a(0, "bl_2", "INTEGER", null, true, 1));
            map2.put("bs_1", new c5.d.a(0, "bs_1", "TEXT", null, true, 1));
            map2.put("bs_2", new c5.d.a(0, "bs_2", "TEXT", null, true, 1));
            c5.d dVar2 = new c5.d("t_rfm", map2, new HashSet(0), new HashSet(0));
            c5.d dVarA2 = c5.d.a(aVar, "t_rfm");
            if (!dVar2.equals(dVarA2)) {
                return new c.b(false, "t_rfm(androidx.appcompat.app.b.model.RecentFileModel).\n Expected:\n" + dVar2 + "\n Found:\n" + dVarA2);
            }
            HashMap map3 = new HashMap(9);
            map3.put(FacebookMediationAdapter.KEY_ID, new c5.d.a(1, FacebookMediationAdapter.KEY_ID, "INTEGER", null, true, 1));
            map3.put("modifiedTimestamp", new c5.d.a(0, "modifiedTimestamp", "INTEGER", null, true, 1));
            map3.put("fileName", new c5.d.a(0, "fileName", "TEXT", null, true, 1));
            map3.put("filePath", new c5.d.a(0, "filePath", "TEXT", null, true, 1));
            map3.put("fileLength", new c5.d.a(0, "fileLength", "INTEGER", null, true, 1));
            map3.put("bl_1", new c5.d.a(0, "bl_1", "INTEGER", null, true, 1));
            map3.put("bl_2", new c5.d.a(0, "bl_2", "INTEGER", null, true, 1));
            map3.put("bs_1", new c5.d.a(0, "bs_1", "TEXT", null, true, 1));
            map3.put("bs_2", new c5.d.a(0, "bs_2", "TEXT", null, true, 1));
            c5.d dVar3 = new c5.d("t_cfm", map3, new HashSet(0), new HashSet(0));
            c5.d dVarA3 = c5.d.a(aVar, "t_cfm");
            if (!dVar3.equals(dVarA3)) {
                return new c.b(false, "t_cfm(androidx.appcompat.app.b.model.CacheFileModel).\n Expected:\n" + dVar3 + "\n Found:\n" + dVarA3);
            }
            HashMap map4 = new HashMap(7);
            map4.put(FacebookMediationAdapter.KEY_ID, new c5.d.a(1, FacebookMediationAdapter.KEY_ID, "INTEGER", null, true, 1));
            map4.put("filePath", new c5.d.a(0, "filePath", "TEXT", null, true, 1));
            map4.put("fileCount", new c5.d.a(0, "fileCount", "INTEGER", null, true, 1));
            map4.put("bl_1", new c5.d.a(0, "bl_1", "INTEGER", null, true, 1));
            map4.put("bl_2", new c5.d.a(0, "bl_2", "INTEGER", null, true, 1));
            map4.put("bs_1", new c5.d.a(0, "bs_1", "TEXT", null, true, 1));
            map4.put("bs_2", new c5.d.a(0, "bs_2", "TEXT", null, true, 1));
            c5.d dVar4 = new c5.d("t_cfom", map4, new HashSet(0), new HashSet(0));
            c5.d dVarA4 = c5.d.a(aVar, "t_cfom");
            if (!dVar4.equals(dVarA4)) {
                return new c.b(false, "t_cfom(androidx.appcompat.app.b.model.CacheFolderModel).\n Expected:\n" + dVar4 + "\n Found:\n" + dVarA4);
            }
            HashMap map5 = new HashMap(6);
            map5.put(FacebookMediationAdapter.KEY_ID, new c5.d.a(1, FacebookMediationAdapter.KEY_ID, "INTEGER", null, true, 1));
            map5.put("filePath", new c5.d.a(0, "filePath", "TEXT", null, true, 1));
            map5.put("bl_1", new c5.d.a(0, "bl_1", "INTEGER", null, true, 1));
            map5.put("bl_2", new c5.d.a(0, "bl_2", "INTEGER", null, true, 1));
            map5.put("bs_1", new c5.d.a(0, "bs_1", "TEXT", null, true, 1));
            map5.put("bs_2", new c5.d.a(0, "bs_2", "TEXT", null, true, 1));
            c5.d dVar5 = new c5.d("t_ufpm", map5, new HashSet(0), new HashSet(0));
            c5.d dVarA5 = c5.d.a(aVar, "t_ufpm");
            if (!dVar5.equals(dVarA5)) {
                return new c.b(false, "t_ufpm(androidx.appcompat.app.b.model.UpLoadFilePathModel).\n Expected:\n" + dVar5 + "\n Found:\n" + dVarA5);
            }
            HashMap map6 = new HashMap(8);
            map6.put(FacebookMediationAdapter.KEY_ID, new c5.d.a(1, FacebookMediationAdapter.KEY_ID, "INTEGER", null, true, 1));
            map6.put("filePath", new c5.d.a(0, "filePath", "TEXT", null, true, 1));
            map6.put("currentPage", new c5.d.a(0, "currentPage", "INTEGER", null, true, 1));
            map6.put("updateTimestamp", new c5.d.a(0, "updateTimestamp", "INTEGER", null, true, 1));
            map6.put("bl_1", new c5.d.a(0, "bl_1", "INTEGER", null, true, 1));
            map6.put("bl_2", new c5.d.a(0, "bl_2", "INTEGER", null, true, 1));
            map6.put("bs_1", new c5.d.a(0, "bs_1", "TEXT", null, true, 1));
            map6.put("bs_2", new c5.d.a(0, "bs_2", "TEXT", null, true, 1));
            c5.d dVar6 = new c5.d("t_spfm", map6, new HashSet(0), new HashSet(0));
            c5.d dVarA6 = c5.d.a(aVar, "t_spfm");
            if (!dVar6.equals(dVarA6)) {
                return new c.b(false, "t_spfm(androidx.appcompat.app.b.model.SavePageFileModel).\n Expected:\n" + dVar6 + "\n Found:\n" + dVarA6);
            }
            HashMap map7 = new HashMap(16);
            map7.put(FacebookMediationAdapter.KEY_ID, new c5.d.a(1, FacebookMediationAdapter.KEY_ID, "INTEGER", null, true, 1));
            map7.put("modifiedTimestamp", new c5.d.a(0, "modifiedTimestamp", "INTEGER", null, true, 1));
            map7.put("fileName", new c5.d.a(0, "fileName", "TEXT", null, true, 1));
            map7.put("filePath", new c5.d.a(0, "filePath", "TEXT", null, true, 1));
            map7.put("fileLength", new c5.d.a(0, "fileLength", "INTEGER", null, true, 1));
            map7.put("recentOpenTimestamp", new c5.d.a(0, "recentOpenTimestamp", "INTEGER", null, true, 1));
            map7.put("favoriteTimestamp", new c5.d.a(0, "favoriteTimestamp", "INTEGER", null, true, 1));
            map7.put("pwdState", new c5.d.a(0, "pwdState", "INTEGER", null, true, 1));
            map7.put("recycleTimestamp", new c5.d.a(0, "recycleTimestamp", "INTEGER", null, true, 1));
            map7.put("recyclePath", new c5.d.a(0, "recyclePath", "TEXT", null, true, 1));
            map7.put("bi_1", new c5.d.a(0, "bi_1", "INTEGER", null, true, 1));
            map7.put("bi_2", new c5.d.a(0, "bi_2", "INTEGER", null, true, 1));
            map7.put("bl_1", new c5.d.a(0, "bl_1", "INTEGER", null, true, 1));
            map7.put("bl_2", new c5.d.a(0, "bl_2", "INTEGER", null, true, 1));
            map7.put("bs_1", new c5.d.a(0, "bs_1", "TEXT", null, true, 1));
            map7.put("bs_2", new c5.d.a(0, "bs_2", "TEXT", null, true, 1));
            c5.d dVar7 = new c5.d("t_rcfm", map7, new HashSet(0), new HashSet(0));
            c5.d dVarA7 = c5.d.a(aVar, "t_rcfm");
            if (dVar7.equals(dVarA7)) {
                return new c.b(true, null);
            }
            return new c.b(false, "t_rcfm(androidx.appcompat.app.b.model.RecycleFileModel).\n Expected:\n" + dVar7 + "\n Found:\n" + dVarA7);
        }
    }

    @Override // androidx.room.RoomDatabase
    public final m d() {
        return new m(this, new HashMap(0), new HashMap(0), "t_ffm", "t_rfm", "t_cfm", "t_cfom", "t_ufpm", "t_spfm", "t_rcfm");
    }

    @Override // androidx.room.RoomDatabase
    public final d5.b e(androidx.room.a aVar) {
        c cVar = new c(aVar, new a(), "4db550d219f3b4c641837b235f132674", "a54b1624bf86fcf10d897ac9b8bf6a86");
        Context context = aVar.f4193b;
        if (context == null) {
            throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
        }
        return aVar.f4192a.a(new d5.b.C0097b(context, aVar.f4194c, cVar, false));
    }

    @Override // androidx.room.RoomDatabase
    public final Map<Class<?>, List<Class<?>>> f() {
        HashMap map = new HashMap();
        map.put(e.class, Collections.emptyList());
        map.put(g.class, Collections.emptyList());
        map.put(d0.a.class, Collections.emptyList());
        map.put(d0.c.class, Collections.emptyList());
        map.put(d0.m.class, Collections.emptyList());
        map.put(k.class, Collections.emptyList());
        map.put(i.class, Collections.emptyList());
        return map;
    }

    @Override // androidx.appcompat.app.b.db.AppDatabase
    public final d0.a l() {
        b bVar;
        if (this.f1674s != null) {
            return this.f1674s;
        }
        synchronized (this) {
            if (this.f1674s == null) {
                this.f1674s = new b(this);
            }
            bVar = this.f1674s;
        }
        return bVar;
    }

    @Override // androidx.appcompat.app.b.db.AppDatabase
    public final d0.c m() {
        d dVar;
        if (this.t != null) {
            return this.t;
        }
        synchronized (this) {
            if (this.t == null) {
                this.t = new d(this);
            }
            dVar = this.t;
        }
        return dVar;
    }

    @Override // androidx.appcompat.app.b.db.AppDatabase
    public final e n() {
        f fVar;
        if (this.f1672q != null) {
            return this.f1672q;
        }
        synchronized (this) {
            if (this.f1672q == null) {
                this.f1672q = new f(this);
            }
            fVar = this.f1672q;
        }
        return fVar;
    }

    @Override // androidx.appcompat.app.b.db.AppDatabase
    public final g o() {
        h hVar;
        if (this.f1673r != null) {
            return this.f1673r;
        }
        synchronized (this) {
            if (this.f1673r == null) {
                this.f1673r = new h(this);
            }
            hVar = this.f1673r;
        }
        return hVar;
    }

    @Override // androidx.appcompat.app.b.db.AppDatabase
    public final i p() {
        j jVar;
        if (this.f1677w != null) {
            return this.f1677w;
        }
        synchronized (this) {
            if (this.f1677w == null) {
                this.f1677w = new j(this);
            }
            jVar = this.f1677w;
        }
        return jVar;
    }

    @Override // androidx.appcompat.app.b.db.AppDatabase
    public final k q() {
        l lVar;
        if (this.f1676v != null) {
            return this.f1676v;
        }
        synchronized (this) {
            if (this.f1676v == null) {
                this.f1676v = new l(this);
            }
            lVar = this.f1676v;
        }
        return lVar;
    }

    @Override // androidx.appcompat.app.b.db.AppDatabase
    public final d0.m r() {
        n nVar;
        if (this.f1675u != null) {
            return this.f1675u;
        }
        synchronized (this) {
            if (this.f1675u == null) {
                this.f1675u = new n(this);
            }
            nVar = this.f1675u;
        }
        return nVar;
    }
}
