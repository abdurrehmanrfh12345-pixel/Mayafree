package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.io.File;

/* renamed from: fZ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4102fZ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ A7 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4102fZ0(MayaForegroundService mayaForegroundService, A7 a7, String str, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
        this.S = a7;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4102fZ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4102fZ0(this.R, this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        LX2.c(obj);
        boolean z = this.R.i2;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!z && !this.R.d0) {
            MayaForegroundService mayaForegroundService = this.R;
            if (mayaForegroundService.O != null && mayaForegroundService.V2.length() != 0) {
                if (this.S == A7.R) {
                    File file = W5.a;
                    String p0 = AbstractC1564Pa2.p0(80, this.T);
                    C1543Ov1 c1543Ov1 = C1543Ov1.a;
                    W5.c("AGENTIC stood down why=PLAN detail=" + p0 + " plan=" + C1543Ov1.h().d() + " - to Normal mode");
                    this.R.s1();
                    return c0589Fq2;
                }
                B7 b7 = B7.d;
                long currentTimeMillis = System.currentTimeMillis();
                b7.c = this.S;
                b7.b = currentTimeMillis + b7.a;
                File file2 = W5.a;
                W5.c("AGENTIC stood down why=" + this.S + " detail=" + AbstractC1564Pa2.p0(80, this.T) + " hold_min=15");
                int ordinal = this.S.ordinal();
                if (ordinal == 0) {
                    str = "LLM ki key ya model me dikkat hai — Settings → Voice engine me theek karo";
                } else if (ordinal == 1) {
                    str = "LLM server baar-baar fail ho raha hai";
                } else if (ordinal == 2) {
                    str = "speech-to-text nahi chal raha";
                } else if (ordinal == 3) {
                    str = "awaaz wala server nahi chal raha";
                } else {
                    if (ordinal != 4) {
                        throw new RuntimeException();
                    }
                    str = "Agentic plan ne mana kar diya";
                }
                this.R.F2(new QC(AbstractC1815Rl1.g("[info] Advanced Agentic Mode abhi ruk gaya (", str, "). 15 minute normal mode chalega, phir ye dobara try hoga."), true, false));
                this.R.s1();
            }
        }
        return c0589Fq2;
    }
}
