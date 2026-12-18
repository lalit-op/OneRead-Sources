package lib.zj.pdfeditor;

import alldocumentreader.office.viewer.filereader.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class OutlineAdapter extends BaseAdapter {
    private final LayoutInflater mInflater;
    private final OutlineItem[] mItems;

    public OutlineAdapter(LayoutInflater layoutInflater, OutlineItem[] outlineItemArr) {
        this.mInflater = layoutInflater;
        this.mItems = outlineItemArr;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mItems.length;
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
        if (view == null) {
            view = this.mInflater.inflate(R.layout.outline_entry, (ViewGroup) null);
        }
        int i11 = this.mItems[i10].level;
        if (i11 > 8) {
            i11 = 8;
        }
        String strH = "";
        for (int i12 = 0; i12 < i11; i12++) {
            strH = androidx.appcompat.widget.wps.fc.codec.a.h(strH, "   ");
        }
        TextView textView = (TextView) view.findViewById(R.id.title);
        StringBuilder sbH = a.a.h(strH);
        sbH.append(this.mItems[i10].title);
        textView.setText(sbH.toString());
        ((TextView) view.findViewById(R.id.page)).setText(String.valueOf(this.mItems[i10].page + 1));
        return view;
    }
}
