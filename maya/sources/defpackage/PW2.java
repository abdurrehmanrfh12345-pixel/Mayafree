package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class PW2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<PW2> CREATOR = new F2(24);
    public double N;
    public double O;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 2, 8);
        parcel.writeDouble(this.N);
        XX2.l(parcel, 3, 8);
        parcel.writeDouble(this.O);
        XX2.k(parcel, j);
    }
}
