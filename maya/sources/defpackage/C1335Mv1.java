package defpackage;

import android.content.Context;

/* renamed from: Mv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1335Mv1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1335Mv1(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1335Mv1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1335Mv1 c1335Mv1 = new C1335Mv1(this.S, cs);
        c1335Mv1.R = obj;
        return c1335Mv1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C1543Ov1 c1543Ov1 = C1543Ov1.a;
        Context context = this.S;
        if (C1543Ov1.d == null) {
            C1543Ov1.d = context.getApplicationContext();
        }
        try {
            C4946iw1 c4946iw1 = C1543Ov1.e;
            if (c4946iw1 == null || !c4946iw1.a(System.currentTimeMillis()) || TX2.b(C1543Ov1.h(), C1855Rv1.b)) {
                c1543Ov1.e();
            } else {
                C1543Ov1.a();
            }
        } catch (Throwable unused) {
        }
        C1543Ov1 c1543Ov12 = C1543Ov1.a;
        return C1543Ov1.h();
    }
}
