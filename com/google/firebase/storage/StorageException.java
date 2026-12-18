package com.google.firebase.storage;

import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.firebase.FirebaseException;

/* JADX INFO: loaded from: classes2.dex */
public class StorageException extends FirebaseException {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int ERROR_BUCKET_NOT_FOUND = -13011;
    public static final int ERROR_CANCELED = -13040;
    public static final int ERROR_INVALID_CHECKSUM = -13031;
    public static final int ERROR_NOT_AUTHENTICATED = -13020;
    public static final int ERROR_NOT_AUTHORIZED = -13021;
    public static final int ERROR_OBJECT_NOT_FOUND = -13010;
    public static final int ERROR_PROJECT_NOT_FOUND = -13012;
    public static final int ERROR_QUOTA_EXCEEDED = -13013;
    public static final int ERROR_RETRY_LIMIT_EXCEEDED = -13030;
    public static final int ERROR_UNKNOWN = -13000;
    private Throwable cause;
    private final int errorCode;
    private final int httpResultCode;

    public StorageException(int i10, Throwable th2, int i11) {
        super(getErrorMessageForCode(i10));
        this.cause = th2;
        this.errorCode = i10;
        this.httpResultCode = i11;
        Log.e("StorageException", "StorageException has occurred.\n" + getErrorMessageForCode(i10) + "\n Code: " + i10 + " HttpResult: " + i11);
        Throwable th3 = this.cause;
        if (th3 != null) {
            Log.e("StorageException", th3.getMessage(), this.cause);
        }
    }

    public static StorageException fromErrorStatus(Status status) {
        int i10;
        com.google.android.gms.common.internal.l.h(status);
        int i11 = status.f7228b;
        com.google.android.gms.common.internal.l.b(!(i11 <= 0));
        if (i11 == 16) {
            i10 = ERROR_CANCELED;
        } else {
            i10 = status.equals(Status.f7225h) ? ERROR_RETRY_LIMIT_EXCEEDED : ERROR_UNKNOWN;
        }
        return new StorageException(i10, null, 0);
    }

    public static StorageException fromException(Throwable th2) {
        return fromExceptionAndHttpCode(th2, 0);
    }

    public static StorageException fromExceptionAndHttpCode(Throwable th2, int i10) {
        int i11;
        if (th2 instanceof StorageException) {
            return (StorageException) th2;
        }
        if ((i10 == 0 || (i10 >= 200 && i10 < 300)) && th2 == null) {
            return null;
        }
        if (th2 instanceof CancelException) {
            i11 = ERROR_CANCELED;
        } else if (i10 == -2) {
            i11 = ERROR_RETRY_LIMIT_EXCEEDED;
        } else if (i10 == 401) {
            i11 = ERROR_NOT_AUTHENTICATED;
        } else if (i10 == 409) {
            i11 = ERROR_INVALID_CHECKSUM;
        } else if (i10 != 403) {
            i11 = i10 != 404 ? ERROR_UNKNOWN : ERROR_OBJECT_NOT_FOUND;
        } else {
            i11 = ERROR_NOT_AUTHORIZED;
        }
        return new StorageException(i11, th2, i10);
    }

    public static String getErrorMessageForCode(int i10) {
        if (i10 == -13040) {
            return "The operation was cancelled.";
        }
        if (i10 == -13031) {
            return "Object has a checksum which does not match. Please retry the operation.";
        }
        if (i10 == -13030) {
            return "The operation retry limit has been exceeded.";
        }
        if (i10 == -13021) {
            return "User does not have permission to access this object.";
        }
        if (i10 == -13020) {
            return "User is not authenticated, please authenticate using Firebase Authentication and try again.";
        }
        switch (i10) {
            case ERROR_QUOTA_EXCEEDED /* -13013 */:
                return "Quota for bucket exceeded, please view quota on www.firebase.google.com/storage.";
            case ERROR_PROJECT_NOT_FOUND /* -13012 */:
                return "Project does not exist.";
            case ERROR_BUCKET_NOT_FOUND /* -13011 */:
                return "Bucket does not exist.";
            case ERROR_OBJECT_NOT_FOUND /* -13010 */:
                return "Object does not exist at location.";
            default:
                return "An unknown error occurred, please check the HTTP result code and inner exception for server response.";
        }
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        Throwable th2;
        th2 = this.cause;
        if (th2 == this) {
            return null;
        }
        return th2;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public int getHttpResultCode() {
        return this.httpResultCode;
    }

    public boolean getIsRecoverableException() {
        return getErrorCode() == -13030;
    }
}
