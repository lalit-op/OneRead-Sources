package w0;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.LayoutInflater;

/* JADX INFO: loaded from: classes.dex */
public final class c extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17343a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Resources.Theme f17344b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public LayoutInflater f17345c;
    public Configuration d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Resources f17346e;

    public c() {
        super(null);
    }

    public c(Context context, int i10) {
        super(context);
        this.f17343a = i10;
    }

    public c(Context context, Resources.Theme theme) {
        super(context);
        this.f17344b = theme;
    }

    public final void a(Configuration configuration) {
        if (this.f17346e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public final void b() {
        if (this.f17344b == null) {
            this.f17344b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f17344b.setTo(theme);
            }
        }
        this.f17344b.applyStyle(this.f17343a, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        if (this.f17346e == null) {
            Configuration configuration = this.d;
            this.f17346e = configuration == null ? super.getResources() : createConfigurationContext(configuration).getResources();
        }
        return this.f17346e;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f17345c == null) {
            this.f17345c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f17345c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.f17344b;
        if (theme != null) {
            return theme;
        }
        if (this.f17343a == 0) {
            this.f17343a = R.style.Theme_AppCompat_Light;
        }
        b();
        return this.f17344b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void setTheme(int i10) {
        if (this.f17343a != i10) {
            this.f17343a = i10;
            b();
        }
    }
}
