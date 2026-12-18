package com.google.android.gms.ads.internal.util;

import android.content.Context;
import androidx.work.NetworkType;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.ads.internal.offline.buffering.OfflineNotificationPoster;
import com.google.android.gms.ads.internal.offline.buffering.OfflinePingSender;
import com.google.android.gms.internal.ads.zzbza;
import java.util.Collections;
import java.util.HashMap;
import p5.i;
import q5.j;
import sb.a;
import sb.b;
import y5.p;
import ya.g0;

/* JADX INFO: loaded from: classes.dex */
public class WorkManagerUtil extends g0 {
    @UsedByReflection("This class must be instantiated reflectively so that the default class loader can be used.")
    public WorkManagerUtil() {
    }

    @Override // ya.h0
    public final void zze(a aVar) {
        Context context = (Context) b.I(aVar);
        try {
            j.d(context.getApplicationContext(), new androidx.work.a(new androidx.work.a.C0032a()));
        } catch (IllegalStateException unused) {
        }
        try {
            j jVarC = j.c(context);
            jVarC.getClass();
            ((a6.b) jVarC.d).a(new z5.b(jVarC));
            p5.b.a aVar2 = new p5.b.a();
            aVar2.f15198a = NetworkType.CONNECTED;
            p5.b bVar = new p5.b(aVar2);
            i.a aVar3 = new i.a(OfflinePingSender.class);
            aVar3.f15217b.f18902j = bVar;
            aVar3.f15218c.add("offline_ping_sender_work");
            jVarC.a(Collections.singletonList(aVar3.a()));
        } catch (IllegalStateException e4) {
            zzbza.zzk("Failed to instantiate WorkManager.", e4);
        }
    }

    @Override // ya.h0
    public final boolean zzf(a aVar, String str, String str2) throws Throwable {
        Context context = (Context) b.I(aVar);
        try {
            j.d(context.getApplicationContext(), new androidx.work.a(new androidx.work.a.C0032a()));
        } catch (IllegalStateException unused) {
        }
        p5.b.a aVar2 = new p5.b.a();
        aVar2.f15198a = NetworkType.CONNECTED;
        p5.b bVar = new p5.b(aVar2);
        HashMap map = new HashMap();
        map.put("uri", str);
        map.put("gws_query_id", str2);
        androidx.work.b bVar2 = new androidx.work.b(map);
        androidx.work.b.b(bVar2);
        i.a aVar3 = new i.a(OfflineNotificationPoster.class);
        p pVar = aVar3.f15217b;
        pVar.f18902j = bVar;
        pVar.f18897e = bVar2;
        aVar3.f15218c.add("offline_notification_work");
        i iVarA = aVar3.a();
        try {
            j jVarC = j.c(context);
            jVarC.getClass();
            jVarC.a(Collections.singletonList(iVarA));
            return true;
        } catch (IllegalStateException e4) {
            zzbza.zzk("Failed to instantiate WorkManager.", e4);
            return false;
        }
    }
}
