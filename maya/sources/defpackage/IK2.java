package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class IK2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<IK2> CREATOR = new EI2(25);
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final long R;

    public IK2(int i, int i2, int i3, int i4, long j) {
        this.N = i;
        this.O = i2;
        this.P = i3;
        this.Q = i4;
        this.R = j;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        XX2.l(parcel, 2, 4);
        parcel.writeInt(this.O);
        XX2.l(parcel, 3, 4);
        parcel.writeInt(this.P);
        XX2.l(parcel, 4, 4);
        parcel.writeInt(this.Q);
        XX2.l(parcel, 5, 8);
        parcel.writeLong(this.R);
        XX2.k(parcel, j);
    }
}
