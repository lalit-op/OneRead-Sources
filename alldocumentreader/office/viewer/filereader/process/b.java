package alldocumentreader.office.viewer.filereader.process;

import android.content.Context;
import android.text.TextUtils;
import e0.d;
import kotlin.jvm.internal.f;
import lib.zj.pdfeditor.ZjPDFCore;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f926a = new b();

    public static void a(Context context, d dVar) {
        f.f(context, fd.b.t("EW8AdAB4dA==", "kDSP60K9"));
        f.f(dVar, fd.b.t("AW45aRB5", "wyJiZ6Yo"));
        ZjPDFCore zjPDFCore = null;
        try {
            String str = dVar.f10476g;
            if (TextUtils.isEmpty(str)) {
                dVar.f10478i = -2;
            } else {
                try {
                    ZjPDFCore zjPDFCore2 = new ZjPDFCore(context, str);
                    try {
                        zjPDFCore2.countPages();
                        dVar.f10478i = zjPDFCore2.needsPassword() ? 1 : -1;
                        zjPDFCore = zjPDFCore2;
                    } catch (Throwable th2) {
                        th = th2;
                        zjPDFCore = zjPDFCore2;
                        try {
                            th.printStackTrace();
                            dVar.f10478i = -2;
                            if (zjPDFCore == null) {
                                return;
                            }
                        } finally {
                            if (zjPDFCore != null) {
                                zjPDFCore.onDestroy();
                            }
                        }
                    }
                } catch (Throwable unused) {
                    dVar.f10478i = -2;
                }
            }
            if (zjPDFCore == null) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
