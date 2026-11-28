package defpackage;

import java.util.List;

/* renamed from: gQ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4317gQ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C6761qB2 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4317gQ0(C6761qB2 c6761qB2, CS cs) {
        super(2, cs);
        this.R = c6761qB2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4317gQ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4317gQ0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        List list = AbstractC4417gp0.a;
        C6761qB2 c6761qB2 = this.R;
        return AbstractC4417gp0.c(c6761qB2.a, c6761qB2.b.b);
    }
}
