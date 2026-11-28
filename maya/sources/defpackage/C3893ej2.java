package defpackage;

import android.speech.tts.Voice;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* renamed from: ej2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3893ej2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C3893ej2 P = new C3893ej2(1, 0);
    public static final C3893ej2 Q = new C3893ej2(1, 1);
    public static final C3893ej2 R = new C3893ej2(1, 2);
    public static final C3893ej2 S = new C3893ej2(1, 3);
    public static final C3893ej2 T = new C3893ej2(1, 4);
    public static final C3893ej2 U = new C3893ej2(1, 5);
    public static final C3893ej2 V = new C3893ej2(1, 6);
    public static final C3893ej2 W = new C3893ej2(1, 7);
    public static final C3893ej2 X = new C3893ej2(1, 8);
    public static final C3893ej2 Y = new C3893ej2(1, 9);
    public static final C3893ej2 Z = new C3893ej2(1, 10);
    public static final C3893ej2 a0 = new C3893ej2(1, 11);
    public static final C3893ej2 b0 = new C3893ej2(1, 12);
    public static final C3893ej2 c0 = new C3893ej2(1, 13);
    public static final C3893ej2 d0 = new C3893ej2(1, 14);
    public static final C3893ej2 e0 = new C3893ej2(1, 15);
    public static final C3893ej2 f0 = new C3893ej2(1, 16);
    public static final C3893ej2 g0 = new C3893ej2(1, 17);
    public static final C3893ej2 h0 = new C3893ej2(1, 18);
    public static final C3893ej2 i0 = new C3893ej2(1, 19);
    public static final C3893ej2 j0 = new C3893ej2(1, 20);
    public static final C3893ej2 k0 = new C3893ej2(1, 21);
    public static final C3893ej2 l0 = new C3893ej2(1, 22);
    public static final C3893ej2 m0 = new C3893ej2(1, 23);
    public static final C3893ej2 n0 = new C3893ej2(1, 24);
    public static final C3893ej2 o0 = new C3893ej2(1, 25);
    public static final C3893ej2 p0 = new C3893ej2(1, 26);
    public static final C3893ej2 q0 = new C3893ej2(1, 27);
    public static final C3893ej2 r0 = new C3893ej2(1, 28);
    public static final C3893ej2 s0 = new C3893ej2(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3893ej2(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                return C0589Fq2.a;
            case 1:
                return ((C0245Ci2) obj).a;
            case 2:
                C6151nk2 c6151nk2 = (C6151nk2) obj;
                long j = c6151nk2.f;
                int i = C4904il2.c;
                return new GW(((int) (j & 4294967295L)) - X03.c((int) (4294967295L & j), c6151nk2.g.N), 0);
            case 3:
                C6151nk2 c6151nk22 = (C6151nk2) obj;
                String str = c6151nk22.g.N;
                long j2 = c6151nk22.f;
                int i2 = C4904il2.c;
                int b = X03.b((int) (j2 & 4294967295L), str);
                if (b != -1) {
                    return new GW(0, b - ((int) (4294967295L & c6151nk22.f)));
                }
                return null;
            case 4:
                C6151nk2 c6151nk23 = (C6151nk2) obj;
                Integer e = c6151nk23.e();
                if (e == null) {
                    return null;
                }
                int intValue = e.intValue();
                long j3 = c6151nk23.f;
                int i3 = C4904il2.c;
                return new GW(((int) (4294967295L & j3)) - intValue, 0);
            case 5:
                C6151nk2 c6151nk24 = (C6151nk2) obj;
                Integer d = c6151nk24.d();
                if (d == null) {
                    return null;
                }
                int intValue2 = d.intValue();
                long j4 = c6151nk24.f;
                int i4 = C4904il2.c;
                return new GW(0, intValue2 - ((int) (4294967295L & j4)));
            case 6:
                C6151nk2 c6151nk25 = (C6151nk2) obj;
                Integer c = c6151nk25.c();
                if (c == null) {
                    return null;
                }
                int intValue3 = c.intValue();
                long j5 = c6151nk25.f;
                int i5 = C4904il2.c;
                return new GW(((int) (4294967295L & j5)) - intValue3, 0);
            case 7:
                C6151nk2 c6151nk26 = (C6151nk2) obj;
                Integer b2 = c6151nk26.b();
                if (b2 == null) {
                    return null;
                }
                int intValue4 = b2.intValue();
                long j6 = c6151nk26.f;
                int i6 = C4904il2.c;
                return new GW(0, intValue4 - ((int) (4294967295L & j6)));
            case 8:
                List list = (List) obj;
                return new C8400wk2(((Boolean) list.get(1)).booleanValue() ? EnumC2135Un1.N : EnumC2135Un1.O, ((Float) list.get(0)).floatValue());
            case 9:
                return C0589Fq2.a;
            case 10:
                return C0589Fq2.a;
            case 11:
                int i7 = ((C2374Wv0) obj).a;
                return C0589Fq2.a;
            case 12:
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                int i8 = ((C2374Wv0) obj).a;
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                return C0589Fq2.a;
            case 15:
                return ((C7158rm2) obj).a;
            case 16:
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                List<String> list2 = (List) obj;
                C0261Cm2 c0261Cm2 = C0261Cm2.a;
                long currentTimeMillis = System.currentTimeMillis();
                synchronized (c0261Cm2) {
                    try {
                        for (String str2 : list2) {
                            ArrayList arrayList = C0261Cm2.b;
                            YK.y(arrayList, new K22(str2, 14));
                            arrayList.add(0, new C1727Qp1(str2, Long.valueOf(currentTimeMillis)));
                        }
                        while (true) {
                            ArrayList arrayList2 = C0261Cm2.b;
                            if (arrayList2.size() > 8) {
                                arrayList2.remove(arrayList2.size() - 1);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return C0589Fq2.a;
            case 20:
                return Boolean.valueOf(((Number) ((C1727Qp1) obj).O).doubleValue() > 0.0d);
            case 21:
                return ((C1612Pm2) ((C1727Qp1) obj).N).a;
            case 22:
                Map.Entry entry = (Map.Entry) obj;
                return entry.getValue() + " baar " + entry.getKey();
            case 23:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return TX2.b(((Voice) obj).getLocale().getCountry(), "IN") ? 1 : 0;
            case 25:
                return Integer.valueOf(((Voice) obj).getQuality());
            case 26:
                return Boolean.valueOf(!AbstractC2396Xa2.p((String) obj));
            case 27:
                return ((C6384og1) obj).a;
            case 28:
                return ((VQ1) obj).c;
            default:
                ((Number) obj).longValue();
                return C0589Fq2.a;
        }
    }
}
