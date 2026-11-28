package defpackage;

/* loaded from: classes.dex */
public final class W31 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ W31(String str, long j, InterfaceC0439Ef0 interfaceC0439Ef0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = str;
        this.Q = j;
        this.R = interfaceC0439Ef0;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.S | 1);
                long j = this.Q;
                InterfaceC0439Ef0 interfaceC0439Ef0 = this.R;
                Q03.c(this.P, j, interfaceC0439Ef0, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.S | 1);
                long j2 = this.Q;
                InterfaceC0439Ef0 interfaceC0439Ef02 = this.R;
                AbstractC2127Ul1.g(this.P, j2, interfaceC0439Ef02, (TO) obj, h2);
                return C0589Fq2.a;
            case 2:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.S | 1);
                long j3 = this.Q;
                InterfaceC0439Ef0 interfaceC0439Ef03 = this.R;
                AbstractC1073Kh2.j(this.P, j3, interfaceC0439Ef03, (TO) obj, h3);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h4 = LU2.h(this.S | 1);
                long j4 = this.Q;
                InterfaceC0439Ef0 interfaceC0439Ef04 = this.R;
                FU2.l(this.P, j4, interfaceC0439Ef04, (TO) obj, h4);
                return C0589Fq2.a;
        }
    }
}
