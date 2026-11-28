package defpackage;

import android.content.Context;

/* renamed from: Jz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1041Jz2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1041Jz2(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1041Jz2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1041Jz2 c1041Jz2 = new C1041Jz2(this.S, cs);
        c1041Jz2.R = obj;
        return c1041Jz2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            C1248Lz2 c1248Lz2 = C1248Lz2.a;
            rk1 = C1248Lz2.a(this.S);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (SK1.a(rk1) == null) {
            return rk1;
        }
        C1248Lz2 c1248Lz22 = C1248Lz2.a;
        return C1248Lz2.f();
    }
}
