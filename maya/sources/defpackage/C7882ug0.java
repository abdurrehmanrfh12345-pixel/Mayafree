package defpackage;

import android.content.Context;
import android.media.SoundPool;
import android.os.SystemClock;
import com.google.crypto.tink.subtle.Base64;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.LongUnaryOperator;

/* renamed from: ug0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7882ug0 {
    public static final C7882ug0 a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static volatile SoundPool d;
    public static final AtomicIntegerArray e;
    public static final ConcurrentHashMap.KeySetView f;
    public static final AtomicIntegerArray g;
    public static final E7 h;
    public static final M92 i;
    public static final ME1 j;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, ug0] */
    static {
        C2980b50 c2980b50 = EnumC3097bY1.p0;
        e = new AtomicIntegerArray(c2980b50.d());
        f = ConcurrentHashMap.newKeySet();
        g = new AtomicIntegerArray(c2980b50.d());
        h = new E7(4);
        M92 b2 = AbstractC8066vP2.b(Boolean.TRUE);
        i = b2;
        j = new ME1(b2);
    }

    public static void a(Context context) {
        if (c.compareAndSet(false, true)) {
            KX2.d(b, null, 0, new C7132rg0(context.getApplicationContext(), null), 3);
        }
    }

    public static void b(C7882ug0 c7882ug0, EnumC3097bY1 enumC3097bY1, float f2, int i2) {
        SoundPool soundPool;
        int i3;
        Object obj;
        Object rk1;
        int i4;
        float f3 = (i2 & 2) != 0 ? 1.0f : f2;
        c7882ug0.getClass();
        if (((Boolean) i.getValue()).booleanValue() && (soundPool = d) != null && (i3 = e.get(enumC3097bY1.ordinal())) != 0 && f.contains(Integer.valueOf(i3))) {
            float k = BU2.k(f3, 0.0f, 1.0f);
            if (k <= 0.0f) {
                return;
            }
            long elapsedRealtime = SystemClock.elapsedRealtime();
            E7 e7 = h;
            synchronized (e7) {
                int ordinal = enumC3097bY1.ordinal();
                long[] jArr = (long[]) e7.P;
                long j2 = jArr[ordinal];
                if (elapsedRealtime - j2 < e7.O && elapsedRealtime >= j2) {
                    float[] fArr = (float[]) e7.N;
                    if (k > fArr[ordinal]) {
                        fArr[ordinal] = k;
                        obj = new C3848eY1(k);
                    } else {
                        obj = C3347cY1.a;
                    }
                }
                jArr[ordinal] = elapsedRealtime;
                ((float[]) e7.N)[ordinal] = k;
                obj = C3598dY1.a;
            }
            if (obj.equals(C3347cY1.a)) {
                return;
            }
            if (obj instanceof C3848eY1) {
                int i5 = g.get(enumC3097bY1.ordinal());
                if (i5 != 0) {
                    try {
                        soundPool.setVolume(i5, ((C3848eY1) obj).a, ((C3848eY1) obj).a);
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            }
            obj.equals(C3598dY1.a);
            DE1.N.getClass();
            float k2 = BU2.k(1.0f * (enumC3097bY1.O ? (float) ((BU2.j(DE1.O.c(), 0.0d, 1.0d) * 0.12d) + 0.94d) : 1.0f), 0.5f, 2.0f);
            AtomicLong atomicLong = AbstractC1515Oo1.a;
            long j3 = (enumC3097bY1.N / k2) + 1;
            if (j3 > 0) {
                final long j4 = elapsedRealtime + j3;
                AbstractC1515Oo1.a.updateAndGet(new LongUnaryOperator() { // from class: No1
                    @Override // java.util.function.LongUnaryOperator
                    public final long applyAsLong(long j5) {
                        return Math.max(j5, j4);
                    }
                });
            }
            try {
                switch (enumC3097bY1.ordinal()) {
                    case 3:
                    case 5:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case TYPE_ENUM_VALUE:
                    case 15:
                    case 16:
                    case 21:
                        i4 = 1;
                        break;
                    case 4:
                    case 6:
                    case 11:
                    case 12:
                    case TYPE_UINT32_VALUE:
                    default:
                        i4 = 0;
                        break;
                    case TYPE_SINT32_VALUE:
                    case TYPE_SINT64_VALUE:
                    case Base64.Encoder.LINE_GROUPS /* 19 */:
                    case 20:
                        i4 = 2;
                        break;
                }
                rk1 = Integer.valueOf(soundPool.play(i3, k, k, i4, 0, k2));
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (rk1 instanceof RK1) {
                rk1 = 0;
            }
            g.set(enumC3097bY1.ordinal(), ((Number) rk1).intValue());
        }
    }

    public static void d(Context context, boolean z) {
        M92 m92 = i;
        Boolean valueOf = Boolean.valueOf(z);
        m92.getClass();
        m92.j(null, valueOf);
        if (!z) {
            try {
                SoundPool soundPool = d;
                if (soundPool != null) {
                    soundPool.autoPause();
                }
            } catch (Throwable unused) {
            }
        }
        KX2.d(b, null, 0, new C7632tg0(null, context.getApplicationContext(), z), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0070 -> B:10:0x0083). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0080 -> B:10:0x0083). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(List list, CS cs) {
        C7382sg0 c7382sg0;
        int i2;
        long uptimeMillis;
        C7882ug0 c7882ug0;
        Iterator it;
        if (cs instanceof C7382sg0) {
            c7382sg0 = (C7382sg0) cs;
            int i3 = c7382sg0.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c7382sg0.W = i3 - Integer.MIN_VALUE;
                Object obj = c7382sg0.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c7382sg0.W;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i2 != 0) {
                    LX2.c(obj);
                    if (list.isEmpty()) {
                        return c0589Fq2;
                    }
                    uptimeMillis = SystemClock.uptimeMillis();
                    c7882ug0 = this;
                    it = SK.k0(list, new IT(22)).iterator();
                    if (it.hasNext()) {
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    uptimeMillis = c7382sg0.T;
                    YT yt = c7382sg0.S;
                    it = c7382sg0.R;
                    c7882ug0 = c7382sg0.Q;
                    LX2.c(obj);
                    b(c7882ug0, yt.b, yt.c, 4);
                    if (it.hasNext()) {
                        yt = (YT) it.next();
                        long uptimeMillis2 = (yt.a + uptimeMillis) - SystemClock.uptimeMillis();
                        if (uptimeMillis2 > 0) {
                            c7382sg0.Q = c7882ug0;
                            c7382sg0.R = it;
                            c7382sg0.S = yt;
                            c7382sg0.T = uptimeMillis;
                            c7382sg0.W = 1;
                            if (AbstractC4040fJ2.d(uptimeMillis2, c7382sg0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                        }
                        b(c7882ug0, yt.b, yt.c, 4);
                        if (it.hasNext()) {
                            return c0589Fq2;
                        }
                    }
                }
            }
        }
        c7382sg0 = new C7382sg0(this, cs);
        Object obj2 = c7382sg0.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c7382sg0.W;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i2 != 0) {
        }
    }
}
