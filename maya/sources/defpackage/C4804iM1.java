package defpackage;

import android.content.Context;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.Range;
import android.widget.EditText;
import com.google.crypto.tink.subtle.Base64;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: iM1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C4804iM1 implements InterfaceC4752i91, InterfaceC2296Wb2, InterfaceC7449sx, InterfaceC3430ct0, JE1, InterfaceC2310Wf0, InterfaceC2269Vv {
    public static C4804iM1 P;
    public static volatile C4804iM1 T;
    public final /* synthetic */ int N;
    public Object O;
    public static final C5053jM1 Q = new C5053jM1(0, false, false, 0, 0);
    public static final C4804iM1 R = new C4804iM1(new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f}, 1);
    public static final UG S = new UG(27);
    public static final C1071Kh0 U = new C1071Kh0(1);

    public /* synthetic */ C4804iM1(int i, boolean z) {
        this.N = i;
    }

    public static IE2 w(C4804iM1 c4804iM1, IE2 ie2, long j, int i, int i2, int i3, List list, int i4) {
        long j2 = (i4 & 2) != 0 ? ie2.b : j;
        int i5 = (i4 & 4) != 0 ? ie2.c : i;
        int i6 = (i4 & 8) != 0 ? ie2.d : i2;
        int i7 = (i4 & 16) != 0 ? ie2.f : i3;
        List list2 = (i4 & 32) != 0 ? ie2.g : list;
        c4804iM1.getClass();
        return new IE2(ie2.a, j2, i5, i6, ie2.e, i7, list2);
    }

    public static C4804iM1 x(C7199rx c7199rx) {
        CameraCharacteristics.Key key;
        int i = Build.VERSION.SDK_INT;
        C4804iM1 c4804iM1 = null;
        if (i >= 33) {
            key = CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES;
            DynamicRangeProfiles j = U0.j(c7199rx.a(key));
            if (j != null) {
                AbstractC9082zT2.h("DynamicRangeProfiles can only be converted to DynamicRangesCompat on API 33 or higher.", i >= 33);
                c4804iM1 = new C4804iM1(new C2717a20(j), 24);
            }
        }
        return c4804iM1 == null ? C2968b20.a : c4804iM1;
    }

    public static synchronized C4804iM1 y() {
        C4804iM1 c4804iM1;
        synchronized (C4804iM1.class) {
            try {
                if (P == null) {
                    P = new C4804iM1(0, false);
                }
                c4804iM1 = P;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4804iM1;
    }

    public C4862ib A(String str, String str2) {
        IE2 ie2 = (IE2) this.O;
        long j = ie2.b;
        H30 h30 = H30.N;
        int i = ie2.c;
        this.O = new IE2(false, j, i, 0, Float.NaN, 0, h30);
        return new C4862ib(str, AbstractC4244g8.k(str2, i, " entries="), false);
    }

    public void B(HashMap hashMap) {
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            HashMap hashMap2 = (HashMap) this.O;
            if (value == null) {
                hashMap2.put(str, null);
            } else {
                Class<?> cls = value.getClass();
                if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
                    hashMap2.put(str, value);
                } else {
                    int i = 0;
                    if (cls == boolean[].class) {
                        boolean[] zArr = (boolean[]) value;
                        C9083zU c9083zU = C9083zU.b;
                        Boolean[] boolArr = new Boolean[zArr.length];
                        while (i < zArr.length) {
                            boolArr[i] = Boolean.valueOf(zArr[i]);
                            i++;
                        }
                        hashMap2.put(str, boolArr);
                    } else if (cls == byte[].class) {
                        byte[] bArr = (byte[]) value;
                        C9083zU c9083zU2 = C9083zU.b;
                        Byte[] bArr2 = new Byte[bArr.length];
                        while (i < bArr.length) {
                            bArr2[i] = Byte.valueOf(bArr[i]);
                            i++;
                        }
                        hashMap2.put(str, bArr2);
                    } else if (cls == int[].class) {
                        int[] iArr = (int[]) value;
                        C9083zU c9083zU3 = C9083zU.b;
                        Integer[] numArr = new Integer[iArr.length];
                        while (i < iArr.length) {
                            numArr[i] = Integer.valueOf(iArr[i]);
                            i++;
                        }
                        hashMap2.put(str, numArr);
                    } else if (cls == long[].class) {
                        long[] jArr = (long[]) value;
                        C9083zU c9083zU4 = C9083zU.b;
                        Long[] lArr = new Long[jArr.length];
                        while (i < jArr.length) {
                            lArr[i] = Long.valueOf(jArr[i]);
                            i++;
                        }
                        hashMap2.put(str, lArr);
                    } else if (cls == float[].class) {
                        float[] fArr = (float[]) value;
                        C9083zU c9083zU5 = C9083zU.b;
                        Float[] fArr2 = new Float[fArr.length];
                        while (i < fArr.length) {
                            fArr2[i] = Float.valueOf(fArr[i]);
                            i++;
                        }
                        hashMap2.put(str, fArr2);
                    } else {
                        if (cls != double[].class) {
                            throw new IllegalArgumentException("Key " + str + " has invalid type " + cls);
                        }
                        double[] dArr = (double[]) value;
                        C9083zU c9083zU6 = C9083zU.b;
                        Double[] dArr2 = new Double[dArr.length];
                        while (i < dArr.length) {
                            dArr2[i] = Double.valueOf(dArr[i]);
                            i++;
                        }
                        hashMap2.put(str, dArr2);
                    }
                }
            }
        }
    }

    public void C(boolean z) {
        C8976z30 c8976z30 = (C8976z30) ((C4275gF2) ((CP) this.O).O).P;
        if (c8976z30.Q != z) {
            if (c8976z30.P != null) {
                C4976j30 a = C4976j30.a();
                C8726y30 c8726y30 = c8976z30.P;
                a.getClass();
                AbstractC9082zT2.g(c8726y30, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(c8726y30);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            c8976z30.Q = z;
            if (z) {
                C8976z30.a(c8976z30.N, C4976j30.a().b());
            }
        }
    }

    @Override // defpackage.JE1
    public InterfaceC5814mP c() {
        switch (this.N) {
            case TYPE_UINT32_VALUE:
                return C7411sn1.P;
            default:
                return (InterfaceC5814mP) this.O;
        }
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void e(Object obj) {
        C5701lx0 c5701lx0 = (C5701lx0) obj;
        C5731m40 c5731m40 = (C5731m40) this.O;
        c5731m40.p.getClass();
        long p = C0779Hm0.p();
        if (c5701lx0.f.get()) {
            throw new IllegalStateException("The buffer is submitted or canceled.");
        }
        AbstractC9082zT2.e(p >= 0);
        c5701lx0.g = p;
        if (c5701lx0.f.get()) {
            throw new IllegalStateException("The buffer is submitted or canceled.");
        }
        c5701lx0.h = true;
        c5701lx0.b();
        OJ2.a(OJ2.g(c5701lx0.d), new CP(this, 28), c5731m40.h);
    }

    @Override // defpackage.InterfaceC4752i91
    public void g(P81 p81, boolean z) {
        if (p81 instanceof SubMenuC0633Gb2) {
            ((SubMenuC0633Gb2) p81).v.j().c(false);
        }
        InterfaceC4752i91 interfaceC4752i91 = ((C7971v2) this.O).R;
        if (interfaceC4752i91 != null) {
            interfaceC4752i91.g(p81, z);
        }
    }

    @Override // defpackage.InterfaceC2296Wb2
    public Object get() {
        C1393Nk c1393Nk = (C1393Nk) this.O;
        int i = c1393Nk.c;
        if (i == -1) {
            i = 5;
        }
        int i2 = c1393Nk.b;
        if (i2 == -1) {
            i2 = 2;
        }
        int i3 = c1393Nk.e;
        if (i3 == -1) {
            i3 = 1;
        }
        Range range = C1393Nk.g;
        Range range2 = c1393Nk.d;
        int c = range.equals(range2) ? 44100 : AbstractC5086jU2.c(range2, i3, i2, ((Integer) range2.getUpper()).intValue());
        List list = C1289Mk.e;
        C1476Oe2 c1476Oe2 = new C1476Oe2(4);
        c1476Oe2.O = -1;
        c1476Oe2.P = -1;
        c1476Oe2.Q = -1;
        c1476Oe2.R = -1;
        c1476Oe2.O = Integer.valueOf(i);
        c1476Oe2.R = Integer.valueOf(i2);
        c1476Oe2.Q = Integer.valueOf(i3);
        c1476Oe2.P = Integer.valueOf(c);
        return c1476Oe2.e();
    }

    @Override // defpackage.InterfaceC3430ct0
    public void m(C4182ft0 c4182ft0) {
        ((InterfaceC1761Qy) this.O).k(new C1134Kx(AbstractC5894mj.s("Photo fail: ", c4182ft0.getMessage()), null, false));
    }

    @Override // defpackage.InterfaceC2310Wf0
    public void o(Throwable th) {
        ((C5731m40) this.O).b(0, "Unable to acquire InputBuffer.", th);
    }

    @Override // defpackage.InterfaceC2269Vv
    public Object p(C2165Uv c2165Uv) {
        C2414Xf0 c2414Xf0 = (C2414Xf0) this.O;
        AbstractC9082zT2.h("The result can only set once!", c2414Xf0.O == null);
        c2414Xf0.O = c2165Uv;
        return "FutureChain[" + c2414Xf0 + "]";
    }

    @Override // defpackage.InterfaceC3430ct0
    public void r(C0123Be0 c0123Be0) {
        Uri uri = (Uri) c0123Be0.O;
        ((InterfaceC1761Qy) this.O).k(new C1134Kx("Photo save · Pictures/Maya", uri != null ? uri.toString() : null, true));
    }

    public String toString() {
        switch (this.N) {
            case 1:
                return "Bradford";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.InterfaceC4752i91
    public boolean u(P81 p81) {
        C7971v2 c7971v2 = (C7971v2) this.O;
        if (p81 == c7971v2.P) {
            return false;
        }
        ((SubMenuC0633Gb2) p81).w.getClass();
        c7971v2.getClass();
        InterfaceC4752i91 interfaceC4752i91 = c7971v2.R;
        if (interfaceC4752i91 != null) {
            return interfaceC4752i91.u(p81);
        }
        return false;
    }

    public void v() {
        ((C2966b13) ((C9126ze2) this.O).O).j(null);
    }

    public KeyListener z(KeyListener keyListener) {
        if (!(!(keyListener instanceof NumberKeyListener))) {
            return keyListener;
        }
        ((C4275gF2) ((CP) this.O).O).getClass();
        if (keyListener instanceof C6976r30) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new C6976r30(keyListener);
    }

    public /* synthetic */ C4804iM1(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    public C4804iM1(Context context) {
        this.N = 2;
        this.O = context.getSharedPreferences("maya_episodic", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
    
        if (r9 != 5) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002a, code lost:
    
        if (r7 == 1) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003f A[LOOP:1: B:13:0x003d->B:14:0x003f, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4804iM1(int[] iArr, float[] fArr, float[][] fArr2) {
        int length;
        int i;
        this.N = 7;
        int length2 = fArr.length - 1;
        C2005Th[][] c2005ThArr = new C2005Th[length2];
        int i2 = 1;
        int i3 = 1;
        for (int i4 = 0; i4 < length2; i4++) {
            int i5 = iArr[i4];
            int i6 = 3;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 != 2) {
                        if (i5 != 3) {
                            i6 = 4;
                            if (i5 != 4) {
                                i6 = 5;
                            }
                        }
                    }
                    i2 = 2;
                    i3 = i2;
                    float[] fArr3 = fArr2[i4];
                    length = (fArr3.length % 2) + (fArr3.length / 2);
                    C2005Th[] c2005ThArr2 = new C2005Th[length];
                    i = 0;
                    while (i < length) {
                        int i7 = i * 2;
                        float f = fArr[i4];
                        int i8 = i4 + 1;
                        float f2 = fArr[i8];
                        float[] fArr4 = fArr2[i4];
                        float f3 = fArr4[i7];
                        int i9 = i7 + 1;
                        float f4 = fArr4[i9];
                        float[] fArr5 = fArr2[i8];
                        int i10 = i;
                        c2005ThArr2[i10] = new C2005Th(i3, f, f2, f3, f4, fArr5[i7], fArr5[i9]);
                        i = i10 + 1;
                    }
                    c2005ThArr[i4] = c2005ThArr2;
                }
                i2 = 1;
                i3 = i2;
                float[] fArr32 = fArr2[i4];
                length = (fArr32.length % 2) + (fArr32.length / 2);
                C2005Th[] c2005ThArr22 = new C2005Th[length];
                i = 0;
                while (i < length) {
                }
                c2005ThArr[i4] = c2005ThArr22;
            }
            i3 = i6;
            float[] fArr322 = fArr2[i4];
            length = (fArr322.length % 2) + (fArr322.length / 2);
            C2005Th[] c2005ThArr222 = new C2005Th[length];
            i = 0;
            while (i < length) {
            }
            c2005ThArr[i4] = c2005ThArr222;
        }
        this.O = c2005ThArr;
    }

    public C4804iM1(CameraCaptureSession cameraCaptureSession, Handler handler) {
        this.N = 12;
        if (Build.VERSION.SDK_INT >= 28) {
            this.O = new C6527pF2(cameraCaptureSession, null);
        } else {
            this.O = new C6527pF2(cameraCaptureSession, new C6200nx(handler));
        }
    }

    public C4804iM1(EditText editText) {
        this.N = 6;
        this.O = new CP(editText);
    }

    /* JADX WARN: Type inference failed for: r5v15, types: [pP0, java.lang.Object] */
    public C4804iM1(int i) {
        InterfaceC7251s91 interfaceC7251s91;
        this.N = i;
        switch (i) {
            case 8:
                this.O = new AtomicBoolean(false);
                return;
            case TYPE_UINT32_VALUE:
                this.O = new C5151jl(new Object());
                return;
            case 15:
                this.O = new C9126ze2(14, (byte) 0);
                return;
            case 16:
                this.O = new AtomicInteger(0);
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.O = new U00(C6885qg2.h, TimeUnit.MINUTES);
                return;
            case 20:
                this.O = new HashMap();
                return;
            case 21:
                this.O = DT2.b(Looper.getMainLooper());
                return;
            case 22:
                this.O = (C6970r12) MX.a.b(C6970r12.class);
                return;
            case 26:
                this.O = (L60) MX.a.b(L60.class);
                return;
            default:
                try {
                    interfaceC7251s91 = (InterfaceC7251s91) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    interfaceC7251s91 = U;
                }
                InterfaceC7251s91[] interfaceC7251s91Arr = {C1071Kh0.b, interfaceC7251s91};
                ?? obj = new Object();
                obj.a = interfaceC7251s91Arr;
                Charset charset = AbstractC1866Ry0.a;
                this.O = obj;
                return;
        }
    }
}
