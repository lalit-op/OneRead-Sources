package androidx.work.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0033a f4411a = new C0033a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f4412b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f4413c = new c();
    public static final d d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f4414e = new e();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f4415f = new f();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f4416g = new g();

    /* JADX INFO: renamed from: androidx.work.impl.a$a, reason: collision with other inner class name */
    public class C0033a extends b5.a {
        public C0033a() {
            super(1, 2);
        }

        @Override // b5.a
        public final void a(e5.a aVar) {
            aVar.i("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            aVar.i("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
            aVar.i("DROP TABLE IF EXISTS alarmInfo");
            aVar.i("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    }

    public class b extends b5.a {
        public b() {
            super(3, 4);
        }

        @Override // b5.a
        public final void a(e5.a aVar) {
            if (Build.VERSION.SDK_INT >= 23) {
                aVar.i("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
            }
        }
    }

    public class c extends b5.a {
        public c() {
            super(4, 5);
        }

        @Override // b5.a
        public final void a(e5.a aVar) {
            aVar.i("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
            aVar.i("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
        }
    }

    public class d extends b5.a {
        public d() {
            super(6, 7);
        }

        @Override // b5.a
        public final void a(e5.a aVar) {
            aVar.i("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        }
    }

    public class e extends b5.a {
        public e() {
            super(7, 8);
        }

        @Override // b5.a
        public final void a(e5.a aVar) {
            aVar.i("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
        }
    }

    public class f extends b5.a {
        public f() {
            super(8, 9);
        }

        @Override // b5.a
        public final void a(e5.a aVar) {
            aVar.i("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
        }
    }

    public class g extends b5.a {
        public g() {
            super(11, 12);
        }

        @Override // b5.a
        public final void a(e5.a aVar) {
            aVar.i("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
        }
    }

    public static class h extends b5.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Context f4417c;

        public h(int i10, int i11, Context context) {
            super(i10, i11);
            this.f4417c = context;
        }

        @Override // b5.a
        public final void a(e5.a aVar) {
            if (this.f4715b >= 10) {
                aVar.v("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
            } else {
                this.f4417c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
            }
        }
    }

    public static class i extends b5.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Context f4418c;

        public i(Context context) {
            super(9, 10);
            this.f4418c = context;
        }

        @Override // b5.a
        public final void a(e5.a aVar) {
            aVar.i("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            Context context = this.f4418c;
            SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
            if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
                long j10 = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
                long j11 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
                aVar.c();
                try {
                    aVar.v("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j10)});
                    aVar.v("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j11)});
                    sharedPreferences.edit().clear().apply();
                    aVar.t();
                    aVar.z();
                } catch (Throwable th2) {
                    aVar.z();
                    throw th2;
                }
            }
            SharedPreferences sharedPreferences2 = context.getSharedPreferences("androidx.work.util.id", 0);
            if (sharedPreferences2.contains("next_job_scheduler_id") || sharedPreferences2.contains("next_job_scheduler_id")) {
                int i10 = sharedPreferences2.getInt("next_job_scheduler_id", 0);
                int i11 = sharedPreferences2.getInt("next_alarm_manager_id", 0);
                aVar.c();
                try {
                    aVar.v("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i10)});
                    aVar.v("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i11)});
                    sharedPreferences2.edit().clear().apply();
                    aVar.t();
                } finally {
                    aVar.z();
                }
            }
        }
    }
}
