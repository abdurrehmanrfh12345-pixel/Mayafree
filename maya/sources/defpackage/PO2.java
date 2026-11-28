package defpackage;

import java.io.BufferedReader;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class PO2 {
    public static final C2366Wt0 a = new C2366Wt0(10);

    public static int a(int i) {
        return BU2.l(((BU2.l(i, 200, 2000) + 50) / 100) * 100, 200, 2000);
    }

    public static final void b(BufferedReader bufferedReader, InterfaceC0543Ff0 interfaceC0543Ff0) {
        try {
            Iterator it = new C8817yQ(new C6390oi(bufferedReader, 2)).iterator();
            while (it.hasNext()) {
                interfaceC0543Ff0.l(it.next());
            }
            PZ2.s(bufferedReader, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                PZ2.s(bufferedReader, th);
                throw th2;
            }
        }
    }

    public static F40 c(int i) {
        Object obj;
        Object obj2;
        int a2 = a(i);
        Iterator it = F40.k.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (((F40) obj2).a >= a2) {
                break;
            }
        }
        F40 f40 = (F40) obj2;
        if (f40 == null) {
            f40 = (F40) SK.S(F40.k);
        }
        List list = F40.k;
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object previous = listIterator.previous();
            if (((F40) previous).a <= a2) {
                obj = previous;
                break;
            }
        }
        F40 f402 = (F40) obj;
        if (f402 == null) {
            f402 = (F40) SK.K(F40.k);
        }
        if (f40.a == f402.a) {
            return new F40(a2, f40.b, f40.c, f40.d, f40.e, f40.f, f40.g, f40.h, f40.i, f40.j);
        }
        double d = (a2 - r4) / (r0 - r4);
        return new F40(a2, f402.b, d(d, f402.c, f40.c), d(d, f402.d, f40.d), (int) d(d, f402.e, f40.e), d(d, f402.f, f40.f), f402.g, false, (long) d(d, f402.i, f40.i), (long) d(d, f402.j, f40.j));
    }

    public static final double d(double d, double d2, double d3) {
        return ((d3 - d2) * d) + d2;
    }

    public static String e(InterfaceC8645xj1 interfaceC8645xj1) {
        if (interfaceC8645xj1 instanceof C7645tj1) {
            return ((C7645tj1) interfaceC8645xj1).b;
        }
        if (!TX2.b(interfaceC8645xj1, C8145vj1.a)) {
            if (interfaceC8645xj1 instanceof C7895uj1) {
                return ((C7895uj1) interfaceC8645xj1).a;
            }
            if (!(interfaceC8645xj1 instanceof C6896qj1)) {
                if (interfaceC8645xj1 instanceof C7145rj1) {
                    return ((C7145rj1) interfaceC8645xj1).a;
                }
                if (interfaceC8645xj1 instanceof C7395sj1) {
                    return ((C7395sj1) interfaceC8645xj1).a;
                }
                if (interfaceC8645xj1 instanceof C6646pj1) {
                    return ((C6646pj1) interfaceC8645xj1).a;
                }
                if (!(interfaceC8645xj1 instanceof C8395wj1)) {
                    throw new RuntimeException();
                }
                C8395wj1 c8395wj1 = (C8395wj1) interfaceC8645xj1;
                String format = String.format(Locale.US, "rtf=%.2f", Arrays.copyOf(new Object[]{Double.valueOf(c8395wj1.a)}, 1));
                long j = c8395wj1.b;
                return AbstractC5894mj.j(format, j > 0 ? AT0.e(j / 1000, " rest_s=") : " session");
            }
        }
        return "";
    }

    public static String f(InterfaceC8645xj1 interfaceC8645xj1) {
        if (interfaceC8645xj1 instanceof C7645tj1) {
            return "not_on_this_phone/".concat(AT0.o(((C7645tj1) interfaceC8645xj1).a).toLowerCase(Locale.ROOT));
        }
        if (TX2.b(interfaceC8645xj1, C8145vj1.a)) {
            return "pack_missing";
        }
        if (interfaceC8645xj1 instanceof C7895uj1) {
            return "pack_broken";
        }
        if (interfaceC8645xj1 instanceof C6896qj1) {
            return "key_".concat(((C6896qj1) interfaceC8645xj1).a.name().toLowerCase(Locale.ROOT));
        }
        if (interfaceC8645xj1 instanceof C7145rj1) {
            return "key_wrong";
        }
        if (interfaceC8645xj1 instanceof C7395sj1) {
            return "load_failed";
        }
        if (interfaceC8645xj1 instanceof C6646pj1) {
            return "engine_failed";
        }
        if (interfaceC8645xj1 instanceof C8395wj1) {
            return "too_slow";
        }
        throw new RuntimeException();
    }

    public static C1548Ow2 g(InterfaceC8645xj1 interfaceC8645xj1) {
        String obj = AbstractC1564Pa2.s0(interfaceC8645xj1.b() + " " + AbstractC1564Pa2.p0(100, interfaceC8645xj1.c())).toString();
        if (interfaceC8645xj1 instanceof C7645tj1) {
            return new C1548Ow2(1800000L, 5, obj);
        }
        if (interfaceC8645xj1.equals(C8145vj1.a) ? true : interfaceC8645xj1 instanceof C7895uj1) {
            return new C1548Ow2(300000L, 5, obj);
        }
        if (interfaceC8645xj1 instanceof C6896qj1) {
            int ordinal = ((C6896qj1) interfaceC8645xj1).a.ordinal();
            if (ordinal == 0) {
                return new C1548Ow2(60000L, 7, obj);
            }
            if (ordinal == 1 || ordinal == 2) {
                return new C1548Ow2(1800000L, 1, obj);
            }
            if (ordinal == 3 || ordinal == 4) {
                return new C1548Ow2(60000L, 7, obj);
            }
            throw new RuntimeException();
        }
        if (interfaceC8645xj1 instanceof C7145rj1) {
            return new C1548Ow2(1800000L, 1, obj);
        }
        if (interfaceC8645xj1 instanceof C7395sj1) {
            return new C1548Ow2(300000L, 6, obj);
        }
        if (interfaceC8645xj1 instanceof C6646pj1) {
            return new C1548Ow2(60000L, 6, obj);
        }
        if (!(interfaceC8645xj1 instanceof C8395wj1)) {
            throw new RuntimeException();
        }
        long j = ((C8395wj1) interfaceC8645xj1).b;
        if (j <= 0) {
            j = 86400000;
        }
        return new C1548Ow2(j, 6, obj);
    }
}
