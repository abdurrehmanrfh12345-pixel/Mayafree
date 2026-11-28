package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class BP extends AbstractC7962v0 {
    public static final Parcelable.Creator<BP> CREATOR = new EI2(28);
    public final C5053jM1 N;
    public final boolean O;
    public final boolean P;
    public final int[] Q;
    public final int R;
    public final int[] S;

    public BP(C5053jM1 c5053jM1, boolean z, boolean z2, int[] iArr, int i, int[] iArr2) {
        this.N = c5053jM1;
        this.O = z;
        this.P = z2;
        this.Q = iArr;
        this.R = i;
        this.S = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.e(parcel, 1, this.N, i);
        XX2.l(parcel, 2, 4);
        parcel.writeInt(this.O ? 1 : 0);
        XX2.l(parcel, 3, 4);
        parcel.writeInt(this.P ? 1 : 0);
        int[] iArr = this.Q;
        if (iArr != null) {
            int j2 = XX2.j(parcel, 4);
            parcel.writeIntArray(iArr);
            XX2.k(parcel, j2);
        }
        XX2.l(parcel, 5, 4);
        parcel.writeInt(this.R);
        int[] iArr2 = this.S;
        if (iArr2 != null) {
            int j3 = XX2.j(parcel, 6);
            parcel.writeIntArray(iArr2);
            XX2.k(parcel, j3);
        }
        XX2.k(parcel, j);
    }
}
