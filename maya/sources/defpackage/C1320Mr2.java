package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;

/* renamed from: Mr2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1320Mr2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C2360Wr2 R;
    public final /* synthetic */ C0801Hr2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1320Mr2(C2360Wr2 c2360Wr2, C0801Hr2 c0801Hr2, CS cs) {
        super(2, cs);
        this.R = c2360Wr2;
        this.S = c0801Hr2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C1320Mr2 c1320Mr2 = (C1320Mr2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c1320Mr2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1320Mr2(this.R, this.S, cs);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(26:1|(3:2|3|4)|(2:5|6)|(23:72|73|(1:75)|76|9|10|11|(1:65)(1:15)|16|17|(1:19)|20|21|22|23|(1:25)|26|(1:60)(1:30)|(1:32)(1:(1:51)(1:(1:53)(1:(1:55)(2:56|(1:58)(1:59)))))|33|(1:35)(2:39|(3:45|46|47))|36|37)|8|9|10|11|(1:13)|65|16|17|(0)|20|21|22|23|(0)|26|(1:28)|60|(0)(0)|33|(0)(0)|36|37) */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00b2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00b3, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0073, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x007b, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e5  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        boolean z;
        Object rk1;
        boolean booleanValue;
        Object rk12;
        Object rk13;
        boolean z2;
        F82 f82;
        ConnectivityManager connectivityManager;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        LX2.c(obj);
        C2360Wr2 c2360Wr2 = this.R;
        c2360Wr2.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        Context context = c2360Wr2.a;
        try {
            z = context.getApplicationContext().getSharedPreferences("maya_update_prefs", 0).getBoolean("auto_download", true);
        } catch (Exception unused) {
            z = true;
        }
        try {
            connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            activeNetwork = connectivityManager.getActiveNetwork();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (activeNetwork != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
            rk1 = Boolean.valueOf(networkCapabilities.hasCapability(12));
            Object obj2 = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj2;
            }
            booleanValue = ((Boolean) rk1).booleanValue();
            ConnectivityManager connectivityManager2 = (ConnectivityManager) context.getSystemService("connectivity");
            rk12 = Boolean.valueOf(!connectivityManager2.isActiveNetworkMetered() && connectivityManager2.getRestrictBackgroundStatus() == 3);
            Object obj3 = Boolean.FALSE;
            if (rk12 instanceof RK1) {
                rk12 = obj3;
            }
            boolean booleanValue2 = ((Boolean) rk12).booleanValue();
            C0801Hr2 c0801Hr2 = this.S;
            int i = c0801Hr2.a;
            rk13 = Long.valueOf(context.getApplicationContext().getSharedPreferences("maya_update_prefs", 0).getLong("auto_attempt_" + i, 0L));
            if (rk13 instanceof RK1) {
                rk13 = 0L;
            }
            long longValue = ((Number) rk13).longValue();
            HU2 c0874Ik = z ? new C0874Ik(1) : !booleanValue ? new C0874Ik(3) : booleanValue2 ? new C0874Ik(2) : (longValue > 0L ? 1 : (longValue == 0L ? 0 : -1)) <= 0 && ((currentTimeMillis - longValue) > 21600000L ? 1 : ((currentTimeMillis - longValue) == 21600000L ? 0 : -1)) < 0 ? new C0874Ik(4) : c2360Wr2.f() < 52428800 ? new C0874Ik(5) : C0770Hk.a;
            z2 = c0874Ik instanceof C0874Ik;
            int i2 = c0801Hr2.a;
            if (z2) {
                M92 m92 = c2360Wr2.e;
                if ((m92.getValue() instanceof FZ) && ((f82 = c2360Wr2.i) == null || !f82.c())) {
                    try {
                        context.getApplicationContext().getSharedPreferences("maya_update_prefs", 0).edit().putLong("auto_attempt_" + i2, currentTimeMillis).apply();
                    } catch (Throwable unused2) {
                    }
                    C2360Wr2.n("UPDATE auto v" + i2 + ": downloading");
                    m92.j(null, new DZ(0.0f, 0L, -1L));
                    c2360Wr2.i = KX2.d(c2360Wr2.h, null, 0, new C1944Sr2(c2360Wr2, c0801Hr2, null), 3);
                }
            } else {
                StringBuilder h = AbstractC1815Rl1.h("UPDATE auto v", i2, ": skip ");
                h.append(AbstractC5894mj.v(((C0874Ik) c0874Ik).a));
                C2360Wr2.n(h.toString());
            }
            return C0589Fq2.a;
        }
        booleanValue = false;
        ConnectivityManager connectivityManager22 = (ConnectivityManager) context.getSystemService("connectivity");
        rk12 = Boolean.valueOf(!connectivityManager22.isActiveNetworkMetered() && connectivityManager22.getRestrictBackgroundStatus() == 3);
        Object obj32 = Boolean.FALSE;
        if (rk12 instanceof RK1) {
        }
        boolean booleanValue22 = ((Boolean) rk12).booleanValue();
        C0801Hr2 c0801Hr22 = this.S;
        int i3 = c0801Hr22.a;
        rk13 = Long.valueOf(context.getApplicationContext().getSharedPreferences("maya_update_prefs", 0).getLong("auto_attempt_" + i3, 0L));
        if (rk13 instanceof RK1) {
        }
        long longValue2 = ((Number) rk13).longValue();
        if (z) {
        }
        z2 = c0874Ik instanceof C0874Ik;
        int i22 = c0801Hr22.a;
        if (z2) {
        }
        return C0589Fq2.a;
    }
}
