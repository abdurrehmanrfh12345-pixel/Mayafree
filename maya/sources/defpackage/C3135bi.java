package defpackage;

/* renamed from: bi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3135bi extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2553Yo P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3135bi(C2553Yo c2553Yo, int i) {
        super(2);
        this.O = i;
        this.P = c2553Yo;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                return Integer.valueOf(this.P.a(0, ((Number) obj).intValue()));
            default:
                return new C8454wy0(MX2.a(0, this.P.a(0, (int) (4294967295L & ((C0411Dy0) obj).a))));
        }
    }
}
