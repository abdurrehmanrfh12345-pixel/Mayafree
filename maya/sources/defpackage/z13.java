package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class z13 extends AbstractC7962v0 {
    public static final Parcelable.Creator<z13> CREATOR = new A03(13);
    public final int N;
    public final String O;

    public z13(int i, String str) {
        this.N = i;
        this.O = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        XX2.f(parcel, 2, this.O);
        XX2.k(parcel, j);
    }
}
