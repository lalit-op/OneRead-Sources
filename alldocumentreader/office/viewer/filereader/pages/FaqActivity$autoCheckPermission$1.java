package alldocumentreader.office.viewer.filereader.pages;

import androidx.appcompat.widget.wps.fc.hssf.record.UnknownRecord;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.FaqActivity$autoCheckPermission$1", f = "FaqActivity.kt", l = {345, UnknownRecord.LABELRANGES_015F}, m = "invokeSuspend")
final class FaqActivity$autoCheckPermission$1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    int label;
    final /* synthetic */ FaqActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaqActivity$autoCheckPermission$1(FaqActivity faqActivity, kotlin.coroutines.c<? super FaqActivity$autoCheckPermission$1> cVar) {
        super(2, cVar);
        this.this$0 = faqActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new FaqActivity$autoCheckPermission$1(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((FaqActivity$autoCheckPermission$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    /* JADX WARN: Code duplicated, block: B:17:0x0054  */
    /* JADX WARN: Code duplicated, block: B:18:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:26:0x0083 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0081 -> B:27:0x0084). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:20:0x0061
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 500(0x1f4, double:2.47E-321)
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L2d
            if (r1 == r5) goto L29
            if (r1 != r4) goto L1b
            int r1 = r11.I$1
            int r6 = r11.I$0
            java.lang.Object r7 = r11.L$0
            alldocumentreader.office.viewer.filereader.pages.FaqActivity r7 = (alldocumentreader.office.viewer.filereader.pages.FaqActivity) r7
            rb.a.n0(r12)
            r12 = r11
            goto L84
        L1b:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgf2k6dgdrIydEdyR0DCAub0JvOHQ9bmU="
            java.lang.String r1 = "OgM1XThF"
            java.lang.String r0 = fd.b.t(r0, r1)
            r12.<init>(r0)
            throw r12
        L29:
            rb.a.n0(r12)
            goto L39
        L2d:
            rb.a.n0(r12)
            r11.label = r5
            java.lang.Object r12 = rb.a.v(r2, r11)
            if (r12 != r0) goto L39
            return r0
        L39:
            alldocumentreader.office.viewer.filereader.pages.FaqActivity r12 = r11.this$0
            r1 = 0
            r6 = 2147483647(0x7fffffff, float:NaN)
            r7 = r12
            r12 = r11
        L41:
            if (r1 >= r6) goto L86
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
            if (r8 == 0) goto L75
            kotlinx.coroutines.z0 r8 = r7.f535p
            if (r8 == 0) goto L69
            r9 = 0
            r8.N(r9)
        L69:
            alldocumentreader.office.viewer.filereader.pages.FaqActivity$a r8 = alldocumentreader.office.viewer.filereader.pages.FaqActivity.f520q
            boolean r9 = r7.f531l
            int r10 = r7.f532m
            r8.getClass()
            alldocumentreader.office.viewer.filereader.pages.FaqActivity.a.a(r7, r10, r9)
        L75:
            r12.L$0 = r7
            r12.I$0 = r6
            r12.I$1 = r1
            r12.label = r4
            java.lang.Object r8 = rb.a.v(r2, r12)
            if (r8 != r0) goto L84
            return r0
        L84:
            int r1 = r1 + r5
            goto L41
        L86:
            eh.d r12 = eh.d.f10775a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: alldocumentreader.office.viewer.filereader.pages.FaqActivity$autoCheckPermission$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
