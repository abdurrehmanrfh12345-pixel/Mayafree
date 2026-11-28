package defpackage;

import android.content.Context;
import android.provider.Settings;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class KZ1 {
    public final Context a;
    public final IW1 b;

    public KZ1(Context context) {
        this.a = context;
        this.b = IW1.g.d(context);
    }

    public static Object b(KZ1 kz1, String str, String str2, String str3, DS ds, int i) {
        String str4 = (i & 4) != 0 ? "" : str3;
        kz1.getClass();
        return kz1.a("data", 25000L, new C7297sL(str, 0, str2, str4, ""), ds);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, long j, InterfaceC0543Ff0 interfaceC0543Ff0, CS cs) {
        IZ1 iz1;
        int i;
        KZ1 kz1;
        String str2;
        AbstractC1054Kd abstractC1054Kd;
        if (cs instanceof IZ1) {
            iz1 = (IZ1) cs;
            int i2 = iz1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iz1.W = i2 - Integer.MIN_VALUE;
                IZ1 iz12 = iz1;
                Object obj = iz12.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = iz12.W;
                if (i != 0) {
                    LX2.c(obj);
                    iz12.Q = this;
                    iz12.R = str;
                    iz12.S = interfaceC0543Ff0;
                    iz12.T = j;
                    iz12.W = 1;
                    obj = this.b.k(iz12);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    kz1 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                        abstractC1054Kd = (AbstractC1054Kd) obj;
                        if (!(abstractC1054Kd instanceof C0742Hd)) {
                            return new EZ1(((C0742Hd) abstractC1054Kd).a);
                        }
                        if (abstractC1054Kd instanceof C0846Id) {
                            return new FZ1(((C0846Id) abstractC1054Kd).a);
                        }
                        if (abstractC1054Kd instanceof C0950Jd) {
                            return new GZ1(((C0950Jd) abstractC1054Kd).a == 2);
                        }
                        throw new RuntimeException();
                    }
                    j = iz12.T;
                    interfaceC0543Ff0 = iz12.S;
                    str = iz12.R;
                    kz1 = iz12.Q;
                    LX2.c(obj);
                }
                long j2 = j;
                str2 = (String) obj;
                if (str2.length() != 0) {
                    return DZ1.a;
                }
                JSONObject k = AT0.k("license_key", str2);
                String string = Settings.Secure.getString(kz1.a.getContentResolver(), "android_id");
                if (string == null) {
                    string = "unknown";
                }
                k.put("device_id", string);
                k.put("action", str);
                interfaceC0543Ff0.l(k);
                C0868Ii1 c0868Ii1 = UY1.a;
                String string2 = Settings.Secure.getString(kz1.a.getContentResolver(), "android_id");
                String str3 = string2 == null ? "unknown" : string2;
                iz12.Q = null;
                iz12.R = null;
                iz12.S = null;
                iz12.W = 2;
                obj = UY1.d("/api/android/sites", k, str3, j2, iz12, 120);
                if (obj == enumC7579tT) {
                    return enumC7579tT;
                }
                abstractC1054Kd = (AbstractC1054Kd) obj;
                if (!(abstractC1054Kd instanceof C0742Hd)) {
                }
            }
        }
        iz1 = new IZ1(this, cs);
        IZ1 iz122 = iz1;
        Object obj2 = iz122.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = iz122.W;
        if (i != 0) {
        }
        long j22 = j;
        str2 = (String) obj2;
        if (str2.length() != 0) {
        }
    }
}
