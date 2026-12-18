package lib.zj.pdfeditor;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import th.l;

/* JADX INFO: loaded from: classes2.dex */
public class PDFReflowAdapter extends BaseAdapter {
    private final Context mContext;
    private final ZjPDFCore mCore;

    public PDFReflowAdapter(Context context, ZjPDFCore zjPDFCore) {
        this.mContext = context;
        this.mCore = zjPDFCore;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mCore.countPages();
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
        PDFReflowView pDFReflowView = view == null ? new PDFReflowView(this.mContext, this.mCore, new Point(viewGroup.getWidth(), viewGroup.getHeight())) : (PDFReflowView) view;
        new PointF();
        pDFReflowView.f14075c = i10;
        l lVar = pDFReflowView.f14077f;
        if (lVar != null) {
            lVar.a();
        }
        l lVar2 = new l(pDFReflowView);
        pDFReflowView.f14077f = lVar2;
        lVar2.c(new Void[0]);
        return pDFReflowView;
    }
}
