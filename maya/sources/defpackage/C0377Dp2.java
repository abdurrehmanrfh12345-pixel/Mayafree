package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: Dp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0377Dp2 {
    public final double[] a;
    public final HashMap b;
    public final int c;
    public final double d;

    public C0377Dp2(ArrayList arrayList) {
        int size = arrayList.size();
        double[] dArr = new double[size];
        for (int i = 0; i < size; i++) {
            dArr[i] = ((Number) ((C1727Qp1) arrayList.get(i)).O).doubleValue();
        }
        this.a = dArr;
        this.b = new HashMap(arrayList.size() * 2);
        int size2 = arrayList.size();
        int i2 = 1;
        double d = Double.MAX_VALUE;
        for (int i3 = 4; i3 < size2; i3++) {
            String str = (String) ((C1727Qp1) arrayList.get(i3)).N;
            this.b.put(str, Integer.valueOf(i3));
            i2 = str.length() > i2 ? str.length() : i2;
            if (((Number) ((C1727Qp1) arrayList.get(i3)).O).doubleValue() < d) {
                d = ((Number) ((C1727Qp1) arrayList.get(i3)).O).doubleValue();
            }
        }
        this.c = i2;
        this.d = d - 10.0d;
    }

    public final int[] a(String str) {
        String R;
        byte type;
        Integer num;
        Integer num2;
        StringBuilder sb = new StringBuilder(str.length());
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (charAt == 8203 || charAt == 8204 || charAt == 8205) {
                charAt = ' ';
            }
            sb.append(charAt);
        }
        C6836qU1 c6836qU1 = AbstractC0273Cp2.a;
        String sb2 = sb.toString();
        if (sb2.length() == 0) {
            R = "";
        } else {
            String normalize = Normalizer.normalize(sb2, Normalizer.Form.NFC);
            StringBuilder sb3 = new StringBuilder(normalize.length());
            int i2 = 0;
            while (i2 < normalize.length()) {
                int codePointAt = normalize.codePointAt(i2);
                i2 += Character.charCount(codePointAt);
                if (65 <= codePointAt && codePointAt < 91) {
                    sb3.append((char) (codePointAt + 32));
                } else if (codePointAt != 39 && codePointAt != 8217) {
                    if (AbstractC0273Cp2.a.N.containsKey(Integer.valueOf(codePointAt)) || (type = (byte) Character.getType(codePointAt)) == 23 || type == 20 || type == 21 || type == 22 || type == 29 || type == 30 || type == 24) {
                        sb3.append(' ');
                    } else {
                        sb3.appendCodePoint(codePointAt);
                    }
                }
            }
            List d0 = AbstractC1564Pa2.d0(sb3, new char[]{' '}, 0, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj : d0) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            R = SK.R(arrayList, " ", null, null, null, 62);
        }
        String normalize2 = Normalizer.normalize(R, Normalizer.Form.NFKC);
        String concat = normalize2.length() != 0 ? "▁".concat(normalize2.replace(' ', (char) 9601)) : "";
        if (concat.length() == 0) {
            return new int[0];
        }
        int[] array = concat.codePoints().toArray();
        int length2 = array.length;
        int i3 = length2 + 1;
        double[] dArr = new double[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            dArr[i4] = Double.NEGATIVE_INFINITY;
        }
        int[] iArr = new int[i3];
        int[] iArr2 = new int[i3];
        for (int i5 = 0; i5 < i3; i5++) {
            iArr2[i5] = -1;
        }
        dArr[0] = 0.0d;
        if (1 <= length2) {
            int i6 = 1;
            while (true) {
                for (int min = Math.min(this.c, i6); min >= 1; min--) {
                    int i7 = i6 - min;
                    if (dArr[i7] != Double.NEGATIVE_INFINITY && (num2 = (Integer) this.b.get(new String(array, i7, min))) != null) {
                        double d = dArr[i7] + this.a[num2.intValue()];
                        if (d > dArr[i6]) {
                            dArr[i6] = d;
                            iArr[i6] = i7;
                            iArr2[i6] = num2.intValue();
                        }
                    }
                }
                if (dArr[i6] == Double.NEGATIVE_INFINITY) {
                    int i8 = i6 - 1;
                    dArr[i6] = dArr[i8] + this.d;
                    iArr[i6] = i8;
                    iArr2[i6] = 3;
                }
                if (i6 == length2) {
                    break;
                }
                i6++;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        while (length2 > 0) {
            arrayList2.add(Integer.valueOf(iArr2[length2]));
            length2 = iArr[length2];
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size = arrayList2.size() - 1;
        if (size >= 0) {
            while (true) {
                int i9 = size - 1;
                int intValue = ((Number) arrayList2.get(size)).intValue();
                if (intValue != 3 || !(!arrayList3.isEmpty()) || (num = (Integer) AbstractC6454oy.d(arrayList3, 1)) == null || num.intValue() != 3) {
                    arrayList3.add(Integer.valueOf(intValue));
                }
                if (i9 < 0) {
                    break;
                }
                size = i9;
            }
        }
        return SK.p0(arrayList3);
    }
}
