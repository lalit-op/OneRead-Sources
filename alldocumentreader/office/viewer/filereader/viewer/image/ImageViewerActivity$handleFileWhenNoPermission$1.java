package alldocumentreader.office.viewer.filereader.viewer.image;

import a.m;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileDataUtil;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import android.net.Uri;
import eh.d;
import fd.b;
import gh.c;
import java.io.File;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.internal.i;
import kotlinx.coroutines.t;
import lh.p;
import rb.a;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.viewer.image.ImageViewerActivity$handleFileWhenNoPermission$1", f = "ImageViewerActivity.kt", l = {}, m = "invokeSuspend")
final class ImageViewerActivity$handleFileWhenNoPermission$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ImageViewerActivity this$0;

    /* JADX INFO: renamed from: alldocumentreader.office.viewer.filereader.viewer.image.ImageViewerActivity$handleFileWhenNoPermission$1$1, reason: invalid class name */
    @c(c = "alldocumentreader.office.viewer.filereader.viewer.image.ImageViewerActivity$handleFileWhenNoPermission$1$1", f = "ImageViewerActivity.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
        final /* synthetic */ Ref$ObjectRef<e0.d> $fileModel;
        final /* synthetic */ File $saveFile;
        int label;
        final /* synthetic */ ImageViewerActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ImageViewerActivity imageViewerActivity, File file, Ref$ObjectRef<e0.d> ref$ObjectRef, kotlin.coroutines.c<? super AnonymousClass1> cVar) {
            super(2, cVar);
            this.this$0 = imageViewerActivity;
            this.$saveFile = file;
            this.$fileModel = ref$ObjectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
            return new AnonymousClass1(this.this$0, this.$saveFile, this.$fileModel, cVar);
        }

        @Override // lh.p
        public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
            return ((AnonymousClass1) create(tVar, cVar)).invokeSuspend(d.f10775a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            if (this.label != 0) {
                throw new IllegalStateException(b.t("EWECbEV0NSB3ch1zJm0NJxNiV2Ysciggc2kBditrUidSdwd0DSA5byJvDXQ6bmU=", "ToD7SaIe"));
            }
            a.n0(obj);
            ImageViewerActivity imageViewerActivity = this.this$0;
            Uri uriFromFile = Uri.fromFile(this.$saveFile);
            f.b(uriFromFile, b.t("J3IHLgNyNW0WaRRle3QAaUAp", "aiCyLmXp"));
            imageViewerActivity.B = uriFromFile;
            ImageViewerActivity imageViewerActivity2 = this.this$0;
            String path = this.$saveFile.getPath();
            f.e(path, b.t("AWEYZSNpNmV+cBl0aA==", "YOWmmKBa"));
            imageViewerActivity2.getClass();
            b.t("eHMPdEU/Pg==", "YsDjhD9V");
            imageViewerActivity2.F = path;
            if (this.$fileModel.element != null) {
                this.this$0.I = true;
            }
            return d.f10775a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageViewerActivity$handleFileWhenNoPermission$1(ImageViewerActivity imageViewerActivity, kotlin.coroutines.c<? super ImageViewerActivity$handleFileWhenNoPermission$1> cVar) {
        super(2, cVar);
        this.this$0 = imageViewerActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        ImageViewerActivity$handleFileWhenNoPermission$1 imageViewerActivity$handleFileWhenNoPermission$1 = new ImageViewerActivity$handleFileWhenNoPermission$1(this.this$0, cVar);
        imageViewerActivity$handleFileWhenNoPermission$1.L$0 = obj;
        return imageViewerActivity$handleFileWhenNoPermission$1;
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((ImageViewerActivity$handleFileWhenNoPermission$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [T, e0.d] */
    /* JADX WARN: Type inference failed for: r2v7, types: [T, e0.d] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        if (this.label != 0) {
            throw new IllegalStateException(b.t("EWECbEV0NSB3ch1zJm0NJxNiV2YsciggTWk+dllrVSdSdwd0DSA5byJvDXQ6bmU=", "jP60ltvW"));
        }
        a.n0(obj);
        t tVar = (t) this.L$0;
        try {
            ImageViewerActivity imageViewerActivity = this.this$0;
            String strA = com.drojian.pdfscanner.baselib.utils.a.a(imageViewerActivity, imageViewerActivity.B);
            ImageViewerActivity imageViewerActivity2 = this.this$0;
            File fileW = m.w(imageViewerActivity2, strA, imageViewerActivity2.B);
            if (fileW == null) {
                return d.f10775a;
            }
            if (fileW.exists() && fileW.length() > 0) {
                Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                ?? X = LoadFileRepo.f404m.a(this.this$0).x(fileW);
                ref$ObjectRef.element = X;
                if (X == 0) {
                    ref$ObjectRef.element = LoadFileDataUtil.b(this.this$0, fileW.getPath());
                }
                kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
                b.L(tVar, i.f13595a, new AnonymousClass1(this.this$0, fileW, ref$ObjectRef, null), 2);
            }
            return d.f10775a;
        } catch (Throwable th2) {
            b.P(b.t("AnYMaAF3IHA=", "dXkmgN9i"), th2);
        }
    }
}
