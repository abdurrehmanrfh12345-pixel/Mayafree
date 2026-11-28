package defpackage;

import android.graphics.Matrix;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class MF0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public static final MF0 P = new MF0(2, 0);
    public static final MF0 Q = new MF0(2, 1);
    public static final MF0 R = new MF0(2, 2);
    public static final MF0 S = new MF0(2, 3);
    public static final MF0 T = new MF0(2, 4);
    public static final MF0 U = new MF0(2, 5);
    public static final MF0 V = new MF0(2, 6);
    public static final MF0 W = new MF0(2, 7);
    public static final MF0 X = new MF0(2, 8);
    public static final MF0 Y = new MF0(2, 9);
    public static final MF0 Z = new MF0(2, 10);
    public static final MF0 a0 = new MF0(2, 11);
    public static final MF0 b0 = new MF0(2, 12);
    public static final MF0 c0 = new MF0(2, 13);
    public static final MF0 d0 = new MF0(2, 14);
    public static final MF0 e0 = new MF0(2, 15);
    public static final MF0 f0 = new MF0(2, 16);
    public static final MF0 g0 = new MF0(2, 17);
    public static final MF0 h0 = new MF0(2, 18);
    public static final MF0 i0 = new MF0(2, 19);
    public static final MF0 j0 = new MF0(2, 20);
    public static final MF0 k0 = new MF0(2, 21);
    public static final MF0 l0 = new MF0(2, 22);
    public static final MF0 m0 = new MF0(2, 23);
    public static final MF0 n0 = new MF0(2, 24);
    public static final MF0 o0 = new MF0(2, 25);
    public static final MF0 p0 = new MF0(2, 26);
    public static final MF0 q0 = new MF0(2, 27);
    public static final MF0 r0 = new MF0(2, 28);
    public static final MF0 s0 = new MF0(2, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MF0(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        Bundle bundle;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj3 = null;
        int i = 0;
        switch (this.O) {
            case 0:
                Map c = ((NF0) obj2).c();
                if (c.isEmpty()) {
                    return null;
                }
                return c;
            case 1:
                TO to = (TO) obj;
                ((Number) obj2).intValue();
                to.b0(58488196);
                C1313Mq c1313Mq = C1313Mq.a;
                WeakHashMap weakHashMap = C6273oE2.v;
                GI0 gi0 = new GI0(C0555Fi0.h(to).k, 32);
                to.r(false);
                return gi0;
            case 2:
                C5129jf1 c5129jf1 = (C5129jf1) obj2;
                c5129jf1.getClass();
                ArrayList<String> arrayList = new ArrayList<>();
                Bundle bundle2 = new Bundle();
                for (Map.Entry entry : CP0.m(c5129jf1.v.a).entrySet()) {
                    ((AbstractC0024Af1) entry.getValue()).getClass();
                }
                if (!arrayList.isEmpty()) {
                    bundle = new Bundle();
                    bundle2.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
                    bundle.putBundle("android-support-nav:controller:navigatorState", bundle2);
                } else {
                    bundle = null;
                }
                C3886ei c3886ei = c5129jf1.g;
                if (!c3886ei.isEmpty()) {
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    Parcelable[] parcelableArr = new Parcelable[c3886ei.P];
                    Iterator<E> it = c3886ei.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        parcelableArr[i2] = new C2203Ve1((C1995Te1) it.next());
                        i2++;
                    }
                    bundle.putParcelableArray("android-support-nav:controller:backStack", parcelableArr);
                }
                LinkedHashMap linkedHashMap = c5129jf1.m;
                if (!linkedHashMap.isEmpty()) {
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    int[] iArr = new int[linkedHashMap.size()];
                    ArrayList<String> arrayList2 = new ArrayList<>();
                    int i3 = 0;
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        int intValue = ((Number) entry2.getKey()).intValue();
                        String str = (String) entry2.getValue();
                        iArr[i3] = intValue;
                        arrayList2.add(str);
                        i3++;
                    }
                    bundle.putIntArray("android-support-nav:controller:backStackDestIds", iArr);
                    bundle.putStringArrayList("android-support-nav:controller:backStackIds", arrayList2);
                }
                LinkedHashMap linkedHashMap2 = c5129jf1.n;
                if (!linkedHashMap2.isEmpty()) {
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    ArrayList<String> arrayList3 = new ArrayList<>();
                    for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                        String str2 = (String) entry3.getKey();
                        C3886ei c3886ei2 = (C3886ei) entry3.getValue();
                        arrayList3.add(str2);
                        Parcelable[] parcelableArr2 = new Parcelable[c3886ei2.P];
                        Iterator it2 = c3886ei2.iterator();
                        int i4 = 0;
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            int i5 = i4 + 1;
                            if (i4 < 0) {
                                TK.s();
                                throw null;
                            }
                            parcelableArr2[i4] = (C2203Ve1) next;
                            i4 = i5;
                        }
                        bundle.putParcelableArray(AbstractC5894mj.s("android-support-nav:controller:backStackStates:", str2), parcelableArr2);
                    }
                    bundle.putStringArrayList("android-support-nav:controller:backStackStates", arrayList3);
                }
                if (c5129jf1.f) {
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    bundle.putBoolean("android-support-nav:controller:deepLinkHandled", c5129jf1.f);
                }
                return bundle;
            case 3:
                C3180bt0.l(((C5173jq1) obj).N.p(), true).N.p();
                return new C4103fZ1();
            case 4:
                ((Number) obj2).intValue();
                return Boolean.TRUE;
            case 5:
                ((Number) obj).longValue();
                ((Number) obj2).longValue();
                return c0589Fq2;
            case 6:
                return Integer.valueOf(((F61) obj).e(((Number) obj2).intValue()));
            case 7:
                return Integer.valueOf(((F61) obj).d0(((Number) obj2).intValue()));
            case 8:
                return Integer.valueOf(((F61) obj).i0(((Number) obj2).intValue()));
            case 9:
                return Integer.valueOf(((F61) obj).X(((Number) obj2).intValue()));
            case 10:
                ((Number) obj2).longValue();
                return new C1727Qp1(SK.q0(((C6682ps1) obj).a.values()), Boolean.FALSE);
            case 11:
                ((Number) obj2).longValue();
                return new C1727Qp1(c0589Fq2, Boolean.FALSE);
            case 12:
                return new C1727Qp1(c0589Fq2, Boolean.valueOf(((C3928es1) obj).c(((Number) obj2).longValue())));
            case TYPE_UINT32_VALUE:
                ((Number) obj2).longValue();
                Collection values = ((C3928es1) obj).a.values();
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : values) {
                    C3677ds1 c3677ds1 = (C3677ds1) obj4;
                    if (c3677ds1.c.O && !c3677ds1.m) {
                        arrayList4.add(obj4);
                    }
                }
                Iterator it3 = arrayList4.iterator();
                if (it3.hasNext()) {
                    obj3 = it3.next();
                    if (it3.hasNext()) {
                        long j = ((C3677ds1) obj3).f;
                        do {
                            Object next2 = it3.next();
                            long j2 = ((C3677ds1) next2).f;
                            if (j < j2) {
                                obj3 = next2;
                                j = j2;
                            }
                        } while (it3.hasNext());
                    }
                }
                return new C1727Qp1((C3677ds1) obj3, Boolean.FALSE);
            case TYPE_ENUM_VALUE:
                ((NX) obj).K((Matrix) obj2);
                return c0589Fq2;
            case 15:
                return Integer.valueOf(((Number) obj).intValue() + 1);
            case 16:
                C3554dN1 c3554dN1 = (C3554dN1) obj2;
                C4275gF2 c4275gF2 = C3554dN1.d;
                c3554dN1.getClass();
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(c3554dN1.a);
                for (C3303cN1 c3303cN1 : c3554dN1.b.values()) {
                    if (c3303cN1.b) {
                        Map c2 = c3303cN1.c.c();
                        boolean isEmpty = c2.isEmpty();
                        Object obj5 = c3303cN1.a;
                        if (isEmpty) {
                            linkedHashMap3.remove(obj5);
                        } else {
                            linkedHashMap3.put(obj5, c2);
                        }
                    }
                }
                if (linkedHashMap3.isEmpty()) {
                    return null;
                }
                return linkedHashMap3;
            case TYPE_SINT32_VALUE:
                return obj2;
            case TYPE_SINT64_VALUE:
                C2802aN1 c2802aN1 = (C2802aN1) obj;
                C9119zd c9119zd = (C9119zd) obj2;
                String str3 = c9119zd.N;
                C4275gF2 c4275gF22 = AbstractC9057zN1.a;
                List b = c9119zd.b();
                C4275gF2 c4275gF23 = AbstractC9057zN1.a;
                Object a = AbstractC9057zN1.a(b, c4275gF23, c2802aN1);
                Object obj6 = c9119zd.P;
                if (obj6 == null) {
                    obj6 = H30.N;
                }
                return TK.i(str3, a, AbstractC9057zN1.a(obj6, c4275gF23, c2802aN1), AbstractC9057zN1.a(c9119zd.Q, c4275gF23, c2802aN1));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C2802aN1 c2802aN12 = (C2802aN1) obj;
                List list = (List) obj2;
                ArrayList arrayList5 = new ArrayList(list.size());
                int size = list.size();
                while (i < size) {
                    arrayList5.add(AbstractC9057zN1.a((C8869yd) list.get(i), AbstractC9057zN1.b, c2802aN12));
                    i++;
                }
                return arrayList5;
            case 20:
                C2802aN1 c2802aN13 = (C2802aN1) obj;
                C8869yd c8869yd = (C8869yd) obj2;
                Object obj7 = c8869yd.a;
                EnumC0222Cd enumC0222Cd = obj7 instanceof C2351Wp1 ? EnumC0222Cd.N : obj7 instanceof C7494t72 ? EnumC0222Cd.O : obj7 instanceof C1744Qt2 ? EnumC0222Cd.P : obj7 instanceof C5433ks2 ? EnumC0222Cd.Q : obj7 instanceof WI0 ? EnumC0222Cd.R : obj7 instanceof VI0 ? EnumC0222Cd.S : EnumC0222Cd.T;
                int ordinal = enumC0222Cd.ordinal();
                Object obj8 = c8869yd.a;
                switch (ordinal) {
                    case 0:
                        obj8 = AbstractC9057zN1.a((C2351Wp1) obj8, AbstractC9057zN1.g, c2802aN13);
                        break;
                    case 1:
                        obj8 = AbstractC9057zN1.a((C7494t72) obj8, AbstractC9057zN1.h, c2802aN13);
                        break;
                    case 2:
                        obj8 = AbstractC9057zN1.a((C1744Qt2) obj8, AbstractC9057zN1.c, c2802aN13);
                        break;
                    case 3:
                        obj8 = AbstractC9057zN1.a((C5433ks2) obj8, AbstractC9057zN1.d, c2802aN13);
                        break;
                    case 4:
                        obj8 = AbstractC9057zN1.a((WI0) obj8, AbstractC9057zN1.e, c2802aN13);
                        break;
                    case 5:
                        obj8 = AbstractC9057zN1.a((VI0) obj8, AbstractC9057zN1.f, c2802aN13);
                        break;
                    case 6:
                        C4275gF2 c4275gF24 = AbstractC9057zN1.a;
                        break;
                    default:
                        throw new RuntimeException();
                }
                return TK.i(enumC0222Cd, obj8, Integer.valueOf(c8869yd.b), Integer.valueOf(c8869yd.c), c8869yd.d);
            case 21:
                return Float.valueOf(((C8663xo) obj2).a);
            case 22:
                VI0 vi0 = (VI0) obj2;
                return TK.i(vi0.a, AbstractC9057zN1.a(vi0.b, AbstractC9057zN1.i, (C2802aN1) obj));
            case 23:
                long j3 = ((ZK) obj2).a;
                return j3 == 16 ? Boolean.FALSE : Integer.valueOf(AbstractC5216k03.j(j3));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return Integer.valueOf(((C3370ce0) obj2).N);
            case 25:
                WI0 wi0 = (WI0) obj2;
                return TK.i(wi0.a, AbstractC9057zN1.a(wi0.b, AbstractC9057zN1.i, (C2802aN1) obj));
            case 26:
                C2802aN1 c2802aN14 = (C2802aN1) obj;
                List list2 = ((C8298wL0) obj2).N;
                ArrayList arrayList6 = new ArrayList(list2.size());
                int size2 = list2.size();
                while (i < size2) {
                    arrayList6.add(AbstractC9057zN1.a((C8048vL0) list2.get(i), AbstractC9057zN1.t, c2802aN14));
                    i++;
                }
                return arrayList6;
            case 27:
                return ((C8048vL0) obj2).a.toLanguageTag();
            case 28:
                long j4 = ((C7891ui1) obj2).a;
                if (C7891ui1.c(j4, 9205357640488583168L)) {
                    return Boolean.FALSE;
                }
                Float valueOf = Float.valueOf(C7891ui1.e(j4));
                C4275gF2 c4275gF25 = AbstractC9057zN1.a;
                return TK.i(valueOf, Float.valueOf(C7891ui1.f(j4)));
            default:
                C2802aN1 c2802aN15 = (C2802aN1) obj;
                C2351Wp1 c2351Wp1 = (C2351Wp1) obj2;
                C1496Oj2 c1496Oj2 = new C1496Oj2(c2351Wp1.a);
                C4275gF2 c4275gF26 = AbstractC9057zN1.a;
                C2536Yj2 c2536Yj2 = new C2536Yj2(c2351Wp1.b);
                Object a2 = AbstractC9057zN1.a(new C7404sl2(c2351Wp1.c), AbstractC9057zN1.q, c2802aN15);
                C1189Lk2 c1189Lk2 = C1189Lk2.c;
                return TK.i(c1496Oj2, c2536Yj2, a2, AbstractC9057zN1.a(c2351Wp1.d, AbstractC9057zN1.l, c2802aN15));
        }
    }
}
