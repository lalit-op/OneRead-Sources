package com.drojian.pdfscanner.baselib.utils;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "com.drojian.pdfscanner.baselib.utils.FileUtil$writeStringToFile$2", f = "FileUtil.kt", l = {}, m = "invokeSuspend")
final class FileUtil$writeStringToFile$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    final /* synthetic */ String $content;
    final /* synthetic */ File $file;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileUtil$writeStringToFile$2(File file, String str, kotlin.coroutines.c<? super FileUtil$writeStringToFile$2> cVar) {
        super(2, cVar);
        this.$file = file;
        this.$content = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new FileUtil$writeStringToFile$2(this.$file, this.$content, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((FileUtil$writeStringToFile$2) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0072 A[PHI: r5
  0x0072: PHI (r5v5 java.io.FileOutputStream) = (r5v4 java.io.FileOutputStream), (r5v6 java.io.FileOutputStream) binds: [B:38:0x007a, B:33:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        File parentFile;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        rb.a.n0(obj);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File parentFile2 = this.$file.getParentFile();
                boolean z10 = false;
                if (parentFile2 != null && !parentFile2.exists()) {
                    z10 = true;
                }
                if (z10 && (parentFile = this.$file.getParentFile()) != null) {
                    parentFile.mkdirs();
                }
                this.$file.delete();
                this.$file.createNewFile();
                FileOutputStream fileOutputStream2 = new FileOutputStream(this.$file, true);
                try {
                    String str = this.$content;
                    Charset charset = kotlin.text.a.f13524a;
                    if (str == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                    byte[] bytes = str.getBytes(charset);
                    f.e(bytes, "(this as java.lang.String).getBytes(charset)");
                    fileOutputStream2.write(bytes);
                    fileOutputStream2.flush();
                    fileOutputStream2.close();
                    return eh.d.f10775a;
                } catch (Error e4) {
                    e = e4;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (Exception e10) {
                    e = e10;
                    fileOutputStream = fileOutputStream2;
                    e.printStackTrace();
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    throw th;
                }
            } catch (Error e11) {
                e = e11;
            } catch (Exception e12) {
                e = e12;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
