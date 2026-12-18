package alldocumentreader.office.viewer.filereader.main;

import a5.p;
import alldocumentreader.office.viewer.filereader.MainActivity;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import alldocumentreader.office.viewer.filereader.viewer.pdf.PDFPreviewActivity;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.SQLException;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.appcompat.app.b.DBDataRepo;
import androidx.concurrent.futures.AbstractResolvableFuture;
import com.google.android.datatransport.Priority;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.google.firebase.storage.q;
import com.my.target.e9;
import com.my.target.y4;
import j8.t;
import j8.v;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import ka.z;
import lib.zj.pdfeditor.LinkInfo;
import lib.zj.pdfeditor.PDFReaderView;
import yd.b0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f442c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f440a = i10;
        this.f441b = obj;
        this.f442c = obj2;
    }

    private final void a() {
        q qVar = (q) this.f441b;
        Object obj = this.f442c;
        qVar.getClass();
        com.google.android.gms.common.internal.l.h(obj);
        synchronized (qVar.f8632c.f8613a) {
            qVar.f8631b.remove(obj);
            qVar.f8630a.remove(obj);
            ve.a.f17284c.a(obj);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        File fileW;
        int i10;
        Set set;
        Object obj;
        boolean z10 = false;
        int i11 = 1;
        switch (this.f440a) {
            case 0:
                HomeFragment homeFragment = (HomeFragment) this.f441b;
                Context context = (Context) this.f442c;
                kotlin.jvm.internal.f.f(homeFragment, fd.b.t("BmgHc0Ew", "24REkS1f"));
                kotlin.jvm.internal.f.f(context, fd.b.t("QGl0", "ICGwhkPj"));
                if (Build.VERSION.SDK_INT < 30 || HomeFragment.x0(context)) {
                    return;
                }
                MainActivity mainActivity = context instanceof MainActivity ? (MainActivity) context : null;
                if (mainActivity != null) {
                    alldocumentreader.office.viewer.filereader.permission.a aVar = mainActivity.f314w;
                    if (aVar != null && aVar.isShowing()) {
                        z10 = true;
                    }
                }
                if (z10) {
                    return;
                }
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, fd.b.t("U25VclZpHiABMWpuPCBBZShtHnMDaVlu", "or219zcO"), fd.b.t("Gm8DZVQxBW4/ZhFsNl8baFx3", "OWaQnl9h"));
                return;
            case 1:
                alldocumentreader.office.viewer.filereader.pages.dialog.k kVar = (alldocumentreader.office.viewer.filereader.pages.dialog.k) this.f441b;
                lh.a aVar2 = (lh.a) this.f442c;
                int i12 = alldocumentreader.office.viewer.filereader.pages.dialog.k.r0;
                kotlin.jvm.internal.f.f(kVar, fd.b.t("EGgkc0Aw", "wDso1zvF"));
                kotlin.jvm.internal.f.f(aVar2, fd.b.t("QG8jRQpk", "Z3po2hCy"));
                kVar.u0();
                aVar2.invoke();
                return;
            case 2:
                PDFPreviewActivity pDFPreviewActivity = (PDFPreviewActivity) this.f441b;
                Bundle bundle = (Bundle) this.f442c;
                String str = PDFPreviewActivity.f1235q1;
                pDFPreviewActivity.getClass();
                try {
                    Intent intent = pDFPreviewActivity.getIntent();
                    if (fd.b.t("E24KcgppPi45bgxlPXRGYVB0W28tLhtJc1c=", "61So1kyT").equals(intent.getAction())) {
                        Bundle bundle2 = pDFPreviewActivity.r0;
                        pDFPreviewActivity.f1271t0 = bundle2 != null ? (Uri) bundle2.getParcelable(fd.b.t("B3Jp", "1LanQCcu")) : intent.getData();
                        String stringExtra = intent.getStringExtra(fd.b.t("HXALbjVhKXMnbwpk", "kSNdlwSK"));
                        if (!TextUtils.isEmpty(stringExtra)) {
                            pDFPreviewActivity.f1279y0 = stringExtra;
                        }
                        boolean booleanExtra = intent.getBooleanExtra(fd.b.t("BmgHcgFfL3Jp", "4OcRef5x"), false);
                        pDFPreviewActivity.f1270s0 = booleanExtra;
                        if (booleanExtra && com.drojian.pdfscanner.baselib.utils.a.d(pDFPreviewActivity.f1271t0) && (fileW = a.m.w(pDFPreviewActivity, com.drojian.pdfscanner.baselib.utils.a.a(pDFPreviewActivity, pDFPreviewActivity.f1271t0), pDFPreviewActivity.f1271t0)) != null) {
                            e0.d dVarX = LoadFileRepo.f404m.a(pDFPreviewActivity).x(fileW);
                            if (dVarX == null) {
                                dVarX = LoadFileDataUtil.b(pDFPreviewActivity, fileW.getPath());
                            }
                            if (dVarX != null && ((i10 = dVarX.f10471a) == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 7)) {
                                z10 = true;
                            }
                            if (z10) {
                                a0.a.f45b0 = true;
                                a0.a.f47d0 = true;
                                if (dVarX != null) {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    long j10 = rb.a.f15849z;
                                    if (jCurrentTimeMillis <= j10) {
                                        jCurrentTimeMillis = 1 + j10;
                                    }
                                    rb.a.f15849z = jCurrentTimeMillis;
                                    dVarX.f10473c = jCurrentTimeMillis;
                                    DBDataRepo.f1654l.a(pDFPreviewActivity).b(dVarX);
                                }
                            }
                            pDFPreviewActivity.f1271t0 = Uri.fromFile(fileW);
                        }
                    }
                    break;
                } catch (Throwable th2) {
                    fd.b.P(fd.b.t("FHAsaAJ1", "nh66RATI"), th2);
                }
                try {
                    if (fd.b.t("BW4pcgtpKS5ZbjllOnRkYQV0P28sLiVJClc=", "lmzxOrDV").equals(pDFPreviewActivity.getIntent().getAction())) {
                        String strDecode = Uri.decode(pDFPreviewActivity.f1271t0.getEncodedPath());
                        if (strDecode == null) {
                            strDecode = pDFPreviewActivity.f1271t0.toString();
                        }
                        pDFPreviewActivity.f1277x0 = pDFPreviewActivity.s0(strDecode);
                    }
                    break;
                } catch (Throwable th3) {
                    fd.b.P(fd.b.t("AnAPY2M=", "UcM0sQZQ"), th3);
                }
                pDFPreviewActivity.runOnUiThread(new h.o(i11, pDFPreviewActivity, bundle));
                return;
            case 3:
                ((p) this.f441b).getClass();
                new ArrayList(0);
                throw null;
            case 4:
                EditText editText = (EditText) this.f441b;
                Activity activity = (Activity) this.f442c;
                kotlin.jvm.internal.f.f(activity, "$activity");
                editText.setFocusable(true);
                editText.setFocusableInTouchMode(true);
                editText.requestFocus();
                Object systemService = activity.getSystemService("input_method");
                if (systemService instanceof InputMethodManager) {
                    ((InputMethodManager) systemService).showSoftInput(editText, 0);
                    return;
                }
                return;
            case 5:
                com.google.android.exoplayer2.audio.a.C0055a c0055a = (com.google.android.exoplayer2.audio.a.C0055a) this.f441b;
                w8.e eVar = (w8.e) this.f442c;
                c0055a.getClass();
                int i13 = z.f13456a;
                c0055a.f5809b.a(eVar);
                return;
            case 6:
                com.google.android.exoplayer2.drm.c.a aVar3 = (com.google.android.exoplayer2.drm.c.a) this.f441b;
                ((com.google.android.exoplayer2.drm.c) this.f442c).x(aVar3.f6062a, aVar3.f6063b);
                return;
            case 7:
                la.o.a aVar4 = (la.o.a) this.f441b;
                String str2 = (String) this.f442c;
                aVar4.getClass();
                int i14 = z.f13456a;
                aVar4.f13899b.b(str2);
                return;
            case 8:
                SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) this.f441b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.f442c;
                SurfaceTexture surfaceTexture2 = sphericalGLSurfaceView.f6870g;
                Surface surface = sphericalGLSurfaceView.f6871h;
                Surface surface2 = new Surface(surfaceTexture);
                sphericalGLSurfaceView.f6870g = surfaceTexture;
                sphericalGLSurfaceView.f6871h = surface2;
                Iterator<SphericalGLSurfaceView.b> it = sphericalGLSurfaceView.f6865a.iterator();
                while (it.hasNext()) {
                    it.next().w(surface2);
                }
                if (surfaceTexture2 != null) {
                    surfaceTexture2.release();
                }
                if (surface != null) {
                    surface.release();
                    return;
                }
                return;
            case 9:
                qd.p pVar = (qd.p) this.f441b;
                me.b bVar = (me.b) this.f442c;
                synchronized (pVar) {
                    if (pVar.f15632b == null) {
                        set = pVar.f15631a;
                        obj = bVar;
                    } else {
                        set = pVar.f15632b;
                        obj = bVar.get();
                    }
                    set.add(obj);
                }
                return;
            case 10:
                Runnable runnable = (Runnable) this.f441b;
                rd.h.b bVar2 = (rd.h.b) this.f442c;
                try {
                    runnable.run();
                    rd.h hVar = rd.h.this;
                    hVar.getClass();
                    if (AbstractResolvableFuture.f2956f.b(hVar, null, AbstractResolvableFuture.f2957g)) {
                        AbstractResolvableFuture.d(hVar);
                        return;
                    }
                    return;
                } catch (Exception e4) {
                    ((rd.h.a) bVar2).a(e4);
                    return;
                }
            case 11:
                ce.c cVar = (ce.c) this.f441b;
                CountDownLatch countDownLatch = (CountDownLatch) this.f442c;
                cVar.getClass();
                try {
                    g8.d<b0> dVar = cVar.f5118h;
                    Priority priority = Priority.HIGHEST;
                    if (dVar instanceof t) {
                        v.a().d.a(((t) dVar).f12974a.e(priority), 1);
                    } else {
                        String strC = n8.a.c("ForcedSender");
                        if (Log.isLoggable(strC, 5)) {
                            Log.w(strC, String.format("Expected instance of `TransportImpl`, got `%s`.", dVar));
                        }
                    }
                    break;
                } catch (SQLException unused) {
                }
                countDownLatch.countDown();
                return;
            case 12:
                a();
                return;
            case 13:
                ((e9) this.f441b).f((String) this.f442c);
                return;
            case 14:
                ((y4) this.f441b).a((Context) this.f442c);
                return;
            default:
                LinkInfo linkInfo = (LinkInfo) this.f441b;
                lib.zj.pdfeditor.f fVar = (lib.zj.pdfeditor.f) this.f442c;
                int i15 = PDFReaderView.f14049z0;
                linkInfo.setLinkHighlighting(false);
                fVar.n();
                return;
        }
    }
}
