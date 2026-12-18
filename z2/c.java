package z2;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.MotionEvent;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListItem;

/* JADX INFO: loaded from: classes.dex */
public interface c {
    boolean a(MotionEvent motionEvent, byte b10);

    void b(APageListItem aPageListItem);

    APageListItem c(int i10);

    void d();

    boolean e();

    void f();

    void g(APageListItem aPageListItem, Bitmap bitmap);

    Object getModel();

    int getPageCount();

    byte getPageListViewMovingPosition();

    int getSavedPageCount();

    void h(float f10);

    void i();

    void j();

    Rect k(int i10);

    void l();

    void setDrawPictrue(boolean z10);
}
