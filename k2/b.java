package k2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import androidx.appcompat.widget.wps.ss.control.Spreadsheet;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f13207a;

    public b(a aVar) {
        this.f13207a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Spreadsheet spreadsheet;
        b1.b bVarB;
        a aVar = this.f13207a;
        if (aVar.f13195b || (spreadsheet = aVar.f13196c) == null || (bVarB = spreadsheet.f2743i.b()) == null) {
            return;
        }
        try {
            u1.c cVar = u1.c.f16393c;
            boolean z10 = cVar.f16396b;
            cVar.f16396b = true;
            z0.a aVar2 = (z0.a) bVarB;
            Bitmap bitmapB = aVar2.b(spreadsheet.getWidth(), spreadsheet.getHeight());
            if (bitmapB == null) {
                return;
            }
            Canvas canvas = new Canvas(bitmapB);
            float f10 = spreadsheet.f2745k.f17475e;
            if (bitmapB.getWidth() != spreadsheet.getWidth() || bitmapB.getHeight() != spreadsheet.getHeight()) {
                spreadsheet.f2745k.n(Math.min(bitmapB.getWidth() / spreadsheet.getWidth(), bitmapB.getHeight() / spreadsheet.getHeight()) * f10, true);
            }
            canvas.drawColor(-1);
            spreadsheet.f2745k.d(canvas);
            spreadsheet.f2743i.c().b().a(canvas, spreadsheet.f2740f, f10);
            aVar2.a(bitmapB);
            spreadsheet.f2745k.n(f10, true);
            cVar.f16396b = z10;
        } catch (Exception unused) {
        }
    }
}
