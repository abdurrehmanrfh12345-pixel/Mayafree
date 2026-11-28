package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class SI2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<SI2> CREATOR = new EI2(10);
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final boolean T;
    public final String U;

    public SI2(int i, int i2, int i3, int i4, int i5, int i6, boolean z, String str) {
        this.N = i;
        this.O = i2;
        this.P = i3;
        this.Q = i4;
        this.R = i5;
        this.S = i6;
        this.T = z;
        this.U = str;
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
        XX2.l(parcel, 5, 4);
        parcel.writeInt(this.R);
        XX2.l(parcel, 6, 4);
        parcel.writeInt(this.S);
        XX2.l(parcel, 7, 4);
        parcel.writeInt(this.T ? 1 : 0);
        XX2.f(parcel, 8, this.U);
        XX2.k(parcel, j);
    }
}
