package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: aI2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2783aI2 extends AbstractC7962v0 {
    public static final Parcelable.Creator<C2783aI2> CREATOR = new F2(21);
    public final int N;
    public final IBinder O;
    public final C8313wP P;
    public final boolean Q;
    public final boolean R;

    public C2783aI2(int i, IBinder iBinder, C8313wP c8313wP, boolean z, boolean z2) {
        this.N = i;
        this.O = iBinder;
        this.P = c8313wP;
        this.Q = z;
        this.R = z2;
    }

    public final boolean equals(Object obj) {
        Object abstractC5785mH2;
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2783aI2)) {
            return false;
        }
        C2783aI2 c2783aI2 = (C2783aI2) obj;
        if (this.P.equals(c2783aI2.P)) {
            Object obj2 = null;
            IBinder iBinder = this.O;
            if (iBinder == null) {
                abstractC5785mH2 = null;
            } else {
                int i = P1.b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                abstractC5785mH2 = queryLocalInterface instanceof InterfaceC8430ws0 ? (InterfaceC8430ws0) queryLocalInterface : new AbstractC5785mH2(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 1);
            }
            IBinder iBinder2 = c2783aI2.O;
            if (iBinder2 != null) {
                int i2 = P1.b;
                IInterface queryLocalInterface2 = iBinder2.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                obj2 = queryLocalInterface2 instanceof InterfaceC8430ws0 ? (InterfaceC8430ws0) queryLocalInterface2 : new AbstractC5785mH2(iBinder2, "com.google.android.gms.common.internal.IAccountAccessor", 1);
            }
            if (AbstractC8312wO2.a(abstractC5785mH2, obj2)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int j = XX2.j(parcel, 20293);
        XX2.l(parcel, 1, 4);
        parcel.writeInt(this.N);
        IBinder iBinder = this.O;
        if (iBinder != null) {
            int j2 = XX2.j(parcel, 2);
            parcel.writeStrongBinder(iBinder);
            XX2.k(parcel, j2);
        }
        XX2.e(parcel, 3, this.P, i);
        XX2.l(parcel, 4, 4);
        parcel.writeInt(this.Q ? 1 : 0);
        XX2.l(parcel, 5, 4);
        parcel.writeInt(this.R ? 1 : 0);
        XX2.k(parcel, j);
    }
}
