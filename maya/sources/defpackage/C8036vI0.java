package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: vI0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8036vI0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8036vI0(I i, C1476Oe2 c1476Oe2) {
        super(1);
        this.O = 27;
        C6060nO c6060nO = C6060nO.m0;
        this.P = i;
        this.Q = c1476Oe2;
        this.R = c6060nO;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v24, types: [java.lang.CharSequence, java.lang.String] */
    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str;
        ?? r5;
        C0589Fq2 c0589Fq2;
        C0589Fq2 c0589Fq22;
        int i = 15;
        int i2 = -1;
        int i3 = 2;
        int i4 = 4;
        int i5 = 3;
        int i6 = 0;
        switch (this.O) {
            case 0:
                C2916aq c2916aq = new C2916aq(i3, (EnumC5787mI0) this.Q, (InterfaceC1367Nd1) ((J92) this.R));
                InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) this.P;
                interfaceC9036zI0.f().a(c2916aq);
                return new C4215g1(interfaceC9036zI0, c2916aq, 4);
            case 1:
                double doubleValue = ((Number) obj).doubleValue();
                C4757iA2 c4757iA2 = (C4757iA2) this.Q;
                String str2 = c4757iA2.a;
                Double valueOf = Double.valueOf(doubleValue);
                U42 u42 = (U42) ((Map) this.R).get(c4757iA2.a);
                ((InterfaceC1167Lf0) this.P).q(str2, c4757iA2.b, valueOf, u42 != null ? Double.valueOf(u42.d) : null);
                return C0589Fq2.a;
            case 2:
                ((InterfaceC1367Nd1) this.Q).setValue(null);
                KX2.d((InterfaceC7329sT) this.P, null, 0, new AR0((C1221Lt) this.R, (C8683xt) obj, null), 3);
                return C0589Fq2.a;
            case 3:
                KX2.d((InterfaceC7329sT) this.P, null, 0, new QR0((C3572dS) this.Q, (C7571tR) obj, (Context) this.R, null), 3);
                return C0589Fq2.a;
            case 4:
                C2916aq c2916aq2 = new C2916aq(i5, (InterfaceC7329sT) this.Q, (C5888mh1) this.R);
                InterfaceC9036zI0 interfaceC9036zI02 = (InterfaceC9036zI0) this.P;
                interfaceC9036zI02.f().a(c2916aq2);
                return new C4215g1(interfaceC9036zI02, c2916aq2, 5);
            case 5:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                R31 r31 = (R31) this.Q;
                CM1.f((CM1) this.P, r31.a, null, bool, 2);
                C6986r52 c6986r52 = (C6986r52) this.R;
                ListIterator listIterator = c6986r52.listIterator();
                while (true) {
                    C7910un0 c7910un0 = (C7910un0) listIterator;
                    if (c7910un0.hasNext()) {
                        if (((R31) c7910un0.next()).a == r31.a) {
                            i2 = i6;
                        } else {
                            i6++;
                        }
                    }
                }
                if (i2 >= 0) {
                    c6986r52.set(i2, R31.a((R31) c6986r52.get(i2), 0L, null, booleanValue, 11));
                }
                return C0589Fq2.a;
            case 6:
                String str3 = (String) obj;
                R31 a = ((CM1) this.P).a(str3);
                C80 c80 = new C80(20, str3, a);
                C6986r52 c6986r522 = (C6986r52) this.Q;
                YK.y(c6986r522, c80);
                c6986r522.add(a);
                ((InterfaceC1367Nd1) this.R).setValue(Boolean.FALSE);
                return C0589Fq2.a;
            case 7:
                List list = (List) this.P;
                ((C9024zF0) obj).p(list.size(), new MR0(i5, list), new MR0(i4, list), new C5802mM(new C9179zs(list, (Set) this.Q, (L7) ((InterfaceC0959Jf0) this.R), i3), true, -632812321));
                return C0589Fq2.a;
            case 8:
                float floatValue = ((Number) obj).floatValue();
                IY1 iy1 = (IY1) this.Q;
                KX2.d((InterfaceC7329sT) this.P, null, 0, new C4111fb1(iy1, floatValue, null), 3).V(new C3860eb1(iy1, (InterfaceC0439Ef0) this.R, 1));
                return C0589Fq2.a;
            case 9:
                SR1 sr1 = (SR1) obj;
                int length = sr1.f.a.a.N.length();
                ((C2403Xc1) this.P).getClass();
                C2403Xc1.n((C7871ud1) this.Q, (WR1) this.R, sr1, 0, length);
                return C0589Fq2.a;
            case 10:
                C6332oT1 c6332oT1 = (C6332oT1) obj;
                WA0[] wa0Arr = AbstractC9081zT1.a;
                AT1 at1 = C8581xT1.d;
                WA0 wa0 = AbstractC9081zT1.a[2];
                at1.a(c6332oT1, (String) this.P);
                C5218k10 c5218k10 = (C5218k10) this.Q;
                if (c5218k10.c()) {
                    c6332oT1.f(AbstractC6082nT1.t, new I0(null, new C5585lU0(c5218k10, (AS) ((InterfaceC7329sT) this.R))));
                }
                return C0589Fq2.a;
            case 11:
                AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
                C8891yi1 c8891yi1 = (C8891yi1) this.P;
                boolean z = c8891yi1.c0;
                AbstractC8693xv1 abstractC8693xv1 = (AbstractC8693xv1) this.Q;
                K61 k61 = (K61) this.R;
                if (z) {
                    AbstractC8443wv1.f(abstractC8443wv1, abstractC8693xv1, k61.T(c8891yi1.a0), k61.T(c8891yi1.b0));
                } else {
                    AbstractC8443wv1.d(abstractC8443wv1, abstractC8693xv1, k61.T(c8891yi1.a0), k61.T(c8891yi1.b0));
                }
                return C0589Fq2.a;
            case 12:
                AbstractC8443wv1 abstractC8443wv12 = (AbstractC8443wv1) obj;
                C0036Ai1 c0036Ai1 = (C0036Ai1) this.P;
                long j = ((C8454wy0) c0036Ai1.a0.l((K61) this.Q)).a;
                if (c0036Ai1.b0) {
                    AbstractC8443wv1.g(abstractC8443wv12, (AbstractC8693xv1) this.R, (int) (j >> 32), (int) (j & 4294967295L));
                } else {
                    AbstractC8443wv1.i(abstractC8443wv12, (AbstractC8693xv1) this.R, (int) (j >> 32), (int) (j & 4294967295L), null, 12);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TL a2 = UO2.a((InterfaceC0543Ff0) this.P, this.Q, null);
                if (a2 != null) {
                    AbstractC5565lP0.c((InterfaceC5580lT) this.R, a2);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                List list2 = (List) this.P;
                ((C9024zF0) obj).p(list2.size(), new MR0(10, list2), new MR0(11, list2), new C5802mM(new C9179zs(list2, (EnumC0587Fq0) this.Q, (InterfaceC0543Ff0) this.R, i5), true, -632812321));
                return C0589Fq2.a;
            case 15:
                List list3 = (List) this.P;
                ((C9024zF0) obj).p(list3.size(), new MR0(14, list3), new MR0(i, list3), new C5802mM(new C9179zs(list3, (EnumC1719Qn1) this.Q, (F3) ((InterfaceC0543Ff0) this.R), i4), true, -632812321));
                return C0589Fq2.a;
            case 16:
                AbstractC8443wv1 abstractC8443wv13 = (AbstractC8443wv1) obj;
                C8419wp1 c8419wp1 = (C8419wp1) this.P;
                boolean z2 = c8419wp1.e0;
                AbstractC8693xv1 abstractC8693xv12 = (AbstractC8693xv1) this.Q;
                K61 k612 = (K61) this.R;
                if (z2) {
                    AbstractC8443wv1.f(abstractC8443wv13, abstractC8693xv12, k612.T(c8419wp1.a0), k612.T(c8419wp1.b0));
                } else {
                    AbstractC8443wv1.d(abstractC8443wv13, abstractC8693xv12, k612.T(c8419wp1.a0), k612.T(c8419wp1.b0));
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                C0168Bp1 c0168Bp1 = (C0168Bp1) this.R;
                InterfaceC8669xp1 interfaceC8669xp1 = c0168Bp1.a0;
                K61 k613 = (K61) this.Q;
                AbstractC8443wv1.d((AbstractC8443wv1) obj, (AbstractC8693xv1) this.P, k613.T(interfaceC8669xp1.a(k613.getLayoutDirection())), k613.T(c0168Bp1.a0.d()));
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    KX2.d((InterfaceC7329sT) this.P, null, 0, new C8681xs1((Context) this.Q, (C1631Pr1) this.R, uri, null), 3);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C7450sx0 c7450sx0 = new C7450sx0((RG) this.R, 24);
                C8190vu2 c8190vu2 = (C8190vu2) this.P;
                c8190vu2.setOnOneShotFinished(c7450sx0);
                c8190vu2.setOnFailed((InterfaceC0439Ef0) this.Q);
                c8190vu2.setOnFirstClipStarted(C6864qb1.f0);
                return new O2(c8190vu2, 13);
            case 20:
                C2916aq c2916aq3 = new C2916aq((C8190vu2) this.Q, (InterfaceC1367Nd1) this.R);
                InterfaceC9036zI0 interfaceC9036zI03 = (InterfaceC9036zI0) this.P;
                interfaceC9036zI03.f().a(c2916aq3);
                return new C4215g1(interfaceC9036zI03, c2916aq3, 7);
            case 21:
                int intValue = ((Number) obj).intValue();
                List list4 = C2954az1.a;
                return C2954az1.v("report", intValue, (String) this.P, new C1727Qp1("where", (String) this.Q), new C1727Qp1("room", (String) this.R));
            case 22:
                int intValue2 = ((Number) obj).intValue();
                List list5 = C2954az1.a;
                String str4 = ((C5756mA1) this.P).a;
                String str5 = (String) this.Q;
                if (str5.equals("carrom")) {
                    Set set = AbstractC5003jA.a;
                    str = new JSONObject().put("physics", 1).toString();
                } else {
                    str = "{}";
                }
                return C2954az1.p("invite.send", intValue2, new C1727Qp1("to", str4), new C1727Qp1("game", str5), new C1727Qp1("options", C2954az1.j(str)), new C1727Qp1("room", (String) this.R));
            case 23:
                C3577dT0 c3577dT0 = (C3577dT0) obj;
                String obj2 = AbstractC1564Pa2.s0((String) ((C3076bT0) c3577dT0.a()).get(1)).toString();
                String d = AbstractC8791yJ1.d(obj2);
                String str6 = (String) ((Map) this.P).get(d);
                if (str6 == null || str6.length() <= 0) {
                    str6 = null;
                }
                EnumC8291wJ1 a3 = AbstractC8791yJ1.a(obj2);
                if (a3 != null && (r5 = (String) ((Map) this.R).get(a3)) != 0 && (!AbstractC2396Xa2.p(r5))) {
                    r8 = r5;
                }
                if (str6 != null) {
                    return str6;
                }
                if (r8 != null) {
                    return r8;
                }
                ((LinkedHashMap) this.Q).putIfAbsent(d, obj2);
                return c3577dT0.a.group();
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C3554dN1 c3554dN1 = (C3554dN1) this.P;
                LinkedHashMap linkedHashMap = c3554dN1.b;
                Object obj3 = this.Q;
                if (!(!linkedHashMap.containsKey(obj3))) {
                    throw new IllegalArgumentException(("Key " + obj3 + " was used multiple times ").toString());
                }
                c3554dN1.a.remove(obj3);
                LinkedHashMap linkedHashMap2 = c3554dN1.b;
                C3303cN1 c3303cN1 = (C3303cN1) this.R;
                linkedHashMap2.put(obj3, c3303cN1);
                return new C8967z1(c3303cN1, c3554dN1, obj3, i5);
            case 25:
                Boolean bool2 = (Boolean) obj;
                boolean booleanValue2 = bool2.booleanValue();
                ((InterfaceC1367Nd1) this.R).setValue(bool2);
                ((C6719q10) this.P).b(booleanValue2);
                AbstractC5297kK2.d((Context) this.Q);
                return C0589Fq2.a;
            case 26:
                Object obj4 = ((Map) obj).get("android.permission.RECORD_AUDIO");
                Boolean bool3 = Boolean.FALSE;
                if (TX2.b(obj4, bool3)) {
                    ((InterfaceC1367Nd1) this.P).setValue(Boolean.TRUE);
                }
                ((InterfaceC1367Nd1) this.Q).setValue(bool3);
                AbstractC4244g8.o(1, (C2663Zp1) this.R);
                return C0589Fq2.a;
            case 27:
                Throwable th = (Throwable) obj;
                ((InterfaceC0543Ff0) this.P).l(th);
                C1476Oe2 c1476Oe2 = (C1476Oe2) this.Q;
                ((C4181ft) c1476Oe2.Q).h(th, false);
                do {
                    Object a4 = C9011zC.a(((C4181ft) c1476Oe2.Q).n());
                    c0589Fq2 = C0589Fq2.a;
                    if (a4 != null) {
                        ((InterfaceC0959Jf0) this.R).j(a4, th);
                        c0589Fq22 = c0589Fq2;
                    } else {
                        c0589Fq22 = null;
                    }
                } while (c0589Fq22 != null);
                return c0589Fq2;
            case 28:
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.put("name", (String) this.P);
                jSONObject.put("entry", (String) this.Q);
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry entry : ((Map) this.R).entrySet()) {
                    jSONObject2.put((String) entry.getKey(), (String) entry.getValue());
                }
                jSONObject.put("files", jSONObject2);
                return C0589Fq2.a;
            default:
                boolean booleanValue3 = ((Boolean) obj).booleanValue();
                B02 b02 = (B02) this.P;
                String str7 = ((C6965r02) this.Q).a;
                synchronized (b02.e) {
                    List g = b02.g();
                    Iterator it = g.iterator();
                    int i7 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            if (AbstractC2396Xa2.o(((C6965r02) it.next()).a, AbstractC1564Pa2.s0(str7).toString())) {
                                i2 = i7;
                            } else {
                                i7++;
                            }
                        }
                    }
                    if (i2 >= 0) {
                        if (booleanValue3) {
                            if (!g.isEmpty()) {
                                Iterator it2 = g.iterator();
                                while (it2.hasNext()) {
                                    if (((C6965r02) it2.next()).f && (i6 = i6 + 1) < 0) {
                                        TK.r();
                                        throw null;
                                    }
                                }
                            }
                            if (i6 >= 15) {
                            }
                        }
                        C6965r02 c6965r02 = (C6965r02) g.get(i2);
                        g.set(i2, new C6965r02(c6965r02.a, c6965r02.b, c6965r02.c, c6965r02.d, c6965r02.e, booleanValue3));
                        b02.j(g);
                    }
                }
                ((InterfaceC1367Nd1) this.R).setValue(((B02) this.P).a());
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8036vI0(Object obj, Object obj2, Object obj3, int i) {
        super(1);
        this.O = i;
        this.P = obj;
        this.Q = obj2;
        this.R = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8036vI0(String str, String str2) {
        super(1);
        this.O = 21;
        this.P = str;
        this.Q = "dm";
        this.R = str2;
    }
}
