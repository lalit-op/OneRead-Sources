package androidx.appcompat.widget.wps.system;

import alldocumentreader.office.viewer.filereader.viewer.wps.WPSViewerActivity;
import android.content.Intent;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static ShapeDrawable f2861l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f2862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public u1.e f2863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t1.b f2864c;
    public l8.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c2.a f2865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public r1.b f2866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public n2.c f2867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q1.b f2868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f2869i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a2.a f2870j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public y2.a f2871k;

    public r(g gVar) {
        this.f2869i = gVar;
    }

    public static ShapeDrawable f() {
        if (f2861l == null) {
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f, 6.0f}, null, null));
            f2861l = shapeDrawable;
            shapeDrawable.getPaint().setColor(-1996519356);
        }
        return f2861l;
    }

    public static void i(WPSViewerActivity wPSViewerActivity, String str) {
        String string = "";
        if (!"".equals(str)) {
            StringBuffer stringBuffer = new StringBuffer("");
            try {
                for (byte b10 : str.getBytes("utf-8")) {
                    String hexString = Integer.toHexString(b10 & 255);
                    if (hexString.length() == 1) {
                        stringBuffer.append("0");
                    }
                    stringBuffer.append(hexString);
                }
                char[] charArray = stringBuffer.toString().toCharArray();
                stringBuffer.delete(0, stringBuffer.length());
                for (int i10 = 0; i10 < charArray.length; i10 += 2) {
                    stringBuffer.append("%");
                    stringBuffer.append(charArray[i10]);
                    stringBuffer.append(charArray[i10 + 1]);
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            string = stringBuffer.toString();
        }
        wPSViewerActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.google.com.hk/#hl=en&newwindow=1&safe=strict&site=&q=a-a-a-a&oq=a-a-a-a&aq=f&aqi=&aql=&gs_sm=3&gs_upl=1075l1602l0l1935l3l3l0l0l0l0l0l0ll0l0&gs_l=hp.3...1075l1602l0l1935l3l3l0l0l0l0l0l0ll0l0&bav=on.2,or.r_gc.r_pw.,cf.osb&fp=207f1fbbc21b7536&biw=1280&bih=876".replaceAll("a-a-a-a", string))));
    }

    public final a2.a a() {
        if (this.f2870j == null) {
            this.f2870j = new a2.a(this.f2869i);
        }
        return this.f2870j;
    }

    public final y2.a b() {
        if (this.f2871k == null) {
            this.f2871k = new y2.a();
        }
        return this.f2871k;
    }

    public final e c() {
        if (this.f2862a == null) {
            this.f2862a = new e(this);
        }
        return this.f2862a;
    }

    public final t1.b d() {
        if (this.f2864c == null) {
            this.f2864c = new t1.b(0);
        }
        return this.f2864c;
    }

    public final l8.c e() {
        if (this.d == null) {
            this.d = new l8.c(0);
        }
        return this.d;
    }

    public final u1.e g() {
        if (this.f2863b == null) {
            this.f2863b = new u1.e(this.f2869i);
        }
        return this.f2863b;
    }

    public final n2.c h() {
        if (this.f2867g == null) {
            this.f2867g = new n2.c(1);
        }
        return this.f2867g;
    }
}
