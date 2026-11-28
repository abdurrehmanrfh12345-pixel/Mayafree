package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class PI2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<PI2> CREATOR = new EI2(2);
    public final int N;
    public final String[] O;

    public PI2(int i, String[] strArr) {
        this.N = i;
        this.O = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        XX2.g(parcel, 2, this.O);
        XX2.k(parcel, j);
    }
}
