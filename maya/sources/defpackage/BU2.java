package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;
import com.getmaya.android.agentic.HunterSttNative;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes.dex */
public abstract class BU2 {
    public static final void a(List list, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        String str;
        long j;
        int i2;
        to.d0(1969330539);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(-658755857);
        boolean g = to.g(list);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        if (g || Q == c0767Hj0) {
            Q = C3923er0.o;
            to.l0(Q);
        }
        AbstractC1399Nl1 abstractC1399Nl1 = (AbstractC1399Nl1) Q;
        to.r(false);
        to.b0(-658753708);
        boolean g2 = to.g(list);
        Object Q2 = to.Q();
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (g2 || Q2 == c0767Hj0) {
            Q2 = AbstractC6217o03.g(null, c7562tO2);
            to.l0(Q2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q2;
        to.r(false);
        to.b0(-658748238);
        boolean g3 = to.g(list);
        Object Q3 = to.Q();
        if (g3 || Q3 == c0767Hj0) {
            Q3 = AbstractC6217o03.g(Boolean.valueOf(abstractC1399Nl1.i.get()), c7562tO2);
            to.l0(Q3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) Q3;
        Object k = AbstractC2628Zg2.k(-658746071, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g(null, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(-658744220, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(k2);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k2;
        to.r(false);
        AbstractC6793qJ2.e(to, new C4425gr0(context, list, interfaceC1367Nd1, null), list);
        Boolean bool = (Boolean) interfaceC1367Nd12.getValue();
        bool.getClass();
        String str2 = null;
        AbstractC6793qJ2.e(to, new C4926ir0(abstractC1399Nl1, interfaceC0439Ef0, interfaceC1367Nd12, interfaceC1367Nd13, context, list, interfaceC1367Nd1, interfaceC1367Nd14, null), bool);
        if (!TX2.b((Boolean) interfaceC1367Nd1.getValue(), Boolean.FALSE) && !((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C5176jr0(list, interfaceC0439Ef0, i, 0);
                return;
            }
            return;
        }
        C9113zb1 c9113zb1 = C9113zb1.b;
        float f = 6;
        AbstractC8216w03.a(to, d.f(c9113zb1, f));
        to.b0(-658721014);
        if (!HunterSttNative.INSTANCE.getAvailable()) {
            String h = p13.h(R.string.settings_voice_ears_device_unavailable, new Object[]{"arm64"}, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            C1589Ph.a.a();
            AbstractC2020Tk2.b(h, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            to.r(false);
            C5276kF1 v2 = to.v();
            if (v2 != null) {
                v2.d = new C5176jr0(list, interfaceC0439Ef0, i, 1);
                return;
            }
            return;
        }
        to.r(false);
        if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
            to.b0(1054763056);
            Integer num = (Integer) interfaceC1367Nd13.getValue();
            to.b0(-658711847);
            if (num != null) {
                str2 = p13.h(R.string.settings_voice_guardian_downloading_pct, new Object[]{String.valueOf(num.intValue())}, to);
            }
            to.r(false);
            if (str2 == null) {
                str2 = p13.g(R.string.settings_voice_guardian_downloading, to);
            }
            to.r(false);
            str = str2;
        } else if (((Boolean) interfaceC1367Nd14.getValue()).booleanValue()) {
            str = AT0.f(to, -658705797, R.string.shell_avatar_download_failed_net, to, false);
        } else {
            to.b0(-658703266);
            String h2 = p13.h(R.string.settings_core_adv_wp_not_downloaded_size, new Object[]{"Hunter STT", "180"}, to);
            to.r(false);
            str = h2;
        }
        C6655pl2 I2 = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
        if (((Boolean) interfaceC1367Nd14.getValue()).booleanValue()) {
            C1589Ph.a.a();
            j = C1589Ph.c().k;
        } else {
            C1589Ph.a.a();
            j = C1589Ph.c().q;
        }
        AbstractC2020Tk2.b(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I2, to, 0, 0, 65530);
        if (((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
            i2 = i;
        } else {
            i2 = i;
            AbstractC6028nG.a(p13.g(((Boolean) AbstractC4244g8.i(c9113zb1, f, to, interfaceC1367Nd14)).booleanValue() ? R.string.settings_voice_common_retry : R.string.settings_voice_guardian_download, to), new C1461Ob(context, list, interfaceC1367Nd14, interfaceC1367Nd13, interfaceC1367Nd12, 9), null, true, M03.F(), false, false, to, 3072, 100);
        }
        C5276kF1 v3 = to.v();
        if (v3 != null) {
            v3.d = new C5176jr0(list, interfaceC0439Ef0, i2, 2);
        }
    }

    public static final LinkedHashSet b(byte[] bArr) {
        ObjectInputStream objectInputStream;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (bArr.length == 0) {
            return linkedHashSet;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
            } catch (IOException e) {
                e.printStackTrace();
            }
            try {
                int readInt = objectInputStream.readInt();
                for (int i = 0; i < readInt; i++) {
                    linkedHashSet.add(new HQ(objectInputStream.readBoolean(), Uri.parse(objectInputStream.readUTF())));
                }
                PZ2.s(objectInputStream, null);
                PZ2.s(byteArrayInputStream, null);
                return linkedHashSet;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    PZ2.s(objectInputStream, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                PZ2.s(byteArrayInputStream, th3);
                throw th4;
            }
        }
    }

    public static final void c(AutoCloseable autoCloseable, Throwable th) {
        if (autoCloseable != null) {
            if (th == null) {
                autoCloseable.close();
                return;
            }
            try {
                autoCloseable.close();
            } catch (Throwable th2) {
                AbstractC4817iP2.c(th, th2);
            }
        }
    }

    public static double d(double d, double d2) {
        return d < d2 ? d2 : d;
    }

    public static float e(float f, float f2) {
        return f < f2 ? f2 : f;
    }

    public static long f(long j, long j2) {
        return j < j2 ? j2 : j;
    }

    public static Comparable g(LZ lz, LZ lz2) {
        return lz.compareTo(lz2) < 0 ? lz2 : lz;
    }

    public static float h(float f, float f2) {
        return f > f2 ? f2 : f;
    }

    public static long i(long j, long j2) {
        return j > j2 ? j2 : j;
    }

    public static double j(double d, double d2, double d3) {
        if (d2 <= d3) {
            return d < d2 ? d2 : d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    public static float k(float f, float f2, float f3) {
        if (f2 <= f3) {
            return f < f2 ? f2 : f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static int l(int i, int i2, int i3) {
        if (i2 <= i3) {
            return i < i2 ? i2 : i > i3 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i3 + " is less than minimum " + i2 + '.');
    }

    public static long m(long j, long j2, long j3) {
        if (j2 <= j3) {
            return j < j2 ? j2 : j > j3 ? j3 : j;
        }
        StringBuilder f = AbstractC8232w42.f(j3, "Cannot coerce value to an empty range: maximum ", " is less than minimum ");
        f.append(j2);
        f.append('.');
        throw new IllegalArgumentException(f.toString());
    }

    public static Comparable n(Float f, ZG zg) {
        if (zg.a()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + zg + '.');
        }
        float f2 = zg.a;
        if (ZG.b(f, Float.valueOf(f2)) && !ZG.b(Float.valueOf(f2), f)) {
            return Float.valueOf(f2);
        }
        float f3 = zg.b;
        return (!ZG.b(Float.valueOf(f3), f) || ZG.b(f, Float.valueOf(f3))) ? f : Float.valueOf(f3);
    }

    public static final int o(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        throw new IllegalArgumentException(AbstractC5894mj.i("Could not convert ", i, " to BackoffPolicy"));
    }

    public static final int p(int i) {
        if (i == 0) {
            return 1;
        }
        int i2 = 2;
        if (i != 1) {
            if (i == 2) {
                return 3;
            }
            i2 = 4;
            if (i != 3) {
                if (i == 4) {
                    return 5;
                }
                if (Build.VERSION.SDK_INT < 30 || i != 5) {
                    throw new IllegalArgumentException(AbstractC5894mj.i("Could not convert ", i, " to NetworkType"));
                }
                return 6;
            }
        }
        return i2;
    }

    public static final int q(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 2;
        }
        throw new IllegalArgumentException(AbstractC5894mj.i("Could not convert ", i, " to OutOfQuotaPolicy"));
    }

    public static final int r(int i) {
        if (i == 0) {
            return 1;
        }
        int i2 = 2;
        if (i != 1) {
            if (i == 2) {
                return 3;
            }
            i2 = 4;
            if (i != 3) {
                if (i == 4) {
                    return 5;
                }
                if (i == 5) {
                    return 6;
                }
                throw new IllegalArgumentException(AbstractC5894mj.i("Could not convert ", i, " to State"));
            }
        }
        return i2;
    }

    public static int s(C9204zy0 c9204zy0, DE1 de1) {
        try {
            if (c9204zy0.isEmpty()) {
                throw new IllegalArgumentException("Cannot get random in empty range: " + c9204zy0);
            }
            int i = c9204zy0.N;
            int i2 = c9204zy0.O;
            return i2 < Integer.MAX_VALUE ? de1.g(i, i2 + 1) : i > Integer.MIN_VALUE ? de1.g(i - 1, i2) + 1 : de1.e();
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    public static final int t(int i) {
        int C = AbstractC8195vw.C(i);
        if (C == 0) {
            return 0;
        }
        if (C == 1) {
            return 1;
        }
        if (C == 2) {
            return 2;
        }
        if (C == 3) {
            return 3;
        }
        if (C == 4) {
            return 4;
        }
        if (C == 5) {
            return 5;
        }
        throw new RuntimeException();
    }

    public static C8704xy0 u(C9204zy0 c9204zy0, int i) {
        boolean z = i > 0;
        Integer valueOf = Integer.valueOf(i);
        if (z) {
            if (c9204zy0.P <= 0) {
                i = -i;
            }
            return new C8704xy0(c9204zy0.N, c9204zy0.O, i);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + valueOf + '.');
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [zy0, xy0] */
    public static C9204zy0 v(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new C8704xy0(i, i2 - 1, 1);
        }
        C9204zy0 c9204zy0 = C9204zy0.Q;
        return C9204zy0.Q;
    }
}
