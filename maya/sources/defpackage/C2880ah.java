package defpackage;

/* renamed from: ah, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2880ah extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C2880ah(boolean z, AbstractC5016jD0 abstractC5016jD0, AbstractC5016jD0 abstractC5016jD02, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = z;
        this.Q = (InterfaceC0439Ef0) abstractC5016jD0;
        this.R = (InterfaceC0439Ef0) abstractC5016jD02;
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
                JT2.a(this.P, (KU0) this.Q, (C8584xU0) this.R, to, h);
                return C0589Fq2.a;
            case 1:
                int h2 = LU2.h(this.S | 1);
                JT2.a(this.P, (KU0) this.Q, (C8584xU0) this.R, to, h2);
                return C0589Fq2.a;
            case 2:
                int h3 = LU2.h(this.S | 1);
                JT2.a(this.P, (KU0) this.Q, (C8584xU0) this.R, to, h3);
                return C0589Fq2.a;
            default:
                int h4 = LU2.h(this.S | 1);
                AbstractC5285kH2.b(this.P, (KU0) this.Q, (KU0) this.R, to, h4);
                return C0589Fq2.a;
        }
    }
}
