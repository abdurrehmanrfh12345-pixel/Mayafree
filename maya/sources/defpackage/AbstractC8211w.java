package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8211w implements Parcelable {
    public final Parcelable N;
    public static final C7961v O = new AbstractC8211w();
    public static final Parcelable.Creator<AbstractC8211w> CREATOR = new C3169bq1(1);

    public AbstractC8211w() {
        this.N = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.N, i);
    }

    public AbstractC8211w(Parcelable parcelable) {
        if (parcelable != null) {
            this.N = parcelable == O ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbstractC8211w(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.N = readParcelable == null ? O : readParcelable;
    }
}
