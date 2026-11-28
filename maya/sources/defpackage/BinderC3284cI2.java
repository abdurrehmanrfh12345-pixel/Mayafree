package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.media.Image;
import android.os.Parcel;
import androidx.security.crypto.MasterKey;
import com.google.android.libraries.barhopper.BarhopperV3;
import com.google.android.libraries.barhopper.MultiScaleDecodingOptions;
import com.google.android.libraries.barhopper.MultiScaleDetectionOptions;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: cI2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class BinderC3284cI2 extends DJ2 implements InterfaceC2791aK2 {
    public static final int[] d = {5, 7, 7, 7, 5, 5};
    public static final double[][] e;
    public final Context a;
    public final FJ2 b;
    public BarhopperV3 c;

    static {
        double[] dArr = new double[2];
        // fill-array-data instruction
        dArr[0] = 0.5d;
        dArr[1] = 1.0d;
        e = new double[][]{new double[]{0.075d, 1.0d}, new double[]{0.1d, 1.0d}, new double[]{0.125d, 1.0d}, new double[]{0.2d, 2.0d}, new double[]{0.2d, 0.5d}, new double[]{0.15d, 1.0d}, new double[]{0.2d, 1.0d}, new double[]{0.25d, 1.0d}, new double[]{0.35d, 2.0d}, new double[]{0.35d, 0.5d}, new double[]{0.35d, 3.0d}, new double[]{0.35d, 0.3333d}, new double[]{0.3d, 1.0d}, new double[]{0.4d, 1.0d}, dArr, new double[]{0.5d, 2.0d}, new double[]{0.5d, 0.5d}, new double[]{0.5d, 3.0d}, new double[]{0.5d, 0.3333d}, new double[]{0.6d, 1.0d}, new double[]{0.8d, 1.0d}, new double[]{1.0d, 1.0d}, new double[]{0.65d, 2.0d}, new double[]{0.65d, 0.5d}, new double[]{0.65d, 3.0d}, new double[]{0.65d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.8d, 2.0d}, new double[]{0.8d, 0.5d}, new double[]{0.8d, 3.0d}, new double[]{0.8d, 0.3333d}, new double[]{1.0d, 1.0d}, new double[]{0.95d, 2.0d}, new double[]{0.95d, 0.5d}, new double[]{0.95d, 3.0d}, new double[]{0.95d, 0.3333d}};
    }

    public BinderC3284cI2(Context context, FJ2 fj2) {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
        this.a = context;
        this.b = fj2;
    }

    public static SI2 c(C8086vU2 c8086vU2, String str, String str2) {
        if (c8086vU2 == null || str == null) {
            return null;
        }
        Matcher matcher = Pattern.compile(str2).matcher(str);
        return new SI2(c8086vU2.s(), c8086vU2.q(), c8086vU2.n(), c8086vU2.o(), c8086vU2.p(), c8086vU2.r(), c8086vU2.u(), matcher.find() ? matcher.group(1) : null);
    }

    @Override // defpackage.DJ2
    public final boolean a(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            b();
            parcel2.writeNoException();
        } else if (i == 2) {
            BarhopperV3 barhopperV3 = this.c;
            if (barhopperV3 != null) {
                barhopperV3.close();
                this.c = null;
            }
            parcel2.writeNoException();
        } else if (i == 3) {
            InterfaceC8930ys0 h = BinderC3387ci1.h(parcel.readStrongBinder());
            IK2 ik2 = (IK2) DK2.a(parcel, IK2.CREATOR);
            DK2.b(parcel);
            RecognitionOptions recognitionOptions = new RecognitionOptions();
            FJ2 fj2 = this.b;
            recognitionOptions.a(fj2.N);
            recognitionOptions.f(fj2.O);
            recognitionOptions.b();
            recognitionOptions.c();
            ArrayList g = g(h, ik2, recognitionOptions);
            parcel2.writeNoException();
            parcel2.writeTypedList(g);
        } else if (i == 4) {
            InterfaceC8930ys0 h2 = BinderC3387ci1.h(parcel.readStrongBinder());
            IK2 ik22 = (IK2) DK2.a(parcel, IK2.CREATOR);
            JJ2 jj2 = (JJ2) DK2.a(parcel, JJ2.CREATOR);
            DK2.b(parcel);
            RecognitionOptions recognitionOptions2 = new RecognitionOptions();
            FJ2 fj22 = this.b;
            recognitionOptions2.a(fj22.N);
            recognitionOptions2.f(fj22.O);
            recognitionOptions2.b();
            recognitionOptions2.c();
            MultiScaleDecodingOptions multiScaleDecodingOptions = new MultiScaleDecodingOptions();
            multiScaleDecodingOptions.a(jj2.N.N);
            C6547pK2 c6547pK2 = jj2.N;
            multiScaleDecodingOptions.b(c6547pK2.O);
            multiScaleDecodingOptions.c(c6547pK2.P);
            recognitionOptions2.d(multiScaleDecodingOptions);
            MultiScaleDetectionOptions multiScaleDetectionOptions = new MultiScaleDetectionOptions();
            multiScaleDetectionOptions.a(c6547pK2.N);
            recognitionOptions2.e(multiScaleDetectionOptions);
            recognitionOptions2.g(jj2.P);
            ArrayList g2 = g(h2, ik22, recognitionOptions2);
            parcel2.writeNoException();
            parcel2.writeTypedList(g2);
        } else {
            if (i != 5) {
                return false;
            }
            DK2.b(parcel);
            b();
            parcel2.writeNoException();
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.libraries.barhopper.BarhopperV3, java.lang.Object] */
    public final void b() {
        Context context = this.a;
        if (this.c != null) {
            return;
        }
        ?? obj = new Object();
        System.loadLibrary("barhopper_v3");
        this.c = obj;
        JP2 n = VQ2.n();
        C7804uM2 n2 = C6309oN2.n();
        int i = 16;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            EJ2 n3 = EK2.n();
            n3.f();
            EK2.r((EK2) n3.O, i);
            n3.f();
            EK2.o((EK2) n3.O, i);
            for (int i4 = 0; i4 < d[i3]; i4++) {
                double[] dArr = e[i2];
                double d2 = dArr[0] * 320.0d;
                float sqrt = (float) Math.sqrt(dArr[1]);
                float f = (float) d2;
                n3.f();
                EK2.p((EK2) n3.O, f / sqrt);
                n3.f();
                EK2.q((EK2) n3.O, f * sqrt);
                i2++;
            }
            i += i;
            n2.f();
            C6309oN2.o((C6309oN2) n2.O, (EK2) n3.c());
        }
        n.f();
        VQ2.o((VQ2) n.O, (C6309oN2) n2.c());
        try {
            InputStream open = context.getAssets().open("mlkit_barcode_models/barcode_ssd_mobilenet_v1_dmp25_quant.tflite");
            try {
                InputStream open2 = context.getAssets().open("mlkit_barcode_models/oned_auto_regressor_mobile.tflite");
                try {
                    InputStream open3 = context.getAssets().open("mlkit_barcode_models/oned_feature_extractor_mobile.tflite");
                    try {
                        BarhopperV3 barhopperV3 = this.c;
                        AbstractC8082vT2.k(barhopperV3);
                        C7082rT2 n4 = C7913uo.n();
                        JL2 t = JL2.t(open);
                        n.f();
                        VQ2.p((VQ2) n.O, t);
                        n4.f();
                        C7913uo.o((C7913uo) n4.O, (VQ2) n.c());
                        C5038jI2 n5 = C5539lI2.n();
                        JL2 t2 = JL2.t(open2);
                        n5.f();
                        C5539lI2.p((C5539lI2) n5.O, t2);
                        JL2 t3 = JL2.t(open3);
                        n5.f();
                        C5539lI2.o((C5539lI2) n5.O, t3);
                        n4.f();
                        C7913uo.p((C7913uo) n4.O, (C5539lI2) n5.c());
                        barhopperV3.c((C7913uo) n4.c());
                        if (open3 != null) {
                            open3.close();
                        }
                        if (open2 != null) {
                            open2.close();
                        }
                        if (open != null) {
                            open.close();
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (IOException e2) {
            throw new IllegalStateException("Failed to open Barcode models", e2);
        }
    }

    public final C7663to f(ByteBuffer byteBuffer, IK2 ik2, RecognitionOptions recognitionOptions) {
        BarhopperV3 barhopperV3 = this.c;
        AbstractC8082vT2.k(barhopperV3);
        AbstractC8082vT2.k(byteBuffer);
        if (byteBuffer.isDirect()) {
            return barhopperV3.d(ik2.O, ik2.P, byteBuffer, recognitionOptions);
        }
        if (byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0) {
            return barhopperV3.g(ik2.O, ik2.P, byteBuffer.array(), recognitionOptions);
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.get(bArr);
        return barhopperV3.g(ik2.O, ik2.P, bArr, recognitionOptions);
    }

    public final ArrayList g(InterfaceC8930ys0 interfaceC8930ys0, IK2 ik2, RecognitionOptions recognitionOptions) {
        C7663to m;
        Matrix matrix;
        C4291gJ2 c4291gJ2;
        C5793mJ2 c5793mJ2;
        C6043nJ2 c6043nJ2;
        C7292sJ2 c7292sJ2;
        C7042rJ2 c7042rJ2;
        C4542hJ2 c4542hJ2;
        VI2 vi2;
        ZI2 zi2;
        C3288cJ2 c3288cJ2;
        int i;
        int i2;
        String str;
        int i3;
        byte[] bArr;
        int i4;
        Point[] pointArr;
        int i5;
        int i6;
        C5793mJ2[] c5793mJ2Arr;
        C4291gJ2[] c4291gJ2Arr;
        PI2[] pi2Arr;
        String str2;
        String str3;
        int i7 = 1;
        int i8 = ik2.N;
        int i9 = 0;
        int i10 = -1;
        if (i8 != -1) {
            if (i8 != 17) {
                if (i8 == 35) {
                    Image image = (Image) BinderC3387ci1.i(interfaceC8930ys0);
                    AbstractC8082vT2.k(image);
                    m = f(image.getPlanes()[0].getBuffer(), ik2, recognitionOptions);
                } else if (i8 != 842094169) {
                    throw new IllegalArgumentException("Unsupported image format: " + ik2.N);
                }
            }
            m = f((ByteBuffer) BinderC3387ci1.i(interfaceC8930ys0), ik2, recognitionOptions);
        } else {
            BarhopperV3 barhopperV3 = this.c;
            AbstractC8082vT2.k(barhopperV3);
            m = barhopperV3.m((Bitmap) BinderC3387ci1.i(interfaceC8930ys0), recognitionOptions);
        }
        ArrayList arrayList = new ArrayList();
        IM2 im2 = null;
        int i11 = ik2.Q;
        if (i11 == 0) {
            matrix = null;
        } else {
            matrix = new Matrix();
            int i12 = ik2.O;
            int i13 = ik2.P;
            matrix.postTranslate((-i12) / 2.0f, (-i13) / 2.0f);
            matrix.postRotate(i11 * 90);
            int i14 = i11 % 2;
            int i15 = i14 != 0 ? i13 : i12;
            if (i14 == 0) {
                i12 = i13;
            }
            matrix.postTranslate(i15 / 2.0f, i12 / 2.0f);
        }
        for (FK2 fk2 : m.o()) {
            int i16 = 5;
            if (fk2.o() > 0 && matrix != null) {
                float[] fArr = new float[8];
                VM2 A = fk2.A();
                int o = fk2.o();
                for (int i17 = i9; i17 < o; i17 += i7) {
                    int i18 = i17 + i17;
                    fArr[i18] = ((C8038vI2) A.get(i17)).n();
                    fArr[i18 + 1] = ((C8038vI2) A.get(i17)).o();
                }
                matrix.mapPoints(fArr);
                int i19 = i9;
                while (i19 < o) {
                    AbstractC8804yM2 abstractC8804yM2 = (AbstractC8804yM2) fk2.m(i16, im2);
                    abstractC8804yM2.b(fk2);
                    C9042zJ2 c9042zJ2 = (C9042zJ2) abstractC8804yM2;
                    int i20 = i19 + i19;
                    C7288sI2 p = C8038vI2.p();
                    int i21 = (int) fArr[i20];
                    p.f();
                    C8038vI2.q((C8038vI2) p.O, i21);
                    int i22 = (int) fArr[i20 + i7];
                    p.f();
                    C8038vI2.r((C8038vI2) p.O, i22);
                    C8038vI2 c8038vI2 = (C8038vI2) p.c();
                    c9042zJ2.f();
                    FK2.B((FK2) c9042zJ2.O, (i19 + i11) % o, c8038vI2);
                    fk2 = (FK2) c9042zJ2.c();
                    i19 += i7;
                    im2 = null;
                    i16 = 5;
                }
            }
            if (fk2.F()) {
                D03 t = fk2.t();
                c4291gJ2 = new C4291gJ2(t.r() + i10, t.o(), t.q(), t.p());
            } else {
                c4291gJ2 = null;
            }
            if (fk2.H()) {
                C3296cL2 p2 = fk2.p();
                c5793mJ2 = new C5793mJ2(p2.p() + i10, p2.o());
            } else {
                c5793mJ2 = null;
            }
            if (fk2.I()) {
                DI2 v = fk2.v();
                c6043nJ2 = new C6043nJ2(v.o(), v.p());
            } else {
                c6043nJ2 = null;
            }
            if (fk2.K()) {
                XI2 x = fk2.x();
                c7292sJ2 = new C7292sJ2(x.p(), x.q() + i10, x.o());
            } else {
                c7292sJ2 = null;
            }
            if (fk2.J()) {
                LI2 w = fk2.w();
                c7042rJ2 = new C7042rJ2(w.o(), w.p());
            } else {
                c7042rJ2 = null;
            }
            if (fk2.G()) {
                K13 u = fk2.u();
                c4542hJ2 = new C4542hJ2(u.n(), u.o());
            } else {
                c4542hJ2 = null;
            }
            if (fk2.C()) {
                C6095nW2 q = fk2.q();
                String u2 = q.u();
                String q2 = q.q();
                String r = q.r();
                String s = q.s();
                String t2 = q.t();
                C8086vU2 o2 = q.o();
                if (fk2.y().p()) {
                    JL2 y = fk2.y();
                    y.getClass();
                    Charset charset = XM2.a;
                    str2 = y.g() == 0 ? "" : y.n();
                } else {
                    str2 = null;
                }
                SI2 c = c(o2, str2, "DTSTART:([0-9TZ]*)");
                C8086vU2 n = q.n();
                if (fk2.y().p()) {
                    JL2 y2 = fk2.y();
                    y2.getClass();
                    Charset charset2 = XM2.a;
                    str3 = y2.g() == 0 ? "" : y2.n();
                } else {
                    str3 = null;
                }
                vi2 = new VI2(u2, q2, r, s, t2, c, c(n, str3, "DTEND:([0-9TZ]*)"));
            } else {
                vi2 = null;
            }
            if (fk2.D()) {
                C8348wX2 r2 = fk2.r();
                WK2 n2 = r2.n();
                C5293kJ2 c5293kJ2 = n2 != null ? new C5293kJ2(n2.p(), n2.t(), n2.s(), n2.o(), n2.r(), n2.q(), n2.u()) : null;
                String p3 = r2.p();
                String q3 = r2.q();
                VM2 t3 = r2.t();
                if (t3.isEmpty()) {
                    c5793mJ2Arr = null;
                } else {
                    C5793mJ2[] c5793mJ2Arr2 = new C5793mJ2[t3.size()];
                    int i23 = 0;
                    while (i23 < t3.size()) {
                        c5793mJ2Arr2[i23] = new C5793mJ2(((C3296cL2) t3.get(i23)).p() + i10, ((C3296cL2) t3.get(i23)).o());
                        i23 += i7;
                        i10 = -1;
                    }
                    c5793mJ2Arr = c5793mJ2Arr2;
                }
                VM2 s2 = r2.s();
                if (s2.isEmpty()) {
                    c4291gJ2Arr = null;
                } else {
                    C4291gJ2[] c4291gJ2Arr2 = new C4291gJ2[s2.size()];
                    for (int i24 = 0; i24 < s2.size(); i24++) {
                        c4291gJ2Arr2[i24] = new C4291gJ2(((D03) s2.get(i24)).r() - 1, ((D03) s2.get(i24)).o(), ((D03) s2.get(i24)).q(), ((D03) s2.get(i24)).p());
                    }
                    c4291gJ2Arr = c4291gJ2Arr2;
                }
                String[] strArr = (String[]) r2.u().toArray(new String[0]);
                VM2 r3 = r2.r();
                if (r3.isEmpty()) {
                    pi2Arr = null;
                } else {
                    PI2[] pi2Arr2 = new PI2[r3.size()];
                    for (int i25 = 0; i25 < r3.size(); i25++) {
                        pi2Arr2[i25] = new PI2(((SK2) r3.get(i25)).o() - 1, (String[]) ((SK2) r3.get(i25)).n().toArray(new String[0]));
                    }
                    pi2Arr = pi2Arr2;
                }
                zi2 = new ZI2(c5293kJ2, p3, q3, c5793mJ2Arr, c4291gJ2Arr, strArr, pi2Arr);
            } else {
                zi2 = null;
            }
            if (fk2.E()) {
                C8852yY2 s3 = fk2.s();
                c3288cJ2 = new C3288cJ2(s3.t(), s3.v(), s3.B(), s3.z(), s3.w(), s3.q(), s3.o(), s3.p(), s3.r(), s3.A(), s3.x(), s3.u(), s3.s(), s3.y());
            } else {
                c3288cJ2 = null;
            }
            switch (fk2.L() - 1) {
                case 0:
                    i = 0;
                    break;
                case 1:
                    i = 1;
                    break;
                case 2:
                    i = 2;
                    break;
                case 3:
                    i = 4;
                    break;
                case 4:
                    i = 8;
                    break;
                case 5:
                    i2 = 16;
                    break;
                case 6:
                    i2 = 32;
                    break;
                case 7:
                    i2 = 64;
                    break;
                case 8:
                    i2 = 128;
                    break;
                case 9:
                    i2 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                    break;
                case 10:
                    i2 = 512;
                    break;
                case 11:
                    i2 = 1024;
                    break;
                case 12:
                    i2 = 2048;
                    break;
                case TYPE_UINT32_VALUE:
                    i2 = 4096;
                    break;
                default:
                    i = -1;
                    break;
            }
            i = i2;
            String z = fk2.z();
            if (fk2.y().p()) {
                JL2 y3 = fk2.y();
                y3.getClass();
                Charset charset3 = XM2.a;
                str = y3.g() != 0 ? y3.n() : "";
            } else {
                str = null;
            }
            JL2 y4 = fk2.y();
            int g = y4.g();
            if (g == 0) {
                bArr = XM2.b;
                i3 = 0;
            } else {
                byte[] bArr2 = new byte[g];
                i3 = 0;
                y4.h(0, bArr2, 0, g);
                bArr = bArr2;
            }
            VM2 A2 = fk2.A();
            if (A2.isEmpty()) {
                i4 = 1;
                pointArr = null;
            } else {
                Point[] pointArr2 = new Point[A2.size()];
                for (int i26 = i3; i26 < A2.size(); i26++) {
                    pointArr2[i26] = new Point(((C8038vI2) A2.get(i26)).n(), ((C8038vI2) A2.get(i26)).o());
                }
                i4 = 1;
                pointArr = pointArr2;
            }
            switch (fk2.n() - 1) {
                case 1:
                    i5 = i4;
                    continue;
                case 2:
                    i5 = 2;
                    continue;
                case 3:
                    i6 = 3;
                    break;
                case 4:
                    i5 = 4;
                    continue;
                case 5:
                    i5 = 5;
                    continue;
                case 6:
                    i6 = 6;
                    break;
                case 7:
                    i6 = 7;
                    break;
                case 8:
                    i5 = 8;
                    continue;
                case 9:
                    i6 = 9;
                    break;
                case 10:
                    i6 = 10;
                    break;
                case 11:
                    i6 = 11;
                    break;
                case 12:
                    i6 = 12;
                    break;
                default:
                    i5 = i3;
                    continue;
            }
            i5 = i6;
            arrayList.add(new C8042vJ2(i, z, str, bArr, pointArr, i5, c4291gJ2, c5793mJ2, c6043nJ2, c7292sJ2, c7042rJ2, c4542hJ2, vi2, zi2, c3288cJ2));
            i10 = -1;
            i9 = i3;
            i7 = i4;
            im2 = null;
        }
        return arrayList;
    }
}
