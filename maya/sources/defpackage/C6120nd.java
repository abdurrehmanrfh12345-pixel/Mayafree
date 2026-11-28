package defpackage;

/* renamed from: nd, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6120nd {
    public final C0897Ip2 a;
    public final Object b;
    public final long c;
    public final InterfaceC0439Ef0 d;
    public final C3419cq1 e;
    public AbstractC7869ud f;
    public long g;
    public long h;
    public final C3419cq1 i;

    public C6120nd(Object obj, C0897Ip2 c0897Ip2, AbstractC7869ud abstractC7869ud, long j, Object obj2, long j2, InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.a = c0897Ip2;
        this.b = obj2;
        this.c = j2;
        this.d = interfaceC0439Ef0;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        this.e = AbstractC6217o03.g(obj, c7562tO2);
        this.f = AbstractC5833mT2.s(abstractC7869ud);
        this.g = j;
        this.h = Long.MIN_VALUE;
        this.i = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
    }

    public final void a() {
        this.i.setValue(Boolean.FALSE);
        this.d.a();
    }
}
