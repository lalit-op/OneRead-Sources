package z0;

import android.view.View;
import androidx.appcompat.widget.wps.pg.control.Presentation;
import androidx.appcompat.widget.wps.system.j;
import androidx.appcompat.widget.wps.system.p;
import androidx.appcompat.widget.wps.wp.control.Word;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements j {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f19624f = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f19625a;
    public String d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19626b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f19627c = -12303292;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte f19628e = 1;

    public c() {
        p pVar = new p(this);
        this.f19625a = pVar;
        pVar.f2849g = new a(this);
    }

    public final boolean a(int i10, Object obj) {
        if (i10 == 20) {
            return true;
        }
        if (i10 != 788529152) {
            return i10 == 1073741828;
        }
        try {
            String strTrim = ((String) obj).trim();
            if (strTrim.length() <= 0) {
                return true;
            }
            this.f19625a.j().c(strTrim);
            return true;
        } catch (Exception e4) {
            this.f19625a.f2855m.c().a(false, e4);
            return true;
        }
    }

    public final String b(String str) {
        return (String) f2.b.f10836b.f10837a.get(str);
    }

    public final View c() {
        View view = this.f19625a.getView();
        if (view instanceof Presentation) {
            return ((Presentation) view).getView().getView();
        }
        if (view instanceof Word) {
            return ((Word) view).getPrintWord().getListView();
        }
        if (view instanceof View) {
            return view;
        }
        return null;
    }

    public abstract void d(int i10, Throwable th2);

    @Override // androidx.appcompat.widget.wps.system.j
    public int getSavedPageCount() {
        return 0;
    }
}
