package b0;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.Location;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.view.menu.ExpandedMenuView;
import androidx.appcompat.view.menu.f.a;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatToggleButton;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.c0;
import androidx.appcompat.widget.h1;
import androidx.appcompat.widget.i1;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import androidx.lifecycle.Lifecycle;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j extends b0.i implements androidx.appcompat.view.menu.g.a, LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final t3.h<String, Integer> f4552h0 = new t3.h<>();

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final int[] f4553i0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final boolean f4554j0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final boolean f4555k0 = true;
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public C0037j[] G;
    public C0037j H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final int N;
    public int O;
    public boolean P;
    public boolean X;
    public h Y;
    public f Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f4556a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f4557b0;
    public final Object d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f4558d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f4559e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Rect f4560e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Window f4561f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public Rect f4562f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f4563g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public q f4564g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b0.h f4565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b0.a f4566i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public w0.f f4567j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f4568k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public c0 f4569l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f4570m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public k f4571n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public w0.a f4572o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ActionBarContextView f4573p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public PopupWindow f4574q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public m f4575r;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4577u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ViewGroup f4578v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public TextView f4579w;
    public View x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f4580y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f4581z;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public n4.s f4576s = null;
    public final boolean t = true;
    public final a c0 = new a();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            j jVar = j.this;
            if ((jVar.f4557b0 & 1) != 0) {
                jVar.L(0);
            }
            if ((jVar.f4557b0 & 4096) != 0) {
                jVar.L(108);
            }
            jVar.f4556a0 = false;
            jVar.f4557b0 = 0;
        }
    }

    public class b implements b0.b {
    }

    public final class c implements androidx.appcompat.view.menu.m.a {
        public c() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public final void b(androidx.appcompat.view.menu.g gVar, boolean z10) {
            j.this.H(gVar);
        }

        @Override // androidx.appcompat.view.menu.m.a
        public final boolean c(androidx.appcompat.view.menu.g gVar) {
            Window.Callback callbackQ = j.this.Q();
            if (callbackQ == null) {
                return true;
            }
            callbackQ.onMenuOpened(108, gVar);
            return true;
        }
    }

    public class d implements w0.a.InterfaceC0213a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final w0.a.InterfaceC0213a f4584a;

        public class a extends n4.u {
            public a() {
            }

            @Override // n4.t
            public final void a() {
                d dVar = d.this;
                j.this.f4573p.setVisibility(8);
                j jVar = j.this;
                PopupWindow popupWindow = jVar.f4574q;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (jVar.f4573p.getParent() instanceof View) {
                    View view = (View) jVar.f4573p.getParent();
                    WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
                    n4.n.g.c(view);
                }
                jVar.f4573p.removeAllViews();
                jVar.f4576s.d(null);
                jVar.f4576s = null;
                ViewGroup viewGroup = jVar.f4578v;
                WeakHashMap<View, n4.s> weakHashMap2 = n4.n.f14736a;
                n4.n.g.c(viewGroup);
            }
        }

        public d(w0.a.InterfaceC0213a interfaceC0213a) {
            this.f4584a = interfaceC0213a;
        }

        @Override // w0.a.InterfaceC0213a
        public final boolean a(w0.a aVar, MenuItem menuItem) {
            return this.f4584a.a(aVar, menuItem);
        }

        @Override // w0.a.InterfaceC0213a
        public final void b(w0.a aVar) {
            this.f4584a.b(aVar);
            j jVar = j.this;
            if (jVar.f4574q != null) {
                jVar.f4561f.getDecorView().removeCallbacks(jVar.f4575r);
            }
            if (jVar.f4573p != null) {
                n4.s sVar = jVar.f4576s;
                if (sVar != null) {
                    sVar.b();
                }
                n4.s sVarA = n4.n.a(jVar.f4573p);
                sVarA.a(0.0f);
                jVar.f4576s = sVarA;
                sVarA.d(new a());
            }
            b0.h hVar = jVar.f4565h;
            if (hVar != null) {
                hVar.onSupportActionModeFinished(jVar.f4572o);
            }
            jVar.f4572o = null;
            ViewGroup viewGroup = jVar.f4578v;
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            n4.n.g.c(viewGroup);
        }

        @Override // w0.a.InterfaceC0213a
        public final boolean c(w0.a aVar, androidx.appcompat.view.menu.g gVar) {
            return this.f4584a.c(aVar, gVar);
        }

        @Override // w0.a.InterfaceC0213a
        public final boolean d(w0.a aVar, androidx.appcompat.view.menu.g gVar) {
            ViewGroup viewGroup = j.this.f4578v;
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            n4.n.g.c(viewGroup);
            return this.f4584a.d(aVar, gVar);
        }
    }

    public class f extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final PowerManager f4588c;

        public f(Context context) {
            super();
            this.f4588c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // b0.j.g
        public final IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // b0.j.g
        public final int c() {
            return this.f4588c.isPowerSaveMode() ? 2 : 1;
        }

        @Override // b0.j.g
        public final void d() {
            j.this.d();
        }
    }

    public abstract class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f4589a;

        public class a extends BroadcastReceiver {
            public a() {
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                g.this.d();
            }
        }

        public g() {
        }

        public final void a() {
            a aVar = this.f4589a;
            if (aVar != null) {
                try {
                    j.this.f4559e.unregisterReceiver(aVar);
                } catch (IllegalArgumentException unused) {
                }
                this.f4589a = null;
            }
        }

        public abstract IntentFilter b();

        public abstract int c();

        public abstract void d();

        public final void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f4589a == null) {
                this.f4589a = new a();
            }
            j.this.f4559e.registerReceiver(this.f4589a, intentFilterB);
        }
    }

    public class h extends g {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final u f4592c;

        public h(u uVar) {
            super();
            this.f4592c = uVar;
        }

        @Override // b0.j.g
        public final IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // b0.j.g
        public final int c() {
            Location location;
            boolean z10;
            long j10;
            long j11;
            Location lastKnownLocation;
            u uVar = this.f4592c;
            u.a aVar = uVar.f4649c;
            boolean z11 = false;
            if (aVar.f4651b > System.currentTimeMillis()) {
                z10 = aVar.f4650a;
            } else {
                Context context = uVar.f4647a;
                int iL = rb.a.l(context, "android.permission.ACCESS_COARSE_LOCATION");
                Location lastKnownLocation2 = null;
                LocationManager locationManager = uVar.f4648b;
                if (iL == 0) {
                    try {
                        lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                    } catch (Exception e4) {
                        Log.d("TwilightManager", "Failed to get last known location", e4);
                    }
                    location = lastKnownLocation;
                } else {
                    location = null;
                }
                if (rb.a.l(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    try {
                        if (locationManager.isProviderEnabled("gps")) {
                            lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                        }
                    } catch (Exception e10) {
                        Log.d("TwilightManager", "Failed to get last known location", e10);
                    }
                }
                if (lastKnownLocation2 == null || location == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > location.getTime()) {
                    location = lastKnownLocation2;
                }
                if (location != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (t.d == null) {
                        t.d = new t();
                    }
                    t tVar = t.d;
                    tVar.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
                    tVar.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
                    z11 = tVar.f4646c == 1;
                    long j12 = tVar.f4645b;
                    long j13 = tVar.f4644a;
                    tVar.a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
                    long j14 = tVar.f4645b;
                    if (j12 == -1 || j13 == -1) {
                        j10 = 43200000 + jCurrentTimeMillis;
                    } else {
                        if (jCurrentTimeMillis > j13) {
                            j11 = j14 + 0;
                        } else {
                            j11 = jCurrentTimeMillis > j12 ? j13 + 0 : j12 + 0;
                        }
                        j10 = j11 + 60000;
                    }
                    aVar.f4650a = z11;
                    aVar.f4651b = j10;
                } else {
                    Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                    int i10 = Calendar.getInstance().get(11);
                    if (i10 < 6 || i10 >= 22) {
                        z11 = true;
                    }
                }
                z10 = z11;
            }
            return z10 ? 2 : 1;
        }

        @Override // b0.j.g
        public final void d() {
            j.this.d();
        }
    }

    public class i extends ContentFrameLayout {
        public i(w0.c cVar) {
            super(cVar);
        }

        @Override // android.view.ViewGroup, android.view.View
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return j.this.K(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                int x = (int) motionEvent.getX();
                int y7 = (int) motionEvent.getY();
                if (x < -5 || y7 < -5 || x > getWidth() + 5 || y7 > getHeight() + 5) {
                    j jVar = j.this;
                    jVar.I(jVar.P(0), true);
                    return true;
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.view.View
        public final void setBackgroundResource(int i10) {
            setBackgroundDrawable(s0.a.c(getContext(), i10));
        }
    }

    /* JADX INFO: renamed from: b0.j$j, reason: collision with other inner class name */
    public static final class C0037j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4596c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public i f4597e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public View f4598f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public View f4599g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public androidx.appcompat.view.menu.g f4600h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public androidx.appcompat.view.menu.f f4601i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public w0.c f4602j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f4603k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f4604l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f4605m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public boolean f4606n = false;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f4607o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public Bundle f4608p;

        public C0037j(int i10) {
            this.f4594a = i10;
        }
    }

    public final class k implements androidx.appcompat.view.menu.m.a {
        public k() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public final void b(androidx.appcompat.view.menu.g gVar, boolean z10) {
            C0037j c0037j;
            androidx.appcompat.view.menu.g gVarK = gVar.k();
            int i10 = 0;
            boolean z11 = gVarK != gVar;
            if (z11) {
                gVar = gVarK;
            }
            j jVar = j.this;
            C0037j[] c0037jArr = jVar.G;
            int length = c0037jArr != null ? c0037jArr.length : 0;
            while (true) {
                if (i10 < length) {
                    c0037j = c0037jArr[i10];
                    if (c0037j != null && c0037j.f4600h == gVar) {
                        break;
                    } else {
                        i10++;
                    }
                } else {
                    c0037j = null;
                    break;
                }
            }
            if (c0037j != null) {
                if (!z11) {
                    jVar.I(c0037j, z10);
                } else {
                    jVar.G(c0037j.f4594a, c0037j, gVarK);
                    jVar.I(c0037j, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.m.a
        public final boolean c(androidx.appcompat.view.menu.g gVar) {
            Window.Callback callbackQ;
            if (gVar != gVar.k()) {
                return true;
            }
            j jVar = j.this;
            if (!jVar.A || (callbackQ = jVar.Q()) == null || jVar.M) {
                return true;
            }
            callbackQ.onMenuOpened(108, gVar);
            return true;
        }
    }

    public j(Context context, Window window, b0.h hVar, Object obj) {
        t3.h<String, Integer> hVar2;
        Integer orDefault;
        b0.g gVar;
        this.N = -100;
        this.f4559e = context;
        this.f4565h = hVar;
        this.d = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (context instanceof b0.g) {
                        gVar = (b0.g) context;
                        break;
                    } else if (context instanceof ContextWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                gVar = null;
                break;
            }
            if (gVar != null) {
                this.N = gVar.getDelegate().h();
            }
        }
        if (this.N == -100 && (orDefault = (hVar2 = f4552h0).getOrDefault(this.d.getClass().getName(), null)) != null) {
            this.N = orDefault.intValue();
            hVar2.remove(this.d.getClass().getName());
        }
        if (window != null) {
            F(window);
        }
        androidx.appcompat.widget.g.d();
    }

    public static Configuration J(Context context, int i10, Configuration configuration) {
        int i11;
        if (i10 != 1) {
            i11 = i10 != 2 ? context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32;
        } else {
            i11 = 16;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i11 | (configuration2.uiMode & (-49));
        return configuration2;
    }

    @Override // b0.i
    public final void A(Toolbar toolbar) {
        Window window;
        Window.Callback callback;
        Object obj = this.d;
        if (obj instanceof Activity) {
            R();
            b0.a aVar = this.f4566i;
            if (aVar instanceof v) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f4567j = null;
            if (aVar != null) {
                aVar.h();
            }
            if (toolbar != null) {
                s sVar = new s(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : this.f4568k, this.f4563g);
                this.f4566i = sVar;
                window = this.f4561f;
                callback = sVar.f4634c;
            } else {
                this.f4566i = null;
                window = this.f4561f;
                callback = this.f4563g;
            }
            window.setCallback(callback);
            l();
        }
    }

    @Override // b0.i
    public final void B(int i10) {
        this.O = i10;
    }

    @Override // b0.i
    public final void C(CharSequence charSequence) {
        this.f4568k = charSequence;
        c0 c0Var = this.f4569l;
        if (c0Var != null) {
            c0Var.setWindowTitle(charSequence);
            return;
        }
        b0.a aVar = this.f4566i;
        if (aVar != null) {
            aVar.p(charSequence);
            return;
        }
        TextView textView = this.f4579w;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0144  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // b0.i
    public final w0.a D(w0.a.InterfaceC0213a interfaceC0213a) {
        w0.a aVarOnWindowStartingSupportActionMode;
        boolean z10;
        ViewGroup viewGroup;
        if (interfaceC0213a == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        w0.a aVar = this.f4572o;
        if (aVar != null) {
            aVar.c();
        }
        d dVar = new d(interfaceC0213a);
        R();
        b0.a aVar2 = this.f4566i;
        b0.h hVar = this.f4565h;
        if (aVar2 != null) {
            w0.a aVarR = aVar2.r(dVar);
            this.f4572o = aVarR;
            if (aVarR != null && hVar != null) {
                hVar.onSupportActionModeStarted(aVarR);
            }
        }
        if (this.f4572o == null) {
            n4.s sVar = this.f4576s;
            if (sVar != null) {
                sVar.b();
            }
            w0.a aVar3 = this.f4572o;
            if (aVar3 != null) {
                aVar3.c();
            }
            if (hVar == null || this.M) {
                aVarOnWindowStartingSupportActionMode = null;
            } else {
                try {
                    aVarOnWindowStartingSupportActionMode = hVar.onWindowStartingSupportActionMode(dVar);
                } catch (AbstractMethodError unused) {
                    aVarOnWindowStartingSupportActionMode = null;
                }
            }
            if (aVarOnWindowStartingSupportActionMode != null) {
                this.f4572o = aVarOnWindowStartingSupportActionMode;
            } else {
                if (this.f4573p == null) {
                    boolean z11 = this.D;
                    Context context = this.f4559e;
                    if (z11) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(alldocumentreader.office.viewer.filereader.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            w0.c cVar = new w0.c(context, 0);
                            cVar.getTheme().setTo(themeNewTheme);
                            context = cVar;
                        }
                        this.f4573p = new ActionBarContextView(context);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, alldocumentreader.office.viewer.filereader.R.attr.actionModePopupWindowStyle);
                        this.f4574q = popupWindow;
                        p4.f.b(popupWindow, 2);
                        this.f4574q.setContentView(this.f4573p);
                        this.f4574q.setWidth(-1);
                        context.getTheme().resolveAttribute(alldocumentreader.office.viewer.filereader.R.attr.actionBarSize, typedValue, true);
                        this.f4573p.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        this.f4574q.setHeight(-2);
                        this.f4575r = new m(this);
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) this.f4578v.findViewById(alldocumentreader.office.viewer.filereader.R.id.action_mode_bar_stub);
                        if (viewStubCompat != null) {
                            R();
                            b0.a aVar4 = this.f4566i;
                            Context contextE = aVar4 != null ? aVar4.e() : null;
                            if (contextE != null) {
                                context = contextE;
                            }
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                            this.f4573p = (ActionBarContextView) viewStubCompat.a();
                        }
                    }
                }
                if (this.f4573p != null) {
                    n4.s sVar2 = this.f4576s;
                    if (sVar2 != null) {
                        sVar2.b();
                    }
                    ActionBarContextView actionBarContextView = this.f4573p;
                    actionBarContextView.removeAllViews();
                    actionBarContextView.f1909l = null;
                    actionBarContextView.f2215c = null;
                    w0.d dVar2 = new w0.d(this.f4573p.getContext(), this.f4573p, dVar);
                    if (dVar.c(dVar2, dVar2.f17351h)) {
                        dVar2.i();
                        this.f4573p.f(dVar2);
                        this.f4572o = dVar2;
                        if (this.f4577u && (viewGroup = this.f4578v) != null) {
                            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
                            z10 = n4.n.f.c(viewGroup);
                        }
                        ActionBarContextView actionBarContextView2 = this.f4573p;
                        if (z10) {
                            actionBarContextView2.setAlpha(0.0f);
                            n4.s sVarA = n4.n.a(this.f4573p);
                            sVarA.a(1.0f);
                            this.f4576s = sVarA;
                            sVarA.d(new n(this));
                        } else {
                            actionBarContextView2.setAlpha(1.0f);
                            this.f4573p.setVisibility(0);
                            this.f4573p.sendAccessibilityEvent(32);
                            if (this.f4573p.getParent() instanceof View) {
                                View view = (View) this.f4573p.getParent();
                                WeakHashMap<View, n4.s> weakHashMap2 = n4.n.f14736a;
                                n4.n.g.c(view);
                            }
                        }
                        if (this.f4574q != null) {
                            this.f4561f.getDecorView().post(this.f4575r);
                        }
                    } else {
                        this.f4572o = null;
                    }
                }
            }
            w0.a aVar5 = this.f4572o;
            if (aVar5 != null && hVar != null) {
                hVar.onSupportActionModeStarted(aVar5);
            }
            this.f4572o = this.f4572o;
        }
        return this.f4572o;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00be  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean E(boolean z10) throws IllegalAccessException {
        boolean z11;
        Map map;
        Object obj;
        Object obj2;
        int i10;
        boolean z12 = false;
        if (this.M) {
            return false;
        }
        int i11 = this.N;
        if (i11 == -100) {
            i11 = b0.i.f4549a;
        }
        Context context = this.f4559e;
        int iS = S(context, i11);
        Object obj3 = null;
        Configuration configurationJ = J(context, iS, null);
        boolean z13 = this.X;
        boolean z14 = true;
        Object obj4 = this.d;
        if (z13 || !(obj4 instanceof Activity)) {
            this.X = true;
            z11 = this.P;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                z11 = false;
            } else {
                try {
                    int i12 = Build.VERSION.SDK_INT;
                    if (i12 >= 29) {
                        i10 = 269221888;
                    } else {
                        i10 = i12 >= 24 ? 786432 : 0;
                    }
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj4.getClass()), i10);
                    this.P = (activityInfo == null || (activityInfo.configChanges & 512) == 0) ? false : true;
                } catch (PackageManager.NameNotFoundException e4) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e4);
                    this.P = false;
                }
                this.X = true;
                z11 = this.P;
            }
        }
        int i13 = context.getResources().getConfiguration().uiMode & 48;
        int i14 = configurationJ.uiMode & 48;
        if (i13 != i14 && z10 && !z11 && this.J && ((f4554j0 || this.K) && (obj4 instanceof Activity))) {
            Activity activity = (Activity) obj4;
            if (!activity.isChild()) {
                int i15 = d4.c.f10169b;
                int i16 = Build.VERSION.SDK_INT;
                if (i16 >= 28) {
                    activity.recreate();
                } else if (i16 <= 23) {
                    new Handler(activity.getMainLooper()).post(new d4.b(activity));
                } else if (!d4.d.a(activity)) {
                    activity.recreate();
                }
                z12 = true;
            }
        }
        if (z12 || i13 == i14) {
            z14 = z12;
        } else {
            Resources resources = context.getResources();
            Configuration configuration = new Configuration(resources.getConfiguration());
            configuration.uiMode = (resources.getConfiguration().uiMode & (-49)) | i14;
            resources.updateConfiguration(configuration, null);
            int i17 = Build.VERSION.SDK_INT;
            if (i17 < 26 && i17 < 28) {
                if (i17 >= 24) {
                    if (!r.f4631h) {
                        try {
                            Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                            r.f4630g = declaredField;
                            declaredField.setAccessible(true);
                        } catch (NoSuchFieldException e10) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e10);
                        }
                        r.f4631h = true;
                    }
                    Field field = r.f4630g;
                    if (field != null) {
                        try {
                            obj2 = field.get(resources);
                        } catch (IllegalAccessException e11) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e11);
                            obj2 = null;
                        }
                        if (obj2 != null) {
                            if (!r.f4626b) {
                                try {
                                    Field declaredField2 = obj2.getClass().getDeclaredField("mDrawableCache");
                                    r.f4625a = declaredField2;
                                    declaredField2.setAccessible(true);
                                } catch (NoSuchFieldException e12) {
                                    Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e12);
                                }
                                r.f4626b = true;
                            }
                            Field field2 = r.f4625a;
                            if (field2 != null) {
                                try {
                                    obj3 = field2.get(obj2);
                                } catch (IllegalAccessException e13) {
                                    Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e13);
                                }
                            }
                            if (obj3 != null) {
                                r.a(obj3);
                            }
                        }
                    }
                } else if (i17 >= 23) {
                    if (!r.f4626b) {
                        try {
                            Field declaredField3 = Resources.class.getDeclaredField("mDrawableCache");
                            r.f4625a = declaredField3;
                            declaredField3.setAccessible(true);
                        } catch (NoSuchFieldException e14) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e14);
                        }
                        r.f4626b = true;
                    }
                    Field field3 = r.f4625a;
                    if (field3 != null) {
                        try {
                            obj = field3.get(resources);
                        } catch (IllegalAccessException e15) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e15);
                            obj = null;
                        }
                    } else {
                        obj = null;
                    }
                    if (obj != null) {
                        r.a(obj);
                    }
                } else {
                    if (!r.f4626b) {
                        try {
                            Field declaredField4 = Resources.class.getDeclaredField("mDrawableCache");
                            r.f4625a = declaredField4;
                            declaredField4.setAccessible(true);
                        } catch (NoSuchFieldException e16) {
                            Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", e16);
                        }
                        r.f4626b = true;
                    }
                    Field field4 = r.f4625a;
                    if (field4 != null) {
                        try {
                            map = (Map) field4.get(resources);
                        } catch (IllegalAccessException e17) {
                            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", e17);
                            map = null;
                        }
                        if (map != null) {
                            map.clear();
                        }
                    }
                }
            }
            int i18 = this.O;
            if (i18 != 0) {
                context.setTheme(i18);
                if (Build.VERSION.SDK_INT >= 23) {
                    context.getTheme().applyStyle(this.O, true);
                }
            }
            if (z11 && (obj4 instanceof Activity)) {
                Activity activity2 = (Activity) obj4;
                if (!(activity2 instanceof androidx.lifecycle.f) ? this.L : ((androidx.lifecycle.g) ((androidx.lifecycle.f) activity2).getLifecycle()).f3874b.isAtLeast(Lifecycle.State.STARTED)) {
                    activity2.onConfigurationChanged(configuration);
                }
            }
        }
        if (z14 && (obj4 instanceof b0.g)) {
            ((b0.g) obj4).onNightModeChanged(iS);
        }
        if (i11 == 0) {
            O(context).e();
        } else {
            h hVar = this.Y;
            if (hVar != null) {
                hVar.a();
            }
        }
        if (i11 == 3) {
            if (this.Z == null) {
                this.Z = new f(context);
            }
            this.Z.e();
        } else {
            f fVar = this.Z;
            if (fVar != null) {
                fVar.a();
            }
        }
        return z14;
    }

    public final void F(Window window) {
        int resourceId;
        Drawable drawableG;
        if (this.f4561f != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof e) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        e eVar = new e(callback);
        this.f4563g = eVar;
        window.setCallback(eVar);
        int[] iArr = f4553i0;
        Context context = this.f4559e;
        Drawable drawable = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, iArr);
        if (typedArrayObtainStyledAttributes.hasValue(0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) != 0) {
            androidx.appcompat.widget.g gVarA = androidx.appcompat.widget.g.a();
            synchronized (gVarA) {
                drawableG = gVarA.f2294a.g(context, resourceId, true);
            }
            drawable = drawableG;
        }
        if (drawable != null) {
            window.setBackgroundDrawable(drawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f4561f = window;
    }

    public final void G(int i10, C0037j c0037j, androidx.appcompat.view.menu.g gVar) {
        if (gVar == null) {
            if (c0037j == null && i10 >= 0) {
                C0037j[] c0037jArr = this.G;
                if (i10 < c0037jArr.length) {
                    c0037j = c0037jArr[i10];
                }
            }
            if (c0037j != null) {
                gVar = c0037j.f4600h;
            }
        }
        if ((c0037j == null || c0037j.f4605m) && !this.M) {
            this.f4563g.f17396a.onPanelClosed(i10, gVar);
        }
    }

    public final void H(androidx.appcompat.view.menu.g gVar) {
        if (this.F) {
            return;
        }
        this.F = true;
        this.f4569l.i();
        Window.Callback callbackQ = Q();
        if (callbackQ != null && !this.M) {
            callbackQ.onPanelClosed(108, gVar);
        }
        this.F = false;
    }

    public final void I(C0037j c0037j, boolean z10) {
        i iVar;
        c0 c0Var;
        if (z10 && c0037j.f4594a == 0 && (c0Var = this.f4569l) != null && c0Var.a()) {
            H(c0037j.f4600h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f4559e.getSystemService("window");
        if (windowManager != null && c0037j.f4605m && (iVar = c0037j.f4597e) != null) {
            windowManager.removeView(iVar);
            if (z10) {
                G(c0037j.f4594a, c0037j, null);
            }
        }
        c0037j.f4603k = false;
        c0037j.f4604l = false;
        c0037j.f4605m = false;
        c0037j.f4598f = null;
        c0037j.f4606n = true;
        if (this.H == c0037j) {
            this.H = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00cb  */
    public final boolean K(KeyEvent keyEvent) {
        View decorView;
        boolean z10;
        boolean zF;
        boolean zV;
        Object obj = this.d;
        if (((obj instanceof n4.d.a) || (obj instanceof p)) && (decorView = this.f4561f.getDecorView()) != null && n4.d.a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f4563g.f17396a.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyEvent.getAction() == 0) {
            if (keyCode == 4) {
                this.I = (keyEvent.getFlags() & 128) != 0;
            } else if (keyCode == 82) {
                if (keyEvent.getRepeatCount() != 0) {
                    return true;
                }
                C0037j c0037jP = P(0);
                if (c0037jP.f4605m) {
                    return true;
                }
                V(c0037jP, keyEvent);
                return true;
            }
        } else if (keyCode == 4) {
            boolean z11 = this.I;
            this.I = false;
            C0037j c0037jP2 = P(0);
            if (c0037jP2.f4605m) {
                if (z11) {
                    return true;
                }
                I(c0037jP2, true);
                return true;
            }
            w0.a aVar = this.f4572o;
            if (aVar != null) {
                aVar.c();
            } else {
                R();
                b0.a aVar2 = this.f4566i;
                z10 = aVar2 != null && aVar2.b();
                if (z10) {
                    return true;
                }
            }
            if (z10) {
                return true;
            }
        } else if (keyCode == 82) {
            if (this.f4572o != null) {
                return true;
            }
            C0037j c0037jP3 = P(0);
            c0 c0Var = this.f4569l;
            Context context = this.f4559e;
            if (c0Var == null || !c0Var.c() || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                boolean z12 = c0037jP3.f4605m;
                if (z12 || c0037jP3.f4604l) {
                    I(c0037jP3, true);
                    zF = z12;
                } else if (c0037jP3.f4603k) {
                    if (c0037jP3.f4607o) {
                        c0037jP3.f4603k = false;
                        zV = V(c0037jP3, keyEvent);
                    } else {
                        zV = true;
                    }
                    if (zV) {
                        T(c0037jP3, keyEvent);
                        zF = true;
                    } else {
                        zF = false;
                    }
                } else {
                    zF = false;
                }
            } else if (this.f4569l.a()) {
                zF = this.f4569l.f();
            } else if (this.M || !V(c0037jP3, keyEvent)) {
                zF = false;
            } else {
                zF = this.f4569l.g();
            }
            if (!zF) {
                return true;
            }
            AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return true;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
            return true;
        }
        return false;
    }

    public final void L(int i10) {
        C0037j c0037jP = P(i10);
        if (c0037jP.f4600h != null) {
            Bundle bundle = new Bundle();
            c0037jP.f4600h.u(bundle);
            if (bundle.size() > 0) {
                c0037jP.f4608p = bundle;
            }
            c0037jP.f4600h.y();
            c0037jP.f4600h.clear();
        }
        c0037jP.f4607o = true;
        c0037jP.f4606n = true;
        if ((i10 == 108 || i10 == 0) && this.f4569l != null) {
            C0037j c0037jP2 = P(0);
            c0037jP2.f4603k = false;
            V(c0037jP2, null);
        }
    }

    public final void M() {
        ViewGroup viewGroup;
        if (this.f4577u) {
            return;
        }
        int[] iArr = a0.b.f98k;
        Context context = this.f4559e;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(ShapeTypes.ACCENT_BORDER_CALLOUT_2)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(ShapeTypes.ELLIPSE_RIBBON, false)) {
            v(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(ShapeTypes.ACCENT_BORDER_CALLOUT_2, false)) {
            v(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(ShapeTypes.ACCENT_BORDER_CALLOUT_3, false)) {
            v(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(ShapeTypes.WEDGE_RECT_CALLOUT, false)) {
            v(10);
        }
        this.D = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        N();
        this.f4561f.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.E) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(this.C ? alldocumentreader.office.viewer.filereader.R.layout.abc_screen_simple_overlay_action_mode : alldocumentreader.office.viewer.filereader.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.D) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(alldocumentreader.office.viewer.filereader.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.B = false;
            this.A = false;
        } else if (this.A) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(alldocumentreader.office.viewer.filereader.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new w0.c(context, typedValue.resourceId) : context).inflate(alldocumentreader.office.viewer.filereader.R.layout.abc_screen_toolbar, (ViewGroup) null);
            c0 c0Var = (c0) viewGroup.findViewById(alldocumentreader.office.viewer.filereader.R.id.decor_content_parent);
            this.f4569l = c0Var;
            c0Var.setWindowCallback(Q());
            if (this.B) {
                this.f4569l.h(109);
            }
            if (this.f4580y) {
                this.f4569l.h(2);
            }
            if (this.f4581z) {
                this.f4569l.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.A + ", windowActionBarOverlay: " + this.B + ", android:windowIsFloating: " + this.D + ", windowActionModeOverlay: " + this.C + ", windowNoTitle: " + this.E + " }");
        }
        b0.k kVar = new b0.k(this);
        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
        n4.n.h.u(viewGroup, kVar);
        if (this.f4569l == null) {
            this.f4579w = (TextView) viewGroup.findViewById(alldocumentreader.office.viewer.filereader.R.id.title);
        }
        Method method = i1.f2327a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", new Class[0]);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, new Object[0]);
        } catch (IllegalAccessException e4) {
            e = e4;
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e10) {
            e = e10;
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(alldocumentreader.office.viewer.filereader.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f4561f.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f4561f.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new l(this));
        this.f4578v = viewGroup;
        Object obj = this.d;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f4568k;
        if (!TextUtils.isEmpty(title)) {
            c0 c0Var2 = this.f4569l;
            if (c0Var2 != null) {
                c0Var2.setWindowTitle(title);
            } else {
                b0.a aVar = this.f4566i;
                if (aVar != null) {
                    aVar.p(title);
                } else {
                    TextView textView = this.f4579w;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f4578v.findViewById(R.id.content);
        View decorView = this.f4561f.getDecorView();
        contentFrameLayout2.f2030g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap<View, n4.s> weakHashMap2 = n4.n.f14736a;
        if (n4.n.f.c(contentFrameLayout2)) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(ShapeTypes.RIBBON, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(ShapeTypes.RIBBON_2, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(ShapeTypes.CLOUD_CALLOUT)) {
            typedArrayObtainStyledAttributes2.getValue(ShapeTypes.CLOUD_CALLOUT, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(ShapeTypes.CLOUD)) {
            typedArrayObtainStyledAttributes2.getValue(ShapeTypes.CLOUD, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(ShapeTypes.WEDGE_ROUND_RECT_CALLOUT)) {
            typedArrayObtainStyledAttributes2.getValue(ShapeTypes.WEDGE_ROUND_RECT_CALLOUT, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(ShapeTypes.WEDGE_ELLIPSE_CALLOUT)) {
            typedArrayObtainStyledAttributes2.getValue(ShapeTypes.WEDGE_ELLIPSE_CALLOUT, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f4577u = true;
        C0037j c0037jP = P(0);
        if (this.M || c0037jP.f4600h != null) {
            return;
        }
        this.f4557b0 |= 4096;
        if (this.f4556a0) {
            return;
        }
        n4.n.c.m(this.f4561f.getDecorView(), this.c0);
        this.f4556a0 = true;
    }

    public final void N() {
        if (this.f4561f == null) {
            Object obj = this.d;
            if (obj instanceof Activity) {
                F(((Activity) obj).getWindow());
            }
        }
        if (this.f4561f == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    public final g O(Context context) {
        if (this.Y == null) {
            if (u.d == null) {
                Context applicationContext = context.getApplicationContext();
                u.d = new u(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.Y = new h(u.d);
        }
        return this.Y;
    }

    public final C0037j P(int i10) {
        C0037j[] c0037jArr = this.G;
        if (c0037jArr == null || c0037jArr.length <= i10) {
            C0037j[] c0037jArr2 = new C0037j[i10 + 1];
            if (c0037jArr != null) {
                System.arraycopy(c0037jArr, 0, c0037jArr2, 0, c0037jArr.length);
            }
            this.G = c0037jArr2;
            c0037jArr = c0037jArr2;
        }
        C0037j c0037j = c0037jArr[i10];
        if (c0037j != null) {
            return c0037j;
        }
        C0037j c0037j2 = new C0037j(i10);
        c0037jArr[i10] = c0037j2;
        return c0037j2;
    }

    public final Window.Callback Q() {
        return this.f4561f.getCallback();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
    public final void R() {
        v vVar;
        b0.a aVar;
        M();
        if (this.A && this.f4566i == null) {
            Object obj = this.d;
            if (!(obj instanceof Activity)) {
                if (obj instanceof Dialog) {
                    vVar = new v((Dialog) obj);
                }
                aVar = this.f4566i;
                if (aVar != null) {
                    aVar.m(this.f4558d0);
                }
            }
            vVar = new v(this.B, (Activity) obj);
            this.f4566i = vVar;
            aVar = this.f4566i;
            if (aVar != null) {
                aVar.m(this.f4558d0);
            }
        }
    }

    public final int S(Context context, int i10) {
        g gVarO;
        if (i10 == -100) {
            return -1;
        }
        if (i10 != -1) {
            if (i10 != 0) {
                if (i10 != 1 && i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                    }
                    if (this.Z == null) {
                        this.Z = new f(context);
                    }
                    gVarO = this.Z;
                }
            } else {
                if (Build.VERSION.SDK_INT >= 23 && ((UiModeManager) context.getApplicationContext().getSystemService(UiModeManager.class)).getNightMode() == 0) {
                    return -1;
                }
                gVarO = O(context);
            }
            return gVarO.c();
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0181  */
    /* JADX WARN: Code duplicated, block: B:103:0x0197  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:83:0x0154  */
    /* JADX WARN: Code duplicated, block: B:86:0x0159  */
    /* JADX WARN: Code duplicated, block: B:89:0x015e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0164  */
    /* JADX WARN: Code duplicated, block: B:95:0x0175  */
    /* JADX WARN: Code duplicated, block: B:98:0x0179  */
    public final void T(C0037j c0037j, KeyEvent keyEvent) {
        boolean z10;
        boolean z11;
        ViewGroup.LayoutParams layoutParams;
        ViewParent parent;
        androidx.appcompat.view.menu.f fVar;
        int i10;
        ViewGroup.LayoutParams layoutParams2;
        if (c0037j.f4605m || this.M) {
            return;
        }
        Context context = this.f4559e;
        int i11 = c0037j.f4594a;
        if (i11 == 0) {
            if ((context.getResources().getConfiguration().screenLayout & 15) == 4) {
                return;
            }
        }
        Window.Callback callbackQ = Q();
        if (callbackQ != null && !callbackQ.onMenuOpened(i11, c0037j.f4600h)) {
            I(c0037j, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null && V(c0037j, keyEvent)) {
            i iVar = c0037j.f4597e;
            if (iVar != null && !c0037j.f4606n) {
                View view = c0037j.f4599g;
                if (view != null && (layoutParams2 = view.getLayoutParams()) != null && layoutParams2.width == -1) {
                    i10 = -1;
                }
                c0037j.f4604l = false;
                WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams(i10, -2, 0, 0, 1002, 8519680, -3);
                layoutParams3.gravity = c0037j.f4596c;
                layoutParams3.windowAnimations = c0037j.d;
                windowManager.addView(c0037j.f4597e, layoutParams3);
                c0037j.f4605m = true;
            }
            if (iVar == null) {
                R();
                b0.a aVar = this.f4566i;
                Context contextE = aVar != null ? aVar.e() : null;
                if (contextE != null) {
                    context = contextE;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(context.getTheme());
                themeNewTheme.resolveAttribute(alldocumentreader.office.viewer.filereader.R.attr.actionBarPopupTheme, typedValue, true);
                int i12 = typedValue.resourceId;
                if (i12 != 0) {
                    themeNewTheme.applyStyle(i12, true);
                }
                themeNewTheme.resolveAttribute(alldocumentreader.office.viewer.filereader.R.attr.panelMenuListTheme, typedValue, true);
                int i13 = typedValue.resourceId;
                if (i13 == 0) {
                    i13 = alldocumentreader.office.viewer.filereader.R.style.Theme_AppCompat_CompactMenu;
                }
                themeNewTheme.applyStyle(i13, true);
                w0.c cVar = new w0.c(context, 0);
                cVar.getTheme().setTo(themeNewTheme);
                c0037j.f4602j = cVar;
                TypedArray typedArrayObtainStyledAttributes = cVar.obtainStyledAttributes(a0.b.f98k);
                c0037j.f4595b = typedArrayObtainStyledAttributes.getResourceId(84, 0);
                c0037j.d = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                typedArrayObtainStyledAttributes.recycle();
                c0037j.f4597e = new i(c0037j.f4602j);
                c0037j.f4596c = 81;
            } else if (c0037j.f4606n && iVar.getChildCount() > 0) {
                c0037j.f4597e.removeAllViews();
            }
            View view2 = c0037j.f4599g;
            if (view2 == null) {
                if (c0037j.f4600h != null) {
                    if (this.f4571n == null) {
                        this.f4571n = new k();
                    }
                    k kVar = this.f4571n;
                    if (c0037j.f4601i == null) {
                        androidx.appcompat.view.menu.f fVar2 = new androidx.appcompat.view.menu.f(c0037j.f4602j);
                        c0037j.f4601i = fVar2;
                        fVar2.f1801e = kVar;
                        androidx.appcompat.view.menu.g gVar = c0037j.f4600h;
                        gVar.b(fVar2, gVar.f1806a);
                    }
                    androidx.appcompat.view.menu.f fVar3 = c0037j.f4601i;
                    i iVar2 = c0037j.f4597e;
                    if (fVar3.d == null) {
                        fVar3.d = (ExpandedMenuView) fVar3.f1799b.inflate(alldocumentreader.office.viewer.filereader.R.layout.abc_expanded_menu_layout, (ViewGroup) iVar2, false);
                        if (fVar3.f1802f == null) {
                            fVar3.f1802f = fVar3.new a();
                        }
                        fVar3.d.setAdapter((ListAdapter) fVar3.f1802f);
                        fVar3.d.setOnItemClickListener(fVar3);
                    }
                    ExpandedMenuView expandedMenuView = fVar3.d;
                    c0037j.f4598f = expandedMenuView;
                    if (expandedMenuView != null) {
                    }
                    if (z10) {
                        if (c0037j.f4598f != null) {
                            if (c0037j.f4599g == null) {
                                fVar = c0037j.f4601i;
                                if (fVar.f1802f == null) {
                                    fVar.f1802f = fVar.new a();
                                }
                                if (fVar.f1802f.getCount() <= 0) {
                                    z11 = false;
                                }
                            }
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            layoutParams = c0037j.f4598f.getLayoutParams();
                            if (layoutParams == null) {
                                layoutParams = new ViewGroup.LayoutParams(-2, -2);
                            }
                            c0037j.f4597e.setBackgroundResource(c0037j.f4595b);
                            parent = c0037j.f4598f.getParent();
                            if (parent instanceof ViewGroup) {
                                ((ViewGroup) parent).removeView(c0037j.f4598f);
                            }
                            c0037j.f4597e.addView(c0037j.f4598f, layoutParams);
                            if (!c0037j.f4598f.hasFocus()) {
                                c0037j.f4598f.requestFocus();
                            }
                        }
                    }
                    c0037j.f4606n = true;
                    return;
                }
                z10 = false;
                if (z10) {
                    if (c0037j.f4598f != null) {
                        if (c0037j.f4599g == null) {
                            fVar = c0037j.f4601i;
                            if (fVar.f1802f == null) {
                                fVar.f1802f = fVar.new a();
                            }
                            if (fVar.f1802f.getCount() <= 0) {
                                z11 = false;
                            }
                        }
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        layoutParams = c0037j.f4598f.getLayoutParams();
                        if (layoutParams == null) {
                            layoutParams = new ViewGroup.LayoutParams(-2, -2);
                        }
                        c0037j.f4597e.setBackgroundResource(c0037j.f4595b);
                        parent = c0037j.f4598f.getParent();
                        if (parent instanceof ViewGroup) {
                            ((ViewGroup) parent).removeView(c0037j.f4598f);
                        }
                        c0037j.f4597e.addView(c0037j.f4598f, layoutParams);
                        if (!c0037j.f4598f.hasFocus()) {
                            c0037j.f4598f.requestFocus();
                        }
                    }
                }
                c0037j.f4606n = true;
                return;
            }
            c0037j.f4598f = view2;
            z10 = true;
            if (z10) {
                if (c0037j.f4598f != null) {
                    if (c0037j.f4599g == null) {
                        fVar = c0037j.f4601i;
                        if (fVar.f1802f == null) {
                            fVar.f1802f = fVar.new a();
                        }
                        if (fVar.f1802f.getCount() <= 0) {
                            z11 = false;
                        }
                    }
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    layoutParams = c0037j.f4598f.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ViewGroup.LayoutParams(-2, -2);
                    }
                    c0037j.f4597e.setBackgroundResource(c0037j.f4595b);
                    parent = c0037j.f4598f.getParent();
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(c0037j.f4598f);
                    }
                    c0037j.f4597e.addView(c0037j.f4598f, layoutParams);
                    if (!c0037j.f4598f.hasFocus()) {
                        c0037j.f4598f.requestFocus();
                    }
                }
            }
            c0037j.f4606n = true;
            return;
            i10 = -2;
            c0037j.f4604l = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i10, -2, 0, 0, 1002, 8519680, -3);
            layoutParams4.gravity = c0037j.f4596c;
            layoutParams4.windowAnimations = c0037j.d;
            windowManager.addView(c0037j.f4597e, layoutParams4);
            c0037j.f4605m = true;
        }
    }

    public final boolean U(C0037j c0037j, int i10, KeyEvent keyEvent) {
        androidx.appcompat.view.menu.g gVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((c0037j.f4603k || V(c0037j, keyEvent)) && (gVar = c0037j.f4600h) != null) {
            return gVar.performShortcut(i10, keyEvent, 1);
        }
        return false;
    }

    public final boolean V(C0037j c0037j, KeyEvent keyEvent) {
        c0 c0Var;
        c0 c0Var2;
        Resources.Theme themeNewTheme;
        c0 c0Var3;
        c0 c0Var4;
        if (this.M) {
            return false;
        }
        if (c0037j.f4603k) {
            return true;
        }
        C0037j c0037j2 = this.H;
        if (c0037j2 != null && c0037j2 != c0037j) {
            I(c0037j2, false);
        }
        Window.Callback callbackQ = Q();
        int i10 = c0037j.f4594a;
        if (callbackQ != null) {
            c0037j.f4599g = callbackQ.onCreatePanelView(i10);
        }
        boolean z10 = i10 == 0 || i10 == 108;
        if (z10 && (c0Var4 = this.f4569l) != null) {
            c0Var4.b();
        }
        if (c0037j.f4599g == null && (!z10 || !(this.f4566i instanceof s))) {
            androidx.appcompat.view.menu.g gVar = c0037j.f4600h;
            if (gVar == null || c0037j.f4607o) {
                if (gVar == null) {
                    Context context = this.f4559e;
                    if ((i10 == 0 || i10 == 108) && this.f4569l != null) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(alldocumentreader.office.viewer.filereader.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            themeNewTheme.resolveAttribute(alldocumentreader.office.viewer.filereader.R.attr.actionBarWidgetTheme, typedValue, true);
                        } else {
                            theme.resolveAttribute(alldocumentreader.office.viewer.filereader.R.attr.actionBarWidgetTheme, typedValue, true);
                            themeNewTheme = null;
                        }
                        if (typedValue.resourceId != 0) {
                            if (themeNewTheme == null) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                            }
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                        }
                        if (themeNewTheme != null) {
                            w0.c cVar = new w0.c(context, 0);
                            cVar.getTheme().setTo(themeNewTheme);
                            context = cVar;
                        }
                    }
                    androidx.appcompat.view.menu.g gVar2 = new androidx.appcompat.view.menu.g(context);
                    gVar2.f1809e = this;
                    androidx.appcompat.view.menu.g gVar3 = c0037j.f4600h;
                    if (gVar2 != gVar3) {
                        if (gVar3 != null) {
                            gVar3.r(c0037j.f4601i);
                        }
                        c0037j.f4600h = gVar2;
                        androidx.appcompat.view.menu.f fVar = c0037j.f4601i;
                        if (fVar != null) {
                            gVar2.b(fVar, gVar2.f1806a);
                        }
                    }
                    if (c0037j.f4600h == null) {
                        return false;
                    }
                }
                if (z10 && (c0Var2 = this.f4569l) != null) {
                    if (this.f4570m == null) {
                        this.f4570m = new c();
                    }
                    c0Var2.d(c0037j.f4600h, this.f4570m);
                }
                c0037j.f4600h.y();
                if (!callbackQ.onCreatePanelMenu(i10, c0037j.f4600h)) {
                    androidx.appcompat.view.menu.g gVar4 = c0037j.f4600h;
                    if (gVar4 != null) {
                        if (gVar4 != null) {
                            gVar4.r(c0037j.f4601i);
                        }
                        c0037j.f4600h = null;
                    }
                    if (z10 && (c0Var = this.f4569l) != null) {
                        c0Var.d(null, this.f4570m);
                    }
                    return false;
                }
                c0037j.f4607o = false;
            }
            c0037j.f4600h.y();
            Bundle bundle = c0037j.f4608p;
            if (bundle != null) {
                c0037j.f4600h.s(bundle);
                c0037j.f4608p = null;
            }
            if (!callbackQ.onPreparePanel(0, c0037j.f4599g, c0037j.f4600h)) {
                if (z10 && (c0Var3 = this.f4569l) != null) {
                    c0Var3.d(null, this.f4570m);
                }
                c0037j.f4600h.x();
                return false;
            }
            c0037j.f4600h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
            c0037j.f4600h.x();
        }
        c0037j.f4603k = true;
        c0037j.f4604l = false;
        this.H = c0037j;
        return true;
    }

    public final void W() {
        if (this.f4577u) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0028  */
    @Override // androidx.appcompat.view.menu.g.a
    public final boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        C0037j c0037j;
        Window.Callback callbackQ = Q();
        if (callbackQ != null && !this.M) {
            androidx.appcompat.view.menu.g gVarK = gVar.k();
            C0037j[] c0037jArr = this.G;
            int length = c0037jArr != null ? c0037jArr.length : 0;
            for (int i10 = 0; i10 < length; i10++) {
                c0037j = c0037jArr[i10];
                if (c0037j != null && c0037j.f4600h == gVarK) {
                    if (c0037j != null) {
                        return callbackQ.onMenuItemSelected(c0037j.f4594a, menuItem);
                    }
                }
            }
            c0037j = null;
            if (c0037j != null) {
                return callbackQ.onMenuItemSelected(c0037j.f4594a, menuItem);
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.g.a
    public final void b(androidx.appcompat.view.menu.g gVar) {
        c0 c0Var = this.f4569l;
        if (c0Var == null || !c0Var.c() || (ViewConfiguration.get(this.f4559e).hasPermanentMenuKey() && !this.f4569l.e())) {
            C0037j c0037jP = P(0);
            c0037jP.f4606n = true;
            I(c0037jP, false);
            T(c0037jP, null);
            return;
        }
        Window.Callback callbackQ = Q();
        if (this.f4569l.a()) {
            this.f4569l.f();
            if (this.M) {
                return;
            }
            callbackQ.onPanelClosed(108, P(0).f4600h);
            return;
        }
        if (callbackQ == null || this.M) {
            return;
        }
        if (this.f4556a0 && (1 & this.f4557b0) != 0) {
            View decorView = this.f4561f.getDecorView();
            a aVar = this.c0;
            decorView.removeCallbacks(aVar);
            aVar.run();
        }
        C0037j c0037jP2 = P(0);
        androidx.appcompat.view.menu.g gVar2 = c0037jP2.f4600h;
        if (gVar2 == null || c0037jP2.f4607o || !callbackQ.onPreparePanel(0, c0037jP2.f4599g, gVar2)) {
            return;
        }
        callbackQ.onMenuOpened(108, c0037jP2.f4600h);
        this.f4569l.g();
    }

    @Override // b0.i
    public final void c(View view, ViewGroup.LayoutParams layoutParams) {
        M();
        ((ViewGroup) this.f4578v.findViewById(R.id.content)).addView(view, layoutParams);
        this.f4563g.f17396a.onContentChanged();
    }

    @Override // b0.i
    public final boolean d() {
        return E(true);
    }

    @Override // b0.i
    public final Context e(Context context) {
        Configuration configuration;
        boolean z10;
        this.J = true;
        int i10 = this.N;
        if (i10 == -100) {
            i10 = b0.i.f4549a;
        }
        int iS = S(context, i10);
        if (f4555k0 && (context instanceof ContextThemeWrapper)) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(J(context, iS, null));
                return context;
            } catch (IllegalStateException unused) {
            }
        }
        if (context instanceof w0.c) {
            try {
                ((w0.c) context).a(J(context, iS, null));
                return context;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f4554j0) {
            return context;
        }
        try {
            Configuration configuration2 = context.getPackageManager().getResourcesForApplication(context.getApplicationInfo()).getConfiguration();
            Configuration configuration3 = context.getResources().getConfiguration();
            if (configuration2.equals(configuration3)) {
                configuration = null;
            } else {
                configuration = new Configuration();
                configuration.fontScale = 0.0f;
                if (configuration3 != null && configuration2.diff(configuration3) != 0) {
                    float f10 = configuration2.fontScale;
                    float f11 = configuration3.fontScale;
                    if (f10 != f11) {
                        configuration.fontScale = f11;
                    }
                    int i11 = configuration2.mcc;
                    int i12 = configuration3.mcc;
                    if (i11 != i12) {
                        configuration.mcc = i12;
                    }
                    int i13 = configuration2.mnc;
                    int i14 = configuration3.mnc;
                    if (i13 != i14) {
                        configuration.mnc = i14;
                    }
                    int i15 = Build.VERSION.SDK_INT;
                    if (i15 >= 24) {
                        LocaleList locales = configuration2.getLocales();
                        LocaleList locales2 = configuration3.getLocales();
                        if (!locales.equals(locales2)) {
                            configuration.setLocales(locales2);
                            configuration.locale = configuration3.locale;
                        }
                    } else if (!Objects.equals(configuration2.locale, configuration3.locale)) {
                        configuration.locale = configuration3.locale;
                    }
                    int i16 = configuration2.touchscreen;
                    int i17 = configuration3.touchscreen;
                    if (i16 != i17) {
                        configuration.touchscreen = i17;
                    }
                    int i18 = configuration2.keyboard;
                    int i19 = configuration3.keyboard;
                    if (i18 != i19) {
                        configuration.keyboard = i19;
                    }
                    int i20 = configuration2.keyboardHidden;
                    int i21 = configuration3.keyboardHidden;
                    if (i20 != i21) {
                        configuration.keyboardHidden = i21;
                    }
                    int i22 = configuration2.navigation;
                    int i23 = configuration3.navigation;
                    if (i22 != i23) {
                        configuration.navigation = i23;
                    }
                    int i24 = configuration2.navigationHidden;
                    int i25 = configuration3.navigationHidden;
                    if (i24 != i25) {
                        configuration.navigationHidden = i25;
                    }
                    int i26 = configuration2.orientation;
                    int i27 = configuration3.orientation;
                    if (i26 != i27) {
                        configuration.orientation = i27;
                    }
                    int i28 = configuration2.screenLayout & 15;
                    int i29 = configuration3.screenLayout & 15;
                    if (i28 != i29) {
                        configuration.screenLayout |= i29;
                    }
                    int i30 = configuration2.screenLayout & 192;
                    int i31 = configuration3.screenLayout & 192;
                    if (i30 != i31) {
                        configuration.screenLayout |= i31;
                    }
                    int i32 = configuration2.screenLayout & 48;
                    int i33 = configuration3.screenLayout & 48;
                    if (i32 != i33) {
                        configuration.screenLayout |= i33;
                    }
                    int i34 = configuration2.screenLayout & 768;
                    int i35 = configuration3.screenLayout & 768;
                    if (i34 != i35) {
                        configuration.screenLayout |= i35;
                    }
                    if (i15 >= 26) {
                        if ((configuration2.colorMode & 3) != (configuration3.colorMode & 3)) {
                            configuration.colorMode |= configuration3.colorMode & 3;
                        }
                        if ((configuration2.colorMode & 12) != (configuration3.colorMode & 12)) {
                            configuration.colorMode |= configuration3.colorMode & 12;
                        }
                    }
                    int i36 = configuration2.uiMode & 15;
                    int i37 = configuration3.uiMode & 15;
                    if (i36 != i37) {
                        configuration.uiMode |= i37;
                    }
                    int i38 = configuration2.uiMode & 48;
                    int i39 = configuration3.uiMode & 48;
                    if (i38 != i39) {
                        configuration.uiMode |= i39;
                    }
                    int i40 = configuration2.screenWidthDp;
                    int i41 = configuration3.screenWidthDp;
                    if (i40 != i41) {
                        configuration.screenWidthDp = i41;
                    }
                    int i42 = configuration2.screenHeightDp;
                    int i43 = configuration3.screenHeightDp;
                    if (i42 != i43) {
                        configuration.screenHeightDp = i43;
                    }
                    int i44 = configuration2.smallestScreenWidthDp;
                    int i45 = configuration3.smallestScreenWidthDp;
                    if (i44 != i45) {
                        configuration.smallestScreenWidthDp = i45;
                    }
                    int i46 = configuration2.densityDpi;
                    int i47 = configuration3.densityDpi;
                    if (i46 != i47) {
                        configuration.densityDpi = i47;
                    }
                }
            }
            Configuration configurationJ = J(context, iS, configuration);
            w0.c cVar = new w0.c(context, alldocumentreader.office.viewer.filereader.R.style.Theme_AppCompat_Empty);
            cVar.a(configurationJ);
            try {
                z10 = context.getTheme() != null;
            } catch (NullPointerException unused3) {
            }
            if (z10) {
                Resources.Theme theme = cVar.getTheme();
                int i48 = Build.VERSION.SDK_INT;
                if (i48 >= 29) {
                    theme.rebase();
                } else if (i48 >= 23) {
                    synchronized (f4.i.f11039a) {
                        if (!f4.i.f11041c) {
                            try {
                                Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);
                                f4.i.f11040b = declaredMethod;
                                declaredMethod.setAccessible(true);
                            } catch (NoSuchMethodException e4) {
                                Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e4);
                            }
                            f4.i.f11041c = true;
                        }
                        Method method = f4.i.f11040b;
                        if (method != null) {
                            try {
                                method.invoke(theme, new Object[0]);
                            } catch (IllegalAccessException | InvocationTargetException e10) {
                                Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e10);
                                f4.i.f11040b = null;
                            }
                        }
                    }
                }
            }
            return cVar;
        } catch (PackageManager.NameNotFoundException e11) {
            throw new RuntimeException("Application failed to obtain resources from itself", e11);
        }
    }

    @Override // b0.i
    public final <T extends View> T f(int i10) {
        M();
        return (T) this.f4561f.findViewById(i10);
    }

    @Override // b0.i
    public final b g() {
        return new b();
    }

    @Override // b0.i
    public final int h() {
        return this.N;
    }

    @Override // b0.i
    public final MenuInflater i() {
        if (this.f4567j == null) {
            R();
            b0.a aVar = this.f4566i;
            this.f4567j = new w0.f(aVar != null ? aVar.e() : this.f4559e);
        }
        return this.f4567j;
    }

    @Override // b0.i
    public final b0.a j() {
        R();
        return this.f4566i;
    }

    @Override // b0.i
    public final void k() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f4559e);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof j) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // b0.i
    public final void l() {
        R();
        b0.a aVar = this.f4566i;
        if (aVar == null || !aVar.f()) {
            this.f4557b0 |= 1;
            if (this.f4556a0) {
                return;
            }
            View decorView = this.f4561f.getDecorView();
            WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
            n4.n.c.m(decorView, this.c0);
            this.f4556a0 = true;
        }
    }

    @Override // b0.i
    public final void m(Configuration configuration) throws IllegalAccessException {
        if (this.A && this.f4577u) {
            R();
            b0.a aVar = this.f4566i;
            if (aVar != null) {
                aVar.g();
            }
        }
        androidx.appcompat.widget.g gVarA = androidx.appcompat.widget.g.a();
        Context context = this.f4559e;
        synchronized (gVarA) {
            gVarA.f2294a.j(context);
        }
        E(false);
    }

    @Override // b0.i
    public final void n() throws IllegalAccessException {
        String strB;
        this.J = true;
        E(false);
        N();
        Object obj = this.d;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strB = d4.h.b(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e4) {
                    throw new IllegalArgumentException(e4);
                }
            } catch (IllegalArgumentException unused) {
                strB = null;
            }
            if (strB != null) {
                b0.a aVar = this.f4566i;
                if (aVar == null) {
                    this.f4558d0 = true;
                } else {
                    aVar.m(true);
                }
            }
            synchronized (b0.i.f4551c) {
                b0.i.u(this);
                b0.i.f4550b.add(new WeakReference<>(this));
            }
        }
        this.K = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    @Override // b0.i
    public final void o() {
        if (this.d instanceof Activity) {
            synchronized (b0.i.f4551c) {
                b0.i.u(this);
            }
        }
        if (this.f4556a0) {
            this.f4561f.getDecorView().removeCallbacks(this.c0);
        }
        this.L = false;
        this.M = true;
        if (this.N != -100) {
            Object obj = this.d;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                f4552h0.put(this.d.getClass().getName(), Integer.valueOf(this.N));
            } else {
                f4552h0.remove(this.d.getClass().getName());
            }
        } else {
            f4552h0.remove(this.d.getClass().getName());
        }
        b0.a aVar = this.f4566i;
        if (aVar != null) {
            aVar.h();
        }
        h hVar = this.Y;
        if (hVar != null) {
            hVar.a();
        }
        f fVar = this.Z;
        if (fVar != null) {
            fVar.a();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:104:0x01bd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:107:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:110:0x01db  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e0 A[Catch: all -> 0x0200, Exception -> 0x0206, TRY_LEAVE, TryCatch #3 {Exception -> 0x0206, all -> 0x0200, blocks: (B:108:0x01cf, B:111:0x01dc, B:113:0x01e0, B:118:0x01f6), top: B:138:0x01cf }] */
    /* JADX WARN: Code duplicated, block: B:116:0x01ee A[LOOP:0: B:111:0x01dc->B:116:0x01ee, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x01f6 A[Catch: all -> 0x0200, Exception -> 0x0206, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0206, all -> 0x0200, blocks: (B:108:0x01cf, B:111:0x01dc, B:113:0x01e0, B:118:0x01f6), top: B:138:0x01cf }] */
    /* JADX WARN: Code duplicated, block: B:126:0x020d  */
    /* JADX WARN: Code duplicated, block: B:128:0x0215  */
    /* JADX WARN: Code duplicated, block: B:131:0x021e  */
    /* JADX WARN: Code duplicated, block: B:133:0x022a  */
    /* JADX WARN: Code duplicated, block: B:139:0x01f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x013b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0183  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:98:0x0183, please report this as an issue */
    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View appCompatRatingBar;
        Context context2;
        String string;
        Object[] objArr;
        int i10;
        String[] strArr;
        View viewF;
        q qVar;
        if (this.f4564g0 == null) {
            String string2 = this.f4559e.obtainStyledAttributes(a0.b.f98k).getString(ShapeTypes.ACCENT_BORDER_CALLOUT_1);
            if (string2 == null) {
                qVar = new q();
            } else {
                try {
                    this.f4564g0 = (q) Class.forName(string2).getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                } catch (Throwable th2) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string2 + ". Falling back to default.", th2);
                    qVar = new q();
                    this.f4564g0 = qVar;
                }
            }
            this.f4564g0 = qVar;
        }
        q qVar2 = this.f4564g0;
        int i11 = h1.f2326a;
        qVar2.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a0.b.A, 0, 0);
        byte b10 = 4;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        Context cVar = (resourceId == 0 || ((context instanceof w0.c) && ((w0.c) context).f17343a == resourceId)) ? context : new w0.c(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                if (!str.equals("RatingBar")) {
                    b10 = -1;
                } else {
                    b10 = 0;
                }
                break;
            case -1455429095:
                if (!str.equals("CheckedTextView")) {
                    b10 = -1;
                } else {
                    b10 = 1;
                }
                break;
            case -1346021293:
                if (!str.equals("MultiAutoCompleteTextView")) {
                    b10 = -1;
                } else {
                    b10 = 2;
                }
                break;
            case -938935918:
                if (!str.equals("TextView")) {
                    b10 = -1;
                } else {
                    b10 = 3;
                }
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b10 = -1;
                }
                break;
            case -658531749:
                if (!str.equals("SeekBar")) {
                    b10 = -1;
                } else {
                    b10 = 5;
                }
                break;
            case -339785223:
                if (!str.equals("Spinner")) {
                    b10 = -1;
                } else {
                    b10 = 6;
                }
                break;
            case 776382189:
                if (!str.equals("RadioButton")) {
                    b10 = -1;
                } else {
                    b10 = 7;
                }
                break;
            case 799298502:
                if (!str.equals("ToggleButton")) {
                    b10 = -1;
                } else {
                    b10 = 8;
                }
                break;
            case 1125864064:
                if (!str.equals("ImageView")) {
                    b10 = -1;
                } else {
                    b10 = 9;
                }
                break;
            case 1413872058:
                if (!str.equals("AutoCompleteTextView")) {
                    b10 = -1;
                } else {
                    b10 = 10;
                }
                break;
            case 1601505219:
                if (!str.equals("CheckBox")) {
                    b10 = -1;
                } else {
                    b10 = 11;
                }
                break;
            case 1666676343:
                if (!str.equals("EditText")) {
                    b10 = -1;
                } else {
                    b10 = 12;
                }
                break;
            case 2001146706:
                if (!str.equals("Button")) {
                    b10 = -1;
                } else {
                    b10 = 13;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        View view2 = null;
        switch (b10) {
            case 0:
                appCompatRatingBar = new AppCompatRatingBar(cVar, attributeSet);
                if (appCompatRatingBar == null && context != cVar) {
                    objArr = qVar2.f4621a;
                    if (str.equals("view")) {
                        str = attributeSet.getAttributeValue(null, "class");
                    }
                    try {
                        objArr[0] = cVar;
                        objArr[1] = attributeSet;
                        if (-1 == str.indexOf(46)) {
                            i10 = 0;
                            while (true) {
                                strArr = q.d;
                                if (i10 < 3) {
                                    viewF = qVar2.f(cVar, str, strArr[i10]);
                                    if (viewF != null) {
                                        objArr[0] = null;
                                        objArr[1] = null;
                                        view2 = viewF;
                                    } else {
                                        i10++;
                                    }
                                } else {
                                    objArr[0] = null;
                                    objArr[1] = null;
                                }
                            }
                        } else {
                            View viewF2 = qVar2.f(cVar, str, null);
                            objArr[0] = null;
                            objArr[1] = null;
                            view2 = viewF2;
                        }
                    } catch (Exception unused) {
                        objArr[0] = null;
                        objArr[1] = null;
                    } catch (Throwable th3) {
                        objArr[0] = null;
                        objArr[1] = null;
                        throw th3;
                    }
                    appCompatRatingBar = view2;
                }
                if (appCompatRatingBar != null) {
                    context2 = appCompatRatingBar.getContext();
                    if (context2 instanceof ContextWrapper) {
                        WeakHashMap<View, n4.s> weakHashMap = n4.n.f14736a;
                        if (n4.n.b.a(appCompatRatingBar)) {
                            TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, q.f4619c);
                            string = typedArrayObtainStyledAttributes2.getString(0);
                            if (string != null) {
                                appCompatRatingBar.setOnClickListener(new q.a(appCompatRatingBar, string));
                            }
                            typedArrayObtainStyledAttributes2.recycle();
                        }
                    }
                }
                return appCompatRatingBar;
            case 1:
                appCompatRatingBar = new AppCompatCheckedTextView(cVar, attributeSet);
                if (appCompatRatingBar == null) {
                    objArr = qVar2.f4621a;
                    if (str.equals("view")) {
                        str = attributeSet.getAttributeValue(null, "class");
                    }
                    objArr[0] = cVar;
                    objArr[1] = attributeSet;
                    if (-1 == str.indexOf(46)) {
                        i10 = 0;
                        while (true) {
                            strArr = q.d;
                            if (i10 < 3) {
                                viewF = qVar2.f(cVar, str, strArr[i10]);
                                if (viewF != null) {
                                    objArr[0] = null;
                                    objArr[1] = null;
                                    view2 = viewF;
                                } else {
                                    i10++;
                                }
                            } else {
                                objArr[0] = null;
                                objArr[1] = null;
                            }
                        }
                    } else {
                        View viewF3 = qVar2.f(cVar, str, null);
                        objArr[0] = null;
                        objArr[1] = null;
                        view2 = viewF3;
                    }
                    appCompatRatingBar = view2;
                }
                if (appCompatRatingBar != null) {
                    context2 = appCompatRatingBar.getContext();
                    if (context2 instanceof ContextWrapper) {
                        WeakHashMap<View, n4.s> weakHashMap2 = n4.n.f14736a;
                        if (n4.n.b.a(appCompatRatingBar)) {
                            TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, q.f4619c);
                            string = typedArrayObtainStyledAttributes3.getString(0);
                            if (string != null) {
                                appCompatRatingBar.setOnClickListener(new q.a(appCompatRatingBar, string));
                            }
                            typedArrayObtainStyledAttributes3.recycle();
                        }
                    }
                }
                return appCompatRatingBar;
            case 2:
                appCompatRatingBar = new AppCompatMultiAutoCompleteTextView(cVar, attributeSet);
                if (appCompatRatingBar == null) {
                    objArr = qVar2.f4621a;
                    if (str.equals("view")) {
                        str = attributeSet.getAttributeValue(null, "class");
                    }
                    objArr[0] = cVar;
                    objArr[1] = attributeSet;
                    if (-1 == str.indexOf(46)) {
                        i10 = 0;
                        while (true) {
                            strArr = q.d;
                            if (i10 < 3) {
                                viewF = qVar2.f(cVar, str, strArr[i10]);
                                if (viewF != null) {
                                    objArr[0] = null;
                                    objArr[1] = null;
                                    view2 = viewF;
                                } else {
                                    i10++;
                                }
                            } else {
                                objArr[0] = null;
                                objArr[1] = null;
                            }
                        }
                    } else {
                        View viewF4 = qVar2.f(cVar, str, null);
                        objArr[0] = null;
                        objArr[1] = null;
                        view2 = viewF4;
                    }
                    appCompatRatingBar = view2;
                }
                if (appCompatRatingBar != null) {
                    context2 = appCompatRatingBar.getContext();
                    if (context2 instanceof ContextWrapper) {
                        WeakHashMap<View, n4.s> weakHashMap3 = n4.n.f14736a;
                        if (n4.n.b.a(appCompatRatingBar)) {
                            TypedArray typedArrayObtainStyledAttributes4 = context2.obtainStyledAttributes(attributeSet, q.f4619c);
                            string = typedArrayObtainStyledAttributes4.getString(0);
                            if (string != null) {
                                appCompatRatingBar.setOnClickListener(new q.a(appCompatRatingBar, string));
                            }
                            typedArrayObtainStyledAttributes4.recycle();
                        }
                    }
                }
                return appCompatRatingBar;
            case 3:
                appCompatRatingBar = qVar2.e(cVar, attributeSet);
                if (appCompatRatingBar == null) {
                    throw new IllegalStateException(qVar2.getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
                }
                if (appCompatRatingBar == null) {
                    objArr = qVar2.f4621a;
                    if (str.equals("view")) {
                        str = attributeSet.getAttributeValue(null, "class");
                    }
                    objArr[0] = cVar;
                    objArr[1] = attributeSet;
                    if (-1 == str.indexOf(46)) {
                        i10 = 0;
                        while (true) {
                            strArr = q.d;
                            if (i10 < 3) {
                                viewF = qVar2.f(cVar, str, strArr[i10]);
                                if (viewF != null) {
                                    objArr[0] = null;
                                    objArr[1] = null;
                                    view2 = viewF;
                                } else {
                                    i10++;
                                }
                            } else {
                                objArr[0] = null;
                                objArr[1] = null;
                            }
                        }
                    } else {
                        View viewF5 = qVar2.f(cVar, str, null);
                        objArr[0] = null;
                        objArr[1] = null;
                        view2 = viewF5;
                    }
                    appCompatRatingBar = view2;
                }
                if (appCompatRatingBar != null) {
                    context2 = appCompatRatingBar.getContext();
                    if (context2 instanceof ContextWrapper) {
                        WeakHashMap<View, n4.s> weakHashMap4 = n4.n.f14736a;
                        if (n4.n.b.a(appCompatRatingBar)) {
                            TypedArray typedArrayObtainStyledAttributes5 = context2.obtainStyledAttributes(attributeSet, q.f4619c);
                            string = typedArrayObtainStyledAttributes5.getString(0);
                            if (string != null) {
                                appCompatRatingBar.setOnClickListener(new q.a(appCompatRatingBar, string));
                            }
                            typedArrayObtainStyledAttributes5.recycle();
                        }
                    }
                }
                return appCompatRatingBar;
            case 4:
                appCompatRatingBar = new AppCompatImageButton(cVar, attributeSet);
                if (appCompatRatingBar == null) {
                    objArr = qVar2.f4621a;
                    if (str.equals("view")) {
                        str = attributeSet.getAttributeValue(null, "class");
                    }
                    objArr[0] = cVar;
                    objArr[1] = attributeSet;
                    if (-1 == str.indexOf(46)) {
                        i10 = 0;
                        while (true) {
                            strArr = q.d;
                            if (i10 < 3) {
                                viewF = qVar2.f(cVar, str, strArr[i10]);
                                if (viewF != null) {
                                    objArr[0] = null;
                                    objArr[1] = null;
                                    view2 = viewF;
                                } else {
                                    i10++;
                                }
                            } else {
                                objArr[0] = null;
                                objArr[1] = null;
                            }
                        }
                    } else {
                        View viewF6 = qVar2.f(cVar, str, null);
                        objArr[0] = null;
                        objArr[1] = null;
                        view2 = viewF6;
                    }
                    appCompatRatingBar = view2;
                }
                if (appCompatRatingBar != null) {
                    context2 = appCompatRatingBar.getContext();
                    if (context2 instanceof ContextWrapper) {
                        WeakHashMap<View, n4.s> weakHashMap5 = n4.n.f14736a;
                        if (n4.n.b.a(appCompatRatingBar)) {
                            TypedArray typedArrayObtainStyledAttributes6 = context2.obtainStyledAttributes(attributeSet, q.f4619c);
                            string = typedArrayObtainStyledAttributes6.getString(0);
                            if (string != null) {
                                appCompatRatingBar.setOnClickListener(new q.a(appCompatRatingBar, string));
                            }
                            typedArrayObtainStyledAttributes6.recycle();
                        }
                    }
                }
                return appCompatRatingBar;
            case 5:
                appCompatRatingBar = new AppCompatSeekBar(cVar, attributeSet);
                if (appCompatRatingBar == null) {
                    objArr = qVar2.f4621a;
                    if (str.equals("view")) {
                        str = attributeSet.getAttributeValue(null, "class");
                    }
                    objArr[0] = cVar;
                    objArr[1] = attributeSet;
                    if (-1 == str.indexOf(46)) {
                        i10 = 0;
                        while (true) {
                            strArr = q.d;
                            if (i10 < 3) {
                                viewF = qVar2.f(cVar, str, strArr[i10]);
                                if (viewF != null) {
                                    objArr[0] = null;
                                    objArr[1] = null;
                                    view2 = viewF;
                                } else {
                                    i10++;
                                }
                            } else {
                                objArr[0] = null;
                                objArr[1] = null;
                            }
                        }
                    } else {
                        View viewF7 = qVar2.f(cVar, str, null);
                        objArr[0] = null;
                        objArr[1] = null;
                        view2 = viewF7;
                    }
                    appCompatRatingBar = view2;
                }
                if (appCompatRatingBar != null) {
                    context2 = appCompatRatingBar.getContext();
                    if (context2 instanceof ContextWrapper) {
                        WeakHashMap<View, n4.s> weakHashMap6 = n4.n.f14736a;
                        if (n4.n.b.a(appCompatRatingBar)) {
                            TypedArray typedArrayObtainStyledAttributes7 = context2.obtainStyledAttributes(attributeSet, q.f4619c);
                            string = typedArrayObtainStyledAttributes7.getString(0);
                            if (string != null) {
                                appCompatRatingBar.setOnClickListener(new q.a(appCompatRatingBar, string));
                            }
                            typedArrayObtainStyledAttributes7.recycle();
                        }
                    }
                }
                return appCompatRatingBar;
            case 6:
                appCompatRatingBar = new AppCompatSpinner(cVar, attributeSet);
                if (appCompatRatingBar == null) {
                    objArr = qVar2.f4621a;
                    if (str.equals("view")) {
                        str = attributeSet.getAttributeValue(null, "class");
                    }
                    objArr[0] = cVar;
                    objArr[1] = attributeSet;
                    if (-1 == str.indexOf(46)) {
                        i10 = 0;
                        while (true) {
                            strArr = q.d;
                            if (i10 < 3) {
                                viewF = qVar2.f(cVar, str, strArr[i10]);
                                if (viewF != null) {
                                    objArr[0] = null;
                                    objArr[1] = null;
                                    view2 = viewF;
                                } else {
                                    i10++;
                                }
                            } else {
                                objArr[0] = null;
                                objArr[1] = null;
                            }
                        }
                    } else {
                        View viewF8 = qVar2.f(cVar, str, null);
                        objArr[0] = null;
                        objArr[1] = null;
                        view2 = viewF8;
                    }
                    appCompatRatingBar = view2;
                }
                if (appCompatRatingBar != null) {
                    context2 = appCompatRatingBar.getContext();
                    if (context2 instanceof ContextWrapper) {
                        WeakHashMap<View, n4.s> weakHashMap7 = n4.n.f14736a;
                        if (n4.n.b.a(appCompatRatingBar)) {
                            TypedArray typedArrayObtainStyledAttributes8 = context2.obtainStyledAttributes(attributeSet, q.f4619c);
                            string = typedArrayObtainStyledAttributes8.getString(0);
                            if (string != null) {
                                appCompatRatingBar.setOnClickListener(new q.a(appCompatRatingBar, string));
                            }
                            typedArrayObtainStyledAttributes8.recycle();
                        }
                    }
                }
                return appCompatRatingBar;
            case 7:
                appCompatRatingBar = qVar2.d(cVar, attributeSet);
                if (appCompatRatingBar == null) {
                    throw new IllegalStateException(qVar2.getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
                }
                if (appCompatRatingBar == null) {
                    objArr = qVar2.f4621a;
                    if (str.equals("view")) {
                        str = attributeSet.getAttributeValue(null, "class");
                    }
                    objArr[0] = cVar;
                    objArr[1] = attributeSet;
                    if (-1 == str.indexOf(46)) {
                        i10 = 0;
                        while (true) {
                            strArr = q.d;
                            if (i10 < 3) {
                                viewF = qVar2.f(cVar, str, strArr[i10]);
                                if (viewF != null) {
                                    objArr[0] = null;
                                    objArr[1] = null;
                                    view2 = viewF;
                                } else {
                                    i10++;
                                }
                            } else {
                                objArr[0] = null;
                                objArr[1] = null;
                            }
                        }
                    } else {
                        View viewF9 = qVar2.f(cVar, str, null);
                        objArr[0] = null;
                        objArr[1] = null;
                        view2 = viewF9;
                    }
                    appCompatRatingBar = view2;
                }
                if (appCompatRatingBar != null) {
                    context2 = appCompatRatingBar.getContext();
                    if (context2 instanceof ContextWrapper) {
                        WeakHashMap<View, n4.s> weakHashMap8 = n4.n.f14736a;
                        if (n4.n.b.a(appCompatRatingBar)) {
                            TypedArray typedArrayObtainStyledAttributes9 = context2.obtainStyledAttributes(attributeSet, q.f4619c);
                            string = typedArrayObtainStyledAttributes9.getString(0);
                            if (string != null) {
                                appCompatRatingBar.setOnClickListener(new q.a(appCompatRatingBar, string));
                            }
                            typedArrayObtainStyledAttributes9.recycle();
                        }
                    }
                }
                return appCompatRatingBar;
            case 8:
                appCompatRatingBar = new AppCompatToggleButton(cVar, attributeSet);
                if (appCompatRatingBar == null) {
                    objArr = qVar2.f4621a;
                    if (str.equals("view")) {
                        str = attributeSet.getAttributeValue(null, "class");
                    }
                    objArr[0] = cVar;
                    objArr[1] = attributeSet;
                    if (-1 == str.indexOf(46)) {
                        i10 = 0;
                        while (true) {
                            strArr = q.d;
                            if (i10 < 3) {
                                viewF = qVar2.f(cVar, str, strArr[i10]);
                                if (viewF != null) {
                                    objArr[0] = null;
                                    objArr[1] = null;
                                    view2 = viewF;
                                } else {
                                    i10++;
                                }
                            } else {
                                objArr[0] = null;
                                objArr[1] = null;
                            }
                        }
                    } else {
                        View viewF10 = qVar2.f(cVar, str, null);
                        objArr[0] = null;
                        objArr[1] = null;
                        view2 = viewF10;
                    }
                    appCompatRatingBar = view2;
                }
                if (appCompatRatingBar != null) {
                    context2 = appCompatRatingBar.getContext();
                    if (context2 instanceof ContextWrapper) {
                        WeakHashMap<View, n4.s> weakHashMap9 = n4.n.f14736a;
                        if (n4.n.b.a(appCompatRatingBar)) {
                            TypedArray typedArrayObtainStyledAttributes10 = context2.obtainStyledAttributes(attributeSet, q.f4619c);
                            string = typedArrayObtainStyledAttributes10.getString(0);
                            if (string != null) {
                                appCompatRatingBar.setOnClickListener(new q.a(appCompatRatingBar, string));
                            }
                            typedArrayObtainStyledAttributes10.recycle();
                        }
                    }
                }
                return appCompatRatingBar;
            case 9:
                appCompatRatingBar = new AppCompatImageView(cVar, attributeSet);
                if (appCompatRatingBar == null) {
                    objArr = qVar2.f4621a;
                    if (str.equals("view")) {
                        str = attributeSet.getAttributeValue(null, "class");
                    }
                    objArr[0] = cVar;
                    objArr[1] = attributeSet;
                    if (-1 == str.indexOf(46)) {
                        i10 = 0;
                        while (true) {
                            strArr = q.d;
                            if (i10 < 3) {
                                viewF = qVar2.f(cVar, str, strArr[i10]);
                                if (viewF != null) {
                                    objArr[0] = null;
                                    objArr[1] = null;
                                    view2 = viewF;
                                } else {
                                    i10++;
                                }
                            } else {
                                objArr[0] = null;
                                objArr[1] = null;
                            }
                        }
                    } else {
                        View viewF11 = qVar2.f(cVar, str, null);
                        objArr[0] = null;
                        objArr[1] = null;
                        view2 = viewF11;
                    }
                    appCompatRatingBar = view2;
                }
                if (appCompatRatingBar != null) {
                    context2 = appCompatRatingBar.getContext();
                    if (context2 instanceof ContextWrapper) {
                        WeakHashMap<View, n4.s> weakHashMap10 = n4.n.f14736a;
                        if (n4.n.b.a(appCompatRatingBar)) {
                            TypedArray typedArrayObtainStyledAttributes11 = context2.obtainStyledAttributes(attributeSet, q.f4619c);
                            string = typedArrayObtainStyledAttributes11.getString(0);
                            if (string != null) {
                                appCompatRatingBar.setOnClickListener(new q.a(appCompatRatingBar, string));
                            }
                            typedArrayObtainStyledAttributes11.recycle();
                        }
                    }
                }
                return appCompatRatingBar;
            case 10:
                appCompatRatingBar = qVar2.a(cVar, attributeSet);
                if (appCompatRatingBar == null) {
                    throw new IllegalStateException(qVar2.getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
                }
                if (appCompatRatingBar == null) {
                    objArr = qVar2.f4621a;
                    if (str.equals("view")) {
                        str = attributeSet.getAttributeValue(null, "class");
                    }
                    objArr[0] = cVar;
                    objArr[1] = attributeSet;
                    if (-1 == str.indexOf(46)) {
                        i10 = 0;
                        while (true) {
                            strArr = q.d;
                            if (i10 < 3) {
                                viewF = qVar2.f(cVar, str, strArr[i10]);
                                if (viewF != null) {
                                    objArr[0] = null;
                                    objArr[1] = null;
                                    view2 = viewF;
                                } else {
                                    i10++;
                                }
                            } else {
                                objArr[0] = null;
                                objArr[1] = null;
                            }
                        }
                    } else {
                        View viewF12 = qVar2.f(cVar, str, null);
                        objArr[0] = null;
                        objArr[1] = null;
                        view2 = viewF12;
                    }
                    appCompatRatingBar = view2;
                }
                if (appCompatRatingBar != null) {
                    context2 = appCompatRatingBar.getContext();
                    if (context2 instanceof ContextWrapper) {
                        WeakHashMap<View, n4.s> weakHashMap11 = n4.n.f14736a;
                        if (n4.n.b.a(appCompatRatingBar)) {
                            TypedArray typedArrayObtainStyledAttributes12 = context2.obtainStyledAttributes(attributeSet, q.f4619c);
                            string = typedArrayObtainStyledAttributes12.getString(0);
                            if (string != null) {
                                appCompatRatingBar.setOnClickListener(new q.a(appCompatRatingBar, string));
                            }
                            typedArrayObtainStyledAttributes12.recycle();
                        }
                    }
                }
                return appCompatRatingBar;
            case 11:
                appCompatRatingBar = qVar2.c(cVar, attributeSet);
                if (appCompatRatingBar == null) {
                    throw new IllegalStateException(qVar2.getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
                }
                if (appCompatRatingBar == null) {
                    objArr = qVar2.f4621a;
                    if (str.equals("view")) {
                        str = attributeSet.getAttributeValue(null, "class");
                    }
                    objArr[0] = cVar;
                    objArr[1] = attributeSet;
                    if (-1 == str.indexOf(46)) {
                        i10 = 0;
                        while (true) {
                            strArr = q.d;
                            if (i10 < 3) {
                                viewF = qVar2.f(cVar, str, strArr[i10]);
                                if (viewF != null) {
                                    objArr[0] = null;
                                    objArr[1] = null;
                                    view2 = viewF;
                                } else {
                                    i10++;
                                }
                            } else {
                                objArr[0] = null;
                                objArr[1] = null;
                            }
                        }
                    } else {
                        View viewF13 = qVar2.f(cVar, str, null);
                        objArr[0] = null;
                        objArr[1] = null;
                        view2 = viewF13;
                    }
                    appCompatRatingBar = view2;
                }
                if (appCompatRatingBar != null) {
                    context2 = appCompatRatingBar.getContext();
                    if (context2 instanceof ContextWrapper) {
                        WeakHashMap<View, n4.s> weakHashMap12 = n4.n.f14736a;
                        if (n4.n.b.a(appCompatRatingBar)) {
                            TypedArray typedArrayObtainStyledAttributes13 = context2.obtainStyledAttributes(attributeSet, q.f4619c);
                            string = typedArrayObtainStyledAttributes13.getString(0);
                            if (string != null) {
                                appCompatRatingBar.setOnClickListener(new q.a(appCompatRatingBar, string));
                            }
                            typedArrayObtainStyledAttributes13.recycle();
                        }
                    }
                }
                return appCompatRatingBar;
            case 12:
                appCompatRatingBar = new AppCompatEditText(cVar, attributeSet);
                if (appCompatRatingBar == null) {
                    objArr = qVar2.f4621a;
                    if (str.equals("view")) {
                        str = attributeSet.getAttributeValue(null, "class");
                    }
                    objArr[0] = cVar;
                    objArr[1] = attributeSet;
                    if (-1 == str.indexOf(46)) {
                        i10 = 0;
                        while (true) {
                            strArr = q.d;
                            if (i10 < 3) {
                                viewF = qVar2.f(cVar, str, strArr[i10]);
                                if (viewF != null) {
                                    objArr[0] = null;
                                    objArr[1] = null;
                                    view2 = viewF;
                                } else {
                                    i10++;
                                }
                            } else {
                                objArr[0] = null;
                                objArr[1] = null;
                            }
                        }
                    } else {
                        View viewF14 = qVar2.f(cVar, str, null);
                        objArr[0] = null;
                        objArr[1] = null;
                        view2 = viewF14;
                    }
                    appCompatRatingBar = view2;
                }
                if (appCompatRatingBar != null) {
                    context2 = appCompatRatingBar.getContext();
                    if (context2 instanceof ContextWrapper) {
                        WeakHashMap<View, n4.s> weakHashMap13 = n4.n.f14736a;
                        if (n4.n.b.a(appCompatRatingBar)) {
                            TypedArray typedArrayObtainStyledAttributes14 = context2.obtainStyledAttributes(attributeSet, q.f4619c);
                            string = typedArrayObtainStyledAttributes14.getString(0);
                            if (string != null) {
                                appCompatRatingBar.setOnClickListener(new q.a(appCompatRatingBar, string));
                            }
                            typedArrayObtainStyledAttributes14.recycle();
                        }
                    }
                }
                return appCompatRatingBar;
            case 13:
                appCompatRatingBar = qVar2.b(cVar, attributeSet);
                if (appCompatRatingBar == null) {
                    throw new IllegalStateException(qVar2.getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
                }
                if (appCompatRatingBar == null) {
                    objArr = qVar2.f4621a;
                    if (str.equals("view")) {
                        str = attributeSet.getAttributeValue(null, "class");
                    }
                    objArr[0] = cVar;
                    objArr[1] = attributeSet;
                    if (-1 == str.indexOf(46)) {
                        i10 = 0;
                        while (true) {
                            strArr = q.d;
                            if (i10 < 3) {
                                viewF = qVar2.f(cVar, str, strArr[i10]);
                                if (viewF != null) {
                                    objArr[0] = null;
                                    objArr[1] = null;
                                    view2 = viewF;
                                } else {
                                    i10++;
                                }
                            } else {
                                objArr[0] = null;
                                objArr[1] = null;
                            }
                        }
                    } else {
                        View viewF15 = qVar2.f(cVar, str, null);
                        objArr[0] = null;
                        objArr[1] = null;
                        view2 = viewF15;
                    }
                    appCompatRatingBar = view2;
                }
                if (appCompatRatingBar != null) {
                    context2 = appCompatRatingBar.getContext();
                    if (context2 instanceof ContextWrapper) {
                        WeakHashMap<View, n4.s> weakHashMap14 = n4.n.f14736a;
                        if (n4.n.b.a(appCompatRatingBar)) {
                            TypedArray typedArrayObtainStyledAttributes15 = context2.obtainStyledAttributes(attributeSet, q.f4619c);
                            string = typedArrayObtainStyledAttributes15.getString(0);
                            if (string != null) {
                                appCompatRatingBar.setOnClickListener(new q.a(appCompatRatingBar, string));
                            }
                            typedArrayObtainStyledAttributes15.recycle();
                        }
                    }
                }
                return appCompatRatingBar;
            default:
                appCompatRatingBar = null;
                if (appCompatRatingBar == null) {
                    objArr = qVar2.f4621a;
                    if (str.equals("view")) {
                        str = attributeSet.getAttributeValue(null, "class");
                    }
                    objArr[0] = cVar;
                    objArr[1] = attributeSet;
                    if (-1 == str.indexOf(46)) {
                        i10 = 0;
                        while (true) {
                            strArr = q.d;
                            if (i10 < 3) {
                                viewF = qVar2.f(cVar, str, strArr[i10]);
                                if (viewF != null) {
                                    objArr[0] = null;
                                    objArr[1] = null;
                                    view2 = viewF;
                                } else {
                                    i10++;
                                }
                            } else {
                                objArr[0] = null;
                                objArr[1] = null;
                            }
                        }
                    } else {
                        View viewF16 = qVar2.f(cVar, str, null);
                        objArr[0] = null;
                        objArr[1] = null;
                        view2 = viewF16;
                    }
                    appCompatRatingBar = view2;
                }
                if (appCompatRatingBar != null) {
                    context2 = appCompatRatingBar.getContext();
                    if (context2 instanceof ContextWrapper) {
                        WeakHashMap<View, n4.s> weakHashMap15 = n4.n.f14736a;
                        if (n4.n.b.a(appCompatRatingBar)) {
                            TypedArray typedArrayObtainStyledAttributes16 = context2.obtainStyledAttributes(attributeSet, q.f4619c);
                            string = typedArrayObtainStyledAttributes16.getString(0);
                            if (string != null) {
                                appCompatRatingBar.setOnClickListener(new q.a(appCompatRatingBar, string));
                            }
                            typedArrayObtainStyledAttributes16.recycle();
                        }
                    }
                }
                return appCompatRatingBar;
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // b0.i
    public final void p() {
        M();
    }

    @Override // b0.i
    public final void q() {
        R();
        b0.a aVar = this.f4566i;
        if (aVar != null) {
            aVar.o(true);
        }
    }

    @Override // b0.i
    public final void r() {
    }

    @Override // b0.i
    public final void s() {
        this.L = true;
        d();
    }

    @Override // b0.i
    public final void t() {
        this.L = false;
        R();
        b0.a aVar = this.f4566i;
        if (aVar != null) {
            aVar.o(false);
        }
    }

    @Override // b0.i
    public final boolean v(int i10) {
        if (i10 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i10 = 108;
        } else if (i10 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i10 = 109;
        }
        if (this.E && i10 == 108) {
            return false;
        }
        if (this.A && i10 == 1) {
            this.A = false;
        }
        if (i10 == 1) {
            W();
            this.E = true;
            return true;
        }
        if (i10 == 2) {
            W();
            this.f4580y = true;
            return true;
        }
        if (i10 == 5) {
            W();
            this.f4581z = true;
            return true;
        }
        if (i10 == 10) {
            W();
            this.C = true;
            return true;
        }
        if (i10 == 108) {
            W();
            this.A = true;
            return true;
        }
        if (i10 != 109) {
            return this.f4561f.requestFeature(i10);
        }
        W();
        this.B = true;
        return true;
    }

    @Override // b0.i
    public final void w(int i10) {
        M();
        ViewGroup viewGroup = (ViewGroup) this.f4578v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f4559e).inflate(i10, viewGroup);
        this.f4563g.f17396a.onContentChanged();
    }

    @Override // b0.i
    public final void x(View view) {
        M();
        ViewGroup viewGroup = (ViewGroup) this.f4578v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f4563g.f17396a.onContentChanged();
    }

    @Override // b0.i
    public final void y(View view, ViewGroup.LayoutParams layoutParams) {
        M();
        ViewGroup viewGroup = (ViewGroup) this.f4578v.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f4563g.f17396a.onContentChanged();
    }

    public class e extends w0.h {
        public e(Window.Callback callback) {
            super(callback);
        }

        @Override // w0.h, android.view.Window.Callback
        public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return j.this.K(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // w0.h, android.view.Window.Callback
        public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            boolean z10;
            if (super.dispatchKeyShortcutEvent(keyEvent)) {
                return true;
            }
            int keyCode = keyEvent.getKeyCode();
            j jVar = j.this;
            jVar.R();
            b0.a aVar = jVar.f4566i;
            if (aVar == null || !aVar.i(keyCode, keyEvent)) {
                C0037j c0037j = jVar.H;
                if (c0037j == null || !jVar.U(c0037j, keyEvent.getKeyCode(), keyEvent)) {
                    if (jVar.H == null) {
                        C0037j c0037jP = jVar.P(0);
                        jVar.V(c0037jP, keyEvent);
                        boolean zU = jVar.U(c0037jP, keyEvent.getKeyCode(), keyEvent);
                        c0037jP.f4603k = false;
                        if (zU) {
                        }
                    }
                    z10 = false;
                } else {
                    C0037j c0037j2 = jVar.H;
                    if (c0037j2 != null) {
                        c0037j2.f4604l = true;
                    }
                }
                z10 = true;
            } else {
                z10 = true;
            }
            return z10;
        }

        @Override // w0.h, android.view.Window.Callback
        public final void onContentChanged() {
        }

        @Override // w0.h, android.view.Window.Callback
        public final boolean onCreatePanelMenu(int i10, Menu menu) {
            if (i10 != 0 || (menu instanceof androidx.appcompat.view.menu.g)) {
                return super.onCreatePanelMenu(i10, menu);
            }
            return false;
        }

        @Override // w0.h, android.view.Window.Callback
        public final boolean onMenuOpened(int i10, Menu menu) {
            super.onMenuOpened(i10, menu);
            j jVar = j.this;
            if (i10 == 108) {
                jVar.R();
                b0.a aVar = jVar.f4566i;
                if (aVar != null) {
                    aVar.c(true);
                }
            } else {
                jVar.getClass();
            }
            return true;
        }

        @Override // w0.h, android.view.Window.Callback
        public final void onPanelClosed(int i10, Menu menu) {
            super.onPanelClosed(i10, menu);
            j jVar = j.this;
            if (i10 == 108) {
                jVar.R();
                b0.a aVar = jVar.f4566i;
                if (aVar != null) {
                    aVar.c(false);
                    return;
                }
                return;
            }
            if (i10 != 0) {
                jVar.getClass();
                return;
            }
            C0037j c0037jP = jVar.P(i10);
            if (c0037jP.f4605m) {
                jVar.I(c0037jP, false);
            }
        }

        @Override // w0.h, android.view.Window.Callback
        public final boolean onPreparePanel(int i10, View view, Menu menu) {
            androidx.appcompat.view.menu.g gVar = menu instanceof androidx.appcompat.view.menu.g ? (androidx.appcompat.view.menu.g) menu : null;
            if (i10 == 0 && gVar == null) {
                return false;
            }
            if (gVar != null) {
                gVar.x = true;
            }
            boolean zOnPreparePanel = super.onPreparePanel(i10, view, menu);
            if (gVar != null) {
                gVar.x = false;
            }
            return zOnPreparePanel;
        }

        @Override // w0.h, android.view.Window.Callback
        public final void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i10) {
            androidx.appcompat.view.menu.g gVar = j.this.P(0).f4600h;
            if (gVar != null) {
                super.onProvideKeyboardShortcuts(list, gVar, i10);
            } else {
                super.onProvideKeyboardShortcuts(list, menu, i10);
            }
        }

        @Override // w0.h, android.view.Window.Callback
        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            if (Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            j jVar = j.this;
            if (!jVar.t) {
                return super.onWindowStartingActionMode(callback);
            }
            w0.e.a aVar = new w0.e.a(jVar.f4559e, callback);
            w0.a aVarD = jVar.D(aVar);
            if (aVarD != null) {
                return aVar.e(aVarD);
            }
            return null;
        }

        @Override // w0.h, android.view.Window.Callback
        public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i10) {
            j jVar = j.this;
            if (jVar.t && i10 == 0) {
                w0.e.a aVar = new w0.e.a(jVar.f4559e, callback);
                w0.a aVarD = jVar.D(aVar);
                if (aVarD != null) {
                    return aVar.e(aVarD);
                }
                return null;
            }
            return super.onWindowStartingActionMode(callback, i10);
        }
    }
}
