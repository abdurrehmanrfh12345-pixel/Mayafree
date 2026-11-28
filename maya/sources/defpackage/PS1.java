package defpackage;

/* loaded from: classes.dex */
public final class PS1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C4832iT1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ PS1(C4832iT1 c4832iT1, int i) {
        super(1);
        this.O = i;
        this.P = c4832iT1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        Object value;
        switch (this.O) {
            case 0:
                JS1 js1 = JS1.a;
                JS1.c = true;
                return new O2(this.P, 15);
            case 1:
                this.P.f = (C3680dt0) obj;
                return C0589Fq2.a;
            default:
                String str = (String) obj;
                M92 m92 = this.P.h;
                do {
                    value = m92.getValue();
                } while (!m92.h(value, C5582lT1.a((C5582lT1) value, null, null, null, 0.0f, 0, null, null, null, null, str, 511)));
                return C0589Fq2.a;
        }
    }
}
