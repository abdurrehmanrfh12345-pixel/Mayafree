package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: sU2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7336sU2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C7336sU2> CREATOR = new A03(4);
    public C7598tX2 N;
    public String O;
    public String P;
    public YX2[] Q;
    public C5345kW2[] R;
    public String[] S;
    public UQ2[] T;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.e(parcel, 2, this.N, i);
        XX2.f(parcel, 3, this.O);
        XX2.f(parcel, 4, this.P);
        XX2.h(parcel, 5, this.Q, i);
        XX2.h(parcel, 6, this.R, i);
        XX2.g(parcel, 7, this.S);
        XX2.h(parcel, 8, this.T, i);
        XX2.k(parcel, j);
    }
}
