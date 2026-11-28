package defpackage;

import android.media.AudioRecord;
import android.os.SystemClock;
import android.view.Surface;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import org.tensorflow.lite.Interpreter;

/* renamed from: bm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC3154bm2 implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;
    public final /* synthetic */ Object P;

    public /* synthetic */ RunnableC3154bm2(int i, Object obj, Object obj2) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0427 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x040c  */
    /* JADX WARN: Type inference failed for: r1v25, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        C2480Xv2 c2480Xv2;
        Object rk1;
        int i2;
        int i3;
        AudioRecord audioRecord;
        float f;
        int i4;
        int i5;
        int i6;
        A82 a82;
        long nanoTime;
        int i7;
        boolean z;
        float o;
        boolean z2;
        int i8;
        ?? r1;
        float f2;
        float f3;
        int i9;
        int i10 = 1280;
        int i11 = 0;
        switch (this.N) {
            case 0:
                ((C4275gF2) ((C1527Or1) this.O).c).p((C92) this.P, 3);
                return;
            case 1:
                C7940uu2 c7940uu2 = (C7940uu2) this.O;
                int i12 = c7940uu2.h;
                if (i12 > 0) {
                    c7940uu2.h = i12 - 1;
                }
                if (c7940uu2.h == 0) {
                    int i13 = C8190vu2.h0;
                    ((C8190vu2) this.P).a();
                    return;
                }
                return;
            case 2:
                C0397Du2 c0397Du2 = (C0397Du2) this.O;
                if (((AbstractC4842iW) this.P) == c0397Du2.m) {
                    c0397Du2.F();
                    return;
                }
                return;
            case 3:
                C0085Au2 c0085Au2 = (C0085Au2) this.O;
                c0085Au2.getClass();
                C4083fU1 c4083fU1 = (C4083fU1) this.P;
                c4083fU1.b.e.remove(c0085Au2);
                c4083fU1.f.remove(c0085Au2);
                return;
            case 4:
                ((T30) ((C1017Jt2) this.O).W).a((Surface) this.P);
                return;
            case 5:
                C2584Yv2 c2584Yv2 = (C2584Yv2) this.P;
                ArrayList arrayList = new ArrayList();
                for (Object obj : (ArrayList) this.O) {
                    if (((Number) obj).floatValue() > 0.0f) {
                        arrayList.add(obj);
                    }
                }
                List j0 = SK.j0(arrayList);
                float size = (j0.size() * 32.0f) / 1000.0f;
                int i14 = 3;
                if (j0.size() < 94) {
                    c2480Xv2 = new C2480Xv2(0.0f, size, 0.0f, 3, j0.size());
                } else {
                    float floatValue = ((Number) j0.get(j0.size() / 2)).floatValue();
                    if (j0.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator it = j0.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (((Number) it.next()).floatValue() >= 250.0f && (i = i + 1) < 0) {
                                TK.r();
                                throw null;
                            }
                        }
                    }
                    float size2 = i / j0.size();
                    if (floatValue < 400.0f) {
                        if (floatValue >= 285.0f && size2 >= 0.7f) {
                            i14 = 1;
                        } else if (floatValue <= 235.0f) {
                            i14 = 2;
                        }
                    }
                    c2480Xv2 = new C2480Xv2(floatValue, size, size2, i14, j0.size());
                }
                try {
                    c2584Yv2.a.l(c2480Xv2);
                    rk1 = C0589Fq2.a;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                SK1.a(rk1);
                return;
            case 6:
                C0105Az2 c0105Az2 = (C0105Az2) this.O;
                C6961qz2 c6961qz2 = (C6961qz2) this.P;
                int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
                if (minBufferSize <= 0) {
                    c0105Az2.b("min_buffer " + minBufferSize);
                    return;
                }
                try {
                    AudioRecord audioRecord2 = new AudioRecord(1, 16000, 16, 2, Math.max(minBufferSize, 10240));
                    c0105Az2.j = audioRecord2;
                    if (audioRecord2.getState() != 1) {
                        c0105Az2.c();
                        c0105Az2.b("not_initialized");
                        return;
                    }
                    C1017Jt2 c1017Jt2 = new C1017Jt2(c6961qz2);
                    c1017Jt2.O = 0;
                    Arrays.fill((float[]) c1017Jt2.T, 0.0f);
                    ((C3886ei) c1017Jt2.Q).clear();
                    ((C3222c30) c1017Jt2.R).a.clear();
                    C1476Oe2 c1476Oe2 = new C1476Oe2(c6961qz2);
                    try {
                        audioRecord2.startRecording();
                        c0105Az2.c.a();
                        short[] sArr = new short[1280];
                        C7866uc0 c7866uc0 = new C7866uc0(c0105Az2.e);
                        float f4 = 0.0f;
                        float f5 = 0.0f;
                        int i15 = 0;
                        int i16 = 0;
                        int i17 = 0;
                        int i18 = 0;
                        int i19 = 0;
                        while (c0105Az2.f && !c0105Az2.g) {
                            int i20 = 0;
                            while (i20 < i10 && c0105Az2.f) {
                                int read = audioRecord2.read(sArr, i20, 1280 - i20);
                                if (read <= 0) {
                                    c0105Az2.c();
                                    c0105Az2.b("read " + read);
                                    return;
                                }
                                i20 += read;
                            }
                            if (c0105Az2.f) {
                                int i21 = i10;
                                int i22 = 0;
                                while (i21 > 0) {
                                    int min = Math.min(i21, 64000 - c7866uc0.b);
                                    System.arraycopy(sArr, i22, (short[]) c7866uc0.e, c7866uc0.b, min);
                                    c7866uc0.b = (c7866uc0.b + min) % 64000;
                                    int i23 = c7866uc0.c;
                                    if (i23 < 64000) {
                                        c7866uc0.c = Math.min(64000, i23 + min);
                                    }
                                    i22 += min;
                                    i21 -= min;
                                }
                                int i24 = 1280;
                                C3841eW2.X.D(sArr, 1280);
                                double d = 0.0d;
                                int i25 = 0;
                                while (i25 < i24) {
                                    double d2 = sArr[i25];
                                    d += d2 * d2;
                                    i25++;
                                    i24 = 1280;
                                }
                                float sqrt = (float) (Math.sqrt(d / i24) / 32768.0d);
                                if (sqrt == 0.0f) {
                                    i2 = i16 + 1;
                                    if (i2 >= 3750 && (i16 - 3749) % 45000 == 0) {
                                        try {
                                            c0105Az2.d.l(Boolean.TRUE);
                                        } catch (Throwable unused) {
                                        }
                                    }
                                } else {
                                    if (i16 >= 3750) {
                                        try {
                                            c0105Az2.d.l(Boolean.FALSE);
                                        } catch (Throwable unused2) {
                                        }
                                    }
                                    i2 = 0;
                                }
                                boolean z3 = sqrt >= 0.02f;
                                if (z3) {
                                    i19 = 25;
                                } else if (i19 > 0) {
                                    i19--;
                                }
                                if (z3 || i19 != 0) {
                                    float f6 = f4;
                                    float f7 = f5;
                                    int i26 = i15;
                                    i3 = i2;
                                    try {
                                        C7960uz2 h = c1017Jt2.h(sArr);
                                        if (h == null) {
                                            if (((C6961qz2) c1017Jt2.P).i) {
                                                c0105Az2.c();
                                                return;
                                            }
                                            f4 = f6;
                                            i15 = i26;
                                            i16 = i3;
                                            i10 = 1280;
                                        } else if (SystemClock.elapsedRealtime() >= WO2.d) {
                                            boolean z4 = i17 >= 3;
                                            boolean z5 = i11 >= 3;
                                            short[] sArr2 = sArr;
                                            boolean z6 = i18 >= 3;
                                            float f8 = h.b;
                                            if (f8 >= 0.5f) {
                                                i11++;
                                                f7 = Math.max(f7, f8);
                                                audioRecord = audioRecord2;
                                            } else {
                                                if (z5) {
                                                    c7866uc0.d("near", "wake_up_maya", f7);
                                                }
                                                audioRecord = audioRecord2;
                                                C0105Az2.a(f7, i11, 4, "wake_up_maya", "fell");
                                                f7 = 0.0f;
                                                i11 = 0;
                                            }
                                            float f9 = h.a;
                                            if (f9 >= 0.5f) {
                                                i17++;
                                                f = Math.max(f6, f9);
                                            } else {
                                                if (z4) {
                                                    c7866uc0.d("near", "hey_maya", f6);
                                                }
                                                C0105Az2.a(f6, i17, 2, "hey_maya", "fell");
                                                f = 0.0f;
                                                i17 = 0;
                                            }
                                            float f10 = h.c;
                                            if (f10 >= 0.5f) {
                                                i18++;
                                                i6 = 4;
                                                i4 = 5;
                                                i5 = Math.max((float) i26, f10);
                                            } else {
                                                if (z6) {
                                                    c7866uc0.d("near", "hello_maya", i26);
                                                }
                                                i4 = 5;
                                                C0105Az2.a(i26, i18, 5, "hello_maya", "fell");
                                                i5 = 0;
                                                i6 = 4;
                                                i18 = 0;
                                            }
                                            String str = (i11 < i6 || f7 < 0.5f) ? (i18 < i4 || i5 < 0.5f) ? (i17 < 2 || f < 0.5f) ? null : "hey_maya" : "hello_maya" : "wake_up_maya";
                                            if (str != null) {
                                                if (!str.equals("wake_up_maya")) {
                                                    f7 = str.equals("hello_maya") ? i5 : f;
                                                }
                                                C6961qz2 c6961qz22 = (C6961qz2) c1476Oe2.O;
                                                Interpreter interpreter = c6961qz22.f;
                                                if (interpreter != null && !c6961qz22.j) {
                                                    try {
                                                        nanoTime = System.nanoTime();
                                                        try {
                                                            float[][] fArr = ((float[][][]) c1476Oe2.Q)[0];
                                                            C3886ei c3886ei = ((C3222c30) c1017Jt2.R).a;
                                                            if (c3886ei.isEmpty()) {
                                                                i7 = -1;
                                                            } else {
                                                                int length = fArr.length;
                                                                int i27 = 0;
                                                                try {
                                                                    i26 = Math.max(0, length - c3886ei.P);
                                                                    int i28 = c3886ei.P - (length - i26);
                                                                    int i29 = 0;
                                                                    while (i29 < length) {
                                                                        float[] fArr2 = i29 < i26 ? (float[]) c3886ei.get(i27) : (float[]) c3886ei.get((i28 + i29) - i26);
                                                                        C3886ei c3886ei2 = c3886ei;
                                                                        System.arraycopy(fArr2, 0, fArr[i29], 0, fArr2.length);
                                                                        i29++;
                                                                        c3886ei = c3886ei2;
                                                                        fArr = fArr;
                                                                        length = length;
                                                                        i27 = 0;
                                                                    }
                                                                    i7 = i26;
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    i26 = 0;
                                                                    String concat = "run_".concat(th.getClass().getSimpleName());
                                                                    ((C6961qz2) c1476Oe2.O).j = true;
                                                                    try {
                                                                        File file = W5.a;
                                                                        W5.c("WAKE stage2 off why=".concat(concat));
                                                                    } catch (Throwable unused3) {
                                                                    }
                                                                    a82 = null;
                                                                    if (a82 != null) {
                                                                    }
                                                                    i8 = i26;
                                                                    r1 = z2;
                                                                    if (i8 != 0) {
                                                                    }
                                                                }
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            i26 = 0;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        i26 = 0;
                                                    }
                                                    if (i7 >= 0) {
                                                        synchronized (((C6961qz2) c1476Oe2.O).h) {
                                                            try {
                                                                if (((C6961qz2) c1476Oe2.O).i) {
                                                                    z = false;
                                                                } else {
                                                                    interpreter.run((float[][][]) c1476Oe2.Q, (float[][]) c1476Oe2.R);
                                                                    z = true;
                                                                }
                                                            } catch (Throwable th5) {
                                                                i26 = 0;
                                                                throw th5;
                                                                break;
                                                            }
                                                        }
                                                        if (z) {
                                                            double nanoTime2 = (System.nanoTime() - nanoTime) / 1000000.0d;
                                                            try {
                                                                o = I03.o(((float[][]) c1476Oe2.R)[0]);
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                i26 = 0;
                                                                String concat2 = "run_".concat(th.getClass().getSimpleName());
                                                                ((C6961qz2) c1476Oe2.O).j = true;
                                                                File file2 = W5.a;
                                                                W5.c("WAKE stage2 off why=".concat(concat2));
                                                                a82 = null;
                                                                if (a82 != null) {
                                                                }
                                                                i8 = i26;
                                                                r1 = z2;
                                                                if (i8 != 0) {
                                                                }
                                                            }
                                                            if (Float.isNaN(o)) {
                                                                ((C6961qz2) c1476Oe2.O).j = true;
                                                                try {
                                                                    File file3 = W5.a;
                                                                    W5.c("WAKE stage2 off why=".concat("nan"));
                                                                } catch (Throwable unused4) {
                                                                }
                                                            } else {
                                                                B82 b82 = (B82) c1476Oe2.P;
                                                                b82.getClass();
                                                                if (Float.isInfinite(o) || Float.isNaN(o)) {
                                                                    i26 = 0;
                                                                    try {
                                                                        a82 = new A82(o, true, false);
                                                                    } catch (Throwable th7) {
                                                                        th = th7;
                                                                        String concat22 = "run_".concat(th.getClass().getSimpleName());
                                                                        ((C6961qz2) c1476Oe2.O).j = true;
                                                                        File file22 = W5.a;
                                                                        W5.c("WAKE stage2 off why=".concat(concat22));
                                                                        a82 = null;
                                                                        if (a82 != null) {
                                                                        }
                                                                        i8 = i26;
                                                                        r1 = z2;
                                                                        if (i8 != 0) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    boolean z7 = o >= b82.a;
                                                                    a82 = new A82(o, z7, b82.b && !z7);
                                                                    i26 = 0;
                                                                }
                                                                File file4 = W5.a;
                                                                W5.c(I03.l(a82, str, f7, nanoTime2));
                                                                if (a82 != null) {
                                                                    z2 = true;
                                                                    r1 = 1;
                                                                    if (a82.c) {
                                                                        i8 = 1;
                                                                        if (i8 != 0) {
                                                                            c0105Az2.g = r1;
                                                                            AtomicInteger atomicInteger = AbstractC8766yD0.a;
                                                                            AbstractC8766yD0.d("wake-full model=" + str + " peak=" + String.format(Locale.US, "%.3f", Arrays.copyOf(new Object[]{Float.valueOf(f7)}, (int) r1)));
                                                                            long elapsedRealtime = SystemClock.elapsedRealtime();
                                                                            List list = AbstractC7460sz2.a;
                                                                            C7210rz2 b = AbstractC7460sz2.b(AbstractC7460sz2.a, elapsedRealtime, 15000L, 1000L);
                                                                            if (b != null) {
                                                                                File file5 = W5.a;
                                                                                W5.c(AbstractC7460sz2.a(AbstractC1815Rl1.g("WAKE second try: ", str, " fired"), b, elapsedRealtime));
                                                                            }
                                                                            AbstractC7460sz2.a = H30.N;
                                                                            c7866uc0.d("wake", str, f7);
                                                                            R91 r91 = R91.a;
                                                                            int min2 = Math.min(41600, c7866uc0.c);
                                                                            short[] sArr3 = new short[min2];
                                                                            int i30 = c7866uc0.b - min2;
                                                                            if (i30 < 0) {
                                                                                i30 += 64000;
                                                                            }
                                                                            for (int i31 = i26; i31 < min2; i31++) {
                                                                                sArr3[i31] = ((short[]) c7866uc0.e)[(i30 + i31) % 64000];
                                                                            }
                                                                            R91.a.b(audioRecord, sArr3, 8000);
                                                                            c0105Az2.j = null;
                                                                            c0105Az2.a.j(EnumC5961mz2.N, sArr3);
                                                                            return;
                                                                        }
                                                                        i17 = i26;
                                                                        i11 = i17;
                                                                        i18 = i11;
                                                                        i16 = i3;
                                                                        audioRecord2 = audioRecord;
                                                                        sArr = sArr2;
                                                                        i10 = 1280;
                                                                        f4 = 0.0f;
                                                                        f5 = 0.0f;
                                                                        i15 = 0;
                                                                    }
                                                                } else {
                                                                    z2 = true;
                                                                }
                                                                i8 = i26;
                                                                r1 = z2;
                                                                if (i8 != 0) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                a82 = null;
                                                i26 = 0;
                                                if (a82 != null) {
                                                }
                                                i8 = i26;
                                                r1 = z2;
                                                if (i8 != 0) {
                                                }
                                            } else {
                                                f4 = f;
                                                audioRecord2 = audioRecord;
                                                sArr = sArr2;
                                                i10 = 1280;
                                                i15 = i5;
                                                i16 = i3;
                                            }
                                        }
                                        f5 = f7;
                                    } catch (Exception e) {
                                        c0105Az2.c();
                                        if (((C6961qz2) c1017Jt2.P).i) {
                                            return;
                                        }
                                        c0105Az2.b("inference ".concat(e.getClass().getSimpleName()));
                                        return;
                                    }
                                } else {
                                    if (i17 >= 3) {
                                        f2 = f4;
                                        c7866uc0.d("gate", "hey_maya", f2);
                                    } else {
                                        f2 = f4;
                                    }
                                    if (i11 >= 3) {
                                        f3 = f5;
                                        c7866uc0.d("gate", "wake_up_maya", f3);
                                    } else {
                                        f3 = f5;
                                    }
                                    if (i18 >= 3) {
                                        i9 = i15;
                                        c7866uc0.d("gate", "hello_maya", i9);
                                    } else {
                                        i9 = i15;
                                    }
                                    i3 = i2;
                                    C0105Az2.a(f2, i17, 2, "hey_maya", "gate");
                                    C0105Az2.a(f3, i11, 4, "wake_up_maya", "gate");
                                    C0105Az2.a(i9, i18, 5, "hello_maya", "gate");
                                }
                                i16 = i3;
                                i17 = 0;
                                i10 = 1280;
                                i11 = 0;
                                i18 = 0;
                                f4 = 0.0f;
                                f5 = 0.0f;
                                i15 = 0;
                            }
                        }
                        c0105Az2.c();
                        return;
                    } catch (Exception e2) {
                        c0105Az2.c();
                        c0105Az2.b("start ".concat(e2.getClass().getSimpleName()));
                        return;
                    }
                } catch (Exception e3) {
                    c0105Az2.b("construct ".concat(e3.getClass().getSimpleName()));
                    return;
                }
            case 7:
                PE2 pe2 = (PE2) this.O;
                C8085vU1 c8085vU1 = (C8085vU1) this.P;
                if (pe2.N.N instanceof Q) {
                    c8085vU1.cancel(true);
                    return;
                } else {
                    c8085vU1.l(pe2.Q.a());
                    return;
                }
            default:
                RunnableC7776uF2 runnableC7776uF2 = (RunnableC7776uF2) this.O;
                InterfaceFutureC8790yJ0 interfaceFutureC8790yJ0 = (InterfaceFutureC8790yJ0) this.P;
                if (runnableC7776uF2.c0.N instanceof Q) {
                    interfaceFutureC8790yJ0.cancel(true);
                    return;
                }
                return;
        }
    }
}
