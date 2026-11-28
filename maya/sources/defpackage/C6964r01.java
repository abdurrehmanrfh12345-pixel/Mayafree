package defpackage;

import java.util.List;

/* renamed from: r01, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6964r01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5251k90 R;
    public final /* synthetic */ List S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6964r01(C5251k90 c5251k90, List list, CS cs) {
        super(2, cs);
        this.R = c5251k90;
        this.S = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6964r01) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6964r01(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return Boolean.valueOf(C5251k90.j(this.R, "front", this.S, "Maya · hello", 24));
    }
}
