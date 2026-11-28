package defpackage;

import android.content.Context;

/* renamed from: lG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5531lG2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ VC1 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5531lG2(Context context, VC1 vc1, String str, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = vc1;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5531lG2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5531lG2 c5531lG2 = new C5531lG2(this.S, this.T, this.U, cs);
        c5531lG2.R = obj;
        return c5531lG2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        Context context = this.S;
        VC1 vc1 = this.T;
        String str = this.U;
        try {
            C0555Fi0 c0555Fi0 = G81.o;
            c0555Fi0.m(context).m(vc1.a, str, true);
            c0555Fi0.m(context).f();
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return new SK1(rk1);
    }
}
