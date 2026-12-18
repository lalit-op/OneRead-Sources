package androidx.work.impl;

import a5.m;
import android.content.Context;
import androidx.room.RoomDatabase;
import c5.d;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import d5.b;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import y5.c;
import y5.e;
import y5.f;
import y5.h;
import y5.i;
import y5.k;
import y5.l;
import y5.n;
import y5.o;
import y5.q;
import y5.r;
import y5.t;
import y5.u;

/* JADX INFO: loaded from: classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    public static final /* synthetic */ int t = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile r f4403m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile c f4404n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile u f4405o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile i f4406p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile l f4407q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile o f4408r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile f f4409s;

    public class a extends androidx.room.c.a {
        public a() {
            super(12);
        }

        @Override // androidx.room.c.a
        public final void a(e5.a aVar) {
            aVar.i("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            aVar.i("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            aVar.i("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            aVar.i("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
            aVar.i("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            aVar.i("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
            aVar.i("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            aVar.i("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            aVar.i("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            aVar.i("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            aVar.i("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            aVar.i("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            aVar.i("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            aVar.i("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            aVar.i("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
        }

        @Override // androidx.room.c.a
        public final void b(e5.a aVar) {
            aVar.i("DROP TABLE IF EXISTS `Dependency`");
            aVar.i("DROP TABLE IF EXISTS `WorkSpec`");
            aVar.i("DROP TABLE IF EXISTS `WorkTag`");
            aVar.i("DROP TABLE IF EXISTS `SystemIdInfo`");
            aVar.i("DROP TABLE IF EXISTS `WorkName`");
            aVar.i("DROP TABLE IF EXISTS `WorkProgress`");
            aVar.i("DROP TABLE IF EXISTS `Preference`");
            int i10 = WorkDatabase_Impl.t;
            WorkDatabase_Impl workDatabase_Impl = WorkDatabase_Impl.this;
            List<RoomDatabase.b> list = workDatabase_Impl.f4174g;
            if (list != null) {
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    workDatabase_Impl.f4174g.get(i11).getClass();
                }
            }
        }

        @Override // androidx.room.c.a
        public final void c() {
            int i10 = WorkDatabase_Impl.t;
            WorkDatabase_Impl workDatabase_Impl = WorkDatabase_Impl.this;
            List<RoomDatabase.b> list = workDatabase_Impl.f4174g;
            if (list != null) {
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    workDatabase_Impl.f4174g.get(i11).getClass();
                }
            }
        }

        @Override // androidx.room.c.a
        public final void d(e5.a aVar) {
            WorkDatabase_Impl workDatabase_Impl = WorkDatabase_Impl.this;
            int i10 = WorkDatabase_Impl.t;
            workDatabase_Impl.f4169a = aVar;
            aVar.i("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.h(aVar);
            List<RoomDatabase.b> list = WorkDatabase_Impl.this.f4174g;
            if (list != null) {
                int size = list.size();
                for (int i11 = 0; i11 < size; i11++) {
                    WorkDatabase_Impl.this.f4174g.get(i11).a(aVar);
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
        public final androidx.room.c.b g(e5.a aVar) {
            HashMap map = new HashMap(2);
            map.put("work_spec_id", new d.a(1, "work_spec_id", "TEXT", null, true, 1));
            map.put("prerequisite_id", new d.a(2, "prerequisite_id", "TEXT", null, true, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new d.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(FacebookMediationAdapter.KEY_ID)));
            hashSet.add(new d.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList(FacebookMediationAdapter.KEY_ID)));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new d.C0043d(Arrays.asList("work_spec_id"), "index_Dependency_work_spec_id", false));
            hashSet2.add(new d.C0043d(Arrays.asList("prerequisite_id"), "index_Dependency_prerequisite_id", false));
            d dVar = new d("Dependency", map, hashSet, hashSet2);
            d dVarA = d.a(aVar, "Dependency");
            if (!dVar.equals(dVarA)) {
                return new androidx.room.c.b(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + dVar + "\n Found:\n" + dVarA);
            }
            HashMap map2 = new HashMap(25);
            map2.put(FacebookMediationAdapter.KEY_ID, new d.a(1, FacebookMediationAdapter.KEY_ID, "TEXT", null, true, 1));
            map2.put("state", new d.a(0, "state", "INTEGER", null, true, 1));
            map2.put("worker_class_name", new d.a(0, "worker_class_name", "TEXT", null, true, 1));
            map2.put("input_merger_class_name", new d.a(0, "input_merger_class_name", "TEXT", null, false, 1));
            map2.put("input", new d.a(0, "input", "BLOB", null, true, 1));
            map2.put("output", new d.a(0, "output", "BLOB", null, true, 1));
            map2.put("initial_delay", new d.a(0, "initial_delay", "INTEGER", null, true, 1));
            map2.put("interval_duration", new d.a(0, "interval_duration", "INTEGER", null, true, 1));
            map2.put("flex_duration", new d.a(0, "flex_duration", "INTEGER", null, true, 1));
            map2.put("run_attempt_count", new d.a(0, "run_attempt_count", "INTEGER", null, true, 1));
            map2.put("backoff_policy", new d.a(0, "backoff_policy", "INTEGER", null, true, 1));
            map2.put("backoff_delay_duration", new d.a(0, "backoff_delay_duration", "INTEGER", null, true, 1));
            map2.put("period_start_time", new d.a(0, "period_start_time", "INTEGER", null, true, 1));
            map2.put("minimum_retention_duration", new d.a(0, "minimum_retention_duration", "INTEGER", null, true, 1));
            map2.put("schedule_requested_at", new d.a(0, "schedule_requested_at", "INTEGER", null, true, 1));
            map2.put("run_in_foreground", new d.a(0, "run_in_foreground", "INTEGER", null, true, 1));
            map2.put("out_of_quota_policy", new d.a(0, "out_of_quota_policy", "INTEGER", null, true, 1));
            map2.put("required_network_type", new d.a(0, "required_network_type", "INTEGER", null, false, 1));
            map2.put("requires_charging", new d.a(0, "requires_charging", "INTEGER", null, true, 1));
            map2.put("requires_device_idle", new d.a(0, "requires_device_idle", "INTEGER", null, true, 1));
            map2.put("requires_battery_not_low", new d.a(0, "requires_battery_not_low", "INTEGER", null, true, 1));
            map2.put("requires_storage_not_low", new d.a(0, "requires_storage_not_low", "INTEGER", null, true, 1));
            map2.put("trigger_content_update_delay", new d.a(0, "trigger_content_update_delay", "INTEGER", null, true, 1));
            map2.put("trigger_max_content_delay", new d.a(0, "trigger_max_content_delay", "INTEGER", null, true, 1));
            map2.put("content_uri_triggers", new d.a(0, "content_uri_triggers", "BLOB", null, false, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new d.C0043d(Arrays.asList("schedule_requested_at"), "index_WorkSpec_schedule_requested_at", false));
            hashSet4.add(new d.C0043d(Arrays.asList("period_start_time"), "index_WorkSpec_period_start_time", false));
            d dVar2 = new d("WorkSpec", map2, hashSet3, hashSet4);
            d dVarA2 = d.a(aVar, "WorkSpec");
            if (!dVar2.equals(dVarA2)) {
                return new androidx.room.c.b(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + dVar2 + "\n Found:\n" + dVarA2);
            }
            HashMap map3 = new HashMap(2);
            map3.put("tag", new d.a(1, "tag", "TEXT", null, true, 1));
            map3.put("work_spec_id", new d.a(2, "work_spec_id", "TEXT", null, true, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new d.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(FacebookMediationAdapter.KEY_ID)));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new d.C0043d(Arrays.asList("work_spec_id"), "index_WorkTag_work_spec_id", false));
            d dVar3 = new d("WorkTag", map3, hashSet5, hashSet6);
            d dVarA3 = d.a(aVar, "WorkTag");
            if (!dVar3.equals(dVarA3)) {
                return new androidx.room.c.b(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + dVar3 + "\n Found:\n" + dVarA3);
            }
            HashMap map4 = new HashMap(2);
            map4.put("work_spec_id", new d.a(1, "work_spec_id", "TEXT", null, true, 1));
            map4.put("system_id", new d.a(0, "system_id", "INTEGER", null, true, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new d.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(FacebookMediationAdapter.KEY_ID)));
            d dVar4 = new d("SystemIdInfo", map4, hashSet7, new HashSet(0));
            d dVarA4 = d.a(aVar, "SystemIdInfo");
            if (!dVar4.equals(dVarA4)) {
                return new androidx.room.c.b(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + dVar4 + "\n Found:\n" + dVarA4);
            }
            HashMap map5 = new HashMap(2);
            map5.put("name", new d.a(1, "name", "TEXT", null, true, 1));
            map5.put("work_spec_id", new d.a(2, "work_spec_id", "TEXT", null, true, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new d.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(FacebookMediationAdapter.KEY_ID)));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new d.C0043d(Arrays.asList("work_spec_id"), "index_WorkName_work_spec_id", false));
            d dVar5 = new d("WorkName", map5, hashSet8, hashSet9);
            d dVarA5 = d.a(aVar, "WorkName");
            if (!dVar5.equals(dVarA5)) {
                return new androidx.room.c.b(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + dVar5 + "\n Found:\n" + dVarA5);
            }
            HashMap map6 = new HashMap(2);
            map6.put("work_spec_id", new d.a(1, "work_spec_id", "TEXT", null, true, 1));
            map6.put("progress", new d.a(0, "progress", "BLOB", null, true, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new d.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList(FacebookMediationAdapter.KEY_ID)));
            d dVar6 = new d("WorkProgress", map6, hashSet10, new HashSet(0));
            d dVarA6 = d.a(aVar, "WorkProgress");
            if (!dVar6.equals(dVarA6)) {
                return new androidx.room.c.b(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + dVar6 + "\n Found:\n" + dVarA6);
            }
            HashMap map7 = new HashMap(2);
            map7.put("key", new d.a(1, "key", "TEXT", null, true, 1));
            map7.put("long_value", new d.a(0, "long_value", "INTEGER", null, false, 1));
            d dVar7 = new d("Preference", map7, new HashSet(0), new HashSet(0));
            d dVarA7 = d.a(aVar, "Preference");
            if (dVar7.equals(dVarA7)) {
                return new androidx.room.c.b(true, null);
            }
            return new androidx.room.c.b(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + dVar7 + "\n Found:\n" + dVarA7);
        }
    }

    @Override // androidx.room.RoomDatabase
    public final m d() {
        return new m(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.RoomDatabase
    public final b e(androidx.room.a aVar) {
        androidx.room.c cVar = new androidx.room.c(aVar, new a(), "c103703e120ae8cc73c9248622f3cd1e", "49f946663a8deb7054212b8adda248c6");
        Context context = aVar.f4193b;
        if (context == null) {
            throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
        }
        return aVar.f4192a.a(new b.C0097b(context, aVar.f4194c, cVar, false));
    }

    @Override // androidx.work.impl.WorkDatabase
    public final y5.b l() {
        c cVar;
        if (this.f4404n != null) {
            return this.f4404n;
        }
        synchronized (this) {
            if (this.f4404n == null) {
                this.f4404n = new c(this);
            }
            cVar = this.f4404n;
        }
        return cVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final e m() {
        f fVar;
        if (this.f4409s != null) {
            return this.f4409s;
        }
        synchronized (this) {
            if (this.f4409s == null) {
                this.f4409s = new f(this);
            }
            fVar = this.f4409s;
        }
        return fVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final h n() {
        i iVar;
        if (this.f4406p != null) {
            return this.f4406p;
        }
        synchronized (this) {
            if (this.f4406p == null) {
                this.f4406p = new i(this);
            }
            iVar = this.f4406p;
        }
        return iVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final k o() {
        l lVar;
        if (this.f4407q != null) {
            return this.f4407q;
        }
        synchronized (this) {
            if (this.f4407q == null) {
                this.f4407q = new l(this);
            }
            lVar = this.f4407q;
        }
        return lVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final n p() {
        o oVar;
        if (this.f4408r != null) {
            return this.f4408r;
        }
        synchronized (this) {
            if (this.f4408r == null) {
                this.f4408r = new o(this);
            }
            oVar = this.f4408r;
        }
        return oVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final q q() {
        r rVar;
        if (this.f4403m != null) {
            return this.f4403m;
        }
        synchronized (this) {
            if (this.f4403m == null) {
                this.f4403m = new r(this);
            }
            rVar = this.f4403m;
        }
        return rVar;
    }

    @Override // androidx.work.impl.WorkDatabase
    public final t r() {
        u uVar;
        if (this.f4405o != null) {
            return this.f4405o;
        }
        synchronized (this) {
            if (this.f4405o == null) {
                this.f4405o = new u(this);
            }
            uVar = this.f4405o;
        }
        return uVar;
    }
}
