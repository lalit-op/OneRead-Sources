package q8;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import android.util.Log;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class p implements d, r8.a, c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final g8.b f15492f = new g8.b("proto");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f15493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s8.a f15494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s8.a f15495c;
    public final e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dh.a<String> f15496e;

    public interface a<T, U> {
        U apply(T t);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f15497a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f15498b;

        public b(String str, String str2) {
            this.f15497a = str;
            this.f15498b = str2;
        }
    }

    public p(s8.a aVar, s8.a aVar2, e eVar, w wVar, dh.a<String> aVar3) {
        this.f15493a = wVar;
        this.f15494b = aVar;
        this.f15495c = aVar2;
        this.d = eVar;
        this.f15496e = aVar3;
    }

    public static g8.b G(String str) {
        return str == null ? f15492f : new g8.b(str);
    }

    public static String I(Iterable<i> iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator<i> it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().b());
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static <T> T J(Cursor cursor, a<Cursor, T> aVar) {
        try {
            return aVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static Long r(SQLiteDatabase sQLiteDatabase, j8.r rVar) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(rVar.b(), String.valueOf(t8.a.a(rVar.d()))));
        if (rVar.c() != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(rVar.c(), 0));
        } else {
            sb2.append(" and extras is null");
        }
        return (Long) J(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new a5.c(2));
    }

    @Override // q8.d
    public final void A(final long j10, final j8.r rVar) {
        u(new a() { // from class: q8.l
            @Override // q8.p.a
            public final Object apply(Object obj) {
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                ContentValues contentValues = new ContentValues();
                contentValues.put("next_request_ms", Long.valueOf(j10));
                j8.r rVar2 = rVar;
                if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{rVar2.b(), String.valueOf(t8.a.a(rVar2.d()))}) < 1) {
                    contentValues.put("backend_name", rVar2.b());
                    contentValues.put("priority", Integer.valueOf(t8.a.a(rVar2.d())));
                    sQLiteDatabase.insert("transport_contexts", null, contentValues);
                }
                return null;
            }
        });
    }

    public final ArrayList D(SQLiteDatabase sQLiteDatabase, j8.r rVar, int i10) {
        ArrayList arrayList = new ArrayList();
        Long lR = r(sQLiteDatabase, rVar);
        if (lR == null) {
            return arrayList;
        }
        J(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline"}, "context_id = ?", new String[]{lR.toString()}, null, null, null, String.valueOf(i10)), new o8.b(this, arrayList, rVar, 2));
        return arrayList;
    }

    @Override // q8.d
    public final boolean H(j8.r rVar) {
        return ((Boolean) u(new a5.e(2, this, rVar))).booleanValue();
    }

    @Override // q8.d
    public final long O(j8.r rVar) {
        return ((Long) J(q().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{rVar.b(), String.valueOf(t8.a.a(rVar.d()))}), new a5.b(2))).longValue();
    }

    @Override // q8.d
    public final void Q(Iterable<i> iterable) {
        if (iterable.iterator().hasNext()) {
            u(new o8.b(1, this, "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + I(iterable), "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name"));
        }
    }

    @Override // r8.a
    public final <T> T a(r8.a.InterfaceC0188a<T> interfaceC0188a) {
        SQLiteDatabase sQLiteDatabaseQ = q();
        h8.b bVar = new h8.b(2);
        s8.a aVar = this.f15495c;
        long jA = aVar.a();
        while (true) {
            try {
                sQLiteDatabaseQ.beginTransaction();
                break;
            } catch (SQLiteDatabaseLockedException e4) {
                if (aVar.a() >= ((long) this.d.a()) + jA) {
                    bVar.apply(e4);
                    break;
                }
                SystemClock.sleep(50L);
            }
        }
        try {
            T tC = interfaceC0188a.c();
            sQLiteDatabaseQ.setTransactionSuccessful();
            return tC;
        } finally {
            sQLiteDatabaseQ.endTransaction();
        }
    }

    @Override // q8.c
    public final void b() {
        u(new alldocumentreader.office.viewer.filereader.pages.d(this, 2));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f15493a.close();
    }

    @Override // q8.d
    public final int d() {
        final long jA = this.f15494b.a() - this.d.b();
        return ((Integer) u(new a() { // from class: q8.j
            @Override // q8.p.a
            public final Object apply(Object obj) {
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                p pVar = this.f15479a;
                pVar.getClass();
                String[] strArr = {String.valueOf(jA)};
                p.J(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new s6.b(pVar, 4));
                return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
            }
        })).intValue();
    }

    @Override // q8.d
    public final void e(Iterable<i> iterable) {
        if (iterable.iterator().hasNext()) {
            q().compileStatement("DELETE FROM events WHERE _id in " + I(iterable)).execute();
        }
    }

    @Override // q8.d
    public final q8.b f(j8.r rVar, j8.m mVar) {
        int i10 = 3;
        Object[] objArr = {rVar.d(), mVar.g(), rVar.b()};
        String strC = n8.a.c("SQLiteEventStore");
        if (Log.isLoggable(strC, 3)) {
            Log.d(strC, String.format("Storing event with priority=%s, name=%s for destination %s", objArr));
        }
        long jLongValue = ((Long) u(new o8.b(this, mVar, rVar, i10))).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return new q8.b(jLongValue, rVar, mVar);
    }

    @Override // q8.c
    public final m8.a h() {
        int i10 = m8.a.f14389e;
        m8.a.C0162a c0162a = new m8.a.C0162a();
        HashMap map = new HashMap();
        SQLiteDatabase sQLiteDatabaseQ = q();
        sQLiteDatabaseQ.beginTransaction();
        try {
            m8.a aVar = (m8.a) J(sQLiteDatabaseQ.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new n(this, map, c0162a));
            sQLiteDatabaseQ.setTransactionSuccessful();
            return aVar;
        } finally {
            sQLiteDatabaseQ.endTransaction();
        }
    }

    @Override // q8.c
    public final void m(final long j10, final LogEventDropped.Reason reason, final String str) {
        u(new a() { // from class: q8.k
            @Override // q8.p.a
            public final Object apply(Object obj) {
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                String str2 = str;
                LogEventDropped.Reason reason2 = reason;
                boolean zBooleanValue = ((Boolean) p.J(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str2, Integer.toString(reason2.getNumber())}), new a5.c(1))).booleanValue();
                long j11 = j10;
                if (zBooleanValue) {
                    sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j11 + " WHERE log_source = ? AND reason = ?", new String[]{str2, Integer.toString(reason2.getNumber())});
                } else {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("log_source", str2);
                    contentValues.put("reason", Integer.valueOf(reason2.getNumber()));
                    contentValues.put("events_dropped_count", Long.valueOf(j11));
                    sQLiteDatabase.insert("log_event_dropped", null, contentValues);
                }
                return null;
            }
        });
    }

    @Override // q8.d
    public final Iterable<j8.r> n() {
        return (Iterable) u(new h8.b(1));
    }

    @Override // q8.d
    public final Iterable<i> p(j8.r rVar) {
        return (Iterable) u(new a5.g(2, this, rVar));
    }

    public final SQLiteDatabase q() {
        Object objApply;
        w wVar = this.f15493a;
        Objects.requireNonNull(wVar);
        a5.a aVar = new a5.a(2);
        s8.a aVar2 = this.f15495c;
        long jA = aVar2.a();
        while (true) {
            try {
                objApply = wVar.getWritableDatabase();
                break;
            } catch (SQLiteDatabaseLockedException e4) {
                if (aVar2.a() >= ((long) this.d.a()) + jA) {
                    objApply = aVar.apply(e4);
                    break;
                }
                SystemClock.sleep(50L);
            }
        }
        return (SQLiteDatabase) objApply;
    }

    public final <T> T u(a<SQLiteDatabase, T> aVar) {
        SQLiteDatabase sQLiteDatabaseQ = q();
        sQLiteDatabaseQ.beginTransaction();
        try {
            T tApply = aVar.apply(sQLiteDatabaseQ);
            sQLiteDatabaseQ.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseQ.endTransaction();
        }
    }
}
