package defpackage;

/* renamed from: vD1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8017vD1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ float O;
    public final /* synthetic */ ZG P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8017vD1(float f, ZG zg, int i) {
        super(1);
        this.O = f;
        this.P = zg;
        this.Q = i;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        Float valueOf = Float.valueOf(this.O);
        ZG zg = this.P;
        C5768mD1 c5768mD1 = new C5768mD1(((Number) BU2.n(valueOf, zg)).floatValue(), zg, this.Q);
        WA0[] wa0Arr = AbstractC9081zT1.a;
        AT1 at1 = C8581xT1.c;
        WA0 wa0 = AbstractC9081zT1.a[1];
        at1.a((C6332oT1) obj, c5768mD1);
        return C0589Fq2.a;
    }
}
