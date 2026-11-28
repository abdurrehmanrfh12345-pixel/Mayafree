package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class RH2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<RH2> CREATOR = new F2(17);
    public final int N;
    public final YH2 O;

    public RH2(int i, YH2 yh2) {
        this.N = i;
        this.O = yh2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        XX2.e(parcel, 2, this.O, i);
        XX2.k(parcel, j);
    }
}
