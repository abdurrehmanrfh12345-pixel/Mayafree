package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class u13 extends AbstractC7962v0 {
    public static final Parcelable.Creator<u13> CREATOR = new A03(8);
    public final y13 N;
    public final String O;
    public final String P;
    public final z13[] Q;
    public final w13[] R;
    public final String[] S;
    public final r13[] T;

    public u13(y13 y13Var, String str, String str2, z13[] z13VarArr, w13[] w13VarArr, String[] strArr, r13[] r13VarArr) {
        this.N = y13Var;
        this.O = str;
        this.P = str2;
        this.Q = z13VarArr;
        this.R = w13VarArr;
        this.S = strArr;
        this.T = r13VarArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.e(parcel, 1, this.N, i);
        XX2.f(parcel, 2, this.O);
        XX2.f(parcel, 3, this.P);
        XX2.h(parcel, 4, this.Q, i);
        XX2.h(parcel, 5, this.R, i);
        XX2.g(parcel, 6, this.S);
        XX2.h(parcel, 7, this.T, i);
        XX2.k(parcel, j);
    }
}
