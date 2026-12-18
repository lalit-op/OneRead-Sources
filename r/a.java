package r;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import com.google.android.exoplayer2.j0;
import com.my.target.g2;
import com.my.target.y4;
import com.my.target.y8;
import ka.z;
import la.o;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f15649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f15650c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a(int i10, Object obj, Object obj2, Object obj3) {
        this.f15648a = i10;
        this.f15649b = obj;
        this.f15650c = obj2;
        this.d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f15648a;
        Object obj = this.d;
        Object obj2 = this.f15650c;
        Object obj3 = this.f15649b;
        switch (i10) {
            case 0:
                View view = (View) obj3;
                lh.a aVar = (lh.a) obj2;
                lh.a aVar2 = (lh.a) obj;
                kotlin.jvm.internal.f.f(view, fd.b.t("QHQlaRdfLHBAbHk=", "gRfI1QPm"));
                try {
                    view.setTranslationY(view.getHeight());
                    view.setVisibility(0);
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, fd.b.t("BnIPbhZsO3Q5bxZZ", "UadpirUJ"), view.getHeight(), 0.0f);
                    kotlin.jvm.internal.f.e(objectAnimatorOfFloat, fd.b.t("N24lZQJBOWldYT5vcg==", "WzRQpW9p"));
                    objectAnimatorOfFloat.addListener(new c(aVar, aVar, aVar2));
                    objectAnimatorOfFloat.setDuration(300L);
                    objectAnimatorOfFloat.start();
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    return;
                }
                break;
            case 1:
                com.google.android.exoplayer2.audio.a.C0055a c0055a = (com.google.android.exoplayer2.audio.a.C0055a) obj3;
                c0055a.getClass();
                int i11 = z.f13456a;
                com.google.android.exoplayer2.audio.a aVar3 = c0055a.f5809b;
                aVar3.q();
                aVar3.o((j0) obj2, (w8.g) obj);
                break;
            case 2:
                o.a aVar4 = (o.a) obj3;
                aVar4.getClass();
                int i12 = z.f13456a;
                o oVar = aVar4.f13899b;
                oVar.r();
                oVar.t((j0) obj2, (w8.g) obj);
                break;
            case 3:
                ((g2) obj3).c((y4) obj2, (Context) obj);
                break;
            default:
                ((y8) obj3).a((String) obj2, (Context) obj);
                break;
        }
    }
}
