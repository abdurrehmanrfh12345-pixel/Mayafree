package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: mo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5917mo2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public static final C5917mo2 P = new C5917mo2(1, 0);
    public static final C5917mo2 Q = new C5917mo2(1, 1);
    public static final C5917mo2 R = new C5917mo2(1, 2);
    public static final C5917mo2 S = new C5917mo2(1, 3);
    public static final C5917mo2 T = new C5917mo2(1, 4);
    public static final C5917mo2 U = new C5917mo2(1, 5);
    public static final C5917mo2 V = new C5917mo2(1, 6);
    public static final C5917mo2 W = new C5917mo2(1, 7);
    public static final C5917mo2 X = new C5917mo2(1, 8);
    public static final C5917mo2 Y = new C5917mo2(1, 9);
    public static final C5917mo2 Z = new C5917mo2(1, 10);
    public static final C5917mo2 a0 = new C5917mo2(1, 11);
    public static final C5917mo2 b0 = new C5917mo2(1, 12);
    public static final C5917mo2 c0 = new C5917mo2(1, 13);
    public static final C5917mo2 d0 = new C5917mo2(1, 14);
    public static final C5917mo2 e0 = new C5917mo2(1, 15);
    public static final C5917mo2 f0 = new C5917mo2(1, 16);
    public static final C5917mo2 g0 = new C5917mo2(1, 17);
    public static final C5917mo2 h0 = new C5917mo2(1, 18);
    public static final C5917mo2 i0 = new C5917mo2(1, 19);
    public static final C5917mo2 j0 = new C5917mo2(1, 20);
    public static final C5917mo2 k0 = new C5917mo2(1, 21);
    public static final C5917mo2 l0 = new C5917mo2(1, 22);
    public static final C5917mo2 m0 = new C5917mo2(1, 23);
    public static final C5917mo2 n0 = new C5917mo2(1, 24);
    public static final C5917mo2 o0 = new C5917mo2(1, 25);
    public static final C5917mo2 p0 = new C5917mo2(1, 26);
    public static final C5917mo2 q0 = new C5917mo2(1, 27);
    public static final C5917mo2 r0 = new C5917mo2(1, 28);
    public static final C5917mo2 s0 = new C5917mo2(1, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5917mo2(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        Object rk1;
        CharSequence text;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        boolean z = false;
        r5 = false;
        r5 = false;
        r5 = false;
        boolean z2 = false;
        r5 = false;
        boolean z3 = false;
        z = false;
        switch (this.O) {
            case 0:
                return c0589Fq2;
            case 1:
                ((InterfaceC0439Ef0) obj).a();
                return c0589Fq2;
            case 2:
                return Long.valueOf(((C0065Ap2) obj).d);
            case 3:
                return (C0481Ep2) obj;
            case 4:
                return C0481Ep2.a((C0481Ep2) obj, true, 0.96f, 60);
            case 5:
                return C0481Ep2.a((C0481Ep2) obj, true, 0.92f, 60);
            case 6:
                return C0481Ep2.a((C0481Ep2) obj, true, 0.85f, 60);
            case 7:
                return C0481Ep2.a((C0481Ep2) obj, false, 0.0f, 62);
            case 8:
                String str = (String) obj;
                Object obj2 = C6425oq2.a;
                try {
                    IW1.g.getClass();
                    List list = IW1.T0;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (TX2.b(((C7266sD0) it.next()).a, str)) {
                                    z = true;
                                }
                            }
                        }
                    }
                    rk1 = Boolean.valueOf(z);
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Boolean bool = Boolean.TRUE;
                boolean z4 = rk1 instanceof RK1;
                Object obj3 = rk1;
                if (z4) {
                    obj3 = bool;
                }
                return (Boolean) obj3;
            case 9:
                Thread.sleep(((Number) obj).longValue());
                return c0589Fq2;
            case 10:
                return String.format(Locale.ROOT, "%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 11:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo.isEditable() && accessibilityNodeInfo.isEnabled()) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case 12:
                AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
                if (!accessibilityNodeInfo2.isEditable() && (text = accessibilityNodeInfo2.getText()) != null && !AbstractC2396Xa2.p(text) && accessibilityNodeInfo2.getText().length() <= 80) {
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case TYPE_UINT32_VALUE:
                C3505dB0 c3505dB0 = (C3505dB0) obj;
                String lowerCase = c3505dB0.a.name().toLowerCase(Locale.ROOT);
                int i = c3505dB0.b;
                return AbstractC5894mj.j(lowerCase, i > 1 ? AbstractC4244g8.j("*", i) : "");
            case TYPE_ENUM_VALUE:
                long j = ((NZ) obj).a;
                return new C7119rd(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)));
            case 15:
                C7119rd c7119rd = (C7119rd) obj;
                return new NZ((Float.floatToRawIntBits(c7119rd.a) << 32) | (4294967295L & Float.floatToRawIntBits(c7119rd.b)));
            case 16:
                return new C6870qd(((LZ) obj).N);
            case TYPE_SINT32_VALUE:
                return new LZ(((C6870qd) obj).a);
            case TYPE_SINT64_VALUE:
                return new C6870qd(((Number) obj).floatValue());
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Float.valueOf(((C6870qd) obj).a);
            case 20:
                long j2 = ((C8454wy0) obj).a;
                return new C7119rd((int) (j2 >> 32), (int) (j2 & 4294967295L));
            case 21:
                C7119rd c7119rd2 = (C7119rd) obj;
                return new C8454wy0(MX2.a(Math.round(c7119rd2.a), Math.round(c7119rd2.b)));
            case 22:
                long j3 = ((C0411Dy0) obj).a;
                return new C7119rd((int) (j3 >> 32), (int) (j3 & 4294967295L));
            case 23:
                C7119rd c7119rd3 = (C7119rd) obj;
                int round = Math.round(c7119rd3.a);
                if (round < 0) {
                    round = 0;
                }
                int round2 = Math.round(c7119rd3.b);
                return new C0411Dy0(OX2.a(round, round2 >= 0 ? round2 : 0));
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new C6870qd(((Number) obj).intValue());
            case 25:
                return Integer.valueOf((int) ((C6870qd) obj).a);
            case 26:
                long j4 = ((C7891ui1) obj).a;
                return new C7119rd(C7891ui1.e(j4), C7891ui1.f(j4));
            case 27:
                C7119rd c7119rd4 = (C7119rd) obj;
                return new C7891ui1(HO2.a(c7119rd4.a, c7119rd4.b));
            case 28:
                WF1 wf1 = (WF1) obj;
                return new C7619td(wf1.a, wf1.b, wf1.c, wf1.d);
            default:
                C7619td c7619td = (C7619td) obj;
                return new WF1(c7619td.a, c7619td.b, c7619td.c, c7619td.d);
        }
    }
}
