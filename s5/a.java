package s5;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import androidx.room.RoomDatabase;
import androidx.work.impl.WorkDatabase;
import p5.h;
import q5.j;
import y5.d;
import y5.g;
import y5.i;
import z5.f;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f16008a = h.e("Alarms");

    public static void a(int i10, String str, Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, androidx.work.impl.background.systemalarm.a.a(context, str), Build.VERSION.SDK_INT >= 23 ? 603979776 : 536870912);
        if (service == null || alarmManager == null) {
            return;
        }
        h.c().a(f16008a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i10)), new Throwable[0]);
        alarmManager.cancel(service);
    }

    public static void b(Context context, j jVar, String str, long j10) {
        int iIntValue;
        WorkDatabase workDatabase = jVar.f15430c;
        i iVar = (i) workDatabase.n();
        g gVarA = iVar.a(str);
        if (gVarA != null) {
            a(gVarA.f18881b, str, context);
            c(context, str, gVarA.f18881b, j10);
            return;
        }
        synchronized (f.class) {
            workDatabase.c();
            try {
                Long lA = ((y5.f) workDatabase.m()).a("next_alarm_manager_id");
                int i10 = 0;
                iIntValue = lA != null ? lA.intValue() : 0;
                if (iIntValue != Integer.MAX_VALUE) {
                    i10 = iIntValue + 1;
                }
                ((y5.f) workDatabase.m()).b(new d("next_alarm_manager_id", i10));
                workDatabase.j();
                workDatabase.g();
            } catch (Throwable th2) {
                workDatabase.g();
                throw th2;
            }
        }
        g gVar = new g(str, iIntValue);
        RoomDatabase roomDatabase = iVar.f18882a;
        roomDatabase.b();
        roomDatabase.c();
        try {
            iVar.f18883b.f(gVar);
            roomDatabase.j();
            roomDatabase.g();
            c(context, str, iIntValue, j10);
        } catch (Throwable th3) {
            roomDatabase.g();
            throw th3;
        }
    }

    public static void c(Context context, String str, int i10, long j10) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i10, androidx.work.impl.background.systemalarm.a.a(context, str), Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728);
        if (alarmManager != null) {
            alarmManager.setExact(0, j10, service);
        }
    }
}
