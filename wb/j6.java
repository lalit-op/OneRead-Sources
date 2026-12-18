package wb;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.internal.measurement.zzpw;
import com.google.android.gms.internal.measurement.zzqr;
import com.google.android.gms.internal.measurement.zzrg;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class j6 extends n3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i6 f18083c;
    public z2 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Boolean f18084e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b6 f18085f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v6 f18086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f18087h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c6 f18088i;

    public j6(l4 l4Var) {
        super(l4Var);
        this.f18087h = new ArrayList();
        this.f18086g = new v6(l4Var.f18136n);
        this.f18083c = new i6(this);
        this.f18085f = new b6(this, l4Var, 0);
        this.f18088i = new c6(this, l4Var);
    }

    public static void p(j6 j6Var, ComponentName componentName) {
        j6Var.b();
        if (j6Var.d != null) {
            j6Var.d = null;
            i3 i3Var = j6Var.f18367a.f18131i;
            l4.g(i3Var);
            i3Var.f18043n.b(componentName, "Disconnected from device MeasurementService");
            j6Var.b();
            j6Var.q();
        }
    }

    @Override // wb.n3
    public final boolean f() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:140:0x025e A[Catch: all -> 0x02cb, TRY_ENTER, TryCatch #24 {all -> 0x02cb, blocks: (B:30:0x00cc, B:32:0x00d2, B:34:0x00df, B:36:0x00e5, B:40:0x00fb, B:76:0x0183, B:140:0x025e, B:142:0x0264, B:143:0x0267, B:159:0x02a2, B:151:0x028a, B:50:0x011b, B:51:0x011e, B:49:0x0116, B:54:0x0124, B:56:0x0138, B:64:0x0151, B:65:0x0154, B:61:0x014a, B:67:0x0157, B:69:0x016b, B:77:0x0187, B:78:0x018a, B:74:0x017d, B:81:0x018e, B:83:0x01a1, B:82:0x0198, B:90:0x01b5, B:92:0x01c6, B:94:0x01d2, B:95:0x01de), top: B:232:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0276  */
    /* JADX WARN: Code duplicated, block: B:148:0x027c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0291  */
    /* JADX WARN: Code duplicated, block: B:161:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:163:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:164:0x02b8 A[PHI: r7 r16 r17 r18
  0x02b8: PHI (r7v11 android.database.sqlite.SQLiteDatabase) = 
  (r7v9 android.database.sqlite.SQLiteDatabase)
  (r7v10 android.database.sqlite.SQLiteDatabase)
  (r7v12 android.database.sqlite.SQLiteDatabase)
 binds: [B:146:0x0279, B:163:0x02b6, B:155:0x0294] A[DONT_GENERATE, DONT_INLINE]
  0x02b8: PHI (r16v5 int) = (r16v1 int), (r16v3 int), (r16v6 int) binds: [B:146:0x0279, B:163:0x02b6, B:155:0x0294] A[DONT_GENERATE, DONT_INLINE]
  0x02b8: PHI (r17v7 java.lang.String) = (r17v3 java.lang.String), (r17v5 java.lang.String), (r17v8 java.lang.String) binds: [B:146:0x0279, B:163:0x02b6, B:155:0x0294] A[DONT_GENERATE, DONT_INLINE]
  0x02b8: PHI (r18v12 int) = (r18v8 int), (r18v10 int), (r18v13 int) binds: [B:146:0x0279, B:163:0x02b6, B:155:0x0294] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:165:0x02bc A[PHI: r13 r17 r18
  0x02bc: PHI (r13v13 int) = (r13v12 int), (r16v1 int) binds: [B:148:0x027c, B:162:0x02b4] A[DONT_GENERATE, DONT_INLINE]
  0x02bc: PHI (r17v4 java.lang.String) = (r17v3 java.lang.String), (r17v5 java.lang.String) binds: [B:148:0x027c, B:162:0x02b4] A[DONT_GENERATE, DONT_INLINE]
  0x02bc: PHI (r18v9 int) = (r18v8 int), (r18v10 int) binds: [B:148:0x027c, B:162:0x02b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:258:0x02be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0183 A[Catch: SQLiteException -> 0x01f1, SQLiteFullException -> 0x01f6, SQLiteDatabaseLockedException -> 0x0204, all -> 0x02cb, PHI: r0 r18
  0x0183: PHI (r0v84 android.os.Parcelable) = (r0v70 android.os.Parcelable), (r0v79 android.os.Parcelable), (r0v93 android.os.Parcelable) binds: [B:75:0x0181, B:63:0x0150, B:41:0x00fe] A[DONT_GENERATE, DONT_INLINE]
  0x0183: PHI (r18v39 int) = (r18v37 int), (r18v37 int), (r18v43 int) binds: [B:75:0x0181, B:63:0x0150, B:41:0x00fe] A[DONT_GENERATE, DONT_INLINE], TryCatch #24 {all -> 0x02cb, blocks: (B:30:0x00cc, B:32:0x00d2, B:34:0x00df, B:36:0x00e5, B:40:0x00fb, B:76:0x0183, B:140:0x025e, B:142:0x0264, B:143:0x0267, B:159:0x02a2, B:151:0x028a, B:50:0x011b, B:51:0x011e, B:49:0x0116, B:54:0x0124, B:56:0x0138, B:64:0x0151, B:65:0x0154, B:61:0x014a, B:67:0x0157, B:69:0x016b, B:77:0x0187, B:78:0x018a, B:74:0x017d, B:81:0x018e, B:83:0x01a1, B:82:0x0198, B:90:0x01b5, B:92:0x01c6, B:94:0x01d2, B:95:0x01de), top: B:232:0x00cc }] */
    public final void g(z2 z2Var, nb.a aVar, m7 m7Var) throws Throwable {
        ArrayList arrayList;
        int size;
        String str;
        SQLiteDatabase sQLiteDatabaseG;
        Cursor cursorQuery;
        Cursor cursor;
        Cursor cursorQuery2;
        long j10;
        String str2;
        String[] strArr;
        g3 g3Var;
        String str3;
        Parcelable parcelable;
        b();
        c();
        l4 l4Var = this.f18367a;
        l4Var.getClass();
        l4Var.getClass();
        int i10 = 100;
        int i11 = 0;
        for (int i12 = 100; i11 < 1001 && i12 == i10; i12 = size) {
            ArrayList arrayList2 = new ArrayList();
            c3 c3VarM = l4Var.m();
            String str4 = "rowid";
            c3VarM.b();
            if (c3VarM.d) {
                i11 = i11;
                arrayList = null;
                break;
            }
            ArrayList arrayList3 = new ArrayList();
            l4 l4Var2 = c3VarM.f18367a;
            if (l4Var2.f18124a.getDatabasePath("google_app_measurement_local.db").exists()) {
                int i13 = 5;
                int i14 = 0;
                int i15 = 5;
                while (true) {
                    if (i14 >= i13) {
                        i11 = i11;
                        i3 i3Var = l4Var2.f18131i;
                        l4.g(i3Var);
                        i3Var.f18038i.a("Failed to read events from database in reasonable time");
                        arrayList = null;
                        break;
                    }
                    try {
                        sQLiteDatabaseG = c3VarM.g();
                        if (sQLiteDatabaseG == null) {
                            try {
                                try {
                                    c3VarM.d = true;
                                    i11 = i11;
                                    arrayList = null;
                                    break;
                                } catch (SQLiteDatabaseLockedException unused) {
                                    i11 = i11;
                                    str4 = str4;
                                    cursorQuery = null;
                                    SystemClock.sleep(i15);
                                    i15 += 20;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    if (sQLiteDatabaseG != null) {
                                        sQLiteDatabaseG.close();
                                    }
                                    i14++;
                                    str4 = str4;
                                    i11 = i11;
                                    i13 = 5;
                                } catch (SQLiteFullException e4) {
                                    e = e4;
                                    i11 = i11;
                                    str4 = str4;
                                    cursorQuery = null;
                                    i3 i3Var2 = l4Var2.f18131i;
                                    l4.g(i3Var2);
                                    i3Var2.f18035f.b(e, "Error reading entries from local database");
                                    c3VarM.d = true;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    if (sQLiteDatabaseG != null) {
                                        i15 = i15;
                                        sQLiteDatabaseG.close();
                                    } else {
                                        i15 = i15;
                                    }
                                    i14++;
                                    str4 = str4;
                                    i11 = i11;
                                    i13 = 5;
                                } catch (SQLiteException e10) {
                                    e = e10;
                                    i11 = i11;
                                    str4 = str4;
                                    cursorQuery = null;
                                    if (sQLiteDatabaseG != null) {
                                        sQLiteDatabaseG.endTransaction();
                                    }
                                    i3 i3Var3 = l4Var2.f18131i;
                                    l4.g(i3Var3);
                                    i3Var3.f18035f.b(e, "Error reading entries from local database");
                                    c3VarM.d = true;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    if (sQLiteDatabaseG != null) {
                                        sQLiteDatabaseG.close();
                                    } else {
                                        i15 = i15;
                                        i15 = i15;
                                    }
                                    i14++;
                                    str4 = str4;
                                    i11 = i11;
                                    i13 = 5;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            sQLiteDatabaseG.beginTransaction();
                            try {
                                cursorQuery2 = sQLiteDatabaseG.query("messages", new String[]{str4}, "type=?", new String[]{"3"}, null, null, "rowid desc", "1");
                                try {
                                    long j11 = -1;
                                    if (cursorQuery2.moveToFirst()) {
                                        j10 = cursorQuery2.getLong(0);
                                        cursorQuery2.close();
                                    } else {
                                        cursorQuery2.close();
                                        j10 = -1;
                                    }
                                    if (j10 != -1) {
                                        str2 = "rowid<?";
                                        strArr = new String[]{String.valueOf(j10)};
                                    } else {
                                        str2 = null;
                                        strArr = null;
                                    }
                                    cursorQuery = sQLiteDatabaseG.query("messages", new String[]{str4, "type", "entry"}, str2, strArr, null, null, "rowid asc", Integer.toString(100));
                                    while (cursorQuery.moveToNext()) {
                                        try {
                                            try {
                                                j11 = cursorQuery.getLong(0);
                                                int i16 = cursorQuery.getInt(1);
                                                str4 = str4;
                                                try {
                                                    byte[] blob = cursorQuery.getBlob(2);
                                                    if (i16 == 0) {
                                                        Parcel parcelObtain = Parcel.obtain();
                                                        try {
                                                            i11 = i11;
                                                            try {
                                                                try {
                                                                    parcelObtain.unmarshall(blob, 0, blob.length);
                                                                    parcelObtain.setDataPosition(0);
                                                                    parcelable = (s) s.CREATOR.createFromParcel(parcelObtain);
                                                                    try {
                                                                        parcelObtain.recycle();
                                                                        if (parcelable != null) {
                                                                            arrayList3.add(parcelable);
                                                                        }
                                                                    } catch (SQLiteDatabaseLockedException unused2) {
                                                                        SystemClock.sleep(i15);
                                                                        i15 += 20;
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        if (sQLiteDatabaseG != null) {
                                                                            sQLiteDatabaseG.close();
                                                                        }
                                                                        i14++;
                                                                        str4 = str4;
                                                                        i11 = i11;
                                                                        i13 = 5;
                                                                    } catch (SQLiteFullException e11) {
                                                                        e = e11;
                                                                        i3 i3Var4 = l4Var2.f18131i;
                                                                        l4.g(i3Var4);
                                                                        i3Var4.f18035f.b(e, "Error reading entries from local database");
                                                                        c3VarM.d = true;
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        if (sQLiteDatabaseG != null) {
                                                                            i15 = i15;
                                                                            sQLiteDatabaseG.close();
                                                                        } else {
                                                                            i15 = i15;
                                                                        }
                                                                        i14++;
                                                                        str4 = str4;
                                                                        i11 = i11;
                                                                        i13 = 5;
                                                                    } catch (SQLiteException e12) {
                                                                        e = e12;
                                                                        if (sQLiteDatabaseG != null) {
                                                                            sQLiteDatabaseG.endTransaction();
                                                                        }
                                                                        i3 i3Var5 = l4Var2.f18131i;
                                                                        l4.g(i3Var5);
                                                                        i3Var5.f18035f.b(e, "Error reading entries from local database");
                                                                        c3VarM.d = true;
                                                                        if (cursorQuery != null) {
                                                                            cursorQuery.close();
                                                                        }
                                                                        if (sQLiteDatabaseG != null) {
                                                                            sQLiteDatabaseG.close();
                                                                        } else {
                                                                            i15 = i15;
                                                                            i15 = i15;
                                                                        }
                                                                        i14++;
                                                                        str4 = str4;
                                                                        i11 = i11;
                                                                        i13 = 5;
                                                                    }
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    parcelObtain.recycle();
                                                                    throw th;
                                                                }
                                                            } catch (SafeParcelReader.ParseException unused3) {
                                                                i3 i3Var6 = l4Var2.f18131i;
                                                                l4.g(i3Var6);
                                                                i3Var6.f18035f.a("Failed to load event from local database");
                                                                parcelObtain.recycle();
                                                            }
                                                        } catch (SafeParcelReader.ParseException unused4) {
                                                            i11 = i11;
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                        }
                                                    } else {
                                                        i11 = i11;
                                                        if (i16 == 1) {
                                                            Parcel parcelObtain2 = Parcel.obtain();
                                                            try {
                                                                try {
                                                                    parcelObtain2.unmarshall(blob, 0, blob.length);
                                                                    parcelObtain2.setDataPosition(0);
                                                                    parcelable = (g7) g7.CREATOR.createFromParcel(parcelObtain2);
                                                                    parcelObtain2.recycle();
                                                                } catch (SafeParcelReader.ParseException unused5) {
                                                                    i3 i3Var7 = l4Var2.f18131i;
                                                                    l4.g(i3Var7);
                                                                    i3Var7.f18035f.a("Failed to load user property from local database");
                                                                    parcelObtain2.recycle();
                                                                    parcelable = null;
                                                                }
                                                                if (parcelable != null) {
                                                                    arrayList3.add(parcelable);
                                                                }
                                                            } catch (Throwable th5) {
                                                                parcelObtain2.recycle();
                                                                throw th5;
                                                            }
                                                        } else if (i16 == 2) {
                                                            Parcel parcelObtain3 = Parcel.obtain();
                                                            try {
                                                                try {
                                                                    parcelObtain3.unmarshall(blob, 0, blob.length);
                                                                    parcelObtain3.setDataPosition(0);
                                                                    parcelable = (c) c.CREATOR.createFromParcel(parcelObtain3);
                                                                    parcelObtain3.recycle();
                                                                } catch (SafeParcelReader.ParseException unused6) {
                                                                    i3 i3Var8 = l4Var2.f18131i;
                                                                    l4.g(i3Var8);
                                                                    i3Var8.f18035f.a("Failed to load conditional user property from local database");
                                                                    parcelObtain3.recycle();
                                                                    parcelable = null;
                                                                }
                                                                if (parcelable != null) {
                                                                    arrayList3.add(parcelable);
                                                                }
                                                            } catch (Throwable th6) {
                                                                parcelObtain3.recycle();
                                                                throw th6;
                                                            }
                                                        } else {
                                                            if (i16 == 3) {
                                                                i3 i3Var9 = l4Var2.f18131i;
                                                                l4.g(i3Var9);
                                                                g3Var = i3Var9.f18038i;
                                                                str3 = "Skipping app launch break";
                                                            } else {
                                                                i3 i3Var10 = l4Var2.f18131i;
                                                                l4.g(i3Var10);
                                                                g3Var = i3Var10.f18035f;
                                                                str3 = "Unknown record type in local database";
                                                            }
                                                            g3Var.a(str3);
                                                        }
                                                    }
                                                    str4 = str4;
                                                    i11 = i11;
                                                } catch (SQLiteDatabaseLockedException unused7) {
                                                    i11 = i11;
                                                } catch (SQLiteFullException e13) {
                                                    e = e13;
                                                    i11 = i11;
                                                } catch (SQLiteException e14) {
                                                    e = e14;
                                                    i11 = i11;
                                                }
                                            } catch (SQLiteDatabaseLockedException unused8) {
                                                i11 = i11;
                                                str4 = str4;
                                            } catch (SQLiteFullException e15) {
                                                e = e15;
                                                i11 = i11;
                                                str4 = str4;
                                            } catch (SQLiteException e16) {
                                                e = e16;
                                                i11 = i11;
                                                str4 = str4;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            cursor = cursorQuery;
                                        }
                                    }
                                    i11 = i11;
                                    str4 = str4;
                                    String[] strArr2 = new String[1];
                                    try {
                                        strArr2[0] = Long.toString(j11);
                                        if (sQLiteDatabaseG.delete("messages", "rowid <= ?", strArr2) < arrayList3.size()) {
                                            i3 i3Var11 = l4Var2.f18131i;
                                            l4.g(i3Var11);
                                            i3Var11.f18035f.a("Fewer entries removed from local database than expected");
                                        }
                                        sQLiteDatabaseG.setTransactionSuccessful();
                                        sQLiteDatabaseG.endTransaction();
                                        cursorQuery.close();
                                        sQLiteDatabaseG.close();
                                    } catch (SQLiteDatabaseLockedException unused9) {
                                        SystemClock.sleep(i15);
                                        i15 += 20;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabaseG != null) {
                                            sQLiteDatabaseG.close();
                                        }
                                        i14++;
                                        str4 = str4;
                                        i11 = i11;
                                        i13 = 5;
                                    } catch (SQLiteFullException e17) {
                                        e = e17;
                                        i3 i3Var12 = l4Var2.f18131i;
                                        l4.g(i3Var12);
                                        i3Var12.f18035f.b(e, "Error reading entries from local database");
                                        c3VarM.d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabaseG != null) {
                                            i15 = i15;
                                            sQLiteDatabaseG.close();
                                        } else {
                                            i15 = i15;
                                        }
                                        i14++;
                                        str4 = str4;
                                        i11 = i11;
                                        i13 = 5;
                                    } catch (SQLiteException e18) {
                                        e = e18;
                                        if (sQLiteDatabaseG != null && sQLiteDatabaseG.inTransaction()) {
                                            sQLiteDatabaseG.endTransaction();
                                        }
                                        i3 i3Var13 = l4Var2.f18131i;
                                        l4.g(i3Var13);
                                        i3Var13.f18035f.b(e, "Error reading entries from local database");
                                        c3VarM.d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabaseG != null) {
                                            sQLiteDatabaseG.close();
                                        } else {
                                            i15 = i15;
                                            i15 = i15;
                                        }
                                        i14++;
                                        str4 = str4;
                                        i11 = i11;
                                        i13 = 5;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    if (cursorQuery2 != null) {
                                        try {
                                            cursorQuery2.close();
                                        } catch (SQLiteDatabaseLockedException unused10) {
                                            cursorQuery = null;
                                            SystemClock.sleep(i15);
                                            i15 += 20;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseG != null) {
                                                sQLiteDatabaseG.close();
                                            }
                                            i14++;
                                            str4 = str4;
                                            i11 = i11;
                                            i13 = 5;
                                        } catch (SQLiteFullException e19) {
                                            e = e19;
                                            cursorQuery = null;
                                            i3 i3Var14 = l4Var2.f18131i;
                                            l4.g(i3Var14);
                                            i3Var14.f18035f.b(e, "Error reading entries from local database");
                                            c3VarM.d = true;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseG != null) {
                                                i15 = i15;
                                                sQLiteDatabaseG.close();
                                            } else {
                                                i15 = i15;
                                            }
                                            i14++;
                                            str4 = str4;
                                            i11 = i11;
                                            i13 = 5;
                                        } catch (SQLiteException e20) {
                                            e = e20;
                                            cursorQuery = null;
                                            if (sQLiteDatabaseG != null) {
                                                sQLiteDatabaseG.endTransaction();
                                            }
                                            i3 i3Var15 = l4Var2.f18131i;
                                            l4.g(i3Var15);
                                            i3Var15.f18035f.b(e, "Error reading entries from local database");
                                            c3VarM.d = true;
                                            if (cursorQuery != null) {
                                                cursorQuery.close();
                                            }
                                            if (sQLiteDatabaseG != null) {
                                                sQLiteDatabaseG.close();
                                            } else {
                                                i15 = i15;
                                                i15 = i15;
                                            }
                                            i14++;
                                            str4 = str4;
                                            i11 = i11;
                                            i13 = 5;
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                cursorQuery2 = null;
                            }
                        }
                        th = th2;
                    } catch (SQLiteDatabaseLockedException unused11) {
                        i11 = i11;
                        str4 = str4;
                        cursorQuery = null;
                        sQLiteDatabaseG = null;
                    } catch (SQLiteFullException e21) {
                        e = e21;
                        i11 = i11;
                        str4 = str4;
                        cursorQuery = null;
                        sQLiteDatabaseG = null;
                    } catch (SQLiteException e22) {
                        e = e22;
                        i11 = i11;
                        str4 = str4;
                        cursorQuery = null;
                        sQLiteDatabaseG = null;
                    } catch (Throwable th10) {
                        th = th10;
                        sQLiteDatabaseG = null;
                    }
                    cursor = null;
                    if (cursor != null) {
                        cursor.close();
                    }
                    if (sQLiteDatabaseG != null) {
                        sQLiteDatabaseG.close();
                    }
                    throw th;
                    i14++;
                    str4 = str4;
                    i11 = i11;
                    i13 = 5;
                }
            } else {
                i11 = i11;
            }
            arrayList = arrayList3;
            break;
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
                size = arrayList.size();
            } else {
                size = 0;
            }
            if (aVar != null && size < 100) {
                arrayList2.add(aVar);
            }
            int size2 = arrayList2.size();
            for (int i17 = 0; i17 < size2; i17++) {
                nb.a aVar2 = (nb.a) arrayList2.get(i17);
                boolean z10 = aVar2 instanceof s;
                i3 i3Var16 = l4Var.f18131i;
                if (z10) {
                    try {
                        try {
                            z2Var.g((s) aVar2, m7Var);
                        } catch (RemoteException e23) {
                            e = e23;
                            l4.g(i3Var16);
                            str = "Failed to send event to the service";
                            i3Var16.f18035f.b(e, str);
                        }
                    } catch (RemoteException e24) {
                        e = e24;
                    }
                } else if (aVar2 instanceof g7) {
                    try {
                        z2Var.l((g7) aVar2, m7Var);
                    } catch (RemoteException e25) {
                        e = e25;
                        l4.g(i3Var16);
                        str = "Failed to send user property to the service";
                        i3Var16.f18035f.b(e, str);
                    }
                } else if (aVar2 instanceof c) {
                    try {
                        z2Var.q((c) aVar2, m7Var);
                    } catch (RemoteException e26) {
                        e = e26;
                        l4.g(i3Var16);
                        str = "Failed to send conditional user property to the service";
                        i3Var16.f18035f.b(e, str);
                    }
                } else {
                    l4.g(i3Var16);
                    i3Var16.f18035f.a("Discarding data. Unrecognized parcel type.");
                }
            }
            i10 = 100;
            i11++;
        }
    }

    public final void h(c cVar) {
        boolean zJ;
        b();
        c();
        l4 l4Var = this.f18367a;
        l4Var.getClass();
        c3 c3VarM = l4Var.m();
        l4 l4Var2 = c3VarM.f18367a;
        k7 k7Var = l4Var2.f18134l;
        l4.e(k7Var);
        k7Var.getClass();
        byte[] bArrU = k7.U(cVar);
        if (bArrU.length > 131072) {
            i3 i3Var = l4Var2.f18131i;
            l4.g(i3Var);
            i3Var.f18036g.a("Conditional user property too long for local database. Sending directly to service");
            zJ = false;
        } else {
            zJ = c3VarM.j(2, bArrU);
        }
        o(new e6(this, l(true), zJ, new c(cVar)));
    }

    public final boolean i() {
        b();
        c();
        return this.d != null;
    }

    public final boolean j() {
        b();
        c();
        if (!k()) {
            return true;
        }
        k7 k7Var = this.f18367a.f18134l;
        l4.e(k7Var);
        return k7Var.f0() >= ((Integer) w2.f18387g0.a(null)).intValue();
    }

    public final boolean k() {
        g3 g3Var;
        String str;
        g3 g3Var2;
        String str2;
        b();
        c();
        if (this.f18084e == null) {
            b();
            c();
            w3 w3Var = this.f18367a.f18130h;
            l4.e(w3Var);
            w3Var.b();
            boolean z10 = false;
            Boolean boolValueOf = !w3Var.g().contains("use_service") ? null : Boolean.valueOf(w3Var.g().getBoolean("use_service", false));
            boolean z11 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                this.f18367a.getClass();
                a3 a3VarL = this.f18367a.l();
                a3VarL.c();
                if (a3VarL.f17858k == 1) {
                    z10 = true;
                } else {
                    i3 i3Var = this.f18367a.f18131i;
                    l4.g(i3Var);
                    i3Var.f18043n.a("Checking service availability");
                    k7 k7Var = this.f18367a.f18134l;
                    l4.e(k7Var);
                    k7Var.getClass();
                    int iC = lb.f.f13924b.c(k7Var.f18367a.f18124a, 12451000);
                    if (iC == 0) {
                        i3 i3Var2 = this.f18367a.f18131i;
                        l4.g(i3Var2);
                        g3Var = i3Var2.f18043n;
                        str = "Service available";
                    } else if (iC != 1) {
                        if (iC != 2) {
                            if (iC == 3) {
                                i3 i3Var3 = this.f18367a.f18131i;
                                l4.g(i3Var3);
                                g3Var2 = i3Var3.f18038i;
                                str2 = "Service disabled";
                            } else if (iC == 9) {
                                i3 i3Var4 = this.f18367a.f18131i;
                                l4.g(i3Var4);
                                g3Var2 = i3Var4.f18038i;
                                str2 = "Service invalid";
                            } else if (iC != 18) {
                                i3 i3Var5 = this.f18367a.f18131i;
                                l4.g(i3Var5);
                                i3Var5.f18038i.b(Integer.valueOf(iC), "Unexpected service status");
                            } else {
                                i3 i3Var6 = this.f18367a.f18131i;
                                l4.g(i3Var6);
                                g3Var = i3Var6.f18038i;
                                str = "Service updating";
                            }
                            g3Var2.a(str2);
                        } else {
                            i3 i3Var7 = this.f18367a.f18131i;
                            l4.g(i3Var7);
                            i3Var7.f18042m.a("Service container out of date");
                            k7 k7Var2 = this.f18367a.f18134l;
                            l4.e(k7Var2);
                            if (k7Var2.f0() >= 17443) {
                                if (boolValueOf != null) {
                                }
                                z10 = z11;
                                z11 = false;
                            }
                        }
                        z11 = false;
                        z10 = z11;
                        z11 = false;
                    } else {
                        i3 i3Var8 = this.f18367a.f18131i;
                        l4.g(i3Var8);
                        i3Var8.f18043n.a("Service missing");
                    }
                    g3Var.a(str);
                    z10 = true;
                }
                if (!z10 && this.f18367a.f18129g.o()) {
                    i3 i3Var9 = this.f18367a.f18131i;
                    l4.g(i3Var9);
                    i3Var9.f18035f.a("No way to upload. Consider using the full version of Analytics");
                } else if (z11) {
                    w3 w3Var2 = this.f18367a.f18130h;
                    l4.e(w3Var2);
                    w3Var2.b();
                    SharedPreferences.Editor editorEdit = w3Var2.g().edit();
                    editorEdit.putBoolean("use_service", z10);
                    editorEdit.apply();
                }
                z11 = z10;
            }
            this.f18084e = Boolean.valueOf(z11);
        }
        return this.f18084e.booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:103:0x029e  */
    /* JADX WARN: Code duplicated, block: B:105:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:108:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:109:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:112:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:117:0x02e8 A[Catch: NameNotFoundException -> 0x02eb, TRY_LEAVE, TryCatch #4 {NameNotFoundException -> 0x02eb, blocks: (B:115:0x02db, B:117:0x02e8), top: B:134:0x02db }] */
    /* JADX WARN: Code duplicated, block: B:120:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:122:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:134:0x02db A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0154  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:77:0x020c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0217  */
    /* JADX WARN: Code duplicated, block: B:84:0x0235  */
    /* JADX WARN: Code duplicated, block: B:85:0x0237  */
    /* JADX WARN: Code duplicated, block: B:88:0x0253  */
    /* JADX WARN: Code duplicated, block: B:91:0x026c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0277  */
    /* JADX WARN: Code duplicated, block: B:94:0x027a  */
    /* JADX WARN: Code duplicated, block: B:96:0x028c  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    public final m7 l(boolean z10) {
        long jG0;
        long j10;
        String str;
        long j11;
        String str2;
        g3 g3Var;
        String str3;
        long jA;
        long j12;
        long jMin;
        Boolean boolJ;
        boolean z11;
        Boolean boolJ2;
        Boolean boolValueOf;
        List list;
        List list2;
        long j13;
        String str4;
        Boolean boolJ3;
        boolean zBooleanValue;
        long j14;
        String strH;
        l4 l4Var;
        int i10;
        ApplicationInfo applicationInfoA;
        long jAbs;
        Pair pair;
        l4 l4Var2 = this.f18367a;
        l4Var2.getClass();
        a3 a3VarL = l4Var2.l();
        String strD = null;
        if (z10) {
            i3 i3Var = l4Var2.f18131i;
            l4.g(i3Var);
            l4 l4Var3 = i3Var.f18367a;
            w3 w3Var = l4Var3.f18130h;
            l4.e(w3Var);
            if (w3Var.d != null) {
                w3 w3Var2 = l4Var3.f18130h;
                l4.e(w3Var2);
                u3 u3Var = w3Var2.d;
                w3 w3Var3 = u3Var.f18344e;
                w3Var3.b();
                w3Var3.b();
                long j15 = u3Var.f18344e.g().getLong(u3Var.f18341a, 0L);
                if (j15 == 0) {
                    u3Var.a();
                    jAbs = 0;
                } else {
                    w3Var3.f18367a.f18136n.getClass();
                    jAbs = Math.abs(j15 - System.currentTimeMillis());
                }
                long j16 = u3Var.d;
                if (jAbs < j16) {
                    pair = null;
                } else if (jAbs > j16 + j16) {
                    u3Var.a();
                    pair = null;
                } else {
                    String string = w3Var3.g().getString(u3Var.f18343c, null);
                    long j17 = w3Var3.g().getLong(u3Var.f18342b, 0L);
                    u3Var.a();
                    pair = (string == null || j17 <= 0) ? w3.x : new Pair(string, Long.valueOf(j17));
                }
                if (pair != null && pair != w3.x) {
                    strD = alldocumentreader.office.viewer.filereader.utils.d.d(String.valueOf(pair.second), ":", (String) pair.first);
                }
            }
        }
        String str5 = strD;
        a3VarL.b();
        String strH2 = a3VarL.h();
        String strI = a3VarL.i();
        a3VarL.c();
        String str6 = a3VarL.d;
        a3VarL.c();
        long j18 = a3VarL.f17852e;
        a3VarL.c();
        com.google.android.gms.common.internal.l.h(a3VarL.f17853f);
        String str7 = a3VarL.f17853f;
        l4 l4Var4 = a3VarL.f18367a;
        l4Var4.f18129g.g();
        a3VarL.c();
        a3VarL.b();
        long j19 = a3VarL.f17854g;
        Context context = l4Var4.f18124a;
        k7 k7Var = l4Var4.f18134l;
        if (j19 == 0) {
            l4.e(k7Var);
            String packageName = context.getPackageName();
            k7Var.b();
            com.google.android.gms.common.internal.l.e(packageName);
            PackageManager packageManager = context.getPackageManager();
            MessageDigest messageDigestK = k7.k();
            l4 l4Var5 = k7Var.f18367a;
            if (messageDigestK == null) {
                i3 i3Var2 = l4Var5.f18131i;
                l4.g(i3Var2);
                i3Var2.f18035f.a("Could not get MD5 instance");
            } else {
                if (packageManager != null) {
                    try {
                        if (k7Var.N(context, packageName)) {
                            jG0 = 0;
                        } else {
                            Signature[] signatureArr = rb.c.a(context).b(64, l4Var5.f18124a.getPackageName()).signatures;
                            if (signatureArr == null || signatureArr.length <= 0) {
                                i3 i3Var3 = l4Var5.f18131i;
                                l4.g(i3Var3);
                                i3Var3.f18038i.a("Could not get signatures");
                            } else {
                                jG0 = k7.g0(messageDigestK.digest(signatureArr[0].toByteArray()));
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e4) {
                        i3 i3Var4 = l4Var5.f18131i;
                        l4.g(i3Var4);
                        i3Var4.f18035f.b(e4, "Package name not found");
                    }
                } else {
                    jG0 = 0;
                }
                a3VarL.f17854g = jG0;
            }
            jG0 = -1;
            a3VarL.f17854g = jG0;
        } else {
            jG0 = j19;
        }
        boolean zC = l4Var4.c();
        w3 w3Var4 = l4Var4.f18130h;
        l4.e(w3Var4);
        boolean z12 = !w3Var4.f18432p;
        a3VarL.b();
        boolean zC2 = l4Var4.c();
        f fVar = l4Var4.f18129g;
        if (zC2) {
            zzrg.zzc();
            j10 = jG0;
            boolean zK = fVar.k(null, w2.c0);
            i3 i3Var5 = l4Var4.f18131i;
            if (!zK) {
                try {
                    Class<?> clsLoadClass = context.getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                    if (clsLoadClass != null) {
                        str = str7;
                        j11 = j18;
                        try {
                            Object objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, context);
                            if (objInvoke != null) {
                                try {
                                    str3 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(objInvoke, new Object[0]);
                                } catch (Exception unused) {
                                    l4.g(i3Var5);
                                    str2 = "Failed to retrieve Firebase Instance Id";
                                    g3Var = i3Var5.f18040k;
                                    g3Var.a(str2);
                                    str3 = null;
                                }
                            }
                        } catch (Exception unused2) {
                            l4.g(i3Var5);
                            str2 = "Failed to obtain Firebase Analytics instance";
                            g3Var = i3Var5.f18039j;
                        }
                        jA = w3Var4.f18421e.a();
                        j12 = l4Var4.G;
                        if (jA == 0) {
                            jMin = j12;
                        } else {
                            jMin = Math.min(j12, jA);
                        }
                        a3VarL.c();
                        int i11 = a3VarL.f17858k;
                        boolJ = fVar.j("google_analytics_adid_collection_enabled");
                        if (boolJ != null || boolJ.booleanValue()) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        w3Var4.b();
                        boolean z13 = w3Var4.g().getBoolean("deferred_analytics_collection", false);
                        a3VarL.c();
                        String str8 = a3VarL.f17860m;
                        boolJ2 = fVar.j("google_analytics_default_allow_ad_personalization_signals");
                        if (boolJ2 == null) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(!boolJ2.booleanValue());
                        }
                        Boolean bool = boolValueOf;
                        long j20 = a3VarL.f17855h;
                        list = a3VarL.f17856i;
                        String strE = w3Var4.i().e();
                        if (a3VarL.f17857j == null) {
                            l4.e(k7Var);
                            a3VarL.f17857j = k7Var.i();
                        }
                        String str9 = a3VarL.f17857j;
                        zzqr.zzc();
                        if (fVar.k(null, w2.f18395k0)) {
                            a3VarL.b();
                            j13 = 0;
                            if (a3VarL.f17862o == 0) {
                                list2 = list;
                            } else {
                                l4Var4.f18136n.getClass();
                                list2 = list;
                                long jCurrentTimeMillis = System.currentTimeMillis() - a3VarL.f17862o;
                                if (a3VarL.f17861n != null && jCurrentTimeMillis > 86400000 && a3VarL.f17863p == null) {
                                    a3VarL.j();
                                }
                            }
                            if (a3VarL.f17861n == null) {
                                a3VarL.j();
                            }
                            str4 = a3VarL.f17861n;
                        } else {
                            list2 = list;
                            j13 = 0;
                            str4 = null;
                        }
                        String str10 = str4;
                        boolJ3 = fVar.j("google_analytics_sgtm_upload_enabled");
                        if (boolJ3 == null) {
                            zBooleanValue = false;
                        } else {
                            zBooleanValue = boolJ3.booleanValue();
                        }
                        zzpw.zzc();
                        if (fVar.k(null, w2.f18415w0)) {
                            l4.e(k7Var);
                            strH = a3VarL.h();
                            l4Var = k7Var.f18367a;
                            if (l4Var.f18124a.getPackageManager() == null) {
                                j14 = j13;
                            } else {
                                try {
                                    applicationInfoA = rb.c.a(l4Var.f18124a).a(0, strH);
                                    if (applicationInfoA != null) {
                                        i10 = applicationInfoA.targetSdkVersion;
                                    } else {
                                        i10 = 0;
                                    }
                                } catch (PackageManager.NameNotFoundException unused3) {
                                    i3 i3Var6 = l4Var.f18131i;
                                    l4.g(i3Var6);
                                    i3Var6.f18041l.b(strH, "PackageManager failed to find running app: app_id");
                                }
                                j14 = i10;
                            }
                        } else {
                            j14 = j13;
                        }
                        return new m7(strH2, strI, str6, j11, str, 77000L, j10, str5, zC, z12, str3, jMin, i11, z11, z13, str8, bool, j20, list2, strE, str9, str10, zBooleanValue, j14);
                    }
                } catch (ClassNotFoundException unused4) {
                }
                str3 = null;
                jA = w3Var4.f18421e.a();
                j12 = l4Var4.G;
                if (jA == 0) {
                    jMin = j12;
                } else {
                    jMin = Math.min(j12, jA);
                }
                a3VarL.c();
                int i12 = a3VarL.f17858k;
                boolJ = fVar.j("google_analytics_adid_collection_enabled");
                if (boolJ != null) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                w3Var4.b();
                boolean z14 = w3Var4.g().getBoolean("deferred_analytics_collection", false);
                a3VarL.c();
                String str11 = a3VarL.f17860m;
                boolJ2 = fVar.j("google_analytics_default_allow_ad_personalization_signals");
                if (boolJ2 == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(!boolJ2.booleanValue());
                }
                Boolean bool2 = boolValueOf;
                long j21 = a3VarL.f17855h;
                list = a3VarL.f17856i;
                String strE2 = w3Var4.i().e();
                if (a3VarL.f17857j == null) {
                    l4.e(k7Var);
                    a3VarL.f17857j = k7Var.i();
                }
                String str12 = a3VarL.f17857j;
                zzqr.zzc();
                if (fVar.k(null, w2.f18395k0)) {
                    a3VarL.b();
                    j13 = 0;
                    if (a3VarL.f17862o == 0) {
                        list2 = list;
                    } else {
                        l4Var4.f18136n.getClass();
                        list2 = list;
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - a3VarL.f17862o;
                        if (a3VarL.f17861n != null) {
                            a3VarL.j();
                        }
                    }
                    if (a3VarL.f17861n == null) {
                        a3VarL.j();
                    }
                    str4 = a3VarL.f17861n;
                } else {
                    list2 = list;
                    j13 = 0;
                    str4 = null;
                }
                String str13 = str4;
                boolJ3 = fVar.j("google_analytics_sgtm_upload_enabled");
                if (boolJ3 == null) {
                    zBooleanValue = false;
                } else {
                    zBooleanValue = boolJ3.booleanValue();
                }
                zzpw.zzc();
                if (fVar.k(null, w2.f18415w0)) {
                    l4.e(k7Var);
                    strH = a3VarL.h();
                    l4Var = k7Var.f18367a;
                    if (l4Var.f18124a.getPackageManager() == null) {
                        j14 = j13;
                    } else {
                        applicationInfoA = rb.c.a(l4Var.f18124a).a(0, strH);
                        if (applicationInfoA != null) {
                            i10 = applicationInfoA.targetSdkVersion;
                        } else {
                            i10 = 0;
                        }
                        j14 = i10;
                    }
                } else {
                    j14 = j13;
                }
                return new m7(strH2, strI, str6, j11, str, 77000L, j10, str5, zC, z12, str3, jMin, i12, z11, z14, str11, bool2, j21, list2, strE2, str12, str13, zBooleanValue, j14);
            }
            l4.g(i3Var5);
            i3Var5.f18043n.a("Disabled IID for tests.");
        } else {
            j10 = jG0;
        }
        j11 = j18;
        str = str7;
        str3 = null;
        jA = w3Var4.f18421e.a();
        j12 = l4Var4.G;
        if (jA == 0) {
            jMin = j12;
        } else {
            jMin = Math.min(j12, jA);
        }
        a3VarL.c();
        int i13 = a3VarL.f17858k;
        boolJ = fVar.j("google_analytics_adid_collection_enabled");
        if (boolJ != null) {
            z11 = true;
        } else {
            z11 = true;
        }
        w3Var4.b();
        boolean z15 = w3Var4.g().getBoolean("deferred_analytics_collection", false);
        a3VarL.c();
        String str14 = a3VarL.f17860m;
        boolJ2 = fVar.j("google_analytics_default_allow_ad_personalization_signals");
        if (boolJ2 == null) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(!boolJ2.booleanValue());
        }
        Boolean bool3 = boolValueOf;
        long j22 = a3VarL.f17855h;
        list = a3VarL.f17856i;
        String strE3 = w3Var4.i().e();
        if (a3VarL.f17857j == null) {
            l4.e(k7Var);
            a3VarL.f17857j = k7Var.i();
        }
        String str15 = a3VarL.f17857j;
        zzqr.zzc();
        if (fVar.k(null, w2.f18395k0)) {
            a3VarL.b();
            j13 = 0;
            if (a3VarL.f17862o == 0) {
                list2 = list;
            } else {
                l4Var4.f18136n.getClass();
                list2 = list;
                long jCurrentTimeMillis3 = System.currentTimeMillis() - a3VarL.f17862o;
                if (a3VarL.f17861n != null) {
                    a3VarL.j();
                }
            }
            if (a3VarL.f17861n == null) {
                a3VarL.j();
            }
            str4 = a3VarL.f17861n;
        } else {
            list2 = list;
            j13 = 0;
            str4 = null;
        }
        String str16 = str4;
        boolJ3 = fVar.j("google_analytics_sgtm_upload_enabled");
        if (boolJ3 == null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = boolJ3.booleanValue();
        }
        zzpw.zzc();
        if (fVar.k(null, w2.f18415w0)) {
            l4.e(k7Var);
            strH = a3VarL.h();
            l4Var = k7Var.f18367a;
            if (l4Var.f18124a.getPackageManager() == null) {
                j14 = j13;
            } else {
                applicationInfoA = rb.c.a(l4Var.f18124a).a(0, strH);
                if (applicationInfoA != null) {
                    i10 = applicationInfoA.targetSdkVersion;
                } else {
                    i10 = 0;
                }
                j14 = i10;
            }
        } else {
            j14 = j13;
        }
        return new m7(strH2, strI, str6, j11, str, 77000L, j10, str5, zC, z12, str3, jMin, i13, z11, z15, str14, bool3, j22, list2, strE3, str15, str16, zBooleanValue, j14);
    }

    public final void m() {
        b();
        l4 l4Var = this.f18367a;
        i3 i3Var = l4Var.f18131i;
        l4.g(i3Var);
        ArrayList arrayList = this.f18087h;
        i3Var.f18043n.b(Integer.valueOf(arrayList.size()), "Processing queued up service tasks");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e4) {
                i3 i3Var2 = l4Var.f18131i;
                l4.g(i3Var2);
                i3Var2.f18035f.b(e4, "Task exception while flushing queue");
            }
        }
        arrayList.clear();
        this.f18088i.a();
    }

    public final void n() {
        b();
        v6 v6Var = this.f18086g;
        v6Var.f18372b = v6Var.f18371a.a();
        this.f18367a.getClass();
        this.f18085f.c(((Long) w2.K.a(null)).longValue());
    }

    public final void o(Runnable runnable) {
        b();
        if (i()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.f18087h;
        long size = arrayList.size();
        l4 l4Var = this.f18367a;
        l4Var.getClass();
        if (size >= 1000) {
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18035f.a("Discarding data. Max runnable queue size reached");
        } else {
            arrayList.add(runnable);
            this.f18088i.c(60000L);
            q();
        }
    }

    public final void q() {
        g3 g3Var;
        String str;
        b();
        c();
        if (i()) {
            return;
        }
        if (!k()) {
            if (this.f18367a.f18129g.o()) {
                return;
            }
            this.f18367a.getClass();
            List<ResolveInfo> listQueryIntentServices = this.f18367a.f18124a.getPackageManager().queryIntentServices(new Intent().setClassName(this.f18367a.f18124a, "com.google.android.gms.measurement.AppMeasurementService"), 65536);
            if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                i3 i3Var = this.f18367a.f18131i;
                l4.g(i3Var);
                i3Var.f18035f.a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
                return;
            } else {
                Intent intent = new Intent("com.google.android.gms.measurement.START");
                intent.setComponent(new ComponentName(this.f18367a.f18124a, "com.google.android.gms.measurement.AppMeasurementService"));
                this.f18083c.a(intent);
                return;
            }
        }
        i6 i6Var = this.f18083c;
        i6Var.f18054c.b();
        Context context = i6Var.f18054c.f18367a.f18124a;
        synchronized (i6Var) {
            if (i6Var.f18052a) {
                i3 i3Var2 = i6Var.f18054c.f18367a.f18131i;
                l4.g(i3Var2);
                g3Var = i3Var2.f18043n;
                str = "Connection attempt already in progress";
            } else if (i6Var.f18053b == null || !(i6Var.f18053b.isConnecting() || i6Var.f18053b.isConnected())) {
                i6Var.f18053b = new e3(context, Looper.getMainLooper(), i6Var, i6Var);
                i3 i3Var3 = i6Var.f18054c.f18367a.f18131i;
                l4.g(i3Var3);
                i3Var3.f18043n.a("Connecting to remote service");
                i6Var.f18052a = true;
                com.google.android.gms.common.internal.l.h(i6Var.f18053b);
                i6Var.f18053b.checkAvailabilityAndConnect();
            } else {
                i3 i3Var4 = i6Var.f18054c.f18367a.f18131i;
                l4.g(i3Var4);
                g3Var = i3Var4.f18043n;
                str = "Already awaiting connection attempt";
            }
            g3Var.a(str);
        }
    }

    public final void r() {
        b();
        c();
        i6 i6Var = this.f18083c;
        if (i6Var.f18053b != null && (i6Var.f18053b.isConnected() || i6Var.f18053b.isConnecting())) {
            i6Var.f18053b.disconnect();
        }
        i6Var.f18053b = null;
        try {
            pb.a.b().c(this.f18367a.f18124a, this.f18083c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.d = null;
    }

    public final void s(AtomicReference atomicReference) {
        b();
        c();
        o(new xa.n(3, this, atomicReference, l(false)));
    }
}
