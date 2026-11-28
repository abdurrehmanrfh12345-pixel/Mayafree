package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CaptureResult;
import android.util.ArrayMap;
import android.util.Base64;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.google.crypto.tink.subtle.Base64;
import java.io.IOException;
import java.net.Socket;
import java.nio.BufferUnderflowException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: tx0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7700tx0 implements InterfaceC2296Wb2, InterfaceC4197fx, InterfaceC8416wo2, InterfaceC8613xb1, InterfaceC7688tu0, InterfaceC1853Rv, InterfaceC6146nj1 {
    public static final C7700tx0 Q;
    public final /* synthetic */ int N;
    public Object O;
    public Object P;

    static {
        Object obj = null;
        Q = new C7700tx0(1, obj, obj);
    }

    public /* synthetic */ C7700tx0(int i, Object obj, Object obj2) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
    }

    public static ArrayList I(String str) {
        List d0 = AbstractC1564Pa2.d0(AbstractC1564Pa2.s0(str).toString(), new char[]{' ', '\n', '\t'}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : d0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static C7700tx0 z(C7700tx0 c7700tx0, AbstractC8883yg1 abstractC8883yg1, C2332Wk2 c2332Wk2, int i) {
        Object obj = abstractC8883yg1;
        if ((i & 1) != 0) {
            obj = (GD0) c7700tx0.O;
        }
        if ((i & 2) != 0) {
            c2332Wk2 = (C2332Wk2) c7700tx0.P;
        }
        c7700tx0.getClass();
        return new C7700tx0(1, obj, c2332Wk2);
    }

    public C8335wU1 A(InterfaceC7188ru0 interfaceC7188ru0) {
        Object obj = null;
        if (interfaceC7188ru0 == null) {
            return null;
        }
        AbstractC9082zT2.h("Pending request should not be null", ((MC1) this.P) != null);
        MC1 mc1 = (MC1) this.P;
        Pair pair = new Pair(mc1.g, mc1.h.get(0));
        C8380wf2 c8380wf2 = C8380wf2.b;
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.put((String) pair.first, pair.second);
        C8380wf2 c8380wf22 = new C8380wf2(arrayMap);
        this.P = null;
        return new C8335wU1(interfaceC7188ru0, new Size(interfaceC7188ru0.b(), interfaceC7188ru0.a()), new C4448gx(new E7(obj, interfaceC7188ru0.p().e(), c8380wf22)));
    }

    public void B(long j) {
        YK.y((ArrayList) this.O, new C0938Ja(3, j));
        YK.y((ArrayList) this.P, new C0938Ja(4, j));
    }

    public int C() {
        Integer num = (Integer) ((CaptureResult) this.P).get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return 1;
        }
        int intValue = num.intValue();
        if (intValue != 0) {
            if (intValue == 1 || intValue == 2) {
                return 3;
            }
            if (intValue == 3 || intValue == 4) {
                return 4;
            }
            if (intValue != 5) {
                return 1;
            }
        }
        return 2;
    }

    public InputMethodManager D() {
        return (InputMethodManager) ((InterfaceC6021nE0) this.P).getValue();
    }

    public I61 E() {
        return (I61) ((C3419cq1) this.P).getValue();
    }

    public synchronized String F(long j, String str, boolean z) {
        try {
            B(j);
            ArrayList I = I(str);
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) this.P).iterator();
            while (it.hasNext()) {
                arrayList.add(((C1818Rm0) it.next()).a);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = ((ArrayList) this.O).iterator();
            int i = 0;
            while (it2.hasNext()) {
                C1922Sm0 c1922Sm0 = (C1922Sm0) it2.next();
                List list = c1922Sm0.a;
                int i2 = i;
                while (true) {
                    if (list.size() + i2 > I.size()) {
                        i2 = -1;
                        break;
                    }
                    int size = list.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        if (!TX2.b(I.get(i2 + i3), list.get(i3))) {
                            break;
                        }
                    }
                    break;
                    i2++;
                }
                if (i2 >= 0) {
                    arrayList2.add(c1922Sm0);
                    arrayList.add(c1922Sm0.b);
                    i = c1922Sm0.a.size() + i2;
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            if (z) {
                ((ArrayList) this.P).clear();
                ((ArrayList) this.O).removeAll(SK.t0(arrayList2));
            }
            return SK.R(SK.E(arrayList), " ", null, null, null, 62);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:398:0x0157, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x03c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void G(String str, ArrayList arrayList) {
        int i;
        int i2;
        char charAt;
        int i3;
        char c;
        int i4;
        C7700tx0 c7700tx0;
        ArrayList arrayList2;
        char c2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        long j;
        boolean z;
        long j2;
        long j3;
        int floatToRawIntBits;
        long j4;
        long j5;
        long j6;
        int floatToRawIntBits2;
        long j7;
        char c3;
        char c4;
        int i13;
        char c5;
        long j8;
        int floatToRawIntBits3;
        float intBitsToFloat;
        C7700tx0 c7700tx02 = this;
        int length = str.length();
        int i14 = 0;
        while (true) {
            i = 32;
            if (i14 >= length || TX2.c(str.charAt(i14), 32) > 0) {
                break;
            } else {
                i14++;
            }
        }
        while (length > i14 && TX2.c(str.charAt(length - 1), 32) <= 0) {
            length--;
        }
        int i15 = 0;
        while (i14 < length) {
            while (true) {
                i2 = i14 + 1;
                charAt = str.charAt(i14);
                int i16 = charAt | ' ';
                if ((i16 - 122) * (i16 - 97) <= 0 && i16 != 101) {
                    break;
                }
                if (i2 >= length) {
                    charAt = 0;
                    break;
                }
                i14 = i2;
            }
            if (charAt != 0) {
                if ((charAt | ' ') != 122) {
                    i15 = 0;
                    while (true) {
                        if (i2 >= length || TX2.c(str.charAt(i2), i) > 0) {
                            if (i2 != length) {
                                c = charAt;
                                char charAt2 = str.charAt(i2);
                                boolean z2 = charAt2 == '-';
                                if (z2) {
                                    i5 = i2 + 1;
                                    if (i5 == length) {
                                        j8 = i5 << i;
                                        floatToRawIntBits3 = Float.floatToRawIntBits(Float.NaN);
                                    } else {
                                        c2 = str.charAt(i5);
                                        if (((char) (c2 - '0')) >= '\n' && c2 != '.') {
                                            j8 = i5 << i;
                                            floatToRawIntBits3 = Float.floatToRawIntBits(Float.NaN);
                                        }
                                    }
                                } else {
                                    c2 = charAt2;
                                    i5 = i2;
                                }
                                int length2 = str.length();
                                int i17 = i5;
                                long j9 = 0;
                                while (i17 != length) {
                                    int i18 = c2 - '0';
                                    if (((char) i18) >= '\n') {
                                        break;
                                    }
                                    j9 = (j9 * 10) + i18;
                                    i17++;
                                    c2 = i17 < length2 ? str.charAt(i17) : (char) 0;
                                }
                                int i19 = i17 - i5;
                                if (i17 == length || c2 != '.') {
                                    i6 = i15;
                                    i7 = i17;
                                    i8 = i7;
                                    i9 = i19;
                                    i10 = 0;
                                } else {
                                    int i20 = i17 + 1;
                                    i8 = i20;
                                    while (true) {
                                        if (length - i8 < 4) {
                                            i6 = i15;
                                            i13 = i19;
                                            break;
                                        }
                                        i6 = i15;
                                        i13 = i19;
                                        long charAt3 = str.charAt(i8) | (str.charAt(i8 + 1) << 16) | (str.charAt(i8 + 2) << 32) | (str.charAt(i8 + 3) << 48);
                                        long j10 = charAt3 - 13511005043687472L;
                                        int i21 = (((charAt3 + 19703549022044230L) | j10) & (-35747867511423104L)) != 0 ? -1 : (int) ((j10 * 281475406208040961L) >>> 48);
                                        if (i21 < 0) {
                                            break;
                                        }
                                        j9 = (j9 * 10000) + i21;
                                        i8 += 4;
                                        i15 = i6;
                                        i19 = i13;
                                    }
                                    if (i8 < length2) {
                                        c5 = str.charAt(i8);
                                        while (i8 != length) {
                                            int i22 = c5 - '0';
                                            if (((char) i22) >= '\n') {
                                                break;
                                            }
                                            j9 = (j9 * 10) + i22;
                                            i8++;
                                            if (i8 < length2) {
                                                c5 = str.charAt(i8);
                                            }
                                        }
                                        i10 = i20 - i8;
                                        i9 = i13 - i10;
                                        c2 = c5;
                                        i7 = i20;
                                    }
                                    c5 = 0;
                                }
                                if (i9 == 0) {
                                    j2 = 4294967295L;
                                    i3 = length;
                                    j5 = (i8 << 32) | (Float.floatToRawIntBits(Float.NaN) & 4294967295L);
                                    i4 = 32;
                                } else {
                                    if ((c2 | ' ') == 101) {
                                        i11 = i8 + 1;
                                        if (i11 < length2) {
                                            c4 = str.charAt(i11);
                                            c3 = '-';
                                        } else {
                                            c3 = '-';
                                            c4 = 0;
                                        }
                                        boolean z3 = c4 == c3;
                                        if (z3 || c4 == '+') {
                                            i11 = i8 + 2;
                                        }
                                        char charAt4 = str.charAt(i11);
                                        i12 = 0;
                                        while (i11 != length) {
                                            int i23 = charAt4 - '0';
                                            if (((char) i23) >= '\n') {
                                                break;
                                            }
                                            if (i12 < 1024) {
                                                i12 = (i12 * 10) + i23;
                                            }
                                            i11++;
                                            charAt4 = i11 < length2 ? str.charAt(i11) : (char) 0;
                                        }
                                        if (z3) {
                                            i12 = -i12;
                                        }
                                        i10 += i12;
                                    } else {
                                        i11 = i8;
                                        i12 = 0;
                                    }
                                    int i24 = 19;
                                    if (i9 > 19) {
                                        char charAt5 = str.charAt(i5);
                                        int i25 = i5;
                                        while (true) {
                                            if (i11 == length) {
                                                break;
                                            }
                                            if (charAt5 != '0' && charAt5 != '.') {
                                                i24 = 19;
                                                break;
                                            }
                                            if (charAt5 == '0') {
                                                i9--;
                                            }
                                            i25++;
                                            charAt5 = i25 < length2 ? str.charAt(i25) : (char) 0;
                                            i24 = 19;
                                        }
                                        if (i9 > i24) {
                                            char charAt6 = str.charAt(i5);
                                            i3 = length;
                                            j = 0;
                                            while (true) {
                                                if (i5 == i17 || Long.compareUnsigned(j, 1000000000000000000L) >= 0) {
                                                    break;
                                                }
                                                j = (j * 10) + (charAt6 - '0');
                                                i5++;
                                                charAt6 = i5 < length2 ? str.charAt(i5) : (char) 0;
                                            }
                                            if (Long.compareUnsigned(j, 1000000000000000000L) >= 0) {
                                                i10 = (i17 - i5) + i12;
                                            } else {
                                                char charAt7 = str.charAt(i7);
                                                int i26 = i7;
                                                for (j7 = 1000000000000000000L; i26 != i8 && Long.compareUnsigned(j, j7) < 0; j7 = 1000000000000000000L) {
                                                    j = (j * 10) + (charAt7 - '0');
                                                    i26++;
                                                    charAt7 = i26 < length2 ? str.charAt(i26) : (char) 0;
                                                }
                                                i10 = (i7 - i26) + i12;
                                            }
                                            z = true;
                                            if (-10 > i10 && i10 < 11 && !z && Long.compareUnsigned(j, 16777216L) <= 0) {
                                                float f = (float) j;
                                                float[] fArr = KJ2.a;
                                                float f2 = i10 < 0 ? f / fArr[-i10] : f * fArr[i10];
                                                if (z2) {
                                                    f2 = -f2;
                                                }
                                                j6 = i11 << 32;
                                                floatToRawIntBits2 = Float.floatToRawIntBits(f2);
                                            } else if (j != 0) {
                                                j6 = i11 << 32;
                                                floatToRawIntBits2 = Float.floatToRawIntBits(z2 ? -0.0f : 0.0f);
                                            } else {
                                                if (-126 > i10 || i10 >= 128) {
                                                    i4 = 32;
                                                    j2 = 4294967295L;
                                                    j3 = i11 << 32;
                                                    floatToRawIntBits = Float.floatToRawIntBits(Float.parseFloat(str.substring(i2, i11)));
                                                } else {
                                                    long j11 = KJ2.b[i10 + 325];
                                                    int numberOfLeadingZeros = Long.numberOfLeadingZeros(j);
                                                    long j12 = j << numberOfLeadingZeros;
                                                    long j13 = j12 & 4294967295L;
                                                    long j14 = j12 >>> 32;
                                                    long j15 = j11 & 4294967295L;
                                                    long j16 = j11 >>> 32;
                                                    long j17 = j14 * j16;
                                                    long j18 = j16 * j13;
                                                    long j19 = j17 + ((((j14 * j15) + ((j13 * j15) >>> 32)) + (j18 & 4294967295L)) >>> 32) + (j18 >>> 32);
                                                    int i27 = (int) (j19 >>> 63);
                                                    long j20 = j19 >>> (i27 + 9);
                                                    int i28 = numberOfLeadingZeros + (i27 ^ 1);
                                                    long j21 = j19 & 511;
                                                    if (j21 == 511 || (j21 == 0 && (3 & j20) == 1)) {
                                                        i4 = 32;
                                                        j2 = 4294967295L;
                                                        j3 = i11 << 32;
                                                        floatToRawIntBits = Float.floatToRawIntBits(Float.parseFloat(str.substring(i2, i11)));
                                                    } else {
                                                        long j22 = (j20 + 1) >>> 1;
                                                        if (j22 >= 9007199254740992L) {
                                                            i28--;
                                                            j22 = 4503599627370496L;
                                                        }
                                                        long j23 = j22 & (-4503599627370497L);
                                                        long j24 = ((((i10 * 217706) >> 16) + 1024) + 63) - i28;
                                                        if (j24 < 1 || j24 > 2046) {
                                                            i4 = 32;
                                                            j2 = 4294967295L;
                                                            j3 = i11 << 32;
                                                            floatToRawIntBits = Float.floatToRawIntBits(Float.parseFloat(str.substring(i2, i11)));
                                                        } else {
                                                            i4 = 32;
                                                            j3 = i11 << 32;
                                                            j4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(j23 | (j24 << 52) | (z2 ? Long.MIN_VALUE : 0L)));
                                                            j2 = 4294967295L;
                                                            j5 = j3 | (j4 & j2);
                                                        }
                                                    }
                                                }
                                                j4 = floatToRawIntBits;
                                                j5 = j3 | (j4 & j2);
                                            }
                                            j5 = j6 | (floatToRawIntBits2 & 4294967295L);
                                            i4 = 32;
                                            j2 = 4294967295L;
                                        }
                                    }
                                    i3 = length;
                                    j = j9;
                                    z = false;
                                    if (-10 > i10) {
                                    }
                                    if (j != 0) {
                                    }
                                }
                                int i29 = (int) (j5 >>> i4);
                                intBitsToFloat = Float.intBitsToFloat((int) (j5 & j2));
                                if (Float.isNaN(intBitsToFloat)) {
                                    c7700tx0 = this;
                                    float[] fArr2 = (float[]) c7700tx0.P;
                                    i15 = i6 + 1;
                                    fArr2[i6] = intBitsToFloat;
                                    if (i15 >= fArr2.length) {
                                        float[] fArr3 = new float[i15 * 2];
                                        c7700tx0.P = fArr3;
                                        System.arraycopy(fArr2, 0, fArr3, 0, fArr2.length);
                                    }
                                    i2 = i29;
                                } else {
                                    c7700tx0 = this;
                                    i2 = i29;
                                    i15 = i6;
                                }
                                while (i2 < i3 && str.charAt(i2) == ',') {
                                    i2++;
                                }
                                if (i2 < i3 || Float.isNaN(intBitsToFloat)) {
                                    break;
                                    break;
                                } else {
                                    i = i4;
                                    length = i3;
                                    charAt = c;
                                }
                            } else {
                                c = charAt;
                                j8 = i2 << i;
                                floatToRawIntBits3 = Float.floatToRawIntBits(Float.NaN);
                            }
                            i3 = length;
                            j5 = j8 | (floatToRawIntBits3 & 4294967295L);
                            i4 = i;
                            i6 = i15;
                            j2 = 4294967295L;
                            int i292 = (int) (j5 >>> i4);
                            intBitsToFloat = Float.intBitsToFloat((int) (j5 & j2));
                            if (Float.isNaN(intBitsToFloat)) {
                            }
                            while (i2 < i3) {
                                i2++;
                            }
                            if (i2 < i3) {
                                break;
                            }
                            i = i4;
                            length = i3;
                            charAt = c;
                        } else {
                            i2++;
                        }
                    }
                } else {
                    i3 = length;
                    c = charAt;
                    i4 = i;
                    c7700tx0 = c7700tx02;
                }
                i14 = i2;
                float[] fArr4 = (float[]) c7700tx0.P;
                char c6 = c;
                if (c6 == 'z' || c6 == 'Z') {
                    arrayList2 = arrayList;
                    arrayList2.add(C6174nq1.c);
                } else {
                    arrayList2 = arrayList;
                    int i30 = 2;
                    if (c6 == 'm') {
                        int i31 = i15 - 2;
                        if (i31 >= 0) {
                            arrayList2.add(new C9173zq1(fArr4[0], fArr4[1]));
                            while (i30 <= i31) {
                                arrayList2.add(new C8923yq1(fArr4[i30], fArr4[i30 + 1]));
                                i30 += 2;
                            }
                        }
                    } else {
                        if (c6 == 'M') {
                            int i32 = i15 - 2;
                            if (i32 >= 0) {
                                arrayList2.add(new C7173rq1(fArr4[0], fArr4[1]));
                                while (i30 <= i32) {
                                    arrayList2.add(new C6924qq1(fArr4[i30], fArr4[i30 + 1]));
                                    i30 += 2;
                                }
                            }
                        } else if (c6 == 'l') {
                            int i33 = i15 - 2;
                            for (int i34 = 0; i34 <= i33; i34 += 2) {
                                arrayList2.add(new C8923yq1(fArr4[i34], fArr4[i34 + 1]));
                            }
                        } else if (c6 == 'L') {
                            int i35 = i15 - 2;
                            for (int i36 = 0; i36 <= i35; i36 += 2) {
                                arrayList2.add(new C6924qq1(fArr4[i36], fArr4[i36 + 1]));
                            }
                        } else if (c6 == 'h') {
                            int i37 = i15 - 1;
                            for (int i38 = 0; i38 <= i37; i38++) {
                                arrayList2.add(new C8673xq1(fArr4[i38]));
                            }
                        } else if (c6 == 'H') {
                            int i39 = i15 - 1;
                            for (int i40 = 0; i40 <= i39; i40++) {
                                arrayList2.add(new C6674pq1(fArr4[i40]));
                            }
                        } else if (c6 == 'v') {
                            int i41 = i15 - 1;
                            for (int i42 = 0; i42 <= i41; i42++) {
                                arrayList2.add(new C0380Dq1(fArr4[i42]));
                            }
                        } else if (c6 == 'V') {
                            int i43 = i15 - 1;
                            for (int i44 = 0; i44 <= i43; i44++) {
                                arrayList2.add(new C0484Eq1(fArr4[i44]));
                            }
                        } else if (c6 == 'c') {
                            int i45 = i15 - 6;
                            for (int i46 = 0; i46 <= i45; i46 += 6) {
                                arrayList2.add(new C8423wq1(fArr4[i46], fArr4[i46 + 1], fArr4[i46 + 2], fArr4[i46 + 3], fArr4[i46 + 4], fArr4[i46 + 5]));
                            }
                        } else if (c6 == 'C') {
                            int i47 = i15 - 6;
                            for (int i48 = 0; i48 <= i47; i48 += 6) {
                                arrayList2.add(new C6424oq1(fArr4[i48], fArr4[i48 + 1], fArr4[i48 + 2], fArr4[i48 + 3], fArr4[i48 + 4], fArr4[i48 + 5]));
                            }
                        } else if (c6 == 's') {
                            int i49 = i15 - 4;
                            for (int i50 = 0; i50 <= i49; i50 += 4) {
                                arrayList2.add(new C0172Bq1(fArr4[i50], fArr4[i50 + 1], fArr4[i50 + 2], fArr4[i50 + 3]));
                            }
                        } else if (c6 == 'S') {
                            int i51 = i15 - 4;
                            for (int i52 = 0; i52 <= i51; i52 += 4) {
                                arrayList2.add(new C7673tq1(fArr4[i52], fArr4[i52 + 1], fArr4[i52 + 2], fArr4[i52 + 3]));
                            }
                        } else if (c6 == 'q') {
                            int i53 = i15 - 4;
                            for (int i54 = 0; i54 <= i53; i54 += 4) {
                                arrayList2.add(new C0068Aq1(fArr4[i54], fArr4[i54 + 1], fArr4[i54 + 2], fArr4[i54 + 3]));
                            }
                        } else if (c6 == 'Q') {
                            int i55 = i15 - 4;
                            for (int i56 = 0; i56 <= i55; i56 += 4) {
                                arrayList2.add(new C7423sq1(fArr4[i56], fArr4[i56 + 1], fArr4[i56 + 2], fArr4[i56 + 3]));
                            }
                        } else if (c6 == 't') {
                            int i57 = i15 - 2;
                            for (int i58 = 0; i58 <= i57; i58 += 2) {
                                arrayList2.add(new C0276Cq1(fArr4[i58], fArr4[i58 + 1]));
                            }
                        } else if (c6 == 'T') {
                            int i59 = i15 - 2;
                            for (int i60 = 0; i60 <= i59; i60 += 2) {
                                arrayList2.add(new C7923uq1(fArr4[i60], fArr4[i60 + 1]));
                            }
                        } else if (c6 == 'a') {
                            int i61 = i15 - 7;
                            for (int i62 = 0; i62 <= i61; i62 += 7) {
                                arrayList2.add(new C8173vq1(fArr4[i62], fArr4[i62 + 1], fArr4[i62 + 2], Float.compare(fArr4[i62 + 3], 0.0f) != 0, Float.compare(fArr4[i62 + 4], 0.0f) != 0, fArr4[i62 + 5], fArr4[i62 + 6]));
                            }
                        } else {
                            if (c6 != 'A') {
                                throw new IllegalArgumentException("Unknown command for: " + c6);
                            }
                            int i63 = i15 - 7;
                            for (int i64 = 0; i64 <= i63; i64 += 7) {
                                arrayList2.add(new C5924mq1(fArr4[i64], fArr4[i64 + 1], fArr4[i64 + 2], Float.compare(fArr4[i64 + 3], 0.0f) != 0, Float.compare(fArr4[i64 + 4], 0.0f) != 0, fArr4[i64 + 5], fArr4[i64 + 6]));
                            }
                        }
                        c7700tx02 = c7700tx0;
                        length = i3;
                        i = i4;
                    }
                }
                c7700tx02 = c7700tx0;
                length = i3;
                i = i4;
            } else {
                i14 = i2;
            }
        }
    }

    public synchronized void H(String str, C2130Um0 c2130Um0, long j) {
        B(j);
        ArrayList I = I(str);
        if (I.isEmpty()) {
            return;
        }
        YK.y((ArrayList) this.O, new C1457Oa(20, I));
        ((ArrayList) this.O).add(new C1922Sm0(I, c2130Um0.a(), j));
        while (((ArrayList) this.O).size() > 16) {
            ((ArrayList) this.O).remove(0);
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public int a() {
        return ((InterfaceC7688tu0) this.O).a();
    }

    @Override // defpackage.InterfaceC7688tu0
    public int b() {
        return ((InterfaceC7688tu0) this.O).b();
    }

    @Override // defpackage.InterfaceC4197fx
    public void c(C3234c60 c3234c60) {
        super.c(c3234c60);
        CaptureResult.Key key = CaptureResult.SCALER_CROP_REGION;
        CaptureResult captureResult = (CaptureResult) this.P;
        Rect rect = (Rect) captureResult.get(key);
        ArrayList arrayList = c3234c60.a;
        if (rect != null) {
            c3234c60.c("ImageWidth", String.valueOf(rect.width()), arrayList);
            c3234c60.c("ImageLength", String.valueOf(rect.height()), arrayList);
        }
        try {
            Integer num = (Integer) captureResult.get(CaptureResult.JPEG_ORIENTATION);
            if (num != null) {
                c3234c60.d(num.intValue());
            }
        } catch (BufferUnderflowException unused) {
        }
        if (((Long) captureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME)) != null) {
            c3234c60.c("ExposureTime", String.valueOf(r0.longValue() / TimeUnit.SECONDS.toNanos(1L)), arrayList);
        }
        Float f = (Float) captureResult.get(CaptureResult.LENS_APERTURE);
        if (f != null) {
            c3234c60.c("FNumber", String.valueOf(f.floatValue()), arrayList);
        }
        Integer num2 = (Integer) captureResult.get(CaptureResult.SENSOR_SENSITIVITY);
        if (num2 != null) {
            if (((Integer) captureResult.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST)) != null) {
                num2 = Integer.valueOf(num2.intValue() * ((int) (r3.intValue() / 100.0f)));
            }
            int intValue = num2.intValue();
            c3234c60.c("SensitivityType", String.valueOf(3), arrayList);
            c3234c60.c("PhotographicSensitivity", String.valueOf(Math.min(65535, intValue)), arrayList);
        }
        if (((Float) captureResult.get(CaptureResult.LENS_FOCAL_LENGTH)) != null) {
            c3234c60.c("FocalLength", AbstractC5894mj.g(r0.floatValue() * 1000.0f, "/1000"), arrayList);
        }
        Integer num3 = (Integer) captureResult.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            int C = AbstractC8195vw.C(num3.intValue() == 0 ? 2 : 1);
            c3234c60.c("WhiteBalance", C != 0 ? C != 1 ? null : String.valueOf(1) : String.valueOf(0), arrayList);
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public void close() {
        ((InterfaceC7688tu0) this.O).close();
    }

    @Override // defpackage.InterfaceC4197fx
    public C8380wf2 d() {
        return (C8380wf2) this.O;
    }

    @Override // defpackage.InterfaceC4197fx
    public long e() {
        Long l = (Long) ((CaptureResult) this.P).get(CaptureResult.SENSOR_TIMESTAMP);
        if (l == null) {
            return -1L;
        }
        return l.longValue();
    }

    @Override // defpackage.InterfaceC7688tu0
    public Surface f() {
        return ((InterfaceC7688tu0) this.O).f();
    }

    @Override // defpackage.InterfaceC8613xb1
    public InterfaceC9186zt2 g() {
        return (C6993r71) this.P;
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
        C3397cl c3397cl = (C3397cl) this.P;
        int i3 = c3397cl.e;
        int i4 = c1393Nk.e;
        if (i4 != -1) {
            i3 = i4;
        }
        int c = AbstractC5086jU2.c(c1393Nk.d, i3, i2, c3397cl.d);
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

    @Override // defpackage.InterfaceC1853Rv
    public void h(IOException iOException) {
        ((C3271cF1) this.O).d(iOException, null);
    }

    @Override // defpackage.InterfaceC6146nj1
    public void i(C2966b13 c2966b13) {
        ((Map) ((C6510pB1) this.P).P).remove((C5885mg2) this.O);
    }

    @Override // defpackage.InterfaceC8613xb1
    public String j() {
        return ((C2972b30) this.O).P;
    }

    @Override // defpackage.InterfaceC7688tu0
    public InterfaceC7188ru0 k() {
        return A(((InterfaceC7688tu0) this.O).k());
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [zy0, xy0] */
    @Override // defpackage.InterfaceC1853Rv
    public void l(JK1 jk1) {
        C0675Gm0 c0675Gm0;
        String str;
        M50 m50 = jk1.Z;
        int i = 1;
        try {
            ((C3271cF1) this.O).b(jk1, m50);
            TE1 te1 = (TE1) m50.d;
            if (!(!te1.X)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            te1.X = true;
            te1.S.j();
            WE1 h = ((N50) m50.g).h();
            Socket socket = h.d;
            PE1 pe1 = h.h;
            OE1 oe1 = h.i;
            int i2 = 0;
            socket.setSoTimeout(0);
            h.k();
            VE1 ve1 = new VE1(pe1, oe1, m50);
            C0675Gm0 c0675Gm02 = jk1.S;
            int size = c0675Gm02.size();
            int i3 = 0;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            Integer num = null;
            Integer num2 = null;
            while (i3 < size) {
                if (AbstractC2396Xa2.o(c0675Gm02.e(i3), "Sec-WebSocket-Extensions")) {
                    String h2 = c0675Gm02.h(i3);
                    int i4 = i2;
                    while (i4 < h2.length()) {
                        int h3 = AbstractC1013Js2.h(h2, ',', i4, i2, 4);
                        char c = ';';
                        int g = AbstractC1013Js2.g(h2, ';', i4, h3);
                        String z5 = AbstractC1013Js2.z(i4, h2, g);
                        int i5 = g + i;
                        if (z5.equalsIgnoreCase("permessage-deflate")) {
                            if (z) {
                                z4 = true;
                            }
                            i4 = i5;
                            while (i4 < h3) {
                                int g2 = AbstractC1013Js2.g(h2, c, i4, h3);
                                int g3 = AbstractC1013Js2.g(h2, '=', i4, g2);
                                String z6 = AbstractC1013Js2.z(i4, h2, g3);
                                if (g3 < g2) {
                                    String z7 = AbstractC1013Js2.z(g3 + 1, h2, g2);
                                    c0675Gm0 = c0675Gm02;
                                    str = (z7.length() >= 2 && AbstractC1564Pa2.g0(z7, "\"") && AbstractC1564Pa2.D(z7, "\"")) ? z7.substring(1, z7.length() - 1) : z7;
                                } else {
                                    c0675Gm0 = c0675Gm02;
                                    str = null;
                                }
                                i4 = g2 + 1;
                                if (z6.equalsIgnoreCase("client_max_window_bits")) {
                                    if (num != null) {
                                        z4 = true;
                                    }
                                    num = str != null ? AbstractC2292Wa2.k(10, str) : null;
                                    if (num == null) {
                                        c0675Gm02 = c0675Gm0;
                                        c = ';';
                                        z4 = true;
                                    } else {
                                        c0675Gm02 = c0675Gm0;
                                        c = ';';
                                    }
                                } else if (z6.equalsIgnoreCase("client_no_context_takeover")) {
                                    if (z2) {
                                        z4 = true;
                                    }
                                    if (str != null) {
                                        z4 = true;
                                    }
                                    c0675Gm02 = c0675Gm0;
                                    z2 = true;
                                    c = ';';
                                } else {
                                    if (z6.equalsIgnoreCase("server_max_window_bits")) {
                                        if (num2 != null) {
                                            z4 = true;
                                        }
                                        num2 = str != null ? AbstractC2292Wa2.k(10, str) : null;
                                        if (num2 != null) {
                                            c0675Gm02 = c0675Gm0;
                                            c = ';';
                                        }
                                    } else if (z6.equalsIgnoreCase("server_no_context_takeover")) {
                                        if (z3) {
                                            z4 = true;
                                        }
                                        if (str != null) {
                                            z4 = true;
                                        }
                                        c0675Gm02 = c0675Gm0;
                                        c = ';';
                                        z3 = true;
                                    }
                                    c0675Gm02 = c0675Gm0;
                                    c = ';';
                                    z4 = true;
                                }
                            }
                            i = 1;
                            i2 = 0;
                            z = true;
                        } else {
                            i4 = i5;
                            i = 1;
                            i2 = 0;
                            z4 = true;
                        }
                    }
                }
                i3++;
                c0675Gm02 = c0675Gm02;
                i = 1;
                i2 = 0;
            }
            ((C3271cF1) this.O).d = new DB2(z, num, z2, num2, z3, z4);
            if (z4 || num != null || (num2 != null && !new C8704xy0(8, 15, 1).e(num2.intValue()))) {
                C3271cF1 c3271cF1 = (C3271cF1) this.O;
                synchronized (c3271cF1) {
                    c3271cF1.o.clear();
                    c3271cF1.c(1010, "unexpected Sec-WebSocket-Extensions in response header");
                }
            }
            try {
                ((C3271cF1) this.O).e(AbstractC1013Js2.g + " WebSocket " + ((PJ1) this.P).a.f(), ve1);
                C3271cF1 c3271cF12 = (C3271cF1) this.O;
                c3271cF12.a.n(c3271cF12);
                ((C3271cF1) this.O).f();
            } catch (Exception e) {
                ((C3271cF1) this.O).d(e, null);
            }
        } catch (IOException e2) {
            ((C3271cF1) this.O).d(e2, jk1);
            AbstractC1013Js2.d(jk1);
            if (m50 != null) {
                m50.a(true, true, null);
            }
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public int m() {
        return ((InterfaceC7688tu0) this.O).m();
    }

    @Override // defpackage.InterfaceC4197fx
    public EnumC3445cx n() {
        Integer num = (Integer) ((CaptureResult) this.P).get(CaptureResult.CONTROL_AE_STATE);
        EnumC3445cx enumC3445cx = EnumC3445cx.N;
        if (num == null) {
            return enumC3445cx;
        }
        int intValue = num.intValue();
        if (intValue == 0) {
            return EnumC3445cx.O;
        }
        if (intValue != 1) {
            if (intValue == 2) {
                return EnumC3445cx.R;
            }
            if (intValue == 3) {
                return EnumC3445cx.S;
            }
            if (intValue == 4) {
                return EnumC3445cx.Q;
            }
            if (intValue != 5) {
                return enumC3445cx;
            }
        }
        return EnumC3445cx.P;
    }

    @Override // defpackage.InterfaceC4197fx
    public EnumC3946ex o() {
        Integer num = (Integer) ((CaptureResult) this.P).get(CaptureResult.CONTROL_AWB_STATE);
        EnumC3946ex enumC3946ex = EnumC3946ex.N;
        if (num == null) {
            return enumC3946ex;
        }
        int intValue = num.intValue();
        return intValue != 0 ? intValue != 1 ? intValue != 2 ? intValue != 3 ? enumC3946ex : EnumC3946ex.R : EnumC3946ex.Q : EnumC3946ex.P : EnumC3946ex.O;
    }

    @Override // defpackage.InterfaceC7688tu0
    public void p() {
        ((InterfaceC7688tu0) this.O).p();
    }

    @Override // defpackage.InterfaceC7688tu0
    public void q(InterfaceC7438su0 interfaceC7438su0, Executor executor) {
        ((InterfaceC7688tu0) this.O).q(new C0922Iw(3, this, interfaceC7438su0), executor);
    }

    @Override // defpackage.InterfaceC8416wo2
    public String r(short[] sArr) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONArray optJSONArray;
        JSONObject optJSONObject3;
        String optString;
        String obj;
        if (AbstractC2396Xa2.p("") || sArr.length < 8000) {
            return null;
        }
        try {
            String encodeToString = Base64.encodeToString(q13.t(sArr), 2);
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            JSONArray put = new JSONArray().put(new JSONObject().put("text", "Transcribe this background speech verbatim, in the language spoken. Reply with the transcript only, or \"-\" if there is no clear speech."));
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("mime_type", "audio/wav");
            jSONObject4.put("data", encodeToString);
            jSONObject2.put("parts", put.put(jSONObject3.put("inline_data", jSONObject4)));
            jSONObject.put("contents", jSONArray.put(jSONObject2));
            jSONObject.put("generationConfig", new JSONObject().put("maxOutputTokens", 120));
            AbstractC6829qS2 b = C9136zh0.a.b((String) this.O, jSONObject.toString(), "", (C0868Ii1) this.P);
            if (b instanceof C8386wh0) {
                String str = ((C8386wh0) b).a;
                return null;
            }
            if (b instanceof C8636xh0) {
                return null;
            }
            if (!(b instanceof C8886yh0)) {
                throw new RuntimeException();
            }
            int i = ((C8886yh0) b).a;
            if (200 > i || i >= 300) {
                int i2 = ((C8886yh0) b).a;
                return null;
            }
            JSONArray optJSONArray2 = new JSONObject(((C8886yh0) b).b).optJSONArray("candidates");
            if (optJSONArray2 == null || (optJSONObject = optJSONArray2.optJSONObject(0)) == null || (optJSONObject2 = optJSONObject.optJSONObject("content")) == null || (optJSONArray = optJSONObject2.optJSONArray("parts")) == null || (optJSONObject3 = optJSONArray.optJSONObject(0)) == null || (optString = optJSONObject3.optString("text")) == null || (obj = AbstractC1564Pa2.s0(optString).toString()) == null || obj.length() <= 0 || obj.equals("-")) {
                return null;
            }
            return obj;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // defpackage.InterfaceC4197fx
    public int s() {
        Integer num = (Integer) ((CaptureResult) this.P).get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return 1;
        }
        int intValue = num.intValue();
        if (intValue == 0 || intValue == 1) {
            return 2;
        }
        if (intValue != 2) {
            return (intValue == 3 || intValue == 4) ? 4 : 1;
        }
        return 3;
    }

    @Override // defpackage.InterfaceC4197fx
    public CaptureResult t() {
        return (CaptureResult) this.P;
    }

    public String toString() {
        switch (this.N) {
            case TYPE_SINT32_VALUE:
                return "Bounds{lower=" + ((C0095Ax0) this.O) + " upper=" + ((C0095Ax0) this.P) + "}";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.InterfaceC7688tu0
    public int u() {
        return ((InterfaceC7688tu0) this.O).u();
    }

    @Override // defpackage.InterfaceC4197fx
    public EnumC3695dx v() {
        Integer num = (Integer) ((CaptureResult) this.P).get(CaptureResult.CONTROL_AF_STATE);
        EnumC3695dx enumC3695dx = EnumC3695dx.N;
        if (num == null) {
            return enumC3695dx;
        }
        switch (num.intValue()) {
            case 0:
                return EnumC3695dx.O;
            case 1:
            case 3:
                return EnumC3695dx.P;
            case 2:
                return EnumC3695dx.Q;
            case 4:
                return EnumC3695dx.S;
            case 5:
                return EnumC3695dx.T;
            case 6:
                return EnumC3695dx.R;
            default:
                return enumC3695dx;
        }
    }

    @Override // defpackage.InterfaceC8416wo2
    public boolean w() {
        return true;
    }

    @Override // defpackage.InterfaceC7688tu0
    public InterfaceC7188ru0 x() {
        return A(((InterfaceC7688tu0) this.O).x());
    }

    public synchronized void y(C2130Um0 c2130Um0, long j) {
        try {
            B(j);
            ArrayList arrayList = (ArrayList) this.P;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C1818Rm0 c1818Rm0 = (C1818Rm0) it.next();
                    if (TX2.b(c1818Rm0.a, c2130Um0.a()) && j - c1818Rm0.b < 5000) {
                        return;
                    }
                }
            }
            ((ArrayList) this.P).add(new C1818Rm0(j, c2130Um0.a()));
            while (((ArrayList) this.P).size() > 16) {
                ((ArrayList) this.P).remove(0);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public C7700tx0(C6510pB1 c6510pB1, C5885mg2 c5885mg2) {
        this.N = 18;
        this.P = c6510pB1;
        this.O = c5885mg2;
    }

    public C7700tx0(UD0 ud0, I61 i61) {
        this.N = 9;
        this.O = ud0;
        this.P = AbstractC6217o03.g(i61, C7562tO2.d0);
    }

    public C7700tx0(ArrayList arrayList) {
        Set set;
        this.N = 6;
        ArrayList arrayList2 = new ArrayList();
        this.O = arrayList2;
        arrayList2.addAll(arrayList);
        if (arrayList.isEmpty()) {
            set = Collections.emptySet();
        } else {
            HashSet hashSet = new HashSet(((C3191bw) ((InterfaceC4768iD1) arrayList.get(0))).c());
            for (int i = 1; i < arrayList.size(); i++) {
                hashSet.retainAll(((C3191bw) ((InterfaceC4768iD1) arrayList.get(i))).c());
            }
            set = hashSet;
        }
        this.P = set;
    }

    public C7700tx0(int i) {
        this.N = i;
        switch (i) {
            case 8:
                this.O = new ArrayList();
                this.P = new ArrayList();
                return;
            case 12:
                this.P = new float[64];
                return;
            case TYPE_ENUM_VALUE:
                this.O = new LinkedHashMap();
                this.P = new LinkedHashMap();
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return;
            default:
                this.O = "models/gemini-flash-latest";
                C0764Hi1 c0764Hi1 = new C0764Hi1();
                c0764Hi1.a(12L, TimeUnit.SECONDS);
                this.P = new C0868Ii1(c0764Hi1);
                return;
        }
    }

    public C7700tx0(View view) {
        this.N = 0;
        this.O = view;
        this.P = AbstractC3102bZ2.d(new C7450sx0(this, 0));
    }

    public C7700tx0(C4862ib c4862ib) {
        this.N = 11;
        this.O = c4862ib;
    }
}
