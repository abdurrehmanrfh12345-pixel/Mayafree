package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: kW2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5345kW2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C5345kW2> CREATOR = new F2(23);
    public int N;
    public String O;
    public String P;
    public String Q;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 2, 4);
        parcel.writeInt(this.N);
        XX2.f(parcel, 3, this.O);
        XX2.f(parcel, 4, this.P);
        XX2.f(parcel, 5, this.Q);
        XX2.k(parcel, j);
    }
}
