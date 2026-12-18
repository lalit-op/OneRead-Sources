package ug;

import alldocumentreader.office.viewer.filereader.R;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.appcompat.app.AlertController;
import tg.e;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: ug.a$a, reason: collision with other inner class name */
    public class DialogInterfaceOnClickListenerC0205a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f16774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f16775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f16776c;

        public DialogInterfaceOnClickListenerC0205a(Context context, int i10, String str) {
            this.f16774a = context;
            this.f16775b = i10;
            this.f16776c = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            Context context = this.f16774a;
            e.f(context).edit().putInt("update_version", this.f16775b).apply();
            String str = this.f16776c;
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                intent.setPackage("com.android.vending");
                context.startActivity(intent);
            } catch (Exception e4) {
                e4.printStackTrace();
                Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent2.setFlags(268435456);
                context.startActivity(intent2);
            }
            e.g(context, 0);
        }
    }

    public class b implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f16777a;

        public b(Context context) {
            this.f16777a = context;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i10) {
            e.g(this.f16777a, 1);
            dialogInterface.dismiss();
        }
    }

    public static void a(Context context, String str, String str2, String str3, int i10, boolean z10) {
        try {
            androidx.appcompat.app.b.a aVar = new androidx.appcompat.app.b.a(context, z10 ? R.style.Ad_UpdateDialog_Dark : R.style.Ad_UpdateDialog_Light);
            AlertController.b bVar = aVar.f1652a;
            if (TextUtils.isEmpty(str2)) {
                bVar.d = bVar.f1633a.getText(R.string.ad_tip);
            } else {
                bVar.d = str2;
            }
            bVar.f1637f = str3;
            DialogInterfaceOnClickListenerC0205a dialogInterfaceOnClickListenerC0205a = new DialogInterfaceOnClickListenerC0205a(context, i10, str);
            bVar.f1638g = bVar.f1633a.getText(R.string.ad_update);
            bVar.f1639h = dialogInterfaceOnClickListenerC0205a;
            b bVar2 = new b(context);
            bVar.f1640i = bVar.f1633a.getText(R.string.ad_later);
            bVar.f1641j = bVar2;
            androidx.appcompat.app.b bVarA = aVar.a();
            bVarA.setCanceledOnTouchOutside(false);
            bVarA.show();
        } catch (Exception e4) {
            fd.b.C().getClass();
            fd.b.Q(e4);
        }
    }
}
