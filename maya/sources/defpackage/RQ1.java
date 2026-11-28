package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* loaded from: classes.dex */
public final class RQ1 {
    public static final RQ1 a = new Object();
    public static final M92 b;
    public static final M92 c;
    public static final C4625he1 d;
    public static final C0021Ae2 e;

    /* JADX WARN: Type inference failed for: r0v0, types: [RQ1, java.lang.Object] */
    static {
        M92 b2 = AbstractC8066vP2.b(KQ1.b);
        b = b2;
        c = b2;
        d = SN2.a();
        e = new C0021Ae2(FL1.T);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0176  */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object, tQ] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List b(SU1 su1, String str, int i) {
        boolean z;
        C7567tQ c7567tQ;
        boolean z2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        SU1 su12 = su1;
        int i7 = 1;
        Set set = ZQ1.a;
        ArrayList i8 = ZQ1.i(str, su12.g);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        Iterator it = i8.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (hashSet.add((String) ((C1727Qp1) next).N)) {
                arrayList.add(next);
            }
        }
        int i9 = 0;
        float[] fArr = null;
        if (arrayList.isEmpty()) {
            c7567tQ = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (!SU1.h.contains(((C1727Qp1) next2).N)) {
                    arrayList2.add(next2);
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
            List l0 = SK.l0(arrayList, 8);
            String R = l0.size() >= 2 ? SK.R(l0, "", null, null, C3315cQ1.s0, 30) : null;
            String R2 = l0.size() >= 2 ? SK.R(l0, "", null, null, RU1.P, 30) : null;
            ArrayList arrayList3 = new ArrayList(UK.t(l0, 10));
            Iterator it3 = l0.iterator();
            while (it3.hasNext()) {
                arrayList3.add((String) ((C1727Qp1) it3.next()).N);
            }
            ArrayList arrayList4 = new ArrayList(UK.t(l0, 10));
            Iterator it4 = l0.iterator();
            while (it4.hasNext()) {
                arrayList4.add((String) ((C1727Qp1) it4.next()).O);
            }
            Set set2 = ZQ1.a;
            int i10 = 0;
            while (true) {
                if (i10 >= str.length()) {
                    z = false;
                    break;
                }
                if (ZQ1.d(str.charAt(i10))) {
                    z = true;
                    break;
                }
                i10++;
            }
            ?? obj = new Object();
            obj.e = arrayList3;
            obj.b = arrayList4;
            obj.c = R;
            obj.d = R2;
            obj.a = z;
            c7567tQ = obj;
        }
        if (c7567tQ == null) {
            return H30.N;
        }
        List list = (List) c7567tQ.e;
        int size = list.size();
        float[][] fArr2 = new float[size];
        int i11 = 0;
        while (true) {
            z2 = c7567tQ.a;
            if (i11 >= size) {
                break;
            }
            fArr2[i11] = su12.b((String) list.get(i11), (String) ((List) c7567tQ.b).get(i11), z2);
            i11++;
        }
        String str2 = (String) c7567tQ.c;
        if (str2 != null) {
            String str3 = (String) c7567tQ.d;
            if (str3 == null) {
                str3 = "";
            }
            fArr = su12.b(str2, str3, z2);
        }
        ArrayList arrayList5 = new ArrayList();
        float[] fArr3 = new float[size];
        float[] fArr4 = new float[size];
        String[] strArr = su12.a;
        int length = strArr.length;
        int i12 = 0;
        while (i12 < length) {
            AU1 d2 = GU1.d(strArr[i12]);
            if (d2 != null) {
                int C = AbstractC8195vw.C(d2.l);
                if (C == 0) {
                    i2 = i7;
                    if (i2 == 0) {
                        float f = 0.0f;
                        Arrays.fill(fArr3, i9, size, 0.0f);
                        Arrays.fill(fArr4, i9, size, 0.0f);
                        int[] iArr = su12.f[i12];
                        int length2 = iArr.length;
                        int i13 = i9;
                        float f2 = 0.0f;
                        while (i13 < length2) {
                            PU1 pu1 = su12.e[iArr[i13]];
                            int i14 = i7;
                            int i15 = 0;
                            boolean z3 = false;
                            float f3 = 0.0f;
                            while (i15 < size) {
                                float a2 = SU1.a(fArr2[i15], pu1);
                                if (a2 >= 0.5f) {
                                    f3 += a2;
                                    if (a2 > fArr3[i15]) {
                                        fArr3[i15] = a2;
                                    }
                                    i5 = length;
                                    float f4 = a2 * pu1.c;
                                    if (f4 > fArr4[i15]) {
                                        fArr4[i15] = f4;
                                    }
                                    if (i15 == 0) {
                                        int[] iArr2 = pu1.a;
                                        if (!(iArr2.length == 0)) {
                                            if (fArr2[0][iArr2[0]] >= 0.5f) {
                                                i6 = 1;
                                                z3 = true;
                                                i15 += i6;
                                                length = i5;
                                            }
                                        }
                                    }
                                } else {
                                    i5 = length;
                                    i14 = 0;
                                }
                                i6 = 1;
                                i15 += i6;
                                length = i5;
                            }
                            int i16 = length;
                            if (i14 != 0) {
                                float f5 = pu1.c;
                                float f6 = (f3 / size) * f5;
                                if (pu1.a.length == size) {
                                    f6 = (0.05f * f5) + f6;
                                }
                                if (z3) {
                                    f6 = (f5 * 0.03f) + f6;
                                }
                                if (f6 > f) {
                                    f = f6;
                                }
                            }
                            if (fArr != null) {
                                float a3 = SU1.a(fArr, pu1);
                                if (a3 >= 0.5f) {
                                    float f7 = a3 * pu1.c;
                                    if (f7 > f2) {
                                        f2 = f7;
                                    }
                                }
                            }
                            i13++;
                            i7 = 1;
                            i9 = 0;
                            length = i16;
                            su12 = su1;
                        }
                        int i17 = i7;
                        i3 = length;
                        int i18 = i9;
                        int i19 = i18;
                        float f8 = 0.0f;
                        while (i18 < size) {
                            if (fArr3[i18] >= 0.5f) {
                                i19 += i17;
                                f8 += fArr4[i18];
                            }
                            i18 += i17;
                        }
                        float f9 = 0.0f;
                        if (i19 != 0 || f2 != 0.0f) {
                            float f10 = i19;
                            float f11 = f10 / size;
                            if (i19 == 0) {
                                i4 = i12;
                            } else {
                                float f12 = f8 / f10;
                                i4 = i12;
                                f9 = ((float) Math.pow(f11, 1.0f)) * f12;
                            }
                            float max = Math.max(Math.max(f9, f), 0.98f * f2);
                            if (max >= 0.4f) {
                                arrayList5.add(new OU1(strArr[i4], max));
                            }
                            i12 = i4 + 1;
                            i7 = 1;
                            length = i3;
                            i9 = 0;
                            su12 = su1;
                        }
                    } else {
                        i3 = length;
                    }
                    i4 = i12;
                    i12 = i4 + 1;
                    i7 = 1;
                    length = i3;
                    i9 = 0;
                    su12 = su1;
                } else if (C != i7) {
                    throw new RuntimeException();
                }
            }
            i2 = i9;
            if (i2 == 0) {
            }
            i4 = i12;
            i12 = i4 + 1;
            i7 = 1;
            length = i3;
            i9 = 0;
            su12 = su1;
        }
        List l02 = SK.l0(SK.k0(SK.v0(arrayList5), new C6324oR1(new C8403wl1(25), i7)), i);
        ArrayList arrayList6 = new ArrayList(UK.t(l02, 10));
        Iterator it5 = l02.iterator();
        while (it5.hasNext()) {
            arrayList6.add((OU1) ((C8946yw0) it5.next()).b);
        }
        return arrayList6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0061 A[Catch: all -> 0x0064, TryCatch #1 {all -> 0x0064, blocks: (B:36:0x009b, B:38:0x009f, B:41:0x00b1, B:42:0x00ce, B:43:0x00cf, B:44:0x00d7, B:21:0x0059, B:23:0x0061, B:25:0x0069, B:26:0x006c, B:12:0x002d, B:13:0x0088, B:27:0x0074), top: B:7:0x0023, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0069 A[Catch: all -> 0x0064, TryCatch #1 {all -> 0x0064, blocks: (B:36:0x009b, B:38:0x009f, B:41:0x00b1, B:42:0x00ce, B:43:0x00cf, B:44:0x00d7, B:21:0x0059, B:23:0x0061, B:25:0x0069, B:26:0x006c, B:12:0x002d, B:13:0x0088, B:27:0x0074), top: B:7:0x0023, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006c A[Catch: all -> 0x0064, TRY_LEAVE, TryCatch #1 {all -> 0x0064, blocks: (B:36:0x009b, B:38:0x009f, B:41:0x00b1, B:42:0x00ce, B:43:0x00cf, B:44:0x00d7, B:21:0x0059, B:23:0x0061, B:25:0x0069, B:26:0x006c, B:12:0x002d, B:13:0x0088, B:27:0x0074), top: B:7:0x0023, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r8v0, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, CS cs) {
        OQ1 oq1;
        int i;
        M92 m92;
        Context context2;
        C4625he1 c4625he1;
        MQ1 mq1;
        SU1 su1;
        C4625he1 c4625he12;
        try {
            try {
                if (cs instanceof OQ1) {
                    oq1 = (OQ1) cs;
                    int i2 = oq1.U;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        oq1.U = i2 - Integer.MIN_VALUE;
                        Object obj = oq1.S;
                        EnumC7579tT enumC7579tT = EnumC7579tT.N;
                        i = oq1.U;
                        m92 = b;
                        if (i != 0) {
                            LX2.c(obj);
                            oq1.Q = context;
                            C4625he1 c4625he13 = d;
                            oq1.R = c4625he13;
                            oq1.U = 1;
                            if (c4625he13.d(oq1, null) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            context2 = context;
                            c4625he1 = c4625he13;
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                InterfaceC3872ee1 interfaceC3872ee1 = (InterfaceC3872ee1) oq1.Q;
                                LX2.c(obj);
                                context = interfaceC3872ee1;
                                su1 = (SU1) obj;
                                MQ1 mq12 = new MQ1(su1);
                                m92.getClass();
                                m92.j(null, mq12);
                                c4625he12 = context;
                                c4625he12.f(null);
                                return su1;
                            }
                            C4625he1 c4625he14 = oq1.R;
                            context2 = (Context) oq1.Q;
                            LX2.c(obj);
                            c4625he1 = c4625he14;
                        }
                        Object value = m92.getValue();
                        mq1 = !(value instanceof MQ1) ? (MQ1) value : null;
                        if (mq1 == null) {
                            su1 = mq1.a;
                            c4625he12 = c4625he1;
                            c4625he12.f(null);
                            return su1;
                        }
                        KQ1 kq1 = KQ1.a;
                        m92.getClass();
                        m92.j(null, kq1);
                        RV rv = AbstractC7349sY.a;
                        PQ1 pq1 = new PQ1(context2, null);
                        oq1.Q = c4625he1;
                        oq1.R = null;
                        oq1.U = 2;
                        obj = KX2.h(rv, pq1, oq1);
                        context = c4625he1;
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                        su1 = (SU1) obj;
                        MQ1 mq122 = new MQ1(su1);
                        m92.getClass();
                        m92.j(null, mq122);
                        c4625he12 = context;
                        c4625he12.f(null);
                        return su1;
                    }
                }
                if (i != 0) {
                }
                Object value2 = m92.getValue();
                if (!(value2 instanceof MQ1)) {
                }
                if (mq1 == null) {
                }
            } catch (Throwable th) {
                if (th instanceof CancellationException) {
                    KQ1 kq12 = KQ1.b;
                    m92.getClass();
                    m92.j(null, kq12);
                    throw th;
                }
                String simpleName = th.getClass().getSimpleName();
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                LQ1 lq1 = new LQ1(simpleName + ": " + message);
                m92.getClass();
                m92.j(null, lq1);
                throw th;
            }
        } catch (Throwable th2) {
            ((C4625he1) context).f(null);
            throw th2;
        }
        oq1 = new OQ1(this, cs);
        Object obj2 = oq1.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = oq1.U;
        m92 = b;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|23|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, CS cs) {
        QQ1 qq1;
        int i;
        if (cs instanceof QQ1) {
            qq1 = (QQ1) cs;
            int i2 = qq1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qq1.S = i2 - Integer.MIN_VALUE;
                Object obj = qq1.Q;
                Object obj2 = EnumC7579tT.N;
                i = qq1.S;
                if (i != 0) {
                    LX2.c(obj);
                    qq1.S = 1;
                    obj = a(context, qq1);
                    if (obj == obj2) {
                        return obj2;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            }
        }
        qq1 = new QQ1(this, cs);
        Object obj3 = qq1.Q;
        Object obj22 = EnumC7579tT.N;
        i = qq1.S;
        if (i != 0) {
        }
        return C0589Fq2.a;
    }
}
