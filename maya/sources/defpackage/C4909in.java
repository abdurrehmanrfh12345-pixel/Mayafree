package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;

/* renamed from: in, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4909in extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4909in(String str, int i) {
        super(2);
        this.O = i;
        this.P = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v22, types: [H30] */
    /* JADX WARN: Type inference failed for: r3v23, types: [java.util.Collection, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v26, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v23, types: [java.lang.Object] */
    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i;
        int i2;
        String str;
        boolean z;
        ?? r3;
        String str2;
        C3677ds1 a;
        boolean z2;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    AbstractC2020Tk2.b(this.P, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.T.y(), to, 0, 0, 65534);
                }
                return C0589Fq2.a;
            case 1:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(this.P, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to2, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 2:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(I90.g(this.P), to3), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to3, 0, 0, 65534);
                }
                return C0589Fq2.a;
            case 3:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to4.F()) {
                    to4.V();
                } else {
                    if (TX2.b(this.P, "block")) {
                        i = -1236168144;
                        i2 = R.string.toolsui_play_block_note;
                    } else {
                        i = -1236166415;
                        i2 = R.string.toolsui_play_remove_note;
                    }
                    AbstractC2020Tk2.b(AT0.f(to4, i, i2, to4, false), null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.J, to4, 0, 1572864, 65530);
                }
                return C0589Fq2.a;
            case 4:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC2020Tk2.b(this.P, null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.t, to5, 0, 1572864, 65530);
                }
                return C0589Fq2.a;
            case 5:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to6.F()) {
                    to6.V();
                } else {
                    Map map = WR0.a;
                    String str3 = this.P;
                    Integer num = (Integer) map.get(str3);
                    to6.b0(1326102541);
                    String g = num == null ? null : p13.g(num.intValue(), to6);
                    to6.r(false);
                    if (g == null) {
                        g = str3;
                    }
                    AbstractC2020Tk2.b(g, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 6:
                TO to7 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to7.F()) {
                    to7.V();
                } else {
                    AbstractC2020Tk2.b(this.P, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.T.v(), to7, 0, 0, 65534);
                }
                return C0589Fq2.a;
            case 7:
                TO to8 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to8.F()) {
                    to8.V();
                } else {
                    AbstractC2020Tk2.b(this.P, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to8, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 8:
                TO to9 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to9.F()) {
                    to9.V();
                } else {
                    AbstractC2020Tk2.b(p13.h(R.string.toolsui_num_for, new Object[]{this.P}, to9), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to9, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 9:
                ((Number) obj2).longValue();
                C6432os1 a2 = ((C6682ps1) obj).a(this.P);
                if (a2 == null || (str = a2.a) == null) {
                    str = "";
                }
                return new C1727Qp1(str, Boolean.FALSE);
            case 10:
                ((Number) obj2).longValue();
                return new C1727Qp1((C6432os1) ((C6682ps1) obj).a.get(this.P), Boolean.FALSE);
            case 11:
                C3928es1 c3928es1 = (C3928es1) obj;
                ((Number) obj2).longValue();
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                String str4 = this.P;
                if (AbstractC2396Xa2.p(str4)) {
                    z = false;
                } else {
                    LinkedHashSet linkedHashSet = c3928es1.b;
                    linkedHashSet.remove(str4);
                    linkedHashSet.add(str4);
                    while (linkedHashSet.size() > 200) {
                        linkedHashSet.remove(SK.J(linkedHashSet));
                    }
                    LinkedHashMap linkedHashMap = c3928es1.a;
                    for (Map.Entry entry : SK.q0(linkedHashMap.entrySet())) {
                        String str5 = (String) entry.getKey();
                        C3677ds1 c3677ds1 = (C3677ds1) entry.getValue();
                        if (TX2.b(c3677ds1.o, str4)) {
                            linkedHashMap.put(str5, C3677ds1.a(c3677ds1, null, null, 0, null, 0L, 0L, null, 0.0d, false, null, false, null, "", 16383));
                        }
                    }
                    z = true;
                }
                return new C1727Qp1(c0589Fq2, Boolean.valueOf(z));
            case 12:
                C3928es1 c3928es12 = (C3928es1) obj;
                ((Number) obj2).longValue();
                String str6 = this.P;
                if (AbstractC2396Xa2.p(str6) || c3928es12.b.contains(str6)) {
                    r3 = H30.N;
                } else {
                    r3 = new ArrayList();
                    LinkedHashMap linkedHashMap2 = c3928es12.a;
                    for (Map.Entry entry2 : SK.q0(linkedHashMap2.entrySet())) {
                        String str7 = (String) entry2.getKey();
                        C3677ds1 c3677ds12 = (C3677ds1) entry2.getValue();
                        if (TX2.b(c3677ds12.o, str6)) {
                            C3677ds1 a3 = C3677ds1.a(c3677ds12, null, null, 0, null, 0L, 0L, null, 0.0d, false, null, false, null, "", 16383);
                            linkedHashMap2.put(str7, a3);
                            r3.add(a3);
                        }
                    }
                }
                return new C1727Qp1(r3, Boolean.valueOf(!r3.isEmpty()));
            case TYPE_UINT32_VALUE:
                ((Number) obj2).longValue();
                return new C1727Qp1((C3677ds1) ((C3928es1) obj).a.get(this.P), Boolean.FALSE);
            case TYPE_ENUM_VALUE:
                long longValue = ((Number) obj2).longValue();
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                LinkedHashMap linkedHashMap3 = ((C3928es1) obj).a;
                String str8 = this.P;
                C3677ds1 c3677ds13 = (C3677ds1) linkedHashMap3.get(str8);
                if (c3677ds13 == null) {
                    z2 = false;
                } else {
                    if (c3677ds13.c.O) {
                        str2 = str8;
                        a = C3677ds1.a(c3677ds13, null, EnumC5932ms1.V, 0, null, 0L, longValue, null, 0.0d, false, null, true, null, null, 28539);
                    } else {
                        str2 = str8;
                        a = C3677ds1.a(c3677ds13, null, null, 0, null, 0L, 0L, null, 0.0d, false, null, true, null, null, 28671);
                    }
                    linkedHashMap3.put(str2, a);
                    z2 = true;
                }
                return new C1727Qp1(c0589Fq22, Boolean.valueOf(z2));
            case 15:
                C3928es1 c3928es13 = (C3928es1) obj;
                long longValue2 = ((Number) obj2).longValue();
                String str9 = this.P;
                StringBuilder sb = new StringBuilder(str9.length());
                String lowerCase = str9.toLowerCase(Locale.ROOT);
                int length = lowerCase.length();
                boolean z3 = false;
                for (int i3 = 0; i3 < length; i3++) {
                    char charAt = lowerCase.charAt(i3);
                    if (Character.isLetterOrDigit(charAt)) {
                        if (z3 && sb.length() > 0) {
                            sb.append(' ');
                        }
                        sb.append(charAt);
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                }
                String sb2 = sb.toString();
                if (sb2.length() != 0) {
                    Iterator it = c3928es13.a.values().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            ?? next = it.next();
                            C3677ds1 c3677ds14 = (C3677ds1) next;
                            if (c3677ds14.c.O && !c3677ds14.m && TX2.b(c3677ds14.n, sb2)) {
                                long j = longValue2 - c3677ds14.f;
                                r6 = (0 <= j && j < 600001) ? next : null;
                            }
                        }
                    }
                    r6 = r6;
                }
                return new C1727Qp1(r6, Boolean.FALSE);
            case 16:
                ((Number) obj2).longValue();
                C0589Fq2 c0589Fq23 = C0589Fq2.a;
                LinkedHashMap linkedHashMap4 = ((C3928es1) obj).a;
                String str10 = this.P;
                C3677ds1 c3677ds15 = (C3677ds1) linkedHashMap4.get(str10);
                boolean z4 = false;
                if (c3677ds15 != null) {
                    if (c3677ds15.c == EnumC5932ms1.Q) {
                        linkedHashMap4.put(str10, C3677ds1.a(c3677ds15, null, EnumC5932ms1.P, 0, null, 0L, 0L, null, 0.0d, false, null, false, null, null, 32763));
                        z4 = true;
                    }
                }
                return new C1727Qp1(c0589Fq23, Boolean.valueOf(z4));
            case TYPE_SINT32_VALUE:
                ((Number) obj2).longValue();
                boolean d = ((C3928es1) obj).d(this.P);
                return new C1727Qp1(Boolean.valueOf(d), Boolean.valueOf(d));
            case TYPE_SINT64_VALUE:
                TO to10 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to10.F()) {
                    to10.V();
                } else {
                    C1854Rv0 l = M03.l();
                    C1589Ph.a.a();
                    AbstractC0699Gs0.a(l, this.P, d.l(C9113zb1.b, 24), C1589Ph.c().q, to10, 384, 0);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                TO to11 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to11.F()) {
                    to11.V();
                } else {
                    AbstractC2020Tk2.b(p13.h(R.string.toolsui_play_report_block_q, new Object[]{this.P}, to11), null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.J, to11, 0, 1572864, 65530);
                }
                return C0589Fq2.a;
            case 20:
                TO to12 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to12.F()) {
                    to12.V();
                } else {
                    AbstractC2020Tk2.b(this.P, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to12, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 21:
                TO to13 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to13.F()) {
                    to13.V();
                } else {
                    AbstractC2020Tk2.b(this.P, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to13, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 22:
                TO to14 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to14.F()) {
                    to14.V();
                } else {
                    AbstractC2020Tk2.b(this.P, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to14, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 23:
                TO to15 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to15.F()) {
                    to15.V();
                } else {
                    AbstractC2020Tk2.b(this.P, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to15, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                TO to16 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to16.F()) {
                    to16.V();
                } else {
                    AbstractC2020Tk2.b(this.P, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.T.y(), to16, 0, 0, 65534);
                }
                return C0589Fq2.a;
            case 25:
                TO to17 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to17.F()) {
                    to17.V();
                } else {
                    C6655pl2 z5 = C1779Rc1.z();
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(this.P, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z5, to17, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case 26:
                TO to18 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to18.F()) {
                    to18.V();
                } else {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    C7547tL a4 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to18, 0);
                    int i4 = to18.P;
                    InterfaceC3431ct1 n = to18.n();
                    InterfaceC0216Cb1 h = CP0.h(to18, c9113zb1);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to18.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to18.f0();
                    if (to18.O) {
                        to18.m(c0995Jo0);
                    } else {
                        to18.o0();
                    }
                    YQ2.c(to18, JO.f, a4);
                    YQ2.c(to18, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to18.O || !TX2.b(to18.Q(), Integer.valueOf(i4))) {
                        AbstractC4244g8.n(i4, to18, i4, c6060nO);
                    }
                    YQ2.c(to18, JO.d, h);
                    C6655pl2 I = C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(this.P, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to18, 0, 0, 65530);
                    AbstractC8216w03.a(to18, d.f(c9113zb1, 4));
                    to18.r(true);
                }
                return C0589Fq2.a;
            case 27:
                TO to19 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to19.F()) {
                    to19.V();
                } else {
                    AbstractC2020Tk2.b(this.P, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to19, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 28:
                TO to20 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to20.F()) {
                    to20.V();
                } else {
                    AbstractC2020Tk2.b(this.P, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to20, 0, 0, 131070);
                }
                return C0589Fq2.a;
            default:
                TO to21 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to21.F()) {
                    to21.V();
                } else {
                    AbstractC2020Tk2.b(this.P, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.T.y(), to21, 0, 0, 65534);
                }
                return C0589Fq2.a;
        }
    }
}
