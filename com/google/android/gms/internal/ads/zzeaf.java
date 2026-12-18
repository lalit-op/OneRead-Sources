package com.google.android.gms.internal.ads;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.RemoteException;
import java.util.concurrent.Callable;
import va.q;
import wa.u;
import ya.h0;
import ya.h1;
import ya.x0;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeaf extends SQLiteOpenHelper {
    private final Context zza;
    private final zzfuu zzb;

    public zzeaf(Context context, zzfuu zzfuuVar) {
        super(context, "AdMobOfflineBufferedPings.db", (SQLiteDatabase.CursorFactory) null, ((Integer) u.d.f17802c.zzb(zzbar.zzhJ)).intValue());
        this.zza = context;
        this.zzb = zzfuuVar;
    }

    public static /* synthetic */ Void zzb(zzbzf zzbzfVar, SQLiteDatabase sQLiteDatabase) {
        zzj(sQLiteDatabase, zzbzfVar);
        return null;
    }

    public static /* synthetic */ void zzf(SQLiteDatabase sQLiteDatabase, String str, zzbzf zzbzfVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("event_state", (Integer) 1);
        sQLiteDatabase.update("offline_buffered_pings", contentValues, "gws_query_id = ?", new String[]{str});
        zzj(sQLiteDatabase, zzbzfVar);
    }

    public static final void zzi(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.delete("offline_buffered_pings", "gws_query_id = ? AND event_state = ?", new String[]{str, Integer.toString(0)});
    }

    private static void zzj(SQLiteDatabase sQLiteDatabase, zzbzf zzbzfVar) {
        sQLiteDatabase.beginTransaction();
        try {
            Cursor cursorQuery = sQLiteDatabase.query("offline_buffered_pings", new String[]{"url"}, "event_state = 1", null, null, null, "timestamp ASC", null);
            int count = cursorQuery.getCount();
            String[] strArr = new String[count];
            int i10 = 0;
            while (cursorQuery.moveToNext()) {
                int columnIndex = cursorQuery.getColumnIndex("url");
                if (columnIndex != -1) {
                    strArr[i10] = cursorQuery.getString(columnIndex);
                }
                i10++;
            }
            cursorQuery.close();
            sQLiteDatabase.delete("offline_buffered_pings", "event_state = ?", new String[]{Integer.toString(1)});
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
            for (int i11 = 0; i11 < count; i11++) {
                zzbzfVar.zza(strArr[i11]);
            }
        } catch (Throwable th2) {
            sQLiteDatabase.endTransaction();
            throw th2;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE offline_buffered_pings (timestamp INTEGER PRIMARY_KEY, gws_query_id TEXT, url TEXT, event_state INTEGER)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS offline_buffered_pings");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS offline_buffered_pings");
    }

    public final Void zza(zzeah zzeahVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("timestamp", Long.valueOf(zzeahVar.zza));
        contentValues.put("gws_query_id", zzeahVar.zzb);
        contentValues.put("url", zzeahVar.zzc);
        contentValues.put("event_state", Integer.valueOf(zzeahVar.zzd - 1));
        sQLiteDatabase.insert("offline_buffered_pings", null, contentValues);
        h1 h1Var = q.B.f17160c;
        h0 h0VarF = h1.F(this.zza);
        if (h0VarF != null) {
            try {
                h0VarF.zze(new sb.b(this.zza));
            } catch (RemoteException e4) {
                x0.b("Failed to schedule offline ping sender.", e4);
            }
        }
        return null;
    }

    public final void zzc(final String str) {
        zze(new zzfcd() { // from class: com.google.android.gms.internal.ads.zzeac
            @Override // com.google.android.gms.internal.ads.zzfcd
            public final Object zza(Object obj) {
                zzeaf.zzi((SQLiteDatabase) obj, str);
                return null;
            }
        });
    }

    public final void zzd(final zzeah zzeahVar) {
        zze(new zzfcd() { // from class: com.google.android.gms.internal.ads.zzeaa
            @Override // com.google.android.gms.internal.ads.zzfcd
            public final Object zza(Object obj) {
                this.zza.zza(zzeahVar, (SQLiteDatabase) obj);
                return null;
            }
        });
    }

    public final void zze(zzfcd zzfcdVar) {
        zzfuj.zzq(this.zzb.zzb(new Callable() { // from class: com.google.android.gms.internal.ads.zzdzy
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.getWritableDatabase();
            }
        }), new zzeae(this, zzfcdVar), this.zzb);
    }

    public final void zzg(final SQLiteDatabase sQLiteDatabase, final zzbzf zzbzfVar, final String str) {
        this.zzb.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdzz
            @Override // java.lang.Runnable
            public final void run() {
                zzeaf.zzf(sQLiteDatabase, str, zzbzfVar);
            }
        });
    }

    public final void zzh(final zzbzf zzbzfVar, final String str) {
        zze(new zzfcd() { // from class: com.google.android.gms.internal.ads.zzead
            @Override // com.google.android.gms.internal.ads.zzfcd
            public final Object zza(Object obj) {
                this.zza.zzg((SQLiteDatabase) obj, zzbzfVar, str);
                return null;
            }
        });
    }
}
