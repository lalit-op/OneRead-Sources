package androidx.appcompat.app.d;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.widget.Toast;
import eh.c;
import eh.d;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.f;
import kotlin.text.j;
import lh.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseSdPermissionActivity2 extends f8.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static l<? super Boolean, d> f1679g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1680c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b f1681e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f1682f;

    public static final class a implements b.InterfaceC0012b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Ref$BooleanRef f1683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ BaseSdPermissionActivity2 f1684b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f1685c;

        public a(Ref$BooleanRef ref$BooleanRef, BaseSdPermissionActivity2 baseSdPermissionActivity2, String str) {
            this.f1683a = ref$BooleanRef;
            this.f1684b = baseSdPermissionActivity2;
            this.f1685c = str;
        }

        @Override // androidx.appcompat.app.d.b.InterfaceC0012b
        public final void onClick() {
            this.f1683a.element = true;
            BaseSdPermissionActivity2 baseSdPermissionActivity2 = this.f1684b;
            baseSdPermissionActivity2.M();
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
            intent.putExtra("android.content.extra.SHOW_ADVANCED", true);
            if (intent.resolveActivity(baseSdPermissionActivity2.getPackageManager()) == null) {
                intent.setType("*/*");
            }
            if (intent.resolveActivity(baseSdPermissionActivity2.getPackageManager()) != null) {
                String str = this.f1685c;
                f.f(str, "<set-?>");
                baseSdPermissionActivity2.d = str;
                baseSdPermissionActivity2.startActivityForResult(intent, baseSdPermissionActivity2.f1680c);
            }
        }
    }

    public BaseSdPermissionActivity2() {
        new LinkedHashMap();
        this.f1680c = 500;
        this.d = "";
        this.f1682f = kotlin.a.a(new lh.a<f0.a>() { // from class: androidx.appcompat.app.d.BaseSdPermissionActivity2$sdStorage$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // lh.a
            public final f0.a invoke() {
                return new f0.a(this.this$0);
            }
        });
    }

    public abstract void M();

    public final f0.a N() {
        return (f0.a) this.f1682f.getValue();
    }

    public abstract void O();

    public final void P(String path, l lVar) {
        f.f(path, "path");
        String strA = N().a();
        N().getClass();
        int i10 = 0;
        if (f0.a.f()) {
            N().getClass();
            if (f0.a.c(path, strA)) {
                N().getClass();
                if (!f0.a.e(strA) && !N().b()) {
                    runOnUiThread(new androidx.appcompat.app.d.a(i10, this, path));
                    i10 = 1;
                }
            }
        }
        if (i10 != 0) {
            f1679g = lVar;
        } else {
            lVar.invoke(Boolean.TRUE);
        }
    }

    public final void Q(String str) {
        if (isDestroyed() || isFinishing()) {
            return;
        }
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        int i10 = b.f1689m;
        b bVarA = b.a.a(this, new a(ref$BooleanRef, this, str));
        this.f1681e = bVarA;
        bVarA.setOnDismissListener(new l.a(ref$BooleanRef, 1));
        b bVar = this.f1681e;
        if (bVar != null) {
            bVar.show();
        }
        R();
    }

    public abstract void R();

    /* JADX WARN: Code duplicated, block: B:25:0x0059  */
    @Override // androidx.fragment.app.e, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        String strSubstring;
        super.onActivityResult(i10, i11, intent);
        try {
            strSubstring = this.d.substring(9, 18);
            f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        } catch (Exception unused) {
            strSubstring = "";
        }
        Pattern patternCompile = Pattern.compile("^[A-Za-z0-9]{4}-[A-Za-z0-9]{4}$");
        if (i10 == this.f1680c) {
            if (i11 != -1 || intent == null || intent.getData() == null) {
                l<? super Boolean, d> lVar = f1679g;
                if (lVar != null) {
                    lVar.invoke(Boolean.FALSE);
                    return;
                }
                return;
            }
            boolean z10 = true;
            if (!(strSubstring.length() == 0) && patternCompile.matcher(strSubstring).matches()) {
                if (patternCompile.matcher(strSubstring).matches()) {
                    String dataString = intent.getDataString();
                    f.c(dataString);
                    if (!j.c0(dataString, strSubstring)) {
                        z10 = false;
                    }
                } else {
                    z10 = false;
                }
            }
            f0.a aVarN = N();
            Uri data = intent.getData();
            f.c(data);
            aVarN.getClass();
            if (!f0.a.d(data) || !z10) {
                Toast.makeText(this, R.string.wrong_root_selected, 0).show();
                startActivityForResult(new Intent("android.intent.action.OPEN_DOCUMENT_TREE"), i10);
                return;
            }
            Uri data2 = intent.getData();
            if (data2 != null) {
                f0.a aVarN2 = N();
                String string = data2.toString();
                f.e(string, "treeUri.toString()");
                aVarN2.g(string);
                getApplicationContext().getContentResolver().takePersistableUriPermission(data2, 3);
            }
            l<? super Boolean, d> lVar2 = f1679g;
            if (lVar2 != null) {
                lVar2.invoke(Boolean.TRUE);
            }
            f1679g = null;
            O();
        }
    }

    @Override // b0.g, androidx.fragment.app.e, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        b bVar;
        f.f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        b bVar2 = this.f1681e;
        if (bVar2 == null || !bVar2.isShowing() || (bVar = this.f1681e) == null) {
            return;
        }
        bVar.j();
    }
}
