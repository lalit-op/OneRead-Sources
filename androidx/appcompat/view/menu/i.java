package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i implements i4.b {
    public n4.b A;
    public MenuItem.OnActionExpandListener B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1832c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f1833e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f1834f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f1835g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f1836h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char f1838j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f1840l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final g f1842n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public r f1843o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f1844p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f1845q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f1846r;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1851y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public View f1852z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1837i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1839k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1841m = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ColorStateList f1847s = null;
    public PorterDuff.Mode t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f1848u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f1849v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f1850w = false;
    public int x = 16;
    public boolean C = false;

    public class a implements n4.b.InterfaceC0168b {
        public a() {
        }
    }

    public i(g gVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f1842n = gVar;
        this.f1830a = i11;
        this.f1831b = i10;
        this.f1832c = i12;
        this.d = i13;
        this.f1833e = charSequence;
        this.f1851y = i14;
    }

    public static void c(StringBuilder sb2, String str, int i10, int i11) {
        if ((i10 & i11) == i11) {
            sb2.append(str);
        }
    }

    @Override // i4.b
    public final i4.b a(n4.b bVar) {
        n4.b bVar2 = this.A;
        if (bVar2 != null) {
            bVar2.f14719b = null;
            bVar2.f14718a = null;
        }
        this.f1852z = null;
        this.A = bVar;
        this.f1842n.p(true);
        n4.b bVar3 = this.A;
        if (bVar3 != null) {
            bVar3.h(new a());
        }
        return this;
    }

    @Override // i4.b
    public final n4.b b() {
        return this.A;
    }

    @Override // i4.b, android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f1851y & 8) == 0) {
            return false;
        }
        if (this.f1852z == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f1842n.d(this);
        }
        return false;
    }

    public final Drawable d(Drawable drawable) {
        if (drawable != null && this.f1850w && (this.f1848u || this.f1849v)) {
            drawable = h4.a.g(drawable).mutate();
            if (this.f1848u) {
                drawable.setTintList(this.f1847s);
            }
            if (this.f1849v) {
                drawable.setTintMode(this.t);
            }
            this.f1850w = false;
        }
        return drawable;
    }

    public final boolean e() {
        n4.b bVar;
        if ((this.f1851y & 8) == 0) {
            return false;
        }
        if (this.f1852z == null && (bVar = this.A) != null) {
            this.f1852z = bVar.d(this);
        }
        return this.f1852z != null;
    }

    @Override // i4.b, android.view.MenuItem
    public final boolean expandActionView() {
        if (!e()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f1842n.f(this);
        }
        return false;
    }

    public final void f(boolean z10) {
        this.x = (z10 ? 4 : 0) | (this.x & (-5));
    }

    public final void g(boolean z10) {
        this.x = z10 ? this.x | 32 : this.x & (-33);
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // i4.b, android.view.MenuItem
    public final View getActionView() {
        View view = this.f1852z;
        if (view != null) {
            return view;
        }
        n4.b bVar = this.A;
        if (bVar == null) {
            return null;
        }
        View viewD = bVar.d(this);
        this.f1852z = viewD;
        return viewD;
    }

    @Override // i4.b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f1839k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f1838j;
    }

    @Override // i4.b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f1845q;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.f1831b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f1840l;
        if (drawable != null) {
            return d(drawable);
        }
        int i10 = this.f1841m;
        if (i10 == 0) {
            return null;
        }
        Drawable drawableC = s0.a.c(this.f1842n.f1806a, i10);
        this.f1841m = 0;
        this.f1840l = drawableC;
        return d(drawableC);
    }

    @Override // i4.b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f1847s;
    }

    @Override // i4.b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.t;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f1835g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final int getItemId() {
        return this.f1830a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // i4.b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f1837i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f1836h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f1832c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f1843o;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final CharSequence getTitle() {
        return this.f1833e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f1834f;
        return charSequence != null ? charSequence : this.f1833e;
    }

    @Override // i4.b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f1846r;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f1843o != null;
    }

    @Override // i4.b, android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.C;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.x & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.x & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.x & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        n4.b bVar = this.A;
        if (bVar == null || !bVar.g()) {
            return (this.x & 8) == 0;
        }
        return (this.x & 8) == 0 && this.A.b();
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    @Override // i4.b, android.view.MenuItem
    public final MenuItem setActionView(int i10) {
        int i11;
        g gVar = this.f1842n;
        Context context = gVar.f1806a;
        View viewInflate = LayoutInflater.from(context).inflate(i10, (ViewGroup) new LinearLayout(context), false);
        this.f1852z = viewInflate;
        this.A = null;
        if (viewInflate != null && viewInflate.getId() == -1 && (i11 = this.f1830a) > 0) {
            viewInflate.setId(i11);
        }
        gVar.f1815k = true;
        gVar.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c4) {
        if (this.f1838j == c4) {
            return this;
        }
        this.f1838j = Character.toLowerCase(c4);
        this.f1842n.p(false);
        return this;
    }

    @Override // i4.b, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c4, int i10) {
        if (this.f1838j == c4 && this.f1839k == i10) {
            return this;
        }
        this.f1838j = Character.toLowerCase(c4);
        this.f1839k = KeyEvent.normalizeMetaState(i10);
        this.f1842n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z10) {
        int i10 = this.x;
        int i11 = (z10 ? 1 : 0) | (i10 & (-2));
        this.x = i11;
        if (i10 != i11) {
            this.f1842n.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z10) {
        int i10 = this.x;
        int i11 = i10 & 4;
        g gVar = this.f1842n;
        if (i11 != 0) {
            gVar.getClass();
            ArrayList<i> arrayList = gVar.f1810f;
            int size = arrayList.size();
            gVar.y();
            for (int i12 = 0; i12 < size; i12++) {
                i iVar = arrayList.get(i12);
                if (iVar.f1831b == this.f1831b) {
                    if (((iVar.x & 4) != 0) && iVar.isCheckable()) {
                        boolean z11 = iVar == this;
                        int i13 = iVar.x;
                        int i14 = (z11 ? 2 : 0) | (i13 & (-3));
                        iVar.x = i14;
                        if (i13 != i14) {
                            iVar.f1842n.p(false);
                        }
                    }
                }
            }
            gVar.x();
        } else {
            int i15 = (z10 ? 2 : 0) | (i10 & (-3));
            this.x = i15;
            if (i10 != i15) {
                gVar.p(false);
            }
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // i4.b, android.view.MenuItem
    public final i4.b setContentDescription(CharSequence charSequence) {
        this.f1845q = charSequence;
        this.f1842n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z10) {
        this.x = z10 ? this.x | 16 : this.x & (-17);
        this.f1842n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        this.f1840l = null;
        this.f1841m = i10;
        this.f1850w = true;
        this.f1842n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f1841m = 0;
        this.f1840l = drawable;
        this.f1850w = true;
        this.f1842n.p(false);
        return this;
    }

    @Override // i4.b, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f1847s = colorStateList;
        this.f1848u = true;
        this.f1850w = true;
        this.f1842n.p(false);
        return this;
    }

    @Override // i4.b, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.t = mode;
        this.f1849v = true;
        this.f1850w = true;
        this.f1842n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f1835g = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c4) {
        if (this.f1836h == c4) {
            return this;
        }
        this.f1836h = c4;
        this.f1842n.p(false);
        return this;
    }

    @Override // i4.b, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c4, int i10) {
        if (this.f1836h == c4 && this.f1837i == i10) {
            return this;
        }
        this.f1836h = c4;
        this.f1837i = KeyEvent.normalizeMetaState(i10);
        this.f1842n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f1844p = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c4, char c10) {
        this.f1836h = c4;
        this.f1838j = Character.toLowerCase(c10);
        this.f1842n.p(false);
        return this;
    }

    @Override // i4.b, android.view.MenuItem
    public final MenuItem setShortcut(char c4, char c10, int i10, int i11) {
        this.f1836h = c4;
        this.f1837i = KeyEvent.normalizeMetaState(i10);
        this.f1838j = Character.toLowerCase(c10);
        this.f1839k = KeyEvent.normalizeMetaState(i11);
        this.f1842n.p(false);
        return this;
    }

    @Override // i4.b, android.view.MenuItem
    public final void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f1851y = i10;
        g gVar = this.f1842n;
        gVar.f1815k = true;
        gVar.p(true);
    }

    @Override // i4.b, android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        setTitle(this.f1842n.f1806a.getString(i10));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f1833e = charSequence;
        this.f1842n.p(false);
        r rVar = this.f1843o;
        if (rVar != null) {
            rVar.setHeaderTitle(charSequence);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f1834f = charSequence;
        this.f1842n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // i4.b, android.view.MenuItem
    public final i4.b setTooltipText(CharSequence charSequence) {
        this.f1846r = charSequence;
        this.f1842n.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z10) {
        int i10 = this.x;
        int i11 = (z10 ? 0 : 8) | (i10 & (-9));
        this.x = i11;
        if (i10 != i11) {
            g gVar = this.f1842n;
            gVar.f1812h = true;
            gVar.p(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.f1833e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    @Override // i4.b, android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i10;
        this.f1852z = view;
        this.A = null;
        if (view != null && view.getId() == -1 && (i10 = this.f1830a) > 0) {
            view.setId(i10);
        }
        g gVar = this.f1842n;
        gVar.f1815k = true;
        gVar.p(true);
        return this;
    }
}
