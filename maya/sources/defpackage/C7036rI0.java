package defpackage;

/* renamed from: rI0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7036rI0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C7286sI0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7036rI0(C7286sI0 c7286sI0, CS cs) {
        super(2, cs);
        this.S = c7286sI0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7036rI0 c7036rI0 = (C7036rI0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7036rI0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7036rI0 c7036rI0 = new C7036rI0(this.S, cs);
        c7036rI0.R = obj;
        return c7036rI0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.R;
        C7286sI0 c7286sI0 = this.S;
        if (c7286sI0.N.d.compareTo(EnumC6037nI0.O) >= 0) {
            c7286sI0.N.a(c7286sI0);
        } else {
            AbstractC3599dY2.b(interfaceC7329sT.i(), null);
        }
        return C0589Fq2.a;
    }
}
