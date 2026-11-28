package defpackage;

import java.util.List;

/* renamed from: t01, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7464t01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5251k90 R;
    public final /* synthetic */ List S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7464t01(C5251k90 c5251k90, List list, CS cs) {
        super(2, cs);
        this.R = c5251k90;
        this.S = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7464t01 c7464t01 = (C7464t01) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7464t01.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7464t01(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        this.R.k(this.S, 1500L);
        return C0589Fq2.a;
    }
}
