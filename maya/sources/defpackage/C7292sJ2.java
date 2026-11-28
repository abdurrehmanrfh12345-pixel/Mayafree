package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: sJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7292sJ2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C7292sJ2> CREATOR = new EI2(24);
    public final String N;
    public final String O;
    public final int P;

    public C7292sJ2(String str, int i, String str2) {
        this.N = str;
        this.O = str2;
        this.P = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.f(parcel, 1, this.N);
        XX2.f(parcel, 2, this.O);
        XX2.l(parcel, 3, 4);
        parcel.writeInt(this.P);
        XX2.k(parcel, j);
    }
}
