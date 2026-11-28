package defpackage;

/* renamed from: mb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5864mb1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5864mb1(int i, InterfaceC0439Ef0 interfaceC0439Ef0, String str) {
        super(1);
        this.O = i;
        this.P = str;
        this.Q = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.Q;
        String str = this.P;
        switch (this.O) {
            case 0:
                C6332oT1 c6332oT1 = (C6332oT1) obj;
                WA0[] wa0Arr = AbstractC9081zT1.a;
                AT1 at1 = C8581xT1.n;
                WA0 wa0 = AbstractC9081zT1.a[9];
                at1.a(c6332oT1, Float.valueOf(1.0f));
                AbstractC9081zT1.e(c6332oT1, str);
                c6332oT1.f(AbstractC6082nT1.b, new I0(null, new D4(interfaceC0439Ef0, 10)));
                return c0589Fq2;
            default:
                C6332oT1 c6332oT12 = (C6332oT1) obj;
                AbstractC9081zT1.e(c6332oT12, str);
                c6332oT12.f(AbstractC6082nT1.b, new I0(null, new D4(interfaceC0439Ef0, 11)));
                return c0589Fq2;
        }
    }
}
