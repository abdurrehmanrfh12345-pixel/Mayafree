package defpackage;

/* renamed from: gb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4362gb1 extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public /* synthetic */ float R;
    public final /* synthetic */ InterfaceC0543Ff0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4362gb1(InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        super(3, cs);
        this.S = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        float floatValue = ((Number) obj2).floatValue();
        C4362gb1 c4362gb1 = new C4362gb1(this.S, (CS) obj3);
        c4362gb1.R = floatValue;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4362gb1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.S.l(new Float(this.R));
        return C0589Fq2.a;
    }
}
