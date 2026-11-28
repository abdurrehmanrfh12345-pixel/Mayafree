package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* renamed from: Bg2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0133Bg2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C0133Bg2> CREATOR = new F2(10);
    public final int N;
    public List O;

    public C0133Bg2(int i, List list) {
        this.N = i;
        this.O = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        XX2.i(parcel, 2, this.O);
        XX2.k(parcel, j);
    }
}
