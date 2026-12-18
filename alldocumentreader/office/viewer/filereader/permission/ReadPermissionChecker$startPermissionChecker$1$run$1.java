package alldocumentreader.office.viewer.filereader.permission;

import alldocumentreader.office.viewer.filereader.MainActivity;
import android.app.Activity;
import android.os.Build;
import android.os.Environment;
import eh.d;
import java.util.Timer;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.permission.ReadPermissionChecker$startPermissionChecker$1$run$1", f = "ReadPermissionChecker.kt", l = {}, m = "invokeSuspend")
public final class ReadPermissionChecker$startPermissionChecker$1$run$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ Activity $activity;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadPermissionChecker$startPermissionChecker$1$run$1(Activity activity, kotlin.coroutines.c<? super ReadPermissionChecker$startPermissionChecker$1$run$1> cVar) {
        super(2, cVar);
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new ReadPermissionChecker$startPermissionChecker$1$run$1(this.$activity, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((ReadPermissionChecker$startPermissionChecker$1$run$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zB;
        if (this.label != 0) {
            throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggEmkNdgtrDSdSdwd0DSA5byJvDXQ6bmU=", "5cdhQIqJ"));
        }
        rb.a.n0(obj);
        Activity activity = this.$activity;
        f.f(activity, fd.b.t("EW8AdAB4dA==", "H0SMxpEI"));
        if (Build.VERSION.SDK_INT >= 30) {
            zB = Environment.isExternalStorageManager();
        } else {
            String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
            zB = com.drojian.pdfscanner.baselib.utils.c.b(activity);
        }
        if (zB) {
            MainActivity.a aVar = MainActivity.L;
            Activity activity2 = this.$activity;
            aVar.getClass();
            MainActivity.a.a(activity2);
            Timer timer = fd.b.f11328a;
            if (timer != null) {
                timer.cancel();
                fd.b.f11328a = null;
            }
            ReadPermissionChecker$startPermissionChecker$1 readPermissionChecker$startPermissionChecker$1 = fd.b.f11329b;
            if (readPermissionChecker$startPermissionChecker$1 != null) {
                readPermissionChecker$startPermissionChecker$1.cancel();
                fd.b.f11329b = null;
            }
        }
        return d.f10775a;
    }
}
