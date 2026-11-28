package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: Ve1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2203Ve1 implements Parcelable {
    public static final Parcelable.Creator<C2203Ve1> CREATOR = new F2(3);
    public final String N;
    public final int O;
    public final Bundle P;
    public final Bundle Q;

    public C2203Ve1(C1995Te1 c1995Te1) {
        this.N = c1995Te1.S;
        this.O = c1995Te1.O.T;
        this.P = c1995Te1.g();
        Bundle bundle = new Bundle();
        this.Q = bundle;
        c1995Te1.V.t(bundle);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.N);
        parcel.writeInt(this.O);
        parcel.writeBundle(this.P);
        parcel.writeBundle(this.Q);
    }

    public C2203Ve1(Parcel parcel) {
        this.N = parcel.readString();
        this.O = parcel.readInt();
        this.P = parcel.readBundle(C2203Ve1.class.getClassLoader());
        this.Q = parcel.readBundle(C2203Ve1.class.getClassLoader());
    }
}
