package alldocumentreader.office.viewer.filereader.pages;

import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.FileListActivity$autoCheckPermission$1", f = "FileListActivity.kt", l = {662, 668}, m = "invokeSuspend")
final class FileListActivity$autoCheckPermission$1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ FileListActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileListActivity$autoCheckPermission$1(FileListActivity fileListActivity, kotlin.coroutines.c<? super FileListActivity$autoCheckPermission$1> cVar) {
        super(2, cVar);
        this.this$0 = fileListActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new FileListActivity$autoCheckPermission$1(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((FileListActivity$autoCheckPermission$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:18:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:26:0x0081 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007f -> B:27:0x0082). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:20:0x0061
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 500(0x1f4, double:2.47E-321)
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2d
            if (r1 == r5) goto L29
            if (r1 != r4) goto L1b
            int r1 = r10.I$1
            int r6 = r10.I$0
            java.lang.Object r7 = r10.L$0
            alldocumentreader.office.viewer.filereader.pages.FileListActivity r7 = (alldocumentreader.office.viewer.filereader.pages.FileListActivity) r7
            rb.a.n0(r11)
            r11 = r10
            goto L82
        L1b:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "EWECbEV0NSB3ch1zJm0NJxNiV2YsciggF2k7dl5rEidSdwd0DSA5byJvDXQ6bmU="
            java.lang.String r1 = "0U1wMmeP"
            java.lang.String r0 = fd.b.t(r0, r1)
            r11.<init>(r0)
            throw r11
        L29:
            rb.a.n0(r11)
            goto L39
        L2d:
            rb.a.n0(r11)
            r10.label = r5
            java.lang.Object r11 = rb.a.v(r2, r10)
            if (r11 != r0) goto L39
            return r0
        L39:
            alldocumentreader.office.viewer.filereader.pages.FileListActivity r11 = r10.this$0
            r1 = 0
            r6 = 2147483647(0x7fffffff, float:NaN)
            r7 = r11
            r11 = r10
        L41:
            if (r1 >= r6) goto L84
            java.lang.String r8 = "EW8AdAB4dA=="
            java.lang.String r9 = "H0SMxpEI"
            java.lang.String r8 = fd.b.t(r8, r9)
            kotlin.jvm.internal.f.f(r7, r8)
            int r8 = android.os.Build.VERSION.SDK_INT
            r9 = 30
            if (r8 < r9) goto L59
            boolean r8 = alldocumentreader.office.viewer.filereader.utils.b.g()
            goto L5f
        L59:
            java.lang.String[] r8 = com.drojian.pdfscanner.baselib.utils.c.f5678a
            boolean r8 = com.drojian.pdfscanner.baselib.utils.c.b(r7)
        L5f:
            if (r8 == 0) goto L73
            kotlinx.coroutines.z0 r8 = r7.N
            if (r8 == 0) goto L69
            r9 = 0
            r8.N(r9)
        L69:
            alldocumentreader.office.viewer.filereader.pages.FileListActivity$a r8 = alldocumentreader.office.viewer.filereader.pages.FileListActivity.O
            int r9 = r7.f560z
            r8.getClass()
            alldocumentreader.office.viewer.filereader.pages.FileListActivity.a.a(r7, r9, r5)
        L73:
            r11.L$0 = r7
            r11.I$0 = r6
            r11.I$1 = r1
            r11.label = r4
            java.lang.Object r8 = rb.a.v(r2, r11)
            if (r8 != r0) goto L82
            return r0
        L82:
            int r1 = r1 + r5
            goto L41
        L84:
            eh.d r11 = eh.d.f10775a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: alldocumentreader.office.viewer.filereader.pages.FileListActivity$autoCheckPermission$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
