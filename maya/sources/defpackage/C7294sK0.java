package defpackage;

import android.graphics.Paint;
import com.getmaya.android.core.MayaForegroundService;
import com.getmaya.android.data.memory.search.MemEmbedNative;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: sK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7294sK0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public static final C7294sK0 P = new C7294sK0(0, 0);
    public static final C7294sK0 Q = new C7294sK0(0, 1);
    public static final C7294sK0 R = new C7294sK0(0, 2);
    public static final C7294sK0 S = new C7294sK0(0, 3);
    public static final C7294sK0 T = new C7294sK0(0, 4);
    public static final C7294sK0 U = new C7294sK0(0, 5);
    public static final C7294sK0 V = new C7294sK0(0, 6);
    public static final C7294sK0 W = new C7294sK0(0, 7);
    public static final C7294sK0 X = new C7294sK0(0, 8);
    public static final C7294sK0 Y = new C7294sK0(0, 9);
    public static final C7294sK0 Z = new C7294sK0(0, 10);
    public static final C7294sK0 a0 = new C7294sK0(0, 11);
    public static final C7294sK0 b0 = new C7294sK0(0, 12);
    public static final C7294sK0 c0 = new C7294sK0(0, 13);
    public static final C7294sK0 d0 = new C7294sK0(0, 14);
    public static final C7294sK0 e0 = new C7294sK0(0, 15);
    public static final C7294sK0 f0 = new C7294sK0(0, 16);
    public static final C7294sK0 g0 = new C7294sK0(0, 17);
    public static final C7294sK0 h0 = new C7294sK0(0, 18);
    public static final C7294sK0 i0 = new C7294sK0(0, 19);
    public static final C7294sK0 j0 = new C7294sK0(0, 20);
    public static final C7294sK0 k0 = new C7294sK0(0, 21);
    public static final C7294sK0 l0 = new C7294sK0(0, 22);
    public static final C7294sK0 m0 = new C7294sK0(0, 23);
    public static final C7294sK0 n0 = new C7294sK0(0, 24);
    public static final C7294sK0 o0 = new C7294sK0(0, 25);
    public static final C7294sK0 p0 = new C7294sK0(0, 26);
    public static final C7294sK0 q0 = new C7294sK0(0, 27);
    public static final C7294sK0 r0 = new C7294sK0(0, 28);
    public static final C7294sK0 s0 = new C7294sK0(0, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7294sK0(int i, int i2) {
        super(i);
        this.O = i2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        C1727Qp1 c1727Qp1;
        int i;
        int i2;
        boolean z = false;
        switch (this.O) {
            case 0:
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactoryC2720a3(8));
                scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
                return scheduledThreadPoolExecutor;
            case 1:
                C0764Hi1 c0764Hi1 = new C0764Hi1();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c0764Hi1.b(20L, timeUnit);
                c0764Hi1.d(120L, timeUnit);
                c0764Hi1.e(60L, timeUnit);
                return new C0868Ii1(c0764Hi1);
            case 2:
                return null;
            case 3:
                throw new IllegalStateException("CompositionLocal LocalLifecycleOwner not present".toString());
            case 4:
            case 5:
                return null;
            case 6:
                Paint paint = new Paint(1);
                paint.setTextAlign(Paint.Align.CENTER);
                paint.setFakeBoldText(true);
                return paint;
            case 7:
                C2366Wt0 c2366Wt0 = PM0.P;
                return AbstractC6217o03.g("red", C7562tO2.d0);
            case 8:
                return AbstractC5717m03.i(4);
            case 9:
                return AbstractC5717m03.i(0);
            case 10:
                return null;
            case 11:
                return Boolean.FALSE;
            case 12:
                return Executors.newSingleThreadExecutor(new ThreadFactoryC2720a3(9));
            case TYPE_UINT32_VALUE:
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                C3160bo0.f();
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                C3160bo0 c3160bo02 = MayaForegroundService.p5;
                M92 m92 = MayaForegroundService.V6;
                EnumC2859ab2 enumC2859ab2 = EnumC2859ab2.N;
                m92.getClass();
                m92.j(null, enumC2859ab2);
                return C0589Fq2.a;
            case 15:
                M92 m922 = MayaForegroundService.c7;
                Boolean bool = Boolean.FALSE;
                m922.getClass();
                m922.j(null, bool);
                SJ0 sj0 = SJ0.j;
                synchronized (sj0) {
                    sj0.g = false;
                    sj0.d = 0;
                    sj0.h = ((Number) sj0.a.a()).longValue() + 1800000;
                }
                return C0589Fq2.a;
            case 16:
                return AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            case TYPE_SINT32_VALUE:
                C3160bo0 c3160bo03 = MayaForegroundService.p5;
                M92 m923 = MayaForegroundService.X6;
                H30 h30 = H30.N;
                m923.getClass();
                m923.j(null, h30);
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                return AbstractC6217o03.g(MayaForegroundService.b6.N.getValue(), C7562tO2.d0);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return C0589Fq2.a;
            case 20:
                return "";
            case 21:
                long currentTimeMillis = System.currentTimeMillis();
                Set set = AbstractC1489Oi.a;
                ArrayList a = C1091Km0.a.a(currentTimeMillis - 30000);
                ArrayList arrayList = new ArrayList();
                Iterator it = a.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (currentTimeMillis - ((C0987Jm0) next).b <= 30000) {
                        arrayList.add(next);
                    }
                }
                if (arrayList.isEmpty()) {
                    i = 0;
                } else {
                    Iterator it2 = arrayList.iterator();
                    i = 0;
                    while (it2.hasNext()) {
                        if (((C0987Jm0) it2.next()).c == 3 && (i = i + 1) < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                }
                if (i >= 2) {
                    if (arrayList.isEmpty()) {
                        i2 = 0;
                    } else {
                        Iterator it3 = arrayList.iterator();
                        i2 = 0;
                        while (it3.hasNext()) {
                            if (((C0987Jm0) it3.next()).c == 1 && (i2 = i2 + 1) < 0) {
                                TK.r();
                                throw null;
                            }
                        }
                    }
                    if (i > i2) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            case 22:
                return Boolean.valueOf(OR2.a);
            case 23:
                return Boolean.TRUE;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                try {
                    c1727Qp1 = MemEmbedNative.pcPaths;
                    if (c1727Qp1 != null) {
                        System.load((String) c1727Qp1.N);
                        System.load((String) c1727Qp1.O);
                    } else {
                        System.loadLibrary("onnxruntime");
                        System.loadLibrary("memembed_jni");
                    }
                    z = true;
                } catch (Throwable unused) {
                }
                return Boolean.valueOf(z);
            case 25:
                return Boolean.TRUE;
            case 26:
                return M30.N;
            case 27:
                C7680ts0 c7680ts0 = C3494d81.c;
                if (c7680ts0 != null) {
                    c7680ts0.r();
                }
                return C0589Fq2.a;
            case 28:
                return Boolean.FALSE;
            default:
                return Boolean.FALSE;
        }
    }
}
