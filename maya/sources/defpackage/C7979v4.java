package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* renamed from: v4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7979v4 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ C6906qm S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7979v4(C6906qm c6906qm, CS cs, Context context) {
        super(2, cs);
        this.R = context;
        this.S = c6906qm;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C7979v4 c7979v4 = (C7979v4) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c7979v4.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7979v4(this.S, cs, this.R);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C1994Te0 c1994Te0 = C1994Te0.a;
        Context context = this.R;
        String str = this.S.a;
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_free_character", 0);
            if (sharedPreferences.getInt("tries_".concat(str), 0) > 0) {
                sharedPreferences.edit().putString("result_".concat(str), "done").apply();
            }
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
