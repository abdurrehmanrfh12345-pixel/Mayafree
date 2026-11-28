package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: hJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4542hJ2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C4542hJ2> CREATOR = new EI2(15);
    public final double N;
    public final double O;

    public C4542hJ2(double d, double d2) {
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
