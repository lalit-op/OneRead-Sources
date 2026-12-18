package alldocumentreader.office.viewer.filereader;

import android.app.ListActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import lib.zj.pdfeditor.OutlineAdapter;
import lib.zj.pdfeditor.OutlineItem;
import m4.e;

/* JADX INFO: loaded from: classes.dex */
public class OutlineActivity extends ListActivity {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public OutlineItem[] f324a;

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (e.f14365c == null) {
            e.f14365c = new e();
        }
        this.f324a = (OutlineItem[]) e.f14365c.f14367b;
        setListAdapter(new OutlineAdapter(getLayoutInflater(), this.f324a));
        ListView listView = getListView();
        if (e.f14365c == null) {
            e.f14365c = new e();
        }
        listView.setSelection(e.f14365c.f14366a);
        getListView().setDividerHeight(0);
        setResult(-1);
    }

    @Override // android.app.ListActivity
    public final void onListItemClick(ListView listView, View view, int i10, long j10) {
        super.onListItemClick(listView, view, i10, j10);
        if (e.f14365c == null) {
            e.f14365c = new e();
        }
        e.f14365c.f14366a = getListView().getFirstVisiblePosition();
        setResult(this.f324a[i10].page);
        finish();
    }
}
