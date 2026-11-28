package defpackage;

/* renamed from: zo0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9164zo0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ EnumC0392Dt1 P;
    public final /* synthetic */ InterfaceC0543Ff0 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9164zo0(EnumC0392Dt1 enumC0392Dt1, InterfaceC0543Ff0 interfaceC0543Ff0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = enumC0392Dt1;
        this.Q = interfaceC0543Ff0;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC0163Bo0.g(this.P, this.Q, to, LU2.h(this.R | 1));
                return C0589Fq2.a;
            default:
                int h = LU2.h(this.R | 1);
                HS2.f(this.P, (C3721e22) this.Q, to, h);
                return C0589Fq2.a;
        }
    }
}
