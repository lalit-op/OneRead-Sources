package alldocumentreader.office.viewer.filereader.viewer.wps;

import android.content.Context;
import android.net.Uri;
import androidx.appcompat.app.b.DBDataRepo;
import com.drojian.pdfscanner.loglib.LogFileHelper;
import e0.h;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity$whenOpenError$1", f = "WPSViewerActivity.kt", l = {}, m = "invokeSuspend")
final class WPSViewerActivity$whenOpenError$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    final /* synthetic */ int $errorCode;
    final /* synthetic */ Throwable $throwable;
    int label;
    final /* synthetic */ WPSViewerActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WPSViewerActivity$whenOpenError$1(WPSViewerActivity wPSViewerActivity, int i10, Throwable th2, kotlin.coroutines.c<? super WPSViewerActivity$whenOpenError$1> cVar) {
        super(2, cVar);
        this.this$0 = wPSViewerActivity;
        this.$errorCode = i10;
        this.$throwable = th2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new WPSViewerActivity$whenOpenError$1(this.this$0, this.$errorCode, this.$throwable, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((WPSViewerActivity$whenOpenError$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i10;
        Uri uri;
        String path;
        boolean z10;
        if (this.label != 0) {
            throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgbWk7dhxrUSdEdyR0DCAub0JvOHQ9bmU=", "yk2YJUs4"));
        }
        rb.a.n0(obj);
        WPSViewerActivity wPSViewerActivity = this.this$0;
        int i11 = WPSViewerActivity.O0;
        if (wPSViewerActivity.f1207y) {
            wPSViewerActivity.f1207y = false;
            wPSViewerActivity.V();
            return eh.d.f10775a;
        }
        wPSViewerActivity.V();
        int i12 = this.$errorCode;
        if (i12 != 0) {
            switch (i12) {
                case 2:
                case 3:
                case 4:
                case 5:
                    i10 = 2;
                    break;
                case 6:
                case 7:
                    i10 = 3;
                    break;
                default:
                    i10 = 4;
                    break;
            }
        } else {
            i10 = 1;
        }
        this.this$0.h0(i10);
        Throwable th2 = this.$throwable;
        if (th2 != null) {
            fd.b.P(fd.b.t("E3Y=", "iFFpWsQb"), th2);
        }
        LogFileHelper.e(this.this$0, fd.b.t("Hm8PZEVlKHI/clg9IA==", "jv9dACWS") + this.$throwable);
        if (i10 != 3) {
            WPSViewerActivity wPSViewerActivity2 = this.this$0;
            if (wPSViewerActivity2.I && (uri = wPSViewerActivity2.B) != null && (path = uri.getPath()) != null) {
                Context applicationContext = this.this$0.getApplicationContext();
                kotlin.jvm.internal.f.e(applicationContext, fd.b.t("V3AebD5jWXRZbyRDPG5FZSJ0", "Jl6nW8G9"));
                Iterator<h> it = DBDataRepo.f1654l.a(applicationContext).f1664j.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = true;
                    } else if (kotlin.jvm.internal.f.a(path, it.next().f10514b)) {
                        z10 = false;
                    }
                }
                if (z10) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.clear();
                    arrayList.add(path);
                    if (fd.b.d.length() > 0) {
                        if (fd.b.f11330c.length() > 0) {
                            androidx.appcompat.app.up.c.f1708a = path;
                            try {
                                androidx.appcompat.app.up.c.a(applicationContext, arrayList, fd.b.d, Long.parseLong(fd.b.f11330c));
                            } catch (Exception e4) {
                                fd.b.P("upef", e4);
                            }
                        }
                    }
                }
            }
        }
        return eh.d.f10775a;
    }
}
