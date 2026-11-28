package defpackage;

import android.graphics.Matrix;
import android.view.View;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.List;

/* renamed from: yN1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8807yN1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public static final C8807yN1 P = new C8807yN1(2, 0);
    public static final C8807yN1 Q = new C8807yN1(2, 1);
    public static final C8807yN1 R = new C8807yN1(2, 2);
    public static final C8807yN1 S = new C8807yN1(2, 3);
    public static final C8807yN1 T = new C8807yN1(2, 4);
    public static final C8807yN1 U = new C8807yN1(2, 5);
    public static final C8807yN1 V = new C8807yN1(2, 6);
    public static final C8807yN1 W = new C8807yN1(2, 7);
    public static final C8807yN1 X = new C8807yN1(2, 8);
    public static final C8807yN1 Y = new C8807yN1(2, 9);
    public static final C8807yN1 Z = new C8807yN1(2, 10);
    public static final C8807yN1 a0 = new C8807yN1(2, 11);
    public static final C8807yN1 b0 = new C8807yN1(2, 12);
    public static final C8807yN1 c0 = new C8807yN1(2, 13);
    public static final C8807yN1 d0 = new C8807yN1(2, 14);
    public static final C8807yN1 e0 = new C8807yN1(2, 15);
    public static final C8807yN1 f0 = new C8807yN1(2, 16);
    public static final C8807yN1 g0 = new C8807yN1(2, 17);
    public static final C8807yN1 h0 = new C8807yN1(2, 18);
    public static final C8807yN1 i0 = new C8807yN1(2, 19);
    public static final C8807yN1 j0 = new C8807yN1(2, 20);
    public static final C8807yN1 k0 = new C8807yN1(2, 21);
    public static final C8807yN1 l0 = new C8807yN1(2, 22);
    public static final C8807yN1 m0 = new C8807yN1(2, 23);
    public static final C8807yN1 n0 = new C8807yN1(2, 24);
    public static final C8807yN1 o0 = new C8807yN1(2, 25);
    public static final C8807yN1 p0 = new C8807yN1(2, 26);
    public static final C8807yN1 q0 = new C8807yN1(2, 27);
    public static final C8807yN1 r0 = new C8807yN1(2, 28);
    public static final C8807yN1 s0 = new C8807yN1(2, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8807yN1(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        String str;
        InterfaceC0751Hf0 interfaceC0751Hf0;
        switch (this.O) {
            case 0:
                C2802aN1 c2802aN1 = (C2802aN1) obj;
                C4601hY1 c4601hY1 = (C4601hY1) obj2;
                return TK.i(AbstractC9057zN1.a(new ZK(c4601hY1.a), AbstractC9057zN1.p, c2802aN1), AbstractC9057zN1.a(new C7891ui1(c4601hY1.b), AbstractC9057zN1.r, c2802aN1), Float.valueOf(c4601hY1.c));
            case 1:
                C2802aN1 c2802aN12 = (C2802aN1) obj;
                C7494t72 c7494t72 = (C7494t72) obj2;
                ZK zk = new ZK(c7494t72.a.a());
                C8557xN1 c8557xN1 = AbstractC9057zN1.p;
                Object a = AbstractC9057zN1.a(zk, c8557xN1, c2802aN12);
                C7404sl2 c7404sl2 = new C7404sl2(c7494t72.b);
                C8557xN1 c8557xN12 = AbstractC9057zN1.q;
                Object a2 = AbstractC9057zN1.a(c7404sl2, c8557xN12, c2802aN12);
                C3370ce0 c3370ce0 = C3370ce0.O;
                Object a3 = AbstractC9057zN1.a(c7494t72.c, AbstractC9057zN1.m, c2802aN12);
                Object a4 = AbstractC9057zN1.a(new C7404sl2(c7494t72.h), c8557xN12, c2802aN12);
                Object a5 = AbstractC9057zN1.a(c7494t72.i, AbstractC9057zN1.n, c2802aN12);
                Object a6 = AbstractC9057zN1.a(c7494t72.j, AbstractC9057zN1.k, c2802aN12);
                C8298wL0 c8298wL0 = C8298wL0.P;
                Object a7 = AbstractC9057zN1.a(c7494t72.k, AbstractC9057zN1.s, c2802aN12);
                Object a8 = AbstractC9057zN1.a(new ZK(c7494t72.l), c8557xN1, c2802aN12);
                Object a9 = AbstractC9057zN1.a(c7494t72.m, AbstractC9057zN1.j, c2802aN12);
                C4601hY1 c4601hY12 = C4601hY1.d;
                return TK.i(a, a2, a3, c7494t72.d, c7494t72.e, -1, c7494t72.g, a4, a5, a6, a7, a8, a9, AbstractC9057zN1.a(c7494t72.n, AbstractC9057zN1.o, c2802aN12));
            case 2:
                return Integer.valueOf(((C2224Vj2) obj2).a);
            case 3:
                C1085Kk2 c1085Kk2 = (C1085Kk2) obj2;
                return TK.i(Float.valueOf(c1085Kk2.a), Float.valueOf(c1085Kk2.b));
            case 4:
                C2802aN1 c2802aN13 = (C2802aN1) obj;
                C1189Lk2 c1189Lk2 = (C1189Lk2) obj2;
                C7404sl2 c7404sl22 = new C7404sl2(c1189Lk2.a);
                C8557xN1 c8557xN13 = AbstractC9057zN1.q;
                return TK.i(AbstractC9057zN1.a(c7404sl22, c8557xN13, c2802aN13), AbstractC9057zN1.a(new C7404sl2(c1189Lk2.b), c8557xN13, c2802aN13));
            case 5:
                C2802aN1 c2802aN14 = (C2802aN1) obj;
                C3400cl2 c3400cl2 = (C3400cl2) obj2;
                C7494t72 c7494t722 = c3400cl2.a;
                C4275gF2 c4275gF2 = AbstractC9057zN1.h;
                return TK.i(AbstractC9057zN1.a(c7494t722, c4275gF2, c2802aN14), AbstractC9057zN1.a(c3400cl2.b, c4275gF2, c2802aN14), AbstractC9057zN1.a(c3400cl2.c, c4275gF2, c2802aN14), AbstractC9057zN1.a(c3400cl2.d, c4275gF2, c2802aN14));
            case 6:
                long j = ((C4904il2) obj2).a;
                int i = C4904il2.c;
                Integer valueOf = Integer.valueOf((int) (j >> 32));
                C4275gF2 c4275gF22 = AbstractC9057zN1.a;
                return TK.i(valueOf, Integer.valueOf((int) (j & 4294967295L)));
            case 7:
                long j2 = ((C7404sl2) obj2).a;
                if (C7404sl2.a(j2, C7404sl2.c)) {
                    return Boolean.FALSE;
                }
                Float valueOf2 = Float.valueOf(C7404sl2.c(j2));
                C4275gF2 c4275gF23 = AbstractC9057zN1.a;
                return TK.i(valueOf2, new C7654tl2(C7404sl2.b(j2)));
            case 8:
                String str2 = ((C5433ks2) obj2).a;
                C4275gF2 c4275gF24 = AbstractC9057zN1.a;
                return str2;
            case 9:
                String str3 = ((C1744Qt2) obj2).a;
                C4275gF2 c4275gF25 = AbstractC9057zN1.a;
                return str3;
            case 10:
                return Integer.valueOf(((C3816eQ1) obj2).g());
            case 11:
                return Long.valueOf(((DS1) obj2).d.get());
            case 12:
                List list = (List) obj;
                List list2 = (List) obj2;
                if (list == null) {
                    return list2;
                }
                ArrayList arrayList = new ArrayList(list);
                arrayList.addAll(list2);
                return arrayList;
            case TYPE_UINT32_VALUE:
                return (C0589Fq2) obj;
            case TYPE_ENUM_VALUE:
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            case 15:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case 16:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case TYPE_SINT32_VALUE:
                JL1 jl1 = (JL1) obj;
                int i2 = ((JL1) obj2).a;
                return jl1;
            case TYPE_SINT64_VALUE:
                return (String) obj;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                List list3 = (List) obj;
                List list4 = (List) obj2;
                if (list3 == null) {
                    return list4;
                }
                ArrayList arrayList2 = new ArrayList(list3);
                arrayList2.addAll(list4);
                return arrayList2;
            case 20:
                Float f = (Float) obj;
                ((Number) obj2).floatValue();
                return f;
            case 21:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 22:
                I0 i02 = (I0) obj;
                I0 i03 = (I0) obj2;
                if (i02 == null || (str = i02.a) == null) {
                    str = i03.a;
                }
                if (i02 == null || (interfaceC0751Hf0 = i02.b) == null) {
                    interfaceC0751Hf0 = i03.b;
                }
                return new I0(str, interfaceC0751Hf0);
            case 23:
                return obj == null ? obj2 : obj;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return (JY1) ((C3419cq1) ((IY1) obj2).c.g).getValue();
            case 25:
                C8400wk2 c8400wk2 = (C8400wk2) obj2;
                return TK.m(Float.valueOf(c8400wk2.a.h()), Boolean.valueOf(((EnumC2135Un1) c8400wk2.e.getValue()) == EnumC2135Un1.N));
            case 26:
                InterfaceC5079jT interfaceC5079jT = (InterfaceC5079jT) obj2;
                if (!(interfaceC5079jT instanceof InterfaceC0361Dl2)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int intValue = num != null ? num.intValue() : 1;
                return intValue == 0 ? interfaceC5079jT : Integer.valueOf(intValue + 1);
            case 27:
                InterfaceC0361Dl2 interfaceC0361Dl2 = (InterfaceC0361Dl2) obj;
                InterfaceC5079jT interfaceC5079jT2 = (InterfaceC5079jT) obj2;
                if (interfaceC0361Dl2 != null) {
                    return interfaceC0361Dl2;
                }
                return interfaceC5079jT2 instanceof InterfaceC0361Dl2 ? (InterfaceC0361Dl2) interfaceC5079jT2 : null;
            case 28:
                return (C0777Hl2) obj;
            default:
                ((Matrix) obj2).set(((View) obj).getMatrix());
                return C0589Fq2.a;
        }
    }
}
