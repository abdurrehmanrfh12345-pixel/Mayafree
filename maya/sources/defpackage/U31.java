package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class U31 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ long P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U31(C6986r52 c6986r52, long j, InterfaceC1367Nd1 interfaceC1367Nd1, CM1 cm1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(1);
        this.Q = c6986r52;
        this.P = j;
        this.R = interfaceC1367Nd1;
        this.U = cm1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        C8206vy2 c8206vy2;
        byte[] a;
        switch (this.O) {
            case 0:
                C9024zF0 c9024zF0 = (C9024zF0) obj;
                C9024zF0.o(c9024zF0, null, AbstractC8055vN.a, 3);
                C9024zF0.o(c9024zF0, null, new C5802mM(new S31(this.P, (InterfaceC1367Nd1) this.R, 0), true, -976765217), 3);
                C6986r52 c6986r52 = (C6986r52) this.Q;
                if (c6986r52.isEmpty()) {
                    C9024zF0.o(c9024zF0, null, AbstractC8055vN.c, 3);
                }
                c9024zF0.p(c6986r52.size(), new MR0(1, c6986r52), new MR0(2, c6986r52), new C5802mM(new VH(c6986r52, this.P, (CM1) this.U, c6986r52, (InterfaceC1367Nd1) this.S, (InterfaceC1367Nd1) this.T), true, -632812321));
                C9024zF0.o(c9024zF0, null, AbstractC8055vN.d, 3);
                return C0589Fq2.a;
            default:
                C1371Ne1 c1371Ne1 = (C1371Ne1) obj;
                D72 d72 = B72.a;
                for (C1291Mk1 c1291Mk1 : this.Q) {
                    d72 = c1371Ne1.b(c1291Mk1.a, c1291Mk1.b, new HG0((TG1) this.T, this.P, (TG1) this.U, (C8206vy2) this.R, (InterfaceC0543Ff0) this.S));
                    if (!(d72 instanceof A72) && !(d72 instanceof C8994z72)) {
                    }
                    if ((d72 instanceof C72) && (c8206vy2 = (C8206vy2) this.R) != null) {
                        a = c8206vy2.a();
                        if (!(!(a.length != 0))) {
                            a = null;
                        }
                        if (a != null) {
                            ((InterfaceC0543Ff0) this.S).l(a);
                        }
                    }
                    return d72;
                    break;
                }
                if (d72 instanceof C72) {
                    a = c8206vy2.a();
                    if (!(!(a.length != 0))) {
                    }
                    if (a != null) {
                    }
                }
                return d72;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U31(ArrayList arrayList, C8206vy2 c8206vy2, InterfaceC0543Ff0 interfaceC0543Ff0, TG1 tg1, long j, TG1 tg12) {
        super(1);
        this.Q = arrayList;
        this.R = c8206vy2;
        this.S = interfaceC0543Ff0;
        this.T = tg1;
        this.P = j;
        this.U = tg12;
    }
}
