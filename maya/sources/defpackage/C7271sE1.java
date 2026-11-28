package defpackage;

/* renamed from: sE1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7271sE1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0959Jf0 P;
    public final /* synthetic */ float Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7271sE1(K k, float f, int i) {
        super(1);
        this.O = i;
        this.P = k;
        this.Q = f;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                Float valueOf = Float.valueOf(this.Q);
                return (Float) this.P.j((String) obj, valueOf);
            default:
                Float valueOf2 = Float.valueOf(this.Q);
                return (Float) this.P.j((String) obj, valueOf2);
        }
    }
}
