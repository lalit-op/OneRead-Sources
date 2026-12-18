package alldocumentreader.office.viewer.filereader.viewer.wps;

import a.m;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import alldocumentreader.office.viewer.filereader.viewer.exception.OpenDocumentException;
import android.net.Uri;
import androidx.appcompat.app.b.DBDataRepo;
import java.io.File;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.internal.i;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity$openFile$1", f = "WPSViewerActivity.kt", l = {}, m = "invokeSuspend")
final class WPSViewerActivity$openFile$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ WPSViewerActivity this$0;

    /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity$openFile$1$2, reason: invalid class name */
    @gh.c(c = "alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity$openFile$1$2", f = "WPSViewerActivity.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super eh.d>, Object> {
        final /* synthetic */ Ref$ObjectRef<e0.d> $fileModel;
        final /* synthetic */ File $saveFile;
        int label;
        final /* synthetic */ WPSViewerActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(WPSViewerActivity wPSViewerActivity, File file, Ref$ObjectRef<e0.d> ref$ObjectRef, kotlin.coroutines.c<? super AnonymousClass2> cVar) {
            super(2, cVar);
            this.this$0 = wPSViewerActivity;
            this.$saveFile = file;
            this.$fileModel = ref$ObjectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return new AnonymousClass2(this.this$0, this.$saveFile, this.$fileModel, cVar);
        }

        @Override // lh.p
        public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
            return ((AnonymousClass2) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgX2krdilrDCdEdyR0DCAub0JvOHQ9bmU=", "cgJNxEFi"));
            }
            rb.a.n0(obj);
            WPSViewerActivity wPSViewerActivity = this.this$0;
            Uri uriFromFile = Uri.fromFile(this.$saveFile);
            kotlin.jvm.internal.f.b(uriFromFile, fd.b.t("J3IHLgNyNW0WaRRle3QAaUAp", "aDcHH7PH"));
            wPSViewerActivity.B = uriFromFile;
            WPSViewerActivity wPSViewerActivity2 = this.this$0;
            String path = this.$saveFile.getPath();
            kotlin.jvm.internal.f.e(path, fd.b.t("F2E7ZSJpIWUecCx0aA==", "xFmVTIbf"));
            wPSViewerActivity2.getClass();
            fd.b.t("eHMPdEU/Pg==", "YsDjhD9V");
            wPSViewerActivity2.F = path;
            if (this.$fileModel.element != null) {
                this.this$0.I = true;
            }
            return eh.d.f10775a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WPSViewerActivity$openFile$1(WPSViewerActivity wPSViewerActivity, kotlin.coroutines.c<? super WPSViewerActivity$openFile$1> cVar) {
        super(2, cVar);
        this.this$0 = wPSViewerActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        WPSViewerActivity$openFile$1 wPSViewerActivity$openFile$1 = new WPSViewerActivity$openFile$1(this.this$0, cVar);
        wPSViewerActivity$openFile$1.L$0 = obj;
        return wPSViewerActivity$openFile$1;
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((WPSViewerActivity$openFile$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [T, e0.d] */
    /* JADX WARN: Type inference failed for: r3v4, types: [T, e0.d] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i10;
        if (this.label != 0) {
            throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgZmkGdl1rCydEdyR0DCAub0JvOHQ9bmU=", "stevAh2n"));
        }
        rb.a.n0(obj);
        t tVar = (t) this.L$0;
        try {
            WPSViewerActivity wPSViewerActivity = this.this$0;
            String strA = com.drojian.pdfscanner.baselib.utils.a.a(wPSViewerActivity, wPSViewerActivity.B);
            WPSViewerActivity wPSViewerActivity2 = this.this$0;
            File fileW = m.w(wPSViewerActivity2, strA, wPSViewerActivity2.B);
            if (fileW == null) {
                return eh.d.f10775a;
            }
            if (!fileW.exists() || fileW.length() <= 0) {
                WPSViewerActivity.u0(this.this$0, 2, new OpenDocumentException(fd.b.t("Dm8/eRRmVmls", "QXmO47iI")));
            } else {
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ?? X = LoadFileRepo.f404m.a(this.this$0).x(fileW);
                ref$ObjectRef.element = X;
                if (X == 0) {
                    ref$ObjectRef.element = LoadFileDataUtil.b(this.this$0, fileW.getPath());
                }
                T t = ref$ObjectRef.element;
                e0.d dVar = (e0.d) t;
                if (dVar != null && ((i10 = dVar.f10471a) == 1 || i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5 || i10 == 7)) {
                    a0.a.f45b0 = true;
                    a0.a.f47d0 = true;
                    e0.d dVar2 = (e0.d) t;
                    if (dVar2 != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j10 = rb.a.f15849z;
                        if (jCurrentTimeMillis <= j10) {
                            jCurrentTimeMillis = 1 + j10;
                        }
                        rb.a.f15849z = jCurrentTimeMillis;
                        dVar2.f10473c = jCurrentTimeMillis;
                    }
                    e0.d dVar3 = (e0.d) ref$ObjectRef.element;
                    if (dVar3 != null) {
                        DBDataRepo.f1654l.a(this.this$0).b(dVar3);
                    }
                }
                kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                fd.b.L(tVar, i.f13595a, new AnonymousClass2(this.this$0, fileW, ref$ObjectRef, null), 2);
                WPSViewerActivity wPSViewerActivity3 = this.this$0;
                String path = fileW.getPath();
                kotlin.jvm.internal.f.e(path, fd.b.t("PmE+ZQlpLmUecCt0aA==", "UfMHOBUO"));
                int i11 = WPSViewerActivity.O0;
                wPSViewerActivity3.x0(path);
            }
            return eh.d.f10775a;
        } catch (Throwable th2) {
            fd.b.P(fd.b.t("E3A+b2Y=", "QjmBe8Tj"), th2);
            WPSViewerActivity.u0(this.this$0, 2, th2);
        }
    }
}
