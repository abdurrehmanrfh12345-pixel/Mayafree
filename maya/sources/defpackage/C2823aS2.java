package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: aS2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2823aS2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C2823aS2> CREATOR = new A03(1);
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public boolean T;
    public String U;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 2, 4);
        parcel.writeInt(this.N);
        XX2.l(parcel, 3, 4);
        parcel.writeInt(this.O);
        XX2.l(parcel, 4, 4);
        parcel.writeInt(this.P);
        XX2.l(parcel, 5, 4);
        parcel.writeInt(this.Q);
        XX2.l(parcel, 6, 4);
        parcel.writeInt(this.R);
        XX2.l(parcel, 7, 4);
        parcel.writeInt(this.S);
        XX2.l(parcel, 8, 4);
        parcel.writeInt(this.T ? 1 : 0);
        XX2.f(parcel, 9, this.U);
        XX2.k(parcel, j);
    }
}
