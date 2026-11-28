package defpackage;

/* renamed from: re, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7123re extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7123re(int i, int i2, int i3, long j, String str) {
        super(2);
        this.O = i3;
        this.P = i;
        this.Q = str;
        this.R = j;
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.S | 1);
                String str = (String) this.Q;
                long j = this.R;
                AbstractC7582tT2.b(this.P, str, j, (TO) obj, h);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.S | 1);
                String str2 = (String) this.Q;
                long j2 = this.R;
                AbstractC2787aJ2.b(this.P, str2, j2, (TO) obj, h2);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.S | 1);
                int i = this.P;
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.Q;
                NJ2.a(this.R, i, interfaceC0439Ef0, (TO) obj, h3);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7123re(int i, int i2, long j, InterfaceC0439Ef0 interfaceC0439Ef0) {
        super(2);
        this.O = 2;
        this.R = j;
        this.P = i;
        this.Q = interfaceC0439Ef0;
        this.S = i2;
    }
}
