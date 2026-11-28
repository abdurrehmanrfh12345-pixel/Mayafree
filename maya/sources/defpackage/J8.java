package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class J8 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J8(String str, int i) {
        super(1);
        this.O = i;
        this.P = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v31, types: [RK1] */
    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        String str;
        String rk1;
        str = "";
        boolean z = false;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        String str2 = this.P;
        switch (this.O) {
            case 0:
                WA0[] wa0Arr = AbstractC9081zT1.a;
                AT1 at1 = C8581xT1.d;
                WA0 wa0 = AbstractC9081zT1.a[2];
                at1.a((C6332oT1) obj, str2);
                return c0589Fq2;
            case 1:
                AbstractC9081zT1.e((C6332oT1) obj, str2);
                return c0589Fq2;
            case 2:
                AbstractC9081zT1.e((C6332oT1) obj, str2);
                return c0589Fq2;
            case 3:
                String str3 = (String) obj;
                Set set = AbstractC6697pw0.a;
                if (str3 != null && !AbstractC2396Xa2.p(str3) && (str3.equals(str2) || AbstractC6697pw0.a.contains(str3))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 4:
                String str4 = (String) obj;
                Set set2 = AbstractC6697pw0.a;
                if (str4 != null && !AbstractC2396Xa2.p(str4) && (str4.equals(str2) || AbstractC6697pw0.a.contains(str4))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 5:
                AbstractC9081zT1.e((C6332oT1) obj, str2);
                return c0589Fq2;
            case 6:
                C6332oT1 c6332oT1 = (C6332oT1) obj;
                if (str2.length() > 0) {
                    AbstractC9081zT1.e(c6332oT1, str2);
                }
                return c0589Fq2;
            case 7:
                EH eh = (EH) obj;
                return AbstractC6454oy.g(new StringBuilder(), eh.a, eh.c.length() > 0 ? " " + str2 : "");
            case 8:
                Set set3 = AbstractC5629lf0.a;
                return Boolean.valueOf(AbstractC5629lf0.a(((C4628hf0) obj).b).equals(str2));
            case 9:
                Set set4 = AbstractC5629lf0.a;
                String a = AbstractC5629lf0.a(((C4628hf0) obj).b);
                return Boolean.valueOf(AbstractC1564Pa2.l0(a, ' ', a).equals(str2));
            case 10:
                Set set5 = AbstractC5629lf0.a;
                return Boolean.valueOf(AbstractC2396Xa2.u(AbstractC5629lf0.a(((C4628hf0) obj).b), str2, false));
            case 11:
                C4628hf0 c4628hf0 = (C4628hf0) obj;
                List<String> d0 = AbstractC1564Pa2.d0(str2, new char[]{' '}, 0, 6);
                if (!d0.isEmpty()) {
                    for (String str5 : d0) {
                        if (str5.length() > 0) {
                            Set set6 = AbstractC5629lf0.a;
                            if (AbstractC1564Pa2.x(AbstractC5629lf0.a(c4628hf0.b), str5, false)) {
                            }
                        }
                        return Boolean.valueOf(z);
                        break;
                    }
                }
                z = true;
                return Boolean.valueOf(z);
            case 12:
                int intValue = ((Number) obj).intValue();
                C0979Jk0 c0979Jk0 = C0979Jk0.a;
                C0979Jk0.c(str2, new C0043Ak0(intValue));
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                AbstractC9081zT1.e((C6332oT1) obj, str2);
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                AbstractC9081zT1.e((C6332oT1) obj, str2);
                return c0589Fq2;
            case 15:
                AbstractC9081zT1.e((C6332oT1) obj, str2);
                return c0589Fq2;
            case 16:
                AbstractC9081zT1.e((C6332oT1) obj, str2);
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                AbstractC9081zT1.e((C6332oT1) obj, str2);
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                AbstractC9081zT1.e((C6332oT1) obj, str2);
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                AbstractC9081zT1.e((C6332oT1) obj, str2);
                return c0589Fq2;
            case 20:
                C6332oT1 c6332oT12 = (C6332oT1) obj;
                AbstractC9081zT1.e(c6332oT12, str2);
                AbstractC9081zT1.f(c6332oT12, 5);
                return c0589Fq2;
            case 21:
                C2933au0 c2933au0 = (C2933au0) obj;
                ConcurrentHashMap.KeySetView keySetView = AbstractC3184bu0.a;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : c2933au0.b) {
                    if (!TX2.b(((C2262Vt0) obj2).a, str2)) {
                        arrayList.add(obj2);
                    }
                }
                return C2933au0.a(c2933au0, arrayList);
            case 22:
                C2933au0 c2933au02 = (C2933au0) obj;
                ConcurrentHashMap.KeySetView keySetView2 = AbstractC3184bu0.a;
                EnumC2470Xt0 enumC2470Xt0 = EnumC2470Xt0.Q;
                List<C2262Vt0> list = c2933au02.b;
                ArrayList arrayList2 = new ArrayList(UK.t(list, 10));
                for (C2262Vt0 c2262Vt0 : list) {
                    if (TX2.b(c2262Vt0.a, str2)) {
                        c2262Vt0 = new C2262Vt0(c2262Vt0.a, c2262Vt0.b, c2262Vt0.c, c2262Vt0.d, c2262Vt0.e, c2262Vt0.f, c2262Vt0.g, enumC2470Xt0);
                    }
                    arrayList2.add(c2262Vt0);
                }
                return C2933au0.a(c2933au02, arrayList2);
            case 23:
                C6332oT1 c6332oT13 = (C6332oT1) obj;
                AbstractC9081zT1.e(c6332oT13, str2);
                AbstractC9081zT1.f(c6332oT13, 5);
                return c0589Fq2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                String valueOf = String.valueOf(System.currentTimeMillis() / 1000.0d);
                C1727Qp1 c1727Qp1 = new C1727Qp1("X-Ops-Device", str2);
                C1727Qp1 c1727Qp12 = new C1727Qp1("X-Ops-Ts", valueOf);
                Charset charset = GC.a;
                byte[] bytes = ((String) obj).getBytes(charset);
                String g = YO2.g("D6YXT/cwPYEgsV7+ede3Lgj1R0zwPTrXIbMIr3jSvCxd9BFM9G5tgyfmWa8hg7YoDfcWTqFua9Ep5g2odoOwKw==");
                if (g.length() != 0) {
                    try {
                        Mac mac = Mac.getInstance("HmacSHA256");
                        mac.init(new SecretKeySpec(g.getBytes(charset), "HmacSHA256"));
                        mac.update(valueOf.getBytes(charset));
                        mac.update((byte) 46);
                        mac.update(bytes);
                        rk1 = AbstractC6140ni.y(mac.doFinal(), "", null, null, YG0.P, 30);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    str = rk1 instanceof RK1 ? "" : rk1;
                }
                return CP0.f(c1727Qp1, c1727Qp12, new C1727Qp1("X-Ops-Sig", str));
            case 25:
                AbstractC9081zT1.e((C6332oT1) obj, str2);
                return c0589Fq2;
            case 26:
                AbstractC9081zT1.e((C6332oT1) obj, str2);
                return c0589Fq2;
            case 27:
                return Boolean.valueOf(AbstractC2396Xa2.o(((QO0) obj).b, AbstractC1564Pa2.s0(str2).toString()));
            case 28:
                return Boolean.valueOf(AbstractC2396Xa2.o(((QO0) obj).b, str2));
            default:
                return Boolean.valueOf(AbstractC3562dP1.a((AccessibilityNodeInfo) obj).equals(str2));
        }
    }
}
