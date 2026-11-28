package defpackage;

/* renamed from: ef2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3877ef2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4128ff2 O;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3877ef2(C4128ff2 c4128ff2, InterfaceC0216Cb1 interfaceC0216Cb1, float f, long j, int i) {
        super(2);
        this.O = c4128ff2;
        this.P = interfaceC0216Cb1;
        this.Q = f;
        this.R = j;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.S | 1);
        C4128ff2 c4128ff2 = this.O;
        c4128ff2.a(this.Q, h, this.R, (TO) obj, this.P);
        return C0589Fq2.a;
    }
}
