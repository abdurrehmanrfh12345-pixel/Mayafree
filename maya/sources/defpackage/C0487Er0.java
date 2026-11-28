package defpackage;

import android.content.Context;

/* renamed from: Er0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0487Er0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Context P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0487Er0(int i, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(2);
        this.O = i;
        this.P = context;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    RX2.c(new C3417cq(5, this.Q, this.P), null, false, null, null, null, null, null, null, AbstractC4555hN.a, to, 805306368, 510);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    RX2.c(new C3417cq(6, this.Q, this.P), null, false, null, null, null, null, null, null, AbstractC4555hN.b, to2, 805306368, 510);
                }
                return C0589Fq2.a;
        }
    }
}
