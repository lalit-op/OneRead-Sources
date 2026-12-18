package alldocumentreader.office.viewer.filereader.pages.dialog;

import android.app.Dialog;
import android.view.View;
import androidx.constraintlayout.widget.Group;
import com.my.target.g3;
import com.my.target.r3;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f671c;

    public /* synthetic */ j(int i10, Object obj, Object obj2) {
        this.f669a = i10;
        this.f670b = obj;
        this.f671c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x006a  */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z10;
        int i10 = this.f669a;
        Object obj = this.f671c;
        Object obj2 = this.f670b;
        switch (i10) {
            case 0:
                final k kVar = (k) obj2;
                Group group = (Group) obj;
                kotlin.jvm.internal.f.f(kVar, fd.b.t("BmgHc0Ew", "drHikALa"));
                List<e0.d> list = kVar.f672l0;
                if (list != null) {
                    if (list.size() <= 50) {
                        Iterator<T> it = list.iterator();
                        long j10 = 0;
                        while (it.hasNext()) {
                            j10 += ((e0.d) it.next()).f10477h;
                        }
                        if (j10 <= 209715200) {
                            z10 = false;
                        }
                    }
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    f8.a aVar = kVar.f673m0;
                    if (aVar != null) {
                        fd.b.L(aVar, null, new FileRecycleDeleteConfirmDialog$backDeleteRecycleBinFiles$1(kVar, null), 3);
                    }
                    kVar.u0();
                } else {
                    kVar.f675o0 = System.currentTimeMillis();
                    if (group != null) {
                        group.setVisibility(0);
                    }
                    Dialog dialog = kVar.f3693g0;
                    if (dialog != null) {
                        dialog.setCanceledOnTouchOutside(false);
                    }
                    f8.a aVar2 = kVar.f673m0;
                    if (aVar2 != null) {
                        fd.b.L(aVar2, null, new FileRecycleDeleteConfirmDialog$tryDeleteRecycleBinFiles$2(kVar, null), 3);
                    } else {
                        kVar.z0(new lh.a<eh.d>() { // from class: alldocumentreader.office.viewer.filereader.pages.dialog.FileRecycleDeleteConfirmDialog$tryDeleteRecycleBinFiles$1
                            {
                                super(0);
                            }

                            @Override // lh.a
                            public /* bridge */ /* synthetic */ eh.d invoke() {
                                invoke2();
                                return eh.d.f10775a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                l lVar = kVar.f676p0;
                                if (lVar != null) {
                                    lVar.b(false);
                                }
                            }
                        });
                    }
                }
                break;
            case 1:
                alldocumentreader.office.viewer.filereader.pages.list.i iVar = (alldocumentreader.office.viewer.filereader.pages.list.i) obj2;
                e0.d dVar = (e0.d) obj;
                kotlin.jvm.internal.f.f(iVar, fd.b.t("EGgkc0Aw", "lsgVWncM"));
                kotlin.jvm.internal.f.f(dVar, fd.b.t("VmQPdGE=", "vzVTS7Ep"));
                iVar.f835m.c(dVar);
                break;
            default:
                ((r3) obj2).a((g3) obj, view);
                break;
        }
    }
}
