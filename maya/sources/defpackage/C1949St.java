package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: St, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1949St extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1949St(long j, Object obj, InterfaceC0751Hf0 interfaceC0751Hf0, int i) {
        super(2);
        this.O = i;
        this.P = j;
        this.Q = obj;
        this.R = interfaceC0751Hf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
                    to.V();
                } else {
                    ZT2.b(this.P, ((C4172fq2) to.l(AbstractC4423gq2.a)).m, AbstractC1416Np2.o(1327513942, to, new K8(6, (InterfaceC8669xp1) this.Q, (InterfaceC1063Kf0) this.R)), to, 384);
                }
                return C0589Fq2.a;
            case 1:
                EnumC7166ro2 enumC7166ro2 = (EnumC7166ro2) obj;
                ((Boolean) obj2).getClass();
                if (enumC7166ro2 == EnumC7166ro2.Q) {
                    ((InterfaceC3694dw2) this.Q).n(0, System.currentTimeMillis() - this.P, "agentic: no transcriber reachable", true);
                } else {
                    WW0 ww0 = ((U41) this.R).c;
                    A7 a7 = A7.P;
                    String name = enumC7166ro2.name();
                    MayaForegroundService mayaForegroundService = ww0.a;
                    KX2.d(mayaForegroundService.N, null, 0, new C4102fZ0(mayaForegroundService, a7, name, null), 3);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC5401kk2.b(this.P, (C6655pl2) this.Q, (InterfaceC0959Jf0) this.R, to2, 0);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1949St(C8731y41 c8731y41, long j, U41 u41) {
        super(2);
        this.O = 1;
        this.Q = c8731y41;
        this.P = j;
        this.R = u41;
    }
}
