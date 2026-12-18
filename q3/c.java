package q3;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public abstract class c implements ServiceConnection {
    private Context mApplicationContext;

    public class a extends b {
        public a(z.b bVar, ComponentName componentName) {
            super(bVar, componentName);
        }
    }

    public Context getApplicationContext() {
        return this.mApplicationContext;
    }

    public abstract void onCustomTabsServiceConnected(ComponentName componentName, b bVar);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        z.b c0238a;
        if (this.mApplicationContext == null) {
            throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        int i10 = z.b.a.f19618a;
        if (iBinder == null) {
            c0238a = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.customtabs.ICustomTabsService");
            c0238a = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof z.b)) ? new z.b.a.C0238a(iBinder) : (z.b) iInterfaceQueryLocalInterface;
        }
        onCustomTabsServiceConnected(componentName, new a(c0238a, componentName));
    }

    public void setApplicationContext(Context context) {
        this.mApplicationContext = context;
    }
}
