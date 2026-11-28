package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: pT2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6583pT2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C6583pT2> CREATOR = new EI2(27);
    public Bundle N;
    public C3605da0[] O;
    public int P;
    public BP Q;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        Bundle bundle = this.N;
        if (bundle != null) {
            int j2 = XX2.j(parcel, 1);
            parcel.writeBundle(bundle);
            XX2.k(parcel, j2);
        }
        XX2.h(parcel, 2, this.O, i);
        XX2.l(parcel, 3, 4);
        parcel.writeInt(this.P);
        XX2.e(parcel, 4, this.Q, i);
        XX2.k(parcel, j);
    }
}
