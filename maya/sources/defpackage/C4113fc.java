package defpackage;

/* renamed from: fc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4113fc extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ InterfaceC9141zi1 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4113fc(InterfaceC9141zi1 interfaceC9141zi1, boolean z, boolean z2) {
        super(1);
        this.O = interfaceC9141zi1;
        this.P = z;
        this.Q = z2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C6332oT1 c6332oT1 = (C6332oT1) obj;
        long a = this.O.a();
        c6332oT1.f(AbstractC6328oS1.c, new C6078nS1(this.P ? EnumC2230Vl0.O : EnumC2230Vl0.P, a, this.Q ? 1 : 3, HO2.f(a)));
        return C0589Fq2.a;
    }
}
