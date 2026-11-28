package defpackage;

import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class WJ2 {
    public static final R50 a = new R50("COMPLETING_ALREADY", 2);
    public static final R50 b = new R50("COMPLETING_WAITING_CHILDREN", 2);
    public static final R50 c = new R50("COMPLETING_RETRY", 2);
    public static final R50 d = new R50("TOO_LATE_TO_CANCEL", 2);
    public static final R50 e = new R50("SEALED", 2);
    public static final C30 f = new C30(false);
    public static final C30 g = new C30(true);

    public static void a(C4629hf1 c4629hf1, String str, InterfaceC1167Lf0 interfaceC1167Lf0) {
        C0128Bf1 c0128Bf1 = c4629hf1.g;
        c0128Bf1.getClass();
        C9059zO c9059zO = new C9059zO((AO) c0128Bf1.b(AbstractC5297kK2.b(AO.class)), interfaceC1167Lf0);
        c9059zO.i(str);
        c9059zO.X = null;
        c9059zO.Y = null;
        c9059zO.Z = null;
        c9059zO.a0 = null;
        c4629hf1.i.add(c9059zO);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:9|(2:12|10)|13|14|(3:16|(1:18)|(10:20|21|22|23|(1:25)(3:35|(3:38|(9:40|41|(4:44|(2:46|47)(1:49)|48|42)|50|51|27|(1:29)|30|(1:32)(2:33|34))(1:52)|36)|53)|26|27|(0)|30|(0)(0)))|57|21|22|23|(0)(0)|26|27|(0)|30|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00aa, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00cc, code lost:
    
        r10 = new defpackage.RK1(r10);
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00dc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075 A[Catch: all -> 0x00aa, TryCatch #0 {all -> 0x00aa, blocks: (B:23:0x006e, B:26:0x00b7, B:35:0x0075, B:36:0x0079, B:38:0x007f, B:41:0x008d, B:42:0x0096, B:44:0x009c, B:46:0x00a6, B:48:0x00ac, B:51:0x00ae), top: B:22:0x006e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C7700tx0 b(String str) {
        int K;
        String str2;
        Object rk1;
        byte[] bArr;
        int i = 5;
        if (str == null || !str.regionMatches(true, 0, "data:", 0, 5) || (K = AbstractC1564Pa2.K(str, ',', 0, false, 6)) < 0) {
            return null;
        }
        List d0 = AbstractC1564Pa2.d0(str.substring(5, K), new char[]{';'}, 0, 6);
        ArrayList arrayList = new ArrayList(UK.t(d0, 10));
        Iterator it = d0.iterator();
        while (it.hasNext()) {
            AbstractC8195vw.w((String) it.next(), arrayList);
        }
        String str3 = (String) SK.M(arrayList);
        if (str3 != null) {
            if (!AbstractC1564Pa2.y(str3, '/')) {
                str3 = null;
            }
            if (str3 != null) {
                str2 = str3.toLowerCase(Locale.ROOT);
                String substring = str.substring(K + 1);
                if (arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        if (AbstractC2396Xa2.o((String) it2.next(), "base64")) {
                            Base64.Decoder decoder = Base64.getDecoder();
                            StringBuilder sb = new StringBuilder();
                            for (int i2 = 0; i2 < substring.length(); i2++) {
                                char charAt = substring.charAt(i2);
                                if (!AbstractC5857mZ2.c(charAt)) {
                                    sb.append(charAt);
                                }
                            }
                            rk1 = decoder.decode(sb.toString());
                            if (rk1 instanceof RK1) {
                                rk1 = null;
                            }
                            bArr = (byte[]) rk1;
                            if (bArr == null) {
                                return null;
                            }
                            return new C7700tx0(i, str2, bArr);
                        }
                    }
                }
                rk1 = URLDecoder.decode(AbstractC2396Xa2.s(substring, "+", "%2B", false), "UTF-8").getBytes(GC.a);
                if (rk1 instanceof RK1) {
                }
                bArr = (byte[]) rk1;
                if (bArr == null) {
                }
            }
        }
        str2 = "text/plain";
        String substring2 = str.substring(K + 1);
        if (arrayList.isEmpty()) {
        }
        rk1 = URLDecoder.decode(AbstractC2396Xa2.s(substring2, "+", "%2B", false), "UTF-8").getBytes(GC.a);
        if (rk1 instanceof RK1) {
        }
        bArr = (byte[]) rk1;
        if (bArr == null) {
        }
    }

    public static final Object c(Object obj) {
        InterfaceC7446sw0 interfaceC7446sw0;
        C7696tw0 c7696tw0 = obj instanceof C7696tw0 ? (C7696tw0) obj : null;
        return (c7696tw0 == null || (interfaceC7446sw0 = c7696tw0.a) == null) ? obj : interfaceC7446sw0;
    }
}
