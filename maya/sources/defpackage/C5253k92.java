package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: k92, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5253k92 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public static final C5253k92 P = new C5253k92(0, 0);
    public static final C5253k92 Q = new C5253k92(0, 1);
    public static final C5253k92 R = new C5253k92(0, 2);
    public static final C5253k92 S = new C5253k92(0, 3);
    public static final C5253k92 T = new C5253k92(0, 4);
    public static final C5253k92 U = new C5253k92(0, 5);
    public static final C5253k92 V = new C5253k92(0, 6);
    public static final C5253k92 W = new C5253k92(0, 7);
    public static final C5253k92 X = new C5253k92(0, 8);
    public static final C5253k92 Y = new C5253k92(0, 9);
    public static final C5253k92 Z = new C5253k92(0, 10);
    public static final C5253k92 a0 = new C5253k92(0, 11);
    public static final C5253k92 b0 = new C5253k92(0, 12);
    public static final C5253k92 c0 = new C5253k92(0, 13);
    public static final C5253k92 d0 = new C5253k92(0, 14);
    public static final C5253k92 e0 = new C5253k92(0, 15);
    public static final C5253k92 f0 = new C5253k92(0, 16);
    public static final C5253k92 g0 = new C5253k92(0, 17);
    public static final C5253k92 h0 = new C5253k92(0, 18);
    public static final C5253k92 i0 = new C5253k92(0, 19);
    public static final C5253k92 j0 = new C5253k92(0, 20);
    public static final C5253k92 k0 = new C5253k92(0, 21);
    public static final C5253k92 l0 = new C5253k92(0, 22);
    public static final C5253k92 m0 = new C5253k92(0, 23);
    public static final C5253k92 n0 = new C5253k92(0, 24);
    public static final C5253k92 o0 = new C5253k92(0, 25);
    public static final C5253k92 p0 = new C5253k92(0, 26);
    public static final C5253k92 q0 = new C5253k92(0, 27);
    public static final C5253k92 r0 = new C5253k92(0, 28);
    public static final C5253k92 s0 = new C5253k92(0, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5253k92(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        String str;
        C1371Ne1 c1371Ne1;
        switch (this.O) {
            case 0:
                synchronized (GA1.e) {
                    C6510pB1 c6510pB1 = GA1.f;
                    str = (c6510pB1 == null || (c1371Ne1 = (C1371Ne1) c6510pB1.O) == null) ? null : c1371Ne1.b;
                }
                return Boolean.valueOf(str != null);
            case 1:
                C7752u92 c7752u92 = C7752u92.a;
                return Boolean.valueOf(!C7752u92.i());
            case 2:
                List list = C8502x92.Y;
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((C8252w92) obj).d) {
                        arrayList.add(obj);
                    }
                }
                int e = CP0.e(UK.t(arrayList, 10));
                if (e < 16) {
                    e = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(e);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    linkedHashMap.put(((C8252w92) next).b, next);
                }
                return linkedHashMap;
            case 3:
                EnumC5114jb2.O.getClass();
                return EnumC5114jb2.P;
            case 4:
                return new LZ(0);
            case 5:
                return AbstractC6217o03.g(EnumC1104Kp1.N, C7562tO2.d0);
            case 6:
                return AbstractC5967n03.i(0L);
            case 7:
                return AbstractC5717m03.i(1);
            case 8:
                C0764Hi1 c0764Hi1 = new C0764Hi1();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c0764Hi1.b(15L, timeUnit);
                return AbstractC8195vw.d(c0764Hi1, 15L, timeUnit, c0764Hi1);
            case 9:
                return AbstractC4924iq2.a;
            case 10:
                return new C8454wy0(0L);
            case 11:
                return AbstractC5655ll2.b;
            case 12:
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                return H30.N;
            case TYPE_ENUM_VALUE:
                List a = AbstractC2232Vl2.a();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : a) {
                    int i = ((C2128Ul2) obj2).b;
                    if (i == 1 || i == 2) {
                        arrayList2.add(obj2);
                    }
                }
                ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((C2128Ul2) it2.next()).a);
                }
                return AbstractC7835uU1.f(SK.t0(arrayList3), AbstractC7835uU1.h("find_tool", "run_tool", "wait", "wait_for_screen_text", "read_screen_elements", "read_screen_text", "take_screenshot", "get_lock_state", "get_current_time"));
            case 15:
                return Boolean.FALSE;
            case 16:
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                return AbstractC0169Bp2.b();
            case TYPE_SINT64_VALUE:
                EnumC8540xJ0 enumC8540xJ0 = AbstractC4044fK2.b;
                if (enumC8540xJ0 == null) {
                    enumC8540xJ0 = AbstractC4044fK2.a;
                }
                return Long.valueOf(enumC8540xJ0.N);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                EnumC8540xJ0 enumC8540xJ02 = AbstractC4044fK2.b;
                if (enumC8540xJ02 == null) {
                    enumC8540xJ02 = AbstractC4044fK2.a;
                }
                return Long.valueOf(enumC8540xJ02.O);
            case 20:
                EnumC8540xJ0 enumC8540xJ03 = AbstractC4044fK2.b;
                if (enumC8540xJ03 == null) {
                    enumC8540xJ03 = AbstractC4044fK2.a;
                }
                return Long.valueOf(enumC8540xJ03.P);
            case 21:
                EnumC8540xJ0 enumC8540xJ04 = AbstractC4044fK2.b;
                if (enumC8540xJ04 == null) {
                    enumC8540xJ04 = AbstractC4044fK2.a;
                }
                long j = enumC8540xJ04.Q;
                if (j <= 0) {
                    j = enumC8540xJ04.N;
                }
                return Long.valueOf(j);
            case 22:
                C7986v52 c7986v52 = new C7986v52(C5917mo2.Q);
                c7986v52.d();
                return c7986v52;
            case 23:
                try {
                    System.loadLibrary("onnxruntime");
                    System.loadLibrary("turndetector_jni");
                    r5 = true;
                } catch (Throwable unused) {
                }
                return Boolean.valueOf(r5);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new C4172fq2(AbstractC4674hq2.d, AbstractC4674hq2.e, AbstractC4674hq2.f, AbstractC4674hq2.g, AbstractC4674hq2.h, AbstractC4674hq2.i, AbstractC4674hq2.m, AbstractC4674hq2.n, AbstractC4674hq2.o, AbstractC4674hq2.a, AbstractC4674hq2.b, AbstractC4674hq2.c, AbstractC4674hq2.j, AbstractC4674hq2.k, AbstractC4674hq2.l);
            case 25:
                C5744m71 c5744m71 = C2586Yw0.a;
                C0764Hi1 a2 = C2586Yw0.c().a();
                TimeUnit timeUnit2 = TimeUnit.SECONDS;
                a2.b(8L, timeUnit2);
                a2.d(30L, timeUnit2);
                a2.a(90L, timeUnit2);
                return new C0868Ii1(a2);
            case 26:
                C0764Hi1 c0764Hi12 = new C0764Hi1();
                TimeUnit timeUnit3 = TimeUnit.SECONDS;
                c0764Hi12.b(20L, timeUnit3);
                c0764Hi12.d(45L, timeUnit3);
                c0764Hi12.h = true;
                c0764Hi12.i = true;
                return new C0868Ii1(c0764Hi12);
            case 27:
                return C0589Fq2.a;
            case 28:
                C0764Hi1 a3 = C5637lh0.b.a();
                TimeUnit timeUnit4 = TimeUnit.SECONDS;
                a3.b(20L, timeUnit4);
                return AbstractC8195vw.d(a3, 90L, timeUnit4, a3);
            default:
                C0764Hi1 c0764Hi13 = new C0764Hi1();
                TimeUnit timeUnit5 = TimeUnit.SECONDS;
                c0764Hi13.b(20L, timeUnit5);
                return AbstractC8195vw.d(c0764Hi13, 60L, timeUnit5, c0764Hi13);
        }
    }
}
