package defpackage;

import com.getmaya.android.R;

/* renamed from: kO0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5311kO0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ String P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC7329sT R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5311kO0(boolean z, String str, boolean z2, AS as, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(3);
        this.O = z;
        this.P = str;
        this.Q = z2;
        this.R = as;
        this.S = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC9053zM1 interfaceC9053zM1 = (InterfaceC9053zM1) obj;
        TO to = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 14) == 0) {
            intValue |= to.g(interfaceC9053zM1) ? 4 : 2;
        }
        if ((intValue & 91) == 18 && to.F()) {
            to.V();
        } else {
            C1854Rv0 g0 = M03.g0();
            String g = p13.g(R.string.toolsui_ludo_roll, to);
            AS as = (AS) this.R;
            int i = intValue & 14;
            int i2 = i | 196608;
            AbstractC5833mT2.b(interfaceC9053zM1, g0, g, new EA(as, 11), this.O, AbstractC2018Tk0.u, to, i2, 0);
            AbstractC5833mT2.b(interfaceC9053zM1, AbstractC9086zU2.e(), p13.h(R.string.toolsui_ludo_maya_move, new Object[]{this.P}, to), new EA(as, 12), this.Q, AbstractC2018Tk0.v, to, i2, 0);
            C1854Rv0 y = M03.y();
            String g2 = p13.g(R.string.toolsui_ludo_quit, to);
            to.b0(2017083429);
            Object Q = to.Q();
            if (Q == OO.a) {
                Q = new ON0(this.S, 4);
                to.l0(Q);
            }
            to.r(false);
            AbstractC5833mT2.b(interfaceC9053zM1, y, g2, (InterfaceC0439Ef0) Q, false, AbstractC2018Tk0.w, to, i | 199680, 8);
        }
        return C0589Fq2.a;
    }
}
