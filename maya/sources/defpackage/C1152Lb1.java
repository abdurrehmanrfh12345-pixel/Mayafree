package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: Lb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1152Lb1 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C1152Lb1> CREATOR = new F2(15);
    public final int N;
    public final boolean O;

    public C1152Lb1(int i, boolean z) {
        this.N = i;
        this.O = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        XX2.l(parcel, 2, 4);
        parcel.writeInt(this.O ? 1 : 0);
        XX2.k(parcel, j);
    }
}
