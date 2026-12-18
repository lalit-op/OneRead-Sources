package wb;

import android.content.ContentValues;
import android.content.Context;
import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.zzfs;
import com.google.android.gms.internal.measurement.zzft;
import com.google.android.gms.internal.measurement.zzgc;
import com.google.android.gms.internal.measurement.zzgd;
import com.google.android.gms.internal.measurement.zzop;
import com.google.android.gms.internal.measurement.zzpw;
import com.google.android.gms.internal.measurement.zzqr;
import com.google.android.gms.internal.measurement.zzra;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends z6 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String[] f18059f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f18060g = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f18061h = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;", "sgtm_upload_enabled", "ALTER TABLE apps ADD COLUMN sgtm_upload_enabled INTEGER;", "target_os_version", "ALTER TABLE apps ADD COLUMN target_os_version INTEGER;"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f18062i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f18063j = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f18064k = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f18065l = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f18066m = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    public final i d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v6 f18067e;

    public j(d7 d7Var) {
        super(d7Var);
        this.f18067e = new v6(this.f18367a.f18136n);
        this.f18367a.getClass();
        this.d = new i(this, this.f18367a.f18124a);
    }

    public static final void p(ContentValues contentValues, Object obj) {
        com.google.android.gms.common.internal.l.e("value");
        com.google.android.gms.common.internal.l.h(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put("value", (Double) obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x014b  */
    public final o A(String str, String str2) throws Throwable {
        l4 l4Var;
        Cursor cursor;
        Cursor cursor2;
        Boolean boolValueOf;
        l4 l4Var2 = this.f18367a;
        com.google.android.gms.common.internal.l.e(str);
        com.google.android.gms.common.internal.l.e(str2);
        b();
        c();
        Cursor cursor3 = null;
        try {
            Cursor cursorQuery = v().query("events", (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return null;
                }
                long j10 = cursorQuery.getLong(0);
                long j11 = cursorQuery.getLong(1);
                long j12 = cursorQuery.getLong(2);
                long j13 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                if (cursorQuery.isNull(7)) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                }
                l4Var = l4Var2;
                cursor2 = cursorQuery;
                try {
                    o oVar = new o(str, str2, j10, j11, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j12, j13, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                    if (cursor2.moveToNext()) {
                        i3 i3Var = l4Var.f18131i;
                        l4.g(i3Var);
                        i3Var.f18035f.b(i3.l(str), "Got multiple records for event aggregates, expected one. appId");
                    }
                    cursor2.close();
                    return oVar;
                } catch (SQLiteException e4) {
                    e = e4;
                } catch (Throwable th2) {
                    th = th2;
                    cursor3 = cursor2;
                    if (cursor3 != null) {
                        cursor3.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e10) {
                e = e10;
                l4Var = l4Var2;
                cursor2 = cursorQuery;
            } catch (Throwable th3) {
                th = th3;
                cursor2 = cursorQuery;
            }
            cursor = cursor2;
        } catch (SQLiteException e11) {
            e = e11;
            l4Var = l4Var2;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
        }
        try {
            i3 i3Var2 = l4Var.f18131i;
            l4.g(i3Var2);
            i3Var2.f18035f.d("Error querying events. appId", i3.l(str), l4Var.f18135m.d(str2), e);
            if (cursor != null) {
                cursor.close();
            }
            return null;
        } catch (Throwable th5) {
            th = th5;
            cursor3 = cursor;
            if (cursor3 != null) {
                cursor3.close();
            }
            throw th;
        }
    }

    public final i7 B(String str, String str2) throws Throwable {
        Cursor cursorQuery;
        l4 l4Var = this.f18367a;
        com.google.android.gms.common.internal.l.e(str);
        com.google.android.gms.common.internal.l.e(str2);
        b();
        c();
        Cursor cursor = null;
        try {
            cursorQuery = v().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    long j10 = cursorQuery.getLong(0);
                    Object objC = C(cursorQuery, 1);
                    if (objC == null) {
                        cursorQuery.close();
                        return null;
                    }
                    i7 i7Var = new i7(str, cursorQuery.getString(2), str2, j10, objC);
                    if (cursorQuery.moveToNext()) {
                        i3 i3Var = l4Var.f18131i;
                        l4.g(i3Var);
                        i3Var.f18035f.b(i3.l(str), "Got multiple records for user property, expected one. appId");
                    }
                    cursorQuery.close();
                    return i7Var;
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                }
            } catch (SQLiteException e4) {
                e = e4;
                i3 i3Var2 = l4Var.f18131i;
                l4.g(i3Var2);
                i3Var2.f18035f.d("Error querying user property. appId", i3.l(str), l4Var.f18135m.f(str2), e);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            }
        } catch (SQLiteException e10) {
            e = e10;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
        th = th2;
        cursor = cursorQuery;
        if (cursor != null) {
            cursor.close();
        }
        throw th;
    }

    public final Object C(Cursor cursor, int i10) {
        int type = cursor.getType(i10);
        l4 l4Var = this.f18367a;
        if (type == 0) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18035f.a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i10));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i10));
        }
        if (type == 3) {
            return cursor.getString(i10);
        }
        if (type == 4) {
            i3 i3Var2 = l4Var.f18131i;
            l4.g(i3Var2);
            i3Var2.f18035f.a("Loaded invalid blob type value, ignoring it");
            return null;
        }
        i3 i3Var3 = l4Var.f18131i;
        l4.g(i3Var3);
        i3Var3.f18035f.b(Integer.valueOf(type), "Loaded invalid unknown value type, ignoring it");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x003f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    public final String D() throws Throwable {
        SQLiteException e4;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseV = v();
        ?? r3 = 0;
        try {
            try {
                cursorRawQuery = sQLiteDatabaseV.rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        return null;
                    }
                    String string = cursorRawQuery.getString(0);
                    cursorRawQuery.close();
                    return string;
                } catch (SQLiteException e10) {
                    e4 = e10;
                    i3 i3Var = this.f18367a.f18131i;
                    l4.g(i3Var);
                    i3Var.f18035f.b(e4, "Database error getting next bundle app id");
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (SQLiteException e11) {
                e4 = e11;
                cursorRawQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (r3 != 0) {
                    r3.close();
                }
                throw th;
            }
        } catch (Throwable th3) {
            r3 = sQLiteDatabaseV;
            th = th3;
            if (r3 != 0) {
                r3.close();
            }
            throw th;
        }
    }

    public final List E(String str, String str2, String str3) {
        com.google.android.gms.common.internal.l.e(str);
        b();
        c();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb2 = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb2.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb2.append(" and name glob ?");
        }
        return F(sb2.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final List F(String str, String[] strArr) {
        d7 d7Var = this.f18495b;
        l4 l4Var = this.f18367a;
        b();
        c();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                l4Var.getClass();
                cursorQuery = v().query("conditional_properties", new String[]{"app_id", "origin", "name", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, str, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                while (arrayList.size() < 1000) {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objC = C(cursorQuery, 3);
                    boolean z10 = cursorQuery.getInt(4) != 0;
                    String string4 = cursorQuery.getString(5);
                    long j10 = cursorQuery.getLong(6);
                    f7 f7Var = d7Var.f17931g;
                    f7 f7Var2 = d7Var.f17931g;
                    d7.D(f7Var);
                    byte[] blob = cursorQuery.getBlob(7);
                    Parcelable.Creator<s> creator = s.CREATOR;
                    s sVar = (s) f7Var.s(blob, creator);
                    long j11 = cursorQuery.getLong(8);
                    d7.D(f7Var2);
                    s sVar2 = (s) f7Var2.s(cursorQuery.getBlob(9), creator);
                    long j12 = cursorQuery.getLong(10);
                    long j13 = cursorQuery.getLong(11);
                    d7.D(f7Var2);
                    arrayList.add(new c(string, string2, new g7(j12, objC, string3, string2), j11, z10, string4, sVar, j10, sVar2, j13, (s) f7Var2.s(cursorQuery.getBlob(12), creator)));
                    if (!cursorQuery.moveToNext()) {
                        cursorQuery.close();
                        return arrayList;
                    }
                }
                i3 i3Var = l4Var.f18131i;
                l4.g(i3Var);
                i3Var.f18035f.b(1000, "Read more than the max allowed conditional properties, ignoring extra");
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e4) {
                i3 i3Var2 = l4Var.f18131i;
                l4.g(i3Var2);
                i3Var2.f18035f.b(e4, "Error querying conditional user property value");
                List listEmptyList = Collections.emptyList();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return listEmptyList;
            }
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    public final List G(String str) {
        l4 l4Var = this.f18367a;
        com.google.android.gms.common.internal.l.e(str);
        b();
        c();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                l4Var.getClass();
                cursorQuery = v().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
                if (!cursorQuery.moveToFirst()) {
                    cursorQuery.close();
                    return arrayList;
                }
                do {
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    if (string2 == null) {
                        string2 = "";
                    }
                    String str2 = string2;
                    long j10 = cursorQuery.getLong(2);
                    Object objC = C(cursorQuery, 3);
                    if (objC == null) {
                        i3 i3Var = l4Var.f18131i;
                        l4.g(i3Var);
                        i3Var.f18035f.b(i3.l(str), "Read invalid user property value, ignoring it. appId");
                    } else {
                        arrayList.add(new i7(str, str2, string, j10, objC));
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
                return arrayList;
            } catch (SQLiteException e4) {
                i3 i3Var2 = l4Var.f18131i;
                l4.g(i3Var2);
                i3Var2.f18035f.c(i3.l(str), "Error querying user properties. appId", e4);
                List listEmptyList = Collections.emptyList();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return listEmptyList;
            }
        } catch (Throwable th2) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0116  */
    /* JADX WARN: Code duplicated, block: B:47:0x011d  */
    public final List H(String str, String str2, String str3) throws Throwable {
        Cursor cursorQuery;
        String string;
        l4 l4Var = this.f18367a;
        com.google.android.gms.common.internal.l.e(str);
        b();
        c();
        ArrayList arrayList = new ArrayList();
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                try {
                    arrayList2.add(str);
                    StringBuilder sb2 = new StringBuilder("app_id=?");
                    if (!TextUtils.isEmpty(str2)) {
                        arrayList2.add(str2);
                        sb2.append(" and origin=?");
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        arrayList2.add(str3 + "*");
                        sb2.append(" and name glob ?");
                    }
                    String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                    String string2 = sb2.toString();
                    l4Var.getClass();
                    cursorQuery = v().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, string2, strArr, null, null, "rowid", "1001");
                    try {
                        try {
                            if (!cursorQuery.moveToFirst()) {
                                cursorQuery.close();
                                return arrayList;
                            }
                            string = str2;
                            do {
                                try {
                                    int size = arrayList.size();
                                    i3 i3Var = l4Var.f18131i;
                                    if (size >= 1000) {
                                        l4.g(i3Var);
                                        i3Var.f18035f.b(1000, "Read more than the max allowed user properties, ignoring excess");
                                        break;
                                    }
                                    String string3 = cursorQuery.getString(0);
                                    long j10 = cursorQuery.getLong(1);
                                    Object objC = C(cursorQuery, 2);
                                    string = cursorQuery.getString(3);
                                    if (objC == null) {
                                        l4.g(i3Var);
                                        i3Var.f18035f.d("(2)Read invalid user property value, ignoring it", i3.l(str), string, str3);
                                    } else {
                                        arrayList.add(new i7(str, string, string3, j10, objC));
                                    }
                                } catch (SQLiteException e4) {
                                    e = e4;
                                    i3 i3Var2 = l4Var.f18131i;
                                    l4.g(i3Var2);
                                    i3Var2.f18035f.d("(2)Error querying user properties", i3.l(str), string, e);
                                    List listEmptyList = Collections.emptyList();
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    return listEmptyList;
                                }
                            } while (cursorQuery.moveToNext());
                            cursorQuery.close();
                            return arrayList;
                        } catch (SQLiteException e10) {
                            e = e10;
                            string = str2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e11) {
                    e = e11;
                    string = str2;
                    cursorQuery = null;
                    i3 i3Var3 = l4Var.f18131i;
                    l4.g(i3Var3);
                    i3Var3.f18035f.d("(2)Error querying user properties", i3.l(str), string, e);
                    List listEmptyList2 = Collections.emptyList();
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return listEmptyList2;
                }
            } catch (Throwable th3) {
                th = th3;
                cursorQuery = null;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            e = e12;
        }
    }

    public final void I() {
        c();
        v().beginTransaction();
    }

    public final void J() {
        c();
        v().endTransaction();
    }

    public final void K(List list) {
        b();
        c();
        if (list.size() == 0) {
            throw new IllegalArgumentException("Given Integer is zero");
        }
        if (k()) {
            String strI = androidx.appcompat.widget.wps.fc.codec.a.i("(", TextUtils.join(",", list), ")");
            long jQ = q("SELECT COUNT(1) FROM queue WHERE rowid IN " + strI + " AND retry_count =  2147483647 LIMIT 1", null);
            l4 l4Var = this.f18367a;
            if (jQ > 0) {
                i3 i3Var = l4Var.f18131i;
                l4.g(i3Var);
                i3Var.f18038i.a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                v().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + strI + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e4) {
                i3 i3Var2 = l4Var.f18131i;
                l4.g(i3Var2);
                i3Var2.f18035f.b(e4, "Error incrementing retry count. error");
            }
        }
    }

    public final void L() {
        b();
        c();
        if (k()) {
            d7 d7Var = this.f18495b;
            long jA = d7Var.f17933i.f18182e.a();
            l4 l4Var = this.f18367a;
            l4Var.f18136n.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (Math.abs(jElapsedRealtime - jA) > ((Long) w2.f18419z.a(null)).longValue()) {
                d7Var.f17933i.f18182e.b(jElapsedRealtime);
                b();
                c();
                if (k()) {
                    SQLiteDatabase sQLiteDatabaseV = v();
                    l4Var.f18136n.getClass();
                    int iDelete = sQLiteDatabaseV.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(((Long) w2.E.a(null)).longValue())});
                    if (iDelete > 0) {
                        i3 i3Var = l4Var.f18131i;
                        l4.g(i3Var);
                        i3Var.f18043n.b(Integer.valueOf(iDelete), "Deleted stale rows. rowsDeleted");
                    }
                }
            }
        }
    }

    @Override // wb.z6
    public final void f() {
    }

    public final void g(String str, String str2) {
        com.google.android.gms.common.internal.l.e(str);
        com.google.android.gms.common.internal.l.e(str2);
        b();
        c();
        try {
            v().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e4) {
            l4 l4Var = this.f18367a;
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18035f.d("Error deleting user property. appId", i3.l(str), l4Var.f18135m.f(str2), e4);
        }
    }

    public final void h() {
        c();
        v().setTransactionSuccessful();
    }

    public final void i(y4 y4Var) {
        b();
        c();
        String strE = y4Var.E();
        com.google.android.gms.common.internal.l.h(strE);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strE);
        contentValues.put("app_instance_id", y4Var.F());
        contentValues.put("gmp_app_id", y4Var.I());
        l4 l4Var = y4Var.f18469a;
        k4 k4Var = l4Var.f18132j;
        l4.g(k4Var);
        k4Var.b();
        contentValues.put("resettable_device_id_hash", y4Var.f18472e);
        k4 k4Var2 = l4Var.f18132j;
        l4.g(k4Var2);
        k4Var2.b();
        contentValues.put("last_bundle_index", Long.valueOf(y4Var.f18474g));
        k4 k4Var3 = l4Var.f18132j;
        l4.g(k4Var3);
        k4Var3.b();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(y4Var.f18475h));
        k4 k4Var4 = l4Var.f18132j;
        l4.g(k4Var4);
        k4Var4.b();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(y4Var.f18476i));
        contentValues.put("app_version", y4Var.G());
        k4 k4Var5 = l4Var.f18132j;
        l4.g(k4Var5);
        k4Var5.b();
        contentValues.put("app_store", y4Var.f18479l);
        k4 k4Var6 = l4Var.f18132j;
        l4.g(k4Var6);
        k4Var6.b();
        contentValues.put("gmp_version", Long.valueOf(y4Var.f18480m));
        k4 k4Var7 = l4Var.f18132j;
        l4.g(k4Var7);
        k4Var7.b();
        contentValues.put("dev_cert_hash", Long.valueOf(y4Var.f18481n));
        k4 k4Var8 = l4Var.f18132j;
        l4.g(k4Var8);
        k4Var8.b();
        contentValues.put("measurement_enabled", Boolean.valueOf(y4Var.f18482o));
        k4 k4Var9 = l4Var.f18132j;
        l4.g(k4Var9);
        k4Var9.b();
        contentValues.put("day", Long.valueOf(y4Var.x));
        k4 k4Var10 = l4Var.f18132j;
        l4.g(k4Var10);
        k4Var10.b();
        contentValues.put("daily_public_events_count", Long.valueOf(y4Var.f18490y));
        l4.g(k4Var10);
        k4Var10.b();
        contentValues.put("daily_events_count", Long.valueOf(y4Var.f18491z));
        l4.g(k4Var10);
        k4Var10.b();
        contentValues.put("daily_conversions_count", Long.valueOf(y4Var.A));
        k4 k4Var11 = l4Var.f18132j;
        l4.g(k4Var11);
        k4Var11.b();
        contentValues.put("config_fetched_time", Long.valueOf(y4Var.F));
        k4 k4Var12 = l4Var.f18132j;
        l4.g(k4Var12);
        k4Var12.b();
        contentValues.put("failed_config_fetch_time", Long.valueOf(y4Var.G));
        contentValues.put("app_version_int", Long.valueOf(y4Var.A()));
        contentValues.put("firebase_instance_id", y4Var.H());
        l4.g(k4Var10);
        k4Var10.b();
        contentValues.put("daily_error_events_count", Long.valueOf(y4Var.B));
        l4.g(k4Var10);
        k4Var10.b();
        contentValues.put("daily_realtime_events_count", Long.valueOf(y4Var.C));
        l4.g(k4Var10);
        k4Var10.b();
        contentValues.put("health_monitor_sample", y4Var.D);
        k4 k4Var13 = l4Var.f18132j;
        l4.g(k4Var13);
        k4Var13.b();
        contentValues.put("android_id", (Long) 0L);
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(y4Var.y()));
        contentValues.put("admob_app_id", y4Var.C());
        contentValues.put("dynamite_version", Long.valueOf(y4Var.B()));
        k4 k4Var14 = l4Var.f18132j;
        l4.g(k4Var14);
        k4Var14.b();
        contentValues.put("session_stitching_token", y4Var.f18487u);
        contentValues.put("sgtm_upload_enabled", Boolean.valueOf(y4Var.z()));
        k4 k4Var15 = l4Var.f18132j;
        l4.g(k4Var15);
        k4Var15.b();
        contentValues.put("target_os_version", Long.valueOf(y4Var.f18489w));
        k4 k4Var16 = l4Var.f18132j;
        l4.g(k4Var16);
        k4Var16.b();
        ArrayList arrayList = y4Var.t;
        l4 l4Var2 = this.f18367a;
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                i3 i3Var = l4Var2.f18131i;
                l4.g(i3Var);
                i3Var.f18038i.b(strE, "Safelisted events should not be an empty list. appId");
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", arrayList));
            }
        }
        zzop.zzc();
        f fVar = l4Var2.f18129g;
        i3 i3Var2 = l4Var2.f18131i;
        if (fVar.k(null, w2.f18389h0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        try {
            SQLiteDatabase sQLiteDatabaseV = v();
            if (sQLiteDatabaseV.update("apps", contentValues, "app_id = ?", new String[]{strE}) == 0 && sQLiteDatabaseV.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                l4.g(i3Var2);
                i3Var2.f18035f.b(i3.l(strE), "Failed to insert/update app (got -1). appId");
            }
        } catch (SQLiteException e4) {
            l4.g(i3Var2);
            i3Var2.f18035f.c(i3.l(strE), "Error storing app. appId", e4);
        }
    }

    public final void j(o oVar) {
        l4 l4Var = this.f18367a;
        com.google.android.gms.common.internal.l.h(oVar);
        b();
        c();
        ContentValues contentValues = new ContentValues();
        String str = oVar.f18225a;
        contentValues.put("app_id", str);
        contentValues.put("name", oVar.f18226b);
        contentValues.put("lifetime_count", Long.valueOf(oVar.f18227c));
        contentValues.put("current_bundle_count", Long.valueOf(oVar.d));
        contentValues.put("last_fire_timestamp", Long.valueOf(oVar.f18229f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(oVar.f18230g));
        contentValues.put("last_bundled_day", oVar.f18231h);
        contentValues.put("last_sampled_complex_event_id", oVar.f18232i);
        contentValues.put("last_sampling_rate", oVar.f18233j);
        contentValues.put("current_session_count", Long.valueOf(oVar.f18228e));
        Boolean bool = oVar.f18234k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (v().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                i3 i3Var = l4Var.f18131i;
                l4.g(i3Var);
                i3Var.f18035f.b(i3.l(str), "Failed to insert/update event aggregates (got -1). appId");
            }
        } catch (SQLiteException e4) {
            i3 i3Var2 = l4Var.f18131i;
            l4.g(i3Var2);
            i3Var2.f18035f.c(i3.l(str), "Error storing event aggregates. appId", e4);
        }
    }

    public final boolean k() {
        l4 l4Var = this.f18367a;
        Context context = l4Var.f18124a;
        l4Var.getClass();
        return context.getDatabasePath("google_app_measurement.db").exists();
    }

    public final void l(String str, Long l10, long j10, zzft zzftVar) {
        b();
        c();
        com.google.android.gms.common.internal.l.h(zzftVar);
        com.google.android.gms.common.internal.l.e(str);
        byte[] bArrZzbx = zzftVar.zzbx();
        l4 l4Var = this.f18367a;
        i3 i3Var = l4Var.f18131i;
        i3 i3Var2 = l4Var.f18131i;
        l4.g(i3Var);
        i3Var.f18043n.c(l4Var.f18135m.d(str), "Saving complex main event, appId, data size", Integer.valueOf(bArrZzbx.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l10);
        contentValues.put("children_to_process", Long.valueOf(j10));
        contentValues.put("main_event", bArrZzbx);
        try {
            if (v().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                l4.g(i3Var2);
                i3Var2.f18035f.b(i3.l(str), "Failed to insert complex main event (got -1). appId");
            }
        } catch (SQLiteException e4) {
            l4.g(i3Var2);
            i3Var2.f18035f.c(i3.l(str), "Error storing complex main event. appId", e4);
        }
    }

    public final boolean m(c cVar) throws Throwable {
        b();
        c();
        String str = cVar.f17891a;
        com.google.android.gms.common.internal.l.h(str);
        i7 i7VarB = B(str, cVar.f17893c.f18010b);
        l4 l4Var = this.f18367a;
        if (i7VarB == null) {
            long jQ = q("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            l4Var.getClass();
            if (jQ >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", cVar.f17892b);
        contentValues.put("name", cVar.f17893c.f18010b);
        Object objS = cVar.f17893c.s();
        com.google.android.gms.common.internal.l.h(objS);
        p(contentValues, objS);
        contentValues.put("active", Boolean.valueOf(cVar.f17894e));
        contentValues.put("trigger_event_name", cVar.f17895f);
        contentValues.put("trigger_timeout", Long.valueOf(cVar.f17897h));
        k7 k7Var = l4Var.f18134l;
        i3 i3Var = l4Var.f18131i;
        l4.e(k7Var);
        k7Var.getClass();
        contentValues.put("timed_out_event", k7.U(cVar.f17896g));
        contentValues.put("creation_timestamp", Long.valueOf(cVar.d));
        k7 k7Var2 = l4Var.f18134l;
        l4.e(k7Var2);
        s sVar = cVar.f17898i;
        k7Var2.getClass();
        contentValues.put("triggered_event", k7.U(sVar));
        contentValues.put("triggered_timestamp", Long.valueOf(cVar.f17893c.f18011c));
        contentValues.put("time_to_live", Long.valueOf(cVar.f17899j));
        l4.e(k7Var2);
        k7Var2.getClass();
        contentValues.put("expired_event", k7.U(cVar.f17900k));
        try {
            if (v().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                l4.g(i3Var);
                i3Var.f18035f.b(i3.l(str), "Failed to insert/update conditional user property (got -1)");
            }
        } catch (SQLiteException e4) {
            l4.g(i3Var);
            i3Var.f18035f.c(i3.l(str), "Error storing conditional user property", e4);
        }
        return true;
    }

    public final boolean n(i7 i7Var) throws Throwable {
        b();
        c();
        String str = i7Var.f18055a;
        String str2 = i7Var.f18057c;
        i7 i7VarB = B(str, str2);
        l4 l4Var = this.f18367a;
        String str3 = i7Var.f18056b;
        if (i7VarB == null) {
            if (k7.Q(str2)) {
                if (q("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{str}) >= l4Var.f18129g.f(str, w2.H, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(str2)) {
                long jQ = q("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{str, str3});
                l4Var.getClass();
                if (jQ >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", str3);
        contentValues.put("name", str2);
        contentValues.put("set_timestamp", Long.valueOf(i7Var.d));
        p(contentValues, i7Var.f18058e);
        try {
            if (v().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                i3 i3Var = l4Var.f18131i;
                l4.g(i3Var);
                i3Var.f18035f.b(i3.l(str), "Failed to insert/update user property (got -1). appId");
            }
        } catch (SQLiteException e4) {
            i3 i3Var2 = l4Var.f18131i;
            l4.g(i3Var2);
            i3Var2.f18035f.c(i3.l(str), "Error storing user property. appId", e4);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0200  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void o(long j10, long j11, b7 b7Var) throws Throwable {
        SQLiteException sQLiteException;
        AbstractWindowedCursor abstractWindowedCursor;
        Cursor cursorRawQuery;
        String string;
        String str;
        String[] strArr;
        l4 l4Var = this.f18367a;
        b();
        c();
        AbstractWindowedCursor abstractWindowedCursor2 = 0;
        String string2 = null;
        String str2 = null;
        try {
            SQLiteDatabase sQLiteDatabaseV = v();
            try {
                if (TextUtils.isEmpty(null)) {
                    cursorRawQuery = sQLiteDatabaseV.rawQuery("select app_id, metadata_fingerprint from raw_events where " + (j11 != -1 ? "rowid <= ? and " : "") + "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;", j11 != -1 ? new String[]{String.valueOf(j11), String.valueOf(j10)} : new String[]{String.valueOf(j10)});
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        return;
                    } else {
                        string2 = cursorRawQuery.getString(0);
                        string = cursorRawQuery.getString(1);
                    }
                } else {
                    cursorRawQuery = sQLiteDatabaseV.rawQuery("select metadata_fingerprint from raw_events where app_id = ?" + (j11 != -1 ? " and rowid <= ?" : "") + " order by rowid limit 1;", j11 != -1 ? new String[]{null, String.valueOf(j11)} : new String[]{null});
                    if (!cursorRawQuery.moveToFirst()) {
                        cursorRawQuery.close();
                        return;
                    }
                    string = cursorRawQuery.getString(0);
                }
                cursorRawQuery.close();
                Cursor cursorQuery = sQLiteDatabaseV.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{string2, string}, null, null, "rowid", "2");
                if (!cursorQuery.moveToFirst()) {
                    i3 i3Var = l4Var.f18131i;
                    l4.g(i3Var);
                    i3Var.f18035f.b(i3.l(string2), "Raw event metadata record is missing. appId");
                    cursorQuery.close();
                    return;
                }
                try {
                    zzgd zzgdVar = (zzgd) ((zzgc) f7.u(zzgd.zzu(), cursorQuery.getBlob(0))).zzaD();
                    if (cursorQuery.moveToNext()) {
                        i3 i3Var2 = l4Var.f18131i;
                        l4.g(i3Var2);
                        i3Var2.f18038i.b(i3.l(string2), "Get multiple raw event metadata records, expected one. appId");
                    }
                    cursorQuery.close();
                    com.google.android.gms.common.internal.l.h(zzgdVar);
                    b7Var.f17887a = zzgdVar;
                    if (j11 != -1) {
                        str = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                        strArr = new String[]{string2, string, String.valueOf(j11)};
                    } else {
                        str = "app_id = ? and metadata_fingerprint = ?";
                        strArr = new String[]{string2, string};
                    }
                    Cursor cursorQuery2 = sQLiteDatabaseV.query("raw_events", new String[]{"rowid", "name", "timestamp", "data"}, str, strArr, null, null, "rowid", null);
                    if (!cursorQuery2.moveToFirst()) {
                        i3 i3Var3 = l4Var.f18131i;
                        l4.g(i3Var3);
                        i3Var3.f18038i.b(i3.l(string2), "Raw event data disappeared while in transaction. appId");
                        cursorQuery2.close();
                        return;
                    }
                    do {
                        long j12 = cursorQuery2.getLong(0);
                        try {
                            zzfs zzfsVar = (zzfs) f7.u(zzft.zze(), cursorQuery2.getBlob(3));
                            zzfsVar.zzi(cursorQuery2.getString(1));
                            zzfsVar.zzm(cursorQuery2.getLong(2));
                            if (!b7Var.a((zzft) zzfsVar.zzaD(), j12)) {
                                cursorQuery2.close();
                                return;
                            }
                        } catch (IOException e4) {
                            i3 i3Var4 = l4Var.f18131i;
                            l4.g(i3Var4);
                            i3Var4.f18035f.c(i3.l(string2), "Data loss. Failed to merge raw event. appId", e4);
                        }
                    } while (cursorQuery2.moveToNext());
                    cursorQuery2.close();
                } catch (IOException e10) {
                    i3 i3Var5 = l4Var.f18131i;
                    l4.g(i3Var5);
                    i3Var5.f18035f.c(i3.l(string2), "Data loss. Failed to merge raw event metadata. appId", e10);
                    cursorQuery.close();
                }
            } catch (SQLiteException e11) {
                sQLiteException = e11;
                abstractWindowedCursor = "select metadata_fingerprint from raw_events where app_id = ?";
                str2 = null;
                try {
                    i3 i3Var6 = l4Var.f18131i;
                    l4.g(i3Var6);
                    i3Var6.f18035f.c(i3.l(str2), "Data loss. Error selecting raw event. appId", sQLiteException);
                    if (abstractWindowedCursor != 0) {
                        abstractWindowedCursor.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    abstractWindowedCursor2 = abstractWindowedCursor;
                    if (abstractWindowedCursor2 != 0) {
                        abstractWindowedCursor2.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                abstractWindowedCursor2 = "select metadata_fingerprint from raw_events where app_id = ?";
                if (abstractWindowedCursor2 != 0) {
                    abstractWindowedCursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e12) {
            sQLiteException = e12;
            abstractWindowedCursor = 0;
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final long q(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = v().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j10 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j10;
            } catch (SQLiteException e4) {
                i3 i3Var = this.f18367a.f18131i;
                l4.g(i3Var);
                i3Var.f18035f.c(str, "Database error", e4);
                throw e4;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }

    public final void r(String str, String str2) {
        com.google.android.gms.common.internal.l.e(str);
        com.google.android.gms.common.internal.l.e(str2);
        b();
        c();
        try {
            v().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e4) {
            l4 l4Var = this.f18367a;
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18035f.d("Error deleting conditional property", i3.l(str), l4Var.f18135m.f(str2), e4);
        }
    }

    public final long s(String str, String[] strArr, long j10) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = v().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    cursorRawQuery.close();
                    return j10;
                }
                long j11 = cursorRawQuery.getLong(0);
                cursorRawQuery.close();
                return j11;
            } catch (SQLiteException e4) {
                i3 i3Var = this.f18367a.f18131i;
                l4.g(i3Var);
                i3Var.f18035f.c(str, "Database error", e4);
                throw e4;
            }
        } catch (Throwable th2) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th2;
        }
    }

    public final long t(String str) {
        l4 l4Var = this.f18367a;
        com.google.android.gms.common.internal.l.e(str);
        com.google.android.gms.common.internal.l.e("first_open_count");
        b();
        c();
        SQLiteDatabase sQLiteDatabaseV = v();
        sQLiteDatabaseV.beginTransaction();
        long j10 = 0;
        try {
            try {
                long jS = s("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
                if (jS == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("app_id", str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseV.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        i3 i3Var = l4Var.f18131i;
                        l4.g(i3Var);
                        i3Var.f18035f.c(i3.l(str), "Failed to insert column (got -1). appId", "first_open_count");
                        return -1L;
                    }
                    jS = 0;
                    i3 i3Var2 = l4Var.f18131i;
                    l4.g(i3Var2);
                    i3Var2.f18035f.d("Error inserting column. appId", i3.l(str), "first_open_count", e);
                    return j10;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", Long.valueOf(jS + 1));
                    if (sQLiteDatabaseV.update("app2", contentValues2, "app_id = ?", new String[]{str}) != 0) {
                        sQLiteDatabaseV.setTransactionSuccessful();
                        return jS;
                    }
                    i3 i3Var3 = l4Var.f18131i;
                    l4.g(i3Var3);
                    i3Var3.f18035f.c(i3.l(str), "Failed to update column (got 0). appId", "first_open_count");
                    return -1L;
                } catch (SQLiteException e4) {
                    e = e4;
                    j10 = jS;
                }
            } finally {
                sQLiteDatabaseV.endTransaction();
            }
        } catch (SQLiteException e10) {
            e = e10;
        }
    }

    public final long u(String str) {
        com.google.android.gms.common.internal.l.e(str);
        return s("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    public final SQLiteDatabase v() {
        b();
        try {
            return this.d.getWritableDatabase();
        } catch (SQLiteException e4) {
            i3 i3Var = this.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18038i.b(e4, "Error opening database");
            throw e4;
        }
    }

    public final y4 w(String str) throws Throwable {
        Cursor cursorQuery;
        l4 l4Var = this.f18367a;
        com.google.android.gms.common.internal.l.e(str);
        b();
        c();
        Cursor cursor = null;
        try {
            boolean z10 = true;
            cursorQuery = v().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", "app_version", "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token", "sgtm_upload_enabled", "target_os_version"}, "app_id=?", new String[]{str}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    y4 y4Var = new y4(this.f18495b.f17936l, str);
                    l4 l4Var2 = y4Var.f18469a;
                    y4Var.b(cursorQuery.getString(0));
                    y4Var.p(cursorQuery.getString(1));
                    y4Var.w(cursorQuery.getString(2));
                    y4Var.t(cursorQuery.getLong(3));
                    y4Var.u(cursorQuery.getLong(4));
                    y4Var.s(cursorQuery.getLong(5));
                    y4Var.d(cursorQuery.getString(6));
                    y4Var.c(cursorQuery.getString(7));
                    y4Var.q(cursorQuery.getLong(8));
                    y4Var.m(cursorQuery.getLong(9));
                    y4Var.v(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                    y4Var.l(cursorQuery.getLong(11));
                    y4Var.j(cursorQuery.getLong(12));
                    y4Var.i(cursorQuery.getLong(13));
                    y4Var.g(cursorQuery.getLong(14));
                    y4Var.f(cursorQuery.getLong(15));
                    long j10 = cursorQuery.getLong(16);
                    k4 k4Var = l4Var2.f18132j;
                    l4.g(k4Var);
                    k4Var.b();
                    y4Var.E |= y4Var.G != j10;
                    y4Var.G = j10;
                    y4Var.e(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                    y4Var.o(cursorQuery.getString(18));
                    y4Var.h(cursorQuery.getLong(19));
                    y4Var.k(cursorQuery.getLong(20));
                    y4Var.r(cursorQuery.getString(21));
                    boolean z11 = cursorQuery.isNull(23) || cursorQuery.getInt(23) != 0;
                    k4 k4Var2 = l4Var2.f18132j;
                    l4.g(k4Var2);
                    k4Var2.b();
                    y4Var.E |= y4Var.f18483p != z11;
                    y4Var.f18483p = z11;
                    y4Var.a(cursorQuery.getString(24));
                    y4Var.n(cursorQuery.isNull(25) ? 0L : cursorQuery.getLong(25));
                    if (!cursorQuery.isNull(26)) {
                        y4Var.x(Arrays.asList(cursorQuery.getString(26).split(",", -1)));
                    }
                    zzqr.zzc();
                    boolean zK = l4Var.f18129g.k(str, w2.f18397l0);
                    f fVar = l4Var.f18129g;
                    if (zK || fVar.k(null, w2.f18393j0)) {
                        String string = cursorQuery.getString(28);
                        k4 k4Var3 = l4Var2.f18132j;
                        l4.g(k4Var3);
                        k4Var3.b();
                        y4Var.E |= !a.m.R0(y4Var.f18487u, string);
                        y4Var.f18487u = string;
                    }
                    zzra.zzc();
                    if (fVar.k(null, w2.f18399m0)) {
                        boolean z12 = (cursorQuery.isNull(29) || cursorQuery.getInt(29) == 0) ? false : true;
                        k4 k4Var4 = l4Var2.f18132j;
                        l4.g(k4Var4);
                        k4Var4.b();
                        y4Var.E |= y4Var.f18488v != z12;
                        y4Var.f18488v = z12;
                    }
                    zzpw.zzc();
                    if (fVar.k(null, w2.f18416x0)) {
                        long j11 = cursorQuery.getLong(30);
                        k4 k4Var5 = l4Var2.f18132j;
                        l4.g(k4Var5);
                        k4Var5.b();
                        boolean z13 = y4Var.E;
                        if (y4Var.f18489w == j11) {
                            z10 = false;
                        }
                        y4Var.E = z10 | z13;
                        y4Var.f18489w = j11;
                    }
                    k4 k4Var6 = l4Var2.f18132j;
                    l4.g(k4Var6);
                    k4Var6.b();
                    y4Var.E = false;
                    if (cursorQuery.moveToNext()) {
                        i3 i3Var = l4Var.f18131i;
                        l4.g(i3Var);
                        i3Var.f18035f.b(i3.l(str), "Got multiple records for app, expected one. appId");
                    }
                    cursorQuery.close();
                    return y4Var;
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                }
            } catch (SQLiteException e4) {
                e = e4;
                i3 i3Var2 = l4Var.f18131i;
                l4.g(i3Var2);
                i3Var2.f18035f.c(i3.l(str), "Error querying app. appId", e);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            }
        } catch (SQLiteException e10) {
            e = e10;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
        th = th2;
        cursor = cursorQuery;
        if (cursor != null) {
            cursor.close();
        }
        throw th;
    }

    public final c x(String str, String str2) throws Throwable {
        Cursor cursorQuery;
        d7 d7Var = this.f18495b;
        l4 l4Var = this.f18367a;
        com.google.android.gms.common.internal.l.e(str);
        com.google.android.gms.common.internal.l.e(str2);
        b();
        c();
        Cursor cursor = null;
        try {
            cursorQuery = v().query("conditional_properties", new String[]{"origin", "value", "active", "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                try {
                    if (!cursorQuery.moveToFirst()) {
                        cursorQuery.close();
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str3 = string;
                    Object objC = C(cursorQuery, 1);
                    boolean z10 = cursorQuery.getInt(2) != 0;
                    String string2 = cursorQuery.getString(3);
                    long j10 = cursorQuery.getLong(4);
                    f7 f7Var = d7Var.f17931g;
                    f7 f7Var2 = d7Var.f17931g;
                    d7.D(f7Var);
                    byte[] blob = cursorQuery.getBlob(5);
                    Parcelable.Creator<s> creator = s.CREATOR;
                    s sVar = (s) f7Var.s(blob, creator);
                    long j11 = cursorQuery.getLong(6);
                    d7.D(f7Var2);
                    s sVar2 = (s) f7Var2.s(cursorQuery.getBlob(7), creator);
                    long j12 = cursorQuery.getLong(8);
                    long j13 = cursorQuery.getLong(9);
                    d7.D(f7Var2);
                    c cVar = new c(str, str3, new g7(j12, objC, str2, str3), j11, z10, string2, sVar, j10, sVar2, j13, (s) f7Var2.s(cursorQuery.getBlob(10), creator));
                    if (cursorQuery.moveToNext()) {
                        i3 i3Var = l4Var.f18131i;
                        l4.g(i3Var);
                        i3Var.f18035f.c(i3.l(str), "Got multiple records for conditional property, expected one", l4Var.f18135m.f(str2));
                    }
                    cursorQuery.close();
                    return cVar;
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                }
            } catch (SQLiteException e4) {
                e = e4;
                i3 i3Var2 = l4Var.f18131i;
                l4.g(i3Var2);
                i3Var2.f18035f.d("Error querying conditional property", i3.l(str), l4Var.f18135m.f(str2), e);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return null;
            }
        } catch (SQLiteException e10) {
            e = e10;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
        }
        th = th2;
        cursor = cursorQuery;
        if (cursor != null) {
            cursor.close();
        }
        throw th;
    }

    public final h y(long j10, String str, boolean z10, boolean z11) {
        return z(j10, str, 1L, false, false, z10, false, z11);
    }

    public final h z(long j10, String str, long j11, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        l4 l4Var = this.f18367a;
        com.google.android.gms.common.internal.l.e(str);
        b();
        c();
        String[] strArr = {str};
        h hVar = new h();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseV = v();
                Cursor cursorQuery = sQLiteDatabaseV.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    i3 i3Var = l4Var.f18131i;
                    l4.g(i3Var);
                    i3Var.f18038i.b(i3.l(str), "Not updating daily counts, app is not known. appId");
                    cursorQuery.close();
                    return hVar;
                }
                if (cursorQuery.getLong(0) == j10) {
                    hVar.f18016b = cursorQuery.getLong(1);
                    hVar.f18015a = cursorQuery.getLong(2);
                    hVar.f18017c = cursorQuery.getLong(3);
                    hVar.d = cursorQuery.getLong(4);
                    hVar.f18018e = cursorQuery.getLong(5);
                }
                if (z10) {
                    hVar.f18016b += j11;
                }
                if (z11) {
                    hVar.f18015a += j11;
                }
                if (z12) {
                    hVar.f18017c += j11;
                }
                if (z13) {
                    hVar.d += j11;
                }
                if (z14) {
                    hVar.f18018e += j11;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j10));
                contentValues.put("daily_public_events_count", Long.valueOf(hVar.f18015a));
                contentValues.put("daily_events_count", Long.valueOf(hVar.f18016b));
                contentValues.put("daily_conversions_count", Long.valueOf(hVar.f18017c));
                contentValues.put("daily_error_events_count", Long.valueOf(hVar.d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(hVar.f18018e));
                sQLiteDatabaseV.update("apps", contentValues, "app_id=?", strArr);
                cursorQuery.close();
                return hVar;
            } catch (SQLiteException e4) {
                i3 i3Var2 = l4Var.f18131i;
                l4.g(i3Var2);
                i3Var2.f18035f.c(i3.l(str), "Error updating daily counts. appId", e4);
                if (0 != 0) {
                    cursor.close();
                }
                return hVar;
            }
        } catch (Throwable th2) {
            if (0 != 0) {
                cursor.close();
            }
            throw th2;
        }
    }
}
