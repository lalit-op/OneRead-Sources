package a5;

import android.database.Cursor;
import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import com.google.android.exoplayer2.d0;
import com.google.android.exoplayer2.z0;
import com.my.target.a6;
import com.my.target.ads.BaseInterstitialAd;
import com.my.target.c7;
import com.my.target.d5;
import com.my.target.n0;
import com.my.target.nativeads.NativeAd;
import com.my.target.nativeads.NativeBannerAd;
import com.my.target.o3;
import com.my.target.v0;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements p3.a, q8.p.a, ka.l.a, ka.f, com.google.firebase.storage.q.a, com.my.target.l.b, n0.a, v0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f118a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f119b;

    public /* synthetic */ d(Object obj, int i10) {
        this.f118a = i10;
        this.f119b = obj;
    }

    @Override // com.my.target.n0.a
    public final void a() {
        ((c7) this.f119b).a();
    }

    @Override // com.my.target.l.b
    public final void a(com.my.target.o oVar, String str) {
        int i10 = this.f118a;
        Object obj = this.f119b;
        switch (i10) {
            case 7:
                ((BaseInterstitialAd) obj).handleResult((o3) oVar, str);
                break;
            case 10:
                ((NativeAd) obj).handleResult((a6) oVar, str);
                break;
            default:
                ((NativeBannerAd) obj).handleResult((a6) oVar, str);
                break;
        }
    }

    @Override // ka.f
    public final void accept(Object obj) {
        ((com.google.android.exoplayer2.drm.c.a) obj).e((Exception) this.f119b);
    }

    @Override // p3.a, q8.p.a
    public final Object apply(Object obj) {
        int i10 = this.f118a;
        Object obj2 = this.f119b;
        switch (i10) {
            case 0:
                ((d5.a) obj).i((String) obj2);
                break;
            default:
                q8.p pVar = (q8.p) obj2;
                Cursor cursor = (Cursor) obj;
                g8.b bVar = q8.p.f15492f;
                pVar.getClass();
                while (cursor.moveToNext()) {
                    pVar.m(cursor.getInt(0), LogEventDropped.Reason.MAX_RETRIES_REACHED, cursor.getString(1));
                }
                break;
        }
        return null;
    }

    @Override // com.google.firebase.storage.q.a
    public final void b(Object obj, com.google.firebase.storage.n.a aVar) {
        com.google.firebase.storage.n<?> nVar = (com.google.firebase.storage.n) this.f119b;
        HashMap<Integer, HashSet<Integer>> map = com.google.firebase.storage.n.f8612j;
        nVar.getClass();
        com.google.firebase.storage.o.f8622c.b(nVar);
        ((zb.d) obj).onFailure(aVar.a());
    }

    @Override // com.my.target.v0.a
    public final void d() {
        ((d5.e) this.f119b).a();
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        int i10 = this.f118a;
        Object obj2 = this.f119b;
        switch (i10) {
            case 3:
                ((z0.c) obj).onMediaMetadataChanged(d0.this.K);
                break;
            default:
                ((z0.c) obj).onVideoSizeChanged((la.p) obj2);
                break;
        }
    }
}
