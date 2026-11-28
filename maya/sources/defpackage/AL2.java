package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.internal.a;

/* loaded from: classes.dex */
public final class AL2 extends AbstractBinderC6785qH2 {
    public a b;
    public final int c;

    public AL2(a aVar, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 1);
        this.b = aVar;
        this.c = i;
    }

    @Override // defpackage.AbstractBinderC6785qH2
    public final boolean g(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int readInt = parcel.readInt();
            IBinder readStrongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) BK2.a(parcel, Bundle.CREATOR);
            BK2.b(parcel);
            AbstractC8082vT2.l(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            a aVar = this.b;
            aVar.getClass();
            C5809mN2 c5809mN2 = new C5809mN2(aVar, readInt, readStrongBinder, bundle);
            AJ2 aj2 = aVar.e;
            aj2.sendMessage(aj2.obtainMessage(1, this.c, -1, c5809mN2));
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            BK2.b(parcel);
            new Exception();
        } else {
            if (i != 3) {
                return false;
            }
            int readInt2 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            C6583pT2 c6583pT2 = (C6583pT2) BK2.a(parcel, C6583pT2.CREATOR);
            BK2.b(parcel);
            a aVar2 = this.b;
            AbstractC8082vT2.l(aVar2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            AbstractC8082vT2.k(c6583pT2);
            aVar2.u = c6583pT2;
            if (aVar2 instanceof C3034bI2) {
                BP bp = c6583pT2.Q;
                C4804iM1 y = C4804iM1.y();
                C5053jM1 c5053jM1 = bp == null ? null : bp.N;
                synchronized (y) {
                    if (c5053jM1 == null) {
                        c5053jM1 = C4804iM1.Q;
                    } else {
                        C5053jM1 c5053jM12 = (C5053jM1) y.O;
                        if (c5053jM12 != null) {
                            if (c5053jM12.N < c5053jM1.N) {
                            }
                        }
                    }
                    y.O = c5053jM1;
                }
            }
            Bundle bundle2 = c6583pT2.N;
            AbstractC8082vT2.l(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            a aVar3 = this.b;
            aVar3.getClass();
            C5809mN2 c5809mN22 = new C5809mN2(aVar3, readInt2, readStrongBinder2, bundle2);
            AJ2 aj22 = aVar3.e;
            aj22.sendMessage(aj22.obtainMessage(1, this.c, -1, c5809mN22));
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
