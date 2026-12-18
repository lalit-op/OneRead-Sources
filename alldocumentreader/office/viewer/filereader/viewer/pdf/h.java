package alldocumentreader.office.viewer.filereader.viewer.pdf;

import alldocumentreader.office.viewer.filereader.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Handler;
import android.view.ViewGroup;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.z0;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.my.target.a6;
import com.my.target.b4;
import com.my.target.nativeads.NativeAd;
import com.my.target.nativeads.NativeBannerAd;
import com.my.target.p8;
import com.my.target.s8;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements wh.c, ka.l.b, ka.l.a, MediaCodecUtil.f, vd.b, zb.a, zb.f, com.google.firebase.storage.q.a, com.my.target.d.a, com.my.target.l.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1376b;

    public /* synthetic */ h(Object obj, int i10) {
        this.f1375a = i10;
        this.f1376b = obj;
    }

    @Override // com.my.target.d.a
    public final void a(Context context) {
        ((b4) this.f1376b).a(context);
    }

    @Override // com.my.target.l.b
    public final void a(com.my.target.o oVar, String str) {
        int i10 = this.f1375a;
        Object obj = this.f1376b;
        switch (i10) {
            case 11:
                ((NativeAd) obj).handleResult((a6) oVar, str);
                break;
            case 12:
                ((NativeBannerAd) obj).handleResult((a6) oVar, str);
                break;
            default:
                ((p8) obj).a((s8) oVar, str);
                break;
        }
    }

    @Override // ka.l.b
    public final void a(Object obj, ka.h hVar) {
        com.google.android.exoplayer2.d0 d0Var = (com.google.android.exoplayer2.d0) this.f1376b;
        int i10 = com.google.android.exoplayer2.d0.f5956g0;
        d0Var.getClass();
        ((z0.c) obj).onEvents(d0Var.f5964f, new z0.b(hVar));
    }

    @Override // com.google.firebase.storage.q.a
    public final void b(Object obj, com.google.firebase.storage.n.a aVar) {
        com.google.firebase.storage.n<?> nVar = (com.google.firebase.storage.n) this.f1376b;
        HashMap<Integer, HashSet<Integer>> map = com.google.firebase.storage.n.f8612j;
        nVar.getClass();
        com.google.firebase.storage.o.f8622c.b(nVar);
        ((zb.c) obj).onComplete(nVar);
    }

    public final void c(float f10) {
        ViewGroup viewGroup;
        e0 e0Var;
        PDFPreviewActivity pDFPreviewActivity = (PDFPreviewActivity) this.f1376b;
        String str = PDFPreviewActivity.f1235q1;
        pDFPreviewActivity.getClass();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((int) (f10 * 10.0f)) * 10);
        if (pDFPreviewActivity.Q0 == null) {
            pDFPreviewActivity.Q0 = fd.b.t("JQ==", "xjKHiLqh");
        }
        sb2.append(pDFPreviewActivity.Q0);
        String string = sb2.toString();
        int i10 = 0;
        if (pDFPreviewActivity.O != null) {
            Handler handler = pDFPreviewActivity.f1267q;
            PDFPreviewActivity.m mVar = pDFPreviewActivity.f1260m1;
            handler.removeCallbacks(mVar);
            pDFPreviewActivity.O.setVisibility(0);
            pDFPreviewActivity.P.setText(string);
            handler.postDelayed(mVar, 1500L);
        }
        if (!pDFPreviewActivity.C0 && !pDFPreviewActivity.f1261n0 && pDFPreviewActivity.F0 && !pDFPreviewActivity.f1265p0 && (viewGroup = pDFPreviewActivity.A) != null && viewGroup.getVisibility() == 8 && (e0Var = pDFPreviewActivity.t) != null && e0Var.p()) {
            pDFPreviewActivity.f1265p0 = true;
            ViewGroup viewGroup2 = pDFPreviewActivity.A;
            int dimensionPixelSize = pDFPreviewActivity.getResources().getDimensionPixelSize(R.dimen.actionBarSize);
            k kVar = new k(pDFPreviewActivity, 1);
            d dVar = new d(pDFPreviewActivity, i10);
            kotlin.jvm.internal.f.f(viewGroup2, fd.b.t("BGkLdw==", "1zkE5Lgt"));
            ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(450L);
            valueAnimatorOfFloat.addUpdateListener(new r.i(layoutParams, dimensionPixelSize, viewGroup2));
            valueAnimatorOfFloat.addListener(new r.k(viewGroup2, kVar, dVar));
            valueAnimatorOfFloat.start();
            Boolean bool = Boolean.TRUE;
            pDFPreviewActivity.k0(bool, bool);
            pDFPreviewActivity.A.postDelayed(new e(pDFPreviewActivity, 1), 500L);
        }
        pDFPreviewActivity.l0();
        pDFPreviewActivity.F0();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.f
    public final int d(Object obj) {
        com.google.android.exoplayer2.j0 j0Var = (com.google.android.exoplayer2.j0) this.f1376b;
        com.google.android.exoplayer2.mediacodec.d dVar = (com.google.android.exoplayer2.mediacodec.d) obj;
        Pattern pattern = MediaCodecUtil.f6311a;
        try {
            return dVar.c(j0Var) ? 1 : 0;
        } catch (MediaCodecUtil.DecoderQueryException unused) {
            return -1;
        }
    }

    @Override // vd.b
    public final void g(vd.a aVar) {
        sd.a aVar2 = (sd.a) this.f1376b;
        synchronized (aVar2) {
            if (aVar2.f16067b instanceof vd.c) {
                aVar2.f16068c.add(aVar);
            }
            aVar2.f16067b.g(aVar);
        }
    }

    @Override // zb.f
    public final zb.g h(Object obj) {
        int i10 = this.f1375a;
        Object obj2 = this.f1376b;
        switch (i10) {
            case 7:
                te.e eVar = (te.e) obj2;
                zb.g<ue.f> gVarB = eVar.f16312c.b();
                zb.g<ue.f> gVarB2 = eVar.d.b();
                return zb.j.g(gVarB, gVarB2).j(eVar.f16311b, new u8.g(2, eVar, gVarB, gVarB2));
            default:
                int[] iArr = ConfigFetchHandler.f8530j;
                return zb.j.e((ConfigFetchHandler.a) obj2);
        }
    }

    @Override // ka.l.a
    public final void invoke(Object obj) {
        ((z0.c) obj).onMetadata((k9.a) this.f1376b);
    }

    @Override // zb.a
    public final Object then(zb.g gVar) {
        zb.h hVar = (zb.h) this.f1376b;
        ExecutorService executorService = wd.j0.f18581a;
        if (gVar.o()) {
            hVar.b(gVar.l());
            return null;
        }
        if (gVar.k() == null) {
            return null;
        }
        hVar.a(gVar.k());
        return null;
    }
}
