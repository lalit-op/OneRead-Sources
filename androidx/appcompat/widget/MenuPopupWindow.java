package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import androidx.appcompat.view.menu.MenuAdapter;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class MenuPopupWindow extends ListPopupWindow implements l0 {
    public static final Method D;
    public l0 C;

    public static class MenuDropDownListView extends h0 {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f2080n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final int f2081o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public l0 f2082p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public androidx.appcompat.view.menu.i f2083q;

        public MenuDropDownListView(Context context, boolean z10) {
            super(context, z10);
            if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                this.f2080n = 21;
                this.f2081o = 22;
            } else {
                this.f2080n = 22;
                this.f2081o = 21;
            }
        }

        @Override // androidx.appcompat.widget.h0, android.view.View
        public final boolean onHoverEvent(MotionEvent motionEvent) {
            MenuAdapter menuAdapter;
            int headersCount;
            int iPointToPosition;
            int i10;
            if (this.f2082p != null) {
                ListAdapter adapter = getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    menuAdapter = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
                } else {
                    menuAdapter = (MenuAdapter) adapter;
                    headersCount = 0;
                }
                androidx.appcompat.view.menu.i item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i10 = iPointToPosition - headersCount) < 0 || i10 >= menuAdapter.getCount()) ? null : menuAdapter.getItem(i10);
                androidx.appcompat.view.menu.i iVar = this.f2083q;
                if (iVar != item) {
                    androidx.appcompat.view.menu.g adapterMenu = menuAdapter.getAdapterMenu();
                    if (iVar != null) {
                        this.f2082p.f(adapterMenu, iVar);
                    }
                    this.f2083q = item;
                    if (item != null) {
                        this.f2082p.c(adapterMenu, item);
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public final boolean onKeyDown(int i10, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i10 == this.f2080n) {
                if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i10 != this.f2081o) {
                return super.onKeyDown(i10, keyEvent);
            }
            setSelection(-1);
            ((MenuAdapter) getAdapter()).getAdapterMenu().c(false);
            return true;
        }

        public void setHoverListener(l0 l0Var) {
            this.f2082p = l0Var;
        }

        @Override // androidx.appcompat.widget.h0, android.widget.AbsListView
        public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
            super.setSelector(drawable);
        }
    }

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                D = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public MenuPopupWindow(Context context, int i10, int i11) {
        super(context, null, i10, i11);
    }

    @Override // androidx.appcompat.widget.l0
    public final void c(androidx.appcompat.view.menu.g gVar, androidx.appcompat.view.menu.i iVar) {
        l0 l0Var = this.C;
        if (l0Var != null) {
            l0Var.c(gVar, iVar);
        }
    }

    @Override // androidx.appcompat.widget.l0
    public final void f(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
        l0 l0Var = this.C;
        if (l0Var != null) {
            l0Var.f(gVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.ListPopupWindow
    public final h0 o(Context context, boolean z10) {
        MenuDropDownListView menuDropDownListView = new MenuDropDownListView(context, z10);
        menuDropDownListView.setHoverListener(this);
        return menuDropDownListView;
    }
}
