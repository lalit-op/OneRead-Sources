package z1;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.wps.fc.pdf.PDFLib;
import androidx.appcompat.widget.wps.pdf.PDFPageListItem;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import g2.g;

/* JADX INFO: loaded from: classes.dex */
public final class d extends g<e, Void, e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PDFPageListItem f19648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PDFPageListItem f19649b;

    public d(PDFPageListItem pDFPageListItem, PDFPageListItem pDFPageListItem2) {
        this.f19649b = pDFPageListItem;
        this.f19648a = pDFPageListItem2;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        e[] eVarArr = (e[]) objArr;
        try {
            PDFPageListItem pDFPageListItem = this.f19649b;
            PDFLib pDFLib = pDFPageListItem.t;
            e eVar = eVarArr[0];
            Bitmap bitmap = eVar.f19650a;
            int i10 = pDFPageListItem.f2784b;
            float f10 = eVar.f19651b;
            float f11 = eVar.f19652c;
            Rect rect = eVar.d;
            pDFLib.drawPageSync(bitmap, i10, f10, f11, rect.left, rect.top, rect.width(), eVarArr[0].d.height(), 1);
            return eVarArr[0];
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        e eVar = (e) obj;
        PDFPageListItem pDFPageListItem = this.f19649b;
        try {
            pDFPageListItem.f2684k = eVar.f19651b;
            pDFPageListItem.f2685l = eVar.f19652c;
            pDFPageListItem.f2691r = eVar.d;
            Drawable drawable = pDFPageListItem.f2689p.getDrawable();
            boolean z10 = drawable instanceof BitmapDrawable;
            Bitmap bitmap = eVar.f19650a;
            if (z10) {
                if (((BitmapDrawable) drawable).getBitmap() != null) {
                    while (!pDFPageListItem.t.isDrawPageSyncFinished()) {
                        try {
                            Thread.sleep(100L);
                        } catch (Exception unused) {
                        }
                    }
                    ((BitmapDrawable) drawable).getBitmap().recycle();
                }
                pDFPageListItem.f2786e.setDoRequstLayout(false);
                pDFPageListItem.f2689p.setImageBitmap(null);
                pDFPageListItem.f2689p.setImageBitmap(bitmap);
                pDFPageListItem.f2786e.setDoRequstLayout(true);
            }
            c cVar = pDFPageListItem.f2689p;
            Rect rect = pDFPageListItem.f2691r;
            cVar.layout(rect.left, rect.top, rect.right, rect.bottom);
            if (pDFPageListItem.f2689p.getParent() == null) {
                pDFPageListItem.addView(pDFPageListItem.f2689p);
                PDFPageListItem.c cVar2 = pDFPageListItem.f2692s;
                if (cVar2 != null) {
                    cVar2.bringToFront();
                }
            }
            pDFPageListItem.invalidate();
            APageListView aPageListView = pDFPageListItem.f2786e;
            if (aPageListView != null) {
                aPageListView.c(this.f19648a, bitmap);
            }
        } catch (Exception unused2) {
        }
    }
}
