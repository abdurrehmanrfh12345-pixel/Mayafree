package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.Set;

/* loaded from: classes.dex */
public final class Z11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public boolean R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;
    public final /* synthetic */ C7131rg V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z11(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        C7131rg c7131rg = C7131rg.a;
        this.U = mayaForegroundService;
        this.V = c7131rg;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((Z11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        Z11 z11 = new Z11(this.U, cs);
        z11.T = obj;
        return z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0037  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0043 -> B:12:0x0046). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        boolean Z;
        InterfaceC7329sT interfaceC7329sT;
        Object rk1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) this.T;
            Z = MayaForegroundService.Z(this.U);
            interfaceC7329sT = interfaceC7329sT2;
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
            }
            return C0589Fq2.a;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            return C0589Fq2.a;
        }
        Z = this.R;
        interfaceC7329sT = (InterfaceC7329sT) this.T;
        LX2.c(obj);
        MayaForegroundService mayaForegroundService = this.U;
        U41 u41 = mayaForegroundService.O;
        if (u41 != null && !mayaForegroundService.d0) {
            boolean Z2 = MayaForegroundService.Z(this.U);
            Set set = ZL0.a;
            try {
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            this.V.getClass();
            rk1 = Boolean.valueOf(C7131rg.b.c());
            Object obj2 = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj2;
            }
            boolean booleanValue = ((Boolean) rk1).booleanValue();
            TL0 tl0 = TL0.a;
            boolean z = TL0.c;
            if (booleanValue || !Z || Z2 || !z) {
                Z = Z2;
                if (AbstractC5815mP0.d(interfaceC7329sT)) {
                    this.T = interfaceC7329sT;
                    this.R = Z;
                    this.S = 1;
                    if (AbstractC4040fJ2.d(2000L, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    MayaForegroundService mayaForegroundService2 = this.U;
                    U41 u412 = mayaForegroundService2.O;
                    if (u412 != null) {
                        boolean Z22 = MayaForegroundService.Z(this.U);
                        Set set2 = ZL0.a;
                        this.V.getClass();
                        rk1 = Boolean.valueOf(C7131rg.b.c());
                        Object obj22 = Boolean.FALSE;
                        if (rk1 instanceof RK1) {
                        }
                        boolean booleanValue2 = ((Boolean) rk1).booleanValue();
                        TL0 tl02 = TL0.a;
                        boolean z2 = TL0.c;
                        if (booleanValue2) {
                        }
                        Z = Z22;
                        if (AbstractC5815mP0.d(interfaceC7329sT)) {
                        }
                    }
                }
            } else {
                MayaForegroundService mayaForegroundService3 = this.U;
                this.T = null;
                this.S = 2;
                if (MayaForegroundService.s(this, u412, mayaForegroundService3) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
        }
        return C0589Fq2.a;
    }
}
