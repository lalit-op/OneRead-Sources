package w0;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.a1;
import androidx.appcompat.widget.g0;
import androidx.appcompat.widget.wps.fc.hpsf.Variant;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class f extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class<?>[] f17357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class<?>[] f17358f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f17359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f17360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f17361c;
    public Object d;

    public static class a implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Class<?>[] f17362c = {MenuItem.class};

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f17363a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Method f17364b;

        public a(Object obj, String str) {
            this.f17363a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f17364b = cls.getMethod(str, f17362c);
            } catch (Exception e4) {
                StringBuilder sbF = alldocumentreader.office.viewer.filereader.utils.d.f("Couldn't resolve menu item onClick handler ", str, " in class ");
                sbF.append(cls.getName());
                InflateException inflateException = new InflateException(sbF.toString());
                inflateException.initCause(e4);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public final boolean onMenuItemClick(MenuItem menuItem) {
            Method method = this.f17364b;
            try {
                Class<?> returnType = method.getReturnType();
                Class<?> cls = Boolean.TYPE;
                Object obj = this.f17363a;
                if (returnType == cls) {
                    return ((Boolean) method.invoke(obj, menuItem)).booleanValue();
                }
                method.invoke(obj, menuItem);
                return true;
            } catch (Exception e4) {
                throw new RuntimeException(e4);
            }
        }
    }

    public class b {
        public CharSequence A;
        public CharSequence B;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Menu f17365a;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f17371h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f17372i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f17373j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public CharSequence f17374k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public CharSequence f17375l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f17376m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public char f17377n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f17378o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public char f17379p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f17380q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f17381r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f17382s;
        public boolean t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public boolean f17383u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public int f17384v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public int f17385w;
        public String x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public String f17386y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public n4.b f17387z;
        public ColorStateList C = null;
        public PorterDuff.Mode D = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f17366b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f17367c = 0;
        public int d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f17368e = 0;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f17369f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f17370g = true;

        public b(Menu menu) {
            this.f17365a = menu;
        }

        public final <T> T a(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, f.this.f17361c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e4) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e4);
                return null;
            }
        }

        public final void b(MenuItem menuItem) {
            boolean z10 = false;
            menuItem.setChecked(this.f17382s).setVisible(this.t).setEnabled(this.f17383u).setCheckable(this.f17381r >= 1).setTitleCondensed(this.f17375l).setIcon(this.f17376m);
            int i10 = this.f17384v;
            if (i10 >= 0) {
                menuItem.setShowAsAction(i10);
            }
            String str = this.f17386y;
            f fVar = f.this;
            if (str != null) {
                if (fVar.f17361c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                if (fVar.d == null) {
                    fVar.d = f.a(fVar.f17361c);
                }
                menuItem.setOnMenuItemClickListener(new a(fVar.d, this.f17386y));
            }
            if (this.f17381r >= 2) {
                if (menuItem instanceof i) {
                    ((i) menuItem).f(true);
                } else if (menuItem instanceof j) {
                    j jVar = (j) menuItem;
                    try {
                        Method method = jVar.f1854e;
                        i4.b bVar = jVar.d;
                        if (method == null) {
                            jVar.f1854e = bVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                        }
                        jVar.f1854e.invoke(bVar, Boolean.TRUE);
                    } catch (Exception e4) {
                        Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e4);
                    }
                }
            }
            String str2 = this.x;
            if (str2 != null) {
                menuItem.setActionView((View) a(str2, f.f17357e, fVar.f17359a));
                z10 = true;
            }
            int i11 = this.f17385w;
            if (i11 > 0) {
                if (z10) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i11);
                }
            }
            n4.b bVar2 = this.f17387z;
            if (bVar2 != null) {
                if (menuItem instanceof i4.b) {
                    ((i4.b) menuItem).a(bVar2);
                } else {
                    Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
                }
            }
            CharSequence charSequence = this.A;
            boolean z11 = menuItem instanceof i4.b;
            if (z11) {
                ((i4.b) menuItem).setContentDescription(charSequence);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setContentDescription(charSequence);
            }
            CharSequence charSequence2 = this.B;
            if (z11) {
                ((i4.b) menuItem).setTooltipText(charSequence2);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setTooltipText(charSequence2);
            }
            char c4 = this.f17377n;
            int i12 = this.f17378o;
            if (z11) {
                ((i4.b) menuItem).setAlphabeticShortcut(c4, i12);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setAlphabeticShortcut(c4, i12);
            }
            char c10 = this.f17379p;
            int i13 = this.f17380q;
            if (z11) {
                ((i4.b) menuItem).setNumericShortcut(c10, i13);
            } else if (Build.VERSION.SDK_INT >= 26) {
                menuItem.setNumericShortcut(c10, i13);
            }
            PorterDuff.Mode mode = this.D;
            if (mode != null) {
                if (z11) {
                    ((i4.b) menuItem).setIconTintMode(mode);
                } else if (Build.VERSION.SDK_INT >= 26) {
                    menuItem.setIconTintMode(mode);
                }
            }
            ColorStateList colorStateList = this.C;
            if (colorStateList != null) {
                if (z11) {
                    ((i4.b) menuItem).setIconTintList(colorStateList);
                } else if (Build.VERSION.SDK_INT >= 26) {
                    menuItem.setIconTintList(colorStateList);
                }
            }
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        f17357e = clsArr;
        f17358f = clsArr;
    }

    public f(Context context) {
        super(context);
        this.f17361c = context;
        Object[] objArr = {context};
        this.f17359a = objArr;
        this.f17360b = objArr;
    }

    public static Object a(Context context) {
        return (!(context instanceof Activity) && (context instanceof ContextWrapper)) ? a(((ContextWrapper) context).getBaseContext()) : context;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00fb  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        int i10;
        n4.b bVar;
        ColorStateList colorStateList;
        b bVar2 = new b(menu);
        int eventType = xmlResourceParser.getEventType();
        do {
            i10 = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
                break;
            }
            eventType = xmlResourceParser.next();
        } while (eventType != 1);
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        while (!z10) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            Menu menu2 = bVar2.f17365a;
            if (eventType != i10) {
                if (eventType == 3) {
                    String name2 = xmlResourceParser.getName();
                    if (z11 && name2.equals(str)) {
                        z11 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar2.f17366b = 0;
                        bVar2.f17367c = 0;
                        bVar2.d = 0;
                        bVar2.f17368e = 0;
                        bVar2.f17369f = true;
                        bVar2.f17370g = true;
                    } else if (name2.equals("item")) {
                        if (!bVar2.f17371h) {
                            n4.b bVar3 = bVar2.f17387z;
                            if (bVar3 == null || !bVar3.a()) {
                                bVar2.f17371h = true;
                                bVar2.b(menu2.add(bVar2.f17366b, bVar2.f17372i, bVar2.f17373j, bVar2.f17374k));
                            } else {
                                bVar2.f17371h = true;
                                bVar2.b(menu2.addSubMenu(bVar2.f17366b, bVar2.f17372i, bVar2.f17373j, bVar2.f17374k).getItem());
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z10 = true;
                    }
                }
            } else if (!z11) {
                String name3 = xmlResourceParser.getName();
                boolean zEquals = name3.equals("group");
                f fVar = f.this;
                if (zEquals) {
                    TypedArray typedArrayObtainStyledAttributes = fVar.f17361c.obtainStyledAttributes(attributeSet, a0.b.f104q);
                    bVar2.f17366b = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                    bVar2.f17367c = typedArrayObtainStyledAttributes.getInt(3, 0);
                    bVar2.d = typedArrayObtainStyledAttributes.getInt(4, 0);
                    bVar2.f17368e = typedArrayObtainStyledAttributes.getInt(5, 0);
                    bVar2.f17369f = typedArrayObtainStyledAttributes.getBoolean(2, true);
                    bVar2.f17370g = typedArrayObtainStyledAttributes.getBoolean(0, true);
                    typedArrayObtainStyledAttributes.recycle();
                } else if (name3.equals("item")) {
                    Context context = fVar.f17361c;
                    a1 a1Var = new a1(context, context.obtainStyledAttributes(attributeSet, a0.b.f105r));
                    bVar2.f17372i = a1Var.i(2, 0);
                    bVar2.f17373j = (a1Var.h(5, bVar2.f17367c) & (-65536)) | (a1Var.h(6, bVar2.d) & Variant.VT_ILLEGAL);
                    bVar2.f17374k = a1Var.k(7);
                    bVar2.f17375l = a1Var.k(8);
                    bVar2.f17376m = a1Var.i(0, 0);
                    String strJ = a1Var.j(9);
                    bVar2.f17377n = strJ == null ? (char) 0 : strJ.charAt(0);
                    bVar2.f17378o = a1Var.h(16, 4096);
                    String strJ2 = a1Var.j(10);
                    bVar2.f17379p = strJ2 == null ? (char) 0 : strJ2.charAt(0);
                    bVar2.f17380q = a1Var.h(20, 4096);
                    bVar2.f17381r = a1Var.l(11) ? a1Var.a(11, false) : bVar2.f17368e;
                    bVar2.f17382s = a1Var.a(3, false);
                    bVar2.t = a1Var.a(4, bVar2.f17369f);
                    bVar2.f17383u = a1Var.a(1, bVar2.f17370g);
                    bVar2.f17384v = a1Var.h(21, -1);
                    bVar2.f17386y = a1Var.j(12);
                    bVar2.f17385w = a1Var.i(13, 0);
                    bVar2.x = a1Var.j(15);
                    String strJ3 = a1Var.j(14);
                    boolean z12 = strJ3 != null;
                    if (z12 && bVar2.f17385w == 0 && bVar2.x == null) {
                        bVar = (n4.b) bVar2.a(strJ3, f17358f, fVar.f17360b);
                    } else {
                        if (z12) {
                            Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                        }
                        bVar = null;
                    }
                    bVar2.f17387z = bVar;
                    bVar2.A = a1Var.k(17);
                    bVar2.B = a1Var.k(22);
                    if (a1Var.l(19)) {
                        bVar2.D = g0.d(a1Var.h(19, -1), bVar2.D);
                        colorStateList = null;
                    } else {
                        colorStateList = null;
                        bVar2.D = null;
                    }
                    if (a1Var.l(18)) {
                        bVar2.C = a1Var.b(18);
                    } else {
                        bVar2.C = colorStateList;
                    }
                    a1Var.n();
                    bVar2.f17371h = false;
                } else if (name3.equals("menu")) {
                    bVar2.f17371h = true;
                    SubMenu subMenuAddSubMenu = menu2.addSubMenu(bVar2.f17366b, bVar2.f17372i, bVar2.f17373j, bVar2.f17374k);
                    bVar2.b(subMenuAddSubMenu.getItem());
                    b(xmlResourceParser, attributeSet, subMenuAddSubMenu);
                } else {
                    str = name3;
                    z11 = true;
                }
            }
            eventType = xmlResourceParser.next();
            i10 = 2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i10, Menu menu) {
        if (!(menu instanceof i4.a)) {
            super.inflate(i10, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f17361c.getResources().getLayout(i10);
                    b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (IOException e4) {
                    throw new InflateException("Error inflating menu XML", e4);
                }
            } catch (XmlPullParserException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            }
        } catch (Throwable th2) {
            if (layout != null) {
                layout.close();
            }
            throw th2;
        }
    }
}
