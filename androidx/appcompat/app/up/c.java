package androidx.appcompat.app.up;

import android.content.Context;
import java.util.ArrayList;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.internal.i;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.t0;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f1708a = "";

    public static void a(Context context, ArrayList arrayList, String str, long j10) {
        if (arrayList.isEmpty()) {
            return;
        }
        if ((str.length() == 0) || f.a(str, "0")) {
            return;
        }
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        t0 t0Var = i.f13595a;
        UploadFileManager$calculateUpload$1 uploadFileManager$calculateUpload$1 = new UploadFileManager$calculateUpload$1(context, arrayList, str, j10, null);
        CoroutineStart coroutineStart = CoroutineStart.DEFAULT;
        CoroutineContext coroutineContextA = CoroutineContextKt.a(EmptyCoroutineContext.INSTANCE, t0Var, true);
        kotlinx.coroutines.scheduling.b bVar2 = a0.f13539a;
        if (coroutineContextA != bVar2 && coroutineContextA.get(kotlin.coroutines.d.a.f13502a) == null) {
            coroutineContextA = coroutineContextA.plus(bVar2);
        }
        CoroutineContext.a s0Var = coroutineStart.isLazy() ? new s0(coroutineContextA, uploadFileManager$calculateUpload$1) : new z0(coroutineContextA, true);
        coroutineStart.invoke(uploadFileManager$calculateUpload$1, s0Var, s0Var);
    }
}
