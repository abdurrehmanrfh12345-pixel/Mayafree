package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class RI2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<RI2> CREATOR = new EI2(3);
    public int N;
    public final int O;
    public final int P;
    public final long Q;
    public final int R;

    public RI2(int i, int i2, int i3, int i4, long j) {
        this.N = i;
        this.O = i2;
        this.P = i3;
        this.Q = j;
        this.R = i4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        int i2 = this.N;
        XX2.l(parcel, 2, 4);
        parcel.writeInt(i2);
        XX2.l(parcel, 3, 4);
        parcel.writeInt(this.O);
        XX2.l(parcel, 4, 4);
        parcel.writeInt(this.P);
        XX2.l(parcel, 5, 8);
        parcel.writeLong(this.Q);
        XX2.l(parcel, 6, 4);
        parcel.writeInt(this.R);
        XX2.k(parcel, j);
    }
}
