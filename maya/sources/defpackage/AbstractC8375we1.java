package defpackage;

import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: we1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8375we1 {
    public static final DateTimeFormatter a = DateTimeFormatter.ofPattern("d MMM, h:mm a", Locale.ENGLISH);

    public static final void a(int i, TO to) {
        InterfaceC1367Nd1 interfaceC1367Nd1;
        HashSet hashSet;
        to.d0(2077346990);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context applicationContext = ((Context) to.l(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            to.b0(1755974954);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q == c0767Hj0) {
                Q = AbstractC6217o03.g(null, c7562tO2);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q;
            Object k = AbstractC2628Zg2.k(1755977385, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(1755979698, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC5717m03.i(0);
                to.l0(k2);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) k2;
            Object k3 = AbstractC2628Zg2.k(1755981318, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
            to.r(false);
            AbstractC6793qJ2.e(to, new C5376ke1(null, interfaceC1367Nd12, interfaceC1367Nd13, applicationContext), Integer.valueOf(c2663Zp1.h()));
            C2933au0 c2933au0 = (C2933au0) interfaceC1367Nd12.getValue();
            AbstractC1019Ju0 abstractC1019Ju0 = (AbstractC1019Ju0) interfaceC1367Nd13.getValue();
            to.b0(1755999794);
            boolean g = to.g(c2933au0) | to.g(abstractC1019Ju0);
            Object Q2 = to.Q();
            if (g || Q2 == c0767Hj0) {
                C2933au0 c2933au02 = (C2933au0) interfaceC1367Nd12.getValue();
                if (c2933au02 != null) {
                    ConcurrentHashMap.KeySetView keySetView = AbstractC3184bu0.a;
                    AbstractC1019Ju0 abstractC1019Ju02 = (AbstractC1019Ju0) interfaceC1367Nd13.getValue();
                    C0499Eu0 c0499Eu0 = abstractC1019Ju02 instanceof C0499Eu0 ? (C0499Eu0) abstractC1019Ju02 : null;
                    List list = c0499Eu0 != null ? c0499Eu0.a : null;
                    long currentTimeMillis = System.currentTimeMillis();
                    ArrayList arrayList = new ArrayList();
                    List<C2678Zt0> list2 = c2933au02.a;
                    for (Object obj : list2) {
                        InterfaceC1367Nd1 interfaceC1367Nd15 = interfaceC1367Nd13;
                        if (((C2678Zt0) obj).i > currentTimeMillis) {
                            arrayList.add(obj);
                        }
                        interfaceC1367Nd13 = interfaceC1367Nd15;
                    }
                    interfaceC1367Nd1 = interfaceC1367Nd13;
                    ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(new C1846Rt0((C2678Zt0) it.next()));
                    }
                    HashSet hashSet2 = new HashSet();
                    hashSet2.addAll(c2933au02.c);
                    for (C2678Zt0 c2678Zt0 : list2) {
                        if (c2678Zt0.j.length() > 0) {
                            hashSet2.add(c2678Zt0.j);
                        }
                    }
                    HashSet hashSet3 = new HashSet();
                    if (list == null) {
                        list = H30.N;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        CI1 ci1 = (CI1) next;
                        Iterator it3 = it2;
                        if (hashSet2.contains(ci1.a) || !hashSet3.add(ci1.a)) {
                            hashSet = hashSet3;
                        } else {
                            hashSet = hashSet3;
                            long j = ci1.d;
                            if (j == 0 || j > currentTimeMillis) {
                                arrayList3.add(next);
                            }
                        }
                        it2 = it3;
                        hashSet3 = hashSet;
                    }
                    ArrayList arrayList4 = new ArrayList(UK.t(arrayList3, 10));
                    Iterator it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(new C1950St0((CI1) it4.next()));
                    }
                    Q2 = SK.k0(SK.d0(arrayList4, arrayList2), new IT(26));
                } else {
                    interfaceC1367Nd1 = interfaceC1367Nd13;
                    Q2 = null;
                }
                to.l0(Q2);
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd13;
            }
            List list3 = (List) Q2;
            to.r(false);
            InterfaceC1367Nd1 b = AbstractC6217o03.b(OY1.b, to);
            to.b0(1756013531);
            Object Q3 = to.Q();
            if (Q3 == c0767Hj0) {
                Q3 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(Q3);
            }
            to.r(false);
            AbstractC6793qJ2.f((String) b.getValue(), list3, new C5876me1(list3, b, interfaceC1367Nd14, (InterfaceC1367Nd1) Q3, applicationContext, interfaceC1367Nd12, null), to);
            C2326Wj0 c2326Wj0 = new C2326Wj0(2);
            FillElement fillElement = d.c;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            ZK zk = new ZK(C1589Ph.c().f);
            c1589Ph.a();
            InterfaceC0216Cb1 a2 = a.a(fillElement, UG.g0(TK.m(zk, new ZK(C1589Ph.c().s)), 0.0f, 0.0f, 14), null, 6);
            float f = X51.d;
            C9169zp1 c9169zp1 = new C9169zp1(f, f, f, f);
            C7562tO2 c7562tO22 = AbstractC3385ci.a;
            float f2 = X51.c;
            UY2.a(c2326Wj0, a2, null, c9169zp1, false, AbstractC3385ci.g(f2), AbstractC3385ci.g(f2), null, false, new C5480l4((Object) list3, interfaceC1367Nd1, (Object) c2663Zp1, interfaceC1367Nd14, 21), to, 1772544);
            AbstractC2054Tt0 abstractC2054Tt0 = (AbstractC2054Tt0) interfaceC1367Nd14.getValue();
            if (abstractC2054Tt0 != null) {
                to.b0(-1069807265);
                Object Q4 = to.Q();
                if (Q4 == c0767Hj0) {
                    Q4 = new A71(interfaceC1367Nd14, 3);
                    to.l0(Q4);
                }
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q4;
                Object k4 = AbstractC2628Zg2.k(-1069806342, to, false);
                if (k4 == c0767Hj0) {
                    k4 = new C4635hh(19, c2663Zp1);
                    to.l0(k4);
                }
                to.r(false);
                b(abstractC2054Tt0, interfaceC0439Ef0, (InterfaceC0439Ef0) k4, to, 432);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8993z71(i, 2);
        }
    }

    public static final void b(AbstractC2054Tt0 abstractC2054Tt0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, TO to, int i) {
        int i2;
        C2678Zt0 c2678Zt0;
        to.d0(-1887494126);
        if ((i & 14) == 0) {
            i2 = (to.g(abstractC2054Tt0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef02) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context.getApplicationContext();
            Object Q = to.Q();
            Object obj = OO.a;
            if (Q == obj) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            Object b = abstractC2054Tt0.b();
            to.b0(-1309506275);
            boolean g = to.g(b);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (g || Q2 == obj) {
                Q2 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
            to.r(false);
            Object b2 = abstractC2054Tt0.b();
            to.b0(-1309504168);
            boolean g2 = to.g(b2);
            Object Q3 = to.Q();
            if (g2 || Q3 == obj) {
                Q3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(Q3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q3;
            to.r(false);
            Object b3 = abstractC2054Tt0.b();
            to.b0(-1309499900);
            boolean g3 = to.g(b3);
            Object Q4 = to.Q();
            if (g3 || Q4 == obj) {
                C1846Rt0 c1846Rt0 = abstractC2054Tt0 instanceof C1846Rt0 ? (C1846Rt0) abstractC2054Tt0 : null;
                Q4 = AbstractC6217o03.g((c1846Rt0 == null || (c2678Zt0 = c1846Rt0.a) == null) ? null : c2678Zt0.b, c7562tO2);
                to.l0(Q4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q4;
            to.r(false);
            String str = (String) interfaceC1367Nd13.getValue();
            to.b0(-1309493365);
            boolean g4 = to.g(interfaceC1367Nd13);
            Object Q5 = to.Q();
            if (g4 || Q5 == obj) {
                Q5 = new TR0(interfaceC1367Nd13, 7);
                to.l0(Q5);
            }
            to.r(false);
            AbstractC6793qJ2.b(str, (InterfaceC0543Ff0) Q5, to);
            DS2.a(interfaceC0439Ef0, new C4097fY(3), AbstractC1416Np2.o(-1662608677, to, new C8044vK0(abstractC2054Tt0, AbstractC6217o03.k(C1193Ll2.a, abstractC2054Tt0.b(), (String) interfaceC1367Nd13.getValue(), new C7625te1(null, interfaceC1367Nd13, applicationContext), to, 4102), interfaceC1367Nd1, interfaceC0439Ef0, (AS) interfaceC7329sT, interfaceC1367Nd12, applicationContext, interfaceC0439Ef02, interfaceC1367Nd13, context, 1)), to, ((i3 >> 3) & 14) | 432, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0((Object) abstractC2054Tt0, interfaceC0439Ef0, (InterfaceC0751Hf0) interfaceC0439Ef02, i, 6);
        }
    }

    public static final void c(int i, int i2, TO to) {
        int i3;
        to.d0(1908994932);
        if ((i2 & 14) == 0) {
            i3 = (to.e(i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 11) == 2 && to.F()) {
            to.V();
        } else {
            C2449Xo c2449Xo = C7363sb1.b0;
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 m = androidx.compose.foundation.layout.a.m(c9113zb1, X51.b);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 48);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, a2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            C1854Rv0 N = M03.N();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC0699Gs0.a(N, null, d.l(c9113zb1, 28), C1589Ph.c().q, to, 432, 0);
            String h2 = IB0.h(c9113zb1, X51.a, to, i, to);
            C6655pl2 D = C1779Rc1.D();
            c1589Ph.a();
            AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D, to, 0, 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C4001fA(i, i2, 1);
        }
    }

    public static final void d(AbstractC2054Tt0 abstractC2054Tt0, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(-1218203384);
        if ((i & 14) == 0) {
            i2 = (to.g(abstractC2054Tt0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            float f = X51.b;
            HR2.b(null, interfaceC0439Ef0, null, 0L, null, 0.0f, new C9169zp1(f, f, f, f), AbstractC1416Np2.o(-728388776, to, new I4(abstractC2054Tt0, 20)), to, (i2 & 112) | 14155776, 61);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6126ne1(abstractC2054Tt0, interfaceC0439Ef0, i, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0096, code lost:
    
        if (r5.length() == 0) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(Context context, AbstractC2054Tt0 abstractC2054Tt0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, CS cs) {
        C7125re1 c7125re1;
        int i;
        AbstractC0395Du0 abstractC0395Du0;
        String str;
        if (cs instanceof C7125re1) {
            C7125re1 c7125re12 = (C7125re1) cs;
            int i2 = c7125re12.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7125re12.U = i2 - Integer.MIN_VALUE;
                c7125re1 = c7125re12;
                Object obj = c7125re1.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7125re1.U;
                if (i != 0) {
                    LX2.c(obj);
                    String str2 = (String) interfaceC1367Nd1.getValue();
                    if (str2 != null && (((AbstractC1608Pl2) interfaceC1367Nd12.getValue()) instanceof C1504Ol2)) {
                        return str2;
                    }
                    interfaceC1367Nd13.setValue(new Integer(R.string.toolsui_images_working));
                    C1538Ou0 c1538Ou0 = C1538Ou0.a;
                    c7125re1.Q = interfaceC0439Ef0;
                    c7125re1.R = interfaceC1367Nd1;
                    c7125re1.S = interfaceC1367Nd13;
                    c7125re1.U = 1;
                    obj = KX2.h(AbstractC7349sY.b, new C1123Ku0(null, abstractC2054Tt0, context), c7125re1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC1367Nd13 = c7125re1.S;
                    interfaceC1367Nd1 = c7125re1.R;
                    interfaceC0439Ef0 = c7125re1.Q;
                    LX2.c(obj);
                }
                abstractC0395Du0 = (AbstractC0395Du0) obj;
                interfaceC1367Nd13.setValue(new Integer(h(abstractC0395Du0)));
                if (abstractC0395Du0 instanceof C0187Bu0) {
                    if (abstractC0395Du0 instanceof C8188vu0) {
                        str = ((C8188vu0) abstractC0395Du0).a;
                    }
                    str = null;
                } else {
                    interfaceC0439Ef0.a();
                    str = ((C0187Bu0) abstractC0395Du0).a;
                }
                if (str != null) {
                    return null;
                }
                interfaceC1367Nd1.setValue(str);
                return str;
            }
        }
        c7125re1 = new DS(cs);
        Object obj2 = c7125re1.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7125re1.U;
        if (i != 0) {
        }
        abstractC0395Du0 = (AbstractC0395Du0) obj2;
        interfaceC1367Nd13.setValue(new Integer(h(abstractC0395Du0)));
        if (abstractC0395Du0 instanceof C0187Bu0) {
        }
        if (str != null) {
        }
    }

    public static final void f(InterfaceC1367Nd1 interfaceC1367Nd1, boolean z) {
        interfaceC1367Nd1.setValue(Boolean.valueOf(z));
    }

    public static final void g(AbstractC1608Pl2 abstractC1608Pl2, boolean z, TO to, int i) {
        int i2;
        to.d0(-1352943312);
        if ((i & 14) == 0) {
            i2 = (to.g(abstractC1608Pl2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else if (abstractC1608Pl2 instanceof C1504Ol2) {
            to.b0(-1397028283);
            AbstractC4088fV2.b(((C1504Ol2) abstractC1608Pl2).a, null, d.c, z ? JR.a : JR.b, to, 440, 232);
            to.r(false);
        } else if (TX2.b(abstractC1608Pl2, C1193Ll2.a)) {
            to.b0(-1397022797);
            to.r(false);
        } else if (TX2.b(abstractC1608Pl2, C1296Ml2.a)) {
            to.b0(-1397021798);
            c(R.string.toolsui_images_not_in_gallery, 0, to);
            to.r(false);
        } else if (TX2.b(abstractC1608Pl2, C1400Nl2.a)) {
            to.b0(-1397019563);
            c(R.string.toolsui_images_on_server, 0, to);
            to.r(false);
        } else {
            to.b0(-357891021);
            to.r(false);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new A4(abstractC1608Pl2, z, i, 2);
        }
    }

    public static final int h(AbstractC0395Du0 abstractC0395Du0) {
        if (abstractC0395Du0 instanceof C0187Bu0) {
            return R.string.toolsui_images_saved;
        }
        if (abstractC0395Du0 instanceof C8188vu0) {
            return R.string.toolsui_images_already;
        }
        if (TX2.b(abstractC0395Du0, C8438wu0.a)) {
            return R.string.toolsui_images_gone;
        }
        if (TX2.b(abstractC0395Du0, C8688xu0.a)) {
            return R.string.toolsui_images_needs_session;
        }
        if (TX2.b(abstractC0395Du0, C0291Cu0.a)) {
            return R.string.toolsui_images_unreachable;
        }
        if (TX2.b(abstractC0395Du0, C9188zu0.a)) {
            return R.string.toolsui_images_refused;
        }
        if (TX2.b(abstractC0395Du0, C8938yu0.a)) {
            return R.string.toolsui_images_not_picture;
        }
        if (TX2.b(abstractC0395Du0, C0083Au0.a)) {
            return R.string.toolsui_images_save_failed;
        }
        throw new RuntimeException();
    }
}
