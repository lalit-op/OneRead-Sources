package a5;

import android.annotation.SuppressLint;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.room.RoomDatabase;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f130j = {"UPDATE", "DELETE", "INSERT"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RoomDatabase f133c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile d5.e f135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f136g;
    public final AtomicBoolean d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f134e = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SuppressLint({"RestrictedApi"})
    public final o3.b<c, d> f137h = new o3.b<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f138i = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, Integer> f131a = new HashMap<>();

    public class a implements Runnable {
        public a() {
        }

        public final HashSet a() {
            HashSet hashSet = new HashSet();
            Cursor cursorI = m.this.f133c.i(new l("SELECT * FROM room_table_modification_log WHERE invalidated = 1;", (Object) null));
            while (cursorI.moveToNext()) {
                try {
                    hashSet.add(Integer.valueOf(cursorI.getInt(0)));
                } catch (Throwable th2) {
                    cursorI.close();
                    throw th2;
                }
            }
            cursorI.close();
            if (!hashSet.isEmpty()) {
                m.this.f135f.k();
            }
            return hashSet;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ReentrantReadWriteLock.ReadLock lock = m.this.f133c.f4175h.readLock();
            lock.lock();
            HashSet hashSetA = null;
            try {
                try {
                    if (m.this.a() && m.this.d.compareAndSet(true, false) && !m.this.f133c.f4171c.y().F()) {
                        RoomDatabase roomDatabase = m.this.f133c;
                        if (roomDatabase.f4173f) {
                            d5.a aVarY = roomDatabase.f4171c.y();
                            aVarY.w();
                            try {
                                hashSetA = a();
                                aVarY.t();
                                aVarY.z();
                            } catch (Throwable th2) {
                                aVarY.z();
                                throw th2;
                            }
                        } else {
                            hashSetA = a();
                        }
                        lock.unlock();
                        m.this.getClass();
                        if (hashSetA == null || hashSetA.isEmpty()) {
                            return;
                        }
                        synchronized (m.this.f137h) {
                            o3.b.e eVar = (o3.b.e) m.this.f137h.iterator();
                            if (eVar.hasNext()) {
                                ((d) ((Map.Entry) eVar.next()).getValue()).getClass();
                                throw null;
                            }
                        }
                        return;
                    }
                    lock.unlock();
                    m.this.getClass();
                } catch (SQLiteException e4) {
                    e = e4;
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                } catch (IllegalStateException e10) {
                    e = e10;
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
                }
            } catch (Throwable th3) {
                lock.unlock();
                m.this.getClass();
                throw th3;
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long[] f140a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean[] f141b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f142c;
        public boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f143e;

        public b(int i10) {
            long[] jArr = new long[i10];
            this.f140a = jArr;
            boolean[] zArr = new boolean[i10];
            this.f141b = zArr;
            this.f142c = new int[i10];
            Arrays.fill(jArr, 0L);
            Arrays.fill(zArr, false);
        }

        public final int[] a() {
            synchronized (this) {
                if (this.d && !this.f143e) {
                    int length = this.f140a.length;
                    int i10 = 0;
                    while (true) {
                        int i11 = 1;
                        if (i10 >= length) {
                            this.f143e = true;
                            this.d = false;
                            return this.f142c;
                        }
                        boolean z10 = this.f140a[i10] > 0;
                        boolean[] zArr = this.f141b;
                        if (z10 != zArr[i10]) {
                            int[] iArr = this.f142c;
                            if (!z10) {
                                i11 = 2;
                            }
                            iArr[i10] = i11;
                        } else {
                            this.f142c[i10] = 0;
                        }
                        zArr[i10] = z10;
                        i10++;
                    }
                }
                return null;
            }
        }

        public final void b() {
            synchronized (this) {
                Arrays.fill(this.f141b, false);
                this.d = true;
            }
        }
    }

    public static abstract class c {
        public abstract void a(Set<String> set);
    }

    public static class d {
    }

    public m(RoomDatabase roomDatabase, HashMap map, HashMap map2, String... strArr) {
        this.f133c = roomDatabase;
        this.f136g = new b(strArr.length);
        Collections.newSetFromMap(new IdentityHashMap());
        int length = strArr.length;
        this.f132b = new String[length];
        for (int i10 = 0; i10 < length; i10++) {
            String str = strArr[i10];
            Locale locale = Locale.US;
            String lowerCase = str.toLowerCase(locale);
            this.f131a.put(lowerCase, Integer.valueOf(i10));
            String str2 = (String) map.get(strArr[i10]);
            if (str2 != null) {
                this.f132b[i10] = str2.toLowerCase(locale);
            } else {
                this.f132b[i10] = lowerCase;
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str3 = (String) entry.getValue();
            Locale locale2 = Locale.US;
            String lowerCase2 = str3.toLowerCase(locale2);
            if (this.f131a.containsKey(lowerCase2)) {
                String lowerCase3 = ((String) entry.getKey()).toLowerCase(locale2);
                HashMap<String, Integer> map3 = this.f131a;
                map3.put(lowerCase3, map3.get(lowerCase2));
            }
        }
    }

    public final boolean a() {
        RoomDatabase roomDatabase = this.f133c;
        roomDatabase.getClass();
        d5.a aVar = roomDatabase.f4169a;
        if (!(aVar != null && aVar.isOpen())) {
            return false;
        }
        if (!this.f134e) {
            this.f133c.f4171c.y();
        }
        if (this.f134e) {
            return true;
        }
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    }

    public final void b(d5.a aVar, int i10) {
        aVar.i("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + i10 + ", 0)");
        String str = this.f132b[i10];
        StringBuilder sb2 = new StringBuilder();
        String[] strArr = f130j;
        for (int i11 = 0; i11 < 3; i11++) {
            String str2 = strArr[i11];
            sb2.setLength(0);
            sb2.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
            sb2.append("`");
            sb2.append("room_table_modification_trigger_");
            sb2.append(str);
            sb2.append("_");
            sb2.append(str2);
            sb2.append("`");
            sb2.append(" AFTER ");
            sb2.append(str2);
            sb2.append(" ON `");
            sb2.append(str);
            sb2.append("` BEGIN UPDATE ");
            sb2.append("room_table_modification_log");
            sb2.append(" SET ");
            sb2.append("invalidated");
            sb2.append(" = 1");
            sb2.append(" WHERE ");
            sb2.append("table_id");
            sb2.append(" = ");
            sb2.append(i10);
            sb2.append(" AND ");
            sb2.append("invalidated");
            sb2.append(" = 0");
            sb2.append("; END");
            aVar.i(sb2.toString());
        }
    }

    public final void c(d5.a aVar) {
        if (aVar.F()) {
            return;
        }
        while (true) {
            try {
                ReentrantReadWriteLock.ReadLock lock = this.f133c.f4175h.readLock();
                lock.lock();
                try {
                    int[] iArrA = this.f136g.a();
                    if (iArrA == null) {
                        lock.unlock();
                        return;
                    }
                    int length = iArrA.length;
                    if (aVar.L()) {
                        aVar.w();
                    } else {
                        aVar.c();
                    }
                    for (int i10 = 0; i10 < length; i10++) {
                        try {
                            int i11 = iArrA[i10];
                            if (i11 == 1) {
                                b(aVar, i10);
                            } else if (i11 == 2) {
                                String str = this.f132b[i10];
                                StringBuilder sb2 = new StringBuilder();
                                String[] strArr = f130j;
                                for (int i12 = 0; i12 < 3; i12++) {
                                    String str2 = strArr[i12];
                                    sb2.setLength(0);
                                    sb2.append("DROP TRIGGER IF EXISTS ");
                                    sb2.append("`");
                                    sb2.append("room_table_modification_trigger_");
                                    sb2.append(str);
                                    sb2.append("_");
                                    sb2.append(str2);
                                    sb2.append("`");
                                    aVar.i(sb2.toString());
                                }
                            }
                        } catch (Throwable th2) {
                            aVar.z();
                            throw th2;
                        }
                    }
                    aVar.t();
                    aVar.z();
                    b bVar = this.f136g;
                    synchronized (bVar) {
                        bVar.f143e = false;
                    }
                    lock.unlock();
                } catch (Throwable th3) {
                    lock.unlock();
                    throw th3;
                }
            } catch (SQLiteException | IllegalStateException e4) {
                Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e4);
                return;
            }
        }
    }
}
