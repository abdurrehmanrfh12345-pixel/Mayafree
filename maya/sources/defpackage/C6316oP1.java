package defpackage;

/* renamed from: oP1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6316oP1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6316oP1(int i, boolean z, boolean z2, boolean z3) {
        super(2);
        this.O = z;
        this.P = z2;
        this.Q = z3;
        this.R = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.R | 1);
        boolean z = this.P;
        boolean z2 = this.Q;
        AbstractC7102rY2.i(this.O, z, z2, (TO) obj, h);
        return C0589Fq2.a;
    }
}
