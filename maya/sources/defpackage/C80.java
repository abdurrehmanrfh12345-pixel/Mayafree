package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.location.LocationManager;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class C80 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C80(int i, Object obj, Object obj2) {
        super(1);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
    }

    private final Object c(Object obj) {
        long longValue = ((Number) obj).longValue();
        IQ0 iq0 = (IQ0) this.P;
        synchronized (iq0) {
            try {
                iq0.e();
                List list = (List) iq0.g.getValue();
                M92 m92 = iq0.g;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (((C7013rC1) obj2).a != longValue) {
                        arrayList.add(obj2);
                    }
                }
                m92.getClass();
                m92.j(null, arrayList);
                if (((List) iq0.g.getValue()).size() != list.size()) {
                    iq0.i();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C3160bo0 c3160bo0 = MayaForegroundService.p5;
        Context context = (Context) this.Q;
        MayaForegroundService mayaForegroundService = MayaForegroundService.V5;
        if (mayaForegroundService != null) {
            mayaForegroundService.Z2();
        } else {
            C3160bo0.E(context, new Intent(context, (Class<?>) MayaForegroundService.class).setAction("com.getmaya.android.REARM_ALERTS"));
        }
        return C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:199:0x0b7b  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0b7d  */
    @Override // defpackage.InterfaceC0543Ff0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj) {
        C1727Qp1 c1727Qp1;
        Object c2560Yp2;
        Object c;
        C0658Gi c0658Gi;
        Object rk1;
        ArrayList arrayList;
        Typeface typeface;
        List<C1727Qp1> singletonList;
        String str;
        BI0 f;
        int i = 4;
        C2664Zp2 c2664Zp2 = null;
        int i2 = 3;
        r6 = false;
        boolean z = false;
        switch (this.O) {
            case 0:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C1381Nh c1381Nh = (C1381Nh) this.P;
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) this.Q;
                interfaceC1367Nd1.setValue(booleanValue ? AbstractC7835uU1.g((Set) interfaceC1367Nd1.getValue(), c1381Nh.a) : AbstractC7835uU1.d((Set) interfaceC1367Nd1.getValue(), c1381Nh.a));
                return C0589Fq2.a;
            case 1:
                String str2 = ((V90) obj).c;
                ((C3354ca0) this.P).getClass();
                return Boolean.valueOf(C3354ca0.e(str2, (String) this.Q));
            case 2:
                ((C7121rd1) this.P).b((InterfaceC1139Ky0) this.Q);
                return C0589Fq2.a;
            case 3:
                InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) obj;
                C0327Dd0 c0327Dd0 = (C0327Dd0) this.P;
                C0951Jd0 c0951Jd0 = c0327Dd0.d;
                C2456Xp2 c2456Xp2 = (C2456Xp2) this.Q;
                C2856ab c2856ab = c0327Dd0.a;
                I i3 = c0327Dd0.f;
                c0951Jd0.getClass();
                AbstractC0223Cd0 abstractC0223Cd0 = c2456Xp2.a;
                if (abstractC0223Cd0 instanceof C0639Gd0) {
                    List list = ((C0639Gd0) abstractC0223Cd0).S;
                    C3370ce0 c3370ce0 = c2456Xp2.b;
                    int i4 = c2456Xp2.c;
                    ArrayList arrayList2 = new ArrayList(list.size());
                    int size = list.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        Object obj2 = list.get(i5);
                        C7045rK1 c7045rK1 = (C7045rK1) obj2;
                        if (TX2.b(c7045rK1.b, c3370ce0) && C2510Yd0.a(c7045rK1.c, i4)) {
                            arrayList2.add(obj2);
                        }
                    }
                    if (!(!arrayList2.isEmpty())) {
                        ArrayList arrayList3 = new ArrayList(list.size());
                        int size2 = list.size();
                        for (int i6 = 0; i6 < size2; i6++) {
                            Object obj3 = list.get(i6);
                            if (C2510Yd0.a(((C7045rK1) obj3).c, i4)) {
                                arrayList3.add(obj3);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            list = arrayList3;
                        }
                        int compareTo = c3370ce0.compareTo(C3370ce0.O);
                        int i7 = c3370ce0.N;
                        if (compareTo < 0) {
                            int size3 = list.size();
                            int i8 = 0;
                            C3370ce0 c3370ce02 = null;
                            C3370ce0 c3370ce03 = null;
                            while (true) {
                                if (i8 < size3) {
                                    C3370ce0 c3370ce04 = ((C7045rK1) list.get(i8)).b;
                                    int c2 = TX2.c(c3370ce04.N, i7);
                                    int i9 = c3370ce04.N;
                                    if (c2 < 0) {
                                        if (c3370ce02 == null || TX2.c(i9, c3370ce02.N) > 0) {
                                            c3370ce02 = c3370ce04;
                                        }
                                    } else if (TX2.c(i9, i7) <= 0) {
                                        c3370ce02 = c3370ce04;
                                        c3370ce03 = c3370ce02;
                                    } else if (c3370ce03 == null || TX2.c(i9, c3370ce03.N) < 0) {
                                        c3370ce03 = c3370ce04;
                                    }
                                    i8++;
                                }
                            }
                            if (c3370ce02 == null) {
                                c3370ce02 = c3370ce03;
                            }
                            arrayList = new ArrayList(list.size());
                            int size4 = list.size();
                            for (int i10 = 0; i10 < size4; i10++) {
                                Object obj4 = list.get(i10);
                                if (TX2.b(((C7045rK1) obj4).b, c3370ce02)) {
                                    arrayList.add(obj4);
                                }
                            }
                        } else {
                            C3370ce0 c3370ce05 = C3370ce0.P;
                            if (c3370ce0.compareTo(c3370ce05) > 0) {
                                int size5 = list.size();
                                int i11 = 0;
                                C3370ce0 c3370ce06 = null;
                                C3370ce0 c3370ce07 = null;
                                while (true) {
                                    if (i11 < size5) {
                                        C3370ce0 c3370ce08 = ((C7045rK1) list.get(i11)).b;
                                        int c3 = TX2.c(c3370ce08.N, i7);
                                        int i12 = c3370ce08.N;
                                        if (c3 < 0) {
                                            if (c3370ce06 == null || TX2.c(i12, c3370ce06.N) > 0) {
                                                c3370ce06 = c3370ce08;
                                            }
                                        } else if (TX2.c(i12, i7) <= 0) {
                                            c3370ce06 = c3370ce08;
                                            c3370ce07 = c3370ce06;
                                        } else if (c3370ce07 == null || TX2.c(i12, c3370ce07.N) < 0) {
                                            c3370ce07 = c3370ce08;
                                        }
                                        i11++;
                                    }
                                }
                                if (c3370ce07 != null) {
                                    c3370ce06 = c3370ce07;
                                }
                                arrayList = new ArrayList(list.size());
                                int size6 = list.size();
                                for (int i13 = 0; i13 < size6; i13++) {
                                    Object obj5 = list.get(i13);
                                    if (TX2.b(((C7045rK1) obj5).b, c3370ce06)) {
                                        arrayList.add(obj5);
                                    }
                                }
                            } else {
                                int size7 = list.size();
                                int i14 = 0;
                                C3370ce0 c3370ce09 = null;
                                C3370ce0 c3370ce010 = null;
                                while (true) {
                                    if (i14 < size7) {
                                        C3370ce0 c3370ce011 = ((C7045rK1) list.get(i14)).b;
                                        if (TX2.c(c3370ce011.N, c3370ce05.N) <= 0) {
                                            int c4 = TX2.c(c3370ce011.N, i7);
                                            int i15 = c3370ce011.N;
                                            if (c4 < 0) {
                                                if (c3370ce09 == null || TX2.c(i15, c3370ce09.N) > 0) {
                                                    c3370ce09 = c3370ce011;
                                                }
                                            } else if (TX2.c(i15, i7) <= 0) {
                                                c3370ce09 = c3370ce011;
                                                c3370ce010 = c3370ce09;
                                            } else if (c3370ce010 == null || TX2.c(i15, c3370ce010.N) < 0) {
                                                c3370ce010 = c3370ce011;
                                            }
                                        }
                                        i14++;
                                    }
                                }
                                if (c3370ce010 != null) {
                                    c3370ce09 = c3370ce010;
                                }
                                arrayList = new ArrayList(list.size());
                                int size8 = list.size();
                                for (int i16 = 0; i16 < size8; i16++) {
                                    Object obj6 = list.get(i16);
                                    if (TX2.b(((C7045rK1) obj6).b, c3370ce09)) {
                                        arrayList.add(obj6);
                                    }
                                }
                                if (arrayList.isEmpty()) {
                                    C3370ce0 c3370ce012 = C3370ce0.P;
                                    int size9 = list.size();
                                    int i17 = 0;
                                    C3370ce0 c3370ce013 = null;
                                    C3370ce0 c3370ce014 = null;
                                    while (true) {
                                        if (i17 < size9) {
                                            C3370ce0 c3370ce015 = ((C7045rK1) list.get(i17)).b;
                                            if (c3370ce012 == null || TX2.c(c3370ce015.N, c3370ce012.N) >= 0) {
                                                int c5 = TX2.c(c3370ce015.N, i7);
                                                int i18 = c3370ce015.N;
                                                if (c5 < 0) {
                                                    if (c3370ce013 == null || TX2.c(i18, c3370ce013.N) > 0) {
                                                        c3370ce013 = c3370ce015;
                                                    }
                                                } else if (TX2.c(i18, i7) <= 0) {
                                                    c3370ce013 = c3370ce015;
                                                    c3370ce014 = c3370ce013;
                                                } else if (c3370ce014 == null || TX2.c(i18, c3370ce014.N) < 0) {
                                                    c3370ce014 = c3370ce015;
                                                }
                                            }
                                            i17++;
                                        }
                                    }
                                    if (c3370ce014 != null) {
                                        c3370ce013 = c3370ce014;
                                    }
                                    arrayList = new ArrayList(list.size());
                                    int size10 = list.size();
                                    for (int i19 = 0; i19 < size10; i19++) {
                                        Object obj7 = list.get(i19);
                                        if (TX2.b(((C7045rK1) obj7).b, c3370ce013)) {
                                            arrayList.add(obj7);
                                        }
                                    }
                                }
                            }
                        }
                        arrayList2 = arrayList;
                    }
                    C4526hF2 c4526hF2 = c0951Jd0.a;
                    int size11 = arrayList2.size();
                    int i20 = 0;
                    ArrayList arrayList4 = null;
                    while (true) {
                        if (i20 < size11) {
                            C7045rK1 c7045rK12 = (C7045rK1) arrayList2.get(i20);
                            int i21 = c7045rK12.e;
                            if (AbstractC2819aR2.q(i21, 0)) {
                                synchronized (((C5435kt0) c4526hF2.Q)) {
                                    try {
                                        c2856ab.getClass();
                                        C0762Hi c0762Hi = new C0762Hi(c7045rK12);
                                        C0658Gi c0658Gi2 = (C0658Gi) ((C3164bp0) c4526hF2.O).b(c0762Hi);
                                        if (c0658Gi2 == null) {
                                            c0658Gi2 = (C0658Gi) ((YY1) c4526hF2.P).a(c0762Hi);
                                        }
                                        if (c0658Gi2 != null) {
                                            c = c0658Gi2.a;
                                        } else {
                                            try {
                                                c = c2856ab.c(c7045rK12);
                                                C4526hF2.I(c4526hF2, c7045rK12, c2856ab, c);
                                            } catch (Exception e) {
                                                throw new IllegalStateException("Unable to load font " + c7045rK12, e);
                                            }
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                                if (c == null) {
                                    throw new IllegalStateException("Unable to load font " + c7045rK12);
                                }
                                c1727Qp1 = new C1727Qp1(arrayList4, AbstractC4072fR2.d(c2456Xp2.d, c, c7045rK12, c2456Xp2.b, c2456Xp2.c));
                            } else if (AbstractC2819aR2.q(i21, 1)) {
                                synchronized (((C5435kt0) c4526hF2.Q)) {
                                    try {
                                        c2856ab.getClass();
                                        C0762Hi c0762Hi2 = new C0762Hi(c7045rK12);
                                        C0658Gi c0658Gi3 = (C0658Gi) ((C3164bp0) c4526hF2.O).b(c0762Hi2);
                                        if (c0658Gi3 == null) {
                                            c0658Gi3 = (C0658Gi) ((YY1) c4526hF2.P).a(c0762Hi2);
                                        }
                                        if (c0658Gi3 != null) {
                                            rk1 = c0658Gi3.a;
                                        } else {
                                            try {
                                                rk1 = c2856ab.c(c7045rK12);
                                            } catch (Throwable th2) {
                                                rk1 = new RK1(th2);
                                            }
                                            if (rk1 instanceof RK1) {
                                                rk1 = null;
                                            }
                                            C4526hF2.I(c4526hF2, c7045rK12, c2856ab, rk1);
                                        }
                                    } finally {
                                    }
                                }
                                if (rk1 != null) {
                                    c1727Qp1 = new C1727Qp1(arrayList4, AbstractC4072fR2.d(c2456Xp2.d, rk1, c7045rK12, c2456Xp2.b, c2456Xp2.c));
                                } else {
                                    i20++;
                                }
                            } else {
                                if (!AbstractC2819aR2.q(i21, 2)) {
                                    throw new IllegalStateException("Unknown font type " + c7045rK12);
                                }
                                c4526hF2.getClass();
                                c2856ab.getClass();
                                C0762Hi c0762Hi3 = new C0762Hi(c7045rK12);
                                synchronized (((C5435kt0) c4526hF2.Q)) {
                                    c0658Gi = (C0658Gi) ((C3164bp0) c4526hF2.O).b(c0762Hi3);
                                    if (c0658Gi == null) {
                                        c0658Gi = (C0658Gi) ((YY1) c4526hF2.P).a(c0762Hi3);
                                    }
                                }
                                if (c0658Gi != null) {
                                    Object obj8 = c0658Gi.a;
                                    if (obj8 != null) {
                                        c1727Qp1 = new C1727Qp1(arrayList4, AbstractC4072fR2.d(c2456Xp2.d, obj8, c7045rK12, c2456Xp2.b, c2456Xp2.c));
                                    }
                                } else if (arrayList4 == null) {
                                    arrayList4 = TK.o(c7045rK12);
                                } else {
                                    arrayList4.add(c7045rK12);
                                }
                                i20++;
                            }
                        } else {
                            c1727Qp1 = new C1727Qp1(arrayList4, i3.l(c2456Xp2));
                        }
                    }
                    List list2 = (List) c1727Qp1.N;
                    Object obj9 = c1727Qp1.O;
                    if (list2 == null) {
                        c2560Yp2 = new C2664Zp2(obj9, true);
                        c2664Zp2 = null;
                    } else {
                        C0034Ai c0034Ai = new C0034Ai(list2, obj9, c2456Xp2, c0951Jd0.a, interfaceC0543Ff0, c2856ab);
                        c2664Zp2 = null;
                        KX2.d(c0951Jd0.b, null, 4, new C0743Hd0(c0034Ai, null), 1);
                        c2560Yp2 = new C2560Yp2(c0034Ai);
                    }
                } else {
                    c2560Yp2 = null;
                }
                if (c2560Yp2 != null) {
                    return c2560Yp2;
                }
                C2258Vs0 c2258Vs0 = ((C0327Dd0) this.P).e;
                C2456Xp2 c2456Xp22 = (C2456Xp2) this.Q;
                c2258Vs0.getClass();
                AbstractC0223Cd0 abstractC0223Cd02 = c2456Xp22.a;
                boolean z2 = abstractC0223Cd02 == null ? true : abstractC0223Cd02 instanceof HV;
                InterfaceC1443Nw1 interfaceC1443Nw1 = (InterfaceC1443Nw1) c2258Vs0.O;
                int i22 = c2456Xp22.c;
                C3370ce0 c3370ce016 = c2456Xp22.b;
                if (z2) {
                    typeface = interfaceC1443Nw1.c(i22, c3370ce016);
                } else {
                    if (!(abstractC0223Cd02 instanceof C1694Qh0)) {
                        if (abstractC0223Cd02 instanceof CK0) {
                            typeface = (Typeface) ((CK0) abstractC0223Cd02).S.O;
                        }
                        if (c2664Zp2 == null) {
                            return c2664Zp2;
                        }
                        throw new IllegalStateException("Could not load font");
                    }
                    typeface = interfaceC1443Nw1.d((C1694Qh0) abstractC0223Cd02, c3370ce016, i22);
                }
                c2664Zp2 = new C2664Zp2(typeface, true);
                if (c2664Zp2 == null) {
                }
                break;
            case 4:
                Boolean bool = (Boolean) obj;
                boolean booleanValue2 = bool.booleanValue();
                ((InterfaceC1367Nd1) this.Q).setValue(bool);
                C0204By1 c0204By1 = (C0204By1) this.P;
                try {
                    c0204By1.a.getApplicationContext().getSharedPreferences("maya_play", 0).edit().putBoolean("invites_on", booleanValue2).apply();
                } catch (Throwable unused) {
                }
                c0204By1.t(booleanValue2 ? "switch on" : "switch off");
                return C0589Fq2.a;
            case 5:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                AbstractC4833iT2.i(interfaceC2712a10, 1.0f, 1.0f, 76.0f, 76.0f, 8.0f, C0651Gg0.N);
                for (C1727Qp1 c1727Qp12 : TK.m(new C1727Qp1(Float.valueOf(1.0f), Float.valueOf(1.0f)), new C1727Qp1(Float.valueOf(39.0f), Float.valueOf(1.0f)), new C1727Qp1(Float.valueOf(20.0f), Float.valueOf(20.0f)), new C1727Qp1(Float.valueOf(58.0f), Float.valueOf(20.0f)), new C1727Qp1(Float.valueOf(1.0f), Float.valueOf(39.0f)), new C1727Qp1(Float.valueOf(39.0f), Float.valueOf(39.0f)), new C1727Qp1(Float.valueOf(20.0f), Float.valueOf(58.0f)), new C1727Qp1(Float.valueOf(58.0f), Float.valueOf(58.0f)))) {
                    InterfaceC2712a10.b0(interfaceC2712a10, C0651Gg0.O, HO2.a(((Number) c1727Qp12.N).floatValue(), ((Number) c1727Qp12.O).floatValue()), KZ2.a(19.0f, 19.0f), 0.0f, null, 120);
                }
                long j = C0651Gg0.P;
                InterfaceC2712a10.O(interfaceC2712a10, (InterfaceC5424kq1) this.P, j, null, 60);
                InterfaceC2712a10.O(interfaceC2712a10, (InterfaceC5424kq1) this.Q, j, null, 60);
                AbstractC4833iT2.k(interfaceC2712a10, 42.0f, 36.0f, 1.8f, C0651Gg0.N);
                return C0589Fq2.a;
            case 6:
                ((C2646Zl0) this.P).O.removeCallbacks((Runnable) this.Q);
                return C0589Fq2.a;
            case 7:
                C3696dx0 c3696dx0 = (C3696dx0) this.P;
                C2199Vd1 c2199Vd1 = c3696dx0.a;
                C2945ax0 c2945ax0 = (C2945ax0) this.Q;
                c2199Vd1.c(c2945ax0);
                c3696dx0.b.setValue(Boolean.TRUE);
                return new C0002Aa(i2, c3696dx0, c2945ax0);
            case 8:
                C0311Cz0 c0311Cz0 = (C0311Cz0) this.P;
                Object obj10 = c0311Cz0.b;
                InterfaceC1761Qy interfaceC1761Qy = (InterfaceC1761Qy) this.Q;
                synchronized (obj10) {
                    ((List) c0311Cz0.c).remove(interfaceC1761Qy);
                }
                return C0589Fq2.a;
            case 9:
                LE0 c6 = ((ME0) this.P).c(((Number) obj).intValue());
                List list3 = c6.a;
                ArrayList arrayList5 = new ArrayList(list3.size());
                int size12 = list3.size();
                int i23 = c6.b;
                int i24 = 0;
                for (int i25 = 0; i25 < size12; i25++) {
                    int i26 = (int) ((C2430Xj0) list3.get(i25)).a;
                    arrayList5.add(new C1727Qp1(Integer.valueOf(i23), new JQ(((CE0) this.Q).a(i24, i26))));
                    i23++;
                    i24 += i26;
                }
                return arrayList5;
            case 10:
                NF0 nf0 = (NF0) this.P;
                LinkedHashSet linkedHashSet = nf0.c;
                Object obj11 = this.Q;
                linkedHashSet.remove(obj11);
                return new C0002Aa(i, nf0, obj11);
            case 11:
                AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
                ArrayList d = ZU2.d((List) this.P, (InterfaceC0439Ef0) ((C4540hJ0) this.Q).b);
                if (d != null) {
                    int size13 = d.size();
                    for (int i27 = 0; i27 < size13; i27++) {
                        C1727Qp1 c1727Qp13 = (C1727Qp1) d.get(i27);
                        AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) c1727Qp13.N;
                        InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) c1727Qp13.O;
                        AbstractC8443wv1.e(abstractC8443wv1, abstractC8693xv1, interfaceC0439Ef0 != null ? ((C8454wy0) interfaceC0439Ef0.a()).a : 0L);
                    }
                }
                return C0589Fq2.a;
            case 12:
                try {
                    ((LocationManager) this.P).removeUpdates((GL0) this.Q);
                } catch (Throwable unused2) {
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                InterfaceC2712a10 interfaceC2712a102 = (InterfaceC2712a10) obj;
                PM0 pm0 = (PM0) this.P;
                long b = pm0 != null ? AbstractC5557lN0.b(pm0) : ZK.d;
                long j2 = ZK.d;
                long d2 = interfaceC2712a102.d();
                float d3 = C5716m02.d(interfaceC2712a102.d()) * 0.2f;
                InterfaceC2712a10.a0(interfaceC2712a102, j2, 0L, d2, AbstractC7583tU.a(d3, d3), null, 240);
                long d4 = interfaceC2712a102.d();
                float d5 = C5716m02.d(interfaceC2712a102.d()) * 0.2f;
                InterfaceC2712a10.a0(interfaceC2712a102, b, 0L, d4, AbstractC7583tU.a(d5, d5), new C2500Ya2(C5716m02.d(interfaceC2712a102.d()) * 0.09f, 0.0f, 0, 0, null, 30), 224);
                float d6 = C5716m02.d(interfaceC2712a102.d()) * 0.09f;
                float d7 = C5716m02.d(interfaceC2712a102.d());
                C2663Zp1 c2663Zp1 = (C2663Zp1) this.Q;
                switch (BU2.l(c2663Zp1.h(), 0, 6)) {
                    case 1:
                        singletonList = Collections.singletonList(new C1727Qp1(Float.valueOf(0.5f), Float.valueOf(0.5f)));
                        break;
                    case 2:
                        singletonList = TK.m(new C1727Qp1(Float.valueOf(0.28f), Float.valueOf(0.28f)), new C1727Qp1(Float.valueOf(0.72f), Float.valueOf(0.72f)));
                        break;
                    case 3:
                        singletonList = TK.m(new C1727Qp1(Float.valueOf(0.28f), Float.valueOf(0.28f)), new C1727Qp1(Float.valueOf(0.5f), Float.valueOf(0.5f)), new C1727Qp1(Float.valueOf(0.72f), Float.valueOf(0.72f)));
                        break;
                    case 4:
                        singletonList = TK.m(new C1727Qp1(Float.valueOf(0.28f), Float.valueOf(0.28f)), new C1727Qp1(Float.valueOf(0.72f), Float.valueOf(0.28f)), new C1727Qp1(Float.valueOf(0.28f), Float.valueOf(0.72f)), new C1727Qp1(Float.valueOf(0.72f), Float.valueOf(0.72f)));
                        break;
                    case 5:
                        singletonList = TK.m(new C1727Qp1(Float.valueOf(0.28f), Float.valueOf(0.28f)), new C1727Qp1(Float.valueOf(0.72f), Float.valueOf(0.28f)), new C1727Qp1(Float.valueOf(0.5f), Float.valueOf(0.5f)), new C1727Qp1(Float.valueOf(0.28f), Float.valueOf(0.72f)), new C1727Qp1(Float.valueOf(0.72f), Float.valueOf(0.72f)));
                        break;
                    case 6:
                        singletonList = TK.m(new C1727Qp1(Float.valueOf(0.28f), Float.valueOf(0.25f)), new C1727Qp1(Float.valueOf(0.72f), Float.valueOf(0.25f)), new C1727Qp1(Float.valueOf(0.28f), Float.valueOf(0.5f)), new C1727Qp1(Float.valueOf(0.72f), Float.valueOf(0.5f)), new C1727Qp1(Float.valueOf(0.28f), Float.valueOf(0.75f)), new C1727Qp1(Float.valueOf(0.72f), Float.valueOf(0.75f)));
                        break;
                    default:
                        singletonList = H30.N;
                        break;
                }
                long d8 = AbstractC5216k03.d((c2663Zp1.h() == 1 || c2663Zp1.h() == 4) ? 4292030255L : 4280427042L);
                for (C1727Qp1 c1727Qp14 : singletonList) {
                    interfaceC2712a102.D(d8, d6, (r19 & 4) != 0 ? interfaceC2712a102.Y() : HO2.a(((Number) c1727Qp14.N).floatValue() * d7, ((Number) c1727Qp14.O).floatValue() * d7), 1.0f, (r19 & 16) != 0 ? C1770Ra0.a : null, null, 3);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                C1727Qp1 c1727Qp15 = (C1727Qp1) obj;
                int intValue = ((Number) c1727Qp15.N).intValue();
                int intValue2 = ((Number) c1727Qp15.O).intValue();
                String b2 = ((OO0) this.P).b(intValue);
                int ordinal = ((C8060vO0) this.Q).c(intValue).ordinal();
                if (ordinal == 0) {
                    str = "laal";
                } else if (ordinal == 1) {
                    str = "hari";
                } else if (ordinal == 2) {
                    str = "peeli";
                } else {
                    if (ordinal != 3) {
                        throw new RuntimeException();
                    }
                    str = "neeli";
                }
                return AbstractC3830eU.j(b2, " ", AbstractC4244g8.k(str, intValue2 + 1, " goti "));
            case 15:
                return c(obj);
            case 16:
                String str3 = (String) obj;
                C6323oR0 c6323oR0 = (C6323oR0) this.P;
                c6323oR0.i.l(str3);
                c6323oR0.e.c((String) this.Q, str3);
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                InterfaceC5633lg0 interfaceC5633lg0 = (InterfaceC5633lg0) obj;
                C8610xa2 c8610xa2 = (C8610xa2) this.Q;
                String str4 = c8610xa2.a;
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                MayaForegroundService mayaForegroundService = (MayaForegroundService) this.P;
                mayaForegroundService.getClass();
                C4632hg0 c4632hg0 = interfaceC5633lg0 instanceof C4632hg0 ? (C4632hg0) interfaceC5633lg0 : null;
                AS as = mayaForegroundService.N;
                String str5 = c8610xa2.b;
                if (c4632hg0 == null) {
                    C4882ig0 c4882ig0 = interfaceC5633lg0 instanceof C4882ig0 ? (C4882ig0) interfaceC5633lg0 : null;
                    KX2.d(as, null, 0, new BZ0(mayaForegroundService, str5, c4882ig0 != null ? c4882ig0.a : null, null), 3);
                } else {
                    KX2.d(as, null, 0, new DZ0(mayaForegroundService, str4, str5, c4632hg0, null), 3);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                ((InterfaceC0959Jf0) this.P).j((C8720y12) this.Q, bool2);
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((InterfaceC1367Nd1) this.Q).setValue(new C1727Qp1((C8970z12) this.P, (C8720y12) obj));
                return C0589Fq2.a;
            case 20:
                R31 r31 = (R31) obj;
                if (AbstractC2396Xa2.o(r31.b, (String) this.P)) {
                    if (r31.a != ((R31) this.Q).a) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 21:
                return (InterfaceC8166vo2) ((C6417oo2) this.P).d.l(new C7731u41((InterfaceC7666to2) obj, (C8741y7) this.Q));
            case 22:
                return new C8176vr0(((U41) this.P).a, (InterfaceC7666to2) obj, P31.X, (List) this.Q);
            case 23:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                ((InterfaceC0959Jf0) this.P).j(((C9127zf) this.Q).a, bool3);
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TK1 tk1 = (TK1) obj;
                float i28 = ((IY1) this.P).c.i();
                float b3 = C5716m02.b(tk1.e0);
                if (!Float.isNaN(i28) && !Float.isNaN(b3) && b3 != 0.0f) {
                    float floatValue = ((Number) ((C1569Pc) this.Q).d()).floatValue();
                    tk1.h(AbstractC6114nb1.d(tk1, floatValue));
                    tk1.i(AbstractC6114nb1.e(tk1, floatValue));
                    tk1.p(PP2.a(0.5f, (i28 + b3) / b3));
                }
                return C0589Fq2.a;
            case 25:
                C6630pf1 c6630pf1 = (C6630pf1) obj;
                C6130nf1 c6130nf1 = c6630pf1.a;
                c6130nf1.e = 0;
                c6130nf1.f = 0;
                c6130nf1.g = -1;
                c6130nf1.h = -1;
                AbstractC3876ef1 abstractC3876ef1 = (AbstractC3876ef1) this.P;
                if (abstractC3876ef1 instanceof C4378gf1) {
                    int i29 = AbstractC3876ef1.V;
                    Iterator it = XT1.h(abstractC3876ef1, C0644Ge1.U).iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        C5129jf1 c5129jf1 = (C5129jf1) this.Q;
                        if (hasNext) {
                            AbstractC3876ef1 abstractC3876ef12 = (AbstractC3876ef1) it.next();
                            AbstractC3876ef1 f2 = c5129jf1.f();
                            if (TX2.b(abstractC3876ef12, f2 != null ? f2.O : null)) {
                            }
                        } else {
                            int i30 = C4378gf1.a0;
                            C4378gf1 c4378gf1 = c5129jf1.c;
                            if (c4378gf1 == null) {
                                throw new IllegalStateException("You must call setGraph() before calling getGraph()".toString());
                            }
                            c6630pf1.c = VJ2.b(c4378gf1).T;
                            c6630pf1.e = false;
                            c6630pf1.f = true;
                        }
                    }
                }
                return C0589Fq2.a;
            case 26:
                C5129jf1 c5129jf12 = (C5129jf1) this.P;
                InterfaceC9036zI0 interfaceC9036zI0 = c5129jf12.o;
                InterfaceC9036zI0 interfaceC9036zI02 = (InterfaceC9036zI0) this.Q;
                if (!interfaceC9036zI02.equals(interfaceC9036zI0)) {
                    InterfaceC9036zI0 interfaceC9036zI03 = c5129jf12.o;
                    C8717y1 c8717y1 = c5129jf12.s;
                    if (interfaceC9036zI03 != null && (f = interfaceC9036zI03.f()) != null) {
                        f.f(c8717y1);
                    }
                    c5129jf12.o = interfaceC9036zI02;
                    interfaceC9036zI02.f().a(c8717y1);
                }
                return new C1565Pb(i2);
            case 27:
                return new C0002Aa(5, (J92) this.P, (AO) this.Q);
            case 28:
                TK1 tk12 = (TK1) obj;
                C2945ax0 c2945ax02 = (C2945ax0) ((J92) this.Q);
                tk12.h(((Number) c2945ax02.Q.getValue()).floatValue());
                tk12.i(((Number) c2945ax02.Q.getValue()).floatValue());
                tk12.q((((Number) c2945ax02.Q.getValue()).floatValue() - 1.04f) * (-C5716m02.d(tk12.e0)) * 0.35f);
                tk12.t((((Number) c2945ax02.Q.getValue()).floatValue() - 1.04f) * (-C5716m02.b(tk12.e0)) * 0.12f);
                tk12.b(((Number) ((C1569Pc) this.P).d()).floatValue());
                return C0589Fq2.a;
            default:
                KX2.d(C0048Al1.g, null, 0, new C9153zl1((HQ1) this.Q, (String) obj, (Context) this.P, null), 3);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C80(InterfaceC7329sT interfaceC7329sT, LocationManager locationManager, GL0 gl0) {
        super(1);
        this.O = 12;
        this.P = locationManager;
        this.Q = gl0;
    }
}
