package com.drojian.pdfedit.relation.ui.base;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.view.Window;
import android.widget.Toast;
import b0.g;
import eh.c;
import eh.d;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.f;
import kotlin.text.j;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.internal.i;
import kotlinx.coroutines.t;
import lh.l;

/* JADX INFO: loaded from: classes.dex */
public abstract class PdfSdPermissionActivity extends g implements t {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static l<? super Boolean, d> f5663g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.internal.b f5664a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5665b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5666c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public androidx.appcompat.app.d.b f5667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f5668f;

    public static final class a implements androidx.appcompat.app.d.b.InterfaceC0012b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Ref$BooleanRef f5669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PdfSdPermissionActivity f5670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f5671c;

        public a(Ref$BooleanRef ref$BooleanRef, PdfSdPermissionActivity pdfSdPermissionActivity, String str) {
            this.f5669a = ref$BooleanRef;
            this.f5670b = pdfSdPermissionActivity;
            this.f5671c = str;
        }

        @Override // androidx.appcompat.app.d.b.InterfaceC0012b
        public final void onClick() {
            this.f5669a.element = true;
            PdfSdPermissionActivity pdfSdPermissionActivity = this.f5670b;
            pdfSdPermissionActivity.I();
            Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
            intent.putExtra("android.content.extra.SHOW_ADVANCED", true);
            if (intent.resolveActivity(pdfSdPermissionActivity.getPackageManager()) == null) {
                intent.setType("*/*");
            }
            if (intent.resolveActivity(pdfSdPermissionActivity.getPackageManager()) != null) {
                String str = this.f5671c;
                f.f(str, "<set-?>");
                pdfSdPermissionActivity.d = str;
                pdfSdPermissionActivity.startActivityForResult(intent, pdfSdPermissionActivity.f5666c);
            }
        }
    }

    public PdfSdPermissionActivity() {
        new LinkedHashMap();
        a1 a1Var = new a1(null);
        kotlinx.coroutines.scheduling.b bVar = a0.f13539a;
        this.f5664a = new kotlinx.coroutines.internal.b(a1Var.plus(i.f13595a));
        this.f5666c = 500;
        this.d = "";
        this.f5668f = kotlin.a.a(new lh.a<f0.a>() { // from class: com.drojian.pdfedit.relation.ui.base.PdfSdPermissionActivity$sdStorage$2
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

    public static void M(PdfSdPermissionActivity pdfSdPermissionActivity, int i10) {
        if (Build.VERSION.SDK_INT < 23) {
            pdfSdPermissionActivity.getClass();
            return;
        }
        Window window = pdfSdPermissionActivity.getWindow();
        if (window == null) {
            return;
        }
        window.setStatusBarColor(i10);
    }

    public abstract void I();

    public final f0.a J() {
        return (f0.a) this.f5668f.getValue();
    }

    public abstract void K();

    public final void L(String path, l lVar) {
        f.f(path, "path");
        String strA = J().a();
        J().getClass();
        int i10 = 0;
        if (f0.a.f()) {
            J().getClass();
            if (f0.a.c(path, strA)) {
                J().getClass();
                if (!f0.a.e(strA) && !J().b()) {
                    runOnUiThread(new com.drojian.pdfedit.relation.ui.base.a(i10, this, path));
                    i10 = 1;
                }
            }
        }
        if (i10 != 0) {
            f5663g = lVar;
        } else {
            lVar.invoke(Boolean.TRUE);
        }
    }

    public final void N(String str) {
        if (isDestroyed() || isFinishing()) {
            return;
        }
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        int i10 = androidx.appcompat.app.d.b.f1689m;
        androidx.appcompat.app.d.b bVarA = androidx.appcompat.app.d.b.a.a(this, new a(ref$BooleanRef, this, str));
        this.f5667e = bVarA;
        bVarA.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.drojian.pdfedit.relation.ui.base.b
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                Ref$BooleanRef isConfirm = ref$BooleanRef;
                f.f(isConfirm, "$isConfirm");
                if (isConfirm.element) {
                    return;
                }
                l<? super Boolean, d> lVar = PdfSdPermissionActivity.f5663g;
                if (lVar != null) {
                    lVar.invoke(Boolean.FALSE);
                }
                PdfSdPermissionActivity.f5663g = null;
            }
        });
        androidx.appcompat.app.d.b bVar = this.f5667e;
        if (bVar != null) {
            bVar.show();
        }
        O();
    }

    public abstract void O();

    @Override // b0.g, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        f.f(newBase, "newBase");
        super.attachBaseContext(a0.b.v(newBase));
        a0.b.v(this);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    @Override // androidx.fragment.app.e, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        String strSubstring;
        boolean z10;
        super.onActivityResult(i10, i11, intent);
        try {
            strSubstring = this.d.substring(9, 18);
            f.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        } catch (Exception unused) {
            strSubstring = "";
        }
        Pattern patternCompile = Pattern.compile("^[A-Za-z0-9]{4}-[A-Za-z0-9]{4}$");
        if (i10 == this.f5666c) {
            if (i11 != -1 || intent == null || intent.getData() == null) {
                l<? super Boolean, d> lVar = f5663g;
                if (lVar != null) {
                    lVar.invoke(Boolean.FALSE);
                    return;
                }
                return;
            }
            if (!(strSubstring.length() == 0) && patternCompile.matcher(strSubstring).matches()) {
                if (patternCompile.matcher(strSubstring).matches()) {
                    String dataString = intent.getDataString();
                    f.c(dataString);
                    z10 = j.c0(dataString, strSubstring);
                }
            }
            f0.a aVarJ = J();
            Uri data = intent.getData();
            f.c(data);
            aVarJ.getClass();
            if (!f0.a.d(data) || !z10) {
                this.f5665b = true;
                Toast.makeText(this, R.string.wrong_root_selected, 0).show();
                startActivityForResult(new Intent("android.intent.action.OPEN_DOCUMENT_TREE"), i10);
                return;
            }
            Uri data2 = intent.getData();
            if (data2 != null) {
                f0.a aVarJ2 = J();
                String string = data2.toString();
                f.e(string, "treeUri.toString()");
                aVarJ2.g(string);
                getApplicationContext().getContentResolver().takePersistableUriPermission(data2, 3);
            }
            l<? super Boolean, d> lVar2 = f5663g;
            if (lVar2 != null) {
                lVar2.invoke(Boolean.TRUE);
            }
            f5663g = null;
            this.f5665b = true;
            K();
        }
    }

    @Override // b0.g, androidx.fragment.app.e, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        androidx.appcompat.app.d.b bVar;
        f.f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        androidx.appcompat.app.d.b bVar2 = this.f5667e;
        if (bVar2 == null || !bVar2.isShowing() || (bVar = this.f5667e) == null) {
            return;
        }
        bVar.j();
    }

    @Override // kotlinx.coroutines.t
    public final CoroutineContext v() {
        return this.f5664a.f13578a;
    }
}
