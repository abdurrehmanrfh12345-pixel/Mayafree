package defpackage;

/* renamed from: nB, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6008nB extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C6008nB(String str, String str2, AbstractC5016jD0 abstractC5016jD0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = str;
        this.Q = str2;
        this.R = (InterfaceC0439Ef0) abstractC5016jD0;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int h = LU2.h(this.S | 1);
                AbstractC3102bZ2.a(this.P, this.Q, (GU0) this.R, to, h);
                return C0589Fq2.a;
            case 1:
                int h2 = LU2.h(this.S | 1);
                GZ2.b(this.P, this.Q, (GU0) this.R, to, h2);
                return C0589Fq2.a;
            case 2:
                int h3 = LU2.h(this.S | 1);
                AbstractC6603pY2.d(this.P, this.Q, (C9084zU0) this.R, to, h3);
                return C0589Fq2.a;
            default:
                int h4 = LU2.h(this.S | 1);
                AbstractC5967n03.a(this.P, this.Q, (GU0) this.R, to, h4);
                return C0589Fq2.a;
        }
    }
}
