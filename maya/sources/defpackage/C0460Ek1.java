package defpackage;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: Ek1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0460Ek1 implements InterfaceC4498h82 {
    public final C8583xU a;
    public final E40 b;
    public final GK1 c;
    public final HK1 d;
    public final InterfaceC0959Jf0 e;
    public final InterfaceC1063Kf0 f;
    public final InterfaceC7329sT g;
    public final InterfaceC0439Ef0 h;
    public final InterfaceC0439Ef0 i;
    public final InterfaceC0543Ff0 j;
    public final AbstractC5830mT k;
    public final Object l;
    public final HashMap m;
    public final HashMap n;
    public final HashMap o;
    public volatile long p;
    public volatile String q;
    public volatile double r;

    public C0460Ek1(C8583xU c8583xU, GK1 gk1, C7636th0 c7636th0, C4495h8 c4495h8, C6718q1 c6718q1, AS as) {
        GA1 ga1 = GA1.a;
        C5253k92 c5253k92 = C5253k92.P;
        RU1 ru1 = RU1.s0;
        C5400kk1 c5400kk1 = C5400kk1.V;
        LV lv = AbstractC7349sY.b;
        this.a = c8583xU;
        this.b = ga1;
        this.c = gk1;
        this.d = c7636th0;
        this.e = c4495h8;
        this.f = c6718q1;
        this.g = as;
        this.h = c5253k92;
        this.i = c5400kk1;
        this.j = ru1;
        this.k = lv;
        this.l = new Object();
        this.m = new HashMap();
        this.n = new HashMap();
        this.o = new HashMap();
        this.q = "";
        this.r = 1.0d;
    }

    public static final InterfaceC5592lW b(C0460Ek1 c0460Ek1, C2998b92 c2998b92) {
        InterfaceC5592lW interfaceC5592lW;
        synchronized (c0460Ek1.l) {
            interfaceC5592lW = (InterfaceC5592lW) c0460Ek1.m.get(c2998b92.a);
            if (interfaceC5592lW == null) {
                interfaceC5592lW = KX2.b(c0460Ek1.g, null, new C6900qk1(c0460Ek1, c2998b92, null), 3);
                c0460Ek1.m.put(c2998b92.a, interfaceC5592lW);
            }
        }
        return interfaceC5592lW;
    }

    public static final void c(C0460Ek1 c0460Ek1, String str, long j) {
        if (j <= 0) {
            YK1.e("TTS hunter-ondevice unavailable (", str, ")", c0460Ek1.j);
            return;
        }
        boolean z = !TX2.b(c0460Ek1.j(), str);
        c0460Ek1.p = ((Number) c0460Ek1.i.a()).longValue() + j;
        c0460Ek1.q = str;
        if (z) {
            InterfaceC0543Ff0 interfaceC0543Ff0 = c0460Ek1.j;
            StringBuilder m = AbstractC8195vw.m("TTS hunter-ondevice standing down for ", j / 1000, "s (", str);
            m.append(") - cached lines still play");
            interfaceC0543Ff0.l(m.toString());
        }
    }

    public static final C3495d82 d(C0460Ek1 c0460Ek1, String str, String str2) {
        C3495d82 c3495d82 = (C3495d82) c0460Ek1.e.j(str, str2);
        if (c3495d82 != null) {
            return c3495d82;
        }
        ArrayList i = AbstractC4251g92.i(str);
        if (i.size() < 2) {
            return null;
        }
        return c0460Ek1.i(str2, i);
    }

    public static final C3996f82 e(C0460Ek1 c0460Ek1, String str) {
        c0460Ek1.getClass();
        c0460Ek1.j.l("TTS hunter-ondevice unavailable (" + str + ")");
        return new C3996f82(str);
    }

    public static final boolean f(C0460Ek1 c0460Ek1, String str) {
        synchronized (c0460Ek1.l) {
            Long l = (Long) c0460Ek1.n.get(str);
            if (l == null) {
                return false;
            }
            if (((Number) c0460Ek1.i.a()).longValue() < l.longValue()) {
                return true;
            }
            c0460Ek1.n.remove(str);
            return false;
        }
    }

    public static final InterfaceC5592lW g(C0460Ek1 c0460Ek1, String str, J40 j40, String str2, InterfaceC0439Ef0 interfaceC0439Ef0) {
        InterfaceC5592lW interfaceC5592lW;
        synchronized (c0460Ek1.l) {
            interfaceC5592lW = (InterfaceC5592lW) c0460Ek1.o.get(str);
            if (interfaceC5592lW == null) {
                interfaceC5592lW = KX2.b(c0460Ek1.g, null, new C0148Bk1(interfaceC0439Ef0, c0460Ek1, j40, new Object(), str, str2, null), 3);
                c0460Ek1.o.put(str, interfaceC5592lW);
            }
        }
        return interfaceC5592lW;
    }

    public static final C6150nk1 h(C0460Ek1 c0460Ek1, String str) {
        c0460Ek1.getClass();
        c0460Ek1.j.l("TTS hunter-ondevice unavailable (" + str + ")");
        return new C6150nk1(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // defpackage.InterfaceC4498h82
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, CS cs) {
        C0252Ck1 c0252Ck1;
        int i;
        InterfaceC6400ok1 interfaceC6400ok1;
        if (cs instanceof C0252Ck1) {
            c0252Ck1 = (C0252Ck1) cs;
            int i2 = c0252Ck1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0252Ck1.S = i2 - Integer.MIN_VALUE;
                Object obj = c0252Ck1.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c0252Ck1.S;
                if (i != 0) {
                    LX2.c(obj);
                    C8252w92 c8252w92 = W82.c;
                    W82 t = L03.t(str);
                    c0252Ck1.S = 1;
                    obj = KX2.h(this.k, new C7899uk1(this, t, C6864qb1.U, 4000L, null), c0252Ck1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                interfaceC6400ok1 = (InterfaceC6400ok1) obj;
                if (!(interfaceC6400ok1 instanceof C5650lk1)) {
                    return ((C5650lk1) interfaceC6400ok1).a;
                }
                if (TX2.b(interfaceC6400ok1, C5900mk1.a)) {
                    return new C3996f82("no voice pack on this phone");
                }
                if (interfaceC6400ok1 instanceof C6150nk1) {
                    return new C3996f82(((C6150nk1) interfaceC6400ok1).a);
                }
                throw new RuntimeException();
            }
        }
        c0252Ck1 = new C0252Ck1(this, cs);
        Object obj2 = c0252Ck1.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c0252Ck1.S;
        if (i != 0) {
        }
        interfaceC6400ok1 = (InterfaceC6400ok1) obj2;
        if (!(interfaceC6400ok1 instanceof C5650lk1)) {
        }
    }

    public final C3495d82 i(String str, List list) {
        int size = list.size();
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.e;
        int i = 0;
        if (size == 1) {
            return (C3495d82) interfaceC0959Jf0.j(list.get(0), str);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C3495d82 c3495d82 = (C3495d82) interfaceC0959Jf0.j((String) it.next(), str);
            if (c3495d82 == null) {
                return null;
            }
            arrayList.add(c3495d82);
        }
        int i2 = ((C3495d82) arrayList.get(0)).b;
        if (!arrayList.isEmpty()) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (((C3495d82) it2.next()).b != i2) {
                    return null;
                }
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            i += ((C3495d82) it3.next()).a.length;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i);
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            byteArrayOutputStream.write(((C3495d82) it4.next()).a);
        }
        return new C3495d82(byteArrayOutputStream.toByteArray(), i2);
    }

    public final String j() {
        if (((Number) this.i.a()).longValue() < this.p) {
            return this.q;
        }
        return null;
    }
}
