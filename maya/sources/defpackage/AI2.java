package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class AI2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<AI2> CREATOR = new EI2(0);
    public int N;
    public boolean O;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AI2)) {
            return false;
        }
        AI2 ai2 = (AI2) obj;
        return this.N == ai2.N && AbstractC8312wO2.a(Boolean.valueOf(this.O), Boolean.valueOf(ai2.O));
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.N), Boolean.valueOf(this.O)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        int i2 = this.N;
        XX2.l(parcel, 2, 4);
        parcel.writeInt(i2);
        XX2.l(parcel, 3, 4);
        parcel.writeInt(this.O ? 1 : 0);
        XX2.k(parcel, j);
    }
}
