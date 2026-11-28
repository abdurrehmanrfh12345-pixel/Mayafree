package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class FJ2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<FJ2> CREATOR = new EI2(7);
    public final int N;
    public final boolean O;

    public FJ2(int i, boolean z) {
        this.N = i;
        this.O = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        XX2.l(parcel, 2, 4);
        parcel.writeInt(this.O ? 1 : 0);
        XX2.k(parcel, j);
    }
}
