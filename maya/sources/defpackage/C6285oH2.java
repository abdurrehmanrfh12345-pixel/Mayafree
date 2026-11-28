package defpackage;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: oH2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6285oH2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C6285oH2> CREATOR = new F2(12);
    public final int N;
    public final int O;
    public final Intent P;

    public C6285oH2(int i, int i2, Intent intent) {
        this.N = i;
        this.O = i2;
        this.P = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        XX2.l(parcel, 2, 4);
        parcel.writeInt(this.O);
        XX2.e(parcel, 3, this.P, i);
        XX2.k(parcel, j);
    }
}
