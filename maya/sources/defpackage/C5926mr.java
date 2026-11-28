package defpackage;

import android.content.Context;
import android.graphics.Path;
import com.getmaya.android.R;
import com.getmaya.android.ui.facelock.WatchmanActivity;
import java.io.File;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* renamed from: mr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5926mr extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5926mr(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        super(1);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
        this.S = obj4;
        this.T = obj5;
        this.U = obj6;
    }

    /* JADX WARN: Type inference failed for: r3v25, types: [java.lang.Object, UG1] */
    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        Path path;
        int i = 3;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj2 = this.U;
        Object obj3 = this.T;
        Object obj4 = this.Q;
        Object obj5 = this.P;
        Object obj6 = this.S;
        Object obj7 = this.R;
        switch (this.O) {
            case 0:
                int i2 = 0;
                AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
                AbstractC8693xv1[] abstractC8693xv1Arr = (AbstractC8693xv1[]) obj5;
                int length = abstractC8693xv1Arr.length;
                int i3 = 0;
                while (i3 < length) {
                    AbstractC5426kr.b(abstractC8443wv1, abstractC8693xv1Arr[i3], (F61) ((List) obj4).get(i2), ((K61) obj7).getLayoutDirection(), ((SG1) obj6).N, ((SG1) obj3).N, ((C6176nr) obj2).a);
                    i3++;
                    i2++;
                }
                return c0589Fq2;
            case 1:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                float floor = (float) Math.floor(interfaceC2712a10.B(AbstractC4013fD.c));
                long j = ((ZK) ((J92) obj5).getValue()).a;
                long j2 = ((ZK) ((J92) obj4).getValue()).a;
                float B = interfaceC2712a10.B(AbstractC4013fD.d);
                float f = floor / 2.0f;
                C2500Ya2 c2500Ya2 = new C2500Ya2(floor, 0.0f, 0, 0, null, 30);
                float d = C5716m02.d(interfaceC2712a10.d());
                boolean c = ZK.c(j, j2);
                C1770Ra0 c1770Ra0 = C1770Ra0.a;
                if (c) {
                    InterfaceC2712a10.a0(interfaceC2712a10, j, 0L, KZ2.a(d, d), AbstractC7583tU.a(B, B), c1770Ra0, 226);
                } else {
                    long a = HO2.a(floor, floor);
                    float f2 = d - (2 * floor);
                    long a2 = KZ2.a(f2, f2);
                    float max = Math.max(0.0f, B - floor);
                    InterfaceC2712a10.a0(interfaceC2712a10, j, a, a2, AbstractC7583tU.a(max, max), c1770Ra0, 224);
                    float f3 = d - floor;
                    float f4 = B - f;
                    InterfaceC2712a10.a0(interfaceC2712a10, j2, HO2.a(f, f), KZ2.a(f3, f3), AbstractC7583tU.a(f4, f4), c2500Ya2, 224);
                }
                long j3 = ((ZK) ((J92) obj7).getValue()).a;
                float floatValue = ((Number) ((J92) obj6).getValue()).floatValue();
                float floatValue2 = ((Number) ((J92) obj3).getValue()).floatValue();
                C2500Ya2 c2500Ya22 = new C2500Ya2(floor, 0.0f, 2, 0, null, 26);
                float d2 = C5716m02.d(interfaceC2712a10.d());
                float k = G03.k(0.4f, 0.5f, floatValue2);
                float k2 = G03.k(0.7f, 0.5f, floatValue2);
                float k3 = G03.k(0.5f, 0.5f, floatValue2);
                float k4 = G03.k(0.3f, 0.5f, floatValue2);
                C3011bD c3011bD = (C3011bD) obj2;
                ((C0526Fb) c3011bD.a).k();
                InterfaceC5424kq1 interfaceC5424kq1 = c3011bD.a;
                C0526Fb c0526Fb = (C0526Fb) interfaceC5424kq1;
                c0526Fb.i(0.2f * d2, k3 * d2);
                c0526Fb.h(k * d2, k2 * d2);
                c0526Fb.h(0.8f * d2, d2 * k4);
                C0734Hb c0734Hb = c3011bD.b;
                if (interfaceC5424kq1 != null) {
                    c0734Hb.getClass();
                    if (!(interfaceC5424kq1 instanceof C0526Fb)) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    path = ((C0526Fb) interfaceC5424kq1).a;
                } else {
                    path = null;
                }
                c0734Hb.a.setPath(path, false);
                InterfaceC5424kq1 interfaceC5424kq12 = c3011bD.c;
                ((C0526Fb) interfaceC5424kq12).k();
                c0734Hb.a(0.0f, c0734Hb.a.getLength() * floatValue, interfaceC5424kq12);
                InterfaceC2712a10.O(interfaceC2712a10, c3011bD.c, j3, c2500Ya22, 52);
                return c0589Fq2;
            case 2:
                ((InterfaceC1367Nd1) obj4).setValue(null);
                C1851Ru1 c1851Ru1 = (C1851Ru1) SK.M((List) obj);
                if (c1851Ru1 != null) {
                    InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) obj5;
                    KX2.d(interfaceC7329sT, null, 0, new C8500x90((C8610xa2) obj7, c1851Ru1, (AS) interfaceC7329sT, (C6986r52) obj6, (Context) obj3, (InterfaceC1367Nd1) obj2, null), 3);
                }
                return c0589Fq2;
            case 3:
                C6332oT1 c6332oT1 = (C6332oT1) obj;
                D4 d4 = new D4((InterfaceC0439Ef0) obj3, 9);
                WA0[] wa0Arr = AbstractC9081zT1.a;
                c6332oT1.f(AbstractC6082nT1.t, new I0((String) obj4, d4));
                IY1 iy1 = (IY1) obj5;
                JY1 jy1 = (JY1) ((C3419cq1) iy1.c.g).getValue();
                JY1 jy12 = JY1.P;
                InterfaceC7329sT interfaceC7329sT2 = (InterfaceC7329sT) obj2;
                if (jy1 == jy12) {
                    c6332oT1.f(AbstractC6082nT1.r, new I0((String) obj7, new GR0(iy1, (AS) interfaceC7329sT2, iy1, 8)));
                } else if (iy1.c.f().a.containsKey(jy12)) {
                    c6332oT1.f(AbstractC6082nT1.s, new I0((String) obj6, new C5982n41(i, iy1, (AS) interfaceC7329sT2)));
                }
                return c0589Fq2;
            case 4:
                char charValue = ((Character) obj).charValue();
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj5;
                interfaceC1367Nd1.setValue(null);
                InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj7;
                if (AbstractC3940ev1.c((InterfaceC1367Nd1) obj4)) {
                    InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) obj6;
                    if (((String) interfaceC1367Nd13.getValue()).length() < ((String) interfaceC1367Nd12.getValue()).length()) {
                        interfaceC1367Nd13.setValue(((String) interfaceC1367Nd13.getValue()) + charValue);
                    }
                    if (((String) interfaceC1367Nd13.getValue()).length() == ((String) interfaceC1367Nd12.getValue()).length()) {
                        AbstractC3940ev1.i((InterfaceC0959Jf0) obj3, interfaceC1367Nd13, interfaceC1367Nd12, interfaceC1367Nd1, (InterfaceC1367Nd1) obj2);
                    }
                } else if (((String) interfaceC1367Nd12.getValue()).length() < 6) {
                    interfaceC1367Nd12.setValue(((String) interfaceC1367Nd12.getValue()) + charValue);
                }
                return c0589Fq2;
            case 5:
                HS2.g((InterfaceC7329sT) obj5, (InterfaceC1367Nd1) obj4, (C0204By1) obj7, (String) obj6, (InterfaceC1367Nd1) obj3, (InterfaceC1367Nd1) obj2, (String) obj, false);
                return c0589Fq2;
            case 6:
                EnumC5112jb0 enumC5112jb0 = (EnumC5112jb0) obj;
                if (enumC5112jb0 == EnumC5112jb0.N) {
                    TU2.e((InterfaceC7329sT) obj4, (InterfaceC1367Nd1) obj7, (InterfaceC1367Nd1) obj6, (Context) obj3, (InterfaceC1367Nd1) obj2, "finger");
                } else if (enumC5112jb0 != EnumC5112jb0.O) {
                    ((InterfaceC1367Nd1) obj6).setValue(AbstractC8320wQ2.h((Context) obj5, R.string.settings_safety_applock_finger_unavailable, new Object[0]));
                }
                return c0589Fq2;
            case 7:
                AU1 au1 = (AU1) obj;
                BU0 bu0 = (BU0) ((InterfaceC0543Ff0) obj4);
                AS as = (AS) ((InterfaceC7329sT) obj7);
                String str = (String) ((InterfaceC1367Nd1) obj6).getValue();
                if (!AbstractC2396Xa2.p(str)) {
                    KX2.d(as, null, 0, new YW1((Context) obj3, str, (InterfaceC1367Nd1) obj2, null), 3);
                }
                I62 i62 = (I62) obj5;
                if (i62 != null) {
                    ((BW) i62).a();
                }
                bu0.l(au1);
                return c0589Fq2;
            default:
                final C9099zY c9099zY = (C9099zY) obj;
                final ?? obj8 = new Object();
                final ZB1 e = new C1322Ms0(2).e();
                C1322Ms0 c1322Ms0 = new C1322Ms0(0);
                c1322Ms0.f();
                c1322Ms0.g();
                final C1634Ps0 c2 = c1322Ms0.c();
                Context context = (Context) obj5;
                final RunnableC3508dC b = EC1.b(context);
                final ExecutorService executorService = (ExecutorService) obj7;
                final String str2 = (String) obj6;
                final C6264oC1 c6264oC1 = (C6264oC1) obj4;
                final InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) obj3;
                final WatchmanActivity watchmanActivity = (WatchmanActivity) obj2;
                b.a(new Runnable(c9099zY, b, obj8, e, c6264oC1, c2, executorService, str2, interfaceC9036zI0, watchmanActivity) { // from class: wA2
                    public final /* synthetic */ InterfaceFutureC8790yJ0 N;
                    public final /* synthetic */ UG1 O;
                    public final /* synthetic */ ZB1 P;
                    public final /* synthetic */ C6264oC1 Q;
                    public final /* synthetic */ C1634Ps0 R;
                    public final /* synthetic */ ExecutorService S;
                    public final /* synthetic */ String T;
                    public final /* synthetic */ InterfaceC9036zI0 U;
                    public final /* synthetic */ WatchmanActivity V;

                    {
                        this.N = b;
                        this.O = obj8;
                        this.P = e;
                        this.Q = c6264oC1;
                        this.R = c2;
                        this.S = executorService;
                        this.T = str2;
                        this.U = interfaceC9036zI0;
                        this.V = watchmanActivity;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Object rk1;
                        Object value;
                        InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = this.N;
                        UG1 ug1 = this.O;
                        ZB1 zb1 = this.P;
                        C6264oC1 c6264oC12 = this.Q;
                        C1634Ps0 c1634Ps0 = this.R;
                        ExecutorService executorService2 = this.S;
                        String str3 = this.T;
                        InterfaceC9036zI0 interfaceC9036zI02 = this.U;
                        WatchmanActivity watchmanActivity2 = this.V;
                        try {
                            EC1 ec1 = (EC1) interfaceFutureC8790yJ0.get();
                            ug1.N = ec1;
                            zb1.E(c6264oC12.getSurfaceProvider());
                            c1634Ps0.F(executorService2, new C0922Iw(10, watchmanActivity2, str3));
                            C6204ny c6204ny = str3.equals("front") ? C6204ny.b : C6204ny.c;
                            ec1.d(zb1, c1634Ps0);
                            rk1 = ec1.a(interfaceC9036zI02, c6204ny, zb1, c1634Ps0);
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        Throwable a3 = SK1.a(rk1);
                        if (a3 != null) {
                            M92 m92 = watchmanActivity2.h0;
                            do {
                                value = m92.getValue();
                            } while (!m92.h(value, C8006vA2.a((C8006vA2) value, 0, 0, null, 0, Integer.valueOf(R.string.settings_safety_watchman_camera_busy), 15)));
                            File file = W5.a;
                            W5.c("WATCHMAN bind failed ".concat(a3.getClass().getSimpleName()));
                        }
                    }
                }, RQ2.c(context));
                return new C2031Tn1(c2, c9099zY, (ExecutorService) obj7, obj8, e);
        }
    }
}
