package com.drojian.pdfscanner.loglib;

import android.content.Context;
import eh.d;
import gh.c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.t;
import lh.p;
import rb.a;

/* JADX INFO: loaded from: classes.dex */
@c(c = "com.drojian.pdfscanner.loglib.LogFileHelper$logToFile$1", f = "LogFileHelper.kt", l = {}, m = "invokeSuspend")
public final class LogFileHelper$logToFile$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ String $content;
    final /* synthetic */ Context $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogFileHelper$logToFile$1(String str, Context context, kotlin.coroutines.c<? super LogFileHelper$logToFile$1> cVar) {
        super(2, cVar);
        this.$content = str;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new LogFileHelper$logToFile$1(this.$content, this.$context, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((LogFileHelper$logToFile$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a.n0(obj);
        String strE = "".length() == 0 ? this.$content : alldocumentreader.office.viewer.filereader.utils.d.e(new StringBuilder(), this.$content, " ()");
        a0.a.v("LogToFileMSG = " + strE);
        FileOutputStream fileOutputStream = null;
        try {
            File fileC = LogFileHelper.c(this.$context);
            if (fileC.exists()) {
                FileOutputStream fileOutputStream2 = new FileOutputStream(fileC, true);
                try {
                    byte[] bytes = (LogFileHelper.a() + ' ' + strE + '\n').getBytes(kotlin.text.a.f13524a);
                    f.e(bytes, "this as java.lang.String).getBytes(charset)");
                    fileOutputStream2.write(bytes);
                    fileOutputStream2.flush();
                    fileOutputStream = fileOutputStream2;
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = fileOutputStream2;
                    try {
                        th.printStackTrace();
                        return d.f10775a;
                    } finally {
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    }
                }
            }
            if (fileOutputStream != null) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return d.f10775a;
    }
}
