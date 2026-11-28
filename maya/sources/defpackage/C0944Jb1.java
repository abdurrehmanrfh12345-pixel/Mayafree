package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: Jb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0944Jb1 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C0944Jb1> CREATOR = new F2(9);
    public final boolean N;
    public final int O;

    public C0944Jb1(boolean z, int i) {
        this.N = z;
        this.O = i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N ? 1 : 0);
        XX2.l(parcel, 2, 4);
        parcel.writeInt(this.O);
        XX2.k(parcel, j);
    }
}
