package defpackage;

/* renamed from: fO0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4058fO0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ TM0 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ InterfaceC0439Ef0 S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4058fO0(TM0 tm0, String str, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = tm0;
        this.Q = str;
        this.R = str2;
        this.S = interfaceC0439Ef0;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.T | 1);
                String str = this.R;
                InterfaceC0439Ef0 interfaceC0439Ef0 = this.S;
                AbstractC5967n03.d(this.P, this.Q, str, interfaceC0439Ef0, (TO) obj, h);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.T | 1);
                String str2 = this.R;
                InterfaceC0439Ef0 interfaceC0439Ef02 = this.S;
                AbstractC5967n03.d(this.P, this.Q, str2, interfaceC0439Ef02, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }
}
