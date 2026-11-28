package defpackage;

import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.telephony.SmsManager;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: jn2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5162jn2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public List R;
    public C0161Bn2 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ C8162vn2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5162jn2(C8162vn2 c8162vn2, CS cs) {
        super(2, cs);
        this.V = c8162vn2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5162jn2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5162jn2 c5162jn2 = new C5162jn2(this.V, cs);
        c5162jn2.U = obj;
        return c5162jn2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00bd A[Catch: all -> 0x00da, TRY_LEAVE, TryCatch #2 {all -> 0x00da, blocks: (B:13:0x00b2, B:15:0x00bd), top: B:12:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dc  */
    /* JADX WARN: Type inference failed for: r5v0, types: [RK1] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.ArrayList] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        ?? rk1;
        List<V90> list;
        C0161Bn2 c0161Bn2;
        Object rk12;
        Context context;
        Object rk13;
        String str;
        StringBuilder sb;
        String obj2;
        Object rk14;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        Object obj3 = C0589Fq2.a;
        C8162vn2 c8162vn2 = this.V;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.U;
            try {
                List g = C3354ca0.e.l(c8162vn2.a).g();
                rk1 = new ArrayList();
                for (Object obj4 : g) {
                    if (((V90) obj4).f) {
                        rk1.add(obj4);
                    }
                }
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            H30 h30 = H30.N;
            boolean z = rk1 instanceof RK1;
            H30 h302 = rk1;
            if (z) {
                h302 = h30;
            }
            list = h302;
            if (list.isEmpty()) {
                W5.c("TOUCHGUARD alert skipped — no SOS contacts with SMS");
                return obj3;
            }
            if (RQ2.b(c8162vn2.a, "android.permission.SEND_SMS") != 0) {
                W5.c("TOUCHGUARD alert skipped — SEND_SMS not granted");
                return obj3;
            }
            C0161Bn2 c0161Bn22 = C0161Bn2.a;
            try {
                C5843mW0 c5843mW0 = c8162vn2.c;
                this.U = interfaceC7329sT;
                this.R = list;
                this.S = c0161Bn22;
                this.T = 1;
                obj = c5843mW0.c(this);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                c0161Bn2 = c0161Bn22;
            } catch (Throwable th2) {
                th = th2;
                c0161Bn2 = c0161Bn22;
                rk12 = new RK1(th);
                if (rk12 instanceof RK1) {
                }
                String str2 = (String) rk12;
                c8162vn2.getClass();
                context = c8162vn2.a;
                Location k = new LL0(context).k();
                if (k != null) {
                }
                str = (String) (rk13 instanceof RK1 ? null : rk13);
                c0161Bn2.getClass();
                sb = new StringBuilder();
                obj2 = AbstractC1564Pa2.s0(str2).toString();
                if (obj2.length() == 0) {
                }
                sb.append(obj2);
                sb.append("'s phone is being handled by someone else. Maya's Touch Guard has gone off 3 times. ");
                if (str != null) {
                    sb.append("Location: ");
                    sb.append(str);
                    sb.append(" ");
                }
                sb.append("- sent automatically by Maya");
                String sb2 = sb.toString();
                int i2 = 0;
                while (r1.hasNext()) {
                }
                File file = W5.a;
                W5.c("TOUCHGUARD alerted " + i2 + "/" + list.size() + " SOS contact(s)");
                return obj3;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0161Bn2 = this.S;
            list = this.R;
            try {
                LX2.c(obj);
            } catch (Throwable th3) {
                th = th3;
                rk12 = new RK1(th);
                if (rk12 instanceof RK1) {
                }
                String str22 = (String) rk12;
                c8162vn2.getClass();
                context = c8162vn2.a;
                Location k2 = new LL0(context).k();
                if (k2 != null) {
                }
                str = (String) (rk13 instanceof RK1 ? null : rk13);
                c0161Bn2.getClass();
                sb = new StringBuilder();
                obj2 = AbstractC1564Pa2.s0(str22).toString();
                if (obj2.length() == 0) {
                }
                sb.append(obj2);
                sb.append("'s phone is being handled by someone else. Maya's Touch Guard has gone off 3 times. ");
                if (str != null) {
                }
                sb.append("- sent automatically by Maya");
                String sb22 = sb.toString();
                int i22 = 0;
                while (r1.hasNext()) {
                }
                File file2 = W5.a;
                W5.c("TOUCHGUARD alerted " + i22 + "/" + list.size() + " SOS contact(s)");
                return obj3;
            }
        }
        rk12 = (String) obj;
        if (rk12 instanceof RK1) {
            rk12 = "";
        }
        String str222 = (String) rk12;
        c8162vn2.getClass();
        context = c8162vn2.a;
        try {
            Location k22 = new LL0(context).k();
            rk13 = k22 != null ? "https://maps.google.com/?q=" + k22.getLatitude() + "," + k22.getLongitude() : null;
        } catch (Throwable th4) {
            rk13 = new RK1(th4);
        }
        str = (String) (rk13 instanceof RK1 ? null : rk13);
        c0161Bn2.getClass();
        sb = new StringBuilder();
        obj2 = AbstractC1564Pa2.s0(str222).toString();
        if (obj2.length() == 0) {
            obj2 = "Someone";
        }
        sb.append(obj2);
        sb.append("'s phone is being handled by someone else. Maya's Touch Guard has gone off 3 times. ");
        if (str != null && !AbstractC2396Xa2.p(str)) {
            sb.append("Location: ");
            sb.append(str);
            sb.append(" ");
        }
        sb.append("- sent automatically by Maya");
        String sb222 = sb.toString();
        int i222 = 0;
        for (V90 v90 : list) {
            try {
                SmsManager smsManager = Build.VERSION.SDK_INT >= 31 ? (SmsManager) context.getSystemService(SmsManager.class) : SmsManager.getDefault();
                smsManager.sendMultipartTextMessage(v90.c, null, smsManager.divideMessage(sb222), null, null);
                rk14 = obj3;
            } catch (Throwable th5) {
                rk14 = new RK1(th5);
            }
            if (!(rk14 instanceof RK1)) {
                i222++;
            }
        }
        File file22 = W5.a;
        W5.c("TOUCHGUARD alerted " + i222 + "/" + list.size() + " SOS contact(s)");
        return obj3;
    }
}
