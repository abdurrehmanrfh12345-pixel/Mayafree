package defpackage;

/* renamed from: oz0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6459oz0 extends PK1 {
    public int O;
    public final /* synthetic */ InterfaceC0959Jf0 P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6459oz0(CS cs, InterfaceC0959Jf0 interfaceC0959Jf0, Object obj) {
        super(cs);
        this.P = interfaceC0959Jf0;
        this.Q = obj;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        int i = this.O;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.O = 2;
            LX2.c(obj);
            return obj;
        }
        this.O = 1;
        LX2.c(obj);
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.P;
        AbstractC1416Np2.h(2, interfaceC0959Jf0);
        return interfaceC0959Jf0.j(this.Q, this);
    }
}
