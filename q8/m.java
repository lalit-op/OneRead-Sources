package q8;

import android.database.Cursor;
import android.util.Log;
import com.google.android.exoplayer2.d0;
import com.google.android.exoplayer2.x0;
import com.google.android.exoplayer2.z0;
import com.my.target.InstreamResearch;
import com.my.target.b0;
import com.my.target.d2;
import com.my.target.d6;
import com.my.target.instreamads.InstreamAudioAd;
import com.my.target.n9;
import com.my.target.p9;
import com.my.target.r2;
import com.my.target.u2;
import com.my.target.w2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements p.a, ka.l.a, me.a.InterfaceC0164a, u2.b, b0.e.a, d2.a, com.my.target.l.b, p9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15487b;

    public /* synthetic */ m(Object obj, int i10) {
        this.f15486a = i10;
        this.f15487b = obj;
    }

    @Override // com.my.target.b0.e.a
    public final void a() {
        ((b0) this.f15487b).g();
    }

    @Override // com.my.target.l.b
    public final void a(com.my.target.o oVar, String str) {
        int i10 = this.f15486a;
        Object obj = this.f15487b;
        switch (i10) {
            case 4:
                ((InstreamResearch) obj).handleResult((w2) oVar, str);
                break;
            default:
                ((InstreamAudioAd) obj).handleResult((r2) oVar, str);
                break;
        }
    }

    @Override // com.my.target.d2.a
    public final void a(boolean z10) {
        int i10 = this.f15486a;
        Object obj = this.f15487b;
        switch (i10) {
            case 6:
                ((d6) obj).c(z10);
                break;
            default:
                ((n9) obj).b(z10);
                break;
        }
    }

    @Override // q8.p.a
    public final Object apply(Object obj) {
        Map map = (Map) this.f15487b;
        Cursor cursor = (Cursor) obj;
        while (cursor.moveToNext()) {
            long j10 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j10));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j10), hashSet);
            }
            hashSet.add(new p.b(cursor.getString(1), cursor.getString(2)));
        }
        return null;
    }

    @Override // me.a.InterfaceC0164a
    public final void d(me.b bVar) {
        sd.a aVar = (sd.a) this.f15487b;
        aVar.getClass();
        a0.b bVar2 = a0.b.O;
        bVar2.h("AnalyticsConnector now available.");
        jd.a aVar2 = (jd.a) bVar.get();
        r1.b bVar3 = new r1.b(aVar2);
        sd.b bVar4 = new sd.b();
        jd.b bVarF = aVar2.f("clx", bVar4);
        if (bVarF == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register AnalyticsConnectorListener with Crashlytics origin.", null);
            }
            jd.b bVarF2 = aVar2.f("crash", bVar4);
            if (bVarF2 != null) {
                Log.w("FirebaseCrashlytics", "A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.", null);
            }
            bVarF = bVarF2;
        }
        if (bVarF == null) {
            bVar2.x("Could not register Firebase Analytics listener; a listener is already registered.", null);
            return;
        }
        bVar2.h("Registered Firebase Analytics listener.");
        c2.a aVar3 = new c2.a(8);
        ud.c cVar = new ud.c(bVar3, TimeUnit.MILLISECONDS);
        synchronized (aVar) {
            Iterator it = aVar.f16068c.iterator();
            while (it.hasNext()) {
                aVar3.g((vd.a) it.next());
            }
            bVar4.f16070b = aVar3;
            bVar4.f16069a = cVar;
            aVar.f16067b = aVar3;
            aVar.f16066a = cVar;
        }
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        int i10 = this.f15486a;
        Object obj2 = this.f15487b;
        switch (i10) {
            case 1:
                int i11 = d0.f5956g0;
                ((z0.c) obj).onTracksInfoChanged(((x0) obj2).f6910i.d);
                break;
            default:
                ((z0.c) obj).onDeviceInfoChanged((com.google.android.exoplayer2.n) obj2);
                break;
        }
    }
}
