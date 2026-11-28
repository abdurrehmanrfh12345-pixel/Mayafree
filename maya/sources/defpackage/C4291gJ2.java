package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: gJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4291gJ2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C4291gJ2> CREATOR = new EI2(14);
    public final int N;
    public final String O;
    public final String P;
    public final String Q;

    public C4291gJ2(int i, String str, String str2, String str3) {
        this.N = i;
        this.O = str;
        this.P = str2;
        this.Q = str3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        XX2.f(parcel, 2, this.O);
        XX2.f(parcel, 3, this.P);
        XX2.f(parcel, 4, this.Q);
        XX2.k(parcel, j);
    }
}
