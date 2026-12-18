package o8;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Base64;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import j8.h;
import j8.m;
import j8.r;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ka.l;
import q8.p;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements r8.a.InterfaceC0188a, p.a, l.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15002c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b(int i10, Object obj, Object obj2, Object obj3) {
        this.f15000a = i10;
        this.f15001b = obj;
        this.f15002c = obj2;
        this.d = obj3;
    }

    @Override // q8.p.a
    public final Object apply(Object obj) {
        long jInsert;
        long jInsert2;
        j8.l lVar;
        int i10 = 2;
        int i11 = 1;
        int i12 = this.f15000a;
        Object obj2 = this.d;
        Object obj3 = this.f15002c;
        Object obj4 = this.f15001b;
        switch (i12) {
            case 1:
                p pVar = (p) obj4;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
                g8.b bVar = p.f15492f;
                pVar.getClass();
                sQLiteDatabase.compileStatement((String) obj3).execute();
                p.J(sQLiteDatabase.rawQuery((String) obj2, null), new a5.d(pVar, 2));
                sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                return null;
            case 2:
                p pVar2 = (p) obj4;
                List list = (List) obj2;
                r rVar = (r) obj3;
                Cursor cursor = (Cursor) obj;
                g8.b bVar2 = p.f15492f;
                pVar2.getClass();
                while (cursor.moveToNext()) {
                    long j10 = cursor.getLong(0);
                    boolean z10 = cursor.getInt(7) != 0;
                    h.a aVar = new h.a();
                    aVar.f12949f = new HashMap();
                    aVar.d(cursor.getString(i11));
                    aVar.d = Long.valueOf(cursor.getLong(i10));
                    int i13 = 3;
                    aVar.f12948e = Long.valueOf(cursor.getLong(3));
                    g8.b bVarG = p.G(cursor.getString(4));
                    if (z10) {
                        lVar = new j8.l(bVarG, cursor.getBlob(5));
                    } else {
                        String[] strArr = new String[i11];
                        strArr[0] = String.valueOf(j10);
                        lVar = new j8.l(bVarG, (byte[]) p.J(pVar2.q().query("event_payloads", new String[]{"bytes"}, "event_id = ?", strArr, null, null, "sequence_num"), new a5.b(i13)));
                    }
                    aVar.c(lVar);
                    if (!cursor.isNull(6)) {
                        aVar.f12946b = Integer.valueOf(cursor.getInt(6));
                    }
                    list.add(new q8.b(j10, rVar, aVar.b()));
                    i10 = 2;
                    i11 = 1;
                }
                return null;
            default:
                p pVar3 = (p) obj4;
                m mVar = (m) obj2;
                r rVar2 = (r) obj3;
                SQLiteDatabase sQLiteDatabase2 = (SQLiteDatabase) obj;
                g8.b bVar3 = p.f15492f;
                long jSimpleQueryForLong = pVar3.q().compileStatement("PRAGMA page_size").simpleQueryForLong() * pVar3.q().compileStatement("PRAGMA page_count").simpleQueryForLong();
                q8.e eVar = pVar3.d;
                if (jSimpleQueryForLong >= eVar.e()) {
                    pVar3.m(1L, LogEventDropped.Reason.CACHE_FULL, mVar.g());
                    jInsert2 = -1;
                } else {
                    Long lR = p.r(sQLiteDatabase2, rVar2);
                    if (lR != null) {
                        jInsert = lR.longValue();
                    } else {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("backend_name", rVar2.b());
                        contentValues.put("priority", Integer.valueOf(t8.a.a(rVar2.d())));
                        contentValues.put("next_request_ms", (Integer) 0);
                        if (rVar2.c() != null) {
                            contentValues.put("extras", Base64.encodeToString(rVar2.c(), 0));
                        }
                        jInsert = sQLiteDatabase2.insert("transport_contexts", null, contentValues);
                    }
                    int iD = eVar.d();
                    byte[] bArr = mVar.d().f12966b;
                    boolean z11 = bArr.length <= iD;
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("context_id", Long.valueOf(jInsert));
                    contentValues2.put("transport_name", mVar.g());
                    contentValues2.put("timestamp_ms", Long.valueOf(mVar.e()));
                    contentValues2.put("uptime_ms", Long.valueOf(mVar.h()));
                    contentValues2.put("payload_encoding", mVar.d().f12965a.f11557a);
                    contentValues2.put("code", mVar.c());
                    contentValues2.put("num_attempts", (Integer) 0);
                    contentValues2.put("inline", Boolean.valueOf(z11));
                    contentValues2.put("payload", z11 ? bArr : new byte[0]);
                    jInsert2 = sQLiteDatabase2.insert("events", null, contentValues2);
                    if (!z11) {
                        int iCeil = (int) Math.ceil(((double) bArr.length) / ((double) iD));
                        for (int i14 = 1; i14 <= iCeil; i14++) {
                            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (i14 - 1) * iD, Math.min(i14 * iD, bArr.length));
                            ContentValues contentValues3 = new ContentValues();
                            contentValues3.put("event_id", Long.valueOf(jInsert2));
                            contentValues3.put("sequence_num", Integer.valueOf(i14));
                            contentValues3.put("bytes", bArrCopyOfRange);
                            sQLiteDatabase2.insert("event_payloads", null, contentValues3);
                        }
                    }
                    for (Map.Entry entry : Collections.unmodifiableMap(mVar.b()).entrySet()) {
                        ContentValues contentValues4 = new ContentValues();
                        contentValues4.put("event_id", Long.valueOf(jInsert2));
                        contentValues4.put("name", (String) entry.getKey());
                        contentValues4.put("value", (String) entry.getValue());
                        sQLiteDatabase2.insert("event_metadata", null, contentValues4);
                    }
                }
                return Long.valueOf(jInsert2);
        }
    }

    @Override // r8.a.InterfaceC0188a
    public final Object c() {
        c cVar = (c) this.f15001b;
        r rVar = (r) this.f15002c;
        cVar.d.f(rVar, (m) this.d);
        cVar.f15004a.a(rVar, 1);
        return null;
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        switch (this.f15000a) {
            case 4:
                ((u8.b) obj).n0();
                break;
            default:
                ((u8.b) obj).m();
                break;
        }
    }

    public /* synthetic */ b(p pVar, Object obj, r rVar, int i10) {
        this.f15000a = i10;
        this.f15001b = pVar;
        this.d = obj;
        this.f15002c = rVar;
    }
}
