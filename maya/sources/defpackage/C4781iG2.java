package defpackage;

import android.content.Context;

/* renamed from: iG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4781iG2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ O71 T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4781iG2(Context context, O71 o71, String str, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = o71;
        this.U = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4781iG2 c4781iG2 = (C4781iG2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4781iG2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4781iG2 c4781iG2 = new C4781iG2(this.S, this.T, this.U, cs);
        c4781iG2.R = obj;
        return c4781iG2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        Context context = this.S;
        O71 o71 = this.T;
        try {
            Z71.u(Z71.r.l(context), o71.a, this.U);
            G81.o.m(context).f();
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
