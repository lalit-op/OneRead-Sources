package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import java.util.Collections;
import p5.h;
import p5.i;
import q5.j;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f4460a = h.e("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        String str = f4460a;
        h.c().a(str, "Requesting diagnostics", new Throwable[0]);
        try {
            j jVarC = j.c(context);
            i iVarA = new i.a(DiagnosticsWorker.class).a();
            jVarC.getClass();
            jVarC.a(Collections.singletonList(iVarA));
        } catch (IllegalStateException e4) {
            h.c().b(str, "WorkManager is not initialized", e4);
        }
    }
}
