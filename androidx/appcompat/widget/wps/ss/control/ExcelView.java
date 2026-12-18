package androidx.appcompat.widget.wps.ss.control;

import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.wps.fc.util.ViewUtil;
import androidx.appcompat.widget.wps.ss.sheetbar.SheetBar;
import androidx.appcompat.widget.wps.system.g;
import n2.d;
import n2.e;
import x1.a;
import z0.c;

/* JADX INFO: loaded from: classes.dex */
public class ExcelView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f2733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Spreadsheet f2734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SheetBar f2735c;
    public g d;

    public ExcelView(WPSViewerActivity wPSViewerActivity, String str, e eVar, g gVar) {
        super(wPSViewerActivity);
        this.f2733a = true;
        this.d = gVar;
        Spreadsheet spreadsheet = new Spreadsheet(wPSViewerActivity, str, eVar, gVar, this);
        this.f2734b = spreadsheet;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (a.f18667b == 2) {
            layoutParams.topMargin = ViewUtil.dip2px(wPSViewerActivity, 40.0f);
        }
        addView(spreadsheet, layoutParams);
    }

    public final void a(String str) {
        d dVarL;
        Spreadsheet spreadsheet = this.f2734b;
        String str2 = spreadsheet.f2741g;
        if ((str2 == null || !str2.equals(str)) && (dVarL = spreadsheet.f2744j.l(str)) != null) {
            spreadsheet.f2741g = str;
            spreadsheet.f2740f = spreadsheet.f2744j.m(dVarL);
            spreadsheet.i(dVarL);
        }
        d dVarL2 = spreadsheet.getWorkbook().l(str);
        if (dVarL2 == null) {
            return;
        }
        int iM = spreadsheet.getWorkbook().m(dVarL2);
        if (this.f2733a) {
            this.f2735c.a(iM, false);
        } else {
            ((c) this.d.i()).a(1073741828, Integer.valueOf(iM));
        }
    }

    public int getBottomBarHeight() {
        if (this.f2733a) {
            return this.f2735c.getHeight();
        }
        this.d.i().getClass();
        return 0;
    }

    public int getCurrentViewIndex() {
        return this.f2734b.getCurrentSheetNumber();
    }

    public w2.g getSheetView() {
        return this.f2734b.getSheetView();
    }

    public Spreadsheet getSpreadsheet() {
        return this.f2734b;
    }
}
