package q8;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements p.a, ka.l.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f15488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15490c;

    public /* synthetic */ n(Object obj, Object obj2, Object obj3) {
        this.f15488a = obj;
        this.f15489b = obj2;
        this.f15490c = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0032 A[PHI: r6
  0x0032: PHI (r6v9 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason) = 
  (r6v2 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
  (r6v3 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
  (r6v4 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
  (r6v5 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
  (r6v6 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
  (r6v7 com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason)
 binds: [B:9:0x0030, B:12:0x003a, B:15:0x0043, B:18:0x004c, B:21:0x0055, B:24:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // q8.p.a
    public final Object apply(Object obj) {
        p pVar = (p) this.f15488a;
        Map map = (Map) this.f15489b;
        m8.a.C0162a c0162a = (m8.a.C0162a) this.f15490c;
        Cursor cursor = (Cursor) obj;
        pVar.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            int i10 = cursor.getInt(1);
            LogEventDropped.Reason reason = LogEventDropped.Reason.REASON_UNKNOWN;
            if (i10 != reason.getNumber()) {
                LogEventDropped.Reason reason2 = LogEventDropped.Reason.MESSAGE_TOO_OLD;
                if (i10 == reason2.getNumber()) {
                    reason = reason2;
                } else {
                    reason2 = LogEventDropped.Reason.CACHE_FULL;
                    if (i10 == reason2.getNumber()) {
                        reason = reason2;
                    } else {
                        reason2 = LogEventDropped.Reason.PAYLOAD_TOO_BIG;
                        if (i10 == reason2.getNumber()) {
                            reason = reason2;
                        } else {
                            reason2 = LogEventDropped.Reason.MAX_RETRIES_REACHED;
                            if (i10 == reason2.getNumber()) {
                                reason = reason2;
                            } else {
                                reason2 = LogEventDropped.Reason.INVALID_PAYLOD;
                                if (i10 == reason2.getNumber()) {
                                    reason = reason2;
                                } else {
                                    reason2 = LogEventDropped.Reason.SERVER_ERROR;
                                    if (i10 == reason2.getNumber()) {
                                        reason = reason2;
                                    } else {
                                        n8.a.a(Integer.valueOf(i10), "SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN");
                                    }
                                }
                            }
                        }
                    }
                }
            }
            long j10 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(new LogEventDropped(j10, reason));
        }
        for (Map.Entry entry : map.entrySet()) {
            int i11 = m8.c.f14397c;
            new ArrayList();
            c0162a.f14394b.add(new m8.c((String) entry.getKey(), Collections.unmodifiableList((List) entry.getValue())));
        }
        final long jA = pVar.f15494b.a();
        SQLiteDatabase sQLiteDatabaseQ = pVar.q();
        sQLiteDatabaseQ.beginTransaction();
        try {
            m8.e eVar = (m8.e) p.J(sQLiteDatabaseQ.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new p.a() { // from class: q8.o
                @Override // q8.p.a
                public final Object apply(Object obj2) {
                    Cursor cursor2 = (Cursor) obj2;
                    cursor2.moveToNext();
                    return new m8.e(cursor2.getLong(0), jA);
                }
            });
            sQLiteDatabaseQ.setTransactionSuccessful();
            sQLiteDatabaseQ.endTransaction();
            c0162a.f14393a = eVar;
            c0162a.f14395c = new m8.b(new m8.d(pVar.q().compileStatement("PRAGMA page_size").simpleQueryForLong() * pVar.q().compileStatement("PRAGMA page_count").simpleQueryForLong(), e.f15475a.f15468b));
            c0162a.d = pVar.f15496e.get();
            return new m8.a(c0162a.f14393a, Collections.unmodifiableList(c0162a.f14394b), c0162a.f14395c, c0162a.d);
        } catch (Throwable th2) {
            sQLiteDatabaseQ.endTransaction();
            throw th2;
        }
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        ((u8.b) obj).i();
    }
}
