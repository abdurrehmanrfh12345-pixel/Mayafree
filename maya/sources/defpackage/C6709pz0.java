package defpackage;

/* renamed from: pz0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6709pz0 extends DS {
    public int Q;
    public final /* synthetic */ InterfaceC0959Jf0 R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6709pz0(CS cs, InterfaceC5580lT interfaceC5580lT, InterfaceC0959Jf0 interfaceC0959Jf0, Object obj) {
        super(cs, interfaceC5580lT);
        this.R = interfaceC0959Jf0;
        this.S = obj;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        int i = this.Q;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("This coroutine had already completed".toString());
            }
            this.Q = 2;
            LX2.c(obj);
            return obj;
        }
        this.Q = 1;
        LX2.c(obj);
        InterfaceC0959Jf0 interfaceC0959Jf0 = this.R;
        AbstractC1416Np2.h(2, interfaceC0959Jf0);
        return interfaceC0959Jf0.j(this.S, this);
    }
}
