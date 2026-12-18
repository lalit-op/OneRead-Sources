package androidx.appcompat.view.menu;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class g implements i4.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f1805y = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1806a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources f1807b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1808c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f1809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<i> f1810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<i> f1811g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1812h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<i> f1813i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<i> f1814j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1815k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f1817m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f1818n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f1819o;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public i f1825v;
    public boolean x;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1816l = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1820p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1821q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1822r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1823s = false;
    public final ArrayList<i> t = new ArrayList<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArrayList<WeakReference<m>> f1824u = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1826w = false;

    public interface a {
        boolean a(g gVar, MenuItem menuItem);

        void b(g gVar);
    }

    public interface b {
        boolean a(i iVar);
    }

    public g(Context context) {
        boolean zShouldShowMenuShortcutsWhenKeyboardPresent;
        boolean z10 = false;
        this.f1806a = context;
        Resources resources = context.getResources();
        this.f1807b = resources;
        this.f1810f = new ArrayList<>();
        this.f1811g = new ArrayList<>();
        this.f1812h = true;
        this.f1813i = new ArrayList<>();
        this.f1814j = new ArrayList<>();
        this.f1815k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = n4.p.f14746a;
            if (Build.VERSION.SDK_INT >= 28) {
                zShouldShowMenuShortcutsWhenKeyboardPresent = viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zShouldShowMenuShortcutsWhenKeyboardPresent = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zShouldShowMenuShortcutsWhenKeyboardPresent) {
                z10 = true;
            }
        }
        this.d = z10;
    }

    public i a(int i10, int i11, int i12, CharSequence charSequence) {
        int i13;
        int i14 = ((-65536) & i12) >> 16;
        if (i14 < 0 || i14 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i15 = (f1805y[i14] << 16) | (65535 & i12);
        i iVar = new i(this, i10, i11, i12, i15, charSequence, this.f1816l);
        ArrayList<i> arrayList = this.f1810f;
        int size = arrayList.size();
        do {
            size--;
            if (size < 0) {
                i13 = 0;
            }
            arrayList.add(i13, iVar);
            p(true);
            return iVar;
        } while (arrayList.get(size).d > i15);
        i13 = size + 1;
        arrayList.add(i13, iVar);
        p(true);
        return iVar;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10) {
        return a(0, 0, 0, this.f1807b.getString(i10));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, int i13) {
        return a(i10, i11, i12, this.f1807b.getString(i13));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        PackageManager packageManager = this.f1806a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i15 = 0; i15 < size; i15++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i15);
            int i16 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i16 < 0 ? intent : intentArr[i16]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            i iVarA = a(i10, i11, i12, resolveInfo.loadLabel(packageManager));
            iVarA.setIcon(resolveInfo.loadIcon(packageManager));
            iVarA.f1835g = intent2;
            if (menuItemArr != null && (i14 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i14] = iVarA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.f1807b.getString(i10));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.f1807b.getString(i13));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        i iVarA = a(i10, i11, i12, charSequence);
        r rVar = new r(this.f1806a, this, iVarA);
        iVarA.f1843o = rVar;
        rVar.setHeaderTitle(iVarA.f1833e);
        return rVar;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final void b(m mVar, Context context) {
        this.f1824u.add(new WeakReference<>(mVar));
        mVar.g(context, this);
        this.f1815k = true;
    }

    public final void c(boolean z10) {
        if (this.f1823s) {
            return;
        }
        this.f1823s = true;
        CopyOnWriteArrayList<WeakReference<m>> copyOnWriteArrayList = this.f1824u;
        for (WeakReference<m> weakReference : copyOnWriteArrayList) {
            m mVar = weakReference.get();
            if (mVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                mVar.b(this, z10);
            }
        }
        this.f1823s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        i iVar = this.f1825v;
        if (iVar != null) {
            d(iVar);
        }
        this.f1810f.clear();
        p(true);
    }

    public final void clearHeader() {
        this.f1818n = null;
        this.f1817m = null;
        this.f1819o = null;
        p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        c(true);
    }

    public boolean d(i iVar) {
        CopyOnWriteArrayList<WeakReference<m>> copyOnWriteArrayList = this.f1824u;
        boolean zF = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f1825v == iVar) {
            y();
            for (WeakReference<m> weakReference : copyOnWriteArrayList) {
                m mVar = weakReference.get();
                if (mVar != null) {
                    zF = mVar.f(iVar);
                    if (zF) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            x();
            if (zF) {
                this.f1825v = null;
            }
        }
        return zF;
    }

    public boolean e(g gVar, MenuItem menuItem) {
        a aVar = this.f1809e;
        return aVar != null && aVar.a(gVar, menuItem);
    }

    public boolean f(i iVar) {
        CopyOnWriteArrayList<WeakReference<m>> copyOnWriteArrayList = this.f1824u;
        boolean zL = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        y();
        for (WeakReference<m> weakReference : copyOnWriteArrayList) {
            m mVar = weakReference.get();
            if (mVar != null) {
                zL = mVar.l(iVar);
                if (zL) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        x();
        if (zL) {
            this.f1825v = iVar;
        }
        return zL;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i10) {
        MenuItem menuItemFindItem;
        int size = size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = this.f1810f.get(i11);
            if (iVar.f1830a == i10) {
                return iVar;
            }
            if (iVar.hasSubMenu() && (menuItemFindItem = iVar.f1843o.findItem(i10)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public final i g(int i10, KeyEvent keyEvent) {
        ArrayList<i> arrayList = this.t;
        arrayList.clear();
        h(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zN = n();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = arrayList.get(i11);
            char c4 = zN ? iVar.f1838j : iVar.f1836h;
            char[] cArr = keyData.meta;
            if ((c4 == cArr[0] && (metaState & 2) == 0) || ((c4 == cArr[2] && (metaState & 2) != 0) || (zN && c4 == '\b' && i10 == 67))) {
                return iVar;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i10) {
        return this.f1810f.get(i10);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    public final void h(ArrayList arrayList, int i10, KeyEvent keyEvent) {
        boolean zN = n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i10 == 67) {
            ArrayList<i> arrayList2 = this.f1810f;
            int size = arrayList2.size();
            for (int i11 = 0; i11 < size; i11++) {
                i iVar = arrayList2.get(i11);
                if (iVar.hasSubMenu()) {
                    iVar.f1843o.h(arrayList, i10, keyEvent);
                }
                char c4 = zN ? iVar.f1838j : iVar.f1836h;
                if (((modifiers & 69647) == ((zN ? iVar.f1839k : iVar.f1837i) & 69647)) && c4 != 0) {
                    char[] cArr = keyData.meta;
                    if (c4 != cArr[0] && c4 != cArr[2]) {
                        if (zN && c4 == '\b') {
                            if (i10 == 67) {
                            }
                        }
                    }
                    if (iVar.isEnabled()) {
                        arrayList.add(iVar);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.x) {
            return true;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f1810f.get(i10).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i() {
        ArrayList<i> arrayListL = l();
        if (this.f1815k) {
            CopyOnWriteArrayList<WeakReference<m>> copyOnWriteArrayList = this.f1824u;
            boolean zD = false;
            for (WeakReference<m> weakReference : copyOnWriteArrayList) {
                m mVar = weakReference.get();
                if (mVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zD |= mVar.d();
                }
            }
            ArrayList<i> arrayList = this.f1813i;
            ArrayList<i> arrayList2 = this.f1814j;
            arrayList.clear();
            arrayList2.clear();
            if (zD) {
                int size = arrayListL.size();
                for (int i10 = 0; i10 < size; i10++) {
                    i iVar = arrayListL.get(i10);
                    if ((iVar.x & 32) == 32) {
                        arrayList.add(iVar);
                    } else {
                        arrayList2.add(iVar);
                    }
                }
            } else {
                arrayList2.addAll(l());
            }
            this.f1815k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return g(i10, keyEvent) != null;
    }

    public String j() {
        return "android:menu:actionviewstates";
    }

    public g k() {
        return this;
    }

    public final ArrayList<i> l() {
        boolean z10 = this.f1812h;
        ArrayList<i> arrayList = this.f1811g;
        if (!z10) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList<i> arrayList2 = this.f1810f;
        int size = arrayList2.size();
        for (int i10 = 0; i10 < size; i10++) {
            i iVar = arrayList2.get(i10);
            if (iVar.isVisible()) {
                arrayList.add(iVar);
            }
        }
        this.f1812h = false;
        this.f1815k = true;
        return arrayList;
    }

    public boolean m() {
        return this.f1826w;
    }

    public boolean n() {
        return this.f1808c;
    }

    public boolean o() {
        return this.d;
    }

    public void p(boolean z10) {
        if (this.f1820p) {
            this.f1821q = true;
            if (z10) {
                this.f1822r = true;
                return;
            }
            return;
        }
        if (z10) {
            this.f1812h = true;
            this.f1815k = true;
        }
        CopyOnWriteArrayList<WeakReference<m>> copyOnWriteArrayList = this.f1824u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        y();
        for (WeakReference<m> weakReference : copyOnWriteArrayList) {
            m mVar = weakReference.get();
            if (mVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                mVar.c(z10);
            }
        }
        x();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i10, int i11) {
        return q(findItem(i10), null, i11);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        i iVarG = g(i10, keyEvent);
        boolean zQ = iVarG != null ? q(iVarG, null, i11) : false;
        if ((i11 & 2) != 0) {
            c(true);
        }
        return zQ;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x003e  */
    /* JADX WARN: Code duplicated, block: B:32:0x004d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0054  */
    /* JADX WARN: Code duplicated, block: B:38:0x005c  */
    /* JADX WARN: Code duplicated, block: B:45:0x006a  */
    /* JADX WARN: Code duplicated, block: B:47:0x006e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0077  */
    /* JADX WARN: Code duplicated, block: B:53:0x0089  */
    /* JADX WARN: Code duplicated, block: B:57:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0097  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1 A[PHI: r1
  0x00c1: PHI (r1v10 boolean) = (r1v9 boolean), (r1v8 boolean), (r1v12 boolean) binds: [B:68:0x00bf, B:43:0x0067, B:36:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:75:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x009f A[SYNTHETIC] */
    public final boolean q(MenuItem menuItem, m mVar, int i10) {
        n4.b bVar;
        boolean zExpandActionView;
        n4.b bVar2;
        boolean z10;
        r rVar;
        CopyOnWriteArrayList<WeakReference<m>> copyOnWriteArrayList;
        m mVar2;
        i iVar = (i) menuItem;
        boolean zJ = false;
        if (iVar == null || !iVar.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = iVar.f1844p;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(iVar)) {
            g gVar = iVar.f1842n;
            if (gVar.e(gVar, iVar)) {
                zExpandActionView = true;
            } else {
                Intent intent = iVar.f1835g;
                if (intent != null) {
                    try {
                        gVar.f1806a.startActivity(intent);
                    } catch (ActivityNotFoundException e4) {
                        Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e4);
                        bVar = iVar.A;
                        if (bVar == null) {
                        }
                        zExpandActionView = false;
                        bVar2 = iVar.A;
                        if (bVar2 == null) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        if (iVar.e()) {
                            zExpandActionView |= iVar.expandActionView();
                            if (zExpandActionView) {
                                c(true);
                            }
                        } else if (iVar.hasSubMenu()) {
                            if ((i10 & 4) == 0) {
                                c(false);
                            }
                            if (!iVar.hasSubMenu()) {
                                r rVar2 = new r(this.f1806a, this, iVar);
                                iVar.f1843o = rVar2;
                                rVar2.setHeaderTitle(iVar.f1833e);
                            }
                            rVar = iVar.f1843o;
                            if (z10) {
                                bVar2.f(rVar);
                            }
                            copyOnWriteArrayList = this.f1824u;
                            if (!copyOnWriteArrayList.isEmpty()) {
                                if (mVar != null) {
                                }
                                for (WeakReference<m> weakReference : copyOnWriteArrayList) {
                                    mVar2 = weakReference.get();
                                    if (mVar2 == null) {
                                        copyOnWriteArrayList.remove(weakReference);
                                    } else if (!zJ) {
                                        zJ = mVar2.j(rVar);
                                    }
                                }
                            }
                            zExpandActionView |= zJ;
                            if (!zExpandActionView) {
                                c(true);
                            }
                        } else {
                            if ((i10 & 4) == 0) {
                                c(false);
                            }
                            if (!iVar.hasSubMenu()) {
                                r rVar3 = new r(this.f1806a, this, iVar);
                                iVar.f1843o = rVar3;
                                rVar3.setHeaderTitle(iVar.f1833e);
                            }
                            rVar = iVar.f1843o;
                            if (z10) {
                                bVar2.f(rVar);
                            }
                            copyOnWriteArrayList = this.f1824u;
                            if (!copyOnWriteArrayList.isEmpty()) {
                                zJ = mVar != null ? mVar.j(rVar) : false;
                                while (r8.hasNext()) {
                                    mVar2 = weakReference.get();
                                    if (mVar2 == null) {
                                        copyOnWriteArrayList.remove(weakReference);
                                    } else if (!zJ) {
                                        zJ = mVar2.j(rVar);
                                    }
                                }
                            }
                            zExpandActionView |= zJ;
                            if (!zExpandActionView) {
                                c(true);
                            }
                        }
                        return zExpandActionView;
                    }
                    zExpandActionView = true;
                } else {
                    bVar = iVar.A;
                    if (bVar == null && bVar.e()) {
                        zExpandActionView = true;
                    } else {
                        zExpandActionView = false;
                    }
                }
            }
        } else {
            zExpandActionView = true;
        }
        bVar2 = iVar.A;
        if (bVar2 == null && bVar2.a()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (iVar.e()) {
            zExpandActionView |= iVar.expandActionView();
            if (zExpandActionView) {
                c(true);
            }
        } else if (iVar.hasSubMenu() || z10) {
            if ((i10 & 4) == 0) {
                c(false);
            }
            if (!iVar.hasSubMenu()) {
                r rVar4 = new r(this.f1806a, this, iVar);
                iVar.f1843o = rVar4;
                rVar4.setHeaderTitle(iVar.f1833e);
            }
            rVar = iVar.f1843o;
            if (z10) {
                bVar2.f(rVar);
            }
            copyOnWriteArrayList = this.f1824u;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (mVar != null) {
                }
                while (r8.hasNext()) {
                    mVar2 = weakReference.get();
                    if (mVar2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zJ) {
                        zJ = mVar2.j(rVar);
                    }
                }
            }
            zExpandActionView |= zJ;
            if (!zExpandActionView) {
                c(true);
            }
        } else if ((i10 & 1) == 0) {
            c(true);
        }
        return zExpandActionView;
    }

    public final void r(m mVar) {
        CopyOnWriteArrayList<WeakReference<m>> copyOnWriteArrayList = this.f1824u;
        for (WeakReference<m> weakReference : copyOnWriteArrayList) {
            m mVar2 = weakReference.get();
            if (mVar2 == null || mVar2 == mVar) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i10) {
        ArrayList<i> arrayList;
        int size = size();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            arrayList = this.f1810f;
            if (i12 >= size) {
                i12 = -1;
                break;
            } else if (arrayList.get(i12).f1831b == i10) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 >= 0) {
            int size2 = arrayList.size() - i12;
            while (true) {
                int i13 = i11 + 1;
                if (i11 >= size2 || arrayList.get(i12).f1831b != i10) {
                    break;
                }
                if (i12 >= 0 && i12 < arrayList.size()) {
                    arrayList.remove(i12);
                }
                i11 = i13;
            }
            p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i10) {
        ArrayList<i> arrayList;
        int size = size();
        int i11 = 0;
        while (true) {
            arrayList = this.f1810f;
            if (i11 >= size) {
                i11 = -1;
                break;
            } else if (arrayList.get(i11).f1830a == i10) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 < 0 || i11 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i11);
        p(true);
    }

    public final void s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(j());
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((r) item.getSubMenu()).s(bundle);
            }
        }
        int i11 = bundle.getInt("android:menu:expandedactionview");
        if (i11 <= 0 || (menuItemFindItem = findItem(i11)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i10, boolean z10, boolean z11) {
        ArrayList<i> arrayList = this.f1810f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = arrayList.get(i11);
            if (iVar.f1831b == i10) {
                iVar.f(z11);
                iVar.setCheckable(z10);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z10) {
        this.f1826w = z10;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i10, boolean z10) {
        ArrayList<i> arrayList = this.f1810f;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = arrayList.get(i11);
            if (iVar.f1831b == i10) {
                iVar.setEnabled(z10);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i10, boolean z10) {
        ArrayList<i> arrayList = this.f1810f;
        int size = arrayList.size();
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            i iVar = arrayList.get(i11);
            if (iVar.f1831b == i10) {
                int i12 = iVar.x;
                int i13 = (i12 & (-9)) | (z10 ? 0 : 8);
                iVar.x = i13;
                if (i12 != i13) {
                    z11 = true;
                }
            }
        }
        if (z11) {
            p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z10) {
        this.f1808c = z10;
        p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f1810f.size();
    }

    public final void t(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null) {
            CopyOnWriteArrayList<WeakReference<m>> copyOnWriteArrayList = this.f1824u;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            for (WeakReference<m> weakReference : copyOnWriteArrayList) {
                m mVar = weakReference.get();
                if (mVar == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    int id2 = mVar.getId();
                    if (id2 > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id2)) != null) {
                        mVar.h(parcelable);
                    }
                }
            }
        }
    }

    public final void u(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = getItem(i10);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((r) item.getSubMenu()).u(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(j(), sparseArray);
        }
    }

    public final void v(Bundle bundle) {
        Parcelable parcelableK;
        CopyOnWriteArrayList<WeakReference<m>> copyOnWriteArrayList = this.f1824u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference<m> weakReference : copyOnWriteArrayList) {
            m mVar = weakReference.get();
            if (mVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id2 = mVar.getId();
                if (id2 > 0 && (parcelableK = mVar.k()) != null) {
                    sparseArray.put(id2, parcelableK);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    public final void w(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        if (view != null) {
            this.f1819o = view;
            this.f1817m = null;
            this.f1818n = null;
        } else {
            if (i10 > 0) {
                this.f1817m = this.f1807b.getText(i10);
            } else if (charSequence != null) {
                this.f1817m = charSequence;
            }
            if (i11 > 0) {
                Object obj = androidx.core.content.a.f3557a;
                this.f1818n = androidx.core.content.a.c.b(this.f1806a, i11);
            } else if (drawable != null) {
                this.f1818n = drawable;
            }
            this.f1819o = null;
        }
        p(false);
    }

    public final void x() {
        this.f1820p = false;
        if (this.f1821q) {
            this.f1821q = false;
            p(this.f1822r);
        }
    }

    public final void y() {
        if (this.f1820p) {
            return;
        }
        this.f1820p = true;
        this.f1821q = false;
        this.f1822r = false;
    }
}
