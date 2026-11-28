package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: lK2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5547lK2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C5547lK2> CREATOR = new EI2(16);
    public final boolean N;
    public final byte[] O;
    public final boolean P;
    public final float Q;
    public final boolean R;

    public C5547lK2(boolean z, byte[] bArr, boolean z2, float f, boolean z3) {
        this.N = z;
        this.O = bArr;
        this.P = z2;
        this.Q = f;
        this.R = z3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N ? 1 : 0);
        XX2.d(parcel, 2, this.O);
        XX2.l(parcel, 3, 4);
        parcel.writeInt(this.P ? 1 : 0);
        XX2.l(parcel, 4, 4);
        parcel.writeFloat(this.Q);
        XX2.l(parcel, 5, 4);
        parcel.writeInt(this.R ? 1 : 0);
        XX2.k(parcel, j);
    }
}
