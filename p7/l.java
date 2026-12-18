package p7;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlinx.coroutines.u;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Handler.Callback {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f15235j = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.bumptech.glide.j f15236a;
    public final Handler d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f15239e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g f15243i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f15237b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f15238c = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t3.b<View, Fragment> f15240f = new t3.b<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t3.b<View, android.app.Fragment> f15241g = new t3.b<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bundle f15242h = new Bundle();

    public class a implements b {
    }

    public interface b {
    }

    public l(b bVar, com.bumptech.glide.h hVar) {
        this.f15239e = bVar == null ? f15235j : bVar;
        this.d = new Handler(Looper.getMainLooper(), this);
        this.f15243i = (j7.l.f12900h && j7.l.f12899g) ? hVar.f5358a.containsKey(com.bumptech.glide.f.class) ? new f() : new a.m() : new a0.a();
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void c(List list, t3.b bVar) {
        View view;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null && (view = fragment.D) != null) {
                bVar.put(view, fragment);
                c(fragment.J().c(), bVar);
            }
        }
    }

    @TargetApi(26)
    @Deprecated
    public final void b(FragmentManager fragmentManager, t3.b<View, android.app.Fragment> bVar) {
        android.app.Fragment fragment;
        if (Build.VERSION.SDK_INT >= 26) {
            for (android.app.Fragment fragment2 : fragmentManager.getFragments()) {
                if (fragment2.getView() != null) {
                    bVar.put(fragment2.getView(), fragment2);
                    b(fragment2.getChildFragmentManager(), bVar);
                }
            }
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            Bundle bundle = this.f15242h;
            bundle.putInt("key", i10);
            try {
                fragment = fragmentManager.getFragment(bundle, "key");
            } catch (Exception unused) {
                fragment = null;
            }
            if (fragment == null) {
                return;
            }
            if (fragment.getView() != null) {
                bVar.put(fragment.getView(), fragment);
                b(fragment.getChildFragmentManager(), bVar);
            }
            i10 = i11;
        }
    }

    @Deprecated
    public final com.bumptech.glide.j d(Context context, FragmentManager fragmentManager, android.app.Fragment fragment, boolean z10) {
        k kVarH = h(fragmentManager, fragment);
        com.bumptech.glide.j jVar = kVarH.d;
        if (jVar != null) {
            return jVar;
        }
        com.bumptech.glide.b bVarB = com.bumptech.glide.b.b(context);
        ((a) this.f15239e).getClass();
        com.bumptech.glide.j jVar2 = new com.bumptech.glide.j(bVarB, kVarH.f15229a, kVarH.f15230b, context);
        if (z10) {
            jVar2.onStart();
        }
        kVarH.d = jVar2;
        return jVar2;
    }

    public final com.bumptech.glide.j e(Activity activity) {
        if (w7.j.g()) {
            return f(activity.getApplicationContext());
        }
        if (activity instanceof androidx.fragment.app.e) {
            return g((androidx.fragment.app.e) activity);
        }
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
        this.f15243i.c();
        FragmentManager fragmentManager = activity.getFragmentManager();
        Activity activityA = a(activity);
        return d(activity, fragmentManager, null, activityA == null || !activityA.isFinishing());
    }

    public final com.bumptech.glide.j f(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        char[] cArr = w7.j.f17576a;
        if ((Looper.myLooper() == Looper.getMainLooper()) && !(context instanceof Application)) {
            if (context instanceof androidx.fragment.app.e) {
                return g((androidx.fragment.app.e) context);
            }
            if (context instanceof Activity) {
                return e((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return f(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.f15236a == null) {
            synchronized (this) {
                if (this.f15236a == null) {
                    com.bumptech.glide.b bVarB = com.bumptech.glide.b.b(context.getApplicationContext());
                    b bVar = this.f15239e;
                    u uVar = new u();
                    a0.a aVar = new a0.a();
                    Context applicationContext = context.getApplicationContext();
                    ((a) bVar).getClass();
                    this.f15236a = new com.bumptech.glide.j(bVarB, uVar, aVar, applicationContext);
                }
            }
        }
        return this.f15236a;
    }

    public final com.bumptech.glide.j g(androidx.fragment.app.e eVar) {
        if (w7.j.g()) {
            return f(eVar.getApplicationContext());
        }
        if (eVar.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
        this.f15243i.c();
        androidx.fragment.app.i supportFragmentManager = eVar.getSupportFragmentManager();
        Activity activityA = a(eVar);
        return j(eVar, supportFragmentManager, null, activityA == null || !activityA.isFinishing());
    }

    public final k h(FragmentManager fragmentManager, android.app.Fragment fragment) {
        k kVar = (k) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (kVar != null) {
            return kVar;
        }
        HashMap map = this.f15237b;
        k kVar2 = (k) map.get(fragmentManager);
        if (kVar2 == null) {
            kVar2 = new k();
            kVar2.f15233f = fragment;
            if (fragment != null && fragment.getActivity() != null) {
                kVar2.a(fragment.getActivity());
            }
            map.put(fragmentManager, kVar2);
            fragmentManager.beginTransaction().add(kVar2, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return kVar2;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Object obj;
        HashMap map;
        Object obj2;
        Object obj3;
        int i10 = message.what;
        boolean z10 = true;
        if (i10 != 1) {
            if (i10 != 2) {
                obj3 = null;
                z10 = false;
                obj2 = null;
            } else {
                obj = (androidx.fragment.app.i) message.obj;
                map = this.f15238c;
            }
            if (z10 && obj3 == null && Log.isLoggable("RMRetriever", 5)) {
                Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
            }
            return z10;
        }
        obj = (FragmentManager) message.obj;
        map = this.f15237b;
        Object objRemove = map.remove(obj);
        obj2 = obj;
        obj3 = objRemove;
        if (z10) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + obj2);
        }
        return z10;
    }

    public final o i(androidx.fragment.app.i iVar, Fragment fragment) {
        o oVar = (o) iVar.b("com.bumptech.glide.manager");
        if (oVar != null) {
            return oVar;
        }
        HashMap map = this.f15238c;
        o oVar2 = (o) map.get(iVar);
        if (oVar2 == null) {
            oVar2 = new o();
            oVar2.f15250e0 = fragment;
            if (fragment != null && fragment.K() != null) {
                Fragment fragment2 = fragment;
                while (true) {
                    Fragment fragment3 = fragment2.t;
                    if (fragment3 == null) {
                        break;
                    }
                    fragment2 = fragment3;
                }
                androidx.fragment.app.j jVar = fragment2.f3647q;
                if (jVar != null) {
                    oVar2.r0(fragment.K(), jVar);
                }
            }
            map.put(iVar, oVar2);
            androidx.fragment.app.a aVarA = iVar.a();
            aVarA.f(0, oVar2, "com.bumptech.glide.manager");
            aVarA.d();
            this.d.obtainMessage(2, iVar).sendToTarget();
        }
        return oVar2;
    }

    public final com.bumptech.glide.j j(Context context, androidx.fragment.app.i iVar, Fragment fragment, boolean z10) {
        o oVarI = i(iVar, fragment);
        com.bumptech.glide.j jVar = oVarI.f15249d0;
        if (jVar != null) {
            return jVar;
        }
        com.bumptech.glide.b bVarB = com.bumptech.glide.b.b(context);
        ((a) this.f15239e).getClass();
        com.bumptech.glide.j jVar2 = new com.bumptech.glide.j(bVarB, oVarI.Z, oVarI.f15247a0, context);
        if (z10) {
            jVar2.onStart();
        }
        oVarI.f15249d0 = jVar2;
        return jVar2;
    }
}
