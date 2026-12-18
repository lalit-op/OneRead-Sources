package alldocumentreader.office.viewer.filereader.pages;

import alldocumentreader.office.viewer.filereader.data.enumerate.SortContentType;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortOrderType;
import alldocumentreader.office.viewer.filereader.data.loadfile.LoadFileRepo;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import java.io.File;
import java.util.ArrayList;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.DirectoriesActivity$getDataList$2", f = "DirectoriesActivity.kt", l = {}, m = "invokeSuspend")
final class DirectoriesActivity$getDataList$2 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    final /* synthetic */ int $tabType;
    int label;
    final /* synthetic */ DirectoriesActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DirectoriesActivity$getDataList$2(int i10, DirectoriesActivity directoriesActivity, kotlin.coroutines.c<? super DirectoriesActivity$getDataList$2> cVar) {
        super(2, cVar);
        this.$tabType = i10;
        this.this$0 = directoriesActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new DirectoriesActivity$getDataList$2(this.$tabType, this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((DirectoriesActivity$getDataList$2) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:126:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:130:0x0204  */
    /* JADX WARN: Code duplicated, block: B:132:0x0207  */
    /* JADX WARN: Code duplicated, block: B:134:0x020d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0210  */
    /* JADX WARN: Code duplicated, block: B:137:0x0212  */
    /* JADX WARN: Code duplicated, block: B:140:0x0216  */
    /* JADX WARN: Code duplicated, block: B:142:0x0219  */
    /* JADX WARN: Code duplicated, block: B:143:0x021e  */
    /* JADX WARN: Code duplicated, block: B:145:0x022c A[LOOP:1: B:144:0x022a->B:145:0x022c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x0241  */
    /* JADX WARN: Code duplicated, block: B:150:0x024b  */
    /* JADX WARN: Code duplicated, block: B:152:0x024e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0254  */
    /* JADX WARN: Code duplicated, block: B:156:0x0257  */
    /* JADX WARN: Code duplicated, block: B:157:0x0259  */
    /* JADX WARN: Code duplicated, block: B:160:0x025d  */
    /* JADX WARN: Code duplicated, block: B:164:0x0268  */
    /* JADX WARN: Code duplicated, block: B:166:0x0276 A[LOOP:2: B:165:0x0274->B:166:0x0276, LOOP_END] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zB;
        boolean z10;
        boolean z11;
        File[] fileArrListFiles;
        int length;
        boolean z12;
        File[] fileArrListFiles2;
        int length2;
        e0.d dVarA;
        boolean z13;
        boolean zExists;
        String absolutePath;
        File parentFile;
        if (this.label != 0) {
            throw new IllegalStateException(fd.b.t("B2EhbER0IiAXcihzIW0vJ0ZiM2YtchYgXmksdilrIydEdyR0DCAub0JvOHQ9bmU=", "U6YLyBFF"));
        }
        rb.a.n0(obj);
        ArrayList arrayList = new ArrayList();
        boolean z14 = true;
        if (this.$tabType == 1) {
            DirectoriesActivity directoriesActivity = this.this$0;
            kotlin.jvm.internal.f.f(directoriesActivity, fd.b.t("EW8AdAB4dA==", "H0SMxpEI"));
            if (Build.VERSION.SDK_INT >= 30) {
                zB = Environment.isExternalStorageManager();
            } else {
                String[] strArr = com.drojian.pdfscanner.baselib.utils.c.f5678a;
                zB = com.drojian.pdfscanner.baselib.utils.c.b(directoriesActivity);
            }
            int i10 = 0;
            absolutePath = null;
            String absolutePath2 = null;
            if (zB) {
                String path = Environment.getExternalStorageDirectory().getPath();
                Context applicationContext = this.this$0.getApplicationContext();
                kotlin.jvm.internal.f.e(applicationContext, fd.b.t("BXA9bA1jLHRZbyNDO24+ZR50", "ZWfEpzYv"));
                String strT = a.m.T(applicationContext);
                File file = !(path == null || path.length() == 0) ? new File(path) : null;
                File file2 = strT == null || strT.length() == 0 ? null : new File(strT);
                if (file != null && file.exists()) {
                    if (file2 != null && file2.exists()) {
                        arrayList.add(e0.d.a.a(file));
                    } else {
                        if (file == null) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            fileArrListFiles2 = file.listFiles();
                            if (fileArrListFiles2 != null) {
                                if (fileArrListFiles2.length == 0) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (!z13) {
                                    z14 = false;
                                }
                            }
                            if (z14) {
                                dVarA = e0.d.a.a(file);
                                arrayList.add(dVarA);
                            } else {
                                kotlin.jvm.internal.f.e(fileArrListFiles2, fd.b.t("CGk+dCJpIWU=", "fTJo2huz"));
                                length2 = fileArrListFiles2.length;
                                while (i10 < length2) {
                                    File file3 = fileArrListFiles2[i10];
                                    kotlin.jvm.internal.f.e(file3, fd.b.t("FGkCZQ==", "iNxs5ikn"));
                                    arrayList.add(e0.d.a.a(file3));
                                    i10++;
                                }
                            }
                        } else {
                            if (file2 == null) {
                                z11 = false;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                fileArrListFiles = file2.listFiles();
                                if (fileArrListFiles != null) {
                                    if (fileArrListFiles.length == 0) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (!z12) {
                                        z14 = false;
                                    }
                                }
                                if (z14) {
                                    kotlin.jvm.internal.f.e(fileArrListFiles, fd.b.t("HmkddCNpNmU=", "mjJz3H0n"));
                                    length = fileArrListFiles.length;
                                    while (i10 < length) {
                                        File file4 = fileArrListFiles[i10];
                                        kotlin.jvm.internal.f.e(file4, fd.b.t("FGkCZQ==", "ww36SC7w"));
                                        arrayList.add(e0.d.a.a(file4));
                                        i10++;
                                    }
                                }
                            }
                        }
                    }
                    dVarA = e0.d.a.a(file2);
                    arrayList.add(dVarA);
                } else {
                    if (file == null && file.exists()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        fileArrListFiles2 = file.listFiles();
                        if (fileArrListFiles2 != null) {
                            if (fileArrListFiles2.length == 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (!z13) {
                                z14 = false;
                            }
                        }
                        if (z14) {
                            dVarA = e0.d.a.a(file);
                            arrayList.add(dVarA);
                        } else {
                            kotlin.jvm.internal.f.e(fileArrListFiles2, fd.b.t("CGk+dCJpIWU=", "fTJo2huz"));
                            length2 = fileArrListFiles2.length;
                            while (i10 < length2) {
                                File file5 = fileArrListFiles2[i10];
                                kotlin.jvm.internal.f.e(file5, fd.b.t("FGkCZQ==", "iNxs5ikn"));
                                arrayList.add(e0.d.a.a(file5));
                                i10++;
                            }
                        }
                    } else {
                        if (file2 == null && file2.exists()) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            fileArrListFiles = file2.listFiles();
                            if (fileArrListFiles != null) {
                                if (fileArrListFiles.length == 0) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (!z12) {
                                    z14 = false;
                                }
                            }
                            if (z14) {
                                kotlin.jvm.internal.f.e(fileArrListFiles, fd.b.t("HmkddCNpNmU=", "mjJz3H0n"));
                                length = fileArrListFiles.length;
                                while (i10 < length) {
                                    File file6 = fileArrListFiles[i10];
                                    kotlin.jvm.internal.f.e(file6, fd.b.t("FGkCZQ==", "ww36SC7w"));
                                    arrayList.add(e0.d.a.a(file6));
                                    i10++;
                                }
                            } else {
                                dVarA = e0.d.a.a(file2);
                                arrayList.add(dVarA);
                            }
                        }
                    }
                }
            } else {
                String path2 = Environment.getExternalStorageDirectory().getPath();
                File file7 = !(path2 == null || path2.length() == 0) ? new File(path2) : null;
                if (file7 != null && file7.exists()) {
                    DirectoriesActivity directoriesActivity2 = this.this$0;
                    directoriesActivity2.f516n.getClass();
                    fd.b.t("Em8hdCN4dA==", "RdqOFmUk");
                    try {
                        zExists = new File(directoriesActivity2.getExternalFilesDir(null), fd.b.t("NG8Vcw==", "vvPvmHrI")).exists();
                    } catch (Throwable th2) {
                        fd.b.P(fd.b.t("F2guaBRk", "LQKysigb"), th2);
                        zExists = false;
                    }
                    DirectoriesActivity directoriesActivity3 = this.this$0;
                    directoriesActivity3.f516n.getClass();
                    fd.b.t("EW8AdAB4dA==", "dv5RmBEi");
                    try {
                        File parentFile2 = new File(directoriesActivity3.getExternalFilesDir(null), fd.b.t("Fm8Ncw==", "8sjo3t5b")).getParentFile();
                        File parentFile3 = parentFile2 != null ? parentFile2.getParentFile() : null;
                        File parentFile4 = parentFile3 != null ? parentFile3.getParentFile() : null;
                        File parentFile5 = parentFile4 != null ? parentFile4.getParentFile() : null;
                        absolutePath = parentFile5 != null ? parentFile5.getAbsolutePath() : null;
                    } catch (Throwable th3) {
                        fd.b.P(fd.b.t("AWgJYRVwPHA=", "GHam0AVI"), th3);
                        absolutePath = null;
                    }
                    DirectoriesActivity directoriesActivity4 = this.this$0;
                    directoriesActivity4.f516n.getClass();
                    fd.b.t("EW8AdAB4dA==", "z5TdPqMv");
                    try {
                        File parentFile6 = new File(directoriesActivity4.getExternalFilesDir(null), fd.b.t("LG8tcw==", "xgHNh2wl")).getParentFile();
                        File parentFile7 = parentFile6 != null ? parentFile6.getParentFile() : null;
                        File parentFile8 = parentFile7 != null ? parentFile7.getParentFile() : null;
                        File parentFile9 = (parentFile8 == null || (parentFile = parentFile8.getParentFile()) == null) ? null : parentFile.getParentFile();
                        if (parentFile9 != null) {
                            absolutePath2 = parentFile9.getAbsolutePath();
                        }
                    } catch (Throwable th4) {
                        fd.b.P(fd.b.t("AWgJchVwPHA=", "XjFPvSUA"), th4);
                    }
                    File[] fileArrListFiles3 = file7.listFiles();
                    if (fileArrListFiles3 != null) {
                        if (!(fileArrListFiles3.length == 0)) {
                            z14 = false;
                        }
                    }
                    if (z14) {
                        dVarA = e0.d.a.a(file7);
                        if (zExists && kotlin.jvm.internal.f.a(dVarA.f10476g, absolutePath2)) {
                            dVarA.f10477h = 1L;
                        }
                        arrayList.add(dVarA);
                    } else {
                        kotlin.jvm.internal.f.e(fileArrListFiles3, fd.b.t("PWlEdAJpKGU=", "skQ7DDOd"));
                        int length3 = fileArrListFiles3.length;
                        while (i10 < length3) {
                            File file8 = fileArrListFiles3[i10];
                            if (kotlin.jvm.internal.f.a(file8.getPath(), absolutePath)) {
                                fd.b.t("FGkCZQ==", "t0SZbvCY");
                                e0.d dVarA2 = e0.d.a.a(file8);
                                dVarA2.f10477h = zExists ? 1L : 0L;
                                arrayList.add(dVarA2);
                            }
                            i10++;
                        }
                    }
                }
            }
            SortContentType sortContentType = SortContentType.FILE_NAME;
            SortOrderType sortOrderType = SortOrderType.DESCENDING;
            kotlin.jvm.internal.f.f(sortContentType, "sortContentType");
            kotlin.jvm.internal.f.f(sortOrderType, "sortOrderType");
            ArrayList<e0.d> arrayList2 = new ArrayList<>(arrayList);
            try {
                fh.d.Z(arrayList2, new e.b(sortContentType, sortOrderType));
            } catch (Throwable th5) {
                fd.b.P("fmusl", th5);
            }
            this.this$0.f513k = arrayList2;
        } else {
            Context applicationContext2 = this.this$0.getApplicationContext();
            kotlin.jvm.internal.f.e(applicationContext2, fd.b.t("E3AebAxjO3Q5bxZDPG4cZUt0", "Xou4q5Kd"));
            arrayList.addAll(LoadFileRepo.f404m.a(applicationContext2).C());
            SortContentType sortContentType2 = SortContentType.MODIFIED_DATE;
            SortOrderType sortOrderType2 = SortOrderType.DESCENDING;
            kotlin.jvm.internal.f.f(sortContentType2, "sortContentType");
            kotlin.jvm.internal.f.f(sortOrderType2, "sortOrderType");
            ArrayList<e0.d> arrayList3 = new ArrayList<>(arrayList);
            try {
                fh.d.Z(arrayList3, new e.b(sortContentType2, sortOrderType2));
            } catch (Throwable th6) {
                fd.b.P("fmusl", th6);
            }
            this.this$0.f514l = arrayList3;
        }
        return eh.d.f10775a;
    }
}
