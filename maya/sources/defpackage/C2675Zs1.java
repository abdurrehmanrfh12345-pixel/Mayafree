package defpackage;

import android.content.Context;
import java.util.concurrent.CancellationException;

/* renamed from: Zs1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2675Zs1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ int T;
    public final /* synthetic */ C2663Zp1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2675Zs1(Context context, int i, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = i;
        this.U = c2663Zp1;
        this.V = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2675Zs1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2675Zs1(this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        AbstractC2632Zh2 c2528Yh2;
        C2216Vh2 c2216Vh2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C2112Uh2 c2112Uh2 = C2112Uh2.a;
                Context context = this.S;
                this.R = 1;
                obj = c2112Uh2.c(context, this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            c2528Yh2 = (AbstractC2632Zh2) obj;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            String message = e2.getMessage();
            if (message == null) {
                message = "";
            }
            c2528Yh2 = new C2528Yh2(message);
        }
        C2663Zp1 c2663Zp1 = this.U;
        if (c2663Zp1.h() == this.T) {
            if (c2528Yh2.equals(C2424Xh2.g)) {
                c2216Vh2 = new C2216Vh2("Working: Termux took a command from Maya and answered.", 7, "Test again");
            } else if (c2528Yh2.equals(C2424Xh2.b)) {
                c2216Vh2 = new C2216Vh2("Termux is installed and allowed, but it is still set to refuse other apps. That is switched on once, inside Termux, and no app can do it for you. Tap the button: the line is copied and Termux opens. Press and hold on its screen, tap Paste, then Enter. Then come back and tap Test.", 8, "Copy line, open Termux");
            } else if (c2528Yh2.equals(C2424Xh2.f)) {
                c2216Vh2 = new C2216Vh2("Termux is installed and allowed, but it is not running and Android would not let Maya start it. Open Termux once and leave it in the background, then tap Test. If this keeps happening, set Termux's battery use to Unrestricted.", 9, "Open Termux");
            } else if (c2528Yh2.equals(C2424Xh2.c)) {
                c2216Vh2 = new C2216Vh2("Termux took the command and did not answer in time. Open Termux once so it can finish setting itself up, then tap Test.", 9, "Open Termux");
            } else if (c2528Yh2.equals(C2424Xh2.d)) {
                c2216Vh2 = UG.p(C3138bi2.d);
            } else if (c2528Yh2.equals(C2424Xh2.e)) {
                c2216Vh2 = UG.p(C3138bi2.f);
            } else {
                if (!(c2528Yh2 instanceof C2528Yh2)) {
                    throw new RuntimeException();
                }
                String str = ((C2528Yh2) c2528Yh2).b;
                c2216Vh2 = new C2216Vh2(AbstractC1815Rl1.g("Termux did not run the test command", AbstractC2396Xa2.p(str) ? "." : ": ".concat(AbstractC1564Pa2.p0(160, AbstractC1564Pa2.s0(str).toString())), " Open Termux and look, then tap Test."), 9, "Open Termux");
            }
            this.V.setValue(c2216Vh2);
            c2663Zp1.i(0);
        }
        return C0589Fq2.a;
    }
}
