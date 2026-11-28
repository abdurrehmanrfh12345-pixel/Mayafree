package defpackage;

import android.content.Context;
import androidx.security.crypto.MasterKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.tensorflow.lite.Interpreter;

/* renamed from: Nc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1363Nc1 {
    public C1460Oa2 A;
    public final LinkedBlockingQueue B;
    public final AtomicBoolean C;
    public Thread D;
    public N91 E;
    public volatile long F;
    public volatile EnumC1467Oc1 G;
    public final Context a;
    public volatile C0948Jc1 b;
    public final InterfaceC0959Jf0 c;
    public final InterfaceC0439Ef0 d;
    public final InterfaceC0439Ef0 e;
    public final InterfaceC0543Ff0 f;
    public final InterfaceC0543Ff0 g;
    public final C1219Ls1 h;
    public final boolean i;
    public final InterfaceC0543Ff0 j;
    public final C4526hF2 k;
    public final C2317Wh l;
    public final C8155vm m;
    public final T72 n;
    public final C3222c30 o;
    public final C3160bo0 p;
    public final C0123Be0 q;
    public final X8 r;
    public final C4804iM1 s;
    public C5640li t;
    public final C1242Ly0 u;
    public final C1658Py0 v;
    public WW w;
    public long x;
    public final AtomicBoolean y;
    public C1060Ke1 z;

    /* JADX WARN: Type inference failed for: r5v9, types: [Ly0, java.lang.Object] */
    public C1363Nc1(Context context, C0948Jc1 c0948Jc1, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, AbstractC4732i41 abstractC4732i41, InterfaceC0543Ff0 interfaceC0543Ff0, C1219Ls1 c1219Ls1, AbstractC4732i41 abstractC4732i412, int i) {
        InterfaceC0543Ff0 interfaceC0543Ff02 = (i & 32) != 0 ? C3995f81.a0 : abstractC4732i41;
        c1219Ls1 = (i & 128) != 0 ? O91.a : c1219Ls1;
        boolean z = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0;
        InterfaceC0543Ff0 interfaceC0543Ff03 = (i & 512) != 0 ? C3995f81.b0 : abstractC4732i412;
        this.a = context;
        this.b = c0948Jc1;
        this.c = interfaceC0959Jf0;
        this.d = interfaceC0439Ef0;
        this.e = interfaceC0439Ef02;
        this.f = interfaceC0543Ff02;
        this.g = interfaceC0543Ff0;
        this.h = c1219Ls1;
        this.i = z;
        this.j = interfaceC0543Ff03;
        this.k = C4526hF2.U.z(context);
        C2317Wh c2317Wh = new C2317Wh(4);
        c2317Wh.O = 0.003f;
        this.l = c2317Wh;
        this.m = new C8155vm(1);
        this.n = new T72();
        this.o = new C3222c30(1);
        C3160bo0 c3160bo0 = new C3160bo0(11);
        EnumC7033rH1 enumC7033rH1 = EnumC7033rH1.SOLO;
        this.p = c3160bo0;
        ST1 st1 = this.b.a;
        C0123Be0 c0123Be0 = new C0123Be0(25);
        c0123Be0.O = st1;
        this.q = c0123Be0;
        this.r = new X8();
        C5911mn0 c5911mn0 = new C5911mn0();
        C4804iM1 c4804iM1 = new C4804iM1(28, false);
        c4804iM1.O = c5911mn0;
        this.s = c4804iM1;
        float max = Math.max(1.0f, this.b.b * 0.6f);
        ?? obj = new Object();
        obj.a = max;
        this.u = obj;
        this.v = new C1658Py0(new C1259Mc1(this, 0));
        this.y = new AtomicBoolean(false);
        this.B = new LinkedBlockingQueue();
        this.C = new AtomicBoolean(false);
        this.G = EnumC1467Oc1.N;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x07ba  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x07cc  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x080e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x08f6  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x09ca  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0a53  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0a74  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0a91  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0b68  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0b7e  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0aac  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0a56  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0988  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0823  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x07ed  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x07bc  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x07a2  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0769  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x06f5  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05a2  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04eb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:479:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0650  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x06c8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x073c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x079f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(C1363Nc1 c1363Nc1, C5687lt2 c5687lt2) {
        float[] fArr;
        C1860Rw2 v;
        float[] fArr2;
        short[] sArr;
        long j;
        long j2;
        boolean z;
        C1060Ke1 c1060Ke1;
        float f;
        U72 u72;
        boolean z2;
        float f2;
        C2317Wh c2317Wh;
        float f3;
        float f4;
        long j3;
        double d;
        float[] fArr3;
        U72 u722;
        C2317Wh c2317Wh2;
        float f5;
        float f6;
        float[] fArr4;
        long j4;
        float f7;
        float f8;
        float f9;
        float f10;
        float sqrt;
        float size;
        int i;
        float f11;
        float f12;
        float f13;
        int i2;
        int i3;
        float[] fArr5;
        float f14;
        C2317Wh c2317Wh3;
        int i4;
        float f15;
        KD1 kd1;
        C8155vm c8155vm;
        LD1 ld1;
        GY gy;
        int i5;
        U72 u723;
        int i6;
        C0065Ap2 c0065Ap2;
        int i7;
        String str;
        boolean z3;
        boolean z4;
        C5640li c5640li;
        float f16;
        String str2;
        int i8;
        String format;
        C7053rM1 c7053rM1;
        int i9;
        C5687lt2 c5687lt22;
        EnumC7033rH1 enumC7033rH1;
        long j5;
        boolean z5;
        long j6;
        boolean z6;
        C3886ei c3886ei;
        int i10;
        C1363Nc1 c1363Nc12 = c1363Nc1;
        c1363Nc1.getClass();
        long j7 = c5687lt2.b;
        C1242Ly0 c1242Ly0 = c1363Nc12.u;
        if (c1242Ly0.d) {
            if (((float) (j7 - c1242Ly0.c)) / 1000.0f > 0.0f) {
                float exp = c1242Ly0.b * ((float) Math.exp((-r4) / c1242Ly0.a));
                c1242Ly0.b = exp;
                if (exp < 0.001f) {
                    c1242Ly0.b = 0.0f;
                }
                c1242Ly0.c = j7;
            }
        } else {
            c1242Ly0.d = true;
            c1242Ly0.c = j7;
        }
        short[] e = c1363Nc12.h.e(c5687lt2.a, c5687lt2.b);
        int length = e.length;
        float[] fArr6 = new float[length];
        for (int i11 = 0; i11 < length; i11++) {
            fArr6[i11] = e[i11] / 32768.0f;
        }
        try {
            fArr = C2994b82.d.p(c1363Nc12.a).b(fArr6);
        } catch (Throwable unused) {
            fArr = fArr6;
        }
        T72 t72 = c1363Nc12.n;
        if (fArr.length < 8000) {
            fArr = fArr6;
        }
        t72.getClass();
        int length2 = fArr.length;
        U72 u724 = T72.P;
        float f17 = 0.55f;
        if (length2 >= 8000) {
            try {
                C2172Uw2 c2172Uw2 = C2172Uw2.a;
                v = C2172Uw2.v(fArr);
                fArr2 = v.e;
            } catch (Throwable unused2) {
            }
            if (fArr2 != null) {
                String str3 = v.a;
                boolean z7 = v.d;
                String str4 = z7 ? str3 : null;
                if (str4 == null || AbstractC2396Xa2.p(str4)) {
                    ArrayList arrayList = (ArrayList) t72.O;
                    Iterator it = arrayList.iterator();
                    S72 s72 = null;
                    float f18 = -1.0f;
                    while (it.hasNext()) {
                        S72 s722 = (S72) it.next();
                        H72 h72 = I72.g;
                        Iterator it2 = it;
                        float d2 = H72.d(s722.b, fArr2);
                        if (d2 > f18) {
                            f18 = d2;
                            s72 = s722;
                        }
                        it = it2;
                    }
                    if (s72 == null || f18 < 0.55f) {
                        long j8 = t72.N;
                        sArr = e;
                        t72.N = j8 + 1;
                        arrayList.add(new S72(j8, Arrays.copyOf(fArr2, fArr2.length)));
                        while (arrayList.size() > 8) {
                            arrayList.remove(0);
                        }
                        j = j8;
                        if (z7) {
                            C2172Uw2 c2172Uw22 = C2172Uw2.a;
                            if (C2172Uw2.J(v.b).equals("boss")) {
                                z = true;
                                if (!z7) {
                                    str3 = "";
                                }
                                u724 = new U72(j, z, true, str3, v.c);
                                U72 u725 = u724;
                                c1060Ke1 = c1363Nc12.z;
                                if (c1060Ke1 == null) {
                                    f = c1060Ke1.d;
                                    c1060Ke1.d = 0.0f;
                                } else {
                                    f = 0.0f;
                                }
                                boolean z8 = f < 0.5f || (u725.c && u725.b && f >= 0.25f);
                                C2317Wh c2317Wh4 = c1363Nc12.l;
                                c2317Wh4.getClass();
                                if (length >= 4000) {
                                    kd1 = KD1.k;
                                    u72 = u725;
                                    z2 = z8;
                                    f2 = f;
                                    j3 = j7;
                                } else {
                                    float a = C2317Wh.a(0, length, fArr6);
                                    float log = (float) ((Math.log(a + 1.0E-7f) * 20.0d) / Math.log(10.0d));
                                    float log2 = log - ((float) ((Math.log(c2317Wh4.O + 1.0E-7f) * 20.0d) / Math.log(10.0d)));
                                    float f19 = 0.0f;
                                    double d3 = 0.0d;
                                    double d4 = 0.0d;
                                    for (int i12 = 0; i12 < length; i12++) {
                                        float f20 = fArr6[i12];
                                        f19 = (f19 * 0.456f) + (0.544f * f20);
                                        float f21 = f20 - f19;
                                        d4 += f19 * f19;
                                        d3 += f21 * f21;
                                    }
                                    float log10 = (float) (Math.log10((d3 + 1.0E-9d) / (d4 + 1.0E-9d)) * 10.0d);
                                    if (length < 1024) {
                                        fArr3 = new float[0];
                                        u72 = u725;
                                        z2 = z8;
                                        f2 = f;
                                        c2317Wh = c2317Wh4;
                                        f3 = log10;
                                        f4 = log;
                                        j3 = j7;
                                        d = 0.0d;
                                    } else {
                                        int i13 = ((length - 1024) / 512) + 1;
                                        float[] fArr7 = new float[i13];
                                        float[] fArr8 = new float[1024];
                                        int i14 = 0;
                                        while (i14 < i13) {
                                            int i15 = i13;
                                            boolean z9 = z8;
                                            System.arraycopy(fArr6, i14 * 512, fArr8, 0, 1024);
                                            float f22 = 16000;
                                            int i16 = (int) (f22 / 400.0f);
                                            if (i16 < 2) {
                                                i16 = 2;
                                            }
                                            int e2 = AbstractC4078fT0.e(f22 / 60.0f);
                                            float f23 = f;
                                            if (e2 > 512) {
                                                e2 = 512;
                                            }
                                            if (e2 <= i16) {
                                                u722 = u725;
                                                c2317Wh2 = c2317Wh4;
                                                f5 = log10;
                                                f6 = log;
                                                fArr4 = fArr8;
                                                j4 = j7;
                                                f8 = 0.0f;
                                            } else {
                                                int i17 = e2 + 1;
                                                u722 = u725;
                                                float[] fArr9 = new float[i17];
                                                if (i16 <= e2) {
                                                    j4 = j7;
                                                    int i18 = i16;
                                                    while (true) {
                                                        int i19 = 1024 - i18;
                                                        c2317Wh2 = c2317Wh4;
                                                        f5 = log10;
                                                        double d5 = 0.0d;
                                                        int i20 = 0;
                                                        while (i20 < i19) {
                                                            float f24 = fArr8[i20] - fArr8[i20 + i18];
                                                            d5 += f24 * f24;
                                                            i20++;
                                                            log = log;
                                                            i19 = i19;
                                                            fArr8 = fArr8;
                                                        }
                                                        f6 = log;
                                                        fArr4 = fArr8;
                                                        fArr9[i18] = (float) d5;
                                                        if (i18 == e2) {
                                                            break;
                                                        }
                                                        i18++;
                                                        c2317Wh4 = c2317Wh2;
                                                        log10 = f5;
                                                        log = f6;
                                                        fArr8 = fArr4;
                                                    }
                                                } else {
                                                    c2317Wh2 = c2317Wh4;
                                                    f5 = log10;
                                                    f6 = log;
                                                    fArr4 = fArr8;
                                                    j4 = j7;
                                                }
                                                float[] fArr10 = new float[i17];
                                                fArr10[i16] = 1.0f;
                                                if (i16 <= e2) {
                                                    int i21 = i16;
                                                    double d6 = 0.0d;
                                                    while (true) {
                                                        d6 += fArr9[i21];
                                                        fArr10[i21] = d6 == 0.0d ? 1.0f : (float) ((r9 * ((i21 - i16) + 1)) / d6);
                                                        if (i21 == e2) {
                                                            break;
                                                        } else {
                                                            i21++;
                                                        }
                                                    }
                                                }
                                                int i22 = i16;
                                                while (true) {
                                                    if (i22 > e2) {
                                                        i22 = -1;
                                                        break;
                                                    } else if (fArr10[i22] < 0.15f) {
                                                        while (true) {
                                                            int i23 = i22 + 1;
                                                            if (i23 > e2 || fArr10[i23] >= fArr10[i22]) {
                                                                break;
                                                            } else {
                                                                i22 = i23;
                                                            }
                                                        }
                                                    } else {
                                                        i22++;
                                                    }
                                                }
                                                if (i22 >= 0) {
                                                    if (i22 > i16 && i22 < e2) {
                                                        float f25 = fArr10[i22 - 1];
                                                        float f26 = fArr10[i22];
                                                        float f27 = fArr10[i22 + 1];
                                                        float f28 = 2;
                                                        float f29 = (f25 + f27) - (f26 * f28);
                                                        if (f29 != 0.0f) {
                                                            f7 = ((f25 - f27) / (f28 * f29)) + i22;
                                                            if (f7 > 0.0f) {
                                                                f8 = f22 / f7;
                                                                if (60.0f <= f8 && f8 <= 400.0f) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                    f7 = i22;
                                                    if (f7 > 0.0f) {
                                                    }
                                                }
                                                f8 = 0.0f;
                                            }
                                            fArr7[i14] = f8;
                                            i14++;
                                            c2317Wh4 = c2317Wh2;
                                            i13 = i15;
                                            log10 = f5;
                                            log = f6;
                                            z8 = z9;
                                            f = f23;
                                            u725 = u722;
                                            j7 = j4;
                                            fArr8 = fArr4;
                                        }
                                        u72 = u725;
                                        z2 = z8;
                                        f2 = f;
                                        c2317Wh = c2317Wh4;
                                        f3 = log10;
                                        f4 = log;
                                        j3 = j7;
                                        d = 0.0d;
                                        fArr3 = fArr7;
                                    }
                                    ArrayList arrayList2 = new ArrayList();
                                    for (float f30 : fArr3) {
                                        if (f30 > 0.0f) {
                                            arrayList2.add(Float.valueOf(f30));
                                        }
                                    }
                                    if (arrayList2.isEmpty()) {
                                        f9 = 0.0f;
                                    } else {
                                        Iterator it3 = arrayList2.iterator();
                                        double d7 = d;
                                        int i24 = 0;
                                        while (it3.hasNext()) {
                                            d7 += ((Number) it3.next()).floatValue();
                                            i24++;
                                            if (i24 < 0) {
                                                TK.r();
                                                throw null;
                                            }
                                        }
                                        f9 = (float) (i24 == 0 ? Double.NaN : d7 / i24);
                                    }
                                    if (arrayList2.isEmpty()) {
                                        f10 = 0.0f;
                                    } else {
                                        Iterator it4 = arrayList2.iterator();
                                        if (!it4.hasNext()) {
                                            throw new NoSuchElementException();
                                        }
                                        float floatValue = ((Number) it4.next()).floatValue();
                                        while (it4.hasNext()) {
                                            floatValue = Math.max(floatValue, ((Number) it4.next()).floatValue());
                                        }
                                        Iterator it5 = arrayList2.iterator();
                                        if (!it5.hasNext()) {
                                            throw new NoSuchElementException();
                                        }
                                        float floatValue2 = ((Number) it5.next()).floatValue();
                                        while (it5.hasNext()) {
                                            floatValue2 = Math.min(floatValue2, ((Number) it5.next()).floatValue());
                                        }
                                        f10 = floatValue - floatValue2;
                                    }
                                    if (arrayList2.size() < 2) {
                                        sqrt = 0.0f;
                                    } else {
                                        Iterator it6 = arrayList2.iterator();
                                        double d8 = d;
                                        while (it6.hasNext()) {
                                            float floatValue3 = ((Number) it6.next()).floatValue() - f9;
                                            d8 += floatValue3 * floatValue3;
                                        }
                                        sqrt = (float) Math.sqrt(d8 / arrayList2.size());
                                    }
                                    if (fArr3.length == 0) {
                                        i = 16000;
                                        size = 0.0f;
                                    } else {
                                        size = arrayList2.size() / fArr3.length;
                                        i = 16000;
                                    }
                                    float f31 = i;
                                    float f32 = 512.0f / f31;
                                    if (fArr3.length < 6) {
                                        f11 = f9;
                                        f12 = f31;
                                    } else {
                                        int length3 = (fArr3.length * 2) / 3;
                                        int length4 = fArr3.length;
                                        f11 = f9;
                                        f12 = f31;
                                        int i25 = length3;
                                        double d9 = d;
                                        double d10 = d9;
                                        double d11 = d10;
                                        int i26 = 0;
                                        while (i25 < length4) {
                                            int i27 = length4;
                                            float f33 = fArr3[i25];
                                            if (f33 > 0.0f) {
                                                fArr5 = fArr3;
                                                i2 = i25;
                                                i3 = length3;
                                                double d12 = d;
                                                double d13 = (i25 - length3) * f32;
                                                i26++;
                                                d9 += d13;
                                                double d14 = f33;
                                                d10 += d14;
                                                d11 = (d14 * d13) + d11;
                                                d = (d13 * d13) + d12;
                                            } else {
                                                i2 = i25;
                                                i3 = length3;
                                                fArr5 = fArr3;
                                            }
                                            i25 = i2 + 1;
                                            length4 = i27;
                                            fArr3 = fArr5;
                                            length3 = i3;
                                        }
                                        double d15 = d;
                                        if (i26 >= 3) {
                                            double d16 = i26;
                                            double d17 = (d16 * d15) - (d9 * d9);
                                            if (Math.abs(d17) >= 1.0E-9d) {
                                                f13 = (float) (((d16 * d11) - (d9 * d10)) / d17);
                                                int i28 = (int) ((length * 1000) / 16000);
                                                if (length >= 800) {
                                                    int i29 = length / 160;
                                                    float[] fArr11 = new float[i29];
                                                    for (int i30 = 0; i30 < i29; i30++) {
                                                        fArr11[i30] = C2317Wh.a(i30 * 160, 160, fArr6);
                                                    }
                                                    float f34 = fArr11[0];
                                                    for (int i31 = 0; i31 < i29; i31++) {
                                                        f34 = (f34 * 0.7f) + (fArr11[i31] * 0.3f);
                                                        fArr11[i31] = f34;
                                                    }
                                                    if (i29 == 0) {
                                                        throw new NoSuchElementException();
                                                    }
                                                    float f35 = fArr11[0];
                                                    int i32 = i29 - 1;
                                                    C8954yy0 it7 = new C8704xy0(1, i32, 1).iterator();
                                                    while (it7.P) {
                                                        f35 = Math.max(f35, fArr11[it7.a()]);
                                                    }
                                                    if (f35 > 0.0f) {
                                                        float f36 = f35 * 0.25f;
                                                        int i33 = 0;
                                                        int i34 = 1;
                                                        while (i34 < i32) {
                                                            float f37 = fArr11[i34];
                                                            if (f37 > f36) {
                                                                i4 = 1;
                                                                if (f37 >= fArr11[i34 - 1] && f37 > fArr11[i34 + 1]) {
                                                                    i33++;
                                                                }
                                                            } else {
                                                                i4 = 1;
                                                            }
                                                            i34 += i4;
                                                        }
                                                        float f38 = length / f12;
                                                        f14 = f38 <= 0.0f ? 0.0f : i33 / f38;
                                                        c2317Wh3 = c2317Wh;
                                                        f15 = c2317Wh3.O;
                                                        if (a < 2.0f * f15) {
                                                            c2317Wh3.O = (a * 0.1f) + (f15 * 0.9f);
                                                        }
                                                        kd1 = new KD1(f4, log2, f3, f11, f10, sqrt, f13, f14, i28, size);
                                                        c1363Nc12 = c1363Nc1;
                                                    }
                                                }
                                                c2317Wh3 = c2317Wh;
                                                f14 = 0.0f;
                                                f15 = c2317Wh3.O;
                                                if (a < 2.0f * f15) {
                                                }
                                                kd1 = new KD1(f4, log2, f3, f11, f10, sqrt, f13, f14, i28, size);
                                                c1363Nc12 = c1363Nc1;
                                            }
                                        }
                                    }
                                    f13 = 0.0f;
                                    int i282 = (int) ((length * 1000) / 16000);
                                    if (length >= 800) {
                                    }
                                    c2317Wh3 = c2317Wh;
                                    f14 = 0.0f;
                                    f15 = c2317Wh3.O;
                                    if (a < 2.0f * f15) {
                                    }
                                    kd1 = new KD1(f4, log2, f3, f11, f10, sqrt, f13, f14, i282, size);
                                    c1363Nc12 = c1363Nc1;
                                }
                                c8155vm = c1363Nc12.m;
                                if (c8155vm.a < 8) {
                                    ld1 = LD1.g;
                                } else {
                                    float[] fArr12 = {kd1.a, kd1.b, kd1.c, kd1.d, kd1.e, kd1.h};
                                    C9163zo[] c9163zoArr = (C9163zo[]) c8155vm.b;
                                    ld1 = new LD1(c9163zoArr[0].a(fArr12[0]), c9163zoArr[1].a(fArr12[1]), c9163zoArr[2].a(fArr12[2]), c9163zoArr[3].a(fArr12[3]), c9163zoArr[4].a(fArr12[4]), c9163zoArr[5].a(fArr12[5]));
                                }
                                C3160bo0 c3160bo0 = c1363Nc12.p;
                                long j9 = j3;
                                gy = new GY(new C0893Io2(XT1.f(new C6390oi(c1363Nc12.o.a, 1), new C0938Ja(18, j9)), C5917mo2.R).iterator());
                                i5 = 0;
                                while (gy.hasNext()) {
                                    gy.next();
                                    i5++;
                                    if (i5 < 0) {
                                        TK.r();
                                        throw null;
                                    }
                                }
                                u723 = u72;
                                i6 = u723.a == 0 ? 1 : 0;
                                if (i5 < i6) {
                                    i5 = i6;
                                }
                                boolean z10 = !c1363Nc12.b.d && ((Boolean) c1363Nc12.e.a()).booleanValue();
                                boolean booleanValue = ((Boolean) c1363Nc12.d.a()).booleanValue();
                                c3160bo0.getClass();
                                EnumC7033rH1 enumC7033rH12 = !booleanValue ? EnumC7033rH1.MAYA_SPEAKING : z10 ? EnumC7033rH1.MEDIA : i5 >= 2 ? EnumC7033rH1.CONVERSATION : EnumC7033rH1.SOLO;
                                c0065Ap2 = (C0065Ap2) c1363Nc12.o.a.m();
                                if (c0065Ap2 != null) {
                                    long j10 = c0065Ap2.d;
                                    if (j10 != 0) {
                                        i7 = length;
                                        long j11 = u723.a;
                                        if (j11 != 0 && j10 != j11) {
                                            c1363Nc12.u.b = 0.0f;
                                        }
                                        if (c1363Nc12.b.c && u723.c && !u723.b) {
                                            C2172Uw2 c2172Uw23 = C2172Uw2.a;
                                            if (C2172Uw2.t()) {
                                                String str5 = u723.d;
                                                if (AbstractC2396Xa2.p(str5)) {
                                                    str5 = "unrecognised voice";
                                                }
                                                str = "owner-only: " + ((Object) str5);
                                                C4804iM1 c4804iM1 = c1363Nc12.s;
                                                boolean z11 = u723.b;
                                                z3 = u723.c;
                                                z4 = c1363Nc12.m.a < 8;
                                                C5911mn0 c5911mn0 = (C5911mn0) c4804iM1.O;
                                                float f39 = c5911mn0.a;
                                                if (z4) {
                                                    f39 = (c5911mn0.e * ld1.c) + (c5911mn0.d * ld1.e) + (c5911mn0.c * (-ld1.f)) + (c5911mn0.b * ld1.a) + f39;
                                                }
                                                float k = (BU2.k(kd1.g / 120.0f, -1.0f, 1.0f) * c5911mn0.g) + (BU2.k((f2 - 0.18f) / 0.32f, 0.0f, 1.0f) * c5911mn0.f) + f39;
                                                if (z3) {
                                                    k += z11 ? c5911mn0.h : -c5911mn0.h;
                                                }
                                                float exp2 = 1.0f / (((float) Math.exp(-(k - (BU2.k(kd1.i / 8000.0f, 0.0f, 1.0f) * c5911mn0.i)))) + 1.0f);
                                                c5640li = c1363Nc12.t;
                                                if (!z2) {
                                                    exp2 = 1.0f;
                                                } else if (c5640li != null) {
                                                    float[][] fArr13 = (float[][]) c5640li.d;
                                                    float[][] fArr14 = (float[][]) c5640li.c;
                                                    Arrays.fill(fArr14[0], 0.0f);
                                                    int i35 = c5640li.a;
                                                    int min = Math.min(i7, i35);
                                                    System.arraycopy(fArr6, i7 - min, fArr14[0], i35 - min, min);
                                                    try {
                                                        ((Interpreter) c5640li.b).run(fArr14, fArr13);
                                                        f16 = 1.0f;
                                                    } catch (Throwable unused3) {
                                                        f16 = 1.0f;
                                                    }
                                                    try {
                                                        exp2 = BU2.k(fArr13[0][0], 0.0f, 1.0f);
                                                    } catch (Throwable unused4) {
                                                        exp2 = 0.0f;
                                                        if (c5640li == null) {
                                                        }
                                                        C0123Be0 c0123Be0 = c1363Nc12.q;
                                                        float f40 = c1363Nc12.u.b;
                                                        float f41 = (0.25f * f40) + 0.75f;
                                                        if (f40 <= 0.7f) {
                                                        }
                                                        ST1 st1 = (ST1) c0123Be0.O;
                                                        i8 = AbstractC0985Jl2.a[enumC7033rH12.ordinal()];
                                                        if (i8 == 1) {
                                                        }
                                                        float k2 = BU2.k(st1.getOffset() + f17, 0.3f, 0.98f);
                                                        float e3 = BU2.e(k2 - 0.15f, 0.0f);
                                                        if (str == null) {
                                                        }
                                                        i9 = AbstractC1156Lc1.a[c7053rM1.a.ordinal()];
                                                        if (i9 == 1) {
                                                        }
                                                        if (u723.b) {
                                                        }
                                                        j6 = j5;
                                                        z6 = false;
                                                        C3222c30 c3222c30 = c1363Nc12.o;
                                                        long j12 = j6;
                                                        C0065Ap2 c0065Ap22 = new C0065Ap2(j12, exp2, c7053rM1.a, u723.a, u723.b, BU2.f(c5687lt22.a - c1363Nc12.F, 0L), c7053rM1.a == EnumC6804qM1.FORWARD ? true : z6);
                                                        c3886ei = c3222c30.a;
                                                        c3886ei.h(c0065Ap22);
                                                        while (!c3886ei.isEmpty()) {
                                                        }
                                                        c1363Nc12.F = c5687lt22.b;
                                                        c1363Nc12.g.l(c1363Nc12.i ? C4526hF2.L(c1363Nc12.k, c7053rM1, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), z5, str2) : new C7337sV(j12, j12, c7053rM1.g.name(), c7053rM1.a, c7053rM1.b, c7053rM1.c, c7053rM1.d, c7053rM1.e, c7053rM1.h, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), c7053rM1.i, z5, str2, c7053rM1.j, (String) null, 196608));
                                                        EnumC6804qM1 enumC6804qM1 = c7053rM1.a;
                                                        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(exp2)}, 1));
                                                        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.c)}, 1));
                                                        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.d)}, 1));
                                                        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.e)}, 1));
                                                        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c1363Nc12.u.b)}, 1));
                                                        Objects.toString(enumC6804qM1);
                                                        enumC7033rH1.toString();
                                                        if (c7053rM1.a != EnumC6804qM1.FORWARD) {
                                                        }
                                                        if (c1363Nc12.G != EnumC1467Oc1.Q) {
                                                        }
                                                    }
                                                    if (c5640li == null) {
                                                        str2 = "tflite-addressee";
                                                    } else {
                                                        c1363Nc12.s.getClass();
                                                        str2 = "heuristic-v1";
                                                    }
                                                    C0123Be0 c0123Be02 = c1363Nc12.q;
                                                    float f402 = c1363Nc12.u.b;
                                                    float f412 = (0.25f * f402) + 0.75f;
                                                    boolean z12 = f402 <= 0.7f;
                                                    ST1 st12 = (ST1) c0123Be02.O;
                                                    i8 = AbstractC0985Jl2.a[enumC7033rH12.ordinal()];
                                                    if (i8 == 1) {
                                                        if (i8 == 2) {
                                                            f17 = z12 ? 0.67f : 0.82f;
                                                        } else if (i8 == 3) {
                                                            f17 = 0.88f;
                                                        } else {
                                                            if (i8 != 4) {
                                                                throw new RuntimeException();
                                                            }
                                                            f17 = 0.9f;
                                                        }
                                                    } else if (!z12) {
                                                        f17 = 0.7f;
                                                    }
                                                    float k22 = BU2.k(st12.getOffset() + f17, 0.3f, 0.98f);
                                                    float e32 = BU2.e(k22 - 0.15f, 0.0f);
                                                    if (str == null) {
                                                        c7053rM1 = new C7053rM1(EnumC6804qM1.SUPPRESS, exp2, f412, 0.0f, k22, e32, enumC7033rH12, f402, false, str);
                                                    } else if (z2) {
                                                        c7053rM1 = new C7053rM1(EnumC6804qM1.FORWARD, 1.0f, f412, 1.0f, k22, e32, enumC7033rH12, f402, true, "wake word / name");
                                                    } else {
                                                        float f42 = exp2 * f412;
                                                        EnumC6804qM1 enumC6804qM12 = f42 >= k22 ? EnumC6804qM1.FORWARD : (f42 >= e32 || exp2 >= k22) ? EnumC6804qM1.ABSTAIN : EnumC6804qM1.SUPPRESS;
                                                        int i36 = AbstractC7553tM1.a[enumC6804qM12.ordinal()];
                                                        if (i36 == 1) {
                                                            format = String.format("p=%.2f ≥ τ %.2f (%s)", Arrays.copyOf(new Object[]{Float.valueOf(f42), Float.valueOf(k22), enumC7033rH12.name()}, 3));
                                                        } else if (i36 == 2) {
                                                            format = exp2 >= k22 ? String.format("confident (%.2f) but not engaged (E=%.2f)", Arrays.copyOf(new Object[]{Float.valueOf(exp2), Float.valueOf(f402)}, 2)) : String.format("near miss %.2f vs τ %.2f", Arrays.copyOf(new Object[]{Float.valueOf(f42), Float.valueOf(k22)}, 2));
                                                        } else {
                                                            if (i36 != 3) {
                                                                throw new RuntimeException();
                                                            }
                                                            format = String.format("p=%.2f < τlow %.2f (%s)", Arrays.copyOf(new Object[]{Float.valueOf(f42), Float.valueOf(e32), enumC7033rH12.name()}, 3));
                                                        }
                                                        c7053rM1 = new C7053rM1(enumC6804qM12, exp2, f412, f42, k22, e32, enumC7033rH12, f402, false, format);
                                                    }
                                                    i9 = AbstractC1156Lc1.a[c7053rM1.a.ordinal()];
                                                    if (i9 == 1) {
                                                        if (i9 == 2 || i9 == 3) {
                                                            c1363Nc12.d(EnumC1467Oc1.R);
                                                            if (enumC7033rH12 != EnumC7033rH1.SOLO || !u723.b) {
                                                                C1242Ly0 c1242Ly02 = c1363Nc12.u;
                                                                c1242Ly02.b = Math.max(0.0f, c1242Ly02.b - 0.3f);
                                                            }
                                                            if (c1363Nc12.b.e) {
                                                                X8 x8 = c1363Nc12.r;
                                                                long j13 = u723.a;
                                                                c5687lt22 = c5687lt2;
                                                                int i37 = (int) (c5687lt22.b - c5687lt22.a);
                                                                boolean z13 = u723.b;
                                                                short[] sArr2 = x8.a.w() ? sArr : null;
                                                                String r = (!x8.a.w() || sArr2 == null) ? null : x8.a.r(sArr2);
                                                                synchronized (x8.d) {
                                                                    enumC7033rH1 = enumC7033rH12;
                                                                    x8.c.h(new W8(i37, j9, j13, r, z13));
                                                                    j5 = j9;
                                                                    x8.a(j5);
                                                                }
                                                                z5 = false;
                                                            }
                                                        }
                                                        c5687lt22 = c5687lt2;
                                                        enumC7033rH1 = enumC7033rH12;
                                                        j5 = j9;
                                                        z5 = false;
                                                    } else {
                                                        c5687lt22 = c5687lt2;
                                                        enumC7033rH1 = enumC7033rH12;
                                                        float f43 = f16;
                                                        j5 = j9;
                                                        c1363Nc12.d(EnumC1467Oc1.Q);
                                                        String b = c1363Nc12.b.e ? c1363Nc12.r.b(j5) : null;
                                                        boolean z14 = b != null;
                                                        try {
                                                            c1363Nc12.c.j(c5687lt22, b);
                                                        } catch (Throwable unused5) {
                                                        }
                                                        X8 x82 = c1363Nc12.r;
                                                        synchronized (x82.d) {
                                                            x82.c.clear();
                                                        }
                                                        C1242Ly0 c1242Ly03 = c1363Nc12.u;
                                                        c1242Ly03.b = Math.min(f43, c1242Ly03.b + 0.6f);
                                                        z5 = z14;
                                                    }
                                                    if (u723.b) {
                                                        C8155vm c8155vm2 = c1363Nc12.m;
                                                        c8155vm2.getClass();
                                                        if (kd1.i > 0) {
                                                            j6 = j5;
                                                            z6 = false;
                                                            float[] fArr15 = {kd1.a, kd1.b, kd1.c, kd1.d, kd1.e, kd1.h};
                                                            int i38 = 0;
                                                            while (i38 < 6) {
                                                                C9163zo c9163zo = ((C9163zo[]) c8155vm2.b)[i38];
                                                                float f44 = fArr15[i38];
                                                                if (c9163zo.c) {
                                                                    float f45 = c9163zo.a;
                                                                    float f46 = f44 - f45;
                                                                    float f47 = 0.0952381f * f46;
                                                                    c9163zo.a = f45 + f47;
                                                                    c9163zo.b = AbstractC4244g8.q(f47, f46, c9163zo.b, 0.9047619f);
                                                                    i10 = 1;
                                                                } else {
                                                                    c9163zo.a = f44;
                                                                    c9163zo.b = 1.0f;
                                                                    c9163zo.c = true;
                                                                    i10 = 1;
                                                                }
                                                                i38 += i10;
                                                            }
                                                            c8155vm2.a++;
                                                            C3222c30 c3222c302 = c1363Nc12.o;
                                                            long j122 = j6;
                                                            C0065Ap2 c0065Ap222 = new C0065Ap2(j122, exp2, c7053rM1.a, u723.a, u723.b, BU2.f(c5687lt22.a - c1363Nc12.F, 0L), c7053rM1.a == EnumC6804qM1.FORWARD ? true : z6);
                                                            c3886ei = c3222c302.a;
                                                            c3886ei.h(c0065Ap222);
                                                            while ((!c3886ei.isEmpty()) && c0065Ap222.a - ((C0065Ap2) c3886ei.first()).a > 30000) {
                                                                c3886ei.o();
                                                            }
                                                            c1363Nc12.F = c5687lt22.b;
                                                            c1363Nc12.g.l(c1363Nc12.i ? C4526hF2.L(c1363Nc12.k, c7053rM1, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), z5, str2) : new C7337sV(j122, j122, c7053rM1.g.name(), c7053rM1.a, c7053rM1.b, c7053rM1.c, c7053rM1.d, c7053rM1.e, c7053rM1.h, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), c7053rM1.i, z5, str2, c7053rM1.j, (String) null, 196608));
                                                            EnumC6804qM1 enumC6804qM13 = c7053rM1.a;
                                                            String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(exp2)}, 1));
                                                            String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.c)}, 1));
                                                            String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.d)}, 1));
                                                            String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.e)}, 1));
                                                            String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c1363Nc12.u.b)}, 1));
                                                            Objects.toString(enumC6804qM13);
                                                            enumC7033rH1.toString();
                                                            if (c7053rM1.a != EnumC6804qM1.FORWARD) {
                                                                c1363Nc12.c(j122, enumC7033rH1, f2 >= 0.18f ? true : z6);
                                                            }
                                                            if (c1363Nc12.G != EnumC1467Oc1.Q) {
                                                                c1363Nc12.d(EnumC1467Oc1.O);
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    }
                                                    j6 = j5;
                                                    z6 = false;
                                                    C3222c30 c3222c3022 = c1363Nc12.o;
                                                    long j1222 = j6;
                                                    C0065Ap2 c0065Ap2222 = new C0065Ap2(j1222, exp2, c7053rM1.a, u723.a, u723.b, BU2.f(c5687lt22.a - c1363Nc12.F, 0L), c7053rM1.a == EnumC6804qM1.FORWARD ? true : z6);
                                                    c3886ei = c3222c3022.a;
                                                    c3886ei.h(c0065Ap2222);
                                                    while (!c3886ei.isEmpty()) {
                                                        c3886ei.o();
                                                    }
                                                    c1363Nc12.F = c5687lt22.b;
                                                    c1363Nc12.g.l(c1363Nc12.i ? C4526hF2.L(c1363Nc12.k, c7053rM1, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), z5, str2) : new C7337sV(j1222, j1222, c7053rM1.g.name(), c7053rM1.a, c7053rM1.b, c7053rM1.c, c7053rM1.d, c7053rM1.e, c7053rM1.h, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), c7053rM1.i, z5, str2, c7053rM1.j, (String) null, 196608));
                                                    EnumC6804qM1 enumC6804qM132 = c7053rM1.a;
                                                    String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(exp2)}, 1));
                                                    String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.c)}, 1));
                                                    String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.d)}, 1));
                                                    String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.e)}, 1));
                                                    String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c1363Nc12.u.b)}, 1));
                                                    Objects.toString(enumC6804qM132);
                                                    enumC7033rH1.toString();
                                                    if (c7053rM1.a != EnumC6804qM1.FORWARD) {
                                                    }
                                                    if (c1363Nc12.G != EnumC1467Oc1.Q) {
                                                    }
                                                }
                                                f16 = 1.0f;
                                                if (c5640li == null) {
                                                }
                                                C0123Be0 c0123Be022 = c1363Nc12.q;
                                                float f4022 = c1363Nc12.u.b;
                                                float f4122 = (0.25f * f4022) + 0.75f;
                                                if (f4022 <= 0.7f) {
                                                }
                                                ST1 st122 = (ST1) c0123Be022.O;
                                                i8 = AbstractC0985Jl2.a[enumC7033rH12.ordinal()];
                                                if (i8 == 1) {
                                                }
                                                float k222 = BU2.k(st122.getOffset() + f17, 0.3f, 0.98f);
                                                float e322 = BU2.e(k222 - 0.15f, 0.0f);
                                                if (str == null) {
                                                }
                                                i9 = AbstractC1156Lc1.a[c7053rM1.a.ordinal()];
                                                if (i9 == 1) {
                                                }
                                                if (u723.b) {
                                                }
                                                j6 = j5;
                                                z6 = false;
                                                C3222c30 c3222c30222 = c1363Nc12.o;
                                                long j12222 = j6;
                                                C0065Ap2 c0065Ap22222 = new C0065Ap2(j12222, exp2, c7053rM1.a, u723.a, u723.b, BU2.f(c5687lt22.a - c1363Nc12.F, 0L), c7053rM1.a == EnumC6804qM1.FORWARD ? true : z6);
                                                c3886ei = c3222c30222.a;
                                                c3886ei.h(c0065Ap22222);
                                                while (!c3886ei.isEmpty()) {
                                                }
                                                c1363Nc12.F = c5687lt22.b;
                                                c1363Nc12.g.l(c1363Nc12.i ? C4526hF2.L(c1363Nc12.k, c7053rM1, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), z5, str2) : new C7337sV(j12222, j12222, c7053rM1.g.name(), c7053rM1.a, c7053rM1.b, c7053rM1.c, c7053rM1.d, c7053rM1.e, c7053rM1.h, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), c7053rM1.i, z5, str2, c7053rM1.j, (String) null, 196608));
                                                EnumC6804qM1 enumC6804qM1322 = c7053rM1.a;
                                                String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(exp2)}, 1));
                                                String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.c)}, 1));
                                                String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.d)}, 1));
                                                String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.e)}, 1));
                                                String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c1363Nc12.u.b)}, 1));
                                                Objects.toString(enumC6804qM1322);
                                                enumC7033rH1.toString();
                                                if (c7053rM1.a != EnumC6804qM1.FORWARD) {
                                                }
                                                if (c1363Nc12.G != EnumC1467Oc1.Q) {
                                                }
                                            }
                                        }
                                        str = null;
                                        C4804iM1 c4804iM12 = c1363Nc12.s;
                                        boolean z112 = u723.b;
                                        z3 = u723.c;
                                        if (c1363Nc12.m.a < 8) {
                                        }
                                        C5911mn0 c5911mn02 = (C5911mn0) c4804iM12.O;
                                        float f392 = c5911mn02.a;
                                        if (z4) {
                                        }
                                        float k3 = (BU2.k(kd1.g / 120.0f, -1.0f, 1.0f) * c5911mn02.g) + (BU2.k((f2 - 0.18f) / 0.32f, 0.0f, 1.0f) * c5911mn02.f) + f392;
                                        if (z3) {
                                        }
                                        float exp22 = 1.0f / (((float) Math.exp(-(k3 - (BU2.k(kd1.i / 8000.0f, 0.0f, 1.0f) * c5911mn02.i)))) + 1.0f);
                                        c5640li = c1363Nc12.t;
                                        if (!z2) {
                                        }
                                        f16 = 1.0f;
                                        if (c5640li == null) {
                                        }
                                        C0123Be0 c0123Be0222 = c1363Nc12.q;
                                        float f40222 = c1363Nc12.u.b;
                                        float f41222 = (0.25f * f40222) + 0.75f;
                                        if (f40222 <= 0.7f) {
                                        }
                                        ST1 st1222 = (ST1) c0123Be0222.O;
                                        i8 = AbstractC0985Jl2.a[enumC7033rH12.ordinal()];
                                        if (i8 == 1) {
                                        }
                                        float k2222 = BU2.k(st1222.getOffset() + f17, 0.3f, 0.98f);
                                        float e3222 = BU2.e(k2222 - 0.15f, 0.0f);
                                        if (str == null) {
                                        }
                                        i9 = AbstractC1156Lc1.a[c7053rM1.a.ordinal()];
                                        if (i9 == 1) {
                                        }
                                        if (u723.b) {
                                        }
                                        j6 = j5;
                                        z6 = false;
                                        C3222c30 c3222c302222 = c1363Nc12.o;
                                        long j122222 = j6;
                                        C0065Ap2 c0065Ap222222 = new C0065Ap2(j122222, exp22, c7053rM1.a, u723.a, u723.b, BU2.f(c5687lt22.a - c1363Nc12.F, 0L), c7053rM1.a == EnumC6804qM1.FORWARD ? true : z6);
                                        c3886ei = c3222c302222.a;
                                        c3886ei.h(c0065Ap222222);
                                        while (!c3886ei.isEmpty()) {
                                        }
                                        c1363Nc12.F = c5687lt22.b;
                                        c1363Nc12.g.l(c1363Nc12.i ? C4526hF2.L(c1363Nc12.k, c7053rM1, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), z5, str2) : new C7337sV(j122222, j122222, c7053rM1.g.name(), c7053rM1.a, c7053rM1.b, c7053rM1.c, c7053rM1.d, c7053rM1.e, c7053rM1.h, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), c7053rM1.i, z5, str2, c7053rM1.j, (String) null, 196608));
                                        EnumC6804qM1 enumC6804qM13222 = c7053rM1.a;
                                        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(exp22)}, 1));
                                        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.c)}, 1));
                                        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.d)}, 1));
                                        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.e)}, 1));
                                        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c1363Nc12.u.b)}, 1));
                                        Objects.toString(enumC6804qM13222);
                                        enumC7033rH1.toString();
                                        if (c7053rM1.a != EnumC6804qM1.FORWARD) {
                                        }
                                        if (c1363Nc12.G != EnumC1467Oc1.Q) {
                                        }
                                    }
                                }
                                i7 = length;
                                if (c1363Nc12.b.c) {
                                    C2172Uw2 c2172Uw232 = C2172Uw2.a;
                                    if (C2172Uw2.t()) {
                                    }
                                }
                                str = null;
                                C4804iM1 c4804iM122 = c1363Nc12.s;
                                boolean z1122 = u723.b;
                                z3 = u723.c;
                                if (c1363Nc12.m.a < 8) {
                                }
                                C5911mn0 c5911mn022 = (C5911mn0) c4804iM122.O;
                                float f3922 = c5911mn022.a;
                                if (z4) {
                                }
                                float k32 = (BU2.k(kd1.g / 120.0f, -1.0f, 1.0f) * c5911mn022.g) + (BU2.k((f2 - 0.18f) / 0.32f, 0.0f, 1.0f) * c5911mn022.f) + f3922;
                                if (z3) {
                                }
                                float exp222 = 1.0f / (((float) Math.exp(-(k32 - (BU2.k(kd1.i / 8000.0f, 0.0f, 1.0f) * c5911mn022.i)))) + 1.0f);
                                c5640li = c1363Nc12.t;
                                if (!z2) {
                                }
                                f16 = 1.0f;
                                if (c5640li == null) {
                                }
                                C0123Be0 c0123Be02222 = c1363Nc12.q;
                                float f402222 = c1363Nc12.u.b;
                                float f412222 = (0.25f * f402222) + 0.75f;
                                if (f402222 <= 0.7f) {
                                }
                                ST1 st12222 = (ST1) c0123Be02222.O;
                                i8 = AbstractC0985Jl2.a[enumC7033rH12.ordinal()];
                                if (i8 == 1) {
                                }
                                float k22222 = BU2.k(st12222.getOffset() + f17, 0.3f, 0.98f);
                                float e32222 = BU2.e(k22222 - 0.15f, 0.0f);
                                if (str == null) {
                                }
                                i9 = AbstractC1156Lc1.a[c7053rM1.a.ordinal()];
                                if (i9 == 1) {
                                }
                                if (u723.b) {
                                }
                                j6 = j5;
                                z6 = false;
                                C3222c30 c3222c3022222 = c1363Nc12.o;
                                long j1222222 = j6;
                                C0065Ap2 c0065Ap2222222 = new C0065Ap2(j1222222, exp222, c7053rM1.a, u723.a, u723.b, BU2.f(c5687lt22.a - c1363Nc12.F, 0L), c7053rM1.a == EnumC6804qM1.FORWARD ? true : z6);
                                c3886ei = c3222c3022222.a;
                                c3886ei.h(c0065Ap2222222);
                                while (!c3886ei.isEmpty()) {
                                }
                                c1363Nc12.F = c5687lt22.b;
                                c1363Nc12.g.l(c1363Nc12.i ? C4526hF2.L(c1363Nc12.k, c7053rM1, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), z5, str2) : new C7337sV(j1222222, j1222222, c7053rM1.g.name(), c7053rM1.a, c7053rM1.b, c7053rM1.c, c7053rM1.d, c7053rM1.e, c7053rM1.h, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), c7053rM1.i, z5, str2, c7053rM1.j, (String) null, 196608));
                                EnumC6804qM1 enumC6804qM132222 = c7053rM1.a;
                                String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(exp222)}, 1));
                                String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.c)}, 1));
                                String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.d)}, 1));
                                String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.e)}, 1));
                                String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c1363Nc12.u.b)}, 1));
                                Objects.toString(enumC6804qM132222);
                                enumC7033rH1.toString();
                                if (c7053rM1.a != EnumC6804qM1.FORWARD) {
                                }
                                if (c1363Nc12.G != EnumC1467Oc1.Q) {
                                }
                            }
                        }
                        z = false;
                        if (!z7) {
                        }
                        u724 = new U72(j, z, true, str3, v.c);
                        U72 u7252 = u724;
                        c1060Ke1 = c1363Nc12.z;
                        if (c1060Ke1 == null) {
                        }
                        if (f < 0.5f) {
                        }
                        C2317Wh c2317Wh42 = c1363Nc12.l;
                        c2317Wh42.getClass();
                        if (length >= 4000) {
                        }
                        c8155vm = c1363Nc12.m;
                        if (c8155vm.a < 8) {
                        }
                        C3160bo0 c3160bo02 = c1363Nc12.p;
                        long j92 = j3;
                        gy = new GY(new C0893Io2(XT1.f(new C6390oi(c1363Nc12.o.a, 1), new C0938Ja(18, j92)), C5917mo2.R).iterator());
                        i5 = 0;
                        while (gy.hasNext()) {
                        }
                        u723 = u72;
                        if (u723.a == 0) {
                        }
                        if (i5 < i6) {
                        }
                        if (c1363Nc12.b.d) {
                        }
                        boolean booleanValue2 = ((Boolean) c1363Nc12.d.a()).booleanValue();
                        c3160bo02.getClass();
                        if (!booleanValue2) {
                        }
                        c0065Ap2 = (C0065Ap2) c1363Nc12.o.a.m();
                        if (c0065Ap2 != null) {
                        }
                        i7 = length;
                        if (c1363Nc12.b.c) {
                        }
                        str = null;
                        C4804iM1 c4804iM1222 = c1363Nc12.s;
                        boolean z11222 = u723.b;
                        z3 = u723.c;
                        if (c1363Nc12.m.a < 8) {
                        }
                        C5911mn0 c5911mn0222 = (C5911mn0) c4804iM1222.O;
                        float f39222 = c5911mn0222.a;
                        if (z4) {
                        }
                        float k322 = (BU2.k(kd1.g / 120.0f, -1.0f, 1.0f) * c5911mn0222.g) + (BU2.k((f2 - 0.18f) / 0.32f, 0.0f, 1.0f) * c5911mn0222.f) + f39222;
                        if (z3) {
                        }
                        float exp2222 = 1.0f / (((float) Math.exp(-(k322 - (BU2.k(kd1.i / 8000.0f, 0.0f, 1.0f) * c5911mn0222.i)))) + 1.0f);
                        c5640li = c1363Nc12.t;
                        if (!z2) {
                        }
                        f16 = 1.0f;
                        if (c5640li == null) {
                        }
                        C0123Be0 c0123Be022222 = c1363Nc12.q;
                        float f4022222 = c1363Nc12.u.b;
                        float f4122222 = (0.25f * f4022222) + 0.75f;
                        if (f4022222 <= 0.7f) {
                        }
                        ST1 st122222 = (ST1) c0123Be022222.O;
                        i8 = AbstractC0985Jl2.a[enumC7033rH12.ordinal()];
                        if (i8 == 1) {
                        }
                        float k222222 = BU2.k(st122222.getOffset() + f17, 0.3f, 0.98f);
                        float e322222 = BU2.e(k222222 - 0.15f, 0.0f);
                        if (str == null) {
                        }
                        i9 = AbstractC1156Lc1.a[c7053rM1.a.ordinal()];
                        if (i9 == 1) {
                        }
                        if (u723.b) {
                        }
                        j6 = j5;
                        z6 = false;
                        C3222c30 c3222c30222222 = c1363Nc12.o;
                        long j12222222 = j6;
                        C0065Ap2 c0065Ap22222222 = new C0065Ap2(j12222222, exp2222, c7053rM1.a, u723.a, u723.b, BU2.f(c5687lt22.a - c1363Nc12.F, 0L), c7053rM1.a == EnumC6804qM1.FORWARD ? true : z6);
                        c3886ei = c3222c30222222.a;
                        c3886ei.h(c0065Ap22222222);
                        while (!c3886ei.isEmpty()) {
                        }
                        c1363Nc12.F = c5687lt22.b;
                        c1363Nc12.g.l(c1363Nc12.i ? C4526hF2.L(c1363Nc12.k, c7053rM1, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), z5, str2) : new C7337sV(j12222222, j12222222, c7053rM1.g.name(), c7053rM1.a, c7053rM1.b, c7053rM1.c, c7053rM1.d, c7053rM1.e, c7053rM1.h, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), c7053rM1.i, z5, str2, c7053rM1.j, (String) null, 196608));
                        EnumC6804qM1 enumC6804qM1322222 = c7053rM1.a;
                        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(exp2222)}, 1));
                        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.c)}, 1));
                        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.d)}, 1));
                        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.e)}, 1));
                        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c1363Nc12.u.b)}, 1));
                        Objects.toString(enumC6804qM1322222);
                        enumC7033rH1.toString();
                        if (c7053rM1.a != EnumC6804qM1.FORWARD) {
                        }
                        if (c1363Nc12.G != EnumC1467Oc1.Q) {
                        }
                    } else {
                        float[] fArr16 = s72.b;
                        int length5 = fArr16.length;
                        for (int i39 = 0; i39 < length5; i39++) {
                            fArr16[i39] = (fArr2[i39] * 0.25f) + (fArr16[i39] * 0.75f);
                        }
                        s72.c++;
                        j2 = s72.a;
                    }
                } else {
                    j2 = -(str4.toLowerCase(Locale.ROOT).hashCode() & 16777215);
                }
                j = j2;
                sArr = e;
                if (z7) {
                }
                z = false;
                if (!z7) {
                }
                u724 = new U72(j, z, true, str3, v.c);
                U72 u72522 = u724;
                c1060Ke1 = c1363Nc12.z;
                if (c1060Ke1 == null) {
                }
                if (f < 0.5f) {
                }
                C2317Wh c2317Wh422 = c1363Nc12.l;
                c2317Wh422.getClass();
                if (length >= 4000) {
                }
                c8155vm = c1363Nc12.m;
                if (c8155vm.a < 8) {
                }
                C3160bo0 c3160bo022 = c1363Nc12.p;
                long j922 = j3;
                gy = new GY(new C0893Io2(XT1.f(new C6390oi(c1363Nc12.o.a, 1), new C0938Ja(18, j922)), C5917mo2.R).iterator());
                i5 = 0;
                while (gy.hasNext()) {
                }
                u723 = u72;
                if (u723.a == 0) {
                }
                if (i5 < i6) {
                }
                if (c1363Nc12.b.d) {
                }
                boolean booleanValue22 = ((Boolean) c1363Nc12.d.a()).booleanValue();
                c3160bo022.getClass();
                if (!booleanValue22) {
                }
                c0065Ap2 = (C0065Ap2) c1363Nc12.o.a.m();
                if (c0065Ap2 != null) {
                }
                i7 = length;
                if (c1363Nc12.b.c) {
                }
                str = null;
                C4804iM1 c4804iM12222 = c1363Nc12.s;
                boolean z112222 = u723.b;
                z3 = u723.c;
                if (c1363Nc12.m.a < 8) {
                }
                C5911mn0 c5911mn02222 = (C5911mn0) c4804iM12222.O;
                float f392222 = c5911mn02222.a;
                if (z4) {
                }
                float k3222 = (BU2.k(kd1.g / 120.0f, -1.0f, 1.0f) * c5911mn02222.g) + (BU2.k((f2 - 0.18f) / 0.32f, 0.0f, 1.0f) * c5911mn02222.f) + f392222;
                if (z3) {
                }
                float exp22222 = 1.0f / (((float) Math.exp(-(k3222 - (BU2.k(kd1.i / 8000.0f, 0.0f, 1.0f) * c5911mn02222.i)))) + 1.0f);
                c5640li = c1363Nc12.t;
                if (!z2) {
                }
                f16 = 1.0f;
                if (c5640li == null) {
                }
                C0123Be0 c0123Be0222222 = c1363Nc12.q;
                float f40222222 = c1363Nc12.u.b;
                float f41222222 = (0.25f * f40222222) + 0.75f;
                if (f40222222 <= 0.7f) {
                }
                ST1 st1222222 = (ST1) c0123Be0222222.O;
                i8 = AbstractC0985Jl2.a[enumC7033rH12.ordinal()];
                if (i8 == 1) {
                }
                float k2222222 = BU2.k(st1222222.getOffset() + f17, 0.3f, 0.98f);
                float e3222222 = BU2.e(k2222222 - 0.15f, 0.0f);
                if (str == null) {
                }
                i9 = AbstractC1156Lc1.a[c7053rM1.a.ordinal()];
                if (i9 == 1) {
                }
                if (u723.b) {
                }
                j6 = j5;
                z6 = false;
                C3222c30 c3222c302222222 = c1363Nc12.o;
                long j122222222 = j6;
                C0065Ap2 c0065Ap222222222 = new C0065Ap2(j122222222, exp22222, c7053rM1.a, u723.a, u723.b, BU2.f(c5687lt22.a - c1363Nc12.F, 0L), c7053rM1.a == EnumC6804qM1.FORWARD ? true : z6);
                c3886ei = c3222c302222222.a;
                c3886ei.h(c0065Ap222222222);
                while (!c3886ei.isEmpty()) {
                }
                c1363Nc12.F = c5687lt22.b;
                c1363Nc12.g.l(c1363Nc12.i ? C4526hF2.L(c1363Nc12.k, c7053rM1, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), z5, str2) : new C7337sV(j122222222, j122222222, c7053rM1.g.name(), c7053rM1.a, c7053rM1.b, c7053rM1.c, c7053rM1.d, c7053rM1.e, c7053rM1.h, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), c7053rM1.i, z5, str2, c7053rM1.j, (String) null, 196608));
                EnumC6804qM1 enumC6804qM13222222 = c7053rM1.a;
                String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(exp22222)}, 1));
                String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.c)}, 1));
                String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.d)}, 1));
                String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.e)}, 1));
                String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c1363Nc12.u.b)}, 1));
                Objects.toString(enumC6804qM13222222);
                enumC7033rH1.toString();
                if (c7053rM1.a != EnumC6804qM1.FORWARD) {
                }
                if (c1363Nc12.G != EnumC1467Oc1.Q) {
                }
            }
        }
        sArr = e;
        U72 u725222 = u724;
        c1060Ke1 = c1363Nc12.z;
        if (c1060Ke1 == null) {
        }
        if (f < 0.5f) {
        }
        C2317Wh c2317Wh4222 = c1363Nc12.l;
        c2317Wh4222.getClass();
        if (length >= 4000) {
        }
        c8155vm = c1363Nc12.m;
        if (c8155vm.a < 8) {
        }
        C3160bo0 c3160bo0222 = c1363Nc12.p;
        long j9222 = j3;
        gy = new GY(new C0893Io2(XT1.f(new C6390oi(c1363Nc12.o.a, 1), new C0938Ja(18, j9222)), C5917mo2.R).iterator());
        i5 = 0;
        while (gy.hasNext()) {
        }
        u723 = u72;
        if (u723.a == 0) {
        }
        if (i5 < i6) {
        }
        if (c1363Nc12.b.d) {
        }
        boolean booleanValue222 = ((Boolean) c1363Nc12.d.a()).booleanValue();
        c3160bo0222.getClass();
        if (!booleanValue222) {
        }
        c0065Ap2 = (C0065Ap2) c1363Nc12.o.a.m();
        if (c0065Ap2 != null) {
        }
        i7 = length;
        if (c1363Nc12.b.c) {
        }
        str = null;
        C4804iM1 c4804iM122222 = c1363Nc12.s;
        boolean z1122222 = u723.b;
        z3 = u723.c;
        if (c1363Nc12.m.a < 8) {
        }
        C5911mn0 c5911mn022222 = (C5911mn0) c4804iM122222.O;
        float f3922222 = c5911mn022222.a;
        if (z4) {
        }
        float k32222 = (BU2.k(kd1.g / 120.0f, -1.0f, 1.0f) * c5911mn022222.g) + (BU2.k((f2 - 0.18f) / 0.32f, 0.0f, 1.0f) * c5911mn022222.f) + f3922222;
        if (z3) {
        }
        float exp222222 = 1.0f / (((float) Math.exp(-(k32222 - (BU2.k(kd1.i / 8000.0f, 0.0f, 1.0f) * c5911mn022222.i)))) + 1.0f);
        c5640li = c1363Nc12.t;
        if (!z2) {
        }
        f16 = 1.0f;
        if (c5640li == null) {
        }
        C0123Be0 c0123Be02222222 = c1363Nc12.q;
        float f402222222 = c1363Nc12.u.b;
        float f412222222 = (0.25f * f402222222) + 0.75f;
        if (f402222222 <= 0.7f) {
        }
        ST1 st12222222 = (ST1) c0123Be02222222.O;
        i8 = AbstractC0985Jl2.a[enumC7033rH12.ordinal()];
        if (i8 == 1) {
        }
        float k22222222 = BU2.k(st12222222.getOffset() + f17, 0.3f, 0.98f);
        float e32222222 = BU2.e(k22222222 - 0.15f, 0.0f);
        if (str == null) {
        }
        i9 = AbstractC1156Lc1.a[c7053rM1.a.ordinal()];
        if (i9 == 1) {
        }
        if (u723.b) {
        }
        j6 = j5;
        z6 = false;
        C3222c30 c3222c3022222222 = c1363Nc12.o;
        long j1222222222 = j6;
        C0065Ap2 c0065Ap2222222222 = new C0065Ap2(j1222222222, exp222222, c7053rM1.a, u723.a, u723.b, BU2.f(c5687lt22.a - c1363Nc12.F, 0L), c7053rM1.a == EnumC6804qM1.FORWARD ? true : z6);
        c3886ei = c3222c3022222222.a;
        c3886ei.h(c0065Ap2222222222);
        while (!c3886ei.isEmpty()) {
        }
        c1363Nc12.F = c5687lt22.b;
        c1363Nc12.g.l(c1363Nc12.i ? C4526hF2.L(c1363Nc12.k, c7053rM1, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), z5, str2) : new C7337sV(j1222222222, j1222222222, c7053rM1.g.name(), c7053rM1.a, c7053rM1.b, c7053rM1.c, c7053rM1.d, c7053rM1.e, c7053rM1.h, u723.b, f2, (int) (c5687lt22.b - c5687lt22.a), c7053rM1.i, z5, str2, c7053rM1.j, (String) null, 196608));
        EnumC6804qM1 enumC6804qM132222222 = c7053rM1.a;
        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(exp222222)}, 1));
        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.c)}, 1));
        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.d)}, 1));
        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c7053rM1.e)}, 1));
        String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(c1363Nc12.u.b)}, 1));
        Objects.toString(enumC6804qM132222222);
        enumC7033rH1.toString();
        if (c7053rM1.a != EnumC6804qM1.FORWARD) {
        }
        if (c1363Nc12.G != EnumC1467Oc1.Q) {
        }
    }

    public final void b(C0948Jc1 c0948Jc1) {
        boolean z;
        this.b = c0948Jc1;
        this.q.O = c0948Jc1.a;
        this.u.a = BU2.e(BU2.e(c0948Jc1.b * 0.6f, 1.0f), 1.0f);
        this.r.a = c0948Jc1.f ? new C7700tx0(4) : C3841eW2.e0;
        if (!c0948Jc1.e) {
            X8 x8 = this.r;
            synchronized (x8.d) {
                x8.c.clear();
            }
        }
        C1658Py0 c1658Py0 = this.v;
        if (c0948Jc1.g && this.r.a.w()) {
            this.v.getClass();
            z = true;
        } else {
            z = false;
        }
        c1658Py0.a = z;
        this.w = this.v.a ? new WW(10) : null;
    }

    public final void c(long j, final EnumC7033rH1 enumC7033rH1, final boolean z) {
        final WW ww;
        if (this.v.a && (ww = this.w) != null && j - this.x >= 30000 && this.y.compareAndSet(false, true)) {
            this.x = j;
            final String b = this.r.b(j);
            if (b == null || AbstractC2396Xa2.p(b)) {
                this.y.set(false);
            } else {
                final long f = BU2.f(O91.a.c() - this.F, 0L);
                new Thread(new Runnable() { // from class: Kc1
                    @Override // java.lang.Runnable
                    public final void run() {
                        WW ww2 = WW.this;
                        String str = b;
                        C1363Nc1 c1363Nc1 = this;
                        EnumC7033rH1 enumC7033rH12 = enumC7033rH1;
                        long j2 = f;
                        boolean z2 = z;
                        try {
                            C1554Oy0 w = ww2.w(str, c1363Nc1.b.h);
                            if (w != null) {
                                c1363Nc1.v.a(w, System.currentTimeMillis(), enumC7033rH12, j2, z2);
                            }
                        } catch (Throwable unused) {
                        }
                        c1363Nc1.y.set(false);
                    }
                }, "maya-msa-interject").start();
            }
        }
    }

    public final void d(EnumC1467Oc1 enumC1467Oc1) {
        if (this.G == enumC1467Oc1) {
            return;
        }
        this.G = enumC1467Oc1;
        try {
            this.f.l(enumC1467Oc1);
        } catch (Throwable unused) {
        }
    }

    public final void e() {
        AtomicBoolean atomicBoolean = this.C;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
        Context context = this.a;
        this.z = new C1060Ke1(context);
        C1460Oa2 c1460Oa2 = new C1460Oa2(context, C7002r92.R, new U9(1, this, C1363Nc1.class, "onSegment", "onSegment(Lcom/getmaya/android/msa/vad/VadSegment;)V", 0, 10));
        c1460Oa2.f = 0L;
        c1460Oa2.g = 0 / 1000;
        c1460Oa2.e = 0;
        c1460Oa2.h = false;
        c1460Oa2.j = 0;
        c1460Oa2.k = 0;
        c1460Oa2.l = 0;
        this.A = c1460Oa2;
        d(EnumC1467Oc1.O);
    }

    public final void f() {
        if (this.C.getAndSet(false)) {
            C1219Ls1 c1219Ls1 = O91.a;
            O91.b(this.E);
            this.E = null;
            this.B.clear();
            Thread thread = this.D;
            if (thread != null) {
                thread.interrupt();
            }
            this.D = null;
            C1460Oa2 c1460Oa2 = this.A;
            if (c1460Oa2 != null) {
                c1460Oa2.h = false;
                c1460Oa2.j = 0;
                c1460Oa2.k = 0;
                c1460Oa2.l = 0;
            }
            this.A = null;
            C1060Ke1 c1060Ke1 = this.z;
            if (c1060Ke1 != null) {
                C1017Jt2 c1017Jt2 = c1060Ke1.a;
                if (c1017Jt2 != null) {
                    c1017Jt2.O = 0;
                    Arrays.fill((float[]) c1017Jt2.T, 0.0f);
                    ((C3886ei) c1017Jt2.Q).clear();
                    ((C3222c30) c1017Jt2.R).a.clear();
                }
                c1060Ke1.c = 0;
                c1060Ke1.d = 0.0f;
            }
            this.z = null;
            C1242Ly0 c1242Ly0 = this.u;
            c1242Ly0.b = 0.0f;
            c1242Ly0.c = 0L;
            c1242Ly0.d = false;
            this.o.a.clear();
            this.p.getClass();
            EnumC7033rH1 enumC7033rH1 = EnumC7033rH1.SOLO;
            T72 t72 = this.n;
            ((ArrayList) t72.O).clear();
            t72.N = 1L;
            X8 x8 = this.r;
            synchronized (x8.d) {
                x8.c.clear();
            }
            C1219Ls1 c1219Ls12 = this.h;
            synchronized (c1219Ls12.N) {
                Arrays.fill((short[]) c1219Ls12.R, (short) 0);
                c1219Ls12.P = c1219Ls12.O;
            }
            d(EnumC1467Oc1.N);
        }
    }
}
