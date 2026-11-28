package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import java.io.File;

/* renamed from: n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5962n extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public boolean R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5962n(Context context, CS cs) {
        super(2, cs);
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5962n) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5962n c5962n = new C5962n(this.U, cs);
        c5962n.T = obj;
        return c5962n;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        boolean z;
        boolean z2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        boolean z3 = true;
        if (i == 0) {
            LX2.c(obj);
            Context context = this.U;
            if (context.checkSelfPermission("android.permission.WRITE_SECURE_SETTINGS") != 0) {
                return Boolean.FALSE;
            }
            C1727Qp1 k = UG.k(context);
            String str = (String) k.N;
            String str2 = (String) k.O;
            ContentResolver contentResolver = context.getContentResolver();
            try {
                Settings.Secure.putString(contentResolver, "enabled_accessibility_services", AbstractC6571pQ2.k(Settings.Secure.getString(contentResolver, "enabled_accessibility_services"), str, str2));
                rk1 = Boolean.valueOf(Settings.Secure.putInt(contentResolver, "accessibility_enabled", 1));
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            z = !(rk1 instanceof RK1);
            if (z) {
                this.R = z;
                this.S = 1;
                Object m = UG.m(4000L, this);
                if (m == enumC7579tT) {
                    return enumC7579tT;
                }
                z2 = z;
                obj = m;
            }
            z3 = false;
            z2 = z;
            File file = W5.a;
            W5.c("A11Y turn-on wrote=" + z2 + " back=" + z3);
            return Boolean.valueOf(z3);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z2 = this.R;
        LX2.c(obj);
        if (!((Boolean) obj).booleanValue()) {
            z = z2;
            z3 = false;
            z2 = z;
        }
        File file2 = W5.a;
        W5.c("A11Y turn-on wrote=" + z2 + " back=" + z3);
        return Boolean.valueOf(z3);
    }
}
