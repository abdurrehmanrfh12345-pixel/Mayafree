package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class K91 extends AbstractC7962v0 {
    public static final Parcelable.Creator<K91> CREATOR = new F2(19);
    public final int N;
    public final int O;
    public final int P;
    public final long Q;
    public final long R;
    public final String S;
    public final String T;
    public final int U;
    public final int V;

    public K91(int i, int i2, int i3, long j, long j2, String str, String str2, int i4, int i5) {
        this.N = i;
        this.O = i2;
        this.P = i3;
        this.Q = j;
        this.R = j2;
        this.S = str;
        this.T = str2;
        this.U = i4;
        this.V = i5;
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
        XX2.l(parcel, 4, 8);
        parcel.writeLong(this.Q);
        XX2.l(parcel, 5, 8);
        parcel.writeLong(this.R);
        XX2.f(parcel, 6, this.S);
        XX2.f(parcel, 7, this.T);
        XX2.l(parcel, 8, 4);
        parcel.writeInt(this.U);
        XX2.l(parcel, 9, 4);
        parcel.writeInt(this.V);
        XX2.k(parcel, j);
    }
}
