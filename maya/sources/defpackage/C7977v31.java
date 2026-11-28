package defpackage;

/* renamed from: v31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7977v31 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C7486t52 P;
    public final /* synthetic */ C8720y12 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7977v31(C7486t52 c7486t52, C8720y12 c8720y12, int i) {
        super(1);
        this.O = i;
        this.P = c7486t52;
        this.Q = c8720y12;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.P.put(Integer.valueOf(this.Q.b), bool);
                return C0589Fq2.a;
            default:
                Integer valueOf = Integer.valueOf(this.Q.b);
                this.P.put(valueOf, (String) obj);
                return C0589Fq2.a;
        }
    }
}
