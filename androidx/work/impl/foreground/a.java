package androidx.work.impl.foreground;

import a6.b;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p5.h;
import q5.j;
import u5.c;
import u5.d;
import x5.e;
import y5.p;
import z5.l;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c, q5.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f4465j = h.e("SystemFgDispatcher");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f4466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a6.a f4467b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f4468c = new Object();
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f4469e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f4470f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashSet f4471g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f4472h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public InterfaceC0035a f4473i;

    /* JADX INFO: renamed from: androidx.work.impl.foreground.a$a, reason: collision with other inner class name */
    public interface InterfaceC0035a {
    }

    public a(Context context) {
        j jVarC = j.c(context);
        this.f4466a = jVarC;
        a6.a aVar = jVarC.d;
        this.f4467b = aVar;
        this.d = null;
        this.f4469e = new LinkedHashMap();
        this.f4471g = new HashSet();
        this.f4470f = new HashMap();
        this.f4472h = new d(context, aVar, this);
        jVarC.f15432f.a(this);
    }

    public static Intent a(Context context, String str, p5.d dVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", dVar.f15204a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", dVar.f15205b);
        intent.putExtra("KEY_NOTIFICATION", dVar.f15206c);
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent b(Context context, String str, p5.d dVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", dVar.f15204a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", dVar.f15205b);
        intent.putExtra("KEY_NOTIFICATION", dVar.f15206c);
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    @Override // q5.a
    public final void c(String str, boolean z10) {
        Map.Entry entry;
        synchronized (this.f4468c) {
            try {
                p pVar = (p) this.f4470f.remove(str);
                if (pVar != null ? this.f4471g.remove(pVar) : false) {
                    this.f4472h.c(this.f4471g);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        p5.d dVar = (p5.d) this.f4469e.remove(str);
        if (str.equals(this.d) && this.f4469e.size() > 0) {
            Iterator it = this.f4469e.entrySet().iterator();
            do {
                entry = (Map.Entry) it.next();
            } while (it.hasNext());
            this.d = (String) entry.getKey();
            if (this.f4473i != null) {
                p5.d dVar2 = (p5.d) entry.getValue();
                SystemForegroundService systemForegroundService = (SystemForegroundService) this.f4473i;
                systemForegroundService.f4462b.post(new x5.c(systemForegroundService, dVar2.f15204a, dVar2.f15206c, dVar2.f15205b));
                SystemForegroundService systemForegroundService2 = (SystemForegroundService) this.f4473i;
                systemForegroundService2.f4462b.post(new e(systemForegroundService2, dVar2.f15204a));
            }
        }
        InterfaceC0035a interfaceC0035a = this.f4473i;
        if (dVar == null || interfaceC0035a == null) {
            return;
        }
        h.c().a(f4465j, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(dVar.f15204a), str, Integer.valueOf(dVar.f15205b)), new Throwable[0]);
        SystemForegroundService systemForegroundService3 = (SystemForegroundService) interfaceC0035a;
        systemForegroundService3.f4462b.post(new e(systemForegroundService3, dVar.f15204a));
    }

    @Override // u5.c
    public final void e(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            h.c().a(f4465j, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
            j jVar = this.f4466a;
            ((b) jVar.d).a(new l(jVar, str, true));
        }
    }

    @Override // u5.c
    public final void f(List<String> list) {
    }
}
