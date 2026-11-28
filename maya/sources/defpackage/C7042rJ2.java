package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: rJ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7042rJ2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C7042rJ2> CREATOR = new EI2(23);
    public final String N;
    public final String O;

    public C7042rJ2(String str, String str2) {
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
