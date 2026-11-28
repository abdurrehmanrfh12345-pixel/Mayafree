package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: mJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5793mJ2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C5793mJ2> CREATOR = new EI2(20);
    public final int N;
    public final String O;

    public C5793mJ2(int i, String str) {
        this.N = i;
        this.O = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        XX2.f(parcel, 2, this.O);
        XX2.k(parcel, j);
    }
}
