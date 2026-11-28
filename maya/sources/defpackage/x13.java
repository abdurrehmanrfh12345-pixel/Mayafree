package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class x13 extends AbstractC7962v0 {
    public static final Parcelable.Creator<x13> CREATOR = new A03(11);
    public final double N;
    public final double O;

    public x13(double d, double d2) {
        this.N = d;
        this.O = d2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 8);
        parcel.writeDouble(this.N);
        XX2.l(parcel, 2, 8);
        parcel.writeDouble(this.O);
        XX2.k(parcel, j);
    }
}
