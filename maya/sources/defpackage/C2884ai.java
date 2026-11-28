package defpackage;

/* renamed from: ai, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2884ai extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ O8 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2884ai() {
        super(2);
        this.O = 0;
        this.P = C7363sb1.b0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                return Integer.valueOf(this.P.a(0, ((Number) obj).intValue(), (HD0) obj2));
            default:
                int i = (int) (((C0411Dy0) obj).a >> 32);
                return new C8454wy0(MX2.a(this.P.a(0, i, (HD0) obj2), 0));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2884ai(O8 o8) {
        super(2);
        this.O = 1;
        this.P = o8;
    }
}
