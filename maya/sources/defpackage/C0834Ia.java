package defpackage;

/* renamed from: Ia, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0834Ia extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0834Ia(InterfaceC0216Cb1 interfaceC0216Cb1, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = interfaceC0216Cb1;
        this.Q = i;
        this.R = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC1042Ka.b(this.P, to, LU2.h(this.Q | 1), this.R);
                return C0589Fq2.a;
            default:
                AbstractC4839iV0.h(this.P, to, LU2.h(this.Q | 1), this.R);
                return C0589Fq2.a;
        }
    }
}
