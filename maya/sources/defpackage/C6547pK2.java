package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: pK2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6547pK2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C6547pK2> CREATOR = new EI2(17);
    public final float[] N;
    public final int O;
    public final boolean P;

    public C6547pK2(float[] fArr, int i, boolean z) {
        this.N = fArr;
        this.O = i;
        this.P = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        float[] fArr = this.N;
        if (fArr != null) {
            int j2 = XX2.j(parcel, 1);
            parcel.writeFloatArray(fArr);
            XX2.k(parcel, j2);
        }
        XX2.l(parcel, 2, 4);
        parcel.writeInt(this.O);
        XX2.l(parcel, 3, 4);
        parcel.writeInt(this.P ? 1 : 0);
        XX2.k(parcel, j);
    }
}
