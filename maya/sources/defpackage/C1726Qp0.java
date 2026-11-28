package defpackage;

/* renamed from: Qp0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1726Qp0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ C2142Up0 O;
    public final /* synthetic */ int P;
    public final /* synthetic */ QG1 Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1726Qp0(C2142Up0 c2142Up0, int i, QG1 qg1, long j, String str, String str2) {
        super(1);
        this.O = c2142Up0;
        this.P = i;
        this.Q = qg1;
        this.R = j;
        this.S = str;
        this.T = str2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        byte[] bArr = (byte[]) obj;
        if (this.O.W.get() == this.P && !this.O.Y) {
            QG1 qg1 = this.Q;
            if (!qg1.N) {
                qg1.N = true;
                C2142Up0 c2142Up0 = this.O;
                InterfaceC0543Ff0 interfaceC0543Ff0 = c2142Up0.Q;
                String name = c2142Up0.O.getName();
                long longValue = ((Number) this.O.S.a()).longValue() - this.R;
                int length = this.S.length();
                StringBuilder n = AbstractC8195vw.n("VOICE ", name, " first-audio ms=", longValue);
                n.append(" chars=");
                n.append(length);
                interfaceC0543Ff0.l(n.toString());
                this.O.U.l(this.T);
            }
            this.O.P.l(bArr);
        }
        return C0589Fq2.a;
    }
}
