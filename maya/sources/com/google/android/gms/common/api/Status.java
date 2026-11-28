package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.crypto.tink.subtle.Base64;
import defpackage.AbstractC4244g8;
import defpackage.AbstractC7962v0;
import defpackage.AbstractC8312wO2;
import defpackage.C4275gF2;
import defpackage.C8313wP;
import defpackage.EI2;
import defpackage.XX2;
import java.util.Arrays;
import org.tensorflow.lite.nnapi.NnApiDelegate;

/* loaded from: classes.dex */
public final class Status extends AbstractC7962v0 implements ReflectedParcelable {
    public static final Parcelable.Creator<Status> CREATOR = new EI2(5);
    public final int N;
    public final String O;
    public final PendingIntent P;
    public final C8313wP Q;

    public Status(int i, String str, PendingIntent pendingIntent, C8313wP c8313wP) {
        this.N = i;
        this.O = str;
        this.P = pendingIntent;
        this.Q = c8313wP;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.N == status.N && AbstractC8312wO2.a(this.O, status.O) && AbstractC8312wO2.a(this.P, status.P) && AbstractC8312wO2.a(this.Q, status.Q);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.N), this.O, this.P, this.Q});
    }

    public final String toString() {
        C4275gF2 c4275gF2 = new C4275gF2(this);
        String str = this.O;
        if (str == null) {
            int i = this.N;
            switch (i) {
                case NnApiDelegate.Options.EXECUTION_PREFERENCE_UNDEFINED /* -1 */:
                    str = "SUCCESS_CACHE";
                    break;
                case 0:
                    str = "SUCCESS";
                    break;
                case 1:
                case 9:
                case 11:
                case 12:
                default:
                    str = AbstractC4244g8.j("unknown status code: ", i);
                    break;
                case 2:
                    str = "SERVICE_VERSION_UPDATE_REQUIRED";
                    break;
                case 3:
                    str = "SERVICE_DISABLED";
                    break;
                case 4:
                    str = "SIGN_IN_REQUIRED";
                    break;
                case 5:
                    str = "INVALID_ACCOUNT";
                    break;
                case 6:
                    str = "RESOLUTION_REQUIRED";
                    break;
                case 7:
                    str = "NETWORK_ERROR";
                    break;
                case 8:
                    str = "INTERNAL_ERROR";
                    break;
                case 10:
                    str = "DEVELOPER_ERROR";
                    break;
                case TYPE_UINT32_VALUE:
                    str = "ERROR";
                    break;
                case TYPE_ENUM_VALUE:
                    str = "INTERRUPTED";
                    break;
                case 15:
                    str = "TIMEOUT";
                    break;
                case 16:
                    str = "CANCELED";
                    break;
                case TYPE_SINT32_VALUE:
                    str = "API_NOT_CONNECTED";
                    break;
                case TYPE_SINT64_VALUE:
                    str = "DEAD_CLIENT";
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    str = "REMOTE_EXCEPTION";
                    break;
                case 20:
                    str = "CONNECTION_SUSPENDED_DURING_CALL";
                    break;
                case 21:
                    str = "RECONNECTION_TIMED_OUT_DURING_UPDATE";
                    break;
                case 22:
                    str = "RECONNECTION_TIMED_OUT";
                    break;
            }
        }
        c4275gF2.g(str, "statusCode");
        c4275gF2.g(this.P, "resolution");
        return c4275gF2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        XX2.f(parcel, 2, this.O);
        XX2.e(parcel, 3, this.P, i);
        XX2.e(parcel, 4, this.Q, i);
        XX2.k(parcel, j);
    }
}
