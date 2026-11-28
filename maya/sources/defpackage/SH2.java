package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class SH2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<SH2> CREATOR = new F2(18);
    public final int N;
    public final C8313wP O;
    public final C2783aI2 P;

    public SH2(int i, C8313wP c8313wP, C2783aI2 c2783aI2) {
        this.N = i;
        this.O = c8313wP;
        this.P = c2783aI2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        XX2.e(parcel, 2, this.O, i);
        XX2.e(parcel, 3, this.P, i);
        XX2.k(parcel, j);
    }
}
