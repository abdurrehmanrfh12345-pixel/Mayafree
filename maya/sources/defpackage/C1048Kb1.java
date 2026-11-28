package defpackage;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: Kb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1048Kb1 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C1048Kb1> CREATOR = new F2(11);
    public final PendingIntent N;

    public C1048Kb1(PendingIntent pendingIntent) {
        this.N = pendingIntent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.e(parcel, 1, this.N, i);
        XX2.k(parcel, j);
    }
}
