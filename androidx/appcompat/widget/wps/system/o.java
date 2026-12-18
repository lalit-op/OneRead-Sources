package androidx.appcompat.widget.wps.system;

import android.graphics.Paint;
import android.view.View;
import androidx.appcompat.widget.wps.pg.control.Presentation;
import androidx.appcompat.widget.wps.system.beans.pagelist.APageListView;
import androidx.appcompat.widget.wps.wp.control.Word;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f2842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f2843b;

    public o(p pVar, boolean z10) {
        this.f2843b = pVar;
        this.f2842a = z10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        APageListView aPageListView;
        APageListView listView;
        Object objInvoke;
        p pVar = this.f2843b;
        try {
            View view = pVar.getView();
            if (view instanceof Presentation) {
                listView = ((Presentation) pVar.getView()).getView().getView();
            } else {
                listView = view instanceof Word ? ((Word) pVar.getView()).getPrintWord().getListView() : null;
            }
            if (listView != null) {
                try {
                    Method method = listView.getClass().getMethod("isHardwareAccelerated", null);
                    if (method != null && (objInvoke = method.invoke(listView, new Object[0])) != null && (objInvoke instanceof Boolean) && ((Boolean) objInvoke).booleanValue()) {
                        listView.getClass().getMethod("setLayerType", Integer.TYPE, Paint.class).invoke(listView, Integer.valueOf(listView.getClass().getField("LAYER_TYPE_SOFTWARE").getInt(null)), null);
                    }
                } catch (Exception e4) {
                    aPageListView = listView;
                    e = e4;
                    e.printStackTrace();
                    listView = aPageListView;
                }
            }
        } catch (Exception e10) {
            e = e10;
            aPageListView = null;
        }
        pVar.h(26, Boolean.FALSE);
        pVar.h(19, null);
        if (pVar.d != 3 || !this.f2842a) {
            pVar.f2848f.getClass();
        }
        if (listView != null) {
            listView.postInvalidate();
        }
    }
}
