package defpackage;

/* loaded from: classes.dex */
public final class H90 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1854Rv0 O;
    public final /* synthetic */ String P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H90(C1854Rv0 c1854Rv0, String str, long j, int i, int i2) {
        super(2);
        this.O = c1854Rv0;
        this.P = str;
        this.Q = j;
        this.R = i;
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.R | 1);
        String str = this.P;
        long j = this.Q;
        I90.f(this.O, str, j, (TO) obj, h, this.S);
        return C0589Fq2.a;
    }
}
