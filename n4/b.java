package n4;

import android.util.Log;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f14718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public InterfaceC0168b f14719b;

    public interface a {
    }

    /* JADX INFO: renamed from: n4.b$b, reason: collision with other inner class name */
    public interface InterfaceC0168b {
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return true;
    }

    public abstract View c();

    public View d(MenuItem menuItem) {
        return c();
    }

    public boolean e() {
        return false;
    }

    public void f(androidx.appcompat.view.menu.r rVar) {
    }

    public boolean g() {
        return false;
    }

    public void h(androidx.appcompat.view.menu.i.a aVar) {
        if (this.f14719b != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.f14719b = aVar;
    }
}
