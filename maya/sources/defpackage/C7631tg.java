package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Set;

/* renamed from: tg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7631tg extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ C2313Wg T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7631tg(boolean z, Context context, C2313Wg c2313Wg, CS cs) {
        super(2, cs);
        this.R = z;
        this.S = context;
        this.T = c2313Wg;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7631tg) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7631tg(this.R, this.S, this.T, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        if (r9 < 2592000000L) goto L16;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        LX2.c(obj);
        long currentTimeMillis = System.currentTimeMillis();
        Set set = AbstractC2209Vg.a;
        C4625he1 c4625he1 = C6444ov1.a;
        boolean z = false;
        boolean z2 = C6444ov1.e(this.S) != null;
        C2313Wg c2313Wg = this.T;
        boolean z3 = c2313Wg.a.getBoolean("home_card_gone", false);
        SharedPreferences sharedPreferences = c2313Wg.a;
        long j = sharedPreferences.getLong("home_card_at", 0L);
        if (this.R && !z2 && !z3) {
            if (j != 0) {
                long j2 = currentTimeMillis - j;
                if (0 <= j2) {
                }
            }
            z = true;
        }
        if (z && sharedPreferences.getLong("home_card_at", 0L) == 0) {
            sharedPreferences.edit().putLong("home_card_at", currentTimeMillis).apply();
        }
        return Boolean.valueOf(z);
    }
}
