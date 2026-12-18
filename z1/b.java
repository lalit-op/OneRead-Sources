package z1;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.KeyEvent;
import android.widget.Toast;
import androidx.appcompat.widget.wps.pdf.PDFView;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import androidx.appcompat.widget.wps.system.i;
import g2.g;

/* JADX INFO: loaded from: classes.dex */
public final class b implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f19638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Toast f19639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f19640c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f19641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public PDFView f19642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RectF[] f19643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g f19644h;

    public class a implements DialogInterface.OnKeyListener {
        public a() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
            if (i10 == 4) {
                b bVar = b.this;
                bVar.getClass();
                g gVar = bVar.f19644h;
                if (gVar != null) {
                    gVar.cancel(true);
                    bVar.f19644h = null;
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: z1.b$b, reason: collision with other inner class name */
    public class AsyncTaskC0240b extends g<Void, Integer, RectF[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f19646a;

        public AsyncTaskC0240b(int i10, ProgressDialog progressDialog) {
            this.f19646a = i10;
        }

        @Override // android.os.AsyncTask
        public final Object doInBackground(Object[] objArr) {
            b bVar = b.this;
            int i10 = 1;
            while (true) {
                try {
                    int i11 = bVar.d;
                    if (i11 < 0 || i11 >= bVar.f19642f.getPageCount() || isCancelled()) {
                        break;
                    }
                    int i12 = i10 + 1;
                    publishProgress(Integer.valueOf(i10));
                    RectF[] rectFArrSearchContentSync = bVar.f19642f.getPDFLib().searchContentSync(bVar.d, bVar.f19641e);
                    if (rectFArrSearchContentSync != null && rectFArrSearchContentSync.length > 0) {
                        return rectFArrSearchContentSync;
                    }
                    bVar.d += this.f19646a;
                    i10 = i12;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        @Override // android.os.AsyncTask
        public final void onCancelled() {
            super.onCancelled();
            b.this.f19642f.getControl().k();
        }

        @Override // android.os.AsyncTask
        public final void onPostExecute(Object obj) {
            RectF[] rectFArr = (RectF[]) obj;
            b bVar = b.this;
            bVar.f19642f.getControl().k();
            if (rectFArr != null) {
                bVar.f19643g = rectFArr;
                if (bVar.f19642f.getCurrentPageNumber() - 1 != bVar.d) {
                    bVar.f19642f.getListView().t(bVar.d);
                    bVar.f19640c = true;
                    return;
                }
                APageListView listView = bVar.f19642f.getListView();
                RectF rectF = bVar.f19643g[0];
                if (listView.k((int) rectF.left, (int) rectF.top)) {
                    bVar.f19642f.invalidate();
                    return;
                }
                APageListView listView2 = bVar.f19642f.getListView();
                RectF rectF2 = bVar.f19643g[0];
                listView2.q((int) rectF2.left, (int) rectF2.top);
            }
        }

        @Override // android.os.AsyncTask
        public final void onPreExecute() {
            super.onPreExecute();
            b.this.f19642f.getControl().k();
        }

        @Override // android.os.AsyncTask
        public final void onProgressUpdate(Object[] objArr) {
            super.onProgressUpdate((Integer[]) objArr);
        }
    }

    public b(PDFView pDFView) {
        this.f19642f = pDFView;
        this.f19639b = Toast.makeText(pDFView.getContext(), "", 0);
        Paint paint = new Paint();
        this.f19638a = paint;
        paint.setColor(-2141891073);
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final void a() {
        this.f19643g = null;
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final void b() {
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final boolean c(String str) {
        if (str == null) {
            return false;
        }
        this.f19641e = str;
        this.d = this.f19642f.getCurrentPageNumber() - 1;
        e(1);
        return true;
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final boolean d() {
        if (this.f19641e == null) {
            return false;
        }
        int i10 = this.d;
        if (i10 == 0) {
            this.f19639b.setText(((z0.c) this.f19642f.getControl().i()).b("DIALOG_FIND_TO_BEGIN"));
            this.f19639b.show();
            return false;
        }
        this.d = i10 - 1;
        e(-1);
        return true;
    }

    public final void e(int i10) {
        g gVar = this.f19644h;
        if (gVar != null) {
            gVar.cancel(true);
            this.f19644h = null;
        }
        this.f19640c = false;
        this.f19643g = null;
        int pageCount = i10 > 0 ? this.f19642f.getPageCount() - this.d : this.d;
        this.f19642f.getControl().i().getClass();
        ProgressDialog progressDialog = new ProgressDialog(this.f19642f.getControl().q());
        progressDialog.setProgressStyle(1);
        progressDialog.setCancelable(false);
        progressDialog.setTitle(((z0.c) this.f19642f.getControl().i()).b("DIALOG_PDF_SEARCHING"));
        progressDialog.setMax(pageCount);
        progressDialog.setOnKeyListener(new a());
        AsyncTaskC0240b asyncTaskC0240b = new AsyncTaskC0240b(i10, progressDialog);
        this.f19644h = asyncTaskC0240b;
        asyncTaskC0240b.a(null, null);
    }

    @Override // androidx.appcompat.widget.wps.system.i
    public final boolean f() {
        if (this.f19641e == null) {
            return false;
        }
        if (this.d + 1 >= this.f19642f.getPageCount()) {
            this.f19639b.setText(((z0.c) this.f19642f.getControl().i()).b("DIALOG_FIND_TO_END"));
            this.f19639b.show();
            return false;
        }
        this.d++;
        e(1);
        return true;
    }
}
