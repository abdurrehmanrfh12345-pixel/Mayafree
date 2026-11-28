package defpackage;

/* renamed from: bv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3189bv1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3189bv1(int i, int i2, int i3, boolean z) {
        super(2);
        this.O = i;
        this.P = i2;
        this.Q = z;
        this.R = i3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.R | 1);
        int i = this.P;
        boolean z = this.Q;
        AbstractC3940ev1.e(this.O, i, z, (TO) obj, h);
        return C0589Fq2.a;
    }
}
