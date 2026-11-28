package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: uk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7899uk1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public long R;
    public long S;
    public C8895yj1 T;
    public Object U;
    public J40 V;
    public C2747a92 W;
    public C0460Ek1 X;
    public W82 Y;
    public int Z;
    public final /* synthetic */ C0460Ek1 a0;
    public final /* synthetic */ W82 b0;
    public final /* synthetic */ InterfaceC0439Ef0 c0;
    public final /* synthetic */ long d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7899uk1(C0460Ek1 c0460Ek1, W82 w82, InterfaceC0439Ef0 interfaceC0439Ef0, long j, CS cs) {
        super(2, cs);
        this.a0 = c0460Ek1;
        this.b0 = w82;
        this.c0 = interfaceC0439Ef0;
        this.d0 = j;
    }

    public static final long x(long j, C0460Ek1 c0460Ek1, long j2) {
        return j - (((Number) c0460Ek1.i.a()).longValue() - j2);
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7899uk1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7899uk1(this.a0, this.b0, this.c0, this.d0, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0506  */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [W82, CS, J40, Ek1, a92] */
    /* JADX WARN: Type inference failed for: r7v6 */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object h;
        C8895yj1 c8895yj1;
        UG1 ug1;
        long j;
        C3495d82 d;
        J40 j40;
        long j2;
        C2747a92 c2747a92;
        C3499d92 c3499d92;
        C7899uk1 c7899uk1;
        long j3;
        W82 w82;
        long min;
        long f;
        long j4;
        W82 w822;
        Object e;
        C2747a92 c2747a922;
        C0460Ek1 c0460Ek1;
        C3749e92 c3749e92;
        String str;
        long j5;
        ?? r7;
        Object e2;
        List list;
        boolean containsKey;
        Iterator it;
        boolean z;
        InterfaceC4000f92 c;
        Object obj2;
        List list2;
        Object obj3;
        String str2;
        int i = 1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.Z;
        if (i2 == 0) {
            LX2.c(obj);
            long longValue = ((Number) this.a0.i.a()).longValue();
            InterfaceC0040Aj1 c2 = this.a0.a.c();
            C8895yj1 c8895yj12 = c2 instanceof C8895yj1 ? (C8895yj1) c2 : null;
            if (c8895yj12 == null) {
                return C5900mk1.a;
            }
            ?? obj4 = new Object();
            Map map = AbstractC4251g92.a;
            InterfaceC4000f92 c3 = AbstractC4251g92.c(this.b0, new C7149rk1(this.a0, i));
            obj4.N = c3;
            C3248c92 c3248c92 = c3 instanceof C3248c92 ? (C3248c92) c3 : null;
            if (c3248c92 != null) {
                return C0460Ek1.h(this.a0, "text: " + c3248c92.a);
            }
            C3749e92 c3749e922 = c3 instanceof C3749e92 ? (C3749e92) c3 : null;
            if (c3749e922 != null && (d = C0460Ek1.d(this.a0, c3749e922.a, c8895yj12.a)) != null) {
                return new C5650lk1(d, true);
            }
            String j6 = this.a0.j();
            if (j6 != null) {
                return new C6150nk1(j6);
            }
            C0460Ek1 c0460Ek12 = this.a0;
            C8583xU c8583xU = c0460Ek12.a;
            long f2 = BU2.f(Math.min(x(this.d0, c0460Ek12, longValue) / 4, 1500L), 0L);
            this.T = c8895yj12;
            this.U = obj4;
            this.R = longValue;
            this.Z = 1;
            c8583xU.getClass();
            h = KX2.h(AbstractC7349sY.b, new C1327Mt1(c8583xU, f2, null), this);
            if (h == enumC7579tT) {
                return enumC7579tT;
            }
            c8895yj1 = c8895yj12;
            ug1 = obj4;
            j = longValue;
        } else if (i2 == 1) {
            long j7 = this.R;
            ug1 = (UG1) this.U;
            C8895yj1 c8895yj13 = this.T;
            LX2.c(obj);
            h = obj;
            j = j7;
            c8895yj1 = c8895yj13;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.U;
                C8895yj1 c8895yj14 = this.T;
                LX2.c(obj);
                e2 = obj;
                c8895yj1 = c8895yj14;
                obj2 = null;
                c7899uk1 = this;
                list2 = (List) e2;
                if (list2 != null) {
                    return C0460Ek1.h(c7899uk1.a0, "still being made at " + c7899uk1.d0 + "ms - it will be cached for next time");
                }
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        obj3 = obj2;
                        break;
                    }
                    Object next = it2.next();
                    if (!(((AbstractC4247g82) next) instanceof C3495d82)) {
                        obj3 = next;
                        break;
                    }
                }
                AbstractC4247g82 abstractC4247g82 = (AbstractC4247g82) obj3;
                if (abstractC4247g82 == null) {
                    C3495d82 i3 = c7899uk1.a0.i(c8895yj1.a, list);
                    return i3 == null ? C0460Ek1.h(c7899uk1.a0, "made, and could not be put together") : new C5650lk1(i3, false);
                }
                if (abstractC4247g82 instanceof C3996f82) {
                    str2 = ((C3996f82) abstractC4247g82).a;
                } else if (abstractC4247g82 instanceof C3745e82) {
                    str2 = ((C3745e82) abstractC4247g82).a;
                } else {
                    if (!(abstractC4247g82 instanceof C3495d82)) {
                        throw new RuntimeException();
                    }
                    str2 = "unreachable";
                }
                return new C6150nk1(str2);
            }
            f = this.S;
            long j8 = this.R;
            W82 w823 = this.Y;
            c0460Ek1 = this.X;
            c2747a922 = this.W;
            j40 = this.V;
            ug1 = (UG1) this.U;
            c8895yj1 = this.T;
            LX2.c(obj);
            j4 = j8;
            w822 = w823;
            c7899uk1 = this;
            e = obj;
            List list3 = (List) e;
            c = AbstractC4251g92.c(w822, new C7149rk1(c0460Ek1, 0));
            if (c instanceof C3749e92) {
                return C0460Ek1.h(c0460Ek1, c instanceof C3248c92 ? AbstractC5894mj.s("text: ", ((C3248c92) c).a) : list3 == null ? AbstractC1815Rl1.f(f, "text: respelling not back in ", "ms") : "text: no usable respelling");
            }
            ug1.N = c;
            C3495d82 d2 = C0460Ek1.d(c0460Ek1, ((C3749e92) c).a, c8895yj1.a);
            if (d2 != null) {
                return new C5650lk1(d2, true);
            }
            j3 = j4;
            c2747a92 = c2747a922;
            Object obj5 = ug1.N;
            c3749e92 = !(obj5 instanceof C3749e92) ? (C3749e92) obj5 : null;
            if (c3749e92 != null || (str = c3749e92.a) == null) {
                return C0460Ek1.h(c7899uk1.a0, "text: not ready");
            }
            ArrayList i4 = AbstractC4251g92.i(str);
            List singletonList = i4.isEmpty() ? Collections.singletonList(str) : i4;
            C0460Ek1 c0460Ek13 = c7899uk1.a0;
            ArrayList arrayList = new ArrayList();
            for (Object obj6 : singletonList) {
                if (c0460Ek13.e.j((String) obj6, c8895yj1.a) == null) {
                    arrayList.add(obj6);
                }
            }
            List E = SK.E(arrayList);
            C0460Ek1 c0460Ek14 = c7899uk1.a0;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = E.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                String str3 = (String) next2;
                synchronized (c0460Ek14.l) {
                    it = it3;
                    z = !c0460Ek14.o.containsKey(str3);
                }
                if (z) {
                    arrayList2.add(next2);
                } else {
                    arrayList3.add(next2);
                }
                it3 = it;
            }
            boolean z2 = ((Boolean) c7899uk1.a0.h.a()).booleanValue() || (arrayList3.isEmpty() ^ true);
            if (arrayList2.isEmpty()) {
                j5 = 0;
            } else {
                Iterator it4 = arrayList2.iterator();
                int i5 = 0;
                while (it4.hasNext()) {
                    i5 += ((String) it4.next()).length();
                }
                j5 = ((long) (i5 * 80 * c2747a92.a)) + (z2 ? 0L : c2747a92.b);
            }
            long j9 = j5;
            long j10 = (long) (j5 * c7899uk1.a0.r);
            if (j10 > x(c7899uk1.d0, c7899uk1.a0, j3)) {
                C0460Ek1 c0460Ek15 = c7899uk1.a0;
                W82 w824 = c7899uk1.b0;
                c0460Ek15.getClass();
                if (w824.a()) {
                    List list4 = w824.b;
                    if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                        Iterator it5 = list4.iterator();
                        loop5: while (it5.hasNext()) {
                            Collection values = ((C1955Su1) it5.next()).b.values();
                            if (!(values instanceof Collection) || !values.isEmpty()) {
                                Iterator it6 = values.iterator();
                                while (it6.hasNext()) {
                                    if (((InterfaceC5721m12) it6.next()) instanceof C5220k12) {
                                        containsKey = false;
                                        break loop5;
                                    }
                                }
                            }
                        }
                    }
                    containsKey = true;
                } else {
                    containsKey = ((Map) AbstractC8002v92.a.getValue()).containsKey(w824.a);
                }
                boolean z3 = containsKey && (z2 || c2747a92.b <= 4000);
                if (z3) {
                    Iterator it7 = arrayList2.iterator();
                    while (it7.hasNext()) {
                        C0460Ek1.g(c7899uk1.a0, (String) it7.next(), j40, c8895yj1.a, c7899uk1.c0);
                    }
                }
                C0460Ek1 c0460Ek16 = c7899uk1.a0;
                Iterator it8 = arrayList2.iterator();
                int i6 = 0;
                while (it8.hasNext()) {
                    i6 += ((String) it8.next()).length();
                }
                long f3 = BU2.f(x(c7899uk1.d0, c7899uk1.a0, j3), 0L);
                String str4 = z3 ? " - made for next time" : "";
                StringBuilder sb = new StringBuilder("would not be ready in time (chars=");
                sb.append(i6);
                sb.append(" left_ms=");
                sb.append(f3);
                YK1.f(sb, " need_ms=", j10, str4);
                sb.append(")");
                return C0460Ek1.h(c0460Ek16, sb.toString());
            }
            long longValue2 = ((Number) c7899uk1.a0.i.a()).longValue();
            C0460Ek1 c0460Ek17 = c7899uk1.a0;
            InterfaceC0439Ef0 interfaceC0439Ef0 = c7899uk1.c0;
            ArrayList arrayList4 = new ArrayList(UK.t(E, 10));
            Iterator it9 = E.iterator();
            while (it9.hasNext()) {
                arrayList4.add(C0460Ek1.g(c0460Ek17, (String) it9.next(), j40, c8895yj1.a, interfaceC0439Ef0));
            }
            if (j9 > 0) {
                C0460Ek1 c0460Ek18 = c7899uk1.a0;
                c0460Ek18.getClass();
                r7 = 0;
                KX2.d(c0460Ek18.g, null, 0, new C8149vk1(c0460Ek18, longValue2, j9, arrayList4, null), 3);
            } else {
                r7 = 0;
            }
            long f4 = BU2.f(x(c7899uk1.d0, c7899uk1.a0, j3), 1L);
            C7649tk1 c7649tk1 = new C7649tk1(arrayList4, r7);
            c7899uk1.T = c8895yj1;
            c7899uk1.U = singletonList;
            c7899uk1.V = r7;
            c7899uk1.W = r7;
            c7899uk1.X = r7;
            c7899uk1.Y = r7;
            c7899uk1.Z = 3;
            e2 = AbstractC6067nP2.e(f4, c7649tk1, c7899uk1);
            if (e2 == enumC7579tT) {
                return enumC7579tT;
            }
            list = singletonList;
            obj2 = r7;
            list2 = (List) e2;
            if (list2 != null) {
            }
        }
        InterfaceC0352Dj1 interfaceC0352Dj1 = (InterfaceC0352Dj1) h;
        if (!(interfaceC0352Dj1 instanceof C0248Cj1)) {
            if (!(interfaceC0352Dj1 instanceof C0144Bj1)) {
                throw new RuntimeException();
            }
            C0144Bj1 c0144Bj1 = (C0144Bj1) interfaceC0352Dj1;
            C0460Ek1.c(this.a0, c0144Bj1.a, c0144Bj1.b);
            return new C6150nk1(c0144Bj1.a);
        }
        C0248Cj1 c0248Cj1 = (C0248Cj1) interfaceC0352Dj1;
        j40 = c0248Cj1.a;
        Z82 z82 = c0248Cj1.b;
        if (z82 != null) {
            double d3 = z82.a;
            if (d3 > 0.0d) {
                j2 = j;
                double max = Math.max(d3 * 2.0d, 0.45d);
                long j11 = z82.b;
                c2747a92 = new C2747a92(max, BU2.m((long) ((j11 > 0 ? j11 : (d3 * 2200.0d) / 0.3d) * 1.5d), 2200L, 20000L));
                Object obj7 = ug1.N;
                c3499d92 = !(obj7 instanceof C3499d92) ? (C3499d92) obj7 : null;
                c7899uk1 = this;
                if (c3499d92 != null) {
                    j3 = j2;
                    Object obj52 = ug1.N;
                    if (!(obj52 instanceof C3749e92)) {
                    }
                    if (c3749e92 != null) {
                    }
                    return C0460Ek1.h(c7899uk1.a0, "text: not ready");
                }
                C0460Ek1 c0460Ek19 = c7899uk1.a0;
                long j12 = c7899uk1.d0;
                W82 w825 = c7899uk1.b0;
                if (c3499d92.a.size() > 4) {
                    return C0460Ek1.h(c0460Ek19, "text: " + c3499d92.a.size() + " things to respell");
                }
                List list5 = c3499d92.a;
                if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                    Iterator it10 = list5.iterator();
                    while (it10.hasNext()) {
                        if (C0460Ek1.f(c0460Ek19, ((C2998b92) it10.next()).a)) {
                            return C0460Ek1.h(c0460Ek19, "text: a respelling that just failed");
                        }
                    }
                }
                c0460Ek19.getClass();
                KX2.d(c0460Ek19.g, null, 0, new C0356Dk1(c0460Ek19, j40, null), 3);
                if (j12 >= 8000) {
                    min = Math.min((5 * j12) / 8, 5000L);
                    w82 = w825;
                } else {
                    w82 = w825;
                    min = Math.min((2 * j12) / 5, 2500L);
                }
                long j13 = j2;
                f = BU2.f(Math.min(min, x(j12, c0460Ek19, j13)), 0L);
                List list6 = c3499d92.a;
                ArrayList arrayList5 = new ArrayList(UK.t(list6, 10));
                Iterator it11 = list6.iterator();
                while (it11.hasNext()) {
                    arrayList5.add(C0460Ek1.b(c0460Ek19, (C2998b92) it11.next()));
                }
                C7399sk1 c7399sk1 = new C7399sk1(arrayList5, null);
                j4 = j13;
                c7899uk1.T = c8895yj1;
                c7899uk1.U = ug1;
                c7899uk1.V = j40;
                c7899uk1.W = c2747a92;
                c7899uk1.X = c0460Ek19;
                w822 = w82;
                c7899uk1.Y = w822;
                c7899uk1.R = j4;
                c7899uk1.S = f;
                c7899uk1.Z = 2;
                e = AbstractC6067nP2.e(f, c7399sk1, c7899uk1);
                if (e == enumC7579tT) {
                    return enumC7579tT;
                }
                c2747a922 = c2747a92;
                c0460Ek1 = c0460Ek19;
                List list32 = (List) e;
                c = AbstractC4251g92.c(w822, new C7149rk1(c0460Ek1, 0));
                if (c instanceof C3749e92) {
                }
            }
        }
        j2 = j;
        c2747a92 = AbstractC7316sP2.a;
        Object obj72 = ug1.N;
        if (!(obj72 instanceof C3499d92)) {
        }
        c7899uk1 = this;
        if (c3499d92 != null) {
        }
    }
}
