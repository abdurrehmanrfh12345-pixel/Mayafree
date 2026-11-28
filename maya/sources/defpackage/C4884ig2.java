package defpackage;

/* renamed from: ig2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4884ig2 implements InterfaceC5370kd {
    public final InterfaceC0601Ft2 a;
    public final C0897Ip2 b;
    public final Object c;
    public final Object d;
    public final AbstractC7869ud e;
    public final AbstractC7869ud f;
    public final AbstractC7869ud g;
    public long h;
    public AbstractC7869ud i;

    public C4884ig2(InterfaceC6370od interfaceC6370od, C0897Ip2 c0897Ip2, Object obj, Object obj2, AbstractC7869ud abstractC7869ud) {
        this.a = interfaceC6370od.a(c0897Ip2);
        this.b = c0897Ip2;
        this.c = obj2;
        this.d = obj;
        this.e = (AbstractC7869ud) c0897Ip2.a.l(obj);
        InterfaceC0543Ff0 interfaceC0543Ff0 = c0897Ip2.a;
        this.f = (AbstractC7869ud) interfaceC0543Ff0.l(obj2);
        this.g = abstractC7869ud != null ? AbstractC5833mT2.s(abstractC7869ud) : ((AbstractC7869ud) interfaceC0543Ff0.l(obj)).c();
        this.h = -1L;
    }

    @Override // defpackage.InterfaceC5370kd
    public final boolean a() {
        return this.a.a();
    }

    @Override // defpackage.InterfaceC5370kd
    public final Object b(long j) {
        if (g(j)) {
            return this.c;
        }
        AbstractC7869ud o = this.a.o(j, this.e, this.f, this.g);
        int b = o.b();
        for (int i = 0; i < b; i++) {
            if (!(!Float.isNaN(o.a(i)))) {
                throw new IllegalStateException("AnimationVector cannot contain a NaN. " + o + ". Animation: " + this + ", playTimeNanos: " + j);
            }
        }
        return this.b.b.l(o);
    }

    @Override // defpackage.InterfaceC5370kd
    public final long c() {
        if (this.h < 0) {
            this.h = this.a.b(this.e, this.f, this.g);
        }
        return this.h;
    }

    @Override // defpackage.InterfaceC5370kd
    public final C0897Ip2 d() {
        return this.b;
    }

    @Override // defpackage.InterfaceC5370kd
    public final Object e() {
        return this.c;
    }

    @Override // defpackage.InterfaceC5370kd
    public final AbstractC7869ud f(long j) {
        if (!g(j)) {
            return this.a.m(j, this.e, this.f, this.g);
        }
        AbstractC7869ud abstractC7869ud = this.i;
        if (abstractC7869ud != null) {
            return abstractC7869ud;
        }
        AbstractC7869ud p = this.a.p(this.e, this.f, this.g);
        this.i = p;
        return p;
    }

    public final String toString() {
        return "TargetBasedAnimation: " + this.d + " -> " + this.c + ",initial velocity: " + this.g + ", duration: " + (c() / 1000000) + " ms,animationSpec: " + this.a;
    }
}
