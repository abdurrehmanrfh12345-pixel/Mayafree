package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: yf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8878yf0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ InterfaceC0439Ef0 O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ InterfaceC0543Ff0 Q;
    public final /* synthetic */ J92 R;
    public final /* synthetic */ C0204By1 S;
    public final /* synthetic */ J92 T;
    public final /* synthetic */ J92 U;
    public final /* synthetic */ J92 V;
    public final /* synthetic */ InterfaceC7329sT W;
    public final /* synthetic */ InterfaceC1367Nd1 X;
    public final /* synthetic */ Context Y;
    public final /* synthetic */ InterfaceC1367Nd1 Z;
    public final /* synthetic */ InterfaceC1367Nd1 a0;
    public final /* synthetic */ InterfaceC1367Nd1 b0;
    public final /* synthetic */ InterfaceC1367Nd1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8878yf0(InterfaceC0439Ef0 interfaceC0439Ef0, GU0 gu0, C6585pU0 c6585pU0, InterfaceC1367Nd1 interfaceC1367Nd1, C0204By1 c0204By1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, AS as, InterfaceC1367Nd1 interfaceC1367Nd15, Context context, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19) {
        super(3);
        this.O = interfaceC0439Ef0;
        this.P = gu0;
        this.Q = c6585pU0;
        this.R = interfaceC1367Nd1;
        this.S = c0204By1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
        this.V = interfaceC1367Nd14;
        this.W = as;
        this.X = interfaceC1367Nd15;
        this.Y = context;
        this.Z = interfaceC1367Nd16;
        this.a0 = interfaceC1367Nd17;
        this.b0 = interfaceC1367Nd18;
        this.c0 = interfaceC1367Nd19;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0078, code lost:
    
        if (r5.e(r6) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0364, code lost:
    
        if (r5 != false) goto L61;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.InterfaceC1063Kf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Object obj, Object obj2, Object obj3) {
        J92 j92;
        Object obj4;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC7329sT interfaceC7329sT;
        J92 j922;
        Throwable th;
        TO to;
        String str;
        Object obj5;
        boolean z;
        char c;
        int i = 0;
        TO to2 = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
            to2.V();
        } else {
            AbstractC8082vT2.f(0, to2, this.O, null, p13.g(R.string.toolsui_play_friends_title, to2), p13.g(R.string.toolsui_gz_back, to2));
            C2379Ww1 c2379Ww1 = (C2379Ww1) this.R.getValue();
            C0204By1 c0204By1 = this.S;
            Throwable th2 = null;
            YS2.a(c2379Ww1, new C7878uf0(c0204By1, 0), null, to2, 0);
            C3299cM1 c3299cM1 = (C3299cM1) this.T.getValue();
            J92 j923 = this.U;
            if (c3299cM1 != null && c3299cM1.h == EnumC3550dM1.P) {
                C5756mA1 c5756mA1 = ((C0308Cy1) j923.getValue()).a;
                String str2 = c5756mA1 != null ? c5756mA1.a : null;
                if (str2 == null) {
                    str2 = "";
                }
            }
            c3299cM1 = null;
            to2.b0(677353132);
            if (c3299cM1 == null) {
                j92 = j923;
                obj4 = "";
            } else {
                String str3 = c3299cM1.b;
                j92 = j923;
                obj4 = "";
                C6035nH2.f(str3, p13.h(R.string.toolsui_play_room_open, new Object[]{YS2.f(str3, to2)}, to2), SK.R(c3299cM1.c, " / ", null, null, C5501l90.n0, 30), this.P, null, to2, 0);
            }
            to2.r(false);
            to2.b0(677363933);
            J92 j924 = this.V;
            boolean z2 = !((List) j924.getValue()).isEmpty();
            InterfaceC7329sT interfaceC7329sT2 = this.W;
            InterfaceC1367Nd1 interfaceC1367Nd12 = this.X;
            if (z2) {
                interfaceC1367Nd1 = interfaceC1367Nd12;
                interfaceC7329sT = interfaceC7329sT2;
                j922 = j924;
                C6035nH2.i(p13.g(R.string.toolsui_play_invites, to2), null, null, null, to2, 0, 14);
                for (C0623Fz0 c0623Fz0 : (List) j922.getValue()) {
                    GU0 gu0 = (GU0) this.P;
                    AS as = (AS) interfaceC7329sT;
                    C0204By1 c0204By12 = this.S;
                    InterfaceC1367Nd1 interfaceC1367Nd13 = this.X;
                    AbstractC7574tR2.f(c0623Fz0, new C1461Ob((Object) c0623Fz0, (Object) c0204By12, (AbstractC5016jD0) gu0, (Object) as, interfaceC1367Nd13, 6), new C8378wf0(c0623Fz0, c0204By12, as, interfaceC1367Nd13, 0), new C8378wf0(c0623Fz0, c0204By12, as, interfaceC1367Nd13, 1), new C8628xf0(c0204By12, c0623Fz0, i), gu0, to2, 0);
                    AbstractC7574tR2.e(interfaceC1367Nd1, "inv:" + c0623Fz0.a, to2);
                    th2 = th2;
                }
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd12;
                interfaceC7329sT = interfaceC7329sT2;
                j922 = j924;
            }
            Throwable th3 = th2;
            to2.r(false);
            C6035nH2.i(p13.g(R.string.toolsui_play_me, to2), null, null, null, to2, 0, 14);
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 8;
            float f2 = 1.0f;
            AbstractC8582xT2.d(d.d(c9113zb1, 1.0f), 0.0f, 0L, null, null, AbstractC3385ci.g(f), null, AbstractC1416Np2.o(-100032041, to2, new C8225w3((InterfaceC1367Nd1) j92, this.Y, this.Z, interfaceC1367Nd1, 12)), to2, 12779526, 94);
            AbstractC8582xT2.d(d.d(c9113zb1, 1.0f), 0.0f, 0L, null, null, null, null, AbstractC1416Np2.o(-968215154, to2, new C3726e4(10, this.a0, c0204By1)), to2, 12582918, 126);
            TO to3 = to2;
            C6035nH2.i(p13.g(R.string.toolsui_play_add, to3), null, null, null, to3, 0, 14);
            to3.b0(677489632);
            Object Q = to3.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC6217o03.g(obj4, C7562tO2.d0);
                to3.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) Q;
            to3.r(false);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(f), C7363sb1.Y, to3, 54);
            int i2 = to3.P;
            InterfaceC3431ct1 n = to3.n();
            InterfaceC0216Cb1 h = CP0.h(to3, c9113zb1);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to3.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw th3;
            }
            to3.f0();
            if (to3.O) {
                to3.m(c0995Jo0);
            } else {
                to3.o0();
            }
            YQ2.c(to3, JO.f, b);
            YQ2.c(to3, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to3, i2, c6060nO);
            }
            YQ2.c(to3, JO.d, h);
            String str4 = (String) interfaceC1367Nd14.getValue();
            to3.b0(-1236346185);
            Object Q2 = to3.Q();
            if (Q2 == c0767Hj0) {
                Q2 = new E80(interfaceC1367Nd14, 4);
                to3.l0(Q2);
            }
            InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) Q2;
            to3.r(false);
            String g = p13.g(R.string.toolsui_play_add_hint, to3);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AS as2 = (AS) interfaceC7329sT;
            C0767Hj0 c0767Hj02 = c0767Hj0;
            AbstractC8082vT2.c(str4, interfaceC0543Ff0, g, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), null, 0, new C6879qf0(interfaceC1367Nd14, c0204By1, as2, interfaceC1367Nd1, 0), to3, 48, 48);
            float f3 = 16;
            AbstractC8582xT2.f(p13.g(R.string.toolsui_play_add_button, to3), new C6879qf0(interfaceC1367Nd14, c0204By1, as2, interfaceC1367Nd1, 1), AbstractC2018Tk0.l, d.h(c9113zb1, AbstractC0443Eg0.W0, 0.0f, 2), !AbstractC2396Xa2.p((String) interfaceC1367Nd14.getValue()), false, new C9169zp1(f3, f, f3, f), to3, 1576320, 32);
            to3.r(true);
            C1727Qp1 c1727Qp1 = (C1727Qp1) interfaceC1367Nd1.getValue();
            if (c1727Qp1 != 0 && TX2.b(c1727Qp1.N, "add")) {
                boolean z3 = c1727Qp1.O instanceof C4199fx1;
                th = c1727Qp1;
            }
            th = th3;
            to3.b0(677519859);
            if (th != null) {
                AbstractC8082vT2.d(p13.g(R.string.toolsui_play_add_sent, to3), null, false, to3, 0, 6);
            }
            to3.r(false);
            AbstractC7574tR2.e(interfaceC1367Nd1, "add", to3);
            List list = ((C0308Cy1) j92.getValue()).c;
            ArrayList arrayList = new ArrayList();
            for (Object obj6 : list) {
                if (!((C5879mf0) obj6).c) {
                    arrayList.add(obj6);
                }
            }
            List list2 = ((C0308Cy1) j92.getValue()).c;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj7 : list2) {
                if (((C5879mf0) obj7).c) {
                    arrayList2.add(obj7);
                }
            }
            to3.b0(677529434);
            if ((!arrayList.isEmpty()) || (!arrayList2.isEmpty())) {
                C6035nH2.i(p13.g(R.string.toolsui_play_requests, to3), null, null, null, to3, 0, 14);
                to3.b0(677533610);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    AbstractC8582xT2.d(d.d(c9113zb1, f2), 0.0f, 0L, null, null, AbstractC3385ci.g(f), null, AbstractC1416Np2.o(1767584203, to3, new C8225w3((C5879mf0) it.next(), c0204By1, as2, interfaceC1367Nd1, 10)), to3, 12779526, 94);
                    to3 = to3;
                    arrayList2 = arrayList2;
                    f2 = 1.0f;
                }
                to = to3;
                to.r(false);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    AbstractC8582xT2.d(d.d(c9113zb1, 1.0f), 0.0f, 0L, null, null, null, null, AbstractC1416Np2.o(7056002, to, new I4((C5879mf0) it2.next(), 10)), to, 12582918, 126);
                }
            } else {
                to = to3;
            }
            to.r(false);
            C6035nH2.i(p13.g(R.string.toolsui_play_friends, to), null, null, null, to, 0, 14);
            to.b0(677568592);
            if (((C0308Cy1) j92.getValue()).b.isEmpty()) {
                AbstractC8082vT2.d(p13.g(R.string.toolsui_play_friends_empty, to), null, false, to, 0, 6);
            }
            to.r(false);
            to.b0(677572893);
            for (C4628hf0 c4628hf0 : SK.k0(((C0308Cy1) j92.getValue()).b, AbstractC6467p03.a(C5501l90.l0, C5501l90.m0))) {
                MY my = (MY) ((C0308Cy1) j92.getValue()).e.get(c4628hf0.a);
                int i3 = my != null ? my.c : 0;
                Iterator it3 = ((List) j922.getValue()).iterator();
                while (true) {
                    boolean hasNext = it3.hasNext();
                    str = c4628hf0.a;
                    if (!hasNext) {
                        obj5 = th3;
                        break;
                    }
                    obj5 = it3.next();
                    C0623Fz0 c0623Fz02 = (C0623Fz0) obj5;
                    if (c0623Fz02.c && TX2.b(c0623Fz02.d.a, str) && !c0623Fz02.f.O) {
                        break;
                    }
                }
                C0623Fz0 c0623Fz03 = (C0623Fz0) obj5;
                to.b0(677583185);
                InterfaceC0543Ff0 interfaceC0543Ff02 = this.Q;
                boolean g2 = to.g(interfaceC0543Ff02) | to.g(c4628hf0);
                Object Q3 = to.Q();
                C0767Hj0 c0767Hj03 = c0767Hj02;
                if (g2 || Q3 == c0767Hj03) {
                    Q3 = new B80(3, (C6585pU0) interfaceC0543Ff02, c4628hf0);
                    to.l0(Q3);
                }
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q3;
                to.r(false);
                to.b0(677584624);
                boolean g3 = to.g(c4628hf0);
                Object Q4 = to.Q();
                if (g3 || Q4 == c0767Hj03) {
                    z = false;
                    Q4 = new C7628tf0(c4628hf0, this.b0, 0);
                    to.l0(Q4);
                } else {
                    z = false;
                }
                InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) Q4;
                to.r(z);
                to.b0(677586044);
                boolean g4 = to.g(c4628hf0);
                Object Q5 = to.Q();
                InterfaceC1367Nd1 interfaceC1367Nd15 = this.c0;
                if (g4 || Q5 == c0767Hj03) {
                    Q5 = new C7628tf0(c4628hf0, interfaceC1367Nd15, 1);
                    to.l0(Q5);
                }
                InterfaceC0439Ef0 interfaceC0439Ef03 = (InterfaceC0439Ef0) Q5;
                to.r(false);
                to.b0(677587803);
                boolean g5 = to.g(c4628hf0);
                Object Q6 = to.Q();
                if (g5 || Q6 == c0767Hj03) {
                    c = 2;
                    Q6 = new C7628tf0(c4628hf0, interfaceC1367Nd15, 2);
                    to.l0(Q6);
                } else {
                    c = 2;
                }
                to.r(false);
                AbstractC7574tR2.c(c4628hf0, i3, c0623Fz03, interfaceC0439Ef0, interfaceC0439Ef02, interfaceC0439Ef03, (InterfaceC0439Ef0) Q6, to, 0);
                AbstractC7574tR2.e(interfaceC1367Nd1, "friend:" + str, to);
                c0767Hj02 = c0767Hj03;
            }
            to.r(false);
            if (!((C0308Cy1) j92.getValue()).d.isEmpty()) {
                C6035nH2.i(p13.g(R.string.toolsui_play_blocked, to), null, null, null, to, 0, 14);
                Iterator it4 = ((C0308Cy1) j92.getValue()).d.iterator();
                while (it4.hasNext()) {
                    AbstractC8582xT2.d(d.d(c9113zb1, 1.0f), 0.0f, 0L, null, null, null, null, AbstractC1416Np2.o(-1123513907, to, new C8225w3((C5756mA1) it4.next(), c0204By1, as2, interfaceC1367Nd1, 11)), to, 12582918, 126);
                }
            }
        }
        return C0589Fq2.a;
    }
}
