package defpackage;

/* renamed from: qV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6838qV implements InterfaceC5370kd {
    public final C1476Oe2 a;
    public final C0897Ip2 b;
    public final Object c;
    public final AbstractC7869ud d;
    public final AbstractC7869ud e;
    public final AbstractC7869ud f;
    public final Object g;
    public final long h;

    public C6838qV(C7087rV c7087rV, C0897Ip2 c0897Ip2, Object obj, AbstractC7869ud abstractC7869ud) {
        C1476Oe2 c1476Oe2 = new C1476Oe2(c7087rV.a);
        this.a = c1476Oe2;
        this.b = c0897Ip2;
        this.c = obj;
        AbstractC7869ud abstractC7869ud2 = (AbstractC7869ud) c0897Ip2.a.l(obj);
        this.d = abstractC7869ud2;
        this.e = AbstractC5833mT2.s(abstractC7869ud);
        if (((AbstractC7869ud) c1476Oe2.R) == null) {
            c1476Oe2.R = abstractC7869ud2.c();
        }
        AbstractC7869ud abstractC7869ud3 = (AbstractC7869ud) c1476Oe2.R;
        int i = 0;
        for (int b = (abstractC7869ud3 == null ? null : abstractC7869ud3).b(); i < b; b = b) {
            AbstractC7869ud abstractC7869ud4 = (AbstractC7869ud) c1476Oe2.R;
            if (abstractC7869ud4 == null) {
                abstractC7869ud4 = null;
            }
            float a = abstractC7869ud2.a(i);
            float a2 = abstractC7869ud.a(i);
            double b2 = ((C9112zb0) ((C0123Be0) c1476Oe2.O).O).b(a2);
            int i2 = i;
            double d = AbstractC0007Ab0.a;
            abstractC7869ud4.e((Math.signum(a2) * ((float) (Math.exp((d / (d - 1.0d)) * b2) * r14.a * r14.b))) + a, i2);
            i = i2 + 1;
        }
        AbstractC7869ud abstractC7869ud5 = (AbstractC7869ud) c1476Oe2.R;
        this.g = c0897Ip2.b.l(abstractC7869ud5 == null ? null : abstractC7869ud5);
        C1476Oe2 c1476Oe22 = this.a;
        AbstractC7869ud abstractC7869ud6 = this.d;
        if (((AbstractC7869ud) c1476Oe22.Q) == null) {
            c1476Oe22.Q = abstractC7869ud6.c();
        }
        AbstractC7869ud abstractC7869ud7 = (AbstractC7869ud) c1476Oe22.Q;
        int b3 = (abstractC7869ud7 == null ? null : abstractC7869ud7).b();
        long j = 0;
        for (int i3 = 0; i3 < b3; i3++) {
            abstractC7869ud6.getClass();
            j = Math.max(j, ((long) (Math.exp(((C9112zb0) ((C0123Be0) c1476Oe22.O).O).b(abstractC7869ud.a(i3)) / (AbstractC0007Ab0.a - 1.0d)) * 1000.0d)) * 1000000);
        }
        this.h = j;
        AbstractC7869ud s = AbstractC5833mT2.s(this.a.s(j, this.d, abstractC7869ud));
        this.f = s;
        int b4 = s.b();
        for (int i4 = 0; i4 < b4; i4++) {
            AbstractC7869ud abstractC7869ud8 = this.f;
            float a3 = abstractC7869ud8.a(i4);
            this.a.getClass();
            this.a.getClass();
            abstractC7869ud8.e(BU2.k(a3, -0.0f, 0.0f), i4);
        }
    }

    @Override // defpackage.InterfaceC5370kd
    public final boolean a() {
        return false;
    }

    @Override // defpackage.InterfaceC5370kd
    public final Object b(long j) {
        if (g(j)) {
            return this.g;
        }
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.b.b;
        C1476Oe2 c1476Oe2 = this.a;
        AbstractC7869ud abstractC7869ud = (AbstractC7869ud) c1476Oe2.P;
        AbstractC7869ud abstractC7869ud2 = this.d;
        if (abstractC7869ud == null) {
            c1476Oe2.P = abstractC7869ud2.c();
        }
        AbstractC7869ud abstractC7869ud3 = (AbstractC7869ud) c1476Oe2.P;
        if (abstractC7869ud3 == null) {
            abstractC7869ud3 = null;
        }
        int b = abstractC7869ud3.b();
        int i = 0;
        while (i < b) {
            AbstractC7869ud abstractC7869ud4 = (AbstractC7869ud) c1476Oe2.P;
            if (abstractC7869ud4 == null) {
                abstractC7869ud4 = null;
            }
            float a = abstractC7869ud2.a(i);
            long j2 = j / 1000000;
            C8862yb0 a2 = ((C9112zb0) ((C0123Be0) c1476Oe2.O).O).a(this.e.a(i));
            int i2 = i;
            long j3 = a2.c;
            abstractC7869ud4.e((Math.signum(a2.a) * a2.b * AbstractC2497Ya.a(j3 > 0 ? ((float) j2) / ((float) j3) : 1.0f).a) + a, i2);
            i = i2 + 1;
        }
        AbstractC7869ud abstractC7869ud5 = (AbstractC7869ud) c1476Oe2.P;
        return interfaceC0543Ff0.l(abstractC7869ud5 == null ? null : abstractC7869ud5);
    }

    @Override // defpackage.InterfaceC5370kd
    public final long c() {
        return this.h;
    }

    @Override // defpackage.InterfaceC5370kd
    public final C0897Ip2 d() {
        return this.b;
    }

    @Override // defpackage.InterfaceC5370kd
    public final Object e() {
        return this.g;
    }

    @Override // defpackage.InterfaceC5370kd
    public final AbstractC7869ud f(long j) {
        if (g(j)) {
            return this.f;
        }
        return this.a.s(j, this.d, this.e);
    }
}
