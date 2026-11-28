package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: Wm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2340Wm2 extends AbstractC8211w {
    public static final Parcelable.Creator<C2340Wm2> CREATOR = new C3169bq1(3);
    public int P;
    public boolean Q;

    public C2340Wm2(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.P = parcel.readInt();
        this.Q = parcel.readInt() != 0;
    }

    @Override // defpackage.AbstractC8211w, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.P);
        parcel.writeInt(this.Q ? 1 : 0);
    }
}
