package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class RM1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RM1(Object obj, int i) {
        super(2);
        this.O = i;
        this.P = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0760  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0769  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c4 A[Catch: all -> 0x0212, TRY_LEAVE, TryCatch #0 {all -> 0x0212, blocks: (B:63:0x0193, B:66:0x019e, B:68:0x01a2, B:70:0x01a6, B:72:0x01aa, B:75:0x01af, B:77:0x01b3, B:79:0x01b7, B:82:0x01bc, B:85:0x01c4), top: B:62:0x0193 }] */
    @Override // defpackage.InterfaceC0959Jf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Object obj, Object obj2) {
        Collection d0;
        int i;
        char c;
        InterfaceC1974Sz0 interfaceC1974Sz0 = null;
        switch (this.O) {
            case 0:
                int intValue = ((Number) obj).intValue();
                InterfaceC5079jT interfaceC5079jT = (InterfaceC5079jT) obj2;
                InterfaceC5330kT key = interfaceC5079jT.getKey();
                InterfaceC5079jT P = ((OM1) this.P).R.P(key);
                if (key != C1779Rc1.S) {
                    return Integer.valueOf(interfaceC5079jT != P ? Integer.MIN_VALUE : intValue + 1);
                }
                InterfaceC1974Sz0 interfaceC1974Sz02 = (InterfaceC1974Sz0) P;
                for (InterfaceC1974Sz0 interfaceC1974Sz03 = (InterfaceC1974Sz0) interfaceC5079jT; interfaceC1974Sz03 != null; interfaceC1974Sz03 = interfaceC1974Sz03.getParent()) {
                    if (interfaceC1974Sz03 == interfaceC1974Sz02 || !(interfaceC1974Sz03 instanceof PO1)) {
                        interfaceC1974Sz0 = interfaceC1974Sz03;
                        if (interfaceC1974Sz0 != interfaceC1974Sz02) {
                            if (interfaceC1974Sz02 != null) {
                                intValue++;
                            }
                            return Integer.valueOf(intValue);
                        }
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC1974Sz0 + ", expected child of " + interfaceC1974Sz02 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                }
                if (interfaceC1974Sz0 != interfaceC1974Sz02) {
                }
                break;
            case 1:
                float floatValue = ((Number) obj).floatValue();
                float floatValue2 = ((Number) obj2).floatValue();
                C7819uQ1 c7819uQ1 = (C7819uQ1) this.P;
                KX2.d(c7819uQ1.E0(), null, 0, new C7319sQ1(c7819uQ1, floatValue, floatValue2, null), 3);
                return Boolean.TRUE;
            case 2:
                GD0 c2 = ((C2507Yc1) obj).c();
                GD0 c3 = ((C2507Yc1) obj2).c();
                GD0 gd0 = (GD0) this.P;
                long t = c2 != null ? gd0.t(c2, 0L) : 0L;
                long t2 = c3 != null ? gd0.t(c3, 0L) : 0L;
                return Integer.valueOf(C7891ui1.f(t) == C7891ui1.f(t2) ? AbstractC6467p03.b(Float.valueOf(C7891ui1.e(t)), Float.valueOf(C7891ui1.e(t2))) : AbstractC6467p03.b(Float.valueOf(C7891ui1.f(t)), Float.valueOf(C7891ui1.f(t2))));
            case 3:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    C6534pH1 c6534pH1 = CZ1.a;
                    C5856mZ1 c5856mZ1 = (C5856mZ1) this.P;
                    AbstractC2020Tk2.b(AbstractC6454oy.g(AbstractC8232w42.g("Delete all ", CZ1.c(c5856mZ1.b), " in \""), c5856mZ1.a, "\"? They are removed from the server now and cannot be brought back. The page itself is not changed."), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 4:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    NZ1 nz1 = (NZ1) ((OZ1) this.P);
                    String h = p13.h(R.string.toolsui_sites_publishing, new Object[]{nz1.a}, to2);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(h, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to2, 0, 0, 65530);
                    AbstractC8216w03.a(to2, d.f(C9113zb1.b, 4));
                    String h2 = p13.h(R.string.toolsui_sites_publishing_body, new Object[]{nz1.b, "getmaya.cloud"}, to2);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(h2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                }
                return C0589Fq2.a;
            case 5:
                float floatValue3 = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                List list = AbstractC7478t32.a;
                ((C2559Yp1) this.P).i(floatValue3);
                return C0589Fq2.a;
            case 6:
                Set set = (Set) obj;
                if (!(set instanceof ZN1)) {
                    Set set2 = set;
                    if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                        for (Object obj3 : set2) {
                            if ((obj3 instanceof T92) && !((T92) obj3).c(4)) {
                            }
                            ((InterfaceC5262kC) this.P).o(set);
                        }
                    }
                    return C0589Fq2.a;
                }
                C1056Kd1 c1056Kd1 = ((ZN1) set).N;
                Object[] objArr = c1056Kd1.b;
                long[] jArr = c1056Kd1.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j) < 128) {
                                    Object obj4 = objArr[(i2 << 3) + i4];
                                    if ((obj4 instanceof T92) && !((T92) obj4).c(4)) {
                                    }
                                }
                                j >>= 8;
                            }
                            if (i3 != 8) {
                            }
                        }
                        if (i2 != length) {
                            i2++;
                        }
                    }
                    ((InterfaceC5262kC) this.P).o(set);
                }
                return C0589Fq2.a;
            case 7:
                Collection collection = (Set) obj;
                while (true) {
                    C7986v52 c7986v52 = (C7986v52) this.P;
                    AtomicReference atomicReference = c7986v52.b;
                    Object obj5 = atomicReference.get();
                    if (obj5 == null) {
                        d0 = collection;
                    } else if (obj5 instanceof Set) {
                        d0 = TK.m(obj5, collection);
                    } else {
                        if (!(obj5 instanceof List)) {
                            ZE2.d("Unexpected notification");
                            throw null;
                        }
                        d0 = SK.d0(Collections.singletonList(collection), (Collection) obj5);
                    }
                    while (!atomicReference.compareAndSet(obj5, d0)) {
                        if (atomicReference.get() != obj5) {
                            break;
                        }
                    }
                    if (C7986v52.a(c7986v52)) {
                        c7986v52.a.l(new C5776mF1(c7986v52, 15));
                    }
                    return C0589Fq2.a;
                    break;
                }
            case 8:
                TO to3 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to3.F()) {
                    to3.V();
                } else {
                    AbstractC2020Tk2.b(((EnumC7197rw1) this.P).O, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to3, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 9:
                TO to4 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to4.F()) {
                    to4.V();
                } else {
                    String g = p13.g(((V90) this.P) == null ? R.string.settings_safety_sos_new_contact : R.string.settings_safety_sos_edit_contact, to4);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to4, 0, 0, 131066);
                }
                return C0589Fq2.a;
            case 10:
                TO to5 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to5.F()) {
                    to5.V();
                } else {
                    AbstractC2020Tk2.b(((DT) this.P).b, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to5, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 11:
                TO to6 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to6.F()) {
                    to6.V();
                } else {
                    AbstractC2020Tk2.b(((C4614hb2) this.P).a, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to6, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 12:
                TO to7 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to7.F()) {
                    to7.V();
                } else {
                    to7.b0(232324144);
                    String str = ((C4363gb2) this.P).b;
                    if (AbstractC2396Xa2.p(str)) {
                        str = p13.g(R.string.settings_voice_common_unnamed, to7);
                    }
                    to7.r(false);
                    AbstractC2020Tk2.b(p13.h(R.string.settings_voice_subagents_delete_body, new Object[]{str}, to7), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to7, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                TO to8 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to8.F()) {
                    to8.V();
                } else {
                    int ordinal = ((EnumC8662xn2) this.P).ordinal();
                    if (ordinal == 0) {
                        i = R.string.settings_safety_touchguard_sens_low;
                    } else if (ordinal == 1) {
                        i = R.string.settings_safety_touchguard_sens_medium;
                    } else {
                        if (ordinal != 2) {
                            throw new RuntimeException();
                        }
                        i = R.string.settings_safety_touchguard_sens_high;
                    }
                    AbstractC2020Tk2.b(p13.g(i, to8), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to8, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                TO to9 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to9.F()) {
                    to9.V();
                } else {
                    AbstractC2020Tk2.b(((S7) this.P).N, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to9, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case 15:
                int intValue2 = ((Number) obj).intValue();
                String str2 = (String) obj2;
                C1552Ox2 c1552Ox2 = (C1552Ox2) this.P;
                if (c1552Ox2.C1 && !AbstractC2396Xa2.p(str2) && c1552Ox2.U(250L)) {
                    try {
                        FL fl = c1552Ox2.s1;
                        if (fl != null && c1552Ox2.T2 == 3 && !c1552Ox2.C2 && c1552Ox2.C1 && fl.f == intValue2 && !fl.j) {
                            long r0 = c1552Ox2.r0();
                            c1552Ox2.x2.unlock();
                            if (!c1552Ox2.P(r0, str2)) {
                                C9159zn a = AbstractC0054An.a(str2);
                                int C = AbstractC8195vw.C(a.a);
                                if (C != 0 && ((C == 1 || (C != 4 && a.b >= 3)) && c1552Ox2.U(250L))) {
                                    try {
                                        FL fl2 = c1552Ox2.s1;
                                        if (fl2 != null && c1552Ox2.T2 == 3 && !c1552Ox2.C2 && c1552Ox2.C1 && fl2.f == intValue2) {
                                            if (fl2.g && !fl2.j && fl2.a) {
                                                fl2.j = true;
                                                c = 2;
                                                if (c != 2) {
                                                    InterfaceC0439Ef0 interfaceC0439Ef0 = c1552Ox2.t1;
                                                    c1552Ox2.t1 = null;
                                                    long nanoTime = (System.nanoTime() - c1552Ox2.B2) / 1000000;
                                                    c1552Ox2.x2.unlock();
                                                    C9159zn a2 = AbstractC0054An.a(str2);
                                                    synchronized (c1552Ox2.A0) {
                                                        c1552Ox2.A0.k++;
                                                    }
                                                    StringBuilder q = AbstractC5894mj.q("BARGE listen cut by=interim class=", a2.b, AbstractC5894mj.b(a2.a), " words=", " left_ms=");
                                                    q.append(r0);
                                                    q.append(" listen_ms=");
                                                    q.append(nanoTime);
                                                    C1552Ox2.q0(q.toString());
                                                    c1552Ox2.m0(interfaceC0439Ef0);
                                                }
                                            }
                                            c = 1;
                                            if (c != 2) {
                                            }
                                        }
                                        c1552Ox2.x2.unlock();
                                    } finally {
                                    }
                                }
                            }
                        }
                    } finally {
                    }
                }
                return C0589Fq2.a;
            case 16:
                return new C8454wy0(((P8) this.P).a(0L, ((C0411Dy0) obj).a, (HD0) obj2));
            case TYPE_SINT32_VALUE:
                TO to10 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to10.F()) {
                    to10.V();
                } else {
                    AbstractC2020Tk2.b(AbstractC1815Rl1.g("\"", ((O71) this.P).b, "\""), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to10, 0, 0, 131070);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                TO to11 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to11.F()) {
                    to11.V();
                } else {
                    AbstractC2020Tk2.b(p13.h(R.string.shell_yaad_field_edit_title, new Object[]{AbstractC2127Ul1.j(((VC1) this.P).a, to11)}, to11), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to11, 0, 0, 131070);
                }
                return C0589Fq2.a;
            default:
                TO to12 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to12.F()) {
                    to12.V();
                } else {
                    AbstractC2020Tk2.b(AbstractC1815Rl1.g("\"", ((C4686ht2) this.P).b, "\""), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to12, 0, 0, 131070);
                }
                return C0589Fq2.a;
        }
    }
}
