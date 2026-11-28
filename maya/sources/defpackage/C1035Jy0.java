package defpackage;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: Jy0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1035Jy0 implements Parcelable {
    public static final Parcelable.Creator<C1035Jy0> CREATOR = new F2(2);
    public final IntentSender N;
    public final Intent O;
    public final int P;
    public final int Q;

    public C1035Jy0(IntentSender intentSender, Intent intent, int i, int i2) {
        this.N = intentSender;
        this.O = intent;
        this.P = i;
        this.Q = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.N, i);
        parcel.writeParcelable(this.O, i);
        parcel.writeInt(this.P);
        parcel.writeInt(this.Q);
    }
}
