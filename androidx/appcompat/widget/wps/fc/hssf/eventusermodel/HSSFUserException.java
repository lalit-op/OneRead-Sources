package androidx.appcompat.widget.wps.fc.hssf.eventusermodel;

/* JADX INFO: loaded from: classes.dex */
public class HSSFUserException extends Exception {
    private Throwable reason;

    public HSSFUserException() {
    }

    public HSSFUserException(String str) {
        super(str);
    }

    public HSSFUserException(String str, Throwable th2) {
        super(str);
        this.reason = th2;
    }

    public HSSFUserException(Throwable th2) {
        this.reason = th2;
    }

    public Throwable getReason() {
        return this.reason;
    }
}
