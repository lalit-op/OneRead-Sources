package androidx.recyclerview.widget;

import android.view.View;
import androidx.appcompat.widget.wps.fc.ss.usermodel.ShapeTypes;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f4158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f4159b = new a();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4160a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4161b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4162c;
        public int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f4163e;

        public final boolean a() {
            int i10;
            int i11;
            int i12;
            int i13 = this.f4160a;
            int i14 = 2;
            if ((i13 & 7) != 0) {
                int i15 = this.d;
                int i16 = this.f4161b;
                if (i15 > i16) {
                    i12 = 1;
                } else {
                    i12 = i15 == i16 ? 2 : 4;
                }
                if (((i12 << 0) & i13) == 0) {
                    return false;
                }
            }
            if ((i13 & ShapeTypes.BORDER_CALLOUT_2) != 0) {
                int i17 = this.d;
                int i18 = this.f4162c;
                if (i17 > i18) {
                    i11 = 1;
                } else {
                    i11 = i17 == i18 ? 2 : 4;
                }
                if (((i11 << 4) & i13) == 0) {
                    return false;
                }
            }
            if ((i13 & 1792) != 0) {
                int i19 = this.f4163e;
                int i20 = this.f4161b;
                if (i19 > i20) {
                    i10 = 1;
                } else {
                    i10 = i19 == i20 ? 2 : 4;
                }
                if (((i10 << 8) & i13) == 0) {
                    return false;
                }
            }
            if ((i13 & 28672) != 0) {
                int i21 = this.f4163e;
                int i22 = this.f4162c;
                if (i21 > i22) {
                    i14 = 1;
                } else if (i21 != i22) {
                    i14 = 4;
                }
                if ((i13 & (i14 << 12)) == 0) {
                    return false;
                }
            }
            return true;
        }
    }

    public interface b {
        int a(View view);

        int b();

        int c();

        View d(int i10);

        int e(View view);
    }

    public z(b bVar) {
        this.f4158a = bVar;
    }

    public final View a(int i10, int i11, int i12, int i13) {
        b bVar = this.f4158a;
        int iB = bVar.b();
        int iC = bVar.c();
        int i14 = i11 > i10 ? 1 : -1;
        View view = null;
        while (i10 != i11) {
            View viewD = bVar.d(i10);
            int iA = bVar.a(viewD);
            int iE = bVar.e(viewD);
            a aVar = this.f4159b;
            aVar.f4161b = iB;
            aVar.f4162c = iC;
            aVar.d = iA;
            aVar.f4163e = iE;
            if (i12 != 0) {
                aVar.f4160a = i12 | 0;
                if (aVar.a()) {
                    return viewD;
                }
            }
            if (i13 != 0) {
                aVar.f4160a = i13 | 0;
                if (aVar.a()) {
                    view = viewD;
                }
            }
            i10 += i14;
        }
        return view;
    }

    public final boolean b(View view) {
        b bVar = this.f4158a;
        int iB = bVar.b();
        int iC = bVar.c();
        int iA = bVar.a(view);
        int iE = bVar.e(view);
        a aVar = this.f4159b;
        aVar.f4161b = iB;
        aVar.f4162c = iC;
        aVar.d = iA;
        aVar.f4163e = iE;
        aVar.f4160a = 24579 | 0;
        return aVar.a();
    }
}
