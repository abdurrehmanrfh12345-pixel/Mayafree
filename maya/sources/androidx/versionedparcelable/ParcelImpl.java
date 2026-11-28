package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.C5190ju2;
import defpackage.F2;
import defpackage.InterfaceC5441ku2;

/* loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new F2(5);
    public final InterfaceC5441ku2 N;

    public ParcelImpl(Parcel parcel) {
        this.N = new C5190ju2(parcel).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new C5190ju2(parcel).i(this.N);
    }
}
