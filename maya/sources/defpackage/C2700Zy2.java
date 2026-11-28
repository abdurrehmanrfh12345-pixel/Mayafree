package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;

/* renamed from: Zy2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2700Zy2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public IW1 R;
    public boolean S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ SharedPreferences W;
    public final /* synthetic */ boolean X = true;
    public final /* synthetic */ boolean Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2700Zy2(Context context, SharedPreferences sharedPreferences, boolean z, CS cs) {
        super(2, cs);
        this.V = context;
        this.W = sharedPreferences;
        this.Y = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2700Zy2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2700Zy2 c2700Zy2 = new C2700Zy2(this.V, this.W, this.Y, cs);
        c2700Zy2.U = obj;
        return c2700Zy2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:1|(1:2)|(1:(1:(16:6|7|8|9|10|(1:12)|13|14|15|16|17|18|(4:(1:29)(1:36)|(1:31)(1:35)|(1:33)|34)(1:22)|23|24|25)(2:41|42))(2:43|44))(5:51|52|53|54|(1:56))|45|(2:47|(1:49)(2:50|8))|9|10|(0)|13|14|15|16|17|18|(0)|(0)(0)|(0)(0)|(0)|34|23|24|25) */
    /* JADX WARN: Can't wrap try/catch for region: R(22:1|2|(1:(1:(16:6|7|8|9|10|(1:12)|13|14|15|16|17|18|(4:(1:29)(1:36)|(1:31)(1:35)|(1:33)|34)(1:22)|23|24|25)(2:41|42))(2:43|44))(5:51|52|53|54|(1:56))|45|(2:47|(1:49)(2:50|8))|9|10|(0)|13|14|15|16|17|18|(0)|(0)(0)|(0)(0)|(0)|34|23|24|25) */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        boolean z;
        boolean z2;
        boolean z3;
        String concat;
        InterfaceC7329sT interfaceC7329sT;
        IW1 d;
        boolean z4;
        boolean z5;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.U;
            d = IW1.g.d(this.V);
            this.U = interfaceC7329sT;
            this.R = d;
            this.T = 1;
            obj = AbstractC7070rQ2.i(d.f, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z5 = this.S;
                LX2.c(obj);
                z4 = z5;
                rk1 = Boolean.valueOf(z4);
                Object obj2 = Boolean.TRUE;
                if (rk1 instanceof RK1) {
                    rk1 = obj2;
                }
                boolean booleanValue = ((Boolean) rk1).booleanValue();
                this.W.edit().putBoolean("done_5_2_35", true).apply();
                File file = W5.a;
                z = !this.X;
                z2 = !this.Y;
                z3 = !booleanValue;
                if (!z || z2 || z3) {
                    concat = "WAKE comeback: switched back on ".concat(SK.R(AbstractC6140ni.v(new String[]{!z ? "auto_start" : null, !z2 ? "saver_keep_wake" : null, z3 ? "start_on_boot" : null}), " ", null, null, null, 62));
                } else {
                    concat = "WAKE comeback: nothing was off";
                }
                W5.c(concat);
                return C0589Fq2.a;
            }
            d = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.U;
            LX2.c(obj);
        }
        z4 = ((V41) obj).y;
        if (!z4) {
            this.U = interfaceC7329sT;
            this.R = null;
            this.S = z4;
            this.T = 2;
            if (d.Q(true, this) == enumC7579tT) {
                return enumC7579tT;
            }
            z5 = z4;
            z4 = z5;
        }
        rk1 = Boolean.valueOf(z4);
        Object obj22 = Boolean.TRUE;
        if (rk1 instanceof RK1) {
        }
        boolean booleanValue2 = ((Boolean) rk1).booleanValue();
        this.W.edit().putBoolean("done_5_2_35", true).apply();
        File file2 = W5.a;
        z = !this.X;
        z2 = !this.Y;
        z3 = !booleanValue2;
        if (z) {
        }
        concat = "WAKE comeback: switched back on ".concat(SK.R(AbstractC6140ni.v(new String[]{!z ? "auto_start" : null, !z2 ? "saver_keep_wake" : null, z3 ? "start_on_boot" : null}), " ", null, null, null, 62));
        W5.c(concat);
        return C0589Fq2.a;
    }
}
