package defpackage;

/* renamed from: vn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8159vn extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8159vn(Object obj, boolean z, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.S = obj;
        this.P = z;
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
                PU2.a(this.P, (InterfaceC0439Ef0) this.S, to, this.Q | 1, this.R);
                return C0589Fq2.a;
            case 1:
                HS2.d((InterfaceC0543Ff0) this.S, this.P, to, LU2.h(this.Q | 1), this.R);
                return C0589Fq2.a;
            case 2:
                YS2.c((String) this.S, this.P, to, LU2.h(this.Q | 1), this.R);
                return C0589Fq2.a;
            default:
                AbstractC5466l02.b(this.P, (C5802mM) ((InterfaceC0959Jf0) this.S), to, LU2.h(this.Q | 1), this.R);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8159vn(boolean z, InterfaceC0751Hf0 interfaceC0751Hf0, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = z;
        this.S = interfaceC0751Hf0;
        this.Q = i;
        this.R = i2;
    }
}
