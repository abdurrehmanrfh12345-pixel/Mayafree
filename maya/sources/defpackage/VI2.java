package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class VI2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<VI2> CREATOR = new EI2(11);
    public final String N;
    public final String O;
    public final String P;
    public final String Q;
    public final String R;
    public final SI2 S;
    public final SI2 T;

    public VI2(String str, String str2, String str3, String str4, String str5, SI2 si2, SI2 si22) {
        this.N = str;
        this.O = str2;
        this.P = str3;
        this.Q = str4;
        this.R = str5;
        this.S = si2;
        this.T = si22;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.f(parcel, 1, this.N);
        XX2.f(parcel, 2, this.O);
        XX2.f(parcel, 3, this.P);
        XX2.f(parcel, 4, this.Q);
        XX2.f(parcel, 5, this.R);
        XX2.e(parcel, 6, this.S, i);
        XX2.e(parcel, 7, this.T, i);
        XX2.k(parcel, j);
    }
}
