package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* renamed from: En2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0473En2 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ InterfaceC1367Nd1 O;
    public final /* synthetic */ C0993Jn2 P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;
    public final /* synthetic */ InterfaceC1367Nd1 W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ InterfaceC1367Nd1 Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ C2663Zp1 c0;
    public final /* synthetic */ C2663Zp1 d0;
    public final /* synthetic */ InterfaceC1367Nd1 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0473En2(InterfaceC1367Nd1 interfaceC1367Nd1, C0993Jn2 c0993Jn2, Context context, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC1367Nd1 interfaceC1367Nd111, InterfaceC1367Nd1 interfaceC1367Nd112, C2663Zp1 c2663Zp1, C2663Zp1 c2663Zp12, InterfaceC1367Nd1 interfaceC1367Nd113) {
        super(3);
        this.O = interfaceC1367Nd1;
        this.P = c0993Jn2;
        this.Q = context;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
        this.V = interfaceC1367Nd16;
        this.W = interfaceC1367Nd17;
        this.X = interfaceC1367Nd18;
        this.Y = interfaceC1367Nd19;
        this.Z = interfaceC1367Nd110;
        this.a0 = interfaceC1367Nd111;
        this.b0 = interfaceC1367Nd112;
        this.c0 = c2663Zp1;
        this.d0 = c2663Zp12;
        this.e0 = interfaceC1367Nd113;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            String g = p13.g(R.string.settings_safety_touchguard_intro, to);
            C6655pl2 I = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            String g2 = AT0.g(C9113zb1.b, 12, to, R.string.settings_safety_touchguard_enable_label, to);
            String g3 = p13.g(R.string.settings_safety_touchguard_enable_sub, to);
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.O;
            AbstractC5106jZ2.l(g2, ((Boolean) interfaceC1367Nd1.getValue()).booleanValue(), new C0369Dn2(this.P, this.Q, this.O, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, 0), g3, null, false, "touch_guard.enable", to, 1572864, 48);
            if (((Boolean) interfaceC1367Nd1.getValue()).booleanValue()) {
                AbstractC5106jZ2.g(null, to, 0);
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
                AbstractC5106jZ2.l(p13.g(((Boolean) interfaceC1367Nd12.getValue()).booleanValue() ? R.string.settings_safety_touchguard_armed_label : R.string.settings_safety_touchguard_arm_label, to), ((Boolean) interfaceC1367Nd12.getValue()).booleanValue(), new C0369Dn2(this.P, this.Q, this.R, this.O, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, 1), p13.h(R.string.settings_safety_touchguard_arm_sub, new Object[]{"12"}, to), null, false, "touch_guard.arm", to, 1572864, 48);
            }
        }
        return C0589Fq2.a;
    }
}
