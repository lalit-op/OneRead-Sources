package alldocumentreader.office.viewer.filereader.pages.list;

import alldocumentreader.office.viewer.filereader.R;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f799c;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f797a = i10;
        this.f798b = obj;
        this.f799c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        long jLongValue;
        long jLongValue2;
        boolean z10;
        int i10 = this.f797a;
        Object obj = this.f799c;
        Object obj2 = this.f798b;
        switch (i10) {
            case 0:
                DirectoriesAdapter directoriesAdapter = (DirectoriesAdapter) obj2;
                e0.d dVar = (e0.d) obj;
                kotlin.jvm.internal.f.f(directoriesAdapter, fd.b.t("BmgHc0Ew", "paqdT7Lo"));
                kotlin.jvm.internal.f.f(dVar, fd.b.t("bGQQdGE=", "NBHqvFTs"));
                directoriesAdapter.f753l.a(dVar);
                return;
            case 1:
                View view2 = (View) obj2;
                lh.a aVar = (lh.a) obj;
                kotlin.jvm.internal.f.f(view2, fd.b.t("QHQiYRd0G2lVdw==", "rxJELuVG"));
                kotlin.jvm.internal.f.f(aVar, fd.b.t("QG8jTA1uJkNcaS5r", "so8zMKPg"));
                ViewParent parent = view2.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(view2);
                }
                a.i.n("AGUrYRFsdA==", "kgPGMxTv", v6.a.f17007a, a.j.i("G3QLbSxk", "0lx9qZJL", "AmkhZURsJHN0", "pDzxhV3d", "B28jdAFuOVRJcGU=", "VNAPRLEl", "G3QLbSxk", "LJW00fLs"), fd.b.t("AmkhZTtkKGxVdChfIG8rcxJfNGksXxBsMGNr", "Ll2UYPeV"));
                aVar.invoke();
                return;
            case 2:
                j0.a aVar2 = (j0.a) obj2;
                com.google.android.material.bottomsheet.a bottomSheetDialog = (com.google.android.material.bottomsheet.a) obj;
                kotlin.jvm.internal.f.f(bottomSheetDialog, "$bottomSheetDialog");
                if (aVar2 != null) {
                    aVar2.b();
                }
                bottomSheetDialog.dismiss();
                return;
            default:
                View this_clickWithTrigger = (View) obj2;
                lh.l block = (lh.l) obj;
                kotlin.jvm.internal.f.f(this_clickWithTrigger, "$this_clickWithTrigger");
                kotlin.jvm.internal.f.f(block, "$block");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this_clickWithTrigger.getTag(R.id.triggerLastTimeKey) != null) {
                    Object tag = this_clickWithTrigger.getTag(R.id.triggerLastTimeKey);
                    if (tag == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                    }
                    jLongValue = ((Long) tag).longValue();
                } else {
                    jLongValue = 0;
                }
                long jAbs = Math.abs(jCurrentTimeMillis - jLongValue);
                if (this_clickWithTrigger.getTag(R.id.triggerDelayKey) != null) {
                    Object tag2 = this_clickWithTrigger.getTag(R.id.triggerDelayKey);
                    if (tag2 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                    }
                    jLongValue2 = ((Long) tag2).longValue();
                } else {
                    jLongValue2 = -1;
                }
                if (jAbs >= jLongValue2) {
                    this_clickWithTrigger.setTag(R.id.triggerLastTimeKey, Long.valueOf(jCurrentTimeMillis));
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    block.invoke(this_clickWithTrigger);
                    return;
                }
                return;
        }
    }
}
