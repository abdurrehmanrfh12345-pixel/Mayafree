package defpackage;

import com.getmaya.android.R;

/* renamed from: q3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6726q3 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6726q3(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(2);
        this.O = i;
        this.P = interfaceC0439Ef0;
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
                    RX2.c(this.P, null, ((Boolean) this.Q.getValue()).booleanValue(), null, null, null, null, null, null, AbstractC6552pM.o, to, 805306368, 506);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    String g = p13.g(R.string.settings_safety_flset_what_face, to2);
                    String g2 = p13.g(R.string.settings_safety_flset_confirm_heading, to2);
                    to2.b0(801977798);
                    InterfaceC0439Ef0 interfaceC0439Ef0 = this.P;
                    boolean g3 = to2.g(interfaceC0439Ef0);
                    Object Q = to2.Q();
                    Object obj3 = OO.a;
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                    if (g3 || Q == obj3) {
                        Q = new C3985f6(interfaceC0439Ef0, interfaceC1367Nd1, 4);
                        to2.l0(Q);
                    }
                    InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) Q;
                    Object k = AbstractC2628Zg2.k(801979646, to2, false);
                    if (k == obj3) {
                        k = new XH(interfaceC1367Nd1, 23);
                        to2.l0(k);
                    }
                    to2.r(false);
                    AbstractC6996r80.a(g, "settings", interfaceC0439Ef02, (InterfaceC0439Ef0) k, null, g2, null, null, to2, 3120, 208);
                }
                return C0589Fq2.a;
        }
    }
}
