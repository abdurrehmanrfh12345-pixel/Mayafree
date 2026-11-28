package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class NV implements Parcelable {
    public static final Parcelable.Creator<NV> CREATOR = new F2(1);
    public final int N;

    public NV(int i) {
        this.N = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NV) && this.N == ((NV) obj).N;
    }

    public final int hashCode() {
        return Integer.hashCode(this.N);
    }

    public final String toString() {
        return AbstractC5894mj.l(new StringBuilder("DefaultLazyKey(index="), this.N, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.N);
    }
}
