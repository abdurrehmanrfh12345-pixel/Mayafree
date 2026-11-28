package defpackage;

/* renamed from: Dz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0416Dz1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ PE P;
    public final /* synthetic */ C8019vE Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ int S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0416Dz1(PE pe, C8019vE c8019vE, String str, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = pe;
        this.Q = c8019vE;
        this.R = str;
        this.S = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                int h = LU2.h(this.S | 1);
                VS2.j(this.P, this.Q, this.R, to, h);
                return C0589Fq2.a;
            default:
                int h2 = LU2.h(this.S | 1);
                VS2.j(this.P, this.Q, this.R, to, h2);
                return C0589Fq2.a;
        }
    }
}
