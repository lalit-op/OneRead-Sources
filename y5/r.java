package y5;

import android.database.Cursor;
import android.os.Build;
import androidx.room.RoomDatabase;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.WorkInfo$State;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class r implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RoomDatabase f18913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f18914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f18915c;
    public final c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f18916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e f18917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f18918g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g f18919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h f18920i;

    public class a extends a5.i {
        public a(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x01bc -> B:107:0x01bf). Please report as a decompilation issue!!! */
        @Override // a5.i
        public final void d(d5.e eVar, Object obj) throws Throwable {
            int i10;
            int i11;
            Throwable th2;
            ObjectOutputStream objectOutputStream;
            p pVar = (p) obj;
            String str = pVar.f18894a;
            int i12 = 1;
            if (str == null) {
                eVar.E(1);
            } else {
                eVar.j(1, str);
            }
            eVar.s(2, v.f(pVar.f18895b));
            String str2 = pVar.f18896c;
            if (str2 == null) {
                eVar.E(3);
            } else {
                eVar.j(3, str2);
            }
            String str3 = pVar.d;
            if (str3 == null) {
                eVar.E(4);
            } else {
                eVar.j(4, str3);
            }
            byte[] bArrB = androidx.work.b.b(pVar.f18897e);
            if (bArrB == null) {
                eVar.E(5);
            } else {
                eVar.x(5, bArrB);
            }
            byte[] bArrB2 = androidx.work.b.b(pVar.f18898f);
            if (bArrB2 == null) {
                eVar.E(6);
            } else {
                eVar.x(6, bArrB2);
            }
            eVar.s(7, pVar.f18899g);
            eVar.s(8, pVar.f18900h);
            eVar.s(9, pVar.f18901i);
            eVar.s(10, pVar.f18903k);
            BackoffPolicy backoffPolicy = pVar.f18904l;
            int i13 = v.a.f18926b[backoffPolicy.ordinal()];
            if (i13 == 1) {
                i10 = 0;
            } else {
                if (i13 != 2) {
                    throw new IllegalArgumentException("Could not convert " + backoffPolicy + " to int");
                }
                i10 = 1;
            }
            eVar.s(11, i10);
            eVar.s(12, pVar.f18905m);
            eVar.s(13, pVar.f18906n);
            eVar.s(14, pVar.f18907o);
            eVar.s(15, pVar.f18908p);
            eVar.s(16, pVar.f18909q ? 1L : 0L);
            OutOfQuotaPolicy outOfQuotaPolicy = pVar.f18910r;
            int i14 = v.a.d[outOfQuotaPolicy.ordinal()];
            if (i14 == 1) {
                i11 = 0;
            } else {
                if (i14 != 2) {
                    throw new IllegalArgumentException("Could not convert " + outOfQuotaPolicy + " to int");
                }
                i11 = 1;
            }
            eVar.s(17, i11);
            p5.b bVar = pVar.f18902j;
            if (bVar != null) {
                NetworkType networkType = bVar.f15191a;
                int i15 = v.a.f18927c[networkType.ordinal()];
                if (i15 == 1) {
                    i12 = 0;
                } else if (i15 != 2) {
                    if (i15 == 3) {
                        i12 = 2;
                    } else if (i15 == 4) {
                        i12 = 3;
                    } else if (i15 == 5) {
                        i12 = 4;
                    } else {
                        if (Build.VERSION.SDK_INT < 30 || networkType != NetworkType.TEMPORARILY_UNMETERED) {
                            throw new IllegalArgumentException("Could not convert " + networkType + " to int");
                        }
                        i12 = 5;
                    }
                }
                eVar.s(18, i12);
                eVar.s(19, bVar.f15192b ? 1L : 0L);
                eVar.s(20, bVar.f15193c ? 1L : 0L);
                eVar.s(21, bVar.d ? 1L : 0L);
                eVar.s(22, bVar.f15194e ? 1L : 0L);
                eVar.s(23, bVar.f15195f);
                eVar.s(24, bVar.f15196g);
                p5.c cVar = bVar.f15197h;
                byte[] byteArray = null;
                objectOutputStream = null;
                ObjectOutputStream objectOutputStream2 = null;
                if (cVar.f15201a.size() != 0) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        try {
                            try {
                                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                                HashSet<p5.c.a> hashSet = cVar.f15201a;
                                try {
                                    objectOutputStream.writeInt(hashSet.size());
                                    for (p5.c.a aVar : hashSet) {
                                        objectOutputStream.writeUTF(aVar.f15202a.toString());
                                        objectOutputStream.writeBoolean(aVar.f15203b);
                                    }
                                    objectOutputStream.close();
                                } catch (IOException e4) {
                                    e = e4;
                                    objectOutputStream2 = objectOutputStream;
                                    e.printStackTrace();
                                    if (objectOutputStream2 != null) {
                                        objectOutputStream2.close();
                                    }
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    if (objectOutputStream != null) {
                                        try {
                                            objectOutputStream.close();
                                        } catch (IOException e10) {
                                            e10.printStackTrace();
                                        }
                                    }
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th2;
                                    } catch (IOException e11) {
                                        e11.printStackTrace();
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th4) {
                                th2 = th4;
                                objectOutputStream = objectOutputStream2;
                            }
                        } catch (IOException e12) {
                            e = e12;
                        }
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                }
                if (byteArray != null) {
                    eVar.x(25, byteArray);
                    return;
                }
            } else {
                eVar.E(18);
                eVar.E(19);
                eVar.E(20);
                eVar.E(21);
                eVar.E(22);
                eVar.E(23);
                eVar.E(24);
            }
            eVar.E(25);
        }
    }

    public class b extends a5.u {
        public b(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    public class c extends a5.u {
        public c(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    public class d extends a5.u {
        public d(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "UPDATE workspec SET period_start_time=? WHERE id=?";
        }
    }

    public class e extends a5.u {
        public e(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    public class f extends a5.u {
        public f(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    public class g extends a5.u {
        public g(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    public class h extends a5.u {
        public h(RoomDatabase roomDatabase) {
            super(roomDatabase);
        }

        @Override // a5.u
        public final String b() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    public r(RoomDatabase roomDatabase) {
        this.f18913a = roomDatabase;
        this.f18914b = new a(roomDatabase);
        this.f18915c = new b(roomDatabase);
        this.d = new c(roomDatabase);
        this.f18916e = new d(roomDatabase);
        this.f18917f = new e(roomDatabase);
        this.f18918g = new f(roomDatabase);
        this.f18919h = new g(roomDatabase);
        this.f18920i = new h(roomDatabase);
        new AtomicBoolean(false);
    }

    public final void a(String str) {
        RoomDatabase roomDatabase = this.f18913a;
        roomDatabase.b();
        b bVar = this.f18915c;
        d5.e eVarA = bVar.a();
        if (str == null) {
            eVarA.E(1);
        } else {
            eVarA.j(1, str);
        }
        roomDatabase.c();
        try {
            eVarA.k();
            roomDatabase.j();
        } finally {
            roomDatabase.g();
            bVar.c(eVarA);
        }
    }

    public final ArrayList b() throws Throwable {
        a5.s sVar;
        a5.s sVarB = a5.s.b(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?");
        sVarB.s(1, 200);
        RoomDatabase roomDatabase = this.f18913a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            int iA = c5.b.a(cursorI, "required_network_type");
            int iA2 = c5.b.a(cursorI, "requires_charging");
            int iA3 = c5.b.a(cursorI, "requires_device_idle");
            int iA4 = c5.b.a(cursorI, "requires_battery_not_low");
            int iA5 = c5.b.a(cursorI, "requires_storage_not_low");
            int iA6 = c5.b.a(cursorI, "trigger_content_update_delay");
            int iA7 = c5.b.a(cursorI, "trigger_max_content_delay");
            int iA8 = c5.b.a(cursorI, "content_uri_triggers");
            int iA9 = c5.b.a(cursorI, FacebookMediationAdapter.KEY_ID);
            int iA10 = c5.b.a(cursorI, "state");
            int iA11 = c5.b.a(cursorI, "worker_class_name");
            int iA12 = c5.b.a(cursorI, "input_merger_class_name");
            int iA13 = c5.b.a(cursorI, "input");
            int iA14 = c5.b.a(cursorI, "output");
            sVar = sVarB;
            try {
                int iA15 = c5.b.a(cursorI, "initial_delay");
                int iA16 = c5.b.a(cursorI, "interval_duration");
                int iA17 = c5.b.a(cursorI, "flex_duration");
                int iA18 = c5.b.a(cursorI, "run_attempt_count");
                int iA19 = c5.b.a(cursorI, "backoff_policy");
                int iA20 = c5.b.a(cursorI, "backoff_delay_duration");
                int iA21 = c5.b.a(cursorI, "period_start_time");
                int iA22 = c5.b.a(cursorI, "minimum_retention_duration");
                int iA23 = c5.b.a(cursorI, "schedule_requested_at");
                int iA24 = c5.b.a(cursorI, "run_in_foreground");
                int iA25 = c5.b.a(cursorI, "out_of_quota_policy");
                int i10 = iA14;
                ArrayList arrayList = new ArrayList(cursorI.getCount());
                while (cursorI.moveToNext()) {
                    String string = cursorI.getString(iA9);
                    int i11 = iA9;
                    String string2 = cursorI.getString(iA11);
                    int i12 = iA11;
                    p5.b bVar = new p5.b();
                    int i13 = iA;
                    bVar.f15191a = v.c(cursorI.getInt(iA));
                    bVar.f15192b = cursorI.getInt(iA2) != 0;
                    bVar.f15193c = cursorI.getInt(iA3) != 0;
                    bVar.d = cursorI.getInt(iA4) != 0;
                    bVar.f15194e = cursorI.getInt(iA5) != 0;
                    int i14 = iA2;
                    int i15 = iA3;
                    bVar.f15195f = cursorI.getLong(iA6);
                    bVar.f15196g = cursorI.getLong(iA7);
                    bVar.f15197h = v.a(cursorI.getBlob(iA8));
                    p pVar = new p(string, string2);
                    pVar.f18895b = v.e(cursorI.getInt(iA10));
                    pVar.d = cursorI.getString(iA12);
                    pVar.f18897e = androidx.work.b.a(cursorI.getBlob(iA13));
                    int i16 = i10;
                    pVar.f18898f = androidx.work.b.a(cursorI.getBlob(i16));
                    int i17 = iA13;
                    int i18 = iA15;
                    pVar.f18899g = cursorI.getLong(i18);
                    int i19 = iA4;
                    int i20 = iA16;
                    pVar.f18900h = cursorI.getLong(i20);
                    int i21 = iA17;
                    pVar.f18901i = cursorI.getLong(i21);
                    int i22 = iA18;
                    pVar.f18903k = cursorI.getInt(i22);
                    int i23 = iA19;
                    pVar.f18904l = v.b(cursorI.getInt(i23));
                    int i24 = iA20;
                    pVar.f18905m = cursorI.getLong(i24);
                    int i25 = iA21;
                    pVar.f18906n = cursorI.getLong(i25);
                    int i26 = iA22;
                    pVar.f18907o = cursorI.getLong(i26);
                    int i27 = iA23;
                    pVar.f18908p = cursorI.getLong(i27);
                    int i28 = iA24;
                    pVar.f18909q = cursorI.getInt(i28) != 0;
                    int i29 = iA25;
                    pVar.f18910r = v.d(cursorI.getInt(i29));
                    pVar.f18902j = bVar;
                    arrayList.add(pVar);
                    i10 = i16;
                    iA2 = i14;
                    iA15 = i18;
                    iA16 = i20;
                    iA20 = i24;
                    iA21 = i25;
                    iA24 = i28;
                    iA11 = i12;
                    iA = i13;
                    iA25 = i29;
                    iA23 = i27;
                    iA13 = i17;
                    iA9 = i11;
                    iA3 = i15;
                    iA22 = i26;
                    iA4 = i19;
                    iA17 = i21;
                    iA18 = i22;
                    iA19 = i23;
                }
                cursorI.close();
                sVar.m();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorI.close();
                sVar.m();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            sVar = sVarB;
        }
    }

    public final ArrayList c(int i10) throws Throwable {
        a5.s sVar;
        a5.s sVarB = a5.s.b(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))");
        sVarB.s(1, i10);
        RoomDatabase roomDatabase = this.f18913a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            int iA = c5.b.a(cursorI, "required_network_type");
            int iA2 = c5.b.a(cursorI, "requires_charging");
            int iA3 = c5.b.a(cursorI, "requires_device_idle");
            int iA4 = c5.b.a(cursorI, "requires_battery_not_low");
            int iA5 = c5.b.a(cursorI, "requires_storage_not_low");
            int iA6 = c5.b.a(cursorI, "trigger_content_update_delay");
            int iA7 = c5.b.a(cursorI, "trigger_max_content_delay");
            int iA8 = c5.b.a(cursorI, "content_uri_triggers");
            int iA9 = c5.b.a(cursorI, FacebookMediationAdapter.KEY_ID);
            int iA10 = c5.b.a(cursorI, "state");
            int iA11 = c5.b.a(cursorI, "worker_class_name");
            int iA12 = c5.b.a(cursorI, "input_merger_class_name");
            int iA13 = c5.b.a(cursorI, "input");
            int iA14 = c5.b.a(cursorI, "output");
            sVar = sVarB;
            try {
                int iA15 = c5.b.a(cursorI, "initial_delay");
                int iA16 = c5.b.a(cursorI, "interval_duration");
                int iA17 = c5.b.a(cursorI, "flex_duration");
                int iA18 = c5.b.a(cursorI, "run_attempt_count");
                int iA19 = c5.b.a(cursorI, "backoff_policy");
                int iA20 = c5.b.a(cursorI, "backoff_delay_duration");
                int iA21 = c5.b.a(cursorI, "period_start_time");
                int iA22 = c5.b.a(cursorI, "minimum_retention_duration");
                int iA23 = c5.b.a(cursorI, "schedule_requested_at");
                int iA24 = c5.b.a(cursorI, "run_in_foreground");
                int iA25 = c5.b.a(cursorI, "out_of_quota_policy");
                int i11 = iA14;
                ArrayList arrayList = new ArrayList(cursorI.getCount());
                while (cursorI.moveToNext()) {
                    String string = cursorI.getString(iA9);
                    int i12 = iA9;
                    String string2 = cursorI.getString(iA11);
                    int i13 = iA11;
                    p5.b bVar = new p5.b();
                    int i14 = iA;
                    bVar.f15191a = v.c(cursorI.getInt(iA));
                    bVar.f15192b = cursorI.getInt(iA2) != 0;
                    bVar.f15193c = cursorI.getInt(iA3) != 0;
                    bVar.d = cursorI.getInt(iA4) != 0;
                    bVar.f15194e = cursorI.getInt(iA5) != 0;
                    int i15 = iA2;
                    int i16 = iA3;
                    bVar.f15195f = cursorI.getLong(iA6);
                    bVar.f15196g = cursorI.getLong(iA7);
                    bVar.f15197h = v.a(cursorI.getBlob(iA8));
                    p pVar = new p(string, string2);
                    pVar.f18895b = v.e(cursorI.getInt(iA10));
                    pVar.d = cursorI.getString(iA12);
                    pVar.f18897e = androidx.work.b.a(cursorI.getBlob(iA13));
                    int i17 = i11;
                    pVar.f18898f = androidx.work.b.a(cursorI.getBlob(i17));
                    int i18 = iA15;
                    int i19 = iA13;
                    pVar.f18899g = cursorI.getLong(i18);
                    int i20 = iA4;
                    int i21 = iA16;
                    pVar.f18900h = cursorI.getLong(i21);
                    int i22 = iA17;
                    pVar.f18901i = cursorI.getLong(i22);
                    int i23 = iA18;
                    pVar.f18903k = cursorI.getInt(i23);
                    int i24 = iA19;
                    pVar.f18904l = v.b(cursorI.getInt(i24));
                    int i25 = iA20;
                    pVar.f18905m = cursorI.getLong(i25);
                    int i26 = iA21;
                    pVar.f18906n = cursorI.getLong(i26);
                    int i27 = iA22;
                    pVar.f18907o = cursorI.getLong(i27);
                    int i28 = iA23;
                    pVar.f18908p = cursorI.getLong(i28);
                    int i29 = iA24;
                    pVar.f18909q = cursorI.getInt(i29) != 0;
                    int i30 = iA25;
                    pVar.f18910r = v.d(cursorI.getInt(i30));
                    pVar.f18902j = bVar;
                    arrayList.add(pVar);
                    i11 = i17;
                    iA2 = i15;
                    iA24 = i29;
                    iA9 = i12;
                    iA11 = i13;
                    iA = i14;
                    iA25 = i30;
                    iA13 = i19;
                    iA15 = i18;
                    iA16 = i21;
                    iA20 = i25;
                    iA21 = i26;
                    iA23 = i28;
                    iA3 = i16;
                    iA22 = i27;
                    iA4 = i20;
                    iA17 = i22;
                    iA18 = i23;
                    iA19 = i24;
                }
                cursorI.close();
                sVar.m();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorI.close();
                sVar.m();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            sVar = sVarB;
        }
    }

    public final ArrayList d() throws Throwable {
        a5.s sVar;
        a5.s sVarB = a5.s.b(0, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1");
        RoomDatabase roomDatabase = this.f18913a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            int iA = c5.b.a(cursorI, "required_network_type");
            int iA2 = c5.b.a(cursorI, "requires_charging");
            int iA3 = c5.b.a(cursorI, "requires_device_idle");
            int iA4 = c5.b.a(cursorI, "requires_battery_not_low");
            int iA5 = c5.b.a(cursorI, "requires_storage_not_low");
            int iA6 = c5.b.a(cursorI, "trigger_content_update_delay");
            int iA7 = c5.b.a(cursorI, "trigger_max_content_delay");
            int iA8 = c5.b.a(cursorI, "content_uri_triggers");
            int iA9 = c5.b.a(cursorI, FacebookMediationAdapter.KEY_ID);
            int iA10 = c5.b.a(cursorI, "state");
            int iA11 = c5.b.a(cursorI, "worker_class_name");
            int iA12 = c5.b.a(cursorI, "input_merger_class_name");
            int iA13 = c5.b.a(cursorI, "input");
            int iA14 = c5.b.a(cursorI, "output");
            sVar = sVarB;
            try {
                int iA15 = c5.b.a(cursorI, "initial_delay");
                int iA16 = c5.b.a(cursorI, "interval_duration");
                int iA17 = c5.b.a(cursorI, "flex_duration");
                int iA18 = c5.b.a(cursorI, "run_attempt_count");
                int iA19 = c5.b.a(cursorI, "backoff_policy");
                int iA20 = c5.b.a(cursorI, "backoff_delay_duration");
                int iA21 = c5.b.a(cursorI, "period_start_time");
                int iA22 = c5.b.a(cursorI, "minimum_retention_duration");
                int iA23 = c5.b.a(cursorI, "schedule_requested_at");
                int iA24 = c5.b.a(cursorI, "run_in_foreground");
                int iA25 = c5.b.a(cursorI, "out_of_quota_policy");
                int i10 = iA14;
                ArrayList arrayList = new ArrayList(cursorI.getCount());
                while (cursorI.moveToNext()) {
                    String string = cursorI.getString(iA9);
                    int i11 = iA9;
                    String string2 = cursorI.getString(iA11);
                    int i12 = iA11;
                    p5.b bVar = new p5.b();
                    int i13 = iA;
                    bVar.f15191a = v.c(cursorI.getInt(iA));
                    bVar.f15192b = cursorI.getInt(iA2) != 0;
                    bVar.f15193c = cursorI.getInt(iA3) != 0;
                    bVar.d = cursorI.getInt(iA4) != 0;
                    bVar.f15194e = cursorI.getInt(iA5) != 0;
                    int i14 = iA2;
                    int i15 = iA3;
                    bVar.f15195f = cursorI.getLong(iA6);
                    bVar.f15196g = cursorI.getLong(iA7);
                    bVar.f15197h = v.a(cursorI.getBlob(iA8));
                    p pVar = new p(string, string2);
                    pVar.f18895b = v.e(cursorI.getInt(iA10));
                    pVar.d = cursorI.getString(iA12);
                    pVar.f18897e = androidx.work.b.a(cursorI.getBlob(iA13));
                    int i16 = i10;
                    pVar.f18898f = androidx.work.b.a(cursorI.getBlob(i16));
                    int i17 = iA13;
                    int i18 = iA15;
                    pVar.f18899g = cursorI.getLong(i18);
                    int i19 = iA4;
                    int i20 = iA16;
                    pVar.f18900h = cursorI.getLong(i20);
                    int i21 = iA17;
                    pVar.f18901i = cursorI.getLong(i21);
                    int i22 = iA18;
                    pVar.f18903k = cursorI.getInt(i22);
                    int i23 = iA19;
                    pVar.f18904l = v.b(cursorI.getInt(i23));
                    int i24 = iA20;
                    pVar.f18905m = cursorI.getLong(i24);
                    int i25 = iA21;
                    pVar.f18906n = cursorI.getLong(i25);
                    int i26 = iA22;
                    pVar.f18907o = cursorI.getLong(i26);
                    int i27 = iA23;
                    pVar.f18908p = cursorI.getLong(i27);
                    int i28 = iA24;
                    pVar.f18909q = cursorI.getInt(i28) != 0;
                    int i29 = iA25;
                    pVar.f18910r = v.d(cursorI.getInt(i29));
                    pVar.f18902j = bVar;
                    arrayList.add(pVar);
                    i10 = i16;
                    iA2 = i14;
                    iA15 = i18;
                    iA16 = i20;
                    iA20 = i24;
                    iA21 = i25;
                    iA24 = i28;
                    iA11 = i12;
                    iA = i13;
                    iA25 = i29;
                    iA23 = i27;
                    iA13 = i17;
                    iA9 = i11;
                    iA3 = i15;
                    iA22 = i26;
                    iA4 = i19;
                    iA17 = i21;
                    iA18 = i22;
                    iA19 = i23;
                }
                cursorI.close();
                sVar.m();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorI.close();
                sVar.m();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            sVar = sVarB;
        }
    }

    public final ArrayList e() {
        a5.s sVar;
        a5.s sVarB = a5.s.b(0, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        RoomDatabase roomDatabase = this.f18913a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            int iA = c5.b.a(cursorI, "required_network_type");
            int iA2 = c5.b.a(cursorI, "requires_charging");
            int iA3 = c5.b.a(cursorI, "requires_device_idle");
            int iA4 = c5.b.a(cursorI, "requires_battery_not_low");
            int iA5 = c5.b.a(cursorI, "requires_storage_not_low");
            int iA6 = c5.b.a(cursorI, "trigger_content_update_delay");
            int iA7 = c5.b.a(cursorI, "trigger_max_content_delay");
            int iA8 = c5.b.a(cursorI, "content_uri_triggers");
            int iA9 = c5.b.a(cursorI, FacebookMediationAdapter.KEY_ID);
            int iA10 = c5.b.a(cursorI, "state");
            int iA11 = c5.b.a(cursorI, "worker_class_name");
            int iA12 = c5.b.a(cursorI, "input_merger_class_name");
            int iA13 = c5.b.a(cursorI, "input");
            int iA14 = c5.b.a(cursorI, "output");
            sVar = sVarB;
            try {
                int iA15 = c5.b.a(cursorI, "initial_delay");
                int iA16 = c5.b.a(cursorI, "interval_duration");
                int iA17 = c5.b.a(cursorI, "flex_duration");
                int iA18 = c5.b.a(cursorI, "run_attempt_count");
                int iA19 = c5.b.a(cursorI, "backoff_policy");
                int iA20 = c5.b.a(cursorI, "backoff_delay_duration");
                int iA21 = c5.b.a(cursorI, "period_start_time");
                int iA22 = c5.b.a(cursorI, "minimum_retention_duration");
                int iA23 = c5.b.a(cursorI, "schedule_requested_at");
                int iA24 = c5.b.a(cursorI, "run_in_foreground");
                int iA25 = c5.b.a(cursorI, "out_of_quota_policy");
                int i10 = iA14;
                ArrayList arrayList = new ArrayList(cursorI.getCount());
                while (cursorI.moveToNext()) {
                    String string = cursorI.getString(iA9);
                    int i11 = iA9;
                    String string2 = cursorI.getString(iA11);
                    int i12 = iA11;
                    p5.b bVar = new p5.b();
                    int i13 = iA;
                    bVar.f15191a = v.c(cursorI.getInt(iA));
                    bVar.f15192b = cursorI.getInt(iA2) != 0;
                    bVar.f15193c = cursorI.getInt(iA3) != 0;
                    bVar.d = cursorI.getInt(iA4) != 0;
                    bVar.f15194e = cursorI.getInt(iA5) != 0;
                    int i14 = iA2;
                    int i15 = iA3;
                    bVar.f15195f = cursorI.getLong(iA6);
                    bVar.f15196g = cursorI.getLong(iA7);
                    bVar.f15197h = v.a(cursorI.getBlob(iA8));
                    p pVar = new p(string, string2);
                    pVar.f18895b = v.e(cursorI.getInt(iA10));
                    pVar.d = cursorI.getString(iA12);
                    pVar.f18897e = androidx.work.b.a(cursorI.getBlob(iA13));
                    int i16 = i10;
                    pVar.f18898f = androidx.work.b.a(cursorI.getBlob(i16));
                    int i17 = iA13;
                    int i18 = iA15;
                    pVar.f18899g = cursorI.getLong(i18);
                    int i19 = iA4;
                    int i20 = iA16;
                    pVar.f18900h = cursorI.getLong(i20);
                    int i21 = iA17;
                    pVar.f18901i = cursorI.getLong(i21);
                    int i22 = iA18;
                    pVar.f18903k = cursorI.getInt(i22);
                    int i23 = iA19;
                    pVar.f18904l = v.b(cursorI.getInt(i23));
                    int i24 = iA20;
                    pVar.f18905m = cursorI.getLong(i24);
                    int i25 = iA21;
                    pVar.f18906n = cursorI.getLong(i25);
                    int i26 = iA22;
                    pVar.f18907o = cursorI.getLong(i26);
                    int i27 = iA23;
                    pVar.f18908p = cursorI.getLong(i27);
                    int i28 = iA24;
                    pVar.f18909q = cursorI.getInt(i28) != 0;
                    int i29 = iA25;
                    pVar.f18910r = v.d(cursorI.getInt(i29));
                    pVar.f18902j = bVar;
                    arrayList.add(pVar);
                    i10 = i16;
                    iA2 = i14;
                    iA15 = i18;
                    iA16 = i20;
                    iA20 = i24;
                    iA21 = i25;
                    iA24 = i28;
                    iA11 = i12;
                    iA = i13;
                    iA25 = i29;
                    iA23 = i27;
                    iA13 = i17;
                    iA9 = i11;
                    iA3 = i15;
                    iA22 = i26;
                    iA4 = i19;
                    iA17 = i21;
                    iA18 = i22;
                    iA19 = i23;
                }
                cursorI.close();
                sVar.m();
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorI.close();
                sVar.m();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            sVar = sVarB;
        }
    }

    public final WorkInfo$State f(String str) {
        a5.s sVarB = a5.s.b(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            sVarB.E(1);
        } else {
            sVarB.j(1, str);
        }
        RoomDatabase roomDatabase = this.f18913a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            return cursorI.moveToFirst() ? v.e(cursorI.getInt(0)) : null;
        } finally {
            cursorI.close();
            sVarB.m();
        }
    }

    public final ArrayList g(String str) {
        a5.s sVarB = a5.s.b(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            sVarB.E(1);
        } else {
            sVarB.j(1, str);
        }
        RoomDatabase roomDatabase = this.f18913a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            ArrayList arrayList = new ArrayList(cursorI.getCount());
            while (cursorI.moveToNext()) {
                arrayList.add(cursorI.getString(0));
            }
            cursorI.close();
            sVarB.m();
            return arrayList;
        } catch (Throwable th2) {
            cursorI.close();
            sVarB.m();
            throw th2;
        }
    }

    public final ArrayList h(String str) {
        a5.s sVarB = a5.s.b(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
        if (str == null) {
            sVarB.E(1);
        } else {
            sVarB.j(1, str);
        }
        RoomDatabase roomDatabase = this.f18913a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            ArrayList arrayList = new ArrayList(cursorI.getCount());
            while (cursorI.moveToNext()) {
                arrayList.add(cursorI.getString(0));
            }
            cursorI.close();
            sVarB.m();
            return arrayList;
        } catch (Throwable th2) {
            cursorI.close();
            sVarB.m();
            throw th2;
        }
    }

    public final p i(String str) {
        a5.s sVar;
        p pVar;
        a5.s sVarB = a5.s.b(1, "SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?");
        if (str == null) {
            sVarB.E(1);
        } else {
            sVarB.j(1, str);
        }
        RoomDatabase roomDatabase = this.f18913a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            int iA = c5.b.a(cursorI, "required_network_type");
            int iA2 = c5.b.a(cursorI, "requires_charging");
            int iA3 = c5.b.a(cursorI, "requires_device_idle");
            int iA4 = c5.b.a(cursorI, "requires_battery_not_low");
            int iA5 = c5.b.a(cursorI, "requires_storage_not_low");
            int iA6 = c5.b.a(cursorI, "trigger_content_update_delay");
            int iA7 = c5.b.a(cursorI, "trigger_max_content_delay");
            int iA8 = c5.b.a(cursorI, "content_uri_triggers");
            int iA9 = c5.b.a(cursorI, FacebookMediationAdapter.KEY_ID);
            int iA10 = c5.b.a(cursorI, "state");
            int iA11 = c5.b.a(cursorI, "worker_class_name");
            int iA12 = c5.b.a(cursorI, "input_merger_class_name");
            int iA13 = c5.b.a(cursorI, "input");
            int iA14 = c5.b.a(cursorI, "output");
            sVar = sVarB;
            try {
                int iA15 = c5.b.a(cursorI, "initial_delay");
                int iA16 = c5.b.a(cursorI, "interval_duration");
                int iA17 = c5.b.a(cursorI, "flex_duration");
                int iA18 = c5.b.a(cursorI, "run_attempt_count");
                int iA19 = c5.b.a(cursorI, "backoff_policy");
                int iA20 = c5.b.a(cursorI, "backoff_delay_duration");
                int iA21 = c5.b.a(cursorI, "period_start_time");
                int iA22 = c5.b.a(cursorI, "minimum_retention_duration");
                int iA23 = c5.b.a(cursorI, "schedule_requested_at");
                int iA24 = c5.b.a(cursorI, "run_in_foreground");
                int iA25 = c5.b.a(cursorI, "out_of_quota_policy");
                if (cursorI.moveToFirst()) {
                    String string = cursorI.getString(iA9);
                    String string2 = cursorI.getString(iA11);
                    p5.b bVar = new p5.b();
                    bVar.f15191a = v.c(cursorI.getInt(iA));
                    bVar.f15192b = cursorI.getInt(iA2) != 0;
                    bVar.f15193c = cursorI.getInt(iA3) != 0;
                    bVar.d = cursorI.getInt(iA4) != 0;
                    bVar.f15194e = cursorI.getInt(iA5) != 0;
                    bVar.f15195f = cursorI.getLong(iA6);
                    bVar.f15196g = cursorI.getLong(iA7);
                    bVar.f15197h = v.a(cursorI.getBlob(iA8));
                    pVar = new p(string, string2);
                    pVar.f18895b = v.e(cursorI.getInt(iA10));
                    pVar.d = cursorI.getString(iA12);
                    pVar.f18897e = androidx.work.b.a(cursorI.getBlob(iA13));
                    pVar.f18898f = androidx.work.b.a(cursorI.getBlob(iA14));
                    pVar.f18899g = cursorI.getLong(iA15);
                    pVar.f18900h = cursorI.getLong(iA16);
                    pVar.f18901i = cursorI.getLong(iA17);
                    pVar.f18903k = cursorI.getInt(iA18);
                    pVar.f18904l = v.b(cursorI.getInt(iA19));
                    pVar.f18905m = cursorI.getLong(iA20);
                    pVar.f18906n = cursorI.getLong(iA21);
                    pVar.f18907o = cursorI.getLong(iA22);
                    pVar.f18908p = cursorI.getLong(iA23);
                    pVar.f18909q = cursorI.getInt(iA24) != 0;
                    pVar.f18910r = v.d(cursorI.getInt(iA25));
                    pVar.f18902j = bVar;
                } else {
                    pVar = null;
                }
                cursorI.close();
                sVar.m();
                return pVar;
            } catch (Throwable th2) {
                th = th2;
                cursorI.close();
                sVar.m();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            sVar = sVarB;
        }
    }

    public final ArrayList j(String str) {
        a5.s sVarB = a5.s.b(1, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        if (str == null) {
            sVarB.E(1);
        } else {
            sVarB.j(1, str);
        }
        RoomDatabase roomDatabase = this.f18913a;
        roomDatabase.b();
        Cursor cursorI = roomDatabase.i(sVarB);
        try {
            int iA = c5.b.a(cursorI, FacebookMediationAdapter.KEY_ID);
            int iA2 = c5.b.a(cursorI, "state");
            ArrayList arrayList = new ArrayList(cursorI.getCount());
            while (cursorI.moveToNext()) {
                p.a aVar = new p.a();
                aVar.f18911a = cursorI.getString(iA);
                aVar.f18912b = v.e(cursorI.getInt(iA2));
                arrayList.add(aVar);
            }
            cursorI.close();
            sVarB.m();
            return arrayList;
        } catch (Throwable th2) {
            cursorI.close();
            sVarB.m();
            throw th2;
        }
    }

    public final int k(long j10, String str) {
        RoomDatabase roomDatabase = this.f18913a;
        roomDatabase.b();
        g gVar = this.f18919h;
        d5.e eVarA = gVar.a();
        eVarA.s(1, j10);
        if (str == null) {
            eVarA.E(2);
        } else {
            eVarA.j(2, str);
        }
        roomDatabase.c();
        try {
            int iK = eVarA.k();
            roomDatabase.j();
            return iK;
        } finally {
            roomDatabase.g();
            gVar.c(eVarA);
        }
    }

    public final void l(String str, androidx.work.b bVar) throws Throwable {
        RoomDatabase roomDatabase = this.f18913a;
        roomDatabase.b();
        c cVar = this.d;
        d5.e eVarA = cVar.a();
        byte[] bArrB = androidx.work.b.b(bVar);
        if (bArrB == null) {
            eVarA.E(1);
        } else {
            eVarA.x(1, bArrB);
        }
        if (str == null) {
            eVarA.E(2);
        } else {
            eVarA.j(2, str);
        }
        roomDatabase.c();
        try {
            eVarA.k();
            roomDatabase.j();
        } finally {
            roomDatabase.g();
            cVar.c(eVarA);
        }
    }

    public final void m(long j10, String str) {
        RoomDatabase roomDatabase = this.f18913a;
        roomDatabase.b();
        d dVar = this.f18916e;
        d5.e eVarA = dVar.a();
        eVarA.s(1, j10);
        if (str == null) {
            eVarA.E(2);
        } else {
            eVarA.j(2, str);
        }
        roomDatabase.c();
        try {
            eVarA.k();
            roomDatabase.j();
        } finally {
            roomDatabase.g();
            dVar.c(eVarA);
        }
    }

    public final int n(WorkInfo$State workInfo$State, String... strArr) {
        RoomDatabase roomDatabase = this.f18913a;
        roomDatabase.b();
        StringBuilder sb2 = new StringBuilder("UPDATE workspec SET state=? WHERE id IN (");
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            sb2.append("?");
            if (i10 < length - 1) {
                sb2.append(",");
            }
        }
        sb2.append(")");
        String string = sb2.toString();
        roomDatabase.a();
        roomDatabase.b();
        d5.e eVarL = roomDatabase.f4171c.y().l(string);
        eVarL.s(1, v.f(workInfo$State));
        int i11 = 2;
        for (String str : strArr) {
            if (str == null) {
                eVarL.E(i11);
            } else {
                eVarL.j(i11, str);
            }
            i11++;
        }
        roomDatabase.c();
        try {
            int iK = eVarL.k();
            roomDatabase.j();
            return iK;
        } finally {
            roomDatabase.g();
        }
    }
}
