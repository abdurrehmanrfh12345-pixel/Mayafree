package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public final class Y11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public long R;
    public long S;
    public long T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ MayaForegroundService W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y11(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.W = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((Y11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        Y11 y11 = new Y11(this.W, cs);
        y11.V = obj;
        return y11;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x007a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x006f -> B:6:0x001e). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        long currentTimeMillis;
        long max;
        long j;
        Object k2;
        Object rk1;
        Z71 z71;
        Object H;
        U41 u41;
        String r2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.U;
        int i2 = 2;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.V;
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
            }
            return C0589Fq2.a;
        }
        if (i == 1) {
            interfaceC7329sT = (InterfaceC7329sT) this.V;
            LX2.c(obj);
            currentTimeMillis = System.currentTimeMillis();
            max = Math.max(this.W.M0, this.W.J0);
            j = currentTimeMillis - max;
            MayaForegroundService mayaForegroundService = this.W;
            this.V = interfaceC7329sT;
            this.R = currentTimeMillis;
            this.S = max;
            this.T = j;
            this.U = i2;
            k2 = mayaForegroundService.k2(j, false, this);
            if (k2 == enumC7579tT) {
            }
            long j2 = currentTimeMillis;
            long j3 = max;
            long j4 = j;
            InterfaceC7329sT interfaceC7329sT2 = interfaceC7329sT;
            if (!((Boolean) k2).booleanValue()) {
            }
            return C0589Fq2.a;
        }
        if (i != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j = this.T;
        max = this.S;
        currentTimeMillis = this.R;
        interfaceC7329sT = (InterfaceC7329sT) this.V;
        LX2.c(obj);
        k2 = obj;
        long j22 = currentTimeMillis;
        long j32 = max;
        long j42 = j;
        InterfaceC7329sT interfaceC7329sT22 = interfaceC7329sT;
        if (!((Boolean) k2).booleanValue()) {
            MayaForegroundService mayaForegroundService2 = this.W;
            if (mayaForegroundService2.D0) {
                long j5 = j22 - mayaForegroundService2.T0;
                if (!this.W.U0 && !this.W.f1 && !this.W.t0 && this.W.n3 == null) {
                    try {
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    rk1 = Boolean.valueOf(C3534dI1.X.v(this.W.getApplicationContext()).r().length() > 0);
                    Object obj2 = Boolean.FALSE;
                    if (rk1 instanceof RK1) {
                        rk1 = obj2;
                    }
                    if (!((Boolean) rk1).booleanValue() && !C5222k2.a() && MayaForegroundService.D5.getValue() == EnumC5732m41.P && j42 > 25000 && j5 > 50000) {
                        MayaForegroundService mayaForegroundService3 = this.W;
                        if (j32 != mayaForegroundService3.H0) {
                            mayaForegroundService3.H0 = j32;
                            mayaForegroundService3.G0 = 0;
                            mayaForegroundService3.I0 = false;
                        }
                        int i3 = mayaForegroundService3.G0;
                        if (i3 < 3) {
                            mayaForegroundService3.T0 = j22;
                            MayaForegroundService mayaForegroundService4 = this.W;
                            mayaForegroundService4.G0++;
                            WL0 wl0 = mayaForegroundService4.Z3;
                            String str = null;
                            if ((wl0 == null || !wl0.b) && (z71 = mayaForegroundService4.V0) != null) {
                                List m = z71.m(20);
                                CE1 ce1 = DE1.N;
                                if (m.isEmpty()) {
                                    H = null;
                                } else {
                                    int size = m.size();
                                    ce1.getClass();
                                    H = SK.H(m, DE1.O.f(size));
                                }
                                O71 o71 = (O71) H;
                                if (o71 != null) {
                                    str = o71.b;
                                }
                            }
                            String str2 = "";
                            if (str != null && (r2 = MayaForegroundService.r2("serviceIdleMemory", new C1727Qp1("fact", str))) != null) {
                                str2 = r2;
                            }
                            String r22 = MayaForegroundService.r2("serviceIdleNudge", new C1727Qp1("lang", mayaForegroundService4.q3()), new C1727Qp1("memory", str2));
                            if (r22 != null && (u41 = this.W.O) != null) {
                                U41.V(u41, r22, false, false, 6);
                            }
                        } else if (!mayaForegroundService3.I0) {
                            mayaForegroundService3.I0 = true;
                            File file = W5.a;
                            StringBuilder sb = new StringBuilder("SESSION idle quiet idle_ms=");
                            sb.append(j42);
                            sb.append(" nudges=");
                            sb.append(i3);
                            AbstractC8195vw.y(sb, " - no more check-ins, no sleep");
                        }
                    }
                }
            }
            interfaceC7329sT = interfaceC7329sT22;
            i2 = 2;
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
                this.V = interfaceC7329sT;
                this.U = 1;
                if (AbstractC4040fJ2.d(15000L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                currentTimeMillis = System.currentTimeMillis();
                max = Math.max(this.W.M0, this.W.J0);
                j = currentTimeMillis - max;
                MayaForegroundService mayaForegroundService5 = this.W;
                this.V = interfaceC7329sT;
                this.R = currentTimeMillis;
                this.S = max;
                this.T = j;
                this.U = i2;
                k2 = mayaForegroundService5.k2(j, false, this);
                if (k2 == enumC7579tT) {
                    return enumC7579tT;
                }
                long j222 = currentTimeMillis;
                long j322 = max;
                long j422 = j;
                InterfaceC7329sT interfaceC7329sT222 = interfaceC7329sT;
                if (!((Boolean) k2).booleanValue()) {
                }
            }
        }
        return C0589Fq2.a;
    }
}
