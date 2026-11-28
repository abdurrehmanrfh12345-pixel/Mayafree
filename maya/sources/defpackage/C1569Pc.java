package defpackage;

/* renamed from: Pc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1569Pc {
    public final C0897Ip2 a;
    public final Object b;
    public final C6620pd c;
    public final C3419cq1 d;
    public final C3419cq1 e;
    public final C3622de1 f;
    public final C8498x82 g;
    public final AbstractC7869ud h;
    public final AbstractC7869ud i;
    public final AbstractC7869ud j;
    public final AbstractC7869ud k;

    public C1569Pc(Object obj, C0897Ip2 c0897Ip2, Object obj2) {
        AbstractC7869ud abstractC7869ud;
        AbstractC7869ud abstractC7869ud2;
        this.a = c0897Ip2;
        this.b = obj2;
        C6620pd c6620pd = new C6620pd(c0897Ip2, obj, null, 60);
        this.c = c6620pd;
        Boolean bool = Boolean.FALSE;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.d = AbstractC6217o03.g(bool, c7562tO2);
        this.e = AbstractC6217o03.g(obj, c7562tO2);
        this.f = new C3622de1();
        this.g = new C8498x82(obj2, 3);
        AbstractC7869ud abstractC7869ud3 = c6620pd.P;
        boolean z = abstractC7869ud3 instanceof C6870qd;
        if (z) {
            abstractC7869ud = AbstractC6209nz0.e;
        } else if (abstractC7869ud3 instanceof C7119rd) {
            abstractC7869ud = AbstractC6209nz0.f;
        } else {
            abstractC7869ud = abstractC7869ud3 instanceof C7369sd ? AbstractC6209nz0.g : AbstractC6209nz0.h;
        }
        this.h = abstractC7869ud;
        if (z) {
            abstractC7869ud2 = AbstractC6209nz0.a;
        } else if (abstractC7869ud3 instanceof C7119rd) {
            abstractC7869ud2 = AbstractC6209nz0.b;
        } else {
            abstractC7869ud2 = abstractC7869ud3 instanceof C7369sd ? AbstractC6209nz0.c : AbstractC6209nz0.d;
        }
        this.i = abstractC7869ud2;
        this.j = abstractC7869ud;
        this.k = abstractC7869ud2;
    }

    public static final Object a(C1569Pc c1569Pc, Object obj) {
        AbstractC7869ud abstractC7869ud = c1569Pc.h;
        AbstractC7869ud abstractC7869ud2 = c1569Pc.j;
        boolean b = TX2.b(abstractC7869ud2, abstractC7869ud);
        AbstractC7869ud abstractC7869ud3 = c1569Pc.k;
        if (b && TX2.b(abstractC7869ud3, c1569Pc.i)) {
            return obj;
        }
        C0897Ip2 c0897Ip2 = c1569Pc.a;
        AbstractC7869ud abstractC7869ud4 = (AbstractC7869ud) c0897Ip2.a.l(obj);
        int b2 = abstractC7869ud4.b();
        boolean z = false;
        for (int i = 0; i < b2; i++) {
            if (abstractC7869ud4.a(i) < abstractC7869ud2.a(i) || abstractC7869ud4.a(i) > abstractC7869ud3.a(i)) {
                abstractC7869ud4.e(BU2.k(abstractC7869ud4.a(i), abstractC7869ud2.a(i), abstractC7869ud3.a(i)), i);
                z = true;
            }
        }
        return z ? c0897Ip2.b.l(abstractC7869ud4) : obj;
    }

    public static final void b(C1569Pc c1569Pc) {
        C6620pd c6620pd = c1569Pc.c;
        c6620pd.P.d();
        c6620pd.Q = Long.MIN_VALUE;
        c1569Pc.d.setValue(Boolean.FALSE);
    }

    public static Object c(C1569Pc c1569Pc, Object obj, InterfaceC6370od interfaceC6370od, A1 a1, CS cs, int i) {
        if ((i & 2) != 0) {
            interfaceC6370od = c1569Pc.g;
        }
        InterfaceC6370od interfaceC6370od2 = interfaceC6370od;
        Object l = c1569Pc.a.b.l(c1569Pc.c.P);
        if ((i & 8) != 0) {
            a1 = null;
        }
        Object d = c1569Pc.d();
        C0897Ip2 c0897Ip2 = c1569Pc.a;
        return C3622de1.a(c1569Pc.f, new C1361Nc(c1569Pc, l, new C4884ig2(interfaceC6370od2, c0897Ip2, d, obj, (AbstractC7869ud) c0897Ip2.a.l(l)), c1569Pc.c.Q, a1, null), cs);
    }

    public final Object d() {
        return this.c.O.getValue();
    }

    public final Object e(CS cs, Object obj) {
        Object a = C3622de1.a(this.f, new C1465Oc(this, obj, null, 0), cs);
        return a == EnumC7579tT.N ? a : C0589Fq2.a;
    }

    public /* synthetic */ C1569Pc(Object obj, C0897Ip2 c0897Ip2, Object obj2, int i) {
        this(obj, c0897Ip2, (i & 4) != 0 ? null : obj2);
    }
}
