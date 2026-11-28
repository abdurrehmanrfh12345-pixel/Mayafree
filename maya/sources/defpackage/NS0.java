package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class NS0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ String S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NS0(int i, CS cs, Context context, String str) {
        super(2, cs);
        this.R = context;
        this.S = str;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        NS0 ns0 = (NS0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        ns0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new NS0(this.T, cs, this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        Context context = this.R;
        String str = this.S;
        try {
            context.getApplicationContext().getSharedPreferences("maya_play", 0).edit().putInt("match_size_".concat(str), this.T).apply();
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
