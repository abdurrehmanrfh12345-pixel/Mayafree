package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: wY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8352wY2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C8352wY2> CREATOR = new F2(27);
    public String N;
    public String O;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.f(parcel, 2, this.N);
        XX2.f(parcel, 3, this.O);
        XX2.k(parcel, j);
    }
}
