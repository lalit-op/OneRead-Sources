package alldocumentreader.office.viewer.filereader.viewer.wps;

import a.m;
import android.text.TextUtils;
import androidx.appcompat.widget.wps.fc.doc.TXTKit;
import com.drojian.pdfscanner.loglib.LogFileHelper;
import java.io.File;
import java.util.Locale;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity$realOpenFile$1", f = "WPSViewerActivity.kt", l = {712}, m = "invokeSuspend")
public final class WPSViewerActivity$realOpenFile$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    final /* synthetic */ String $filePath;
    int label;
    final /* synthetic */ WPSViewerActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WPSViewerActivity$realOpenFile$1(String str, WPSViewerActivity wPSViewerActivity, kotlin.coroutines.c<? super WPSViewerActivity$realOpenFile$1> cVar) {
        super(2, cVar);
        this.$filePath = str;
        this.this$0 = wPSViewerActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new WPSViewerActivity$realOpenFile$1(this.$filePath, this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((WPSViewerActivity$realOpenFile$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00ca  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        byte b10;
        Object objA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            rb.a.n0(obj);
            String name = new File(this.$filePath).getName();
            kotlin.jvm.internal.f.e(name, fd.b.t("A3IgRgVsEi5eYSdl", "3JpClw7W"));
            Locale locale = Locale.ROOT;
            kotlin.jvm.internal.f.e(locale, fd.b.t("IE8hVA==", "qV91hjaQ"));
            String lowerCase = name.toLowerCase(locale);
            kotlin.jvm.internal.f.e(lowerCase, fd.b.t("JWghc1JhMCBaYTxhfWxQbj0uJHQCaVhnby4fbwpvD2UjQylzFygvb1NhJmUp", "x4QHrCOx"));
            if (kotlin.jvm.internal.f.a(m.G(lowerCase), fd.b.t("RXI8Zg==", "blkHik9N"))) {
                WPSViewerActivity wPSViewerActivity = this.this$0;
                String str = this.$filePath;
                this.label = 1;
                objA = alldocumentreader.office.viewer.filereader.viewer.rtf.a.a(str, wPSViewerActivity, this);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                g gVar = this.this$0.f1457o0;
                if (gVar != null) {
                    String str2 = this.$filePath;
                    androidx.appcompat.widget.wps.system.p pVar = gVar.f19625a;
                    pVar.f2847e = str2;
                    String lowerCase2 = str2.toLowerCase();
                    x1.a.f18675k = 30000;
                    String str3 = ".pot";
                    androidx.appcompat.widget.wps.system.p pVar2 = pVar;
                    String str4 = ".pdf";
                    String str5 = ".potm";
                    String str6 = ".potx";
                    String str7 = ".pptm";
                    if (lowerCase2.endsWith(".doc") || lowerCase2.endsWith(".docx") || lowerCase2.endsWith(".txt") || lowerCase2.endsWith(".dot") || lowerCase2.endsWith(".dotx") || lowerCase2.endsWith(".dotm")) {
                        b10 = 0;
                        pVar2.d = b10;
                    } else if (lowerCase2.endsWith(".xls") || lowerCase2.endsWith(".xlsx") || lowerCase2.endsWith(".xlt") || lowerCase2.endsWith(".xltx") || lowerCase2.endsWith(".xltm") || lowerCase2.endsWith(".xlsm")) {
                        str4 = str4;
                        str3 = ".pot";
                        pVar2 = pVar2;
                        pVar2.d = (byte) 1;
                        x1.a.f18675k = 50000;
                    } else {
                        if (lowerCase2.endsWith(".ppt") || lowerCase2.endsWith(".pptx") || lowerCase2.endsWith(".pot")) {
                            str4 = str4;
                            b10 = 2;
                        } else {
                            if (lowerCase2.endsWith(str7)) {
                                str7 = str7;
                            } else {
                                str7 = str7;
                                if (lowerCase2.endsWith(str6)) {
                                    str6 = str6;
                                } else {
                                    str6 = str6;
                                    if (lowerCase2.endsWith(str5)) {
                                        str5 = str5;
                                    } else {
                                        str5 = str5;
                                        if (lowerCase2.endsWith(str4)) {
                                            str4 = str4;
                                            b10 = 3;
                                        } else {
                                            str4 = str4;
                                            b10 = 0;
                                        }
                                    }
                                }
                            }
                            str4 = str4;
                            b10 = 2;
                        }
                        pVar2.d = b10;
                    }
                    String lowerCase3 = lowerCase2.toLowerCase();
                    androidx.appcompat.widget.wps.system.p pVar3 = pVar2;
                    boolean z10 = lowerCase3.indexOf(".") > 0 && (lowerCase3.endsWith(".doc") || lowerCase3.endsWith(".docx") || lowerCase3.endsWith(".xls") || lowerCase3.endsWith(".xlsx") || lowerCase3.endsWith(".ppt") || lowerCase3.endsWith(".pptx") || lowerCase3.endsWith(".txt") || lowerCase3.endsWith(".dot") || lowerCase3.endsWith(".dotx") || lowerCase3.endsWith(".dotm") || lowerCase3.endsWith(".xlt") || lowerCase3.endsWith(".xltx") || lowerCase3.endsWith(".xltm") || lowerCase3.endsWith(".xlsm") || lowerCase3.endsWith(str3) || lowerCase3.endsWith(str7) || lowerCase3.endsWith(str6) || lowerCase3.endsWith(str5) || lowerCase3.endsWith(str4));
                    if (lowerCase2.endsWith(".txt") || !z10) {
                        TXTKit.instance().readText(pVar3, pVar3.f2853k, str2);
                    } else {
                        new androidx.appcompat.widget.wps.system.f(pVar3, pVar3.f2853k, str2, null).start();
                    }
                }
            }
            return eh.d.f10775a;
        }
        if (i10 != 1) {
            throw new IllegalStateException(fd.b.t("EGFdbHJ0NiAXci9zJm1UJ3piEmYfclMgYWkFdilrHSdTd1h0OiA6b0JvP3Q6bmU=", "Q7s1RYz7"));
        }
        rb.a.n0(obj);
        objA = obj;
        String str8 = (String) objA;
        if (TextUtils.isEmpty(str8)) {
            this.this$0.V();
            this.this$0.h0(2);
            LogFileHelper.e(this.this$0, fd.b.t("Hm8PZEVlKHI/clg9c3IcZhNwU3IwZQhyQ29y", "13zcpS3s"));
        } else {
            kotlin.jvm.internal.f.c(str8);
            if (!new File(str8).exists() || new File(str8).length() <= 0) {
                this.this$0.V();
                this.this$0.h0(2);
                LogFileHelper.e(this.this$0, fd.b.t("Hm8PZEVlKHI/clg9c3IcZhNwU3IwZQhyQ29y", "13zcpS3s"));
            } else {
                g gVar2 = this.this$0.f1457o0;
                if (gVar2 != null) {
                    String strT = fd.b.t("MVQLLTg=", "M2eYBtnv");
                    androidx.appcompat.widget.wps.system.p pVar4 = gVar2.f19625a;
                    pVar4.f2847e = str8;
                    String lowerCase4 = str8.toLowerCase();
                    x1.a.f18675k = 30000;
                    pVar4.d = (byte) 0;
                    if (lowerCase4.endsWith(".txt")) {
                        new androidx.appcompat.widget.wps.system.f(pVar4, pVar4.f2853k, str8, strT).start();
                    }
                }
            }
        }
        return eh.d.f10775a;
    }
}
