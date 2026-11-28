package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class ZI2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<ZI2> CREATOR = new EI2(12);
    public final C5293kJ2 N;
    public final String O;
    public final String P;
    public final C5793mJ2[] Q;
    public final C4291gJ2[] R;
    public final String[] S;
    public final PI2[] T;

    public ZI2(C5293kJ2 c5293kJ2, String str, String str2, C5793mJ2[] c5793mJ2Arr, C4291gJ2[] c4291gJ2Arr, String[] strArr, PI2[] pi2Arr) {
        this.N = c5293kJ2;
        this.O = str;
        this.P = str2;
        this.Q = c5793mJ2Arr;
        this.R = c4291gJ2Arr;
        this.S = strArr;
        this.T = pi2Arr;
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
