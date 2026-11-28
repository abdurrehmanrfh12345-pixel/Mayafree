package defpackage;

/* renamed from: aa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2852aa extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2852aa(int i, int i2) {
        super(1);
        this.O = i2;
        this.P = i;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                Boolean j = NQ2.j((C1882Sc0) obj, this.P);
                return Boolean.valueOf(j != null ? j.booleanValue() : false);
            case 1:
                InterfaceC2712a10 interfaceC2712a10 = (InterfaceC2712a10) obj;
                C1779Rc1.r(interfaceC2712a10, this.P, 0L, C5716m02.d(interfaceC2712a10.d()), 0.0f, 0.0f, 0.0f, 0.0f, 240);
                return C0589Fq2.a;
            case 2:
                ((Number) obj).intValue();
                throw new IndexOutOfBoundsException(AbstractC5894mj.l(new StringBuilder("Collection doesn't contain element at index "), this.P, '.'));
            default:
                Boolean j2 = NQ2.j((C1882Sc0) obj, this.P);
                return Boolean.valueOf(j2 != null ? j2.booleanValue() : false);
        }
    }
}
