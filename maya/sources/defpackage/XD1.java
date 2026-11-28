package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class XD1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final XD1 P = new XD1(1, 0);
    public static final XD1 Q = new XD1(1, 1);
    public static final XD1 R = new XD1(1, 2);
    public static final XD1 S = new XD1(1, 3);
    public static final XD1 T = new XD1(1, 4);
    public static final XD1 U = new XD1(1, 5);
    public static final XD1 V = new XD1(1, 6);
    public static final XD1 W = new XD1(1, 7);
    public static final XD1 X = new XD1(1, 8);
    public static final XD1 Y = new XD1(1, 9);
    public static final XD1 Z = new XD1(1, 10);
    public static final XD1 a0 = new XD1(1, 11);
    public static final XD1 b0 = new XD1(1, 12);
    public static final XD1 c0 = new XD1(1, 13);
    public static final XD1 d0 = new XD1(1, 14);
    public static final XD1 e0 = new XD1(1, 15);
    public static final XD1 f0 = new XD1(1, 16);
    public static final XD1 g0 = new XD1(1, 17);
    public static final XD1 h0 = new XD1(1, 18);
    public static final XD1 i0 = new XD1(1, 19);
    public static final XD1 j0 = new XD1(1, 20);
    public static final XD1 k0 = new XD1(1, 21);
    public static final XD1 l0 = new XD1(1, 22);
    public static final XD1 m0 = new XD1(1, 23);
    public static final XD1 n0 = new XD1(1, 24);
    public static final XD1 o0 = new XD1(1, 25);
    public static final XD1 p0 = new XD1(1, 26);
    public static final XD1 q0 = new XD1(1, 27);
    public static final XD1 r0 = new XD1(1, 28);
    public static final XD1 s0 = new XD1(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ XD1(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        List list = null;
        r7 = null;
        C3400cl2 c3400cl2 = null;
        r7 = null;
        VI0 vi0 = null;
        r7 = null;
        WI0 wi0 = null;
        r7 = null;
        C5433ks2 c5433ks2 = null;
        r7 = null;
        C1744Qt2 c1744Qt2 = null;
        r7 = null;
        C7494t72 c7494t72 = null;
        r7 = null;
        C2351Wp1 c2351Wp1 = null;
        list = null;
        int i = 0;
        switch (this.O) {
            case 0:
                int intValue = ((Number) obj).intValue();
                int i2 = intValue & 7;
                int i3 = intValue >> 3;
                int i4 = new int[]{18, 26, 8, -6, -6, 8, 26, 18}[i2];
                if (i3 != 0) {
                    i4 = i3 != 1 ? (-24) - (i3 * 10) : (i4 / 2) - 12;
                }
                return Integer.valueOf(i4);
            case 1:
                int intValue2 = ((Number) obj).intValue();
                int i5 = intValue2 >> 3;
                int i6 = intValue2 & 7;
                if (i5 != 0 && i5 != 7) {
                    i = (new int[]{0, 0, 4, 8, 16, 28, 50, 0}[i5] + ((3 > i6 || i6 >= 5 || 2 > i5 || i5 >= 5) ? (2 > i6 || i6 >= 6 || 2 > i5 || i5 >= 5) ? 0 : 5 : 14)) - ((3 > i6 || i6 >= 5 || i5 != 1) ? 0 : 6);
                }
                return Integer.valueOf(i);
            case 2:
                int intValue3 = ((Number) obj).intValue();
                int i7 = intValue3 & 7;
                return Integer.valueOf(((intValue3 >> 3) != 6 ? 0 : 18) + ((3 > i7 || i7 >= 5) ? (i7 == 0 || i7 == 7) ? -4 : 0 : 6));
            case 3:
                return Boolean.FALSE;
            case 4:
                return "- ".concat((String) obj);
            case 5:
                return ((EnumC7197rw1) obj).O;
            case 6:
                return ((EnumC7197rw1) obj).O;
            case 7:
                return AbstractC1815Rl1.g("'", ((C4780iG1) SK.S(AbstractC4590hV2.g((EnumC7197rw1) obj))).c, "'");
            case 8:
                return AbstractC3587dV2.b((AbstractC7990v62) obj);
            case 9:
                return ((O71) obj).b;
            case 10:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case 11:
                new JSONObject((String) obj);
                return Boolean.TRUE;
            case 12:
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() + "=" + entry.getValue();
            case TYPE_UINT32_VALUE:
                DJ1 dj1 = (DJ1) obj;
                StringBuilder sb = new StringBuilder();
                sb.append(dj1.b);
                sb.append(" (");
                return AbstractC6454oy.g(sb, dj1.c, ")");
            case TYPE_ENUM_VALUE:
                C3609db0 c3609db0 = (C3609db0) obj;
                return AbstractC5894mj.k(c3609db0.a, ": ", AbstractC1564Pa2.p0(300, c3609db0.b), new StringBuilder("- "));
            case 15:
                C3609db0 c3609db02 = (C3609db0) obj;
                String R2 = SK.R(c3609db02.c, ", ", null, null, null, 62);
                StringBuilder sb2 = new StringBuilder("## ");
                sb2.append(c3609db02.a);
                sb2.append("\n");
                return AbstractC5894mj.k(c3609db02.b, "\nSources: ", R2, sb2);
            case 16:
                return ((VQ1) obj).c;
            case TYPE_SINT32_VALUE:
                String str = (String) obj;
                StringBuilder sb3 = new StringBuilder();
                while (i < str.length()) {
                    char m = JX2.m(str.charAt(i));
                    int i8 = i;
                    while (i8 < str.length() && JX2.m(str.charAt(i8)) == m) {
                        i8++;
                    }
                    if (m == '.' || m == '_' || m == '-') {
                        sb3.append((CharSequence) str, i, i8);
                    } else {
                        sb3.append(m);
                        sb3.append(i8 - i);
                    }
                    i = i8;
                }
                return AbstractC1564Pa2.p0(24, sb3.toString());
            case TYPE_SINT64_VALUE:
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return ((R31) obj).b;
            case 20:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case 21:
                return "- " + ((R31) obj).b;
            case 22:
                R31 r31 = (R31) obj;
                return AbstractC6454oy.g(new StringBuilder("- "), r31.b, !r31.c ? "  (abhi OFF hai)" : "");
            case 23:
                return new C3554dN1((Map) obj);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return obj;
            case 25:
                List list2 = (List) obj;
                Object obj2 = list2.get(1);
                C4275gF2 c4275gF2 = AbstractC9057zN1.a;
                Boolean bool = Boolean.FALSE;
                List list3 = (TX2.b(obj2, bool) || obj2 == null) ? null : (List) ((InterfaceC0543Ff0) c4275gF2.P).l(obj2);
                Object obj3 = list2.get(2);
                List list4 = (TX2.b(obj3, bool) || obj3 == null) ? null : (List) ((InterfaceC0543Ff0) c4275gF2.P).l(obj3);
                Object obj4 = list2.get(0);
                String str2 = obj4 != null ? (String) obj4 : null;
                if (list3 == null || list3.isEmpty()) {
                    list3 = null;
                }
                if (list4 == null || list4.isEmpty()) {
                    list4 = null;
                }
                Object obj5 = list2.get(3);
                if (!TX2.b(obj5, bool) && obj5 != null) {
                    list = (List) ((InterfaceC0543Ff0) c4275gF2.P).l(obj5);
                }
                return new C9119zd(str2, list3, list4, list);
            case 26:
                List list5 = (List) obj;
                ArrayList arrayList = new ArrayList(list5.size());
                int size = list5.size();
                while (i < size) {
                    Object obj6 = list5.get(i);
                    arrayList.add((TX2.b(obj6, Boolean.FALSE) || obj6 == null) ? null : (C8869yd) ((InterfaceC0543Ff0) AbstractC9057zN1.b.P).l(obj6));
                    i++;
                }
                return arrayList;
            case 27:
                List list6 = (List) obj;
                Object obj7 = list6.get(0);
                EnumC0222Cd enumC0222Cd = obj7 != null ? (EnumC0222Cd) obj7 : null;
                Object obj8 = list6.get(2);
                int intValue4 = (obj8 != null ? (Integer) obj8 : null).intValue();
                Object obj9 = list6.get(3);
                int intValue5 = (obj9 != null ? (Integer) obj9 : null).intValue();
                Object obj10 = list6.get(4);
                String str3 = obj10 != null ? (String) obj10 : null;
                switch (enumC0222Cd.ordinal()) {
                    case 0:
                        Object obj11 = list6.get(1);
                        C4275gF2 c4275gF22 = AbstractC9057zN1.g;
                        if (!TX2.b(obj11, Boolean.FALSE) && obj11 != null) {
                            c2351Wp1 = (C2351Wp1) ((InterfaceC0543Ff0) c4275gF22.P).l(obj11);
                        }
                        return new C8869yd(c2351Wp1, intValue4, intValue5, str3);
                    case 1:
                        Object obj12 = list6.get(1);
                        C4275gF2 c4275gF23 = AbstractC9057zN1.h;
                        if (!TX2.b(obj12, Boolean.FALSE) && obj12 != null) {
                            c7494t72 = (C7494t72) ((InterfaceC0543Ff0) c4275gF23.P).l(obj12);
                        }
                        return new C8869yd(c7494t72, intValue4, intValue5, str3);
                    case 2:
                        Object obj13 = list6.get(1);
                        C4275gF2 c4275gF24 = AbstractC9057zN1.c;
                        if (!TX2.b(obj13, Boolean.FALSE) && obj13 != null) {
                            c1744Qt2 = (C1744Qt2) ((InterfaceC0543Ff0) c4275gF24.P).l(obj13);
                        }
                        return new C8869yd(c1744Qt2, intValue4, intValue5, str3);
                    case 3:
                        Object obj14 = list6.get(1);
                        C4275gF2 c4275gF25 = AbstractC9057zN1.d;
                        if (!TX2.b(obj14, Boolean.FALSE) && obj14 != null) {
                            c5433ks2 = (C5433ks2) ((InterfaceC0543Ff0) c4275gF25.P).l(obj14);
                        }
                        return new C8869yd(c5433ks2, intValue4, intValue5, str3);
                    case 4:
                        Object obj15 = list6.get(1);
                        C4275gF2 c4275gF26 = AbstractC9057zN1.e;
                        if (!TX2.b(obj15, Boolean.FALSE) && obj15 != null) {
                            wi0 = (WI0) ((InterfaceC0543Ff0) c4275gF26.P).l(obj15);
                        }
                        return new C8869yd(wi0, intValue4, intValue5, str3);
                    case 5:
                        Object obj16 = list6.get(1);
                        C4275gF2 c4275gF27 = AbstractC9057zN1.f;
                        if (!TX2.b(obj16, Boolean.FALSE) && obj16 != null) {
                            vi0 = (VI0) ((InterfaceC0543Ff0) c4275gF27.P).l(obj16);
                        }
                        return new C8869yd(vi0, intValue4, intValue5, str3);
                    case 6:
                        Object obj17 = list6.get(1);
                        return new C8869yd(obj17 != null ? (String) obj17 : null, intValue4, intValue5, str3);
                    default:
                        throw new RuntimeException();
                }
            case 28:
                return new C8663xo(((Float) obj).floatValue());
            default:
                List list7 = (List) obj;
                Object obj18 = list7.get(0);
                String str4 = obj18 != null ? (String) obj18 : null;
                Object obj19 = list7.get(1);
                C4275gF2 c4275gF28 = AbstractC9057zN1.i;
                if (!TX2.b(obj19, Boolean.FALSE) && obj19 != null) {
                    c3400cl2 = (C3400cl2) ((InterfaceC0543Ff0) c4275gF28.P).l(obj19);
                }
                return new VI0(str4, c3400cl2);
        }
    }
}
