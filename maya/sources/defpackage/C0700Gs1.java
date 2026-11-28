package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.List;
import org.json.JSONObject;

/* renamed from: Gs1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0700Gs1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ C1631Pr1 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0700Gs1(Context context, C1631Pr1 c1631Pr1, String str, String str2, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = c1631Pr1;
        this.T = str;
        this.U = str2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0700Gs1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0700Gs1(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C0284Cs1 c0284Cs1;
        String g;
        Object rk1;
        C3673dr1 k;
        LX2.c(obj);
        List list = V61.a;
        String str = this.T;
        boolean c = V61.c(str);
        C1631Pr1 c1631Pr1 = this.S;
        if (c) {
            if (V61.b(str)) {
                JSONObject s = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("Ye file Termux ke private folder me hai (", str, "): wahan tak main nahi pahunch sakti. Pehle termux_run se use phone ki storage me copy karo (jaise /sdcard/Maya/), phir naye path se bhejo."), false);
                if (!AbstractC2396Xa2.p("blocked_by_os")) {
                    s.put("_reason", "blocked_by_os");
                }
                return new C0388Ds1(s);
            }
            String e = V61.e(str);
            if (e == null) {
                e = str;
            }
            File file = new File(e);
            try {
                rk1 = Boolean.valueOf(file.isFile() && file.canRead());
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj2;
            }
            if (((Boolean) rk1).booleanValue() && (k = c1631Pr1.k(Uri.fromFile(file))) != null) {
                c0284Cs1 = new C0284Cs1(k);
                return c0284Cs1;
            }
        }
        C4493h71 c4493h71 = new C4493h71(this.R);
        if (!c4493h71.d()) {
            JSONObject s2 = AbstractC8195vw.s("success", "message", "Gallery/files ki permission OFF hai: Settings > Permissions me 'Gallery & files' allow karo, phir file dhoondh ke PC ko bhej dungi. Ya PC hub me 'PC ko file bhejo' se khud chuno.", false);
            if (!AbstractC2396Xa2.p("needs_permission")) {
                s2.put("_reason", "needs_permission");
            }
            return new C0388Ds1(s2);
        }
        String str2 = this.U;
        C4242g71 h = TX2.b(str2, "screenshot") ? c4493h71.h(0L) : V61.c(str) ? c4493h71.e(str) : c4493h71.c(str, AbstractC1417Nq.i(str2));
        if (h == null) {
            if (AbstractC2396Xa2.p(str)) {
                g = AbstractC1815Rl1.g("Bhejne layak koi ", TX2.b(str2, "screenshot") ? "screenshot" : "file", " nahi mili.");
            } else {
                g = AbstractC1815Rl1.g("'", str, "' naam ki koi file nahi mili. Naam ya path ek baar check karo.");
            }
            JSONObject s3 = AbstractC8195vw.s("success", "message", g, false);
            if (!AbstractC2396Xa2.p("not_found")) {
                s3.put("_reason", "not_found");
            }
            return new C0388Ds1(s3);
        }
        C3673dr1 k2 = c1631Pr1.k(h.b);
        String str3 = h.a;
        if (k2 == null) {
            JSONObject s4 = AbstractC8195vw.s("success", "message", AbstractC1815Rl1.g("'", str3, "' mili par padhi nahi ja saki."), false);
            if (!AbstractC2396Xa2.p("file_source_unreadable")) {
                s4.put("_reason", "file_source_unreadable");
            }
            return new C0388Ds1(s4);
        }
        String str4 = k2.b;
        String str5 = AbstractC2396Xa2.p(str4) ? str3 : str4;
        String str6 = k2.c;
        c0284Cs1 = new C0284Cs1(new C3673dr1(k2.a, k2.d, str5, AbstractC2396Xa2.p(str6) ? h.d : str6));
        return c0284Cs1;
    }
}
