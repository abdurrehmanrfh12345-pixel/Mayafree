package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class YX2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<YX2> CREATOR = new F2(26);
    public int N;
    public String O;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 2, 4);
        parcel.writeInt(this.N);
        XX2.f(parcel, 3, this.O);
        XX2.k(parcel, j);
    }
}
