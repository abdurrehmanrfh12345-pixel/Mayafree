package defpackage;

import android.content.Context;

/* renamed from: g11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4217g11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4217g11(Context context, long j, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4217g11 c4217g11 = (C4217g11) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4217g11.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4217g11(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        AbstractC8195vw.e(0, this.R, "maya_agentic_gift").putLong("said_for_until", this.S).apply();
        return C0589Fq2.a;
    }
}
