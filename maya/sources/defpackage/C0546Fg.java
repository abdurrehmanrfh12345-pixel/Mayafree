package defpackage;

import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Iterator;
import java.util.List;

/* renamed from: Fg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0546Fg extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ InterfaceC7329sT S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0546Fg(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, IW1 iw1, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, C6675pq2 c6675pq2, AS as, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, Context context) {
        super(2);
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
        this.U = iw1;
        this.R = interfaceC1367Nd13;
        this.V = interfaceC1367Nd14;
        this.W = c6675pq2;
        this.S = as;
        this.X = interfaceC1367Nd15;
        this.Y = interfaceC1367Nd16;
        this.Z = interfaceC1367Nd17;
        this.T = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        long j;
        long j2;
        Iterator it;
        Object obj3;
        boolean z;
        C0546Fg c0546Fg = this;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj4 = c0546Fg.W;
        InterfaceC7329sT interfaceC7329sT = c0546Fg.S;
        C9113zb1 c9113zb1 = C9113zb1.b;
        Object obj5 = c0546Fg.Z;
        Object obj6 = c0546Fg.Y;
        Object obj7 = c0546Fg.X;
        Object obj8 = c0546Fg.V;
        Object obj9 = c0546Fg.U;
        switch (c0546Fg.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    C1854Rv0 L = M03.L();
                    if (JZ2.i()) {
                        j = AbstractC2772aG.c();
                    } else {
                        C1589Ph.a.a();
                        j = C1589Ph.c().k;
                    }
                    AbstractC0699Gs0.a(L, (String) obj9, a.e(LZ2.f(d.l(c9113zb1, 34), AbstractC6304oM1.a), false, null, null, new C0442Eg(c0546Fg.T, (String) obj9, (String) obj8, (String) obj4, c0546Fg.P, (InterfaceC0259Cm0) obj6, (AS) interfaceC7329sT, (InterfaceC0543Ff0) obj5, c0546Fg.Q, (Context) obj7, c0546Fg.R, 0), 7), j, to, 0, 0);
                }
                return c0589Fq2;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                    return c0589Fq2;
                }
                String g = p13.g(R.string.settings_voice_images_intro, to2);
                C1589Ph.a.a();
                AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                AbstractC8216w03.a(to2, d.f(c9113zb1, 10));
                to2.b0(986136018);
                InterfaceC1367Nd1 interfaceC1367Nd1 = c0546Fg.P;
                Iterator it2 = ((List) interfaceC1367Nd1.getValue()).iterator();
                int i = 0;
                while (true) {
                    boolean hasNext = it2.hasNext();
                    C0767Hj0 c0767Hj0 = OO.a;
                    IW1 iw1 = (IW1) obj9;
                    InterfaceC1367Nd1 interfaceC1367Nd12 = c0546Fg.Q;
                    Object obj10 = obj5;
                    InterfaceC1367Nd1 interfaceC1367Nd13 = c0546Fg.R;
                    if (!hasNext) {
                        Object obj11 = obj6;
                        int i2 = 0;
                        to2.r(false);
                        if (((Boolean) interfaceC1367Nd13.getValue()).booleanValue()) {
                            to2.b0(506994372);
                            C6689pu0 c6689pu0 = new C6689pu0(i2, interfaceC1367Nd1, interfaceC1367Nd13, iw1);
                            to2.b0(986190391);
                            Object Q = to2.Q();
                            if (Q == c0767Hj0) {
                                Q = new C8750y90(interfaceC1367Nd13, 19);
                                to2.l0(Q);
                            }
                            to2.r(false);
                            AbstractC4590hV2.c(null, c6689pu0, (InterfaceC0439Ef0) Q, to2, 384, 1);
                            to2.r(false);
                        } else {
                            Object h = AbstractC4244g8.h(507186355, 986193867, to2);
                            if (h == c0767Hj0) {
                                h = new C3131bh(interfaceC1367Nd13, interfaceC1367Nd12, 6);
                                to2.l0(h);
                            }
                            to2.r(false);
                            AbstractC6028nG.g((InterfaceC0439Ef0) h, d.d(c9113zb1, 1.0f), false, null, null, null, null, null, null, AbstractC4806iN.a, to2, 805306422, 508);
                            to2.r(false);
                        }
                        float f = 12;
                        AbstractC8216w03.a(to2, d.f(c9113zb1, f));
                        boolean z2 = !((Boolean) ((InterfaceC1367Nd1) obj8).getValue()).booleanValue();
                        InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                        C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                        C1589Ph c1589Ph = C1589Ph.a;
                        c1589Ph.a();
                        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) obj8;
                        AbstractC6028nG.c(new C1585Pg((C6675pq2) obj4, (AS) interfaceC7329sT, interfaceC1367Nd14, (InterfaceC1367Nd1) obj7, (InterfaceC1367Nd1) obj11, (InterfaceC1367Nd1) obj10, this.T, (IW1) obj9), d, z2, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to2, 14), null, null, null, null, AbstractC1416Np2.o(-925076650, to2, new C1689Qg(interfaceC1367Nd14, 10)), to2, 805306416, 488);
                        to2.b0(986258865);
                        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) obj7;
                        if (!AbstractC2396Xa2.p((String) interfaceC1367Nd15.getValue())) {
                            String str = (String) AbstractC4244g8.r(c9113zb1, 8, to2, interfaceC1367Nd15);
                            if (((Boolean) ((InterfaceC1367Nd1) obj11).getValue()).booleanValue()) {
                                c1589Ph.a();
                                j2 = C1589Ph.c().q;
                            } else {
                                c1589Ph.a();
                                j2 = C1589Ph.c().o;
                            }
                            AbstractC2020Tk2.b(str, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                        }
                        to2.r(false);
                        C4109fb c4109fb = (C4109fb) ((InterfaceC1367Nd1) obj10).getValue();
                        if (c4109fb == null) {
                            return c0589Fq2;
                        }
                        AbstractC4088fV2.b(c4109fb, AT0.g(c9113zb1, 8, to2, R.string.settings_voice_images_test_image, to2), LZ2.f(androidx.compose.foundation.layout.a.e(d.d(c9113zb1, 1.0f), 1.0f), AbstractC6304oM1.b(f)), JR.a, to2, 24584, 232);
                        return c0589Fq2;
                    }
                    Object next = it2.next();
                    int i3 = i + 1;
                    if (i < 0) {
                        TK.s();
                        throw null;
                    }
                    C5188ju0 c5188ju0 = (C5188ju0) next;
                    Integer num = (Integer) interfaceC1367Nd12.getValue();
                    if (num != null && num.intValue() == i) {
                        to2.b0(1752990679);
                        C5689lu0 c5689lu0 = new C5689lu0(interfaceC1367Nd1, i, iw1, interfaceC1367Nd12, 0);
                        to2.b0(749294170);
                        Object Q2 = to2.Q();
                        if (Q2 == c0767Hj0) {
                            Q2 = new C8750y90(interfaceC1367Nd12, 18);
                            to2.l0(Q2);
                        }
                        to2.r(false);
                        AbstractC4590hV2.c(c5188ju0, c5689lu0, (InterfaceC0439Ef0) Q2, to2, 384, 0);
                        to2.r(false);
                        obj3 = obj6;
                        it = it2;
                    } else {
                        to2.b0(1753376567);
                        boolean z3 = i > 0;
                        boolean z4 = i < TK.l((List) interfaceC1367Nd1.getValue());
                        it = it2;
                        int i4 = 0;
                        C5939mu0 c5939mu0 = new C5939mu0(i, i4, interfaceC1367Nd1, iw1);
                        C6189nu0 c6189nu0 = new C6189nu0(i, i4, interfaceC1367Nd1, iw1);
                        C6189nu0 c6189nu02 = new C6189nu0(i, 1, interfaceC1367Nd1, iw1);
                        to2.b0(749323116);
                        boolean e = to2.e(i);
                        obj3 = obj6;
                        Object Q3 = to2.Q();
                        if (e || Q3 == c0767Hj0) {
                            z = false;
                            Q3 = new C6439ou0(i, interfaceC1367Nd12, interfaceC1367Nd13, 0);
                            to2.l0(Q3);
                        } else {
                            z = false;
                        }
                        to2.r(z);
                        AbstractC4590hV2.d(c5188ju0, z3, z4, c5939mu0, c6189nu0, c6189nu02, (InterfaceC0439Ef0) Q3, new C7738u60(i, interfaceC1367Nd12, interfaceC1367Nd1, iw1), to2, 0);
                        to2.r(false);
                    }
                    AbstractC8216w03.a(to2, d.f(c9113zb1, 8));
                    c0546Fg = this;
                    i = i3;
                    it2 = it;
                    obj6 = obj3;
                    obj5 = obj10;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0546Fg(String str, Context context, String str2, String str3, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC0259Cm0 interfaceC0259Cm0, AS as, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC1367Nd1 interfaceC1367Nd12, Context context2, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(2);
        this.U = str;
        this.T = context;
        this.V = str2;
        this.W = str3;
        this.P = interfaceC1367Nd1;
        this.Y = interfaceC0259Cm0;
        this.S = as;
        this.Z = interfaceC0543Ff0;
        this.Q = interfaceC1367Nd12;
        this.X = context2;
        this.R = interfaceC1367Nd13;
    }
}
