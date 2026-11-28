package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: rK2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7046rK2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C7046rK2> CREATOR = new EI2(18);
    public final float[] N;

    public C7046rK2(float[] fArr) {
        this.N = fArr;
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
        XX2.k(parcel, j);
    }
}
