package defpackage;

/* renamed from: qU0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6835qU0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ String P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ InterfaceC7329sT R;
    public final /* synthetic */ C5129jf1 S;
    public final /* synthetic */ C5218k10 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6835qU0(boolean z, String str, long j, InterfaceC7329sT interfaceC7329sT, C5129jf1 c5129jf1, C5218k10 c5218k10) {
        super(2);
        this.O = z;
        this.P = str;
        this.Q = j;
        this.R = interfaceC7329sT;
        this.S = c5129jf1;
        this.T = c5218k10;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
            to.V();
        } else if (this.O) {
            C5129jf1 c5129jf1 = this.S;
            C5218k10 c5218k10 = this.T;
            InterfaceC7329sT interfaceC7329sT = this.R;
            String str = this.P;
            J03.d(str, this.Q, new C6585pU0(interfaceC7329sT, str, c5129jf1, c5218k10, 0), to, 0);
        }
        return C0589Fq2.a;
    }
}
