package defpackage;

/* renamed from: uS1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7827uS1 extends AbstractC5016jD0 implements InterfaceC1270Mf0 {
    public final /* synthetic */ C8827yS1 O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7827uS1(C8827yS1 c8827yS1) {
        super(6);
        this.O = c8827yS1;
    }

    @Override // defpackage.InterfaceC1270Mf0
    public final Object g(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        GD0 gd0 = (GD0) obj2;
        long j = ((C7891ui1) obj3).a;
        long j2 = ((C7891ui1) obj4).a;
        C8827yS1 c8827yS1 = this.O;
        long a = C8827yS1.a(c8827yS1, gd0, j);
        long a2 = C8827yS1.a(c8827yS1, gd0, j2);
        c8827yS1.l(booleanValue);
        return Boolean.valueOf(c8827yS1.o(a, a2, ((Boolean) obj5).booleanValue(), (XR1) obj6));
    }
}
