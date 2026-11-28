package defpackage;

import android.content.Context;

/* renamed from: gP0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4313gP0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4313gP0(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4313gP0 c4313gP0 = (C4313gP0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4313gP0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4313gP0 c4313gP0 = new C4313gP0(this.S, cs);
        c4313gP0.R = obj;
        return c4313gP0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        try {
            C3706dz2.a.e(this.S);
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
