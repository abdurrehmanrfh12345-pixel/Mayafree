package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class N11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public long R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ MayaForegroundService U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N11(CS cs, MayaForegroundService mayaForegroundService, String str) {
        super(2, cs);
        this.U = mayaForegroundService;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((N11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        N11 n11 = new N11(cs, this.U, this.V);
        n11.T = obj;
        return n11;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003c -> B:5:0x003f). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        long j;
        InterfaceC7329sT interfaceC7329sT;
        U41 u41;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) this.T;
            j = AbstractC0389Ds2.a.get();
            interfaceC7329sT = interfaceC7329sT2;
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.T;
            LX2.c(obj);
            if (!this.U.d0 && !this.U.U0 && !this.U.t0 && MayaForegroundService.D5.getValue() == EnumC5732m41.P && AbstractC0389Ds2.a(j)) {
                j = AbstractC0389Ds2.a.get();
                u41 = this.U.O;
                if (u41 != null) {
                    u41.W(this.V);
                }
            }
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
                this.T = interfaceC7329sT;
                this.R = j;
                this.S = 1;
                if (AbstractC4040fJ2.d(90000L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                if (!this.U.d0) {
                    j = AbstractC0389Ds2.a.get();
                    u41 = this.U.O;
                    if (u41 != null) {
                    }
                }
                if (AbstractC5815mP0.d(interfaceC7329sT)) {
                    return C0589Fq2.a;
                }
            }
        }
    }
}
