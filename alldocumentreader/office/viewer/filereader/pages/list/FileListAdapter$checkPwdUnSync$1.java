package alldocumentreader.office.viewer.filereader.pages.list;

import android.content.Context;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.list.FileListAdapter$checkPwdUnSync$1", f = "FileListAdapter.kt", l = {236}, m = "invokeSuspend")
final class FileListAdapter$checkPwdUnSync$1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    final /* synthetic */ e0.d $data;
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ i this$0;

    /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.pages.list.FileListAdapter$checkPwdUnSync$1$1, reason: invalid class name */
    @gh.c(c = "alldocumentreader.office.viewer.filereader.pages.list.FileListAdapter$checkPwdUnSync$1$1", f = "FileListAdapter.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
        final /* synthetic */ e0.d $data;
        int label;
        final /* synthetic */ i this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(i iVar, e0.d dVar, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.this$0 = iVar;
            this.$data = dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return new AnonymousClass1(this.this$0, this.$data, cVar);
        }

        @Override // lh.p
        public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
            return ((AnonymousClass1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw new IllegalStateException(fd.b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggcGkndiBrMSdSdwd0DSA5byJvDXQ6bmU=", "WIOTfG0t"));
            }
            rb.a.n0(obj);
            alldocumentreader.office.viewer.filereader.process.b bVar = alldocumentreader.office.viewer.filereader.process.b.f926a;
            Context context = this.this$0.f833k;
            e0.d dVar = this.$data;
            bVar.getClass();
            alldocumentreader.office.viewer.filereader.process.b.a(context, dVar);
            return eh.d.f10775a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileListAdapter$checkPwdUnSync$1(i iVar, int i10, e0.d dVar, kotlin.coroutines.c<? super FileListAdapter$checkPwdUnSync$1> cVar) {
        super(2, cVar);
        this.this$0 = iVar;
        this.$position = i10;
        this.$data = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new FileListAdapter$checkPwdUnSync$1(this.this$0, this.$position, this.$data, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((FileListAdapter$checkPwdUnSync$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            rb.a.n0(obj);
            kotlinx.coroutines.scheduling.a aVar = a0.f13540b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$data, null);
            this.label = 1;
            if (fd.b.W(aVar, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException(fd.b.t("K2EJbBZ0HCAXci9zJm1UJ3piEmYfclMgYWkFdilrHSdodwx0XiAQb0JvP3Q6bmU=", "GfHe6sB7"));
            }
            rb.a.n0(obj);
        }
        i iVar = this.this$0;
        int i11 = this.$position;
        iVar.getClass();
        try {
            iVar.notifyItemChanged(i11, "payload");
        } catch (Exception e4) {
            fd.b.P(fd.b.t("FGwAdxVj", "5dCqGpCr"), e4);
        }
        return eh.d.f10775a;
    }
}
