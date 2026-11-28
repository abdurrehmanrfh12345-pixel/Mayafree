package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: uV2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7840uV2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C7840uV2> CREATOR = new A03(17);
    public String N;
    public String O;
    public String P;
    public String Q;
    public String R;
    public String S;
    public String T;
    public String U;
    public String V;
    public String W;
    public String X;
    public String Y;
    public String Z;
    public String a0;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.f(parcel, 2, this.N);
        XX2.f(parcel, 3, this.O);
        XX2.f(parcel, 4, this.P);
        XX2.f(parcel, 5, this.Q);
        XX2.f(parcel, 6, this.R);
        XX2.f(parcel, 7, this.S);
        XX2.f(parcel, 8, this.T);
        XX2.f(parcel, 9, this.U);
        XX2.f(parcel, 10, this.V);
        XX2.f(parcel, 11, this.W);
        XX2.f(parcel, 12, this.X);
        XX2.f(parcel, 13, this.Y);
        XX2.f(parcel, 14, this.Z);
        XX2.f(parcel, 15, this.a0);
        XX2.k(parcel, j);
    }
}
