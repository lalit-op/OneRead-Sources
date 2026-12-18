package wb;

import android.accounts.AccountManager;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends w4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f18154c;
    public String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AccountManager f18155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f18156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f18157g;

    public m(l4 l4Var) {
        super(l4Var);
    }

    @Override // wb.w4
    public final boolean c() {
        Calendar calendar = Calendar.getInstance();
        this.f18154c = TimeUnit.MINUTES.convert(calendar.get(16) + calendar.get(15), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        this.d = alldocumentreader.office.viewer.filereader.utils.d.d(language.toLowerCase(locale2), "-", locale.getCountry().toLowerCase(locale2));
        return false;
    }

    public final long g() {
        b();
        return this.f18157g;
    }

    public final long h() {
        e();
        return this.f18154c;
    }

    public final String i() {
        e();
        return this.d;
    }
}
