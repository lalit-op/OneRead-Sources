package l;

import a.i;
import android.content.DialogInterface;
import androidx.appcompat.app.d.BaseSdPermissionActivity2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.f;
import lh.l;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13672b;

    public /* synthetic */ a(Object obj, int i10) {
        this.f13671a = i10;
        this.f13672b = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        int i10 = this.f13671a;
        Object obj = this.f13672b;
        switch (i10) {
            case 0:
                b bVar = (b) obj;
                f.f(bVar, fd.b.t("BmgHc0Ew", "6vTN5zxZ"));
                if (!bVar.f13677n) {
                    String str = fd.b.t("BXMmXwdsInNVXy5sPWMhXw==", "MtYKITfZ") + bVar.f13675l;
                    i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.a.e("G3QLbSxk", "rct0rpJO", str, "LW48dQ1yNCBAbz11cA==", "NWxYUX6D", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), str);
                }
                break;
            default:
                Ref$BooleanRef isConfirm = (Ref$BooleanRef) obj;
                l<? super Boolean, eh.d> lVar = BaseSdPermissionActivity2.f1679g;
                f.f(isConfirm, "$isConfirm");
                if (!isConfirm.element) {
                    l<? super Boolean, eh.d> lVar2 = BaseSdPermissionActivity2.f1679g;
                    if (lVar2 != null) {
                        lVar2.invoke(Boolean.FALSE);
                    }
                    BaseSdPermissionActivity2.f1679g = null;
                }
                break;
        }
    }
}
