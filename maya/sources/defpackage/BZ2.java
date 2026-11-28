package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class BZ2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<BZ2> CREATOR = new F2(29);
    public String N;
    public String O;
    public int P;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.f(parcel, 2, this.N);
        XX2.f(parcel, 3, this.O);
        XX2.l(parcel, 4, 4);
        parcel.writeInt(this.P);
        XX2.k(parcel, j);
    }
}
