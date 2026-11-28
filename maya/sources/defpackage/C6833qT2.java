package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: qT2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6833qT2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C6833qT2> CREATOR = new A03(2);
    public String N;
    public String O;
    public String P;
    public String Q;
    public String R;
    public C2823aS2 S;
    public C2823aS2 T;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.f(parcel, 2, this.N);
        XX2.f(parcel, 3, this.O);
        XX2.f(parcel, 4, this.P);
        XX2.f(parcel, 5, this.Q);
        XX2.f(parcel, 6, this.R);
        XX2.e(parcel, 7, this.S, i);
        XX2.e(parcel, 8, this.T, i);
        XX2.k(parcel, j);
    }
}
