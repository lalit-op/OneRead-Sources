package s5;

import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import p5.h;
import q5.d;
import y5.p;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f16009b = h.e("SystemAlarmScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f16010a;

    public b(Context context) {
        this.f16010a = context.getApplicationContext();
    }

    @Override // q5.d
    public final void a(p... pVarArr) {
        for (p pVar : pVarArr) {
            h.c().a(f16009b, String.format("Scheduling work with workSpecId %s", pVar.f18894a), new Throwable[0]);
            String str = pVar.f18894a;
            Context context = this.f16010a;
            context.startService(androidx.work.impl.background.systemalarm.a.b(context, str));
        }
    }

    @Override // q5.d
    public final boolean b() {
        return true;
    }

    @Override // q5.d
    public final void d(String str) {
        String str2 = androidx.work.impl.background.systemalarm.a.d;
        Context context = this.f16010a;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        context.startService(intent);
    }
}
