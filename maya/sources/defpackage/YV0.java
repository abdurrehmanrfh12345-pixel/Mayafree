package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes.dex */
public final class YV0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public String R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YV0(Context context, CS cs) {
        super(2, cs);
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((YV0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        YV0 yv0 = new YV0(this.U, cs);
        yv0.T = obj;
        return yv0;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0096  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        LA2 la2;
        Throwable th;
        String str;
        Object rk1;
        Object e;
        String str2;
        String str3;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            LL0 ll0 = new LL0(this.U.getApplicationContext());
            LA2 la22 = new LA2(ll0);
            String format = new SimpleDateFormat("hh:mm a", Locale.getDefault()).format(new Date());
            try {
                this.T = la22;
                this.R = format;
                this.S = 1;
                Object e2 = ll0.e(4000L, this);
                if (e2 == enumC7579tT) {
                    return enumC7579tT;
                }
                la2 = la22;
                obj = e2;
                str = format;
            } catch (Throwable th2) {
                la2 = la22;
                th = th2;
                str = format;
                rk1 = new RK1(th);
                if (rk1 instanceof RK1) {
                }
                String str4 = (String) rk1;
                XV0 xv0 = new XV0(la2, null);
                this.T = str;
                this.R = str4;
                this.S = 2;
                e = AbstractC6067nP2.e(4000L, xv0, this);
                if (e == enumC7579tT) {
                }
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = this.R;
                str = (String) this.T;
                LX2.c(obj);
                str3 = (String) obj;
                if (str3 == null) {
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    if (!AbstractC2396Xa2.p(str3)) {
                        MayaForegroundService.G6 = str3;
                        MayaForegroundService.H6 = System.currentTimeMillis();
                    }
                } else {
                    C3160bo0 c3160bo02 = MayaForegroundService.p5;
                    str3 = MayaForegroundService.G6;
                    if (str3 == null || System.currentTimeMillis() - MayaForegroundService.H6 >= 1800000) {
                        str3 = null;
                    }
                }
                M92 m92 = MayaForegroundService.E6;
                C3160bo0 c3160bo03 = MayaForegroundService.p5;
                String g = C3160bo0.g(str, str2, str3);
                m92.getClass();
                m92.j(null, g);
                return C0589Fq2.a;
            }
            str = this.R;
            la2 = (LA2) this.T;
            try {
                LX2.c(obj);
            } catch (Throwable th3) {
                th = th3;
                rk1 = new RK1(th);
                if (rk1 instanceof RK1) {
                }
                String str42 = (String) rk1;
                XV0 xv02 = new XV0(la2, null);
                this.T = str;
                this.R = str42;
                this.S = 2;
                e = AbstractC6067nP2.e(4000L, xv02, this);
                if (e == enumC7579tT) {
                }
            }
        }
        rk1 = (String) obj;
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        String str422 = (String) rk1;
        XV0 xv022 = new XV0(la2, null);
        this.T = str;
        this.R = str422;
        this.S = 2;
        e = AbstractC6067nP2.e(4000L, xv022, this);
        if (e == enumC7579tT) {
            return enumC7579tT;
        }
        str2 = str422;
        obj = e;
        str3 = (String) obj;
        if (str3 == null) {
        }
        M92 m922 = MayaForegroundService.E6;
        C3160bo0 c3160bo032 = MayaForegroundService.p5;
        String g2 = C3160bo0.g(str, str2, str3);
        m922.getClass();
        m922.j(null, g2);
        return C0589Fq2.a;
    }
}
