package defpackage;

import android.os.Parcel;

/* loaded from: classes.dex */
public final class HI2 extends AbstractC5785mH2 {
    public final C3462d03[] h(BinderC3387ci1 binderC3387ci1, RI2 ri2) {
        Parcel c = c();
        int i = CK2.a;
        c.writeStrongBinder(binderC3387ci1);
        c.writeInt(1);
        ri2.writeToParcel(c, 0);
        Parcel f = f(c, 1);
        C3462d03[] c3462d03Arr = (C3462d03[]) f.createTypedArray(C3462d03.CREATOR);
        f.recycle();
        return c3462d03Arr;
    }
}
