package defpackage;

/* loaded from: classes.dex */
public final class G8 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0959Jf0 P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G8(C5802mM c5802mM, int i, int i2) {
        super(2);
        this.O = i2;
        switch (i2) {
            case 1:
                this.P = c5802mM;
                this.Q = i;
                super(2);
                return;
            default:
                float f = M8.c;
                float f2 = M8.d;
                this.P = c5802mM;
                this.Q = i;
                return;
        }
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        int i = this.O;
        TO to = (TO) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                M8.b((C5802mM) this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
            default:
                AbstractC2734a61.a((C5802mM) this.P, to, LU2.h(this.Q | 1));
                return C0589Fq2.a;
        }
    }
}
