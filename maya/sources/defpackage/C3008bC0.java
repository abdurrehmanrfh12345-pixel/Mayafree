package defpackage;

import android.content.Context;

/* renamed from: bC0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3008bC0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3008bC0(Context context, CS cs) {
        super(2, cs);
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C3008bC0 c3008bC0 = (C3008bC0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c3008bC0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3008bC0 c3008bC0 = new C3008bC0(this.S, cs);
        c3008bC0.R = obj;
        return c3008bC0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        try {
            AS as = AbstractC3759eC0.a;
            this.S.getApplicationContext().getSharedPreferences("maya_key_standing", 0).edit().putLong("told_at", System.currentTimeMillis()).apply();
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
