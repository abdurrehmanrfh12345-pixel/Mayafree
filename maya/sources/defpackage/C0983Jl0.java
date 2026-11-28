package defpackage;

/* renamed from: Jl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0983Jl0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ long O;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0983Jl0(long j, InterfaceC0216Cb1 interfaceC0216Cb1, float f, int i) {
        super(2);
        this.O = j;
        this.P = interfaceC0216Cb1;
        this.Q = f;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.R | 1);
        AbstractC8582xT2.a(this.Q, h, this.O, (TO) obj, this.P);
        return C0589Fq2.a;
    }
}
