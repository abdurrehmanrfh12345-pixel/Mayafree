package defpackage;

/* renamed from: oC, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C6262oC extends AbstractC6012nC {
    public final InterfaceC0959Jf0 Q;

    public C6262oC(InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC5580lT interfaceC5580lT, int i, int i2) {
        super(interfaceC5580lT, i, i2);
        this.Q = interfaceC0959Jf0;
    }

    @Override // defpackage.AbstractC6012nC
    public Object c(TC1 tc1, CS cs) {
        Object j = this.Q.j(tc1, cs);
        return j == EnumC7579tT.N ? j : C0589Fq2.a;
    }

    @Override // defpackage.AbstractC6012nC
    public AbstractC6012nC d(InterfaceC5580lT interfaceC5580lT, int i, int i2) {
        return new C6262oC(this.Q, interfaceC5580lT, i, i2);
    }

    @Override // defpackage.AbstractC6012nC
    public final String toString() {
        return "block[" + this.Q + "] -> " + super.toString();
    }
}
