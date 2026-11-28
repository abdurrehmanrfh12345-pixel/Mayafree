package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: lP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5566lP1 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ float O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5566lP1(float f, InterfaceC1367Nd1 interfaceC1367Nd1, Context context, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15) {
        super(3);
        this.O = f;
        this.P = interfaceC1367Nd1;
        this.Q = context;
        this.R = interfaceC1367Nd12;
        this.S = interfaceC1367Nd13;
        this.T = interfaceC1367Nd14;
        this.U = interfaceC1367Nd15;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            String g = p13.g(R.string.settings_safety_screenlock_read_pos_label, to);
            String g2 = p13.g(R.string.settings_safety_screenlock_read_pos_sub, to);
            InterfaceC1367Nd1 interfaceC1367Nd1 = this.P;
            boolean booleanValue = ((Boolean) interfaceC1367Nd1.getValue()).booleanValue();
            Context context = this.Q;
            AbstractC5106jZ2.l(g, booleanValue, new I3(19, interfaceC1367Nd1, context), g2, null, false, "screenlock.dots", to, 1572864, 48);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = X51.d;
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
            float floatValue = ((Number) interfaceC1367Nd12.getValue()).floatValue();
            InterfaceC1367Nd1 interfaceC1367Nd13 = this.S;
            float k = BU2.k(((Number) interfaceC1367Nd13.getValue()).floatValue(), 0.2f, 1.0f);
            float f2 = this.O;
            float h = BU2.h(k / Math.max(f2, 0.1f), 1.0f) / 2.0f;
            float k2 = BU2.k(floatValue, h, 1.0f - h);
            float f3 = k / 2.0f;
            AbstractC7102rY2.f(new C0692Gq1(0.5f - f3, k2 - h, f3 + 0.5f, k2 + h), f2, d.d(c9113zb1, 1.0f), to, 384);
            AbstractC5106jZ2.b(AT0.g(c9113zb1, f, to, R.string.settings_safety_screenlock_vertical, to), null, to, 0, 2);
            float floatValue2 = ((Number) interfaceC1367Nd12.getValue()).floatValue();
            ZG zg = new ZG(0.25f, 0.9f);
            R02 j = AbstractC7102rY2.j(to);
            to.b0(1848127780);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = new TR0(interfaceC1367Nd12, 20);
                to.l0(Q);
            }
            to.r(false);
            AbstractC3466d12.a(floatValue2, (InterfaceC0543Ff0) Q, null, false, zg, 0, new C5316kP1(this.Q, this.O, this.R, this.S, this.T, 0), j, null, to, 48, 300);
            AbstractC5106jZ2.b(p13.g(R.string.settings_safety_screenlock_size, to), null, to, 0, 2);
            float floatValue3 = ((Number) interfaceC1367Nd13.getValue()).floatValue();
            ZG zg2 = new ZG(0.45f, 0.95f);
            R02 j2 = AbstractC7102rY2.j(to);
            to.b0(1848149285);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = new TR0(interfaceC1367Nd13, 21);
                to.l0(Q2);
            }
            to.r(false);
            AbstractC3466d12.a(floatValue3, (InterfaceC0543Ff0) Q2, null, false, zg2, 0, new C5316kP1(this.Q, this.O, this.R, this.S, this.T, 1), j2, null, to, 48, 300);
            InterfaceC1367Nd1 interfaceC1367Nd14 = this.U;
            AbstractC5106jZ2.b(p13.h(R.string.settings_safety_screenlock_speed, new Object[]{String.valueOf(((Number) interfaceC1367Nd14.getValue()).intValue())}, to), null, to, 0, 2);
            float intValue = ((Number) interfaceC1367Nd14.getValue()).intValue();
            ZG zg3 = new ZG(80.0f, 400.0f);
            R02 j3 = AbstractC7102rY2.j(to);
            to.b0(1848171923);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                Q3 = new TR0(interfaceC1367Nd14, 22);
                to.l0(Q3);
            }
            to.r(false);
            AbstractC3466d12.a(intValue, (InterfaceC0543Ff0) Q3, null, false, zg3, 0, new C4565hP1(1, interfaceC1367Nd14, this.T, context), j3, null, to, 48, 300);
            String g3 = p13.g(R.string.settings_safety_screenlock_speed_note, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(g3, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
        }
        return C0589Fq2.a;
    }
}
