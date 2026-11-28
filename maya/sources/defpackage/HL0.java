package defpackage;

import android.location.LocationManager;
import android.os.Looper;

/* loaded from: classes.dex */
public final class HL0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ LocationManager T;
    public final /* synthetic */ String U;
    public final /* synthetic */ LL0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HL0(LocationManager locationManager, String str, LL0 ll0, CS cs) {
        super(2, cs);
        this.T = locationManager;
        this.U = str;
        this.V = ll0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((HL0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        HL0 hl0 = new HL0(this.T, this.U, this.V, cs);
        hl0.S = obj;
        return hl0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            this.S = interfaceC7329sT;
            LocationManager locationManager = this.T;
            String str = this.U;
            LL0 ll0 = this.V;
            this.R = 1;
            C1865Ry c1865Ry = new C1865Ry(1, UX2.b(this));
            c1865Ry.w();
            GL0 gl0 = new GL0(ll0, c1865Ry, locationManager);
            locationManager.requestLocationUpdates(str, 0L, 0.0f, gl0, Looper.getMainLooper());
            c1865Ry.y(new C80(interfaceC7329sT, locationManager, gl0));
            obj = c1865Ry.u();
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
