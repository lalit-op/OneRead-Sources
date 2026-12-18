package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class a implements i4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f1741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public CharSequence f1742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Intent f1743c;
    public char d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public char f1745f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Drawable f1747h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Context f1748i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f1749j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f1750k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1744e = 4096;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1746g = 4096;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ColorStateList f1751l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public PorterDuff.Mode f1752m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1753n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1754o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1755p = 16;

    public a(Context context, CharSequence charSequence) {
        this.f1748i = context;
        this.f1741a = charSequence;
    }

    @Override // i4.b
    public final i4.b a(n4.b bVar) {
        throw new UnsupportedOperationException();
    }

    @Override // i4.b
    public final n4.b b() {
        return null;
    }

    public final void c() {
        Drawable drawable = this.f1747h;
        if (drawable != null) {
            if (this.f1753n || this.f1754o) {
                Drawable drawableG = h4.a.g(drawable);
                this.f1747h = drawableG;
                Drawable drawableMutate = drawableG.mutate();
                this.f1747h = drawableMutate;
                if (this.f1753n) {
                    drawableMutate.setTintList(this.f1751l);
                }
                if (this.f1754o) {
                    this.f1747h.setTintMode(this.f1752m);
                }
            }
        }
    }

    @Override // i4.b, android.view.MenuItem
    public final boolean collapseActionView() {
        return false;
    }

    @Override // i4.b, android.view.MenuItem
    public final boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException();
    }

    @Override // i4.b, android.view.MenuItem
    public final View getActionView() {
        return null;
    }

    @Override // i4.b, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f1746g;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f1745f;
    }

    @Override // i4.b, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f1749j;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        return this.f1747h;
    }

    @Override // i4.b, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f1751l;
    }

    @Override // i4.b, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f1752m;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f1743c;
    }

    @Override // android.view.MenuItem
    public final int getItemId() {
        return R.id.home;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // i4.b, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f1744e;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.d;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return 0;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitle() {
        return this.f1741a;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f1742b;
        return charSequence != null ? charSequence : this.f1741a;
    }

    @Override // i4.b, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f1750k;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // i4.b, android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f1755p & 1) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f1755p & 2) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f1755p & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f1755p & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException();
    }

    @Override // i4.b, android.view.MenuItem
    public final MenuItem setActionView(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c4) {
        this.f1745f = Character.toLowerCase(c4);
        return this;
    }

    @Override // i4.b, android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c4, int i10) {
        this.f1745f = Character.toLowerCase(c4);
        this.f1746g = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z10) {
        this.f1755p = (z10 ? 1 : 0) | (this.f1755p & (-2));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z10) {
        this.f1755p = (z10 ? 2 : 0) | (this.f1755p & (-3));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f1749j = charSequence;
        return this;
    }

    @Override // i4.b, android.view.MenuItem
    public final i4.b setContentDescription(CharSequence charSequence) {
        this.f1749j = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z10) {
        this.f1755p = (z10 ? 16 : 0) | (this.f1755p & (-17));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        Object obj = androidx.core.content.a.f3557a;
        this.f1747h = androidx.core.content.a.c.b(this.f1748i, i10);
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f1747h = drawable;
        c();
        return this;
    }

    @Override // i4.b, android.view.MenuItem
    public final MenuItem setIconTintList(ColorStateList colorStateList) {
        this.f1751l = colorStateList;
        this.f1753n = true;
        c();
        return this;
    }

    @Override // i4.b, android.view.MenuItem
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f1752m = mode;
        this.f1754o = true;
        c();
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f1743c = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c4) {
        this.d = c4;
        return this;
    }

    @Override // i4.b, android.view.MenuItem
    public final MenuItem setNumericShortcut(char c4, int i10) {
        this.d = c4;
        this.f1744e = KeyEvent.normalizeMetaState(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        throw new UnsupportedOperationException();
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c4, char c10) {
        this.d = c4;
        this.f1745f = Character.toLowerCase(c10);
        return this;
    }

    @Override // i4.b, android.view.MenuItem
    public final MenuItem setShortcut(char c4, char c10, int i10, int i11) {
        this.d = c4;
        this.f1744e = KeyEvent.normalizeMetaState(i10);
        this.f1745f = Character.toLowerCase(c10);
        this.f1746g = KeyEvent.normalizeMetaState(i11);
        return this;
    }

    @Override // i4.b, android.view.MenuItem
    public final void setShowAsAction(int i10) {
    }

    @Override // i4.b, android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i10) {
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        this.f1741a = this.f1748i.getResources().getString(i10);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.f1741a = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f1742b = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTooltipText(CharSequence charSequence) {
        this.f1750k = charSequence;
        return this;
    }

    @Override // i4.b, android.view.MenuItem
    public final i4.b setTooltipText(CharSequence charSequence) {
        this.f1750k = charSequence;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z10) {
        this.f1755p = (this.f1755p & 8) | (z10 ? 0 : 8);
        return this;
    }

    @Override // i4.b, android.view.MenuItem
    public final MenuItem setActionView(View view) {
        throw new UnsupportedOperationException();
    }
}
