package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class LJ2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<LJ2> CREATOR = new EI2(9);
    public final C5547lK2 N;

    public LJ2(C5547lK2 c5547lK2) {
        this.N = c5547lK2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.e(parcel, 1, this.N, i);
        XX2.k(parcel, j);
    }
}
