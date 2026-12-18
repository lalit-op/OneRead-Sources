package alldocumentreader.office.viewer.filereader.splash;

import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import alldocumentreader.office.viewer.filereader.process.ProcessFileUtil;
import android.content.Intent;
import android.net.Uri;
import eh.d;
import fd.b;
import gh.c;
import java.io.File;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.internal.i;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.splash.SplashActivity$handleShareTxt$2", f = "SplashActivity.kt", l = {295, 303}, m = "invokeSuspend")
final class SplashActivity$handleShareTxt$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super Uri>, Object> {
    final /* synthetic */ Intent $intent;
    Object L$0;
    int label;
    final /* synthetic */ SplashActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplashActivity$handleShareTxt$2(SplashActivity splashActivity, Intent intent, kotlin.coroutines.c<? super SplashActivity$handleShareTxt$2> cVar) {
        super(2, cVar);
        this.this$0 = splashActivity;
        this.$intent = intent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new SplashActivity$handleShareTxt$2(this.this$0, this.$intent, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super Uri> cVar) {
        return ((SplashActivity$handleShareTxt$2) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strT;
        SplashActivity context;
        File filesDir;
        String stringExtra;
        File file;
        String stringExtra2;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        try {
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        strT = (String) this.L$0;
                        rb.a.n0(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException(b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgUmkFdjprVCdEdyR0DCAub0JvOHQ9bmU=", "KEpfukU1"));
                        }
                        file = (File) this.L$0;
                        rb.a.n0(obj);
                    }
                    LoadFileRepo.a aVar = LoadFileRepo.f404m;
                    aVar.a(this.this$0).x(file);
                    aVar.a(this.this$0).w(file);
                    Uri uriFromFile = Uri.fromFile(file);
                    f.b(uriFromFile, b.t("J3IHLgNyNW0WaRRle3QAaUAp", "lb56AxKB"));
                    return uriFromFile;
                }
                rb.a.n0(obj);
                ProcessFileUtil.f(this.this$0);
                strT = b.t("AWgPcgAuLnh0", "wSj7eRT8");
                SplashActivity splashActivity = this.this$0;
                this.L$0 = strT;
                this.label = 1;
                int i11 = SplashActivity.D;
                splashActivity.getClass();
                kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                Object objW = b.W(i.f13595a, new SplashActivity$mainSetContentName$2(splashActivity, strT, null), this);
                if (objW != obj2) {
                    objW = d.f10775a;
                }
                if (objW == obj2) {
                    return obj2;
                }
                filesDir = context.getExternalFilesDir(null);
                if (filesDir == null) {
                    filesDir = context.getFilesDir();
                    f.e(filesDir, "context.filesDir");
                } else {
                    if (!filesDir.exists()) {
                        filesDir.mkdirs();
                    }
                    if (!filesDir.exists()) {
                        filesDir = context.getFilesDir();
                        f.e(filesDir, "context.filesDir");
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            StringBuilder sb2 = new StringBuilder();
            context = this.this$0;
            f.f(context, "context");
            sb2.append(filesDir);
            sb2.append(b.t("S2QiYxcv", "fwk8zRzo"));
            sb2.append(System.currentTimeMillis());
            sb2.append('/');
            File file2 = new File(sb2.toString());
            File file3 = new File(file2, strT);
            if (file3.exists()) {
                file3.delete();
            }
            if (!file2.exists()) {
                file2.mkdirs();
            }
            Intent intent = this.$intent;
            String str = "";
            if (intent == null || (stringExtra = intent.getStringExtra(b.t("BW4VcjZpKC5Zbj5lPXQfZSJ0BWFeVH9UCkU=", "DFdqYLEo"))) == null) {
                stringExtra = "";
            }
            Intent intent2 = this.$intent;
            if (intent2 != null && (stringExtra2 = intent2.getStringExtra(b.t("E24KcgppPi45bgxlPXRGZUt0QGFtVAhYVA==", "nct6SQQB"))) != null) {
                str = stringExtra2;
            }
            String str2 = stringExtra + "\n\n" + str;
            this.L$0 = file3;
            this.label = 2;
            if (com.drojian.pdfscanner.baselib.utils.a.e(file3, str2, this) == obj2) {
                return obj2;
            }
            file = file3;
            LoadFileRepo.a aVar2 = LoadFileRepo.f404m;
            aVar2.a(this.this$0).x(file);
            aVar2.a(this.this$0).w(file);
            Uri uriFromFile2 = Uri.fromFile(file);
            f.b(uriFromFile2, b.t("J3IHLgNyNW0WaRRle3QAaUAp", "lb56AxKB"));
            return uriFromFile2;
        } catch (Throwable th3) {
            th3.printStackTrace();
            return null;
        }
    }
}
