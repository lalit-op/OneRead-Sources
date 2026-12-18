package alldocumentreader.office.viewer.filereader.pages;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.google.android.exoplayer2.d0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.x0;
import com.google.android.exoplayer2.z0;
import com.google.firebase.abt.AbtException;
import com.my.target.a4;
import com.my.target.common.MyTargetActivity;
import com.my.target.f5;
import com.my.target.h6;
import com.my.target.k6;
import com.my.target.nativeads.NativeAppwallAd;
import com.my.target.q0;
import com.my.target.r0;
import com.my.target.r9;
import java.net.HttpURLConnection;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import wd.j0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements com.google.android.material.tabs.d.b, q8.p.a, ka.l.a, zb.a, zb.f, a4.b, f5.b.a, h6.c, q0.a, r9.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f634b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f633a = i10;
        this.f634b = obj;
    }

    @Override // com.my.target.f5.b.a, com.my.target.q0.a, com.my.target.r9.d
    public final void a() {
        int i10 = this.f633a;
        Object obj = this.f634b;
        switch (i10) {
            case 10:
                ((f5) obj).i();
                break;
            case 11:
            default:
                ((MyTargetActivity) obj).finish();
                break;
            case 12:
                ((r0) obj).a();
                break;
        }
    }

    @Override // com.my.target.l.b
    public final void a(com.my.target.o oVar, String str) {
        ((NativeAppwallAd) this.f634b).handleResult((k6) oVar, str);
    }

    @Override // q8.p.a
    public final Object apply(Object obj) {
        q8.p pVar = (q8.p) this.f634b;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        g8.b bVar = q8.p.f15492f;
        pVar.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + pVar.f15494b.a()).execute();
        return null;
    }

    @Override // com.my.target.a4.b
    public final void c() {
        ((a4) this.f634b).c();
    }

    @Override // zb.f
    public final zb.g h(Object obj) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.f634b;
        int[] iArr = com.google.firebase.remoteconfig.internal.c.f8567p;
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", ((ne.g) obj).a());
        return zb.j.e(null);
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        int i10 = this.f633a;
        Object obj2 = this.f634b;
        switch (i10) {
            case 3:
                int i11 = d0.f5956g0;
                ((z0.c) obj).onPlaybackStateChanged(((x0) obj2).f6906e);
                break;
            case 4:
                int i12 = d0.f5956g0;
                ((z0.c) obj).onMediaMetadataChanged((o0) obj2);
                break;
            default:
                ((z0.c) obj).onAvailableCommandsChanged(((d0) obj2).J);
                break;
        }
    }

    @Override // zb.a
    public final Object then(zb.g gVar) {
        boolean z10;
        switch (this.f633a) {
            case 6:
                CountDownLatch countDownLatch = (CountDownLatch) this.f634b;
                ExecutorService executorService = j0.f18581a;
                countDownLatch.countDown();
                return null;
            default:
                te.e eVar = (te.e) this.f634b;
                eVar.getClass();
                if (gVar.o()) {
                    ue.e eVar2 = eVar.f16312c;
                    synchronized (eVar2) {
                        eVar2.f16751c = zb.j.e(null);
                        break;
                    }
                    eVar2.f16750b.a();
                    if (gVar.l() != null) {
                        JSONArray jSONArray = ((ue.f) gVar.l()).d;
                        gd.b bVar = eVar.f16310a;
                        if (bVar != null) {
                            try {
                                bVar.c(te.e.d(jSONArray));
                            } catch (AbtException e4) {
                                Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e4);
                            } catch (JSONException e10) {
                                Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e10);
                            }
                        }
                    } else {
                        Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
                    }
                    z10 = true;
                    break;
                } else {
                    z10 = false;
                }
                return Boolean.valueOf(z10);
        }
    }
}
