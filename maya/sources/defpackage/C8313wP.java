package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* renamed from: wP, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8313wP extends AbstractC7962v0 {
    public final int N;
    public final int O;
    public final PendingIntent P;
    public final String Q;
    public static final C8313wP R = new C8313wP(0);
    public static final Parcelable.Creator<C8313wP> CREATOR = new EI2(6);

    public C8313wP(int i, int i2, PendingIntent pendingIntent, String str) {
        this.N = i;
        this.O = i2;
        this.P = pendingIntent;
        this.Q = str;
    }

    public static String a(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case TYPE_UINT32_VALUE:
                        return "CANCELED";
                    case TYPE_ENUM_VALUE:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case TYPE_SINT32_VALUE:
                        return "SIGN_IN_FAILED";
                    case TYPE_SINT64_VALUE:
                        return "SERVICE_UPDATING";
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return AbstractC5894mj.i("UNKNOWN_ERROR_CODE(", i, ")");
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C8313wP)) {
            return false;
        }
        C8313wP c8313wP = (C8313wP) obj;
        return this.O == c8313wP.O && AbstractC8312wO2.a(this.P, c8313wP.P) && AbstractC8312wO2.a(this.Q, c8313wP.Q);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.O), this.P, this.Q});
    }

    public final String toString() {
        C4275gF2 c4275gF2 = new C4275gF2(this);
        c4275gF2.g(a(this.O), "statusCode");
        c4275gF2.g(this.P, "resolution");
        c4275gF2.g(this.Q, "message");
        return c4275gF2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        XX2.l(parcel, 2, 4);
        parcel.writeInt(this.O);
        XX2.e(parcel, 3, this.P, i);
        XX2.f(parcel, 4, this.Q);
        XX2.k(parcel, j);
    }

    public C8313wP(int i) {
        this(1, i, null, null);
    }

    public C8313wP(int i, PendingIntent pendingIntent) {
        this(1, i, pendingIntent, null);
    }
}
