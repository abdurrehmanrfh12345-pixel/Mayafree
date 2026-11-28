package defpackage;

/* renamed from: eP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3812eP1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C0692Gq1 O;
    public final /* synthetic */ float P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3812eP1(C0692Gq1 c0692Gq1, float f, InterfaceC0216Cb1 interfaceC0216Cb1, int i) {
        super(2);
        this.O = c0692Gq1;
        this.P = f;
        this.Q = interfaceC0216Cb1;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.R | 1);
        InterfaceC0216Cb1 interfaceC0216Cb1 = this.Q;
        AbstractC7102rY2.f(this.O, this.P, interfaceC0216Cb1, (TO) obj, h);
        return C0589Fq2.a;
    }
}
