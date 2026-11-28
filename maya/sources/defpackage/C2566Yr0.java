package defpackage;

import android.content.Context;
import android.content.Intent;
import com.getmaya.android.applock.voice.OwnerFingerprintActivity;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* renamed from: Yr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2566Yr0 implements E72, InterfaceC8133vg1, InterfaceC8920yp2, TD1, InterfaceC4551hM, InterfaceC4221g20 {
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r12[r13] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        if (r12[r13] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x008e, code lost:
    
        if (r12[r13] <= (-65)) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A(int i, byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        if (i != 0) {
            if (i2 >= i3) {
                return i;
            }
            byte b = (byte) i;
            if (b < -32) {
                if (b >= -62) {
                    i5 = i2 + 1;
                }
                return -1;
            }
            int i6 = ~(i >> 8);
            if (b < -16) {
                byte b2 = (byte) i6;
                if (b2 == 0) {
                    int i7 = i2 + 1;
                    byte b3 = bArr[i2];
                    if (i7 >= i3) {
                        return VP2.e(b, b3);
                    }
                    i2 = i7;
                    b2 = b3;
                }
                if (b2 <= -65 && ((b != -32 || b2 >= -96) && (b != -19 || b2 < -96))) {
                    i5 = i2 + 1;
                }
                return -1;
            }
            byte b4 = (byte) i6;
            if (b4 == 0) {
                int i8 = i2 + 1;
                b4 = bArr[i2];
                if (i8 >= i3) {
                    return VP2.e(b, b4);
                }
                i2 = i8;
                i4 = 0;
            } else {
                i4 = i >> 16;
            }
            if (i4 == 0) {
                int i9 = i2 + 1;
                byte b5 = bArr[i2];
                if (i9 >= i3) {
                    C2566Yr0 c2566Yr0 = VP2.a;
                    if (b > -12 || b4 > -65 || b5 > -65) {
                        return -1;
                    }
                    return ((b4 << 8) ^ b) ^ (b5 << 16);
                }
                i2 = i9;
                i4 = b5;
            }
            if (b4 <= -65) {
                if ((((b4 + 112) + (b << 28)) >> 30) == 0 && i4 <= -65) {
                    i5 = i2 + 1;
                }
            }
            return -1;
            i2 = i5;
        }
        while (i2 < i3 && bArr[i2] >= 0) {
            i2++;
        }
        if (i2 >= i3) {
            return 0;
        }
        while (i2 < i3) {
            int i10 = i2 + 1;
            byte b6 = bArr[i2];
            if (b6 < 0) {
                if (b6 < -32) {
                    if (i10 >= i3) {
                        return b6;
                    }
                    if (b6 >= -62) {
                        i2 += 2;
                        if (bArr[i10] > -65) {
                        }
                    }
                    return -1;
                }
                if (b6 < -16) {
                    if (i10 >= i3 - 1) {
                        return VP2.a(bArr, i10, i3);
                    }
                    int i11 = i2 + 2;
                    byte b7 = bArr[i10];
                    if (b7 <= -65 && ((b6 != -32 || b7 >= -96) && (b6 != -19 || b7 < -96))) {
                        i2 += 3;
                        if (bArr[i11] > -65) {
                        }
                    }
                    return -1;
                }
                if (i10 >= i3 - 2) {
                    return VP2.a(bArr, i10, i3);
                }
                int i12 = i2 + 2;
                byte b8 = bArr[i10];
                if (b8 <= -65) {
                    if ((((b8 + 112) + (b6 << 28)) >> 30) == 0) {
                        int i13 = i2 + 3;
                        if (bArr[i12] <= -65) {
                            i2 += 4;
                            if (bArr[i13] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i2 = i10;
        }
        return 0;
    }

    public static final long m(long j) {
        return (System.nanoTime() - j) / 1000000;
    }

    public static ArrayList n(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((OD1) obj) != OD1.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((OD1) it.next()).N);
        }
        return arrayList2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Ss, java.lang.Object] */
    public static byte[] p(List list) {
        ?? obj = new Object();
        Iterator it = n(list).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            obj.f0(str.length());
            obj.u0(0, str, str.length());
        }
        return obj.G(obj.O);
    }

    public static QO1 q(Context context, String str) {
        byte[] bArr;
        ByteBuffer order;
        byte[] bArr2;
        H72 h72 = I72.g;
        if (AbstractC2396Xa2.p(str)) {
            str = I72.h.a();
        }
        O72 k = H72.k(str);
        QO1 qo1 = null;
        if (k == null) {
            return null;
        }
        synchronized (QO1.d) {
            QO1 qo12 = (QO1) QO1.f.get(k.a());
            if (qo12 != null) {
                return qo12;
            }
            if (QO1.g.contains(k.a())) {
                return null;
            }
            try {
                C0979Jk0 c0979Jk0 = C0979Jk0.a;
                File file = new File(C0979Jk0.k(context, k.a()), "cohort.bin");
                if (file.isFile() && C0979Jk0.j(context, k.a())) {
                    bArr = AbstractC1250Ma0.i(file);
                } else {
                    try {
                        InputStream open = context.getAssets().open(k.b);
                        try {
                            byte[] g = TX2.g(open);
                            PZ2.s(open, null);
                            bArr = g;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                PZ2.s(open, th);
                                throw th2;
                            }
                        }
                    } catch (FileNotFoundException unused) {
                        k.a();
                        return null;
                    }
                }
                order = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                bArr2 = new byte[8];
                order.get(bArr2);
            } catch (Throwable unused2) {
                k.a();
                QO1.g.add(k.a());
            }
            if (!new String(bArr2, GC.a).equals("MAYACOH1")) {
                throw new IllegalArgumentException("bad cohort magic".toString());
            }
            int i = order.getInt();
            int i2 = order.getInt();
            if (1 > i || i >= 100001 || 1 > i2 || i2 >= 4097) {
                throw new IllegalArgumentException(("bad cohort shape " + i + " x " + i2).toString());
            }
            float[][] fArr = new float[i];
            for (int i3 = 0; i3 < i; i3++) {
                fArr[i3] = new float[i2];
            }
            for (int i4 = 0; i4 < i; i4++) {
                float[] fArr2 = fArr[i4];
                for (int i5 = 0; i5 < i2; i5++) {
                    fArr2[i5] = order.getFloat();
                }
                float f = 0.0f;
                for (float f2 : fArr2) {
                    f += f2 * f2;
                }
                float sqrt = (float) Math.sqrt(f);
                if (sqrt > 1.0E-9f) {
                    int length = fArr2.length;
                    for (int i6 = 0; i6 < length; i6++) {
                        fArr2[i6] = fArr2[i6] / sqrt;
                    }
                }
            }
            k.a();
            QO1 qo13 = new QO1(fArr, k.c, k.d);
            QO1.f.put(k.a(), qo13);
            qo1 = qo13;
            return qo1;
        }
    }

    public static boolean u() {
        return "Dalvik".equals(System.getProperty("java.vm.name"));
    }

    public static boolean w(JSONObject jSONObject) {
        return TX2.b(jSONObject.optString("error"), "update_required") || AbstractC1564Pa2.x(jSONObject.optString("reason"), "purana version", true);
    }

    public static EnumC8867yc1 x(String str) {
        EnumC8867yc1 enumC8867yc1;
        EnumC8867yc1[] values = EnumC8867yc1.values();
        int length = values.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                enumC8867yc1 = null;
                break;
            }
            enumC8867yc1 = values[i];
            if (TX2.b(enumC8867yc1.N, str)) {
                break;
            }
            i++;
        }
        return enumC8867yc1 == null ? EnumC8867yc1.R : enumC8867yc1;
    }

    public static NB1 y(String str) {
        Object obj;
        C2980b50 c2980b50 = NB1.T;
        C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
        while (true) {
            if (!j.hasNext()) {
                obj = null;
                break;
            }
            obj = j.next();
            NB1 nb1 = (NB1) obj;
            if (nb1.N.length() > 0 && TX2.b(nb1.N, str)) {
                break;
            }
        }
        NB1 nb12 = (NB1) obj;
        return nb12 == null ? NB1.R : nb12;
    }

    public static EnumC2288Vz2 z(String str) {
        Object obj;
        String obj2;
        C2980b50 c2980b50 = EnumC2288Vz2.U;
        C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
        while (true) {
            obj = null;
            if (!j.hasNext()) {
                break;
            }
            Object next = j.next();
            String str2 = ((EnumC2288Vz2) next).N;
            if (str != null && (obj2 = AbstractC1564Pa2.s0(str).toString()) != null) {
                obj = obj2.toLowerCase(Locale.ROOT);
            }
            if (TX2.b(str2, obj)) {
                obj = next;
                break;
            }
        }
        return (EnumC2288Vz2) obj;
    }

    @Override // defpackage.InterfaceC8920yp2
    public boolean a() {
        if (C8170vp2.N.a()) {
            C8170vp2 c8170vp2 = C8170vp2.N;
            if (Integer.valueOf(C8170vp2.b()).intValue() >= 2) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.E72
    public void b() {
    }

    @Override // defpackage.InterfaceC8920yp2
    public C0689Gp2 c() {
        return C8170vp2.N.c();
    }

    @Override // defpackage.E72
    public void close() {
    }

    @Override // defpackage.InterfaceC8133vg1
    public void d(UD0 ud0, long j, C8410wn0 c8410wn0, boolean z, boolean z2) {
        ud0.w(j, c8410wn0, z, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r8v1, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // defpackage.InterfaceC8133vg1
    public boolean e(AbstractC0112Bb1 abstractC0112Bb1) {
        ?? r1 = 0;
        while (true) {
            int i = 0;
            if (abstractC0112Bb1 == 0) {
                return false;
            }
            if (abstractC0112Bb1 instanceof RA1) {
                ((RA1) abstractC0112Bb1).x0();
            } else if ((abstractC0112Bb1.P & 16) != 0 && (abstractC0112Bb1 instanceof AbstractC9091zW)) {
                AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.b0;
                r1 = r1;
                abstractC0112Bb1 = abstractC0112Bb1;
                while (abstractC0112Bb12 != null) {
                    if ((abstractC0112Bb12.P & 16) != 0) {
                        i++;
                        r1 = r1;
                        if (i == 1) {
                            abstractC0112Bb1 = abstractC0112Bb12;
                        } else {
                            if (r1 == 0) {
                                r1 = new C2199Vd1(new AbstractC0112Bb1[16]);
                            }
                            if (abstractC0112Bb1 != 0) {
                                r1.c(abstractC0112Bb1);
                                abstractC0112Bb1 = 0;
                            }
                            r1.c(abstractC0112Bb12);
                        }
                    }
                    abstractC0112Bb12 = abstractC0112Bb12.S;
                    r1 = r1;
                    abstractC0112Bb1 = abstractC0112Bb1;
                }
                if (i == 1) {
                }
            }
            abstractC0112Bb1 = AbstractC4793iJ2.b(r1);
        }
    }

    @Override // defpackage.InterfaceC8133vg1
    public int f() {
        return 16;
    }

    @Override // defpackage.E72
    public void g() {
    }

    @Override // defpackage.TD1
    public Object get() {
        return new C5182js2(0);
    }

    @Override // defpackage.InterfaceC4221g20
    public H10 h(Context context, String str, InterfaceC3970f20 interfaceC3970f20) {
        H10 h10 = new H10();
        int d = interfaceC3970f20.d(context, str, true);
        h10.b = d;
        if (d != 0) {
            h10.c = 1;
        } else {
            int c = interfaceC3970f20.c(context, str);
            h10.a = c;
            if (c != 0) {
                h10.c = -1;
            }
        }
        return h10;
    }

    @Override // defpackage.InterfaceC4551hM
    public Object i(OK1 ok1) {
        return new C0940Ja1();
    }

    @Override // defpackage.E72
    public Object j(String str, CS cs) {
        return new C4366gc1("ultra: no notes, open register");
    }

    @Override // defpackage.InterfaceC8133vg1
    public boolean k(UD0 ud0) {
        return true;
    }

    @Override // defpackage.InterfaceC8920yp2
    public void l(List list, String str, InterfaceC0959Jf0 interfaceC0959Jf0) {
        if (a()) {
            C8170vp2.N.l(list, str, interfaceC0959Jf0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00e9 A[Catch: all -> 0x0036, TryCatch #1 {all -> 0x0036, blocks: (B:12:0x0031, B:13:0x00e5, B:15:0x00e9, B:17:0x00ed, B:19:0x00f5, B:20:0x00ff), top: B:11:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Enum o(Context context, long j, CS cs) {
        C2243Vo1 c2243Vo1;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        ML ml;
        ML ml2;
        Object rk1;
        long j2;
        ML ml3;
        C2566Yr0 c2566Yr0;
        ML ml4;
        EnumC2555Yo1 enumC2555Yo1;
        OwnerFingerprintActivity ownerFingerprintActivity;
        if (cs instanceof C2243Vo1) {
            c2243Vo1 = (C2243Vo1) cs;
            int i2 = c2243Vo1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2243Vo1.W = i2 - Integer.MIN_VALUE;
                obj = c2243Vo1.U;
                enumC7579tT = EnumC7579tT.N;
                i = c2243Vo1.W;
                EnumC2555Yo1 enumC2555Yo12 = EnumC2555Yo1.NOT_SHOWN;
                if (i != 0) {
                    LX2.c(obj);
                    NL a = AbstractC6717q03.a();
                    NL a2 = AbstractC6717q03.a();
                    OwnerFingerprintActivity.P = a;
                    OwnerFingerprintActivity.Q = a2;
                    try {
                        try {
                            context.startActivity(new Intent(context, (Class<?>) OwnerFingerprintActivity.class).addFlags(268435456).addFlags(65536).addFlags(8388608));
                            rk1 = C0589Fq2.a;
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        if (!(!(rk1 instanceof RK1))) {
                            if (OwnerFingerprintActivity.P == a) {
                                OwnerFingerprintActivity.P = null;
                            }
                            if (OwnerFingerprintActivity.Q == a2) {
                                OwnerFingerprintActivity.Q = null;
                            }
                            return enumC2555Yo12;
                        }
                        C2347Wo1 c2347Wo1 = new C2347Wo1(a2, null);
                        c2243Vo1.Q = this;
                        c2243Vo1.R = a;
                        c2243Vo1.S = a2;
                        j2 = j;
                        c2243Vo1.T = j2;
                        c2243Vo1.W = 1;
                        Object e = AbstractC6067nP2.e(3000L, c2347Wo1, c2243Vo1);
                        if (e == enumC7579tT) {
                            return enumC7579tT;
                        }
                        ml3 = a;
                        obj = e;
                        c2566Yr0 = this;
                        ml4 = a2;
                    } catch (Throwable th2) {
                        th = th2;
                        ml = a;
                        ml2 = a2;
                        if (OwnerFingerprintActivity.P == ml) {
                        }
                        if (OwnerFingerprintActivity.Q == ml2) {
                        }
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ml2 = c2243Vo1.S;
                        ml = c2243Vo1.R;
                        try {
                            LX2.c(obj);
                            enumC2555Yo1 = (EnumC2555Yo1) obj;
                            if (enumC2555Yo1 == null) {
                                WeakReference weakReference = OwnerFingerprintActivity.R;
                                if (weakReference != null && (ownerFingerprintActivity = (OwnerFingerprintActivity) weakReference.get()) != null) {
                                    ownerFingerprintActivity.runOnUiThread(new Q9(ownerFingerprintActivity, 29));
                                }
                                enumC2555Yo1 = EnumC2555Yo1.TIMEOUT;
                            }
                            if (OwnerFingerprintActivity.P == ml) {
                                OwnerFingerprintActivity.P = null;
                            }
                            if (OwnerFingerprintActivity.Q == ml2) {
                                OwnerFingerprintActivity.Q = null;
                            }
                            return enumC2555Yo1;
                        } catch (Throwable th3) {
                            th = th3;
                            if (OwnerFingerprintActivity.P == ml) {
                                OwnerFingerprintActivity.P = null;
                            }
                            if (OwnerFingerprintActivity.Q == ml2) {
                                OwnerFingerprintActivity.Q = null;
                            }
                            throw th;
                        }
                    }
                    j2 = c2243Vo1.T;
                    ml4 = c2243Vo1.S;
                    ml3 = c2243Vo1.R;
                    c2566Yr0 = c2243Vo1.Q;
                    try {
                        LX2.c(obj);
                        ml4 = ml4;
                    } catch (Throwable th4) {
                        th = th4;
                        ml2 = ml4;
                        ml = ml3;
                        if (OwnerFingerprintActivity.P == ml) {
                        }
                        if (OwnerFingerprintActivity.Q == ml2) {
                        }
                        throw th;
                    }
                }
                if (obj != null && !((C5004jA0) ml3).d0()) {
                    if (OwnerFingerprintActivity.P == ml3) {
                        OwnerFingerprintActivity.P = null;
                    }
                    if (OwnerFingerprintActivity.Q == ml4) {
                        OwnerFingerprintActivity.Q = null;
                    }
                    return enumC2555Yo12;
                }
                C2451Xo1 c2451Xo1 = new C2451Xo1(ml3, null);
                c2243Vo1.Q = c2566Yr0;
                c2243Vo1.R = ml3;
                c2243Vo1.S = ml4;
                c2243Vo1.W = 2;
                obj = AbstractC6067nP2.e(j2, c2451Xo1, c2243Vo1);
                if (obj != enumC7579tT) {
                    return enumC7579tT;
                }
                ml2 = ml4;
                ml = ml3;
                enumC2555Yo1 = (EnumC2555Yo1) obj;
                if (enumC2555Yo1 == null) {
                }
                if (OwnerFingerprintActivity.P == ml) {
                }
                if (OwnerFingerprintActivity.Q == ml2) {
                }
                return enumC2555Yo1;
            }
        }
        c2243Vo1 = new C2243Vo1(this, cs);
        obj = c2243Vo1.U;
        enumC7579tT = EnumC7579tT.N;
        i = c2243Vo1.W;
        EnumC2555Yo1 enumC2555Yo122 = EnumC2555Yo1.NOT_SHOWN;
        if (i != 0) {
        }
        if (obj != null) {
        }
        C2451Xo1 c2451Xo12 = new C2451Xo1(ml3, null);
        c2243Vo1.Q = c2566Yr0;
        c2243Vo1.R = ml3;
        c2243Vo1.S = ml4;
        c2243Vo1.W = 2;
        obj = AbstractC6067nP2.e(j2, c2451Xo12, c2243Vo1);
        if (obj != enumC7579tT) {
        }
    }

    public C4536hI0 r(Context context) {
        C4536hI0 c4536hI0 = C4536hI0.z;
        if (c4536hI0 == null) {
            synchronized (this) {
                c4536hI0 = C4536hI0.z;
                if (c4536hI0 == null) {
                    c4536hI0 = new C4536hI0(context.getApplicationContext());
                    C4536hI0.z = c4536hI0;
                }
            }
        }
        return c4536hI0;
    }

    public C3737e62 s(Context context) {
        C3737e62 c3737e62 = C3737e62.c;
        if (c3737e62 == null) {
            synchronized (this) {
                c3737e62 = C3737e62.c;
                if (c3737e62 == null) {
                    c3737e62 = new C3737e62(context);
                    C3737e62.c = c3737e62;
                }
            }
        }
        return c3737e62;
    }

    public int t(Object obj) {
        return ((C3871ee0) obj).c;
    }

    public boolean v(Object obj) {
        return ((C3871ee0) obj).d;
    }
}
