package alldocumentreader.office.viewer.filereader.splash;

import a.m;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import android.content.Intent;
import android.net.Uri;
import eh.d;
import gh.c;
import java.io.File;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.internal.i;
import kotlinx.coroutines.scheduling.b;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.splash.SplashActivity$handleThirdPart$2", f = "SplashActivity.kt", l = {275}, m = "invokeSuspend")
final class SplashActivity$handleThirdPart$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super Uri>, Object> {
    final /* synthetic */ Intent $intent;
    final /* synthetic */ Uri $srcUri;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ SplashActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashActivity$handleThirdPart$2(SplashActivity splashActivity, Uri uri, Intent intent, kotlin.coroutines.c<? super SplashActivity$handleThirdPart$2> cVar) {
        super(2, cVar);
        this.this$0 = splashActivity;
        this.$srcUri = uri;
        this.$intent = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SplashActivity$handleThirdPart$2(this.this$0, this.$srcUri, this.$intent, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super Uri> cVar) {
        return ((SplashActivity$handleThirdPart$2) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i10;
        String str;
        String type;
        File fileW;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = this.label;
        try {
            if (i11 == 0) {
                rb.a.n0(obj);
                ProcessFileUtil.f(this.this$0);
                String strA = com.drojian.pdfscanner.baselib.utils.a.a(this.this$0, this.$srcUri);
                int i12 = 0;
                if (strA != null && !ProcessFileUtil.h(strA)) {
                    Intent intent = this.$intent;
                    if (intent == null || (type = intent.getType()) == null) {
                        type = "";
                    }
                    String strE = rb.a.E(type);
                    if (strA.length() > 0) {
                        if (strE.length() > 0) {
                            strA = strA.concat(strE);
                            i12 = 1;
                        }
                    }
                } else if (com.drojian.pdfscanner.baselib.utils.a.d(this.$srcUri)) {
                    i12 = 1;
                }
                SplashActivity splashActivity = this.this$0;
                this.L$0 = strA;
                this.I$0 = i12;
                this.label = 1;
                splashActivity.getClass();
                b bVar = a0.f13539a;
                Object objW = fd.b.W(i.f13595a, new SplashActivity$mainSetContentName$2(splashActivity, strA, null), this);
                if (objW != obj2) {
                    objW = d.f10775a;
                }
                if (objW == obj2) {
                    return obj2;
                }
                i10 = i12;
                str = strA;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYga2kldjtrASdEdyR0DCAub0JvOHQ9bmU=", "ykn4LKTd"));
                }
                i10 = this.I$0;
                str = (String) this.L$0;
                rb.a.n0(obj);
            }
            if (i10 == 0 || (fileW = m.w(this.this$0, str, this.$srcUri)) == null) {
                return null;
            }
            LoadFileRepo.a aVar = LoadFileRepo.f404m;
            aVar.a(this.this$0).x(fileW);
            aVar.a(this.this$0).w(fileW);
            Uri uriFromFile = Uri.fromFile(fileW);
            f.b(uriFromFile, fd.b.t("MXIkLgJyIm12aSFlfHQiaRUp", "egfdgTcj"));
            return uriFromFile;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }
}
