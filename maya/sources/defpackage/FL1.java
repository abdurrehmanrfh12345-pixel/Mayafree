package defpackage;

import android.icu.text.Transliterator;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class FL1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public static final FL1 P = new FL1(0, 0);
    public static final FL1 Q = new FL1(0, 1);
    public static final FL1 R = new FL1(0, 2);
    public static final FL1 S = new FL1(0, 3);
    public static final FL1 T = new FL1(0, 4);
    public static final FL1 U = new FL1(0, 5);
    public static final FL1 V = new FL1(0, 6);
    public static final FL1 W = new FL1(0, 7);
    public static final FL1 X = new FL1(0, 8);
    public static final FL1 Y = new FL1(0, 9);
    public static final FL1 Z = new FL1(0, 10);
    public static final FL1 a0 = new FL1(0, 11);
    public static final FL1 b0 = new FL1(0, 12);
    public static final FL1 c0 = new FL1(0, 13);
    public static final FL1 d0 = new FL1(0, 14);
    public static final FL1 e0 = new FL1(0, 15);
    public static final FL1 f0 = new FL1(0, 16);
    public static final FL1 g0 = new FL1(0, 17);
    public static final FL1 h0 = new FL1(0, 18);
    public static final FL1 i0 = new FL1(0, 19);
    public static final FL1 j0 = new FL1(0, 20);
    public static final FL1 k0 = new FL1(0, 21);
    public static final FL1 l0 = new FL1(0, 22);
    public static final FL1 m0 = new FL1(0, 23);
    public static final FL1 n0 = new FL1(0, 24);
    public static final FL1 o0 = new FL1(0, 25);
    public static final FL1 p0 = new FL1(0, 26);
    public static final FL1 q0 = new FL1(0, 27);
    public static final FL1 r0 = new FL1(0, 28);
    public static final FL1 s0 = new FL1(0, 29);
    public final /* synthetic */ int O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FL1(int i, int i2) {
        super(i);
        this.O = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v26, types: [vd2, Jf0] */
    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        RK1 rk1;
        Object rk12;
        double d;
        double d2;
        double d3;
        int i = 8;
        CS cs = null;
        int i2 = 1;
        switch (this.O) {
            case 0:
                return LL.c;
            case 1:
                return new C3554dN1(new LinkedHashMap());
            case 2:
                return null;
            case 3:
                C3057bO1 c3057bO1 = C3057bO1.a;
                try {
                    MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
                    ArrayList arrayList = new ArrayList();
                    for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                        if (!mediaCodecInfo.isEncoder()) {
                            String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                            int length = supportedTypes.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length) {
                                    break;
                                }
                                if (!AbstractC2396Xa2.o(supportedTypes[i3], "video/avc")) {
                                    i3++;
                                } else if (!AbstractC1564Pa2.x(mediaCodecInfo.getName(), ".secure", true)) {
                                    arrayList.add(mediaCodecInfo);
                                }
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (C3057bO1.a((MediaCodecInfo) next)) {
                            arrayList2.add(next);
                        }
                    }
                    C3057bO1.c = arrayList2.isEmpty();
                    rk1 = arrayList;
                    if (!arrayList2.isEmpty()) {
                        rk1 = arrayList2;
                    }
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                H30 h30 = H30.N;
                boolean z = rk1 instanceof RK1;
                Object obj = rk1;
                if (z) {
                    obj = h30;
                }
                return (List) obj;
            case 4:
                RQ1 rq1 = RQ1.a;
                if (Build.VERSION.SDK_INT < 29) {
                    return null;
                }
                try {
                    rk12 = Transliterator.getInstance("Any-Latin; Latin-ASCII");
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                if (rk12 instanceof RK1) {
                    rk12 = null;
                }
                Transliterator e = WI1.e(rk12);
                if (e == null) {
                    return null;
                }
                return new JQ1(e);
            case 5:
                return new DS1(1L);
            case 6:
                return null;
            case 7:
                C0556Fi1 c0556Fi1 = new C0556Fi1(8);
                GU1.c(c0556Fi1);
                return (ArrayList) c0556Fi1.O;
            case 8:
                List list = (List) GU1.a.getValue();
                int e2 = CP0.e(UK.t(list, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(e2 >= 16 ? e2 : 16);
                for (Object obj2 : list) {
                    linkedHashMap.put(((AU1) obj2).a, obj2);
                }
                return linkedHashMap;
            case 9:
                return AbstractC6217o03.g("", C7562tO2.d0);
            case 10:
                HX1[] values = HX1.values();
                int e3 = CP0.e(values.length);
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(e3 >= 16 ? e3 : 16);
                for (HX1 hx1 : values) {
                    List list2 = hx1.O;
                    ArrayList arrayList3 = new ArrayList(UK.t(list2, 10));
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(JX1.b((String) it2.next()));
                    }
                    linkedHashMap2.put(hx1, arrayList3);
                }
                return linkedHashMap2;
            case 11:
                return AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            case 12:
                return AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            case TYPE_UINT32_VALUE:
                return AbstractC6217o03.g(Boolean.FALSE, C7562tO2.d0);
            case TYPE_ENUM_VALUE:
                return AbstractC5717m03.i(0);
            case 15:
                return AbstractC6217o03.g("", C7562tO2.d0);
            case 16:
                KB2.b();
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                return new C6102nY1(AbstractC5602lY1.a, AbstractC5602lY1.b, AbstractC5602lY1.c, AbstractC5602lY1.d, AbstractC5602lY1.e);
            case TYPE_SINT64_VALUE:
                M92 m92 = TZ1.b;
                if (m92.getValue() instanceof LZ1) {
                    m92.j(null, MZ1.a);
                }
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                KX2.d(C3479d42.b, null, 0, new AbstractC8122vd2(2, null), 3);
                return C0589Fq2.a;
            case 20:
                N32 n32 = N32.a;
                N32.e(new C3019bF(i2, 6, cs));
                return C0589Fq2.a;
            case 21:
                N32 n322 = N32.a;
                N32.e(new C3019bF(i2, 7, cs));
                return C0589Fq2.a;
            case 22:
                N32 n323 = N32.a;
                N32.e(new C3019bF(i2, i, cs));
                return C0589Fq2.a;
            case 23:
                return AbstractC5717m03.i(2);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                double[] dArr = new double[400];
                for (int i4 = 0; i4 < 400; i4++) {
                    dArr[i4] = 0.5d - (Math.cos((i4 * 6.283185307179586d) / 399) * 0.5d);
                }
                return dArr;
            case 25:
                H72 h72 = I72.g;
                double log10 = Math.log10(1.0285714285714285d) * 2595.0d;
                double log102 = Math.log10(11.857142857142858d) * 2595.0d;
                double[] dArr2 = new double[82];
                int i5 = 0;
                for (int i6 = 82; i5 < i6; i6 = 82) {
                    H72 h722 = I72.g;
                    dArr2[i5] = (Math.pow(10.0d, ((((log102 - log10) * i5) / 81) + log10) / 2595.0d) - 1.0d) * 700.0d;
                    i5++;
                }
                double[] dArr3 = new double[257];
                for (int i7 = 0; i7 < 257; i7++) {
                    dArr3[i7] = (i7 * 16000) / 512;
                }
                double[][] dArr4 = new double[80];
                for (int i8 = 0; i8 < 80; i8++) {
                    dArr4[i8] = new double[257];
                }
                int i9 = 1;
                while (i9 < 81) {
                    int i10 = i9 - 1;
                    double d4 = dArr2[i10];
                    double d5 = dArr2[i9];
                    i9++;
                    double d6 = dArr2[i9];
                    for (int i11 = 0; i11 < 257; i11++) {
                        double d7 = dArr3[i11];
                        if (d4 <= d7 && d7 <= d5 && d5 > d4) {
                            d2 = d7 - d4;
                            d3 = d5 - d4;
                        } else if (d5 > d7 || d7 > d6 || d6 <= d5) {
                            d = 0.0d;
                            dArr4[i10][i11] = d;
                        } else {
                            d2 = d6 - d7;
                            d3 = d6 - d5;
                        }
                        d = d2 / d3;
                        dArr4[i10][i11] = d;
                    }
                }
                return dArr4;
            case 26:
                return SK.d0(AbstractC5749m82.t, AbstractC5749m82.p);
            case 27:
                return SK.d0(AbstractC5749m82.u, AbstractC5749m82.s);
            case 28:
                return C0589Fq2.a;
            default:
                return C0589Fq2.a;
        }
    }
}
