package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class w13 extends AbstractC7962v0 {
    public static final Parcelable.Creator<w13> CREATOR = new A03(10);
    public final int N;
    public final String O;
    public final String P;
    public final String Q;

    public w13(int i, String str, String str2, String str3) {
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
