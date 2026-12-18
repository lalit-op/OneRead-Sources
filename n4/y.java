package n4;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f14775a;

    public static class a extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Window f14776a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final View f14777b;

        public a(Window window, View view) {
            this.f14776a = window;
            this.f14777b = view;
        }
    }

    public static class b extends a {
        public b(Window window, View view) {
            super(window, view);
        }

        @Override // n4.y.e
        public final void b(boolean z10) {
            Window window = this.f14776a;
            if (!z10) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
            } else {
                window.clearFlags(67108864);
                window.addFlags(Integer.MIN_VALUE);
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 8192);
            }
        }
    }

    public static class c extends b {
        public c(Window window, View view) {
            super(window, view);
        }

        @Override // n4.y.e
        public final void a(boolean z10) {
            Window window = this.f14776a;
            if (!z10) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-17));
            } else {
                window.clearFlags(134217728);
                window.addFlags(Integer.MIN_VALUE);
                View decorView2 = window.getDecorView();
                decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() | 16);
            }
        }
    }

    public static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final WindowInsetsController f14778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Window f14779b;

        public d(Window window) {
            this(window.getInsetsController());
            this.f14779b = window;
        }

        public d(WindowInsetsController windowInsetsController) {
            new t3.h();
            this.f14778a = windowInsetsController;
        }

        @Override // n4.y.e
        public final void a(boolean z10) {
            WindowInsetsController windowInsetsController = this.f14778a;
            if (z10) {
                windowInsetsController.setSystemBarsAppearance(16, 16);
            } else {
                windowInsetsController.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // n4.y.e
        public final void b(boolean z10) {
            WindowInsetsController windowInsetsController = this.f14778a;
            if (!z10) {
                windowInsetsController.setSystemBarsAppearance(0, 8);
                return;
            }
            Window window = this.f14779b;
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & (-8193));
            }
            windowInsetsController.setSystemBarsAppearance(8, 8);
        }
    }

    public static class e {
        public void a(boolean z10) {
        }

        public void b(boolean z10) {
        }
    }

    public y(Window window, View view) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.f14775a = new d(window);
        } else {
            this.f14775a = i10 >= 26 ? new c(window, view) : i10 >= 23 ? new b(window, view) : new a(window, view);
        }
    }

    public y(WindowInsetsController windowInsetsController) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f14775a = new d(windowInsetsController);
        } else {
            this.f14775a = new e();
        }
    }
}
