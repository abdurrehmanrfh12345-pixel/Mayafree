package defpackage;

/* renamed from: Pk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1602Pk0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ InterfaceC0216Cb1 P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1602Pk0(String str, InterfaceC0216Cb1 interfaceC0216Cb1, float f, int i, int i2) {
        super(2);
        this.O = str;
        this.P = interfaceC0216Cb1;
        this.Q = f;
        this.R = i;
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.R | 1);
        InterfaceC0216Cb1 interfaceC0216Cb1 = this.P;
        float f = this.Q;
        AbstractC4833iT2.c(this.O, interfaceC0216Cb1, f, (TO) obj, h, this.S);
        return C0589Fq2.a;
    }
}
