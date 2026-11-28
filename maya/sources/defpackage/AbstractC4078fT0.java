package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: fT0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC4078fT0 {
    public static final float[][] a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] c = {95.047f, 100.0f, 108.883f};
    public static final float[][] d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    public static String a(String str) {
        return (AbstractC1564Pa2.y(str, ',') || AbstractC1564Pa2.y(str, '\"')) ? AbstractC1815Rl1.g("\"", AbstractC2396Xa2.s(str, "\"", "\"\"", false), "\"") : str;
    }

    public static int b(float f) {
        if (f < 1.0f) {
            return -16777216;
        }
        if (f > 99.0f) {
            return -1;
        }
        float f2 = (f + 16.0f) / 116.0f;
        float f3 = f > 8.0f ? f2 * f2 * f2 : f / 903.2963f;
        float f4 = f2 * f2 * f2;
        boolean z = f4 > 0.008856452f;
        float f5 = z ? f4 : ((f2 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f4 = ((f2 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = c;
        return AbstractC6798qL.a(f5 * fArr[0], f3 * fArr[1], f4 * fArr[2]);
    }

    public static float c(int i) {
        float f = i / 255.0f;
        return (f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static int d(double d2) {
        if (Double.isNaN(d2)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        if (d2 > 2.147483647E9d) {
            return Reader.READ_DONE;
        }
        if (d2 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d2);
    }

    public static int e(float f) {
        if (Float.isNaN(f)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(f);
    }

    public static long f(double d2) {
        if (Double.isNaN(d2)) {
            throw new IllegalArgumentException("Cannot round NaN value.");
        }
        return Math.round(d2);
    }

    public static double g(O71 o71, long j) {
        double d2 = 86400000L;
        double max = Math.max(0.0d, (j - o71.j) / d2);
        double max2 = Math.max(0.0d, (j - o71.d) / d2);
        return (((o71.g * 2.0d) + Math.min(o71.k * 0.5d, 5.0d)) - (max * 0.05d)) + Math.max(0.0d, (1.0d - (max2 / 14.0d)) * 3.0d);
    }

    public static List h(ArrayList arrayList, int i, long j) {
        H30 h30 = H30.N;
        if (i <= 0 || arrayList.isEmpty()) {
            return h30;
        }
        C7107ra c7107ra = new C7107ra(new RG0(2, j), 16);
        if (arrayList.size() <= i) {
            return SK.k0(arrayList, c7107ra);
        }
        List l0 = SK.l0(SK.k0(arrayList, new C4528hG0(18)), Math.min(8, i / 4));
        HashSet hashSet = new HashSet();
        Iterator it = l0.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((O71) it.next()).a));
        }
        List n = XT1.n(XT1.k(new C6390oi(l0, 1), XT1.l(new C1590Ph0(1, new C2498Ya0(new C6390oi(arrayList, 1), false, new C2893ak0(hashSet, 21)), c7107ra), i - l0.size())));
        XK.v(n, c7107ra);
        Iterator it2 = ((ArrayList) n).iterator();
        if (!it2.hasNext()) {
            return h30;
        }
        Object next = it2.next();
        if (!it2.hasNext()) {
            return Collections.singletonList(next);
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(next);
        while (it2.hasNext()) {
            arrayList2.add(it2.next());
        }
        return arrayList2;
    }

    public static float i() {
        return ((float) Math.pow((50.0f + 16.0d) / 116.0d, 3.0d)) * 100.0f;
    }
}
