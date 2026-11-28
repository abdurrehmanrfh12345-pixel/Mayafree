package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: jM1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5053jM1 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C5053jM1> CREATOR = new EI2(1);
    public final int N;
    public final boolean O;
    public final boolean P;
    public final int Q;
    public final int R;

    public C5053jM1(int i, boolean z, boolean z2, int i2, int i3) {
        this.N = i;
        this.O = z;
        this.P = z2;
        this.Q = i2;
        this.R = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        XX2.l(parcel, 2, 4);
        parcel.writeInt(this.O ? 1 : 0);
        XX2.l(parcel, 3, 4);
        parcel.writeInt(this.P ? 1 : 0);
        XX2.l(parcel, 4, 4);
        parcel.writeInt(this.Q);
        XX2.l(parcel, 5, 4);
        parcel.writeInt(this.R);
        XX2.k(parcel, j);
    }
}
