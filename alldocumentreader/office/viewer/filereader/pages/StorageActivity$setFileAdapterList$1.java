package alldocumentreader.office.viewer.filereader.pages;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.t;
import kotlinx.coroutines.z0;

/* JADX INFO: loaded from: classes.dex */
@gh.c(c = "alldocumentreader.office.viewer.filereader.pages.StorageActivity$setFileAdapterList$1", f = "StorageActivity.kt", l = {276, 285, 295}, m = "invokeSuspend")
public final class StorageActivity$setFileAdapterList$1 extends SuspendLambda implements lh.p<t, kotlin.coroutines.c<? super eh.d>, Object> {
    int label;
    final /* synthetic */ StorageActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorageActivity$setFileAdapterList$1(StorageActivity storageActivity, kotlin.coroutines.c<? super StorageActivity$setFileAdapterList$1> cVar) {
        super(2, cVar);
        this.this$0 = storageActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.c<eh.d> create(Object obj, kotlin.coroutines.c<?> cVar) {
        return new StorageActivity$setFileAdapterList$1(this.this$0, cVar);
    }

    @Override // lh.p
    public final Object invoke(t tVar, kotlin.coroutines.c<? super eh.d> cVar) {
        return ((StorageActivity$setFileAdapterList$1) create(tVar, cVar)).invokeSuspend(eh.d.f10775a);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:70:0x010a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x0113  */
    /* JADX WARN: Code duplicated, block: B:75:0x0117  */
    /* JADX WARN: Code duplicated, block: B:79:0x0124 A[PHI: r0 r10
  0x0124: PHI (r0v4 alldocumentreader.office.viewer.filereader.pages.list.r) = 
  (r0v2 alldocumentreader.office.viewer.filereader.pages.list.r)
  (r0v7 alldocumentreader.office.viewer.filereader.pages.list.r)
 binds: [B:53:0x00c9, B:78:0x0122] A[DONT_GENERATE, DONT_INLINE]
  0x0124: PHI (r10v27 java.util.ArrayList<e0.d>) = (r10v17 java.util.ArrayList<e0.d>), (r10v29 java.util.ArrayList<e0.d>) binds: [B:53:0x00c9, B:78:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x0131  */
    /* JADX WARN: Code duplicated, block: B:86:0x0136  */
    /* JADX WARN: Code duplicated, block: B:90:0x0140  */
    /* JADX WARN: Code duplicated, block: B:91:0x0144  */
    /* JADX WARN: Code duplicated, block: B:94:0x0149  */
    /* JADX WARN: Code duplicated, block: B:98:0x0153  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        File file;
        File[] fileArrListFiles;
        boolean z10;
        boolean z11;
        boolean z12;
        ArrayList<e0.d> arrayList;
        alldocumentreader.office.viewer.filereader.pages.list.r rVar;
        StorageActivity storageActivity;
        View view;
        RecyclerView recyclerView;
        View view2;
        RecyclerView recyclerView2;
        StorageActivity storageActivity2;
        RecyclerView recyclerView3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.label;
        boolean zIsEmpty = true;
        if (i10 == 0) {
            rb.a.n0(obj);
            z0 z0Var = this.this$0.f626v;
            if (z0Var != null) {
                this.label = 1;
                if (z0Var.m(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i10 != 1) {
                if (i10 == 2) {
                    rb.a.n0(obj);
                    arrayList = (ArrayList) obj;
                    rVar = this.this$0.f616k;
                    if (rVar != null) {
                        rVar.e(arrayList);
                    }
                    zIsEmpty = arrayList.isEmpty();
                    storageActivity = this.this$0;
                    if (zIsEmpty) {
                        view2 = storageActivity.f613h;
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                        recyclerView2 = this.this$0.f614i;
                        if (recyclerView2 != null) {
                            recyclerView2.setVisibility(8);
                        }
                    } else {
                        view = storageActivity.f613h;
                        if (view != null) {
                            view.setVisibility(8);
                        }
                        recyclerView = this.this$0.f614i;
                        if (recyclerView != null) {
                            recyclerView.setVisibility(0);
                        }
                    }
                    return eh.d.f10775a;
                }
                if (i10 != 3) {
                    throw new IllegalStateException(fd.b.t("LWEmbBl0HiAXci9zJm1UJ3piEmYfclMgYWkFdilrHSdudyN0USASb0JvP3Q6bmU=", "lLNJ9qwE"));
                }
                rb.a.n0(obj);
                arrayList = (ArrayList) obj;
                storageActivity2 = this.this$0;
                if (storageActivity2.f621p) {
                    recyclerView3 = storageActivity2.f614i;
                    if (recyclerView3 != null) {
                        alldocumentreader.office.viewer.filereader.utils.o.g(recyclerView3);
                    }
                    this.this$0.f621p = false;
                }
                rVar = this.this$0.f616k;
                if (rVar != null) {
                    rVar.e(arrayList);
                }
                zIsEmpty = arrayList.isEmpty();
                storageActivity = this.this$0;
                if (zIsEmpty) {
                    view2 = storageActivity.f613h;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    recyclerView2 = this.this$0.f614i;
                    if (recyclerView2 != null) {
                        recyclerView2.setVisibility(8);
                    }
                } else {
                    view = storageActivity.f613h;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    recyclerView = this.this$0.f614i;
                    if (recyclerView != null) {
                        recyclerView.setVisibility(0);
                    }
                }
                return eh.d.f10775a;
            }
            rb.a.n0(obj);
        }
        ArrayList<String> arrayList2 = this.this$0.f618m;
        kotlin.jvm.internal.f.f(arrayList2, "<this>");
        String str = arrayList2.isEmpty() ? null : arrayList2.get(arrayList2.size() - 1);
        if (str != null) {
            StorageActivity storageActivity3 = this.this$0;
            if (storageActivity3.f623r) {
                Iterator<String> it = storageActivity3.f625u.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        String strT = storageActivity3.t;
                        if (strT == null) {
                            strT = fd.b.t("GHVbbBlyM2FUXzphJ2hz", "HKv7FVwM");
                        }
                        if (!kotlin.text.j.c0(str, strT)) {
                            z12 = false;
                            break;
                        }
                        break;
                    }
                    if (kotlin.jvm.internal.f.a(it.next(), str)) {
                    }
                    z12 = true;
                    break;
                }
                if (z12) {
                    StorageActivity.b bVarN = StorageActivity.N(str, this.this$0.f622q);
                    if (bVarN != null) {
                        ArrayList<StorageActivity.b> arrayList3 = bVarN.f628b;
                        if (!(arrayList3 == null || arrayList3.isEmpty())) {
                            StorageActivity storageActivity4 = this.this$0;
                            this.label = 2;
                            storageActivity4.getClass();
                            obj = fd.b.W(a0.f13540b, new StorageActivity$getPrivateDataList$2(arrayList3, null), this);
                            if (obj == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            arrayList = (ArrayList) obj;
                            rVar = this.this$0.f616k;
                            if (rVar != null) {
                                rVar.e(arrayList);
                            }
                            zIsEmpty = arrayList.isEmpty();
                        }
                    }
                } else {
                    file = new File(str);
                    if (file.isDirectory()) {
                        fileArrListFiles = file.listFiles();
                        if (fileArrListFiles == null) {
                            z10 = true;
                        } else {
                            if (fileArrListFiles.length == 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                        }
                        if (!z10) {
                            StorageActivity storageActivity5 = this.this$0;
                            kotlin.jvm.internal.f.e(fileArrListFiles, fd.b.t("FGkCZSlpKXQ=", "OXdNSbc1"));
                            this.label = 3;
                            storageActivity5.getClass();
                            obj = fd.b.W(a0.f13540b, new StorageActivity$getDataList$2(fileArrListFiles, storageActivity5, null), this);
                            if (obj == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            arrayList = (ArrayList) obj;
                            storageActivity2 = this.this$0;
                            if (storageActivity2.f621p) {
                                recyclerView3 = storageActivity2.f614i;
                                if (recyclerView3 != null) {
                                    alldocumentreader.office.viewer.filereader.utils.o.g(recyclerView3);
                                }
                                this.this$0.f621p = false;
                            }
                            rVar = this.this$0.f616k;
                            if (rVar != null) {
                                rVar.e(arrayList);
                            }
                            zIsEmpty = arrayList.isEmpty();
                        }
                    }
                }
            } else {
                file = new File(str);
                if (file.isDirectory()) {
                    fileArrListFiles = file.listFiles();
                    if (fileArrListFiles == null) {
                        z10 = true;
                    } else {
                        if (fileArrListFiles.length == 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    }
                    if (!z10) {
                        StorageActivity storageActivity6 = this.this$0;
                        kotlin.jvm.internal.f.e(fileArrListFiles, fd.b.t("FGkCZSlpKXQ=", "OXdNSbc1"));
                        this.label = 3;
                        storageActivity6.getClass();
                        obj = fd.b.W(a0.f13540b, new StorageActivity$getDataList$2(fileArrListFiles, storageActivity6, null), this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        arrayList = (ArrayList) obj;
                        storageActivity2 = this.this$0;
                        if (storageActivity2.f621p) {
                            recyclerView3 = storageActivity2.f614i;
                            if (recyclerView3 != null) {
                                alldocumentreader.office.viewer.filereader.utils.o.g(recyclerView3);
                            }
                            this.this$0.f621p = false;
                        }
                        rVar = this.this$0.f616k;
                        if (rVar != null) {
                            rVar.e(arrayList);
                        }
                        zIsEmpty = arrayList.isEmpty();
                    }
                }
            }
        }
        storageActivity = this.this$0;
        if (zIsEmpty) {
            view2 = storageActivity.f613h;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            recyclerView2 = this.this$0.f614i;
            if (recyclerView2 != null) {
                recyclerView2.setVisibility(8);
            }
        } else {
            view = storageActivity.f613h;
            if (view != null) {
                view.setVisibility(8);
            }
            recyclerView = this.this$0.f614i;
            if (recyclerView != null) {
                recyclerView.setVisibility(0);
            }
        }
        return eh.d.f10775a;
    }
}
