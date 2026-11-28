package defpackage;

/* renamed from: Ho, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0786Ho extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C3150bl2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0786Ho(C3150bl2 c3150bl2, int i) {
        super(0);
        this.O = i;
        this.P = c3150bl2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C2228Vk2 c2228Vk2;
        switch (this.O) {
            case 0:
                C3150bl2 c3150bl2 = this.P;
                return Boolean.valueOf(c3150bl2 != null ? ((Boolean) new C0786Ho(c3150bl2, 2).a()).booleanValue() : false);
            case 1:
                C3150bl2 c3150bl22 = this.P;
                return Boolean.valueOf(c3150bl22 != null ? ((Boolean) new C0786Ho(c3150bl22, 2).a()).booleanValue() : false);
            default:
                C3150bl2 c3150bl23 = this.P;
                C9119zd c9119zd = c3150bl23.c;
                C2332Wk2 c2332Wk2 = (C2332Wk2) c3150bl23.b.getValue();
                return Boolean.valueOf(TX2.b(c9119zd, (c2332Wk2 == null || (c2228Vk2 = c2332Wk2.a) == null) ? null : c2228Vk2.a));
        }
    }
}
