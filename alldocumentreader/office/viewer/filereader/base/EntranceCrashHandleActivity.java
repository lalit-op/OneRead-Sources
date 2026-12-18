package alldocumentreader.office.viewer.filereader.base;

import a0.b;
import alldocumentreader.office.viewer.filereader.R;
import alldocumentreader.office.viewer.filereader.base.EntranceCrashHandleActivity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.KeyEvent;
import android.widget.Toast;
import com.drojian.pdfscanner.baselib.data.LanCode;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class EntranceCrashHandleActivity extends f8.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f360i = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f361c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f364g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f365h;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f366a;

        static {
            int[] iArr = new int[LanCode.values().length];
            iArr[LanCode.EN.ordinal()] = 1;
            iArr[LanCode.AR.ordinal()] = 2;
            iArr[LanCode.DE.ordinal()] = 3;
            iArr[LanCode.ES.ordinal()] = 4;
            iArr[LanCode.FA.ordinal()] = 5;
            iArr[LanCode.FR.ordinal()] = 6;
            iArr[LanCode.IN.ordinal()] = 7;
            iArr[LanCode.IT.ordinal()] = 8;
            iArr[LanCode.JA.ordinal()] = 9;
            iArr[LanCode.KO.ordinal()] = 10;
            iArr[LanCode.MS.ordinal()] = 11;
            iArr[LanCode.PT_BR.ordinal()] = 12;
            iArr[LanCode.RU.ordinal()] = 13;
            iArr[LanCode.TR.ordinal()] = 14;
            iArr[LanCode.VI.ordinal()] = 15;
            iArr[LanCode.UK.ordinal()] = 16;
            iArr[LanCode.ZH_CN.ordinal()] = 17;
            iArr[LanCode.ZH_TW.ordinal()] = 18;
            f366a = iArr;
        }
    }

    public EntranceCrashHandleActivity() {
        new LinkedHashMap();
        this.f361c = "";
        this.d = "";
        this.f362e = "";
        this.f363f = "";
        this.f364g = "";
        this.f365h = "";
    }

    @Override // f8.a
    public final int I() {
        return R.layout.activity_entrance_crash_handle;
    }

    @Override // f8.a
    public final void J() {
        String str;
        String str2;
        String stringExtra = getIntent().getStringExtra("es_e");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f364g = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("es_es");
        this.f365h = stringExtra2 != null ? stringExtra2 : "";
        switch (a.f366a[b.l(this).ordinal()]) {
            case 2:
                this.f361c = "نصيحه";
                this.d = "البرنامج تالف، يرجى إعادة تثبيت التطبيق من Google Play.";
                this.f362e = "تثبيت";
                str2 = "الملاحظات";
                break;
            case 3:
                this.f361c = "Tipp";
                this.d = "Programm beschädigt, bitte installieren Sie die Anwendung von Google Play neu.";
                str = "Installieren";
                this.f362e = str;
                str2 = "Feedback";
                break;
            case 4:
                this.f361c = "Consejo";
                this.d = "Programa dañado, vuelva a instalar la aplicación desde Google Play.";
                this.f362e = "Instalar";
                str2 = "Sugerir";
                break;
            case 5:
                this.f361c = "توجه";
                this.d = "برنامه خراب است، لطفا نصب مجدد برنامه از Google Play.";
                this.f362e = "نصب";
                str2 = "بازخوردی";
                break;
            case 6:
                this.f361c = "Astuce";
                this.d = "Programme corrompu, s'il vous plaît réinstaller l'application à partir de Google Play.";
                this.f362e = "L'installer";
                str2 = "Avis";
                break;
            case 7:
                this.f361c = "Saran";
                this.d = "Program rusak, silahkan menginstal ulang aplikasi dari Google Play.";
                this.f362e = "Pasang";
                str2 = "Masukan";
                break;
            case 8:
                this.f361c = "Consiglio";
                this.d = "Programma corrotto, reinstallare l'app da Google Play.";
                str = "Installa";
                this.f362e = str;
                str2 = "Feedback";
                break;
            case 9:
                this.f361c = "ヒント";
                this.d = "プログラムが破損しています、Google Playからアプリケーションを再インストールしてください。";
                this.f362e = "インストール";
                str2 = "フィードバック";
                break;
            case 10:
                this.f361c = "도움말";
                this.d = "프로그램 손상됨, 구글 플레이에서 응용 프로그램을 다시 설치하십시오.";
                this.f362e = "설치";
                str2 = "의견";
                break;
            case 11:
                this.f361c = "Tip";
                this.d = "Program rosak, sila memasang semula aplikasi dari Google Play.";
                this.f362e = "Pasang";
                str2 = "Maklum balas";
                break;
            case 12:
                this.f361c = "Dica";
                this.d = "Programa corrompido, reinstale o aplicativo do Google Play.";
                this.f362e = "Instalar";
                str2 = "Opinião";
                break;
            case 13:
                this.f361c = "Советы";
                this.d = "Программа испорчена, пожалуйста, переустановите приложение из Google Play.";
                this.f362e = "Установить";
                str2 = "Обратная связь";
                break;
            case 14:
                this.f361c = "İpucu";
                this.d = "Program bozuk, lütfen Google Play'den uygulamayı tekrar yükleyin.";
                this.f362e = "Yükle";
                str2 = "Geri bildirim";
                break;
            case 15:
                this.f361c = "Lời khuyên";
                this.d = "Chương trình bị hỏng, xin vui lòng cài đặt lại các ứng dụng từ Google Play.";
                this.f362e = "Cài đặt";
                str2 = "Phản hồi";
                break;
            case 16:
                this.f361c = "Порада";
                this.d = "Програму пошкоджено, будь ласка, перевстановіть додаток з Google Play.";
                this.f362e = "Встановіть";
                str2 = "Відгук";
                break;
            case 17:
                this.f361c = "提示";
                this.d = "程序损坏，请从Google Play重新安装应用程序。";
                this.f362e = "安装";
                str2 = "反馈";
                break;
            case 18:
                this.f361c = "提示";
                this.d = "程式已損毀，請從 Google Play 重新安裝應用程序。";
                this.f362e = "安裝";
                str2 = "反饋";
                break;
            default:
                this.f361c = "Tip";
                this.d = "Program corrupted, please reinstall the app from Google Play.";
                str = "Install";
                this.f362e = str;
                str2 = "Feedback";
                break;
        }
        this.f363f = str2;
    }

    @Override // f8.a
    public final void K() {
        try {
            M(true);
        } catch (Throwable unused) {
            try {
                M(false);
            } catch (Throwable unused2) {
                Toast.makeText(this, this.d, 1).show();
            }
        }
    }

    public final void M(boolean z10) {
        AlertDialog.Builder builder = z10 ? new AlertDialog.Builder(this, R.style.EntranceCrashHandleAlterDialog) : new AlertDialog.Builder(this);
        builder.setTitle(this.f361c);
        builder.setMessage(this.d);
        builder.setCancelable(false);
        builder.setPositiveButton(this.f362e, new DialogInterface.OnClickListener() { // from class: b.k
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                int i11 = EntranceCrashHandleActivity.f360i;
                EntranceCrashHandleActivity this$0 = this.f4534a;
                kotlin.jvm.internal.f.f(this$0, "this$0");
                String str = "https://play.google.com/store/apps/details?id=" + this$0.getPackageName();
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    intent.setPackage("com.android.vending");
                    this$0.startActivity(intent);
                } catch (Exception e4) {
                    e4.printStackTrace();
                    try {
                        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(str));
                        intent2.setFlags(268435456);
                        this$0.startActivity(intent2);
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
                this$0.finish();
            }
        });
        builder.setNegativeButton(this.f363f, new DialogInterface.OnClickListener() { // from class: b.l
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                int i11 = EntranceCrashHandleActivity.f360i;
                EntranceCrashHandleActivity this$0 = this.f4535a;
                kotlin.jvm.internal.f.f(this$0, "this$0");
                rb.a.f0(this$0, this$0.f364g, this$0.f365h, "", "apk", null);
                this$0.finish();
            }
        });
        builder.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: b.m
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                int i11 = EntranceCrashHandleActivity.f360i;
                EntranceCrashHandleActivity this$0 = this.f4536a;
                kotlin.jvm.internal.f.f(this$0, "this$0");
                if (i10 != 4) {
                    return false;
                }
                this$0.finish();
                return false;
            }
        });
        builder.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: b.n
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                int i10 = EntranceCrashHandleActivity.f360i;
                EntranceCrashHandleActivity this$0 = this.f4537a;
                kotlin.jvm.internal.f.f(this$0, "this$0");
                this$0.finish();
            }
        });
        builder.create();
        builder.show();
    }
}
