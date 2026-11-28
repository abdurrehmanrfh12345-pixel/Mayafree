package defpackage;

/* renamed from: wM0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8302wM0 extends AbstractC8443wv1 {
    public final /* synthetic */ int b;
    public final Object c;

    public /* synthetic */ C8302wM0(Object obj, int i) {
        this.b = i;
        this.c = obj;
    }

    @Override // defpackage.AbstractC8443wv1
    public final HD0 b() {
        switch (this.b) {
            case 0:
                return ((AbstractC8052vM0) this.c).getLayoutDirection();
            default:
                return ((C4105fa) ((InterfaceC1723Qo1) this.c)).getLayoutDirection();
        }
    }

    @Override // defpackage.AbstractC8443wv1
    public final int c() {
        switch (this.b) {
            case 0:
                return ((AbstractC8052vM0) this.c).m0();
            default:
                return ((C4105fa) ((InterfaceC1723Qo1) this.c)).getRoot().k0.r.N;
        }
    }
}
