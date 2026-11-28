package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;

/* renamed from: wN1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8307wN1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C8307wN1 P = new C8307wN1(1, 0);
    public static final C8307wN1 Q = new C8307wN1(1, 1);
    public static final C8307wN1 R = new C8307wN1(1, 2);
    public static final C8307wN1 S = new C8307wN1(1, 3);
    public static final C8307wN1 T = new C8307wN1(1, 4);
    public static final C8307wN1 U = new C8307wN1(1, 5);
    public static final C8307wN1 V = new C8307wN1(1, 6);
    public static final C8307wN1 W = new C8307wN1(1, 7);
    public static final C8307wN1 X = new C8307wN1(1, 8);
    public static final C8307wN1 Y = new C8307wN1(1, 9);
    public static final C8307wN1 Z = new C8307wN1(1, 10);
    public static final C8307wN1 a0 = new C8307wN1(1, 11);
    public static final C8307wN1 b0 = new C8307wN1(1, 12);
    public static final C8307wN1 c0 = new C8307wN1(1, 13);
    public static final C8307wN1 d0 = new C8307wN1(1, 14);
    public static final C8307wN1 e0 = new C8307wN1(1, 15);
    public static final C8307wN1 f0 = new C8307wN1(1, 16);
    public static final C8307wN1 g0 = new C8307wN1(1, 17);
    public static final C8307wN1 h0 = new C8307wN1(1, 18);
    public static final C8307wN1 i0 = new C8307wN1(1, 19);
    public static final C8307wN1 j0 = new C8307wN1(1, 20);
    public static final C8307wN1 k0 = new C8307wN1(1, 21);
    public static final C8307wN1 l0 = new C8307wN1(1, 22);
    public static final C8307wN1 m0 = new C8307wN1(1, 23);
    public static final C8307wN1 n0 = new C8307wN1(1, 24);
    public static final C8307wN1 o0 = new C8307wN1(1, 25);
    public static final C8307wN1 p0 = new C8307wN1(1, 26);
    public static final C8307wN1 q0 = new C8307wN1(1, 27);
    public static final C8307wN1 r0 = new C8307wN1(1, 28);
    public static final C8307wN1 s0 = new C8307wN1(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8307wN1(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C3400cl2 c3400cl2 = null;
        r4 = null;
        C7494t72 c7494t72 = null;
        r4 = null;
        C7404sl2 c7404sl2 = null;
        r4 = null;
        C4601hY1 c4601hY1 = null;
        r4 = null;
        C1189Lk2 c1189Lk2 = null;
        c3400cl2 = null;
        switch (this.O) {
            case 0:
                return TX2.b(obj, Boolean.FALSE) ? new ZK(ZK.h) : new ZK(AbstractC5216k03.b(((Integer) obj).intValue()));
            case 1:
                return new C3370ce0(((Integer) obj).intValue());
            case 2:
                List list = (List) obj;
                Object obj2 = list.get(0);
                String str = obj2 != null ? (String) obj2 : null;
                Object obj3 = list.get(1);
                C4275gF2 c4275gF2 = AbstractC9057zN1.i;
                if (!TX2.b(obj3, Boolean.FALSE) && obj3 != null) {
                    c3400cl2 = (C3400cl2) ((InterfaceC0543Ff0) c4275gF2.P).l(obj3);
                }
                return new WI0(str, c3400cl2);
            case 3:
                List list2 = (List) obj;
                ArrayList arrayList = new ArrayList(list2.size());
                int size = list2.size();
                for (int i = 0; i < size; i++) {
                    Object obj4 = list2.get(i);
                    arrayList.add((TX2.b(obj4, Boolean.FALSE) || obj4 == null) ? null : (C8048vL0) ((InterfaceC0543Ff0) AbstractC9057zN1.t.P).l(obj4));
                }
                return new C8298wL0(arrayList);
            case 4:
                AbstractC7947uw1.a.getClass();
                Locale forLanguageTag = Locale.forLanguageTag((String) obj);
                TX2.b(forLanguageTag.toLanguageTag(), "und");
                return new C8048vL0(forLanguageTag);
            case 5:
                if (TX2.b(obj, Boolean.FALSE)) {
                    return new C7891ui1(9205357640488583168L);
                }
                List list3 = (List) obj;
                Object obj5 = list3.get(0);
                float floatValue = (obj5 != null ? (Float) obj5 : null).floatValue();
                Object obj6 = list3.get(1);
                return new C7891ui1(HO2.a(floatValue, (obj6 != null ? (Float) obj6 : null).floatValue()));
            case 6:
                List list4 = (List) obj;
                Object obj7 = list4.get(0);
                C1496Oj2 c1496Oj2 = obj7 != null ? (C1496Oj2) obj7 : null;
                Object obj8 = list4.get(1);
                C2536Yj2 c2536Yj2 = obj8 != null ? (C2536Yj2) obj8 : null;
                Object obj9 = list4.get(2);
                C7654tl2[] c7654tl2Arr = C7404sl2.b;
                C8557xN1 c8557xN1 = AbstractC9057zN1.q;
                Boolean bool = Boolean.FALSE;
                C7404sl2 c7404sl22 = ((!TX2.b(obj9, bool) || (c8557xN1 instanceof C8557xN1)) && obj9 != null) ? (C7404sl2) c8557xN1.O.l(obj9) : null;
                Object obj10 = list4.get(3);
                C1189Lk2 c1189Lk22 = C1189Lk2.c;
                C4275gF2 c4275gF22 = AbstractC9057zN1.l;
                if (!TX2.b(obj10, bool) && obj10 != null) {
                    c1189Lk2 = (C1189Lk2) ((InterfaceC0543Ff0) c4275gF22.P).l(obj10);
                }
                return new C2351Wp1(c1496Oj2.a, c2536Yj2.a, c7404sl22.a, c1189Lk2, null, null, 0, Integer.MIN_VALUE, null);
            case 7:
                List list5 = (List) obj;
                Object obj11 = list5.get(0);
                int i2 = ZK.i;
                C8557xN1 c8557xN12 = AbstractC9057zN1.p;
                Boolean bool2 = Boolean.FALSE;
                ZK zk = ((!TX2.b(obj11, bool2) || (c8557xN12 instanceof C8557xN1)) && obj11 != null) ? (ZK) c8557xN12.O.l(obj11) : null;
                Object obj12 = list5.get(1);
                C8557xN1 c8557xN13 = AbstractC9057zN1.r;
                C7891ui1 c7891ui1 = ((!TX2.b(obj12, bool2) || (c8557xN13 instanceof C8557xN1)) && obj12 != null) ? (C7891ui1) c8557xN13.O.l(obj12) : null;
                Object obj13 = list5.get(2);
                return new C4601hY1((obj13 != null ? (Float) obj13 : null).floatValue(), zk.a, c7891ui1.a);
            case 8:
                List list6 = (List) obj;
                Object obj14 = list6.get(0);
                int i3 = ZK.i;
                C8557xN1 c8557xN14 = AbstractC9057zN1.p;
                Boolean bool3 = Boolean.FALSE;
                ZK zk2 = ((!TX2.b(obj14, bool3) || (c8557xN14 instanceof C8557xN1)) && obj14 != null) ? (ZK) c8557xN14.O.l(obj14) : null;
                Object obj15 = list6.get(1);
                C7654tl2[] c7654tl2Arr2 = C7404sl2.b;
                C8557xN1 c8557xN15 = AbstractC9057zN1.q;
                C7404sl2 c7404sl23 = ((!TX2.b(obj15, bool3) || (c8557xN15 instanceof C8557xN1)) && obj15 != null) ? (C7404sl2) c8557xN15.O.l(obj15) : null;
                Object obj16 = list6.get(2);
                C3370ce0 c3370ce0 = C3370ce0.O;
                C3370ce0 c3370ce02 = (TX2.b(obj16, bool3) || obj16 == null) ? null : (C3370ce0) ((InterfaceC0543Ff0) AbstractC9057zN1.m.P).l(obj16);
                Object obj17 = list6.get(3);
                C2510Yd0 c2510Yd0 = obj17 != null ? (C2510Yd0) obj17 : null;
                Object obj18 = list6.get(4);
                C2614Zd0 c2614Zd0 = obj18 != null ? (C2614Zd0) obj18 : null;
                Object obj19 = list6.get(6);
                String str2 = obj19 != null ? (String) obj19 : null;
                Object obj20 = list6.get(7);
                C7404sl2 c7404sl24 = ((!TX2.b(obj20, bool3) || (c8557xN15 instanceof C8557xN1)) && obj20 != null) ? (C7404sl2) c8557xN15.O.l(obj20) : null;
                Object obj21 = list6.get(8);
                C8663xo c8663xo = (TX2.b(obj21, bool3) || obj21 == null) ? null : (C8663xo) ((InterfaceC0543Ff0) AbstractC9057zN1.n.P).l(obj21);
                Object obj22 = list6.get(9);
                C1085Kk2 c1085Kk2 = (TX2.b(obj22, bool3) || obj22 == null) ? null : (C1085Kk2) ((InterfaceC0543Ff0) AbstractC9057zN1.k.P).l(obj22);
                Object obj23 = list6.get(10);
                C8298wL0 c8298wL0 = C8298wL0.P;
                C8298wL0 c8298wL02 = (TX2.b(obj23, bool3) || obj23 == null) ? null : (C8298wL0) ((InterfaceC0543Ff0) AbstractC9057zN1.s.P).l(obj23);
                Object obj24 = list6.get(11);
                ZK zk3 = ((!TX2.b(obj24, bool3) || (c8557xN14 instanceof C8557xN1)) && obj24 != null) ? (ZK) c8557xN14.O.l(obj24) : null;
                Object obj25 = list6.get(12);
                C2224Vj2 c2224Vj2 = (TX2.b(obj25, bool3) || obj25 == null) ? null : (C2224Vj2) ((InterfaceC0543Ff0) AbstractC9057zN1.j.P).l(obj25);
                Object obj26 = list6.get(13);
                C4601hY1 c4601hY12 = C4601hY1.d;
                C4275gF2 c4275gF23 = AbstractC9057zN1.o;
                if (!TX2.b(obj26, bool3) && obj26 != null) {
                    c4601hY1 = (C4601hY1) ((InterfaceC0543Ff0) c4275gF23.P).l(obj26);
                }
                return new C7494t72(zk2.a, c7404sl23.a, c3370ce02, c2510Yd0, c2614Zd0, null, str2, c7404sl24.a, c8663xo, c1085Kk2, c8298wL02, zk3.a, c2224Vj2, c4601hY1, 49184);
            case 9:
                return new C2224Vj2(((Integer) obj).intValue());
            case 10:
                List list7 = (List) obj;
                return new C1085Kk2(((Number) list7.get(0)).floatValue(), ((Number) list7.get(1)).floatValue());
            case 11:
                List list8 = (List) obj;
                Object obj27 = list8.get(0);
                C7654tl2[] c7654tl2Arr3 = C7404sl2.b;
                C8557xN1 c8557xN16 = AbstractC9057zN1.q;
                Boolean bool4 = Boolean.FALSE;
                C7404sl2 c7404sl25 = ((!TX2.b(obj27, bool4) || (c8557xN16 instanceof C8557xN1)) && obj27 != null) ? (C7404sl2) c8557xN16.O.l(obj27) : null;
                Object obj28 = list8.get(1);
                if ((!TX2.b(obj28, bool4) || (c8557xN16 instanceof C8557xN1)) && obj28 != null) {
                    c7404sl2 = (C7404sl2) c8557xN16.O.l(obj28);
                }
                return new C1189Lk2(c7404sl25.a, c7404sl2.a);
            case 12:
                List list9 = (List) obj;
                Object obj29 = list9.get(0);
                C4275gF2 c4275gF24 = AbstractC9057zN1.h;
                Boolean bool5 = Boolean.FALSE;
                C7494t72 c7494t722 = (TX2.b(obj29, bool5) || obj29 == null) ? null : (C7494t72) ((InterfaceC0543Ff0) c4275gF24.P).l(obj29);
                Object obj30 = list9.get(1);
                C7494t72 c7494t723 = (TX2.b(obj30, bool5) || obj30 == null) ? null : (C7494t72) ((InterfaceC0543Ff0) c4275gF24.P).l(obj30);
                Object obj31 = list9.get(2);
                C7494t72 c7494t724 = (TX2.b(obj31, bool5) || obj31 == null) ? null : (C7494t72) ((InterfaceC0543Ff0) c4275gF24.P).l(obj31);
                Object obj32 = list9.get(3);
                if (!TX2.b(obj32, bool5) && obj32 != null) {
                    c7494t72 = (C7494t72) ((InterfaceC0543Ff0) c4275gF24.P).l(obj32);
                }
                return new C3400cl2(c7494t722, c7494t723, c7494t724, c7494t72);
            case TYPE_UINT32_VALUE:
                List list10 = (List) obj;
                Object obj33 = list10.get(0);
                int intValue = (obj33 != null ? (Integer) obj33 : null).intValue();
                Object obj34 = list10.get(1);
                return new C4904il2(JO2.a(intValue, (obj34 != null ? (Integer) obj34 : null).intValue()));
            case TYPE_ENUM_VALUE:
                if (TX2.b(obj, Boolean.FALSE)) {
                    return new C7404sl2(C7404sl2.c);
                }
                List list11 = (List) obj;
                Object obj35 = list11.get(0);
                float floatValue2 = (obj35 != null ? (Float) obj35 : null).floatValue();
                Object obj36 = list11.get(1);
                return new C7404sl2(UO2.g(floatValue2, (obj36 != null ? (C7654tl2) obj36 : null).a));
            case 15:
                return new C5433ks2(obj != null ? (String) obj : null);
            case 16:
                return new C1744Qt2(obj != null ? (String) obj : null);
            case TYPE_SINT32_VALUE:
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                MayaForegroundService.c6 = true;
                return new C1565Pb(5);
            case TYPE_SINT64_VALUE:
                return ((C7561tO1) obj).a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case 20:
                return C8811yO1.a((C8811yO1) obj, 0L, 0L, 0L, 0, "cancelled", 0L, 0L, 0L, false, false, 27903);
            case 21:
                return C8811yO1.a((C8811yO1) obj, 0L, 0L, 0L, 0, null, 0L, 0L, 0L, false, true, 16383);
            case 22:
                C3609db0 c3609db0 = (C3609db0) obj;
                String R2 = SK.R(c3609db0.c, ", ", null, null, null, 62);
                StringBuilder sb = new StringBuilder("Q: ");
                sb.append(c3609db0.a);
                sb.append("\n");
                return AbstractC5894mj.k(c3609db0.b, "\nSources: ", R2, sb);
            case 23:
                return ((VQ1) obj).c;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return Integer.valueOf(((TP1) obj).b);
            case 25:
                return Integer.valueOf(((TP1) obj).c.b());
            case 26:
                return Long.valueOf(((YP1) obj).b.c());
            case 27:
                return Integer.valueOf(((YP1) obj).a);
            case 28:
                return Long.valueOf(((YP1) obj).b.c());
            default:
                return Integer.valueOf(-((YP1) obj).a);
        }
    }
}
