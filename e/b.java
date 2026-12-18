package e;

import alldocumentreader.office.viewer.filereader.data.enumerate.SortContentType;
import alldocumentreader.office.viewer.filereader.data.enumerate.SortOrderType;
import e0.d;
import java.util.Comparator;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f;
import kotlin.text.i;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SortContentType f10443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SortOrderType f10444b;

    public /* synthetic */ b(SortContentType sortContentType, SortOrderType sortOrderType) {
        this.f10443a = sortContentType;
        this.f10444b = sortOrderType;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        d dVar = (d) obj;
        d dVar2 = (d) obj2;
        SortContentType sortContentType = this.f10443a;
        f.f(sortContentType, "$sortContentType");
        SortOrderType sortOrderType = this.f10444b;
        f.f(sortOrderType, "$sortOrderType");
        int i10 = dVar.f10471a;
        if (i10 != 0 || dVar2.f10471a == 0) {
            if (i10 != 0 && dVar2.f10471a == 0) {
                return 1;
            }
            int i11 = c.a.f10446b[sortContentType.ordinal()];
            if (i11 == 1) {
                int i12 = c.a.f10445a[sortOrderType.ordinal()];
                if (i12 == 1) {
                    long j10 = dVar.f10474e;
                    long j11 = dVar2.f10474e;
                    if (j10 != j11) {
                        if (j10 > j11) {
                            return 1;
                        }
                    }
                    return 0;
                }
                if (i12 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                long j12 = dVar.f10474e;
                long j13 = dVar2.f10474e;
                if (j12 != j13) {
                    if (j12 <= j13) {
                        return 1;
                    }
                }
                return 0;
            }
            if (i11 == 2) {
                int i13 = c.a.f10445a[sortOrderType.ordinal()];
                if (i13 == 1) {
                    long j14 = dVar.f10477h;
                    long j15 = dVar2.f10477h;
                    if (j14 != j15) {
                        if (j14 > j15) {
                            return 1;
                        }
                    }
                    return 0;
                }
                if (i13 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                long j16 = dVar.f10477h;
                long j17 = dVar2.f10477h;
                if (j16 != j17) {
                    if (j16 <= j17) {
                        return 1;
                    }
                }
                return 0;
            }
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int i14 = c.a.f10445a[sortOrderType.ordinal()];
            if (i14 == 1) {
                if (!i.W(dVar.f10475f, dVar2.f10475f, true)) {
                    String str = dVar.f10475f;
                    Locale locale = Locale.getDefault();
                    f.e(locale, "getDefault()");
                    String upperCase = str.toUpperCase(locale);
                    f.e(upperCase, "this as java.lang.String).toUpperCase(locale)");
                    String str2 = dVar2.f10475f;
                    Locale locale2 = Locale.getDefault();
                    f.e(locale2, "getDefault()");
                    String upperCase2 = str2.toUpperCase(locale2);
                    f.e(upperCase2, "this as java.lang.String).toUpperCase(locale)");
                    if (upperCase.compareTo(upperCase2) <= 0) {
                        return 1;
                    }
                }
                return 0;
            }
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if (!i.W(dVar.f10475f, dVar2.f10475f, true)) {
                String str3 = dVar.f10475f;
                Locale locale3 = Locale.getDefault();
                f.e(locale3, "getDefault()");
                String upperCase3 = str3.toUpperCase(locale3);
                f.e(upperCase3, "this as java.lang.String).toUpperCase(locale)");
                String str4 = dVar2.f10475f;
                Locale locale4 = Locale.getDefault();
                f.e(locale4, "getDefault()");
                String upperCase4 = str4.toUpperCase(locale4);
                f.e(upperCase4, "this as java.lang.String).toUpperCase(locale)");
                if (upperCase3.compareTo(upperCase4) > 0) {
                    return 1;
                }
            }
            return 0;
        }
        return -1;
    }
}
