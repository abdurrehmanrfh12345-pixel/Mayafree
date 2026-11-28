package defpackage;

import android.content.Context;

/* renamed from: cG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3276cG2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ QO0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3276cG2(Context context, QO0 qo0, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = qo0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C3276cG2 c3276cG2 = (C3276cG2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c3276cG2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3276cG2 c3276cG2 = new C3276cG2(this.S, this.T, cs);
        c3276cG2.R = obj;
        return c3276cG2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        try {
            TO0.h.l(this.S).d(this.T.a);
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
