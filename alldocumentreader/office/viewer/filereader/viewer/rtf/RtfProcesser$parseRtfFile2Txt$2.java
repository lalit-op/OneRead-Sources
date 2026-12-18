package alldocumentreader.office.viewer.filereader.viewer.rtf;

import a.m;
import alldocumentreader.office.viewer.filereader.utils.o;
import android.content.Context;
import eh.d;
import gh.c;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Locale;
import kotlin.Result;
import kotlin.coroutines.e;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.f;
import kotlin.text.i;
import kotlinx.coroutines.t;
import lh.p;
import ze.b;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.viewer.rtf.RtfProcesser$parseRtfFile2Txt$2", f = "RtfProcesser.kt", l = {45}, m = "invokeSuspend")
final class RtfProcesser$parseRtfFile2Txt$2 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super String>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $srcFilePath;
    Object L$0;
    Object L$1;
    int label;

    public static final class a extends b {
        public final /* synthetic */ kotlin.coroutines.c<String> x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final /* synthetic */ String f1450y;

        public a(String str, e eVar) {
            this.x = eVar;
            this.f1450y = str;
        }

        @Override // fd.b, af.a
        public final void o() {
            this.x.resumeWith(Result.m11constructorimpl(this.f1450y));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RtfProcesser$parseRtfFile2Txt$2(String str, Context context, kotlin.coroutines.c<? super RtfProcesser$parseRtfFile2Txt$2> cVar) {
        super(2, cVar);
        this.$srcFilePath = str;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new RtfProcesser$parseRtfFile2Txt$2(this.$srcFilePath, this.$context, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super String> cVar) {
        return ((RtfProcesser$parseRtfFile2Txt$2) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0164 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x016b  */
    /* JADX WARN: Code duplicated, block: B:62:0x0170  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v6, types: [alldocumentreader.office.viewer.filereader.viewer.rtf.RtfProcesser$parseRtfFile2Txt$2$a, ze.b] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [java.io.Closeable, java.io.FileInputStream] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        ?? r0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        if (i10 == 0) {
            rb.a.n0(obj);
            File file = new File(this.$srcFilePath);
            String name = file.getName();
            f.e(name, fd.b.t("AXINRgxsPy4+YRVl", "JR6j60PZ"));
            Locale locale = Locale.ROOT;
            f.e(locale, fd.b.t("EU8BVA==", "lHCNORCf"));
            String lowerCase = name.toLowerCase(locale);
            f.e(lowerCase, fd.b.t("BmgHc0VhKSA6YQ5hfWwJblQuYXQxaSNnby4XbwRvFmUAQw9zACg2bzNhFGUp", "FcHawhyI"));
            ?? r10 = 0;
            ?? r11 = 0;
            if (!f.a(m.G(lowerCase), fd.b.t("XHIaZg==", "JZcBla7n"))) {
                return null;
            }
            Context applicationContext = this.$context.getApplicationContext();
            File filesDir = applicationContext != null ? applicationContext.getFilesDir() : null;
            String name2 = file.getName();
            f.e(name2, fd.b.t("AXINRgxsPy4+YRVl", "K5SozEXi"));
            String strA0 = i.a0(name2, fd.b.t("SnI5Zg==", "yB3FbQJ8"), fd.b.t("XHQWdA==", "qURF1n0k"));
            if (filesDir == null) {
                return null;
            }
            try {
                File file2 = new File(filesDir + fd.b.t("R2MncEsv", "dfhH2jpw"));
                ?? file3 = new File(filesDir + fd.b.t("S2MicB0v", "hCUYPo2W") + strA0);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                if (file3.exists()) {
                    file3.delete();
                }
                String absolutePath = file3.getAbsolutePath();
                if (absolutePath == null || absolutePath.length() == 0) {
                    return null;
                }
                ?? fileOutputStream = this.$srcFilePath;
                this.L$0 = absolutePath;
                this.L$1 = fileOutputStream;
                this.label = 1;
                e eVar = new e(a0.a.E(this));
                ?? aVar = new a(absolutePath, eVar);
                try {
                    try {
                        file3 = new FileInputStream((String) fileOutputStream);
                        try {
                            fileOutputStream = new FileOutputStream(absolutePath);
                            try {
                                aVar.Z(new af.c(file3), fileOutputStream, fd.b.t("MVQLLTg=", "rpvGXgy3"));
                                o.m(file3);
                            } catch (Exception e4) {
                                e = e4;
                                fd.b.P(fd.b.t("IHIIUARyKWU=", "CgGCVWl0"), e);
                                eVar.resumeWith(Result.m11constructorimpl(null));
                                if (file3 != 0) {
                                    o.m(file3);
                                }
                                if (fileOutputStream != 0) {
                                }
                                obj = eVar.a();
                                if (obj == coroutineSingletons) {
                                    return coroutineSingletons;
                                }
                                return obj;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            fileOutputStream = 0;
                        } catch (Throwable th2) {
                            th = th2;
                            r0 = r11;
                            r10 = file3;
                            if (r10 != 0) {
                                o.m(r10);
                            }
                            if (r0 != 0) {
                                o.m(r0);
                            }
                            throw th;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        fileOutputStream = 0;
                        file3 = 0;
                    } catch (Throwable th3) {
                        th = th3;
                        r0 = 0;
                        if (r10 != 0) {
                            o.m(r10);
                        }
                        if (r0 != 0) {
                            o.m(r0);
                        }
                        throw th;
                    }
                    o.m(fileOutputStream);
                    obj = eVar.a();
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r11 = fileOutputStream;
                }
            } catch (Exception e12) {
                fd.b.P(fd.b.t("IHIIUwR2ZQ==", "eZ0trYDo"), e12);
                return null;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException(fd.b.t("GWEPbFd0HiAXci9zJm1UJ3piEmYfclMgYWkFdilrHSdadwp0HyASb0JvP3Q6bmU=", "wTzcwq7u"));
            }
            rb.a.n0(obj);
        }
        return obj;
    }
}
