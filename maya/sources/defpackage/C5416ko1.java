package defpackage;

/* renamed from: ko1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5416ko1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ C7121rd1 Q;
    public final /* synthetic */ C2895ak2 R;
    public final /* synthetic */ InterfaceC5352kY1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5416ko1(boolean z, boolean z2, C7121rd1 c7121rd1, C2895ak2 c2895ak2, InterfaceC5352kY1 interfaceC5352kY1) {
        super(2);
        this.O = z;
        this.P = z2;
        this.Q = c7121rd1;
        this.R = c2895ak2;
        this.S = interfaceC5352kY1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
            to.V();
        } else {
            C5165jo1.a.a(this.O, this.P, this.Q, null, this.R, this.S, 0.0f, 0.0f, to, 100663296, 200);
        }
        return C0589Fq2.a;
    }
}
