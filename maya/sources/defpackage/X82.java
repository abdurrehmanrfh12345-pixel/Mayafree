package defpackage;

import java.util.Collections;

/* loaded from: classes.dex */
public final class X82 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ boolean O;
    public final /* synthetic */ boolean P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X82(boolean z, boolean z2) {
        super(1);
        this.O = z;
        this.P = z2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        InterfaceC5721m12 interfaceC5721m12 = (InterfaceC5721m12) obj;
        if (this.O) {
            Y82.a.getClass();
            return Collections.singletonList(new C1955Su1(C8502x92.K, Collections.singletonMap("who", interfaceC5721m12)));
        }
        Y82.a.getClass();
        return TK.m(new C1955Su1(C8502x92.H, Collections.singletonMap("who", interfaceC5721m12)), new C1955Su1(this.P ? C8502x92.I : C8502x92.J));
    }
}
