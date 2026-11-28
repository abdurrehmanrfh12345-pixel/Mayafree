package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class JJ2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<JJ2> CREATOR = new EI2(8);
    public final C6547pK2 N;
    public final C7046rK2 O;
    public final boolean P;

    public JJ2(C6547pK2 c6547pK2, C7046rK2 c7046rK2, boolean z) {
        this.N = c6547pK2;
        this.O = c7046rK2;
        this.P = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.e(parcel, 1, this.N, i);
        XX2.e(parcel, 2, this.O, i);
        XX2.l(parcel, 3, 4);
        parcel.writeInt(1);
        XX2.l(parcel, 4, 4);
        parcel.writeInt(this.P ? 1 : 0);
        XX2.k(parcel, j);
    }
}
