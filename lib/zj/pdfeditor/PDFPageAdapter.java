package lib.zj.pdfeditor;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import th.a0;
import th.m;

/* JADX INFO: loaded from: classes2.dex */
public class PDFPageAdapter extends BaseAdapter {
    private final Context mContext;
    private ZjPDFCore mCore;
    private int mCurrentIndex;
    private final th.d mFilePickerSupport;
    private m repository;

    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ sh.b f14006a;

        public a(sh.b bVar) {
            this.f14006a = bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            long j10 = 0;
            long j11 = 0;
            int i10 = 0;
            while (true) {
                PDFPageAdapter pDFPageAdapter = PDFPageAdapter.this;
                if (i10 >= pDFPageAdapter.mCore.countPages()) {
                    break;
                }
                pDFPageAdapter.getRepository().b(i10, pDFPageAdapter.mCore.getPageSize(i10));
                vh.c cVar = pDFPageAdapter.getRepository().f16361a.get(i10);
                j10 += (long) cVar.d;
                j11 += (long) cVar.f17315e;
                i10++;
            }
            ReaderView.b bVar = (ReaderView.b) this.f14006a;
            ReaderView readerView = ReaderView.this;
            int count = readerView.f14132a.getCount();
            if (count == 1) {
                readerView.I = j11;
                readerView.J = j10;
            } else {
                long j12 = ((long) readerView.f14153y) * ((long) (count - 1));
                readerView.I = j11 + j12;
                readerView.J = j12 + j10;
            }
            readerView.post(new i(bVar));
        }
    }

    public class b implements sh.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f14008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PDFPageView f14009b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f14010c;

        public b(int i10, PDFPageView pDFPageView, int i11) {
            this.f14008a = i10;
            this.f14009b = pDFPageView;
            this.f14010c = i11;
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f14011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ sh.f f14012b;

        public c(int i10, sh.f fVar) {
            this.f14011a = i10;
            this.f14012b = fVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                PointF pageSize = PDFPageAdapter.this.mCore.getPageSize(this.f14011a);
                sh.f fVar = this.f14012b;
                if (fVar != null) {
                    b bVar = (b) fVar;
                    PDFPageAdapter pDFPageAdapter = PDFPageAdapter.this;
                    try {
                        if (pDFPageAdapter.mContext instanceof Activity) {
                            ((Activity) pDFPageAdapter.mContext).runOnUiThread(new lib.zj.pdfeditor.b(bVar, pageSize));
                        }
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
    }

    public PDFPageAdapter(Context context, th.d dVar, ZjPDFCore zjPDFCore) {
        this.mContext = context;
        this.mFilePickerSupport = dVar;
        this.mCore = zjPDFCore;
    }

    private void syncGetPage(int i10, sh.f fVar) {
        a0.f16350a.execute(new c(i10, fVar));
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
        return i10;
    }

    public synchronized m getRepository() {
        if (this.repository == null) {
            this.repository = new m();
        }
        return this.repository;
    }

    @Override // android.widget.Adapter
    public View getView(int i10, View view, ViewGroup viewGroup) {
        PDFPageView pDFPageView;
        if (view == null) {
            pDFPageView = new PDFPageView(this.mContext, this.mFilePickerSupport, this.mCore, new Point(viewGroup.getWidth(), viewGroup.getHeight()));
        } else {
            pDFPageView = (PDFPageView) view;
            pDFPageView.s(i10);
        }
        vh.c cVar = getRepository().f16361a.get(i10);
        if (cVar != null) {
            pDFPageView.G(i10, new PointF(cVar.d, cVar.f17315e), cVar.f17314c, i10 == this.mCurrentIndex);
        } else {
            pDFPageView.s(i10);
            syncGetPage(i10, new b(i10, pDFPageView, this.mCurrentIndex));
        }
        return pDFPageView;
    }

    public void loadAllPageSizeIfNeed(int i10, sh.b bVar) {
        if (this.mCore.countPages() <= i10) {
            a0.f16350a.execute(new a(bVar));
        }
    }

    public void onMoveToChild(int i10) {
        this.mCurrentIndex = i10;
    }

    public void setNewCore(ZjPDFCore zjPDFCore) {
        this.mCore = zjPDFCore;
    }
}
