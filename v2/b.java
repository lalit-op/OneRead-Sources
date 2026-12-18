package v2;

import java.text.DateFormatSymbols;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String[] f16819a = {"", "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f16820b = {"", "Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f16821c = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December", ""};
    public final String[] d = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "July", "Aug", "Sep", "Oct", "Nov", "Dec", ""};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String[] f16822e = {"J", "F", "M", "A", "M", "J", "J", "A", "S", "O", "N", "D"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DateFormatSymbols f16823f;

    public b(Locale locale) {
        this.f16823f = new DateFormatSymbols(locale);
    }
}
