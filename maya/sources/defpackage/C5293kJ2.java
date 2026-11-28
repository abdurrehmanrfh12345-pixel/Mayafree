package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: kJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5293kJ2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C5293kJ2> CREATOR = new EI2(19);
    public final String N;
    public final String O;
    public final String P;
    public final String Q;
    public final String R;
    public final String S;
    public final String T;

    public C5293kJ2(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.N = str;
        this.O = str2;
        this.P = str3;
        this.Q = str4;
        this.R = str5;
        this.S = str6;
        this.T = str7;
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
        XX2.k(parcel, j);
    }
}
