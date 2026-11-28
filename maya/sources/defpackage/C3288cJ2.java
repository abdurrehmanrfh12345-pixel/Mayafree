package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: cJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3288cJ2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C3288cJ2> CREATOR = new EI2(13);
    public final String N;
    public final String O;
    public final String P;
    public final String Q;
    public final String R;
    public final String S;
    public final String T;
    public final String U;
    public final String V;
    public final String W;
    public final String X;
    public final String Y;
    public final String Z;
    public final String a0;

    public C3288cJ2(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        this.N = str;
        this.O = str2;
        this.P = str3;
        this.Q = str4;
        this.R = str5;
        this.S = str6;
        this.T = str7;
        this.U = str8;
        this.V = str9;
        this.W = str10;
        this.X = str11;
        this.Y = str12;
        this.Z = str13;
        this.a0 = str14;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.f(parcel, 1, this.N);
        XX2.f(parcel, 2, this.O);
        XX2.f(parcel, 3, this.P);
        XX2.f(parcel, 4, this.Q);
        XX2.f(parcel, 5, this.R);
        XX2.f(parcel, 6, this.S);
        XX2.f(parcel, 7, this.T);
        XX2.f(parcel, 8, this.U);
        XX2.f(parcel, 9, this.V);
        XX2.f(parcel, 10, this.W);
        XX2.f(parcel, 11, this.X);
        XX2.f(parcel, 12, this.Y);
        XX2.f(parcel, 13, this.Z);
        XX2.f(parcel, 14, this.a0);
        XX2.k(parcel, j);
    }
}
