package defpackage;

/* renamed from: w70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8242w70 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ U80 P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C8242w70(U80 u80, AbstractC5016jD0 abstractC5016jD0, InterfaceC0439Ef0 interfaceC0439Ef0, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = u80;
        this.Q = (InterfaceC0439Ef0) abstractC5016jD0;
        this.R = interfaceC0439Ef0;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC8992z70.f(this.P, (E0) this.Q, this.R, to, LU2.h(this.S | 1));
                return C0589Fq2.a;
            default:
                XS1.c(this.P, (C6819qQ0) this.Q, this.R, to, LU2.h(this.S | 1));
                return C0589Fq2.a;
        }
    }
}
