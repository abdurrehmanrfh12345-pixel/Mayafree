package defpackage;

import android.content.Context;

/* renamed from: ri2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7142ri2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7142ri2(Context context, Context context2, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = context2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7142ri2 c7142ri2 = (C7142ri2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7142ri2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7142ri2(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C7892ui2 c7892ui2 = C7892ui2.a;
        C7892ui2.e(this.R, this.S);
        return C0589Fq2.a;
    }
}
