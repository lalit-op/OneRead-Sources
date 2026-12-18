package wb;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public final class c3 extends n3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b3 f17904c;
    public boolean d;

    public c3(l4 l4Var) {
        super(l4Var);
        this.f17904c = new b3(this, this.f18367a.f18124a);
    }

    @Override // wb.n3
    public final boolean f() {
        return false;
    }

    public final SQLiteDatabase g() {
        if (this.d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f17904c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.d = true;
        return null;
    }

    public final void h() {
        int iDelete;
        l4 l4Var = this.f18367a;
        b();
        try {
            SQLiteDatabase sQLiteDatabaseG = g();
            if (sQLiteDatabaseG == null || (iDelete = sQLiteDatabaseG.delete("messages", null, null)) <= 0) {
                return;
            }
            i3 i3Var = l4Var.f18131i;
            l4.g(i3Var);
            i3Var.f18043n.b(Integer.valueOf(iDelete), "Reset local analytics data. records");
        } catch (SQLiteException e4) {
            i3 i3Var2 = l4Var.f18131i;
            l4.g(i3Var2);
            i3Var2.f18035f.b(e4, "Error resetting local analytics data. error");
        }
    }

    public final void i() {
        b();
        if (this.d) {
            return;
        }
        l4 l4Var = this.f18367a;
        if (l4Var.f18124a.getDatabasePath("google_app_measurement_local.db").exists()) {
            int i10 = 5;
            for (int i11 = 0; i11 < 5; i11++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    SQLiteDatabase sQLiteDatabaseG = g();
                    if (sQLiteDatabaseG == null) {
                        this.d = true;
                        return;
                    }
                    sQLiteDatabaseG.beginTransaction();
                    sQLiteDatabaseG.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                    sQLiteDatabaseG.setTransactionSuccessful();
                    sQLiteDatabaseG.endTransaction();
                    sQLiteDatabaseG.close();
                    return;
                } catch (SQLiteDatabaseLockedException unused) {
                    SystemClock.sleep(i10);
                    i10 += 20;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                } catch (SQLiteFullException e4) {
                    i3 i3Var = l4Var.f18131i;
                    l4.g(i3Var);
                    i3Var.f18035f.b(e4, "Error deleting app launch break from local database");
                    this.d = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                } catch (SQLiteException e10) {
                    if (0 != 0) {
                        try {
                            if (sQLiteDatabase.inTransaction()) {
                                sQLiteDatabase.endTransaction();
                            }
                        } catch (Throwable th2) {
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                            throw th2;
                        }
                    }
                    i3 i3Var2 = l4Var.f18131i;
                    l4.g(i3Var2);
                    i3Var2.f18035f.b(e10, "Error deleting app launch break from local database");
                    this.d = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            i3 i3Var3 = l4Var.f18131i;
            l4.g(i3Var3);
            i3Var3.f18038i.a("Error deleting app launch break from local database in reasonable time");
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    /* JADX WARN: Code duplicated, block: B:88:0x0132  */
    /* JADX WARN: Code duplicated, block: B:90:0x0137  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v13, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v9, types: [android.database.Cursor] */
    public final boolean j(int i10, byte[] bArr) {
        ?? r10;
        SQLiteDatabase sQLiteDatabaseG;
        ?? r3;
        SQLiteDatabase sQLiteDatabase;
        ?? r11;
        ?? r12;
        ?? r13;
        long j10;
        String str;
        b();
        ?? r14 = 0;
        if (this.d) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i10));
        contentValues.put("entry", bArr);
        l4 l4Var = this.f18367a;
        l4Var.getClass();
        int i11 = 5;
        int i12 = 0;
        int i13 = 5;
        while (true) {
            i3 i3Var = l4Var.f18131i;
            if (i12 >= i11) {
                l4.g(i3Var);
                i3Var.f18043n.a("Failed to write entry to local database");
                return false;
            }
            try {
                sQLiteDatabaseG = g();
                if (sQLiteDatabaseG == null) {
                    this.d = true;
                    return r14;
                }
                try {
                    sQLiteDatabaseG.beginTransaction();
                    ?? RawQuery = sQLiteDatabaseG.rawQuery("select count(1) from messages", null);
                    if (RawQuery != 0) {
                        try {
                            if (RawQuery.moveToFirst()) {
                                j10 = RawQuery.getLong(r14);
                            } else {
                                j10 = 0;
                            }
                        } catch (SQLiteDatabaseLockedException unused) {
                            r10 = RawQuery;
                            try {
                                SystemClock.sleep(i13);
                                i13 += 20;
                                if (r10 != 0) {
                                    r10.close();
                                }
                                if (sQLiteDatabaseG != null) {
                                    sQLiteDatabaseG.close();
                                }
                                i12++;
                                r14 = 0;
                                i11 = 5;
                            } catch (Throwable th2) {
                                th = th2;
                                if (r10 != 0) {
                                    r10.close();
                                }
                                if (sQLiteDatabaseG != null) {
                                    sQLiteDatabaseG.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteFullException e4) {
                            e = e4;
                            r11 = RawQuery;
                            try {
                                l4.g(i3Var);
                                i3Var.f18035f.b(e, "Error writing entry; local database full");
                                this.d = true;
                                if (r11 != 0) {
                                    r11.close();
                                }
                                if (sQLiteDatabaseG != null) {
                                    sQLiteDatabase = sQLiteDatabaseG;
                                    sQLiteDatabase.close();
                                }
                                i12++;
                                r14 = 0;
                                i11 = 5;
                            } catch (Throwable th3) {
                                th = th3;
                                r13 = r11;
                                sQLiteDatabase = sQLiteDatabaseG;
                                sQLiteDatabaseG = sQLiteDatabase;
                                r12 = r13;
                                r10 = r12;
                                if (r10 != 0) {
                                    r10.close();
                                }
                                if (sQLiteDatabaseG != null) {
                                    sQLiteDatabaseG.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e10) {
                            e = e10;
                            sQLiteDatabase = sQLiteDatabaseG;
                            r3 = RawQuery;
                            if (sQLiteDatabase != null) {
                                try {
                                    if (sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    r13 = r3;
                                    sQLiteDatabaseG = sQLiteDatabase;
                                    r12 = r13;
                                    r10 = r12;
                                    if (r10 != 0) {
                                        r10.close();
                                    }
                                    if (sQLiteDatabaseG != null) {
                                        sQLiteDatabaseG.close();
                                    }
                                    throw th;
                                }
                            }
                            l4.g(i3Var);
                            i3Var.f18035f.b(e, "Error writing entry to local database");
                            this.d = true;
                            if (r3 != 0) {
                                r3.close();
                            }
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.close();
                            }
                            i12++;
                            r14 = 0;
                            i11 = 5;
                        } catch (Throwable th5) {
                            th = th5;
                            r10 = RawQuery;
                            if (r10 != 0) {
                                r10.close();
                            }
                            if (sQLiteDatabaseG != null) {
                                sQLiteDatabaseG.close();
                            }
                            throw th;
                        }
                    } else {
                        j10 = 0;
                    }
                    if (j10 >= 100000) {
                        l4.g(i3Var);
                        i3Var.f18035f.a("Data loss, local db full");
                        String[] strArr = new String[1];
                        long j11 = (100000 - j10) + 1;
                        strArr[r14] = Long.toString(j11);
                        long jDelete = sQLiteDatabaseG.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", strArr);
                        if (jDelete != j11) {
                            l4.g(i3Var);
                            i3Var.f18035f.d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j11), Long.valueOf(jDelete), Long.valueOf(j11 - jDelete));
                        }
                        str = null;
                    } else {
                        str = null;
                    }
                    sQLiteDatabaseG.insertOrThrow("messages", str, contentValues);
                    sQLiteDatabaseG.setTransactionSuccessful();
                    sQLiteDatabaseG.endTransaction();
                    if (RawQuery != 0) {
                        RawQuery.close();
                    }
                    sQLiteDatabaseG.close();
                    return true;
                } catch (SQLiteDatabaseLockedException unused2) {
                    r10 = 0;
                } catch (SQLiteFullException e11) {
                    e = e11;
                    r11 = 0;
                } catch (SQLiteException e12) {
                    e = e12;
                    r3 = 0;
                    sQLiteDatabase = sQLiteDatabaseG;
                } catch (Throwable th6) {
                    th = th6;
                    r12 = 0;
                    r10 = r12;
                    if (r10 != 0) {
                        r10.close();
                    }
                    if (sQLiteDatabaseG != null) {
                        sQLiteDatabaseG.close();
                    }
                    throw th;
                }
            } catch (SQLiteDatabaseLockedException unused3) {
                r10 = 0;
                sQLiteDatabaseG = null;
            } catch (SQLiteFullException e13) {
                e = e13;
                r11 = 0;
                sQLiteDatabaseG = null;
            } catch (SQLiteException e14) {
                e = e14;
                r3 = 0;
                sQLiteDatabase = null;
            } catch (Throwable th7) {
                th = th7;
                r10 = 0;
                sQLiteDatabaseG = null;
            }
            i12++;
            r14 = 0;
            i11 = 5;
        }
    }
}
