package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* renamed from: z91, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9001z91 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9001z91(boolean z, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(3);
        this.P = z;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.Q = context;
        this.T = interfaceC1367Nd13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v25, types: [H30] */
    /* JADX WARN: Type inference failed for: r9v26, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.util.List, java.lang.Iterable] */
    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        ?? r9;
        String m;
        C9113zb1 c9113zb1;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
        boolean z = this.P;
        int i = 1;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd12 = this.R;
                    List list = (List) interfaceC1367Nd12.getValue();
                    InterfaceC0216Cb1 interfaceC0216Cb1 = null;
                    InterfaceC1367Nd1 interfaceC1367Nd13 = this.S;
                    if (list != null) {
                        r9 = new ArrayList();
                        for (Object obj4 : list) {
                            if (((Set) interfaceC1367Nd13.getValue()).contains(((C9127zf) obj4).a)) {
                                r9.add(obj4);
                            }
                        }
                    } else {
                        r9 = 0;
                    }
                    if (r9 == 0) {
                        r9 = H30.N;
                    }
                    if (list == null) {
                        to.b0(-1938943724);
                        String g = p13.g(R.string.settings_safety_messages_loading_apps, to);
                        C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                        to.r(false);
                    } else if (r9.isEmpty()) {
                        to.b0(-1938723469);
                        String g2 = p13.g(R.string.settings_safety_messages_none_chosen, to);
                        C6655pl2 I2 = C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f);
                        C1589Ph.a.a();
                        AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
                        to.r(false);
                    } else {
                        to.b0(-1938491930);
                        int i2 = 0;
                        for (Object obj5 : r9) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                ?? r21 = interfaceC0216Cb1;
                                TK.s();
                                throw r21;
                            }
                            C9127zf c9127zf = (C9127zf) obj5;
                            to.b0(1877131372);
                            if (i2 > 0) {
                                AbstractC5106jZ2.g(interfaceC0216Cb1, to, 0);
                            }
                            to.r(false);
                            InterfaceC1367Nd1 interfaceC1367Nd14 = interfaceC1367Nd13;
                            AbstractC5106jZ2.l(c9127zf.b, true, new C5480l4((Object) c9127zf, interfaceC1367Nd13, (Object) this.Q, interfaceC1367Nd12, 20), AbstractC1681Qe.a.contains(c9127zf.a) ? AT0.f(to, 1866767557, R.string.settings_safety_messages_app_messages, to, false) : AT0.f(to, 1866882536, R.string.settings_safety_messages_app_other, to, false), null, false, "", to, 1572912, 48);
                            i2 = i3;
                            interfaceC0216Cb1 = null;
                            interfaceC1367Nd13 = interfaceC1367Nd14;
                        }
                        to.r(false);
                    }
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    String g3 = AT0.g(c9113zb12, X51.c, to, R.string.settings_safety_messages_choose_apps, to);
                    boolean z2 = list != null;
                    InterfaceC0216Cb1 d = d.d(c9113zb12, 1.0f);
                    to.b0(1877159074);
                    Object Q = to.Q();
                    if (Q == OO.a) {
                        Q = new A71(interfaceC1367Nd1, i);
                        to.l0(Q);
                    }
                    to.r(false);
                    OV0.c(g3, (InterfaceC0439Ef0) Q, d, null, z2, 0L, to, 432, 40);
                    if (z) {
                        to.b0(-1937491250);
                        m = p13.h(R.string.settings_safety_messages_never_announced, new Object[]{"3"}, to);
                        to.r(false);
                    } else {
                        m = AT0.m(to, -1937355439, R.string.settings_safety_messages_alerts_off_note, to, false);
                    }
                    String str = m;
                    C6655pl2 I3 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(str, a.q(c9113zb12, 0.0f, X51.b, 0.0f, 0.0f, 13), C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I3, to, 48, 0, 65528);
                }
                return c0589Fq2;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String g4 = p13.g(R.string.settings_safety_screenlock_let_label, to2);
                    String f = z ? AT0.f(to2, 1440713731, R.string.settings_safety_screenlock_let_sub_ready, to2, false) : AT0.f(to2, 1440823812, R.string.settings_safety_screenlock_let_sub_none, to2, false);
                    InterfaceC1367Nd1 interfaceC1367Nd15 = this.R;
                    boolean z3 = ((Boolean) interfaceC1367Nd15.getValue()).booleanValue() && z;
                    Context context = this.Q;
                    AbstractC5106jZ2.l(g4, z3, new C0234Cg(interfaceC1367Nd15, context, z), f, null, false, "screenlock.let", to2, 1572864, 48);
                    to2.b0(-1477527688);
                    InterfaceC1367Nd1 interfaceC1367Nd16 = this.S;
                    boolean booleanValue = ((Boolean) interfaceC1367Nd16.getValue()).booleanValue();
                    EnumC2685Zv enumC2685Zv = EnumC2685Zv.O;
                    C9113zb1 c9113zb13 = C9113zb1.b;
                    if (booleanValue) {
                        float f2 = X51.c;
                        AbstractC8216w03.a(to2, d.f(c9113zb13, f2));
                        String p = C0900Iq1.a.p(context);
                        to2.b0(-1477524712);
                        if (p == null) {
                            p = p13.g(R.string.settings_safety_screenlock_paused_fallback, to2);
                        }
                        to2.r(false);
                        AbstractC5106jZ2.a(p, null, enumC2685Zv, to2, 384, 2);
                        c9113zb1 = c9113zb13;
                        OV0.c(IB0.h(c9113zb13, f2, to2, R.string.settings_safety_screenlock_resume, to2), new C4565hP1(0, interfaceC1367Nd16, interfaceC1367Nd1, context), d.d(c9113zb13, 1.0f), null, false, 0L, to2, 384, 56);
                    } else {
                        c9113zb1 = c9113zb13;
                    }
                    to2.r(false);
                    C3707e c3707e = C3707e.a;
                    if (C3707e.l(context) != EnumC6462p.N) {
                        AbstractC8216w03.a(to2, d.f(c9113zb1, X51.c));
                        AbstractC5106jZ2.a(C3707e.e(context), null, enumC2685Zv, to2, 384, 2);
                    }
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9001z91(boolean z, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(3);
        this.P = z;
        this.Q = context;
        this.R = interfaceC1367Nd1;
        this.S = interfaceC1367Nd12;
        this.T = interfaceC1367Nd13;
    }
}
