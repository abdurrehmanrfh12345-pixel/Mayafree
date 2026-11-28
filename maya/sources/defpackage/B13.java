package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class B13 extends AbstractC7962v0 {
    public static final Parcelable.Creator<B13> CREATOR = new A03(15);
    public final String N;
    public final String O;

    public B13(String str, String str2) {
        this.N = str;
        this.O = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.f(parcel, 1, this.N);
        XX2.f(parcel, 2, this.O);
        XX2.k(parcel, j);
    }
}
