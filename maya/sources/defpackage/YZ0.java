package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.Collections;

/* loaded from: classes.dex */
public final class YZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ C7996v80 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YZ0(MayaForegroundService mayaForegroundService, C7996v80 c7996v80, String str, int i, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
        this.U = c7996v80;
        this.V = str;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((YZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        YZ0 yz0 = new YZ0(this.T, this.U, this.V, this.W, cs);
        yz0.S = obj;
        return yz0;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        InterfaceC7329sT interfaceC7329sT;
        C4341gW0 c4341gW0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            this.S = interfaceC7329sT;
            this.R = 1;
            if (AbstractC4040fJ2.d(1200L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    rk1 = ((V41) obj).h;
                    if (rk1 instanceof RK1) {
                        rk1 = "";
                    }
                    MayaForegroundService mayaForegroundService = this.T;
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    C50 a2 = mayaForegroundService.a2();
                    C8502x92 c8502x92 = Y82.a;
                    W82 d = Y82.d(this.W, (String) rk1);
                    a2.getClass();
                    a2.f(Collections.singletonList(d), 4000L);
                    return c0589Fq2;
                }
                LX2.c(obj);
                c4341gW0 = (C4341gW0) obj;
                File file = W5.a;
                W5.c("HELLO check stage=" + c4341gW0.a);
                if (c4341gW0.a == EnumC1931So1.Q) {
                    this.U.a.edit().putString("hello_day", this.V).apply();
                    if (this.U.a.getBoolean("hello_talk", true)) {
                        MayaForegroundService mayaForegroundService2 = this.T;
                        if (mayaForegroundService2.O == null && !mayaForegroundService2.t0) {
                            MayaForegroundService mayaForegroundService3 = this.T;
                            int i2 = this.W;
                            mayaForegroundService3.K2 = AbstractC1815Rl1.g("[SYSTEM EVENT — Boss ne nahi bheja] Boss ne aaj pehli baar phone unlock kiya aur front camera ne unka chehra pehchana. Unhe naam se pyaar se ", (4 > i2 || i2 >= 12) ? (12 > i2 || i2 >= 17) ? (17 > i2 || i2 >= 21) ? "raat" : "shaam" : "dopahar" : "subah", " ka greeting do — ek-do chhoti line, jaise dost din shuru hone pe bolti hai. Tool mat chalao, sirf bolo, fir sun-ne lago.");
                            MayaForegroundService.g3(this.T, false, false, 3);
                        }
                    }
                    IW1 d2 = IW1.g.d(this.T.getApplicationContext());
                    this.S = null;
                    this.R = 3;
                    obj = AbstractC7070rQ2.i(d2.f, this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    rk1 = ((V41) obj).h;
                    if (rk1 instanceof RK1) {
                    }
                    MayaForegroundService mayaForegroundService4 = this.T;
                    C3160bo0 c3160bo02 = MayaForegroundService.p5;
                    C50 a22 = mayaForegroundService4.a2();
                    C8502x92 c8502x922 = Y82.a;
                    W82 d3 = Y82.d(this.W, (String) rk1);
                    a22.getClass();
                    a22.f(Collections.singletonList(d3), 4000L);
                }
                return c0589Fq2;
            }
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            LX2.c(obj);
        }
        MayaForegroundService mayaForegroundService5 = this.T;
        this.S = interfaceC7329sT;
        this.R = 2;
        C3160bo0 c3160bo03 = MayaForegroundService.p5;
        obj = mayaForegroundService5.A2("Maya · good morning", false, 7000L, this);
        if (obj == enumC7579tT) {
            return enumC7579tT;
        }
        c4341gW0 = (C4341gW0) obj;
        File file2 = W5.a;
        W5.c("HELLO check stage=" + c4341gW0.a);
        if (c4341gW0.a == EnumC1931So1.Q) {
        }
        return c0589Fq2;
    }
}
