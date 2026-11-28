package defpackage;

import android.graphics.PathMeasure;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.text.Normalizer;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* renamed from: qb1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6864qb1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public static final C6864qb1 P = new C6864qb1(0, 0);
    public static final C6864qb1 Q = new C6864qb1(0, 1);
    public static final C6864qb1 R = new C6864qb1(0, 2);
    public static final C6864qb1 S = new C6864qb1(0, 3);
    public static final C6864qb1 T = new C6864qb1(0, 4);
    public static final C6864qb1 U = new C6864qb1(0, 5);
    public static final C6864qb1 V = new C6864qb1(0, 6);
    public static final C6864qb1 W = new C6864qb1(0, 7);
    public static final C6864qb1 X = new C6864qb1(0, 8);
    public static final C6864qb1 Y = new C6864qb1(0, 9);
    public static final C6864qb1 Z = new C6864qb1(0, 10);
    public static final C6864qb1 a0 = new C6864qb1(0, 11);
    public static final C6864qb1 b0 = new C6864qb1(0, 12);
    public static final C6864qb1 c0 = new C6864qb1(0, 13);
    public static final C6864qb1 d0 = new C6864qb1(0, 14);
    public static final C6864qb1 e0 = new C6864qb1(0, 15);
    public static final C6864qb1 f0 = new C6864qb1(0, 16);
    public static final C6864qb1 g0 = new C6864qb1(0, 17);
    public static final C6864qb1 h0 = new C6864qb1(0, 18);
    public static final C6864qb1 i0 = new C6864qb1(0, 19);
    public static final C6864qb1 j0 = new C6864qb1(0, 20);
    public static final C6864qb1 k0 = new C6864qb1(0, 21);
    public static final C6864qb1 l0 = new C6864qb1(0, 22);
    public static final C6864qb1 m0 = new C6864qb1(0, 23);
    public static final C6864qb1 n0 = new C6864qb1(0, 24);
    public static final C6864qb1 o0 = new C6864qb1(0, 25);
    public static final C6864qb1 p0 = new C6864qb1(0, 26);
    public static final C6864qb1 q0 = new C6864qb1(0, 27);
    public static final C6864qb1 r0 = new C6864qb1(0, 28);
    public static final C6864qb1 s0 = new C6864qb1(0, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6864qb1(int i, int i2) {
        super(i);
        this.O = i2;
    }

    public static final void c(C7314sP0 c7314sP0, String str, String... strArr) {
        String d = AbstractC0748He1.d(str);
        for (String str2 : strArr) {
            c7314sP0.put(AbstractC0748He1.d(str2), d);
        }
    }

    public static final void e(C7314sP0 c7314sP0, String str, String... strArr) {
        String d = AbstractC0748He1.d(str);
        for (String str2 : strArr) {
            Map map = AbstractC0748He1.a;
            c7314sP0.put(AbstractC0748He1.d(AbstractC0748He1.a(AbstractC0748He1.g(Normalizer.normalize(str2, Normalizer.Form.NFKC)))), d);
        }
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        F82 f82;
        switch (this.O) {
            case 0:
                return UUID.randomUUID();
            case 1:
                C7314sP0 c7314sP0 = new C7314sP0();
                c(c7314sP0, "mohammad", "mohammed", "mohamed", "muhammad", "muhammed", "muhamad", "mohamad", "mohmmad", "mohmad", "muhmad", "mohammd", "mahammad", "mohd", "mohmd", "md", "mhd", "emdi");
                c(c7314sP0, "ahmad", "ahmed", "ahamad", "ahamed", "ahemad");
                c(c7314sP0, "datta", "dutta");
                c(c7314sP0, "datt", "dutt");
                c(c7314sP0, "siddiki", "siddiqui", "siddique", "sidiqi");
                c(c7314sP0, "faruki", "farooqui", "faruqui", "farooqi");
                return c7314sP0.b();
            case 2:
                C7314sP0 c7314sP02 = new C7314sP0();
                e(c7314sP02, "sir", "सर", "স্যার", "সার");
                e(c7314sP02, "madam", "मैडम", "मेडम", "ম্যাডাম", "মেডাম");
                e(c7314sP02, "mam", "मैम", "मेम", "ম্যাম");
                e(c7314sP02, "uncle", "अंकल", "अन्कल", "আঙ্কেল", "আংকেল");
                e(c7314sP02, "aunty", "आंटी", "आन्टी", "ऑन्टी", "ऑंटी", "আন্টি");
                e(c7314sP02, "doctor", "डॉक्टर", "डाक्टर", "ডাক্তার", "ডক্টর");
                e(c7314sP02, "baby", "बेबी", "बेबि", "বেবি", "বেবী");
                e(c7314sP02, "wife", "वाइफ", "वाईफ");
                e(c7314sP02, "husband", "हस्बैंड", "हसबैंड", "हस्बेंड");
                e(c7314sP02, "hubby", "हबी");
                e(c7314sP02, "dad", "डैड", "डेड");
                e(c7314sP02, "daddy", "डैडी", "डेडी");
                e(c7314sP02, "brother", "ब्रदर");
                e(c7314sP02, "sister", "सिस्टर");
                e(c7314sP02, "friend", "फ्रेंड", "फ्रैंड", "फ्रेन्ड");
                e(c7314sP02, "heart", "हार्ट");
                e(c7314sP02, "life", "लाइफ", "लाईफ");
                e(c7314sP02, "dear", "डियर", "डीयर");
                e(c7314sP02, "home", "होम");
                e(c7314sP02, "office", "ऑफिस", "आफिस", "অফিস");
                e(c7314sP02, "teacher", "टीचर");
                e(c7314sP02, "driver", "ड्राइवर", "ड्राईवर");
                e(c7314sP02, "customer", "कस्टमर");
                e(c7314sP02, "care", "केयर");
                e(c7314sP02, "number", "नंबर", "नम्बर");
                e(c7314sP02, "new", "न्यू");
                e(c7314sP02, "store", "स्टोर");
                e(c7314sP02, "bank", "बैंक");
                e(c7314sP02, "airtel", "एयरटेल");
                e(c7314sP02, "phone", "फोन");
                e(c7314sP02, "mobile", "मोबाइल", "मोबाईल");
                e(c7314sP02, "hunter", "हंटर", "हन्टर", "হান্টার");
                e(c7314sP02, "group", "ग्रुप");
                e(c7314sP02, "college", "कॉलेज", "कालेज");
                e(c7314sP02, "school", "स्कूल");
                e(c7314sP02, "master", "मास्टर");
                e(c7314sP02, "manager", "मैनेजर", "मेनेजर");
                e(c7314sP02, "owner", "ओनर");
                return c7314sP02.b();
            case 3:
                HashMap hashMap = new HashMap();
                Object it = ((C7564tP0) SQ.c.entrySet()).iterator();
                while (((MK) it).hasNext()) {
                    Map.Entry entry = (Map.Entry) ((C6815qP0) it).next();
                    String str = (String) entry.getKey();
                    RQ rq = (RQ) entry.getValue();
                    int i = 0;
                    while (true) {
                        if (i >= str.length()) {
                            C0540Fe1 c0540Fe1 = (C0540Fe1) SK.M(AbstractC0748He1.p(str));
                            String str2 = c0540Fe1 != null ? c0540Fe1.c : null;
                            if (str2 == null) {
                                str2 = "";
                            }
                            if (str2.length() != 0) {
                                if (!hashMap.containsKey(str2)) {
                                    hashMap.put(str2, rq);
                                } else if (hashMap.get(str2) != rq) {
                                    hashMap.put(str2, null);
                                }
                            }
                        } else {
                            if (str.charAt(i) >= 128) {
                                break;
                            }
                            i++;
                        }
                    }
                }
                return hashMap;
            case 4:
                return Boolean.TRUE;
            case 5:
                return Boolean.FALSE;
            case 6:
                C0764Hi1 c0764Hi1 = new C0764Hi1();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c0764Hi1.b(20L, timeUnit);
                return AbstractC8195vw.d(c0764Hi1, 90L, timeUnit, c0764Hi1);
            case 7:
                C0764Hi1 c0764Hi12 = new C0764Hi1();
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                c0764Hi12.b(6L, timeUnit2);
                c0764Hi12.d(12L, timeUnit2);
                c0764Hi12.e(12L, timeUnit2);
                c0764Hi12.a(15L, timeUnit2);
                return new C0868Ii1(c0764Hi12);
            case 8:
                C0764Hi1 c0764Hi13 = new C0764Hi1();
                TimeUnit timeUnit3 = TimeUnit.SECONDS;
                c0764Hi13.b(8L, timeUnit3);
                c0764Hi13.d(40L, timeUnit3);
                c0764Hi13.a(120L, timeUnit3);
                return new C0868Ii1(c0764Hi13);
            case 9:
                return AbstractC6217o03.g(null, C7562tO2.d0);
            case 10:
                return Boolean.FALSE;
            case 11:
                return new C1100Ko1();
            case 12:
                return new C0734Hb(new PathMeasure());
            case TYPE_UINT32_VALUE:
                return AbstractC6217o03.g(0L, C7562tO2.d0);
            case TYPE_ENUM_VALUE:
                return AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            case 15:
                return AbstractC6217o03.g(0, C7562tO2.d0);
            case 16:
                M92 m92 = AbstractC0466Em.a;
                Boolean bool = Boolean.TRUE;
                M92 m922 = AbstractC0466Em.a;
                m922.getClass();
                m922.j(null, bool);
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                C9120zd0 c9120zd0 = C9120zd0.a;
                synchronized (C9120zd0.h) {
                    f82 = C9120zd0.e;
                    C9120zd0.e = null;
                }
                if (f82 != null) {
                    f82.g(null);
                }
                M92 m923 = C9120zd0.b;
                InterfaceC8370wd0 interfaceC8370wd0 = (InterfaceC8370wd0) m923.getValue();
                if (interfaceC8370wd0 instanceof C8120vd0) {
                    C8120vd0 c8120vd0 = (C8120vd0) interfaceC8370wd0;
                    C7620td0 c7620td0 = new C7620td0(c8120vd0.a, 5, c8120vd0.b, c8120vd0.c, c8120vd0.d, c8120vd0.e);
                    m923.j(null, c7620td0);
                    C9120zd0.b(c7620td0);
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                C6383og0 c6383og0 = C6383og0.a;
                C6383og0.b();
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return null;
            case 20:
                C5744m71 c5744m71 = C2586Yw0.a;
                C0764Hi1 a = C2586Yw0.c().a();
                TimeUnit timeUnit4 = TimeUnit.MILLISECONDS;
                a.b(12000L, timeUnit4);
                a.d(12000L, timeUnit4);
                a.e(12000L, timeUnit4);
                a.a(12000L, timeUnit4);
                a.f = false;
                return new C0868Ii1(a);
            case 21:
                C5744m71 c5744m712 = C2586Yw0.a;
                return C2586Yw0.c();
            case 22:
                return null;
            case 23:
                C5744m71 c5744m713 = C2586Yw0.a;
                C0764Hi1 a2 = C2586Yw0.c().a();
                TimeUnit timeUnit5 = TimeUnit.MILLISECONDS;
                a2.b(15000L, timeUnit5);
                a2.d(15000L, timeUnit5);
                a2.e(15000L, timeUnit5);
                a2.a(15000L, timeUnit5);
                a2.f = false;
                return new C0868Ii1(a2);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                C5744m71 c5744m714 = C2586Yw0.a;
                C0764Hi1 a3 = C2586Yw0.c().a();
                TimeUnit timeUnit6 = TimeUnit.MILLISECONDS;
                a3.b(15000L, timeUnit6);
                a3.d(0L, timeUnit6);
                a3.A = AbstractC1013Js2.b("interval", 240000L, timeUnit6);
                return new C0868Ii1(a3);
            case 25:
                return new W50(Executors.newSingleThreadExecutor(new ThreadFactoryC2720a3(10)));
            case 26:
                return Long.valueOf(System.currentTimeMillis());
            case 27:
                return Boolean.FALSE;
            case 28:
                return new C7799uL1();
            default:
                return Boolean.FALSE;
        }
    }
}
