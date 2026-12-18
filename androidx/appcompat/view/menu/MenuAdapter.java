package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MenuAdapter extends BaseAdapter {
    g mAdapterMenu;
    private int mExpandedIndex = -1;
    private boolean mForceShowIcon;
    private final LayoutInflater mInflater;
    private final int mItemLayoutRes;
    private final boolean mOverflowOnly;

    public MenuAdapter(g gVar, LayoutInflater layoutInflater, boolean z10, int i10) {
        this.mOverflowOnly = z10;
        this.mInflater = layoutInflater;
        this.mAdapterMenu = gVar;
        this.mItemLayoutRes = i10;
        findExpandedIndex();
    }

    public void findExpandedIndex() {
        g gVar = this.mAdapterMenu;
        i iVar = gVar.f1825v;
        if (iVar != null) {
            gVar.i();
            ArrayList<i> arrayList = gVar.f1814j;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (arrayList.get(i10) == iVar) {
                    this.mExpandedIndex = i10;
                    return;
                }
            }
        }
        this.mExpandedIndex = -1;
    }

    public g getAdapterMenu() {
        return this.mAdapterMenu;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        ArrayList<i> arrayListL;
        if (this.mOverflowOnly) {
            g gVar = this.mAdapterMenu;
            gVar.i();
            arrayListL = gVar.f1814j;
        } else {
            arrayListL = this.mAdapterMenu.l();
        }
        int i10 = this.mExpandedIndex;
        int size = arrayListL.size();
        return i10 < 0 ? size : size - 1;
    }

    public boolean getForceShowIcon() {
        return this.mForceShowIcon;
    }

    @Override // android.widget.Adapter
    public i getItem(int i10) {
        ArrayList<i> arrayListL;
        if (this.mOverflowOnly) {
            g gVar = this.mAdapterMenu;
            gVar.i();
            arrayListL = gVar.f1814j;
        } else {
            arrayListL = this.mAdapterMenu.l();
        }
        int i11 = this.mExpandedIndex;
        if (i11 >= 0 && i10 >= i11) {
            i10++;
        }
        return arrayListL.get(i10);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return i10;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        boolean z10 = false;
        if (view == null) {
            view = this.mInflater.inflate(this.mItemLayoutRes, viewGroup, false);
        }
        int i11 = getItem(i10).f1831b;
        int i12 = i10 - 1;
        int i13 = i12 >= 0 ? getItem(i12).f1831b : i11;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.mAdapterMenu.m() && i11 != i13) {
            z10 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z10);
        n.a aVar = (n.a) view;
        if (this.mForceShowIcon) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.d(getItem(i10));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        findExpandedIndex();
        super.notifyDataSetChanged();
    }

    public void setForceShowIcon(boolean z10) {
        this.mForceShowIcon = z10;
    }
}
