package defpackage;

/* renamed from: zg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9132zg0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9132zg0(InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = interfaceC0216Cb1;
        this.Q = z;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                LR2.b(LU2.h(this.R | 1), to, this.P, this.Q);
                return C0589Fq2.a;
            default:
                LR2.b(LU2.h(this.R | 1), to, this.P, this.Q);
                return C0589Fq2.a;
        }
    }
}
