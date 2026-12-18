package o1;

import a.i;
import a.j;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;
import java.util.ArrayList;
import p1.b;
import w1.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RectF f14940a = new RectF();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Path f14941b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f14942c = new ArrayList();
    public static final a d = new a();

    public static ArrayList a(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 0.1875f) + rect.top;
        float fWidth2 = (rect.width() * (-0.08333f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fWidth = j.b(fArr[0], rect.width(), rect.left);
            }
            if (fArr.length >= 2 && fArr[1] != null) {
                fHeight = j.b(fArr[1], rect.height(), rect.top);
            }
            if (fArr.length >= 3 && fArr[2] != null) {
                fWidth2 = j.b(fArr[2], rect.width(), rect.left);
            }
            if (fArr.length >= 4 && fArr[3] != null) {
                fHeight2 = j.b(fArr[3], rect.height(), rect.top);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4821b = bVar;
        bVar2.f4820a = path;
        bVar2.a(eVar.f17405i);
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth2, rect.top);
        path2.lineTo(fWidth2, rect.bottom);
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static ArrayList b(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 0.1875f) + rect.top;
        float fWidth2 = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight3 = (rect.height() * 0.1875f) + rect.top;
        float fWidth3 = (rect.width() * (-0.08333f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fWidth = j.b(fArr[0], rect.width(), rect.left);
            }
            if (fArr.length >= 2 && fArr[1] != null) {
                fHeight = j.b(fArr[1], rect.height(), rect.top);
            }
            if (fArr.length >= 3 && fArr[2] != null) {
                fWidth2 = j.b(fArr[2], rect.width(), rect.left);
            }
            if (fArr.length >= 4 && fArr[3] != null) {
                fHeight2 = j.b(fArr[3], rect.height(), rect.top);
            }
            if (fArr.length >= 5 && fArr[4] != null) {
                fWidth3 = j.b(fArr[4], rect.width(), rect.left);
            }
            if (fArr.length >= 6 && fArr[5] != null) {
                fHeight3 = j.b(fArr[5], rect.height(), rect.top);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        float f10 = fHeight3;
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4821b = bVar;
        bVar2.f4820a = path;
        bVar2.a(eVar.f17405i);
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth3, rect.top);
        path2.lineTo(fWidth3, rect.bottom);
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        path2.lineTo(fWidth3, f10);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static ArrayList c(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 0.1875f) + rect.top;
        float fWidth2 = (rect.width() * (-0.38333f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 4) {
            if (fArr[0] != null) {
                fWidth = j.b(fArr[0], rect.width(), rect.left);
            }
            if (fArr[1] != null) {
                fHeight = j.b(fArr[1], rect.height(), rect.top);
            }
            if (fArr[2] != null) {
                fWidth2 = j.b(fArr[2], rect.width(), rect.left);
            }
            if (fArr[3] != null) {
                fHeight2 = j.b(fArr[3], rect.height(), rect.top);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4821b = bVar;
        bVar2.f4820a = path;
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        bVarB.a(eVar.f17405i);
        bVarB.f4820a = path2;
        arrayList.add(bVarB);
        return arrayList;
    }

    public static ArrayList d(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 0.1875f) + rect.top;
        float fWidth2 = (rect.width() * (-0.08333f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fWidth = j.b(fArr[0], rect.width(), rect.left);
            }
            if (fArr.length >= 2 && fArr[1] != null) {
                fHeight = j.b(fArr[1], rect.height(), rect.top);
            }
            if (fArr.length >= 3 && fArr[2] != null) {
                fWidth2 = j.b(fArr[2], rect.width(), rect.left);
            }
            if (fArr.length >= 4 && fArr[3] != null) {
                fHeight2 = j.b(fArr[3], rect.height(), rect.top);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4821b = bVar;
        bVar2.f4820a = path;
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth2, rect.top);
        path2.lineTo(fWidth2, rect.bottom);
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static ArrayList e(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 0.1875f) + rect.top;
        float fWidth2 = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight3 = (rect.height() * 0.1875f) + rect.top;
        float fWidth3 = (rect.width() * (-0.08333f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fWidth = j.b(fArr[0], rect.width(), rect.left);
            }
            if (fArr.length >= 2 && fArr[1] != null) {
                fHeight = j.b(fArr[1], rect.height(), rect.top);
            }
            if (fArr.length >= 3 && fArr[2] != null) {
                fWidth2 = j.b(fArr[2], rect.width(), rect.left);
            }
            if (fArr.length >= 4 && fArr[3] != null) {
                fHeight2 = j.b(fArr[3], rect.height(), rect.top);
            }
            if (fArr.length >= 5 && fArr[4] != null) {
                fWidth3 = j.b(fArr[4], rect.width(), rect.left);
            }
            if (fArr.length >= 6 && fArr[5] != null) {
                fHeight3 = j.b(fArr[5], rect.height(), rect.top);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4821b = bVar;
        bVar2.f4820a = path;
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth3, rect.top);
        path2.lineTo(fWidth3, rect.bottom);
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        path2.lineTo(fWidth3, fHeight3);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static ArrayList f(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 0.1875f) + rect.top;
        float fWidth2 = (rect.width() * (-0.08333f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fWidth = j.b(fArr[0], rect.width(), rect.left);
            }
            if (fArr.length >= 2 && fArr[1] != null) {
                fHeight = j.b(fArr[1], rect.height(), rect.top);
            }
            if (fArr.length >= 3 && fArr[2] != null) {
                fWidth2 = j.b(fArr[2], rect.width(), rect.left);
            }
            if (fArr.length >= 4 && fArr[3] != null) {
                fHeight2 = j.b(fArr[3], rect.height(), rect.top);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4821b = bVar;
        bVar2.f4820a = path;
        bVar2.a(eVar.f17405i);
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static ArrayList g(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 0.1875f) + rect.top;
        float fWidth2 = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight3 = (rect.height() * 0.1875f) + rect.top;
        float fWidth3 = (rect.width() * (-0.08333f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fWidth = j.b(fArr[0], rect.width(), rect.left);
            }
            if (fArr.length >= 2 && fArr[1] != null) {
                fHeight = j.b(fArr[1], rect.height(), rect.top);
            }
            if (fArr.length >= 3 && fArr[2] != null) {
                fWidth2 = j.b(fArr[2], rect.width(), rect.left);
            }
            if (fArr.length >= 4 && fArr[3] != null) {
                fHeight2 = j.b(fArr[3], rect.height(), rect.top);
            }
            if (fArr.length >= 5 && fArr[4] != null) {
                fWidth3 = j.b(fArr[4], rect.width(), rect.left);
            }
            if (fArr.length >= 6 && fArr[5] != null) {
                fHeight3 = j.b(fArr[5], rect.height(), rect.top);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        float f10 = fWidth3;
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4821b = bVar;
        bVar2.f4820a = path;
        bVar2.a(eVar.f17405i);
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        path2.lineTo(f10, fHeight3);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static ArrayList h(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 0.1875f) + rect.top;
        float fWidth2 = (rect.width() * (-0.08333f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fWidth = j.b(fArr[0], rect.width(), rect.left);
            }
            if (fArr.length >= 2 && fArr[1] != null) {
                fHeight = j.b(fArr[1], rect.height(), rect.top);
            }
            if (fArr.length >= 3 && fArr[2] != null) {
                fWidth2 = j.b(fArr[2], rect.width(), rect.left);
            }
            if (fArr.length >= 4 && fArr[3] != null) {
                fHeight2 = j.b(fArr[3], rect.height(), rect.top);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4821b = bVar;
        bVar2.f4820a = path;
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static ArrayList i(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 0.1875f) + rect.top;
        float fWidth2 = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight3 = (rect.height() * 0.1875f) + rect.top;
        float fWidth3 = (rect.width() * (-0.08333f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 1) {
            if (fArr[0] != null) {
                fWidth = j.b(fArr[0], rect.width(), rect.left);
            }
            if (fArr.length >= 2 && fArr[1] != null) {
                fHeight = j.b(fArr[1], rect.height(), rect.top);
            }
            if (fArr.length >= 3 && fArr[2] != null) {
                fWidth2 = j.b(fArr[2], rect.width(), rect.left);
            }
            if (fArr.length >= 4 && fArr[3] != null) {
                fHeight2 = j.b(fArr[3], rect.height(), rect.top);
            }
            if (fArr.length >= 5 && fArr[4] != null) {
                fWidth3 = j.b(fArr[4], rect.width(), rect.left);
            }
            if (fArr.length >= 6 && fArr[5] != null) {
                fHeight3 = j.b(fArr[5], rect.height(), rect.top);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4821b = bVar;
        bVar2.f4820a = path;
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        path2.lineTo(fWidth3, fHeight3);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static Path j(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 1.125f) + rect.top;
        float fWidth2 = (rect.width() * (-0.38333f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 4) {
            if (fArr[0] != null) {
                fHeight = j.b(fArr[0], rect.height(), rect.top);
            }
            if (fArr[1] != null) {
                fWidth = j.b(fArr[1], rect.width(), rect.left);
            }
            if (fArr[2] != null) {
                fHeight2 = j.b(fArr[2], rect.height(), rect.top);
            }
            if (fArr[3] != null) {
                fWidth2 = j.b(fArr[3], rect.width(), rect.left);
            }
        }
        Path path = f14941b;
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        path.moveTo(fWidth, rect.top);
        path.lineTo(fWidth, rect.bottom);
        path.moveTo(fWidth, fHeight);
        path.lineTo(fWidth2, fHeight2);
        return path;
    }

    public static ArrayList k(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 0.1875f) + rect.top;
        float fWidth2 = (rect.width() * (-0.16667f)) + rect.left;
        float fHeight3 = (rect.height() * 1.125f) + rect.top;
        float fWidth3 = (rect.width() * (-0.46667f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 6) {
            if (fArr[0] != null) {
                fHeight = j.b(fArr[0], rect.height(), rect.top);
            }
            if (fArr[1] != null) {
                fWidth = j.b(fArr[1], rect.width(), rect.left);
            }
            if (fArr[2] != null) {
                fHeight2 = j.b(fArr[2], rect.height(), rect.top);
            }
            if (fArr[3] != null) {
                fWidth2 = j.b(fArr[3], rect.width(), rect.left);
            }
            if (fArr[4] != null) {
                fHeight3 = j.b(fArr[4], rect.height(), rect.top);
            }
            if (fArr[5] != null) {
                fWidth3 = j.b(fArr[5], rect.width(), rect.left);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        float f10 = fHeight3;
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4821b = bVar;
        bVar2.f4820a = path;
        bVar2.a(eVar.f17405i);
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth, rect.top);
        path2.lineTo(fWidth, rect.bottom);
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        path2.lineTo(fWidth3, f10);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static ArrayList l(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 0.1875f) + rect.top;
        float fWidth2 = (rect.width() * (-0.16667f)) + rect.left;
        float fHeight3 = (rect.height() * 1.0f) + rect.top;
        float fWidth3 = (rect.width() * (-0.16667f)) + rect.left;
        float fHeight4 = (rect.height() * 1.12963f) + rect.top;
        float fWidth4 = (rect.width() * (-0.08333f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 8) {
            if (fArr[0] != null) {
                fHeight = j.b(fArr[0], rect.height(), rect.top);
            }
            if (fArr[1] != null) {
                fWidth = j.b(fArr[1], rect.width(), rect.left);
            }
            if (fArr[2] != null) {
                fHeight2 = j.b(fArr[2], rect.height(), rect.top);
            }
            if (fArr[3] != null) {
                fWidth2 = j.b(fArr[3], rect.width(), rect.left);
            }
            if (fArr[4] != null) {
                fHeight3 = j.b(fArr[4], rect.height(), rect.top);
            }
            if (fArr[5] != null) {
                fWidth3 = j.b(fArr[5], rect.width(), rect.left);
            }
            if (fArr[6] != null) {
                fHeight4 = j.b(fArr[6], rect.height(), rect.top);
            }
            if (fArr[7] != null) {
                fWidth4 = j.b(fArr[7], rect.width(), rect.left);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        float f10 = fHeight4;
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4821b = bVar;
        bVar2.f4820a = path;
        bVar2.a(eVar.f17405i);
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth, rect.top);
        path2.lineTo(fWidth, rect.bottom);
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        path2.lineTo(fWidth3, fHeight3);
        path2.lineTo(fWidth4, f10);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static ArrayList m(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 1.125f) + rect.top;
        float fWidth2 = (rect.width() * (-0.38333f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 4) {
            if (fArr[0] != null) {
                fHeight = j.b(fArr[0], rect.height(), rect.top);
            }
            if (fArr[1] != null) {
                fWidth = j.b(fArr[1], rect.width(), rect.left);
            }
            if (fArr[2] != null) {
                fHeight2 = j.b(fArr[2], rect.height(), rect.top);
            }
            if (fArr[3] != null) {
                fWidth2 = j.b(fArr[3], rect.width(), rect.left);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4821b = bVar;
        bVar2.f4820a = path;
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth, rect.top);
        path2.lineTo(fWidth, rect.bottom);
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static ArrayList n(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 0.1875f) + rect.top;
        float fWidth2 = (rect.width() * (-0.16667f)) + rect.left;
        float fHeight3 = (rect.height() * 1.125f) + rect.top;
        float fWidth3 = (rect.width() * (-0.46667f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 6) {
            if (fArr[0] != null) {
                fHeight = j.b(fArr[0], rect.height(), rect.top);
            }
            if (fArr[1] != null) {
                fWidth = j.b(fArr[1], rect.width(), rect.left);
            }
            if (fArr[2] != null) {
                fHeight2 = j.b(fArr[2], rect.height(), rect.top);
            }
            if (fArr[3] != null) {
                fWidth2 = j.b(fArr[3], rect.width(), rect.left);
            }
            if (fArr[4] != null) {
                fHeight3 = j.b(fArr[4], rect.height(), rect.top);
            }
            if (fArr[5] != null) {
                fWidth3 = j.b(fArr[5], rect.width(), rect.left);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4820a = path;
        bVar2.f4821b = bVar;
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth, rect.top);
        path2.lineTo(fWidth, rect.bottom);
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        path2.lineTo(fWidth3, fHeight3);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static ArrayList o(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 0.1875f) + rect.top;
        float fWidth2 = (rect.width() * (-0.16667f)) + rect.left;
        float fHeight3 = (rect.height() * 1.0f) + rect.top;
        float fWidth3 = (rect.width() * (-0.16667f)) + rect.left;
        float fHeight4 = (rect.height() * 1.12963f) + rect.top;
        float fWidth4 = (rect.width() * (-0.08333f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 8) {
            if (fArr[0] != null) {
                fHeight = j.b(fArr[0], rect.height(), rect.top);
            }
            if (fArr[1] != null) {
                fWidth = j.b(fArr[1], rect.width(), rect.left);
            }
            if (fArr[2] != null) {
                fHeight2 = j.b(fArr[2], rect.height(), rect.top);
            }
            if (fArr[3] != null) {
                fWidth2 = j.b(fArr[3], rect.width(), rect.left);
            }
            if (fArr[4] != null) {
                fHeight3 = j.b(fArr[4], rect.height(), rect.top);
            }
            if (fArr[5] != null) {
                fWidth3 = j.b(fArr[5], rect.width(), rect.left);
            }
            if (fArr[6] != null) {
                fHeight4 = j.b(fArr[6], rect.height(), rect.top);
            }
            if (fArr[7] != null) {
                fWidth4 = j.b(fArr[7], rect.width(), rect.left);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4820a = path;
        bVar2.f4821b = bVar;
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth, rect.top);
        path2.lineTo(fWidth, rect.bottom);
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        path2.lineTo(fWidth3, fHeight3);
        path2.lineTo(fWidth4, fHeight4);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static Path p(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 1.125f) + rect.top;
        float fWidth2 = (rect.width() * (-0.38333f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 4) {
            if (fArr[0] != null) {
                fHeight = j.b(fArr[0], rect.height(), rect.top);
            }
            if (fArr[1] != null) {
                fWidth = j.b(fArr[1], rect.width(), rect.left);
            }
            if (fArr[2] != null) {
                fHeight2 = j.b(fArr[2], rect.height(), rect.top);
            }
            if (fArr[3] != null) {
                fWidth2 = j.b(fArr[3], rect.width(), rect.left);
            }
        }
        Path path = f14941b;
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        path.moveTo(fWidth, fHeight);
        path.lineTo(fWidth2, fHeight2);
        return path;
    }

    public static ArrayList q(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 0.1875f) + rect.top;
        float fWidth2 = (rect.width() * (-0.16667f)) + rect.left;
        float fHeight3 = (rect.height() * 1.125f) + rect.top;
        float fWidth3 = (rect.width() * (-0.46667f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 6) {
            if (fArr[0] != null) {
                fHeight = j.b(fArr[0], rect.height(), rect.top);
            }
            if (fArr[1] != null) {
                fWidth = j.b(fArr[1], rect.width(), rect.left);
            }
            if (fArr[2] != null) {
                fHeight2 = j.b(fArr[2], rect.height(), rect.top);
            }
            if (fArr[3] != null) {
                fWidth2 = j.b(fArr[3], rect.width(), rect.left);
            }
            if (fArr[4] != null) {
                fHeight3 = j.b(fArr[4], rect.height(), rect.top);
            }
            if (fArr[5] != null) {
                fWidth3 = j.b(fArr[5], rect.width(), rect.left);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        float f10 = fHeight3;
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4821b = bVar;
        bVar2.f4820a = path;
        bVar2.a(eVar.f17405i);
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        path2.lineTo(fWidth3, f10);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static ArrayList r(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 0.1875f) + rect.top;
        float fWidth2 = (rect.width() * (-0.16667f)) + rect.left;
        float fHeight3 = (rect.height() * 1.0f) + rect.top;
        float fWidth3 = (rect.width() * (-0.16667f)) + rect.left;
        float fHeight4 = (rect.height() * 1.12963f) + rect.top;
        float fWidth4 = (rect.width() * (-0.08333f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 8) {
            if (fArr[0] != null) {
                fHeight = j.b(fArr[0], rect.height(), rect.top);
            }
            if (fArr[1] != null) {
                fWidth = j.b(fArr[1], rect.width(), rect.left);
            }
            if (fArr[2] != null) {
                fHeight2 = j.b(fArr[2], rect.height(), rect.top);
            }
            if (fArr[3] != null) {
                fWidth2 = j.b(fArr[3], rect.width(), rect.left);
            }
            if (fArr[4] != null) {
                fHeight3 = j.b(fArr[4], rect.height(), rect.top);
            }
            if (fArr[5] != null) {
                fWidth3 = j.b(fArr[5], rect.width(), rect.left);
            }
            if (fArr[6] != null) {
                fHeight4 = j.b(fArr[6], rect.height(), rect.top);
            }
            if (fArr[7] != null) {
                fWidth4 = j.b(fArr[7], rect.width(), rect.left);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4821b = bVar;
        bVar2.f4820a = path;
        bVar2.a(eVar.f17405i);
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        path2.lineTo(fWidth3, fHeight3);
        path2.lineTo(fWidth4, fHeight4);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static ArrayList s(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 1.125f) + rect.top;
        float fWidth2 = (rect.width() * (-0.38333f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 4) {
            if (fArr[0] != null) {
                fHeight = j.b(fArr[0], rect.height(), rect.top);
            }
            if (fArr[1] != null) {
                fWidth = j.b(fArr[1], rect.width(), rect.left);
            }
            if (fArr[2] != null) {
                fHeight2 = j.b(fArr[2], rect.height(), rect.top);
            }
            if (fArr[3] != null) {
                fWidth2 = j.b(fArr[3], rect.width(), rect.left);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4820a = path;
        bVar2.f4821b = bVar;
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static ArrayList t(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 0.1875f) + rect.top;
        float fWidth2 = (rect.width() * (-0.16667f)) + rect.left;
        float fHeight3 = (rect.height() * 1.125f) + rect.top;
        float fWidth3 = (rect.width() * (-0.46667f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 6) {
            if (fArr[0] != null) {
                fHeight = j.b(fArr[0], rect.height(), rect.top);
            }
            if (fArr[1] != null) {
                fWidth = j.b(fArr[1], rect.width(), rect.left);
            }
            if (fArr[2] != null) {
                fHeight2 = j.b(fArr[2], rect.height(), rect.top);
            }
            if (fArr[3] != null) {
                fWidth2 = j.b(fArr[3], rect.width(), rect.left);
            }
            if (fArr[4] != null) {
                fHeight3 = j.b(fArr[4], rect.height(), rect.top);
            }
            if (fArr[5] != null) {
                fWidth3 = j.b(fArr[5], rect.width(), rect.left);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4820a = path;
        bVar2.f4821b = bVar;
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        path2.lineTo(fWidth3, fHeight3);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static ArrayList u(e eVar, Rect rect) {
        float fHeight = (rect.height() * 0.1875f) + rect.top;
        float fWidth = (rect.width() * (-0.08333f)) + rect.left;
        float fHeight2 = (rect.height() * 0.1875f) + rect.top;
        float fWidth2 = (rect.width() * (-0.16667f)) + rect.left;
        float fHeight3 = (rect.height() * 1.0f) + rect.top;
        float fWidth3 = (rect.width() * (-0.16667f)) + rect.left;
        float fHeight4 = (rect.height() * 1.12963f) + rect.top;
        float fWidth4 = (rect.width() * (-0.08333f)) + rect.left;
        Float[] fArr = eVar.f17412l;
        if (fArr != null && fArr.length >= 8) {
            if (fArr[0] != null) {
                fHeight = j.b(fArr[0], rect.height(), rect.top);
            }
            if (fArr[1] != null) {
                fWidth = j.b(fArr[1], rect.width(), rect.left);
            }
            if (fArr[2] != null) {
                fHeight2 = j.b(fArr[2], rect.height(), rect.top);
            }
            if (fArr[3] != null) {
                fWidth2 = j.b(fArr[3], rect.width(), rect.left);
            }
            if (fArr[4] != null) {
                fHeight3 = j.b(fArr[4], rect.height(), rect.top);
            }
            if (fArr[5] != null) {
                fWidth3 = j.b(fArr[5], rect.width(), rect.left);
            }
            if (fArr[6] != null) {
                fHeight4 = j.b(fArr[6], rect.height(), rect.top);
            }
            if (fArr[7] != null) {
                fWidth4 = j.b(fArr[7], rect.width(), rect.left);
            }
        }
        b bVar = eVar.f17400c;
        c1.b bVar2 = new c1.b();
        Path path = new Path();
        path.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
        bVar2.f4820a = path;
        bVar2.f4821b = bVar;
        ArrayList arrayList = f14942c;
        c1.b bVarB = a.a.b(arrayList, bVar2);
        Path path2 = new Path();
        path2.moveTo(fWidth, fHeight);
        path2.lineTo(fWidth2, fHeight2);
        path2.lineTo(fWidth3, fHeight3);
        path2.lineTo(fWidth4, fHeight4);
        bVarB.f4820a = path2;
        bVarB.a(eVar.f17405i);
        arrayList.add(bVarB);
        return arrayList;
    }

    public static Path v(e eVar, Rect rect) {
        int iRound;
        float fHeight;
        float fFloatValue;
        RectF rectF = f14940a;
        rectF.set(0.0f, 160.0f, 90.0f, 285.0f);
        Path path = f14941b;
        path.arcTo(rectF, 120.0f, 148.0f);
        rectF.set(41.0f, 44.0f, 188.0f, 250.0f);
        path.arcTo(rectF, 172.5f, 127.5f);
        rectF.set(140.0f, 14.0f, 264.0f, 220.0f);
        path.arcTo(rectF, 218.0f, 90.0f);
        rectF.set(230.0f, 0.0f, 340.0f, 210.0f);
        path.arcTo(rectF, 219.0f, 92.0f);
        rectF.set(296.0f, 0.0f, 428.0f, 246.0f);
        path.arcTo(rectF, 232.0f, 101.0f);
        rectF.set(342.0f, 60.0f, 454.0f, 214.0f);
        path.arcTo(rectF, 293.0f, 89.0f);
        rectF.set(324.0f, 130.0f, 468.0f, 327.0f);
        path.arcTo(rectF, 319.0f, 119.0f);
        rectF.set(280.0f, 240.0f, 405.0f, 412.0f);
        path.arcTo(rectF, 1.0f, 122.0f);
        rectF.set(168.0f, 274.0f, 312.0f, 468.0f);
        path.arcTo(rectF, 16.0f, 130.0f);
        rectF.set(57.0f, 249.0f, 213.0f, 441.0f);
        path.arcTo(rectF, 56.0f, 74.0f);
        rectF.set(11.0f, 259.0f, 99.0f, 386.0f);
        path.arcTo(rectF, 84.0f, 140.0f);
        path.close();
        Matrix matrix = new Matrix();
        matrix.postScale(rect.width() / 468.0f, rect.height() / 468.0f);
        path.transform(matrix);
        path.offset(rect.left, rect.top);
        Float[] fArr = eVar.f17412l;
        float fHeight2 = 0.7f;
        int iRound2 = 0;
        if (eVar.f17413m) {
            if (fArr == null || fArr.length < 2) {
                iRound = Math.round(rect.width() * (-0.2f));
                fHeight = rect.height();
                fHeight2 = 0.6f;
            } else {
                if (fArr[0] != null) {
                    iRound = i.e(fArr[0], rect.width());
                } else {
                    iRound = 0;
                }
                if (fArr[1] != null) {
                    fHeight2 = rect.height();
                    fHeight = fArr[1].floatValue();
                }
            }
            fFloatValue = fHeight * fHeight2;
            iRound2 = Math.round(fFloatValue);
        } else if (fArr == null || fArr.length < 2) {
            iRound = Math.round(rect.width() * (-0.433f));
            fHeight = rect.height();
            fFloatValue = fHeight * fHeight2;
            iRound2 = Math.round(fFloatValue);
        } else {
            if (fArr[0] != null) {
                iRound = Math.round((fArr[0].floatValue() * rect.width()) - (rect.width() / 2));
            } else {
                iRound = 0;
            }
            if (fArr[1] != null) {
                fFloatValue = (fArr[1].floatValue() * rect.height()) - (rect.height() / 2);
                iRound2 = Math.round(fFloatValue);
            }
        }
        double d10 = iRound;
        double d11 = iRound2;
        double dAcos = (Math.acos(d10 / Math.sqrt((d11 * d11) + (d10 * d10))) * 180.0d) / 3.141592653589793d;
        if (d11 < 0.0d) {
            dAcos = 360.0d - dAcos;
        }
        int iWidth = rect.width() / 2;
        int iHeight = rect.height() / 2;
        double d12 = (3.141592653589793d * dAcos) / 180.0d;
        float fSqrt = (float) (((double) (iWidth * iHeight)) / Math.sqrt(Math.pow(((double) iWidth) * Math.tan(d12), 2.0d) + Math.pow(iHeight, 2.0d)));
        if (dAcos > 90.0d && dAcos < 270.0d) {
            fSqrt = -fSqrt;
        }
        float fTan = (float) (Math.tan(d12) * ((double) fSqrt));
        float fCenterX = rect.centerX() + iRound;
        float fCenterY = rect.centerY() + iRound2;
        float fCenterX2 = rect.centerX() + fSqrt;
        float fCenterY2 = rect.centerY() + fTan;
        float fMin = Math.min(rect.width(), rect.height()) / 468.0f;
        path.addCircle(fCenterX, fCenterY, 16.0f * fMin, Path.Direction.CW);
        float f10 = fCenterX - fCenterX2;
        float f11 = fCenterY - fCenterY2;
        path.addCircle((f10 * 0.7f) + fCenterX2, (0.7f * f11) + fCenterY2, 24.0f * fMin, Path.Direction.CW);
        path.addCircle((f10 * 0.3f) + fCenterX2, (f11 * 0.3f) + fCenterY2, fMin * 40.0f, Path.Direction.CW);
        return path;
    }

    public static Object w(e eVar, Rect rect) {
        float fExactCenterX;
        float fExactCenterX2;
        float fExactCenterY;
        float f10;
        float f11;
        float fExactCenterY2;
        float f12;
        ArrayList arrayList = f14942c;
        arrayList.clear();
        Path path = f14941b;
        path.reset();
        int i10 = eVar.f17411k;
        if (i10 == 106) {
            return v(eVar, rect);
        }
        switch (i10) {
            case 41:
                return eVar.f17413m ? t(eVar, rect) : h(eVar, rect);
            case 42:
                return eVar.f17413m ? u(eVar, rect) : i(eVar, rect);
            case 43:
                float fHeight = (rect.height() * 0.1875f) + rect.top;
                float fWidth = (rect.width() * (-0.08333f)) + rect.left;
                float fHeight2 = (rect.height() * 0.1875f) + rect.top;
                float fWidth2 = (rect.width() * (-0.16667f)) + rect.left;
                float fHeight3 = (rect.height() * 0.1875f) + rect.top;
                float fWidth3 = (rect.width() * 1.08333f) + rect.left;
                float fHeight4 = (rect.height() * 0.1875f) + rect.top;
                float fWidth4 = (rect.width() * 1.08333f) + rect.left;
                Float[] fArr = eVar.f17412l;
                if (fArr != null && fArr.length >= 1) {
                    if (fArr[0] != null) {
                        fWidth = j.b(fArr[0], rect.width(), rect.left);
                    }
                    if (fArr.length >= 2 && fArr[1] != null) {
                        fHeight = j.b(fArr[1], rect.height(), rect.top);
                    }
                    if (fArr.length >= 3 && fArr[2] != null) {
                        fWidth2 = j.b(fArr[2], rect.width(), rect.left);
                    }
                    if (fArr.length >= 4 && fArr[3] != null) {
                        fHeight2 = j.b(fArr[3], rect.height(), rect.top);
                    }
                    if (fArr.length >= 5 && fArr[4] != null) {
                        fWidth3 = j.b(fArr[4], rect.width(), rect.left);
                    }
                    if (fArr.length >= 6 && fArr[5] != null) {
                        fHeight3 = j.b(fArr[5], rect.height(), rect.top);
                    }
                    if (fArr.length >= 7 && fArr[6] != null) {
                        fWidth4 = j.b(fArr[6], rect.width(), rect.left);
                    }
                    if (fArr.length >= 8 && fArr[7] != null) {
                        fHeight4 = j.b(fArr[7], rect.height(), rect.top);
                    }
                }
                b bVar = eVar.f17400c;
                c1.b bVar2 = new c1.b();
                Path path2 = new Path();
                path2.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                bVar2.f4821b = bVar;
                bVar2.f4820a = path2;
                c1.b bVarB = a.a.b(arrayList, bVar2);
                Path path3 = new Path();
                path3.moveTo(fWidth, fHeight);
                path3.lineTo(fWidth2, fHeight2);
                path3.lineTo(fWidth3, fHeight3);
                path3.lineTo(fWidth4, fHeight4);
                bVarB.f4820a = path3;
                bVarB.a(eVar.f17405i);
                arrayList.add(bVarB);
                return arrayList;
            case 44:
                return eVar.f17413m ? n(eVar, rect) : d(eVar, rect);
            case 45:
                return eVar.f17413m ? o(eVar, rect) : e(eVar, rect);
            case 46:
                float fHeight5 = (rect.height() * 0.1875f) + rect.top;
                float fWidth5 = (rect.width() * (-0.08333f)) + rect.left;
                float fHeight6 = (rect.height() * 0.1875f) + rect.top;
                float fWidth6 = (rect.width() * (-0.16667f)) + rect.left;
                float fHeight7 = (rect.height() * 0.1875f) + rect.top;
                float fWidth7 = (rect.width() * 1.08333f) + rect.left;
                float fHeight8 = (rect.height() * 0.1875f) + rect.top;
                float fWidth8 = (rect.width() * 1.08333f) + rect.left;
                Float[] fArr2 = eVar.f17412l;
                if (fArr2 != null && fArr2.length >= 1) {
                    if (fArr2[0] != null) {
                        fWidth5 = j.b(fArr2[0], rect.width(), rect.left);
                    }
                    if (fArr2.length >= 2 && fArr2[1] != null) {
                        fHeight5 = j.b(fArr2[1], rect.height(), rect.top);
                    }
                    if (fArr2.length >= 3 && fArr2[2] != null) {
                        fWidth6 = j.b(fArr2[2], rect.width(), rect.left);
                    }
                    if (fArr2.length >= 4 && fArr2[3] != null) {
                        fHeight6 = j.b(fArr2[3], rect.height(), rect.top);
                    }
                    if (fArr2.length >= 5 && fArr2[4] != null) {
                        fWidth7 = j.b(fArr2[4], rect.width(), rect.left);
                    }
                    if (fArr2.length >= 6 && fArr2[5] != null) {
                        fHeight7 = j.b(fArr2[5], rect.height(), rect.top);
                    }
                    if (fArr2.length >= 7 && fArr2[6] != null) {
                        fWidth8 = j.b(fArr2[6], rect.width(), rect.left);
                    }
                    if (fArr2.length >= 8 && fArr2[7] != null) {
                        fHeight8 = j.b(fArr2[7], rect.height(), rect.top);
                    }
                }
                b bVar3 = eVar.f17400c;
                c1.b bVar4 = new c1.b();
                Path path4 = new Path();
                path4.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                bVar4.f4821b = bVar3;
                bVar4.f4820a = path4;
                c1.b bVarB2 = a.a.b(arrayList, bVar4);
                Path path5 = new Path();
                path5.moveTo(fWidth8, rect.top);
                path5.lineTo(fWidth8, rect.bottom);
                path5.moveTo(fWidth5, fHeight5);
                path5.lineTo(fWidth6, fHeight6);
                path5.lineTo(fWidth7, fHeight7);
                path5.lineTo(fWidth8, fHeight8);
                bVarB2.f4820a = path5;
                bVarB2.a(eVar.f17405i);
                arrayList.add(bVarB2);
                return arrayList;
            case 47:
                return eVar.f17413m ? q(eVar, rect) : f(eVar, rect);
            case 48:
                return eVar.f17413m ? r(eVar, rect) : g(eVar, rect);
            case 49:
                float fHeight9 = (rect.height() * 0.1875f) + rect.top;
                float fWidth9 = (rect.width() * (-0.08333f)) + rect.left;
                float fHeight10 = (rect.height() * 0.1875f) + rect.top;
                float fWidth10 = (rect.width() * (-0.16667f)) + rect.left;
                float fHeight11 = (rect.height() * 0.1875f) + rect.top;
                float fWidth11 = (rect.width() * 1.08333f) + rect.left;
                float fHeight12 = (rect.height() * 0.1875f) + rect.top;
                float fWidth12 = (rect.width() * 1.08333f) + rect.left;
                Float[] fArr3 = eVar.f17412l;
                if (fArr3 != null && fArr3.length >= 1) {
                    if (fArr3[0] != null) {
                        fWidth9 = j.b(fArr3[0], rect.width(), rect.left);
                    }
                    if (fArr3.length >= 2 && fArr3[1] != null) {
                        fHeight9 = j.b(fArr3[1], rect.height(), rect.top);
                    }
                    if (fArr3.length >= 3 && fArr3[2] != null) {
                        fWidth10 = j.b(fArr3[2], rect.width(), rect.left);
                    }
                    if (fArr3.length >= 4 && fArr3[3] != null) {
                        fHeight10 = j.b(fArr3[3], rect.height(), rect.top);
                    }
                    if (fArr3.length >= 5 && fArr3[4] != null) {
                        fWidth11 = j.b(fArr3[4], rect.width(), rect.left);
                    }
                    if (fArr3.length >= 6 && fArr3[5] != null) {
                        fHeight11 = j.b(fArr3[5], rect.height(), rect.top);
                    }
                    if (fArr3.length >= 7 && fArr3[6] != null) {
                        fWidth12 = j.b(fArr3[6], rect.width(), rect.left);
                    }
                    if (fArr3.length >= 8 && fArr3[7] != null) {
                        fHeight12 = j.b(fArr3[7], rect.height(), rect.top);
                    }
                }
                b bVar5 = eVar.f17400c;
                c1.b bVar6 = new c1.b();
                Path path6 = new Path();
                path6.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                bVar6.f4821b = bVar5;
                bVar6.f4820a = path6;
                bVar6.a(eVar.f17405i);
                arrayList.add(bVar6);
                c1.b bVar7 = new c1.b();
                Path path7 = new Path();
                path7.moveTo(fWidth9, fHeight9);
                path7.lineTo(fWidth10, fHeight10);
                path7.lineTo(fWidth11, fHeight11);
                path7.lineTo(fWidth12, fHeight12);
                bVar7.f4820a = path7;
                bVar7.a(eVar.f17405i);
                arrayList.add(bVar7);
                return arrayList;
            case 50:
                return eVar.f17413m ? k(eVar, rect) : a(eVar, rect);
            case 51:
                return eVar.f17413m ? l(eVar, rect) : b(eVar, rect);
            case 52:
                float fHeight13 = (rect.height() * 0.1875f) + rect.top;
                float fWidth13 = (rect.width() * (-0.08333f)) + rect.left;
                float fHeight14 = (rect.height() * 0.1875f) + rect.top;
                float fWidth14 = (rect.width() * (-0.16667f)) + rect.left;
                float fHeight15 = (rect.height() * 0.1875f) + rect.top;
                float fWidth15 = (rect.width() * 1.08333f) + rect.left;
                float fHeight16 = (rect.height() * 0.1875f) + rect.top;
                float fWidth16 = (rect.width() * 1.08333f) + rect.left;
                Float[] fArr4 = eVar.f17412l;
                if (fArr4 != null && fArr4.length >= 1) {
                    if (fArr4[0] != null) {
                        fWidth13 = j.b(fArr4[0], rect.width(), rect.left);
                    }
                    if (fArr4.length >= 2 && fArr4[1] != null) {
                        fHeight13 = j.b(fArr4[1], rect.height(), rect.top);
                    }
                    if (fArr4.length >= 3 && fArr4[2] != null) {
                        fWidth14 = j.b(fArr4[2], rect.width(), rect.left);
                    }
                    if (fArr4.length >= 4 && fArr4[3] != null) {
                        fHeight14 = j.b(fArr4[3], rect.height(), rect.top);
                    }
                    if (fArr4.length >= 5 && fArr4[4] != null) {
                        fWidth15 = j.b(fArr4[4], rect.width(), rect.left);
                    }
                    if (fArr4.length >= 6 && fArr4[5] != null) {
                        fHeight15 = j.b(fArr4[5], rect.height(), rect.top);
                    }
                    if (fArr4.length >= 7 && fArr4[6] != null) {
                        fWidth16 = j.b(fArr4[6], rect.width(), rect.left);
                    }
                    if (fArr4.length >= 8 && fArr4[7] != null) {
                        fHeight16 = j.b(fArr4[7], rect.height(), rect.top);
                    }
                }
                b bVar8 = eVar.f17400c;
                c1.b bVar9 = new c1.b();
                Path path8 = new Path();
                float f13 = fHeight16;
                path8.addRect(rect.left, rect.top, rect.right, rect.bottom, Path.Direction.CW);
                bVar9.f4821b = bVar8;
                bVar9.f4820a = path8;
                bVar9.a(eVar.f17405i);
                arrayList.add(bVar9);
                c1.b bVar10 = new c1.b();
                Path path9 = new Path();
                path9.moveTo(fWidth16, rect.top);
                path9.lineTo(fWidth16, rect.bottom);
                path9.moveTo(fWidth13, fHeight13);
                path9.lineTo(fWidth14, fHeight14);
                path9.lineTo(fWidth15, fHeight15);
                path9.lineTo(fWidth16, f13);
                bVar10.f4820a = path9;
                bVar10.a(eVar.f17405i);
                arrayList.add(bVar10);
                return arrayList;
            default:
                switch (i10) {
                    case 61:
                        float fFloatValue = (-rect.width()) * 0.2f;
                        float fHeight17 = rect.height() * 0.6f;
                        float fWidth17 = rect.width() / 12.0f;
                        Float[] fArr5 = eVar.f17412l;
                        if (!eVar.f17413m) {
                            fFloatValue = (-rect.width()) * 0.433f;
                            fHeight17 = rect.height() * 0.7f;
                            if (fArr5 != null && fArr5.length >= 2) {
                                if (fArr5[0] != null) {
                                    fFloatValue = (fArr5[0].floatValue() * rect.width()) - (rect.width() / 2);
                                }
                                if (fArr5[1] != null) {
                                    fHeight17 = (fArr5[1].floatValue() * rect.height()) - (rect.height() / 2);
                                }
                            }
                        } else if (fArr5 != null && fArr5.length >= 2) {
                            if (fArr5[0] != null) {
                                fFloatValue = rect.width() * fArr5[0].floatValue();
                            }
                            if (fArr5[1] != null) {
                                fHeight17 = fArr5[1].floatValue() * rect.height();
                            }
                        }
                        if (Math.abs(fHeight17 / fFloatValue) >= rect.height() / rect.width()) {
                            if (fHeight17 >= 0.0f) {
                                path.moveTo(rect.left, rect.top);
                                path.lineTo(rect.right, rect.top);
                                path.lineTo(rect.right, rect.bottom);
                                if (fFloatValue >= 0.0f) {
                                    path.lineTo(rect.right - (2.0f * fWidth17), rect.bottom);
                                    path.lineTo(rect.exactCenterX() + fFloatValue, rect.exactCenterY() + fHeight17);
                                    fExactCenterX2 = rect.exactCenterX() + fWidth17;
                                    path.lineTo(fExactCenterX2, rect.bottom);
                                } else {
                                    path.lineTo(rect.exactCenterX() - fWidth17, rect.bottom);
                                    path.lineTo(rect.exactCenterX() + fFloatValue, rect.exactCenterY() + fHeight17);
                                    path.lineTo((fWidth17 * 2.0f) + rect.left, rect.bottom);
                                }
                            } else {
                                path.moveTo(rect.left, rect.top);
                                if (fFloatValue >= 0.0f) {
                                    path.lineTo(rect.exactCenterX() + fWidth17, rect.top);
                                    path.lineTo(rect.exactCenterX() + fFloatValue, rect.exactCenterY() + fHeight17);
                                    fExactCenterX = rect.right;
                                    fWidth17 *= 2.0f;
                                } else {
                                    path.lineTo((2.0f * fWidth17) + rect.left, rect.top);
                                    path.lineTo(rect.exactCenterX() + fFloatValue, rect.exactCenterY() + fHeight17);
                                    fExactCenterX = rect.exactCenterX();
                                }
                                path.lineTo(fExactCenterX - fWidth17, rect.top);
                                path.lineTo(rect.right, rect.top);
                            }
                            f10 = rect.left;
                            fExactCenterY = rect.bottom;
                            path.lineTo(f10, fExactCenterY);
                            path.close();
                            return path;
                        }
                        float fHeight18 = rect.height() / 12.0f;
                        if (fFloatValue >= 0.0f) {
                            path.moveTo(rect.left, rect.top);
                            path.lineTo(rect.right, rect.top);
                            if (fHeight17 >= 0.0f) {
                                path.lineTo(rect.right, rect.exactCenterY() + fHeight18);
                                path.lineTo(rect.exactCenterX() + fFloatValue, rect.exactCenterY() + fHeight17);
                                f11 = rect.right;
                                fExactCenterY2 = rect.bottom;
                                fHeight18 *= 2.0f;
                            } else {
                                path.lineTo(rect.right, (2.0f * fHeight18) + rect.top);
                                path.lineTo(rect.exactCenterX() + fFloatValue, rect.exactCenterY() + fHeight17);
                                f11 = rect.right;
                                fExactCenterY2 = rect.exactCenterY();
                            }
                            path.lineTo(f11, fExactCenterY2 - fHeight18);
                        } else {
                            path.moveTo(rect.left, rect.top);
                            path.lineTo(rect.right, rect.top);
                            path.lineTo(rect.right, rect.bottom);
                            path.lineTo(rect.left, rect.bottom);
                            if (fHeight17 >= 0.0f) {
                                path.lineTo(rect.left, rect.bottom - (2.0f * fHeight18));
                                path.lineTo(rect.exactCenterX() + fFloatValue, rect.exactCenterY() + fHeight17);
                                f10 = rect.left;
                                fExactCenterY = rect.exactCenterY() + fHeight18;
                                path.lineTo(f10, fExactCenterY);
                            } else {
                                path.lineTo(rect.left, rect.exactCenterY() - fHeight18);
                                path.lineTo(rect.exactCenterX() + fFloatValue, rect.exactCenterY() + fHeight17);
                                path.lineTo(rect.left, (fHeight18 * 2.0f) + rect.top);
                            }
                        }
                        path.close();
                        return path;
                        fExactCenterX2 = rect.right;
                        path.lineTo(fExactCenterX2, rect.bottom);
                        f10 = rect.left;
                        fExactCenterY = rect.bottom;
                        path.lineTo(f10, fExactCenterY);
                        path.close();
                        return path;
                    case 62:
                        return x(eVar, rect);
                    case 63:
                        float fFloatValue2 = (-rect.width()) * 0.2f;
                        float fHeight19 = rect.height() * 0.6f;
                        Float[] fArr6 = eVar.f17412l;
                        if (!eVar.f17413m) {
                            fFloatValue2 = (-rect.width()) * 0.433f;
                            fHeight19 = rect.height() * 0.7f;
                            if (fArr6 != null && fArr6.length >= 2) {
                                if (fArr6[0] != null) {
                                    fFloatValue2 = (fArr6[0].floatValue() * rect.width()) - (rect.width() / 2);
                                }
                                if (fArr6[1] != null) {
                                    fHeight19 = (fArr6[1].floatValue() * rect.height()) - (rect.height() / 2);
                                }
                            }
                        } else if (fArr6 != null && fArr6.length >= 2) {
                            if (fArr6[0] != null) {
                                fFloatValue2 = rect.width() * fArr6[0].floatValue();
                            }
                            if (fArr6[1] != null) {
                                fHeight19 = fArr6[1].floatValue() * rect.height();
                            }
                        }
                        float degrees = ((float) Math.toDegrees(Math.atan2(rect.width(), rect.height()))) / 2.0f;
                        float degrees2 = (float) Math.toDegrees(Math.atan2(Math.abs(fHeight19), Math.abs(fFloatValue2)));
                        path.moveTo(rect.exactCenterX() + fFloatValue2, rect.exactCenterY() + fHeight19);
                        RectF rectF = f14940a;
                        rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                        if (fHeight19 >= 0.0f) {
                            if (fFloatValue2 >= 0.0f) {
                                f12 = (degrees / 2.0f) + degrees2;
                            } else {
                                f12 = (degrees / 2.0f) + (180.0f - degrees2);
                            }
                            path.arcTo(rectF, f12, 360.0f - degrees);
                        } else {
                            path.arcTo(rectF, fFloatValue2 >= 0.0f ? (360.0f - degrees2) - (degrees / 2.0f) : (degrees2 + 180.0f) - (degrees / 2.0f), degrees - 360.0f);
                        }
                        path.close();
                        return path;
                    default:
                        switch (i10) {
                            case ShapeTypes.MATH_MULTIPLY /* 178 */:
                                return eVar.f17413m ? s(eVar, rect) : c(eVar, rect);
                            case ShapeTypes.MATH_DIVIDE /* 179 */:
                                return eVar.f17413m ? m(eVar, rect) : c(eVar, rect);
                            case ShapeTypes.MATH_EQUAL /* 180 */:
                                return eVar.f17413m ? p(eVar, rect) : f(eVar, rect);
                            case ShapeTypes.MATH_NOT_EQUAL /* 181 */:
                                return eVar.f17413m ? j(eVar, rect) : f(eVar, rect);
                            default:
                                return null;
                        }
                }
        }
    }

    public static Path x(e eVar, Rect rect) {
        float f10;
        float fExactCenterX;
        float f11;
        float fExactCenterY;
        float fFloatValue = (-rect.width()) * 0.2f;
        float fHeight = rect.height() * 0.6f;
        float fWidth = rect.width() / 12.0f;
        float fMin = Math.min(rect.width(), rect.height()) * 0.16667f;
        Float[] fArr = eVar.f17412l;
        if (!eVar.f17413m) {
            fFloatValue = 0.433f * (-rect.width());
            fHeight = 0.7f * rect.height();
            if (fArr != null && fArr.length >= 2) {
                if (fArr[0] != null) {
                    fFloatValue = (fArr[0].floatValue() * rect.width()) - (rect.width() / 2);
                }
                if (fArr[1] != null) {
                    fHeight = (fArr[1].floatValue() * rect.height()) - (rect.height() / 2);
                }
            }
        } else if (fArr != null && fArr.length >= 3) {
            if (fArr[0] != null) {
                fFloatValue = fArr[0].floatValue() * rect.width();
            }
            if (fArr[1] != null) {
                fHeight = fArr[1].floatValue() * rect.height();
            }
            if (fArr[2] != null) {
                fMin = fArr[2].floatValue() * Math.min(rect.width(), rect.height());
            }
        }
        float fAbs = Math.abs(fHeight / fFloatValue);
        float fHeight2 = rect.height() / rect.width();
        RectF rectF = f14940a;
        Path path = f14941b;
        if (fAbs >= fHeight2) {
            if (fHeight >= 0.0f) {
                int i10 = rect.left;
                int i11 = rect.top;
                f10 = fMin * 2.0f;
                rectF.set(i10, i11, i10 + f10, i11 + f10);
                path.arcTo(rectF, 180.0f, 90.0f);
                int i12 = rect.right;
                int i13 = rect.top;
                rectF.set(i12 - f10, i13, i12, i13 + f10);
                path.arcTo(rectF, 270.0f, 90.0f);
                int i14 = rect.right;
                int i15 = rect.bottom;
                rectF.set(i14 - f10, i15 - f10, i14, i15);
                path.arcTo(rectF, 0.0f, 90.0f);
                if (fFloatValue >= 0.0f) {
                    path.lineTo(rect.right - (2.0f * fWidth), rect.bottom);
                    path.lineTo(rect.exactCenterX() + fFloatValue, rect.exactCenterY() + fHeight);
                    path.lineTo(rect.exactCenterX() + fWidth, rect.bottom);
                } else {
                    path.lineTo(rect.exactCenterX() - fWidth, rect.bottom);
                    path.lineTo(rect.exactCenterX() + fFloatValue, rect.exactCenterY() + fHeight);
                    path.lineTo((fWidth * 2.0f) + rect.left, rect.bottom);
                }
            } else {
                int i16 = rect.left;
                int i17 = rect.top;
                f10 = fMin * 2.0f;
                rectF.set(i16, i17, i16 + f10, i17 + f10);
                path.arcTo(rectF, 180.0f, 90.0f);
                if (fFloatValue >= 0.0f) {
                    path.lineTo(rect.exactCenterX() + fWidth, rect.top);
                    path.lineTo(rect.exactCenterX() + fFloatValue, rect.exactCenterY() + fHeight);
                    fExactCenterX = rect.right;
                    fWidth *= 2.0f;
                } else {
                    path.lineTo((2.0f * fWidth) + rect.left, rect.top);
                    path.lineTo(rect.exactCenterX() + fFloatValue, rect.exactCenterY() + fHeight);
                    fExactCenterX = rect.exactCenterX();
                }
                path.lineTo(fExactCenterX - fWidth, rect.top);
                int i18 = rect.right;
                int i19 = rect.top;
                rectF.set(i18 - f10, i19, i18, i19 + f10);
                path.arcTo(rectF, 270.0f, 90.0f);
            }
            int i20 = rect.left;
            int i21 = rect.bottom;
            rectF.set(i20, i21 - f10, i20 + f10, i21);
            path.arcTo(rectF, 90.0f, 90.0f);
            path.close();
            return path;
        }
        float fHeight3 = rect.height() / 12.0f;
        if (fFloatValue >= 0.0f) {
            int i22 = rect.left;
            int i23 = rect.top;
            f10 = fMin * 2.0f;
            rectF.set(i22, i23, i22 + f10, i23 + f10);
            path.arcTo(rectF, 180.0f, 90.0f);
            int i24 = rect.right;
            int i25 = rect.top;
            rectF.set(i24 - f10, i25, i24, i25 + f10);
            path.arcTo(rectF, 270.0f, 90.0f);
            if (fHeight >= 0.0f) {
                path.lineTo(rect.right, rect.exactCenterY() + fHeight3);
                path.lineTo(rect.exactCenterX() + fFloatValue, rect.exactCenterY() + fHeight);
                f11 = rect.right;
                fExactCenterY = rect.bottom;
                fHeight3 *= 2.0f;
            } else {
                path.lineTo(rect.right, (2.0f * fHeight3) + rect.top);
                path.lineTo(rect.exactCenterX() + fFloatValue, rect.exactCenterY() + fHeight);
                f11 = rect.right;
                fExactCenterY = rect.exactCenterY();
            }
            path.lineTo(f11, fExactCenterY - fHeight3);
        } else {
            int i26 = rect.left;
            int i27 = rect.top;
            float f12 = fMin * 2.0f;
            rectF.set(i26, i27, i26 + f12, i27 + f12);
            path.arcTo(rectF, 180.0f, 90.0f);
            int i28 = rect.right;
            int i29 = rect.top;
            rectF.set(i28 - f12, i29, i28, i29 + f12);
            path.arcTo(rectF, 270.0f, 90.0f);
            int i30 = rect.right;
            int i31 = rect.bottom;
            rectF.set(i30 - f12, i31 - f12, i30, i31);
            path.arcTo(rectF, 0.0f, 90.0f);
            int i32 = rect.left;
            int i33 = rect.bottom;
            rectF.set(i32, i33 - f12, i32 + f12, i33);
            path.arcTo(rectF, 90.0f, 90.0f);
            if (fHeight >= 0.0f) {
                path.lineTo(rect.left, rect.bottom - (2.0f * fHeight3));
                path.lineTo(rect.exactCenterX() + fFloatValue, rect.exactCenterY() + fHeight);
                path.lineTo(rect.left, rect.exactCenterY() + fHeight3);
            } else {
                path.lineTo(rect.left, rect.exactCenterY() - fHeight3);
                path.lineTo(rect.exactCenterX() + fFloatValue, rect.exactCenterY() + fHeight);
                path.lineTo(rect.left, (fHeight3 * 2.0f) + rect.top);
            }
        }
        path.close();
        return path;
        int i34 = rect.right;
        int i35 = rect.bottom;
        rectF.set(i34 - f10, i35 - f10, i34, i35);
        path.arcTo(rectF, 0.0f, 90.0f);
        int i210 = rect.left;
        int i211 = rect.bottom;
        rectF.set(i210, i211 - f10, i210 + f10, i211);
        path.arcTo(rectF, 90.0f, 90.0f);
        path.close();
        return path;
    }
}
