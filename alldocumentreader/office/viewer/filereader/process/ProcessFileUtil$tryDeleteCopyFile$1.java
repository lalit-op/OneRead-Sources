package alldocumentreader.office.viewer.filereader.process;

import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import alldocumentreader.office.viewer.filereader.utils.debug.j;
import eh.d;
import gh.c;
import java.io.File;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.f;
import kotlinx.coroutines.t;
import lh.p;

/* JADX INFO: loaded from: classes.dex */
@c(c = "alldocumentreader.office.viewer.filereader.process.ProcessFileUtil$tryDeleteCopyFile$1", f = "ProcessFileUtil.kt", l = {}, m = "invokeSuspend")
public final class ProcessFileUtil$tryDeleteCopyFile$1 extends SuspendLambda implements p<t, kotlin.coroutines.c<? super d>, Object> {
    final /* synthetic */ f8.a $activity;
    final /* synthetic */ String $filePath;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessFileUtil$tryDeleteCopyFile$1(f8.a aVar, String str, kotlin.coroutines.c<? super ProcessFileUtil$tryDeleteCopyFile$1> cVar) {
        super(2, cVar);
        this.$activity = aVar;
        this.$filePath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new ProcessFileUtil$tryDeleteCopyFile$1(this.$activity, this.$filePath, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super d> cVar) {
        return ((ProcessFileUtil$tryDeleteCopyFile$1) create(tVar, cVar)).invokeSuspend(d.f10775a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        File filesDir;
        if (this.label != 0) {
            throw new IllegalStateException(fd.b.t("UmFYbHJ0HiAXci9zJm1UJ3piEmYfclMgYWkFdilrHScRd110OiASb0JvP3Q6bmU=", "TQ14RqKj"));
        }
        rb.a.n0(obj);
        try {
            LoadFileRepo.a aVar = LoadFileRepo.f404m;
            LoadFileRepo loadFileRepoA = aVar.a(this.$activity);
            String str = this.$filePath;
            f.e(str, fd.b.t("FGkCZTVhLmg=", "3frIawn8"));
            e0.d dVarB = loadFileRepoA.B(str);
            LoadFileRepo loadFileRepoA2 = aVar.a(this.$activity);
            String str2 = this.$filePath;
            f.e(str2, fd.b.t("F2kpZTxhPGg=", "eFqElHgN"));
            loadFileRepoA2.z(str2);
            j.f998e.a(this.$activity);
            if (dVarB != null) {
                File fileI = dVarB.i();
                File parentFile = fileI.getParentFile();
                File parentFile2 = parentFile != null ? parentFile.getParentFile() : null;
                a0.a.t(this.$activity, fileI);
                f8.a context = this.$activity;
                f.f(context, "context");
                try {
                    filesDir = context.getExternalFilesDir(null);
                    if (filesDir == null) {
                        filesDir = context.getFilesDir();
                        f.e(filesDir, "context.filesDir");
                    } else {
                        if (!filesDir.exists()) {
                            filesDir.mkdirs();
                        }
                        if (!filesDir.exists()) {
                            filesDir = context.getFilesDir();
                            f.e(filesDir, "context.filesDir");
                        }
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                File file = new File(filesDir, fd.b.t("AG8ucw==", "jKFufc1j"));
                if (file.exists()) {
                    if (f.a(parentFile2 != null ? parentFile2.getPath() : null, file.getPath()) && parentFile != null) {
                        a0.a.t(this.$activity, parentFile);
                    }
                }
            }
        } catch (Throwable th3) {
            fd.b.P(fd.b.t("FGY4dABjK2Q=", "NLdpKTgK"), th3);
        }
        return d.f10775a;
    }
}
