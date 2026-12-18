package androidx.appcompat.widget.wps.system.beans.pagelist;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;

/* JADX INFO: loaded from: classes.dex */
public class APageListAdapter extends BaseAdapter {
    private APageListView listView;

    public APageListAdapter(APageListView aPageListView) {
        this.listView = aPageListView;
    }

    public void dispose() {
        this.listView = null;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.listView.getPageCount();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i10) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i10) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        APageListItem aPageListItemC = (APageListItem) view;
        Rect rectK = this.listView.getPageListViewListener().k(i10);
        if (view == null && (aPageListItemC = this.listView.f2799j.c(i10)) == null) {
            rectK.right = 794;
            rectK.bottom = 1124;
            aPageListItemC = new APageListItem(this.listView, rectK.width(), rectK.height());
        }
        aPageListItemC.g(i10, rectK.width(), rectK.height());
        return aPageListItemC;
    }
}
