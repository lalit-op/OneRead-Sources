package com.facebook.ads.redexgen.X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.AsyncTask;
import android.os.Looper;
import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.hwpf.usermodel.Field;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import com.facebook.ads.internal.util.process.ProcessUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7W, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7W {
    public static byte[] A04;
    public static String[] A05 = {"qJOvsPrm5BQkhL6wLJahauzjA45r7dQz", "hfx8x2hkXgxq19RSFkkqiaOe1zMy03Qo", "bV5o7GaQth4ZZOPd4LFtWwXjKNVB8lua", "1EyYFmGpmEhL9EWyl0I1ptwRPtnJxpez", "F", "i", "plO80lk7YnGQvaXazMopbLIwOg8MB0TR", "EzLFA06L6a2SQhX4934tm7serJXXg4XA"};
    public static final String A06;
    public static final Lock A07;
    public static final Lock A08;
    public static final ReentrantReadWriteLock A09;
    public SQLiteOpenHelper A00;
    public final C1058Xb A01;
    public final XZ A03 = new XZ(this);
    public final C1057Xa A02 = new C1057Xa(this);

    public static String A05(int i10, int i11, int i12) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
        int i13 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A05[3].charAt(0) != '1') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[0] = "6YOEgEHO6bjbd5au9bSAefu6W5tI3Dak";
            strArr[6] = "kgOgsYcmlOEy6T8oxoaixHiO6WRSp1D2";
            if (i13 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] - i12) - 115);
            i13++;
        }
    }

    public static void A07() {
        A04 = new byte[]{-31, -2, -31, -81, -51, -81, -50, -11, 22, Field.DATA, 24, -67, -29, -17, -20, -22, -67, -44, -2, 3, -3, 2, -44, -108, -64, -67, -63, -67, -56, -108, -106, -59, -60, -106, -35, 12, 15, 1, 2, 15, -35, -1, 22, -35, -42, 9, -5, 10, -42, -98, -43, -58, -61, -48, -61, -98, -49, -43, -46, -58, 11, 3, -54, -52, 22, Field.AUTONUMOUT, Field.SECTION, Field.SECTION, Field.SECTIONPAGES, Field.FORMCHECKBOX, -13, Field.AUTONUM, Field.AUTONUMOUT, Field.BARCODE, Field.BARCODE, -13, 58, 56, Field.FORMCHECKBOX, 23, Field.AUTONUMOUT, Field.FORMCHECKBOX, Field.AUTONUMOUT, Field.AUTONUMLGL, Field.AUTONUMOUT, Field.FORMTEXT, 56, -13, Field.SYMBOL, Field.FILESIZE, Field.SECTIONPAGES, 64, -13, Field.FORMCHECKBOX, 59, 56, -13, Field.DATA, Field.NUMCHARS, -13, Field.FORMCHECKBOX, 59, Field.FILESIZE, 56, Field.AUTONUMOUT, Field.IMPORT, -12, 33, 19, 26, 19, 17, 34, -18, Field.SECTIONPAGES, 61, Field.SYMBOL, Field.MACROBUTTON, 60, Field.SECTION, -4, Field.FILLIN, 34, 22, 19, Field.ASK, 23, -14, 43, Field.DATA, 59, Field.DATA, 41, Field.DATA, 58, 44, Field.FORMCHECKBOX, Field.HYPERLINK, Field.FORMCHECKBOX, 80, 86, Field.DOCPROPERTY, -9, -14, -18, -24, -15, -10};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized void A0J() {
        for (int i10 = 0; i10 < A0M().length; i10++) {
        }
        if (this.A00 != null) {
            this.A00.close();
            this.A00 = null;
        }
    }

    static {
        A07();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(A05(107, 14, 91));
        sb2.append(XZ.A02.A01);
        String strA05 = A05(58, 2, 51);
        sb2.append(strA05);
        String strA06 = A05(ShapeTypes.FLOW_CHART_MANUAL_OPERATION, 6, 16);
        sb2.append(strA06);
        String strA07 = A05(60, 1, 106);
        sb2.append(strA07);
        sb2.append(XZ.A01.A01);
        sb2.append(strA05);
        String strA08 = A05(ShapeTypes.FLOW_CHART_INTERNAL_STORAGE, 6, 111);
        sb2.append(strA08);
        sb2.append(strA07);
        sb2.append(C1057Xa.A04.A01);
        sb2.append(strA05);
        sb2.append(strA08);
        sb2.append(strA07);
        sb2.append(C1057Xa.A05.A01);
        sb2.append(strA05);
        sb2.append(strA08);
        sb2.append(strA07);
        sb2.append(C1057Xa.A0A.A01);
        sb2.append(strA05);
        sb2.append(strA08);
        sb2.append(strA07);
        sb2.append(C1057Xa.A08.A01);
        sb2.append(strA05);
        sb2.append(strA08);
        sb2.append(strA07);
        sb2.append(C1057Xa.A07.A01);
        sb2.append(strA05);
        sb2.append(strA08);
        sb2.append(strA07);
        sb2.append(C1057Xa.A06.A01);
        sb2.append(strA05);
        sb2.append(strA08);
        sb2.append(strA07);
        sb2.append(C1057Xa.A03.A01);
        sb2.append(strA05);
        sb2.append(strA08);
        sb2.append(strA07);
        sb2.append(C1057Xa.A02.A01);
        sb2.append(A05(11, 6, 42));
        sb2.append(strA08);
        sb2.append(A05(17, 6, 65));
        sb2.append(strA06);
        sb2.append(A05(30, 4, 3));
        sb2.append(strA08);
        sb2.append(strA07);
        sb2.append(C1057Xa.A09.A01);
        sb2.append(A05(0, 3, 78));
        sb2.append(strA06);
        sb2.append(strA07);
        sb2.append(XZ.A02.A01);
        sb2.append(A05(34, 10, 74));
        sb2.append(strA08);
        sb2.append(strA07);
        sb2.append(C1057Xa.A08.A01);
        sb2.append(A05(7, 4, 98));
        A06 = sb2.toString();
        A09 = new ReentrantReadWriteLock();
        A07 = A09.readLock();
        A08 = A09.writeLock();
    }

    public C7W(C1058Xb c1058Xb) {
        this.A01 = c1058Xb;
    }

    private synchronized SQLiteDatabase A00() {
        if (this.A00 == null) {
            final C1058Xb c1058Xb = this.A01;
            this.A00 = new SQLiteOpenHelper(c1058Xb, this) { // from class: com.facebook.ads.redexgen.X.7X
                public static byte[] A01;
                public static String[] A02 = {"JShIJu3JRfHt43ypO9GqFaXtQU", "Uet3LTw8rLJmru1DFWkYPrIPq9yjzQ4", "LBYTyoU1fD8w8O4ue", "ZxNu1nQjo2XkCjw5ERk40jWGoeLjYM9V", "VhJY3C97J7J84q76u4hEYHgB0g", "Ro8Wdk2EPx5GRn22XYsr1QjtSyjSX", "SdOPztDY16h0BPmxgfN82QFEWJhjV", "9YM807W9r6X84VXv6l9L7RtBJQk8UQ"};
                public static final String A03;
                public final C7W A00;

                public static String A00(int i10, int i11, int i12) {
                    byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i10, i10 + i11);
                    for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
                        bArrCopyOfRange[i13] = (byte) ((bArrCopyOfRange[i13] ^ i12) ^ 76);
                    }
                    return new String(bArrCopyOfRange);
                }

                public static void A02() {
                    A01 = new byte[]{17, 1, 101, 100, 103, 96, 116, 109, 117, 1, 17, 48, 61, Field.PAGEREF, Field.AUTONUMOUT, Field.QUOTE, Field.ADDIN, Field.PAGEREF, 48, Field.MACROBUTTON, 61, Field.AUTONUMOUT, Field.ADDIN, 20, 7, 20, 31, 5, 2, Field.ADDIN, 48, Field.AUTONUMLGL, Field.AUTONUMLGL, Field.ADDIN, Field.GOTOBUTTON, Field.USERADDRESS, 61, 36, 60, Field.BARCODE, Field.ADDIN, Field.LISTNUM, 127, Field.SHAPE, 122, 111, 122, 121, 122, 104, 126, Field.FORMDROPDOWN, 126, 119, 107, 126, 105, 59, 120, 122, 117, 59, 117, 116, 111, 59, 121, 126, 59, 117, 110, 119, 119, 33, Field.IMPORT, 42, Field.AUTONUMLGL, Field.FILESIZE, Field.EQ, 36, Field.FILLIN, 41, 32, Field.FILESIZE, 44, Field.QUOTE, Field.FILESIZE, 32, 61, 44, Field.AUTONUM, Field.EQ, Field.AUTONUM, Field.FILESIZE, 6, 23, 4, 22, 13, 0, 22, Field.HYPERLINK, Field.LISTNUM, Field.TOA, Field.AUTOTEXT, Field.FILESIZE, Field.TOA, Field.DATA, 110, 103, 122, 109, 97, 111, 102, Field.CONTROL, 99, 109, 113, 123, Field.DATA, Field.AUTONUMLGL, Field.DATA, Field.FORMCHECKBOX, Field.FORMTEXT, Field.MACROBUTTON, 124, 121, 110, 56, 110, Field.MACROBUTTON, 121, 127};
                }

                static {
                    A02();
                    A03 = C7X.class.getSimpleName();
                }

                {
                    super(c1058Xb, A01(c1058Xb), (SQLiteDatabase.CursorFactory) null, 4);
                    if (this != null) {
                        this.A00 = this;
                        return;
                    }
                    throw new IllegalArgumentException(A00(41, 32, 87));
                }

                public static String A01(C1058Xb c1058Xb2) {
                    Locale locale = Locale.US;
                    Object[] objArr = {A00(0, 0, 95)};
                    String processName = A00(ShapeTypes.LEFT_RIGHT_RIBBON, 8, 81);
                    String str = String.format(locale, processName, objArr);
                    if (!IK.A21(c1058Xb2)) {
                        return str;
                    }
                    String defaultDbName = c1058Xb2.getPackageName();
                    String processName2 = ProcessUtils.getProcessName(c1058Xb2);
                    if (!defaultDbName.equals(processName2) && !TextUtils.isEmpty(processName2)) {
                        String defaultDbName2 = '_' + processName2;
                        return String.format(Locale.US, processName, defaultDbName2);
                    }
                    return str;
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onCreate(SQLiteDatabase sQLiteDatabase) {
                    for (C7a c7a : this.A00.A0M()) {
                        c7a.A07(sQLiteDatabase);
                    }
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
                    for (C7a c7a : this.A00.A0M()) {
                        c7a.A08(sQLiteDatabase);
                        c7a.A07(sQLiteDatabase);
                    }
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onOpen(SQLiteDatabase sQLiteDatabase) {
                    super.onOpen(sQLiteDatabase);
                    if (!sQLiteDatabase.isReadOnly()) {
                        sQLiteDatabase.execSQL(A00(101, 25, 68));
                    }
                }

                @Override // android.database.sqlite.SQLiteOpenHelper
                public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
                    if (i10 == 2 && i11 >= 3) {
                        String strA00 = A00(73, 28, 41);
                        if (A02[7].length() != 30) {
                            throw new RuntimeException();
                        }
                        A02[3] = "Uy0CZyDaBZXeJSQ63Y80hAJR5wsAelR7";
                        sQLiteDatabase.execSQL(strA00);
                    }
                    if (i10 <= 3 && i11 >= 4) {
                        C7U c7u = C1057Xa.A02;
                        sQLiteDatabase.execSQL(A00(11, 30, 61) + c7u.A01 + A00(0, 1, ShapeTypes.ELLIPSE_RIBBON_2) + c7u.A02 + A00(1, 10, 109));
                    }
                }
            };
        }
        return this.A00.getWritableDatabase();
    }

    private synchronized SQLiteDatabase A01() {
        SQLiteException e4 = null;
        for (int i10 = 0; i10 < 10; i10++) {
            try {
            } catch (SQLiteException e10) {
                e4 = e10;
                try {
                    Thread.sleep(100L);
                } catch (InterruptedException unused) {
                }
            }
        }
        this.A01.A07().A9C(A05(128, 8, 84), C04347s.A0v, new C04357t(e4));
        throw e4;
        return A00();
    }

    public final int A08(int i10) {
        A08.lock();
        try {
            return A0E().delete(A05(ShapeTypes.FLOW_CHART_INTERNAL_STORAGE, 6, 111), C1057Xa.A02.A01 + A05(3, 4, 28), new String[]{String.valueOf(i10 - 1)});
        } finally {
            A08.unlock();
        }
    }

    public final Cursor A09() {
        A07.lock();
        try {
            return this.A02.A0B();
        } finally {
            A07.unlock();
        }
    }

    public final Cursor A0A() {
        A07.lock();
        try {
            return this.A02.A0C();
        } finally {
            A07.unlock();
        }
    }

    public final Cursor A0B() {
        A07.lock();
        try {
            return this.A03.A0B();
        } finally {
            A07.unlock();
        }
    }

    public final Cursor A0C(int i10) {
        A07.lock();
        try {
            return A0E().rawQuery(A06 + A05(23, 7, 1) + String.valueOf(i10), null);
        } finally {
            A07.unlock();
        }
    }

    public final Cursor A0D(String str) {
        A07.lock();
        try {
            return this.A02.A0D(str);
        } finally {
            A07.unlock();
        }
    }

    public final SQLiteDatabase A0E() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            return A01();
        }
        throw new IllegalStateException(A05(64, 43, 96));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7Z != com.facebook.ads.internal.database.AdDatabaseQuery<T> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8W != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<T> */
    public final <T> AsyncTask A0F(final C7Z<T> c7z, final C8W<T> c8w) {
        Executor executor = LQ.A07;
        final C1058Xb c1058Xb = this.A01;
        return LN.A00(executor, new AsyncTask<Void, Void, T>(c1058Xb, c7z, c8w) { // from class: com.facebook.ads.redexgen.X.7V
            public static byte[] A04;
            public static String[] A05 = {"65r9CRdv0GoLRVNVjbjXzJK5P2ycj7FG", "0CWnyuhck9HOQgwCfxzQ09GVkx", "IEC2mc7xTTQi8lqWDODmms9jEFByhoZx", "6exEWFSZK9oTcnxcvUurXohDGqhdlb0H", "22QzghXqrFZ4DBGtDF", "dbvBYMdgslkBJuEWD9uCPJqFmtTt8cU5", "jZC4Ivj", "4jv2LQemXeCXPfpssPDUuPD2TleIiZzb"};
            public C7Y A00;
            public final C1058Xb A01;
            public final C7Z<T> A02;
            public final C8W<T> A03;

            public static String A01(int i10, int i11, int i12) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i10, i10 + i11);
                for (int i13 = 0; i13 < bArrCopyOfRange.length; i13++) {
                    int i14 = (bArrCopyOfRange[i13] - i12) - 116;
                    if (A05[7].charAt(12) != 'P') {
                        throw new RuntimeException();
                    }
                    A05[6] = "VTML";
                    bArrCopyOfRange[i13] = (byte) i14;
                }
                return new String(bArrCopyOfRange);
            }

            public static void A02() {
                A04 = new byte[]{31, Field.NUMCHARS, Field.GLOSSARY, Field.NUMCHARS, 29, Field.NUMCHARS, Field.DDEAUTO, 32};
            }

            static {
                A02();
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7V != com.facebook.ads.internal.database.AdDatabaseHelper$DatabaseQueryAsyncTask<T> */
            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7Z != com.facebook.ads.internal.database.AdDatabaseQuery<T> */
            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8W != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<T> */
            {
                this.A02 = c7z;
                this.A03 = c8w;
                this.A01 = c1058Xb;
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7V != com.facebook.ads.internal.database.AdDatabaseHelper$DatabaseQueryAsyncTask<T> */
            private final T A00(Void... voidArr) throws Throwable {
                if (C0720Jt.A02(this)) {
                    return null;
                }
                if (A05[6].length() == 11) {
                    throw new RuntimeException();
                }
                A05[2] = "4eGiZ19xQ4OxGjIavdFldPBRBlbWR0DL";
                T tA03 = null;
                try {
                    try {
                        tA03 = this.A02.A03();
                        this.A00 = this.A02.A00();
                        return tA03;
                    } catch (Exception e4) {
                        this.A01.A07().A9C(A01(0, 8, 71), C04347s.A0w, new C04357t(e4));
                        this.A00 = C7Y.A09;
                        return tA03;
                    }
                } catch (Throwable th2) {
                    C0720Jt.A00(th2, this);
                    return null;
                }
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7V != com.facebook.ads.internal.database.AdDatabaseHelper$DatabaseQueryAsyncTask<T> */
            @Override // android.os.AsyncTask
            public final /* bridge */ /* synthetic */ Object doInBackground(Void[] voidArr) throws Throwable {
                if (C0720Jt.A02(this)) {
                    return null;
                }
                try {
                    return A00(voidArr);
                } catch (Throwable th2) {
                    C0720Jt.A00(th2, this);
                    return null;
                }
            }

            /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.7V != com.facebook.ads.internal.database.AdDatabaseHelper$DatabaseQueryAsyncTask<T> */
            @Override // android.os.AsyncTask
            public final void onPostExecute(T result) throws Throwable {
                if (C0720Jt.A02(this)) {
                    return;
                }
                try {
                    if (this.A00 == null) {
                        this.A03.A02(result);
                    } else {
                        this.A03.A01(this.A00.A02(), this.A00.A03());
                    }
                } catch (Throwable th2) {
                    C0720Jt.A00(th2, this);
                }
            }
        }, new Void[0]);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.8W != com.facebook.ads.internal.eventstorage.AdEventStorageCallback<java.lang.String> */
    public final AsyncTask A0G(String str, int i10, String str2, double d, double d10, String str3, Map<String, String> data, C8W<String> c8w) {
        return A0F(new C0573Du(this, str2, str, i10, d, d10, str3, data), c8w);
    }

    public final void A0H() {
        A08.lock();
        try {
            this.A02.A09();
            this.A03.A09();
        } finally {
            A08.unlock();
        }
    }

    public final void A0I() {
        A08.lock();
        try {
            this.A03.A0D(this.A01);
        } finally {
            A08.unlock();
        }
    }

    public final boolean A0K(String str) {
        A08.lock();
        try {
            boolean zA0F = this.A02.A0F(str);
            Lock lock = A08;
            String[] strArr = A05;
            if (strArr[7].charAt(23) != strArr[1].charAt(23)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[4] = "8";
            strArr2[5] = "N";
            lock.unlock();
            return zA0F;
        } catch (Throwable th2) {
            A08.unlock();
            throw th2;
        }
    }

    public final boolean A0L(String str) {
        boolean z10;
        A08.lock();
        try {
            A0E().execSQL(A05(ShapeTypes.CLOUD, 7, 95) + A05(ShapeTypes.FLOW_CHART_INTERNAL_STORAGE, 6, 111) + A05(44, 5, 67) + C1057Xa.A02.A01 + A05(61, 1, 83) + C1057Xa.A02.A01 + A05(56, 2, 49) + A05(49, 7, 11) + C1057Xa.A04.A01 + A05(62, 2, 26), new String[]{str});
            z10 = true;
        } catch (SQLiteException unused) {
            z10 = false;
        }
        A08.unlock();
        String[] strArr = A05;
        if (strArr[0].charAt(2) != strArr[6].charAt(2)) {
            throw new RuntimeException();
        }
        A05[2] = "LEhHmvsdsEQXOsQ0B1AVwqczGhJrofDk";
        return z10;
    }

    public final C7a[] A0M() {
        return new C7a[]{this.A03, this.A02};
    }
}
