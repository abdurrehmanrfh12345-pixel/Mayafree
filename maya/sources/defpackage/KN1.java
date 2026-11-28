package defpackage;

/* loaded from: classes.dex */
public final class KN1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ long O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KN1(long j, boolean z, boolean z2, int i) {
        super(2);
        this.O = j;
        this.P = z;
        this.Q = z2;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.R | 1);
        boolean z = this.P;
        boolean z2 = this.Q;
        AbstractC5853mY2.b(this.O, z, z2, (TO) obj, h);
        return C0589Fq2.a;
    }
}
