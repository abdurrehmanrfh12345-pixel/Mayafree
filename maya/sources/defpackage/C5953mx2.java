package defpackage;

import android.content.Context;

/* renamed from: mx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5953mx2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ C9148zk0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5953mx2(Context context, C9148zk0 c9148zk0, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = c9148zk0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C5953mx2 c5953mx2 = (C5953mx2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c5953mx2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5953mx2(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C0979Jk0.a.i(this.R, this.S.a);
        return C0589Fq2.a;
    }
}
