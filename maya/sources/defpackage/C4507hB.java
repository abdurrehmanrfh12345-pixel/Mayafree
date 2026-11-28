package defpackage;

/* renamed from: hB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4507hB extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC7329sT P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4507hB(AS as, int i) {
        super(1);
        this.O = i;
        this.P = as;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                KX2.d(this.P, null, 0, new C4256gB((KY1) obj, null), 3);
                return C0589Fq2.a;
            default:
                KX2.d(this.P, null, 0, new C4309gO0(((Number) obj).intValue(), null), 3);
                return C0589Fq2.a;
        }
    }
}
