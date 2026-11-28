package defpackage;

import androidx.security.crypto.MasterKey;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: ts0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7680ts0 {
    public F82 A;
    public final C4181ft B;
    public final C4429gs0 C;
    public final HashMap D;
    public volatile InterfaceC0543Ff0 E;
    public final File a;
    public final InterfaceC8613xb1 b;
    public final InterfaceC0439Ef0 c;
    public final InterfaceC0543Ff0 d;
    public final InterfaceC7329sT e;
    public final AbstractC5830mT f;
    public final long g;
    public final long h;
    public final long i;
    public final C4625he1 j;
    public final LinkedHashMap k;
    public final C4921iq l;
    public C0497Et2 m;
    public String n;
    public final LinkedHashSet o;
    public final HashMap p;
    public boolean q;
    public long r;
    public volatile int s;
    public volatile int t;
    public final Object u;
    public volatile InterfaceC9186zt2 v;
    public F82 w;
    public F82 x;
    public String y;
    public final Object z;

    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.LinkedHashMap, gs0] */
    public C7680ts0(File file, InterfaceC8613xb1 interfaceC8613xb1, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0543Ff0 interfaceC0543Ff0, AS as, int i) {
        LV lv = AbstractC7349sY.b;
        long j = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 400L : 0L;
        this.a = file;
        this.b = interfaceC8613xb1;
        this.c = interfaceC0439Ef0;
        this.d = interfaceC0543Ff0;
        this.e = as;
        this.f = lv;
        this.g = 600000L;
        this.h = 60000L;
        this.i = j;
        this.j = SN2.a();
        this.k = new LinkedHashMap();
        this.l = new C4921iq();
        this.o = new LinkedHashSet();
        this.p = new HashMap();
        this.u = new Object();
        this.z = new Object();
        this.B = AbstractC5607lZ2.a(-1, 0, 6);
        KX2.d(as, lv, 0, new C2462Xr0(this, null), 2);
        this.C = new LinkedHashMap(16, 0.75f, true);
        this.D = new HashMap();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:99|(4:102|(2:104|(2:106|(9:108|(1:110)|111|112|(1:114)(3:121|(1:123)|124)|115|(1:117)|118|119)(3:125|126|127))(2:129|130))(2:131|132)|120|100)|133|134|135|136|(1:138)|139|(1:143)) */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0028. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x034b A[Catch: all -> 0x030c, TryCatch #5 {all -> 0x030c, blocks: (B:97:0x0239, B:99:0x023d, B:100:0x0241, B:102:0x0247, B:104:0x0272, B:106:0x027a, B:108:0x027f, B:110:0x0288, B:114:0x029e, B:115:0x02cc, B:117:0x02e0, B:118:0x02ea, B:121:0x02a4, B:123:0x02ab, B:126:0x0310, B:127:0x031b, B:144:0x0341, B:145:0x0345, B:147:0x034b, B:149:0x035b, B:150:0x0363, B:153:0x0376, B:159:0x0383), top: B:96:0x0239 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0424 A[Catch: all -> 0x0427, TRY_LEAVE, TryCatch #3 {all -> 0x0427, blocks: (B:13:0x0420, B:15:0x0424), top: B:12:0x0420 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0137 A[Catch: all -> 0x0168, TryCatch #4 {all -> 0x0168, blocks: (B:59:0x0120, B:60:0x0131, B:62:0x0137, B:64:0x0150, B:66:0x0170), top: B:58:0x0120 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x023d A[Catch: all -> 0x030c, TryCatch #5 {all -> 0x030c, blocks: (B:97:0x0239, B:99:0x023d, B:100:0x0241, B:102:0x0247, B:104:0x0272, B:106:0x027a, B:108:0x027f, B:110:0x0288, B:114:0x029e, B:115:0x02cc, B:117:0x02e0, B:118:0x02ea, B:121:0x02a4, B:123:0x02ab, B:126:0x0310, B:127:0x031b, B:144:0x0341, B:145:0x0345, B:147:0x034b, B:149:0x035b, B:150:0x0363, B:153:0x0376, B:159:0x0383), top: B:96:0x0239 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x03c4 -> B:21:0x03c7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C7680ts0 c7680ts0, CS cs) {
        C3176bs0 c3176bs0;
        int i;
        long j;
        int i2;
        int i3;
        C7680ts0 c7680ts02;
        C7680ts0 c7680ts03;
        InterfaceC9186zt2 interfaceC9186zt2;
        C7680ts0 c7680ts04;
        int i4;
        long j2;
        C4625he1 c4625he1;
        ArrayList arrayList;
        ArrayList arrayList2;
        C0497Et2 c0497Et2;
        EnumC7579tT enumC7579tT;
        long j3;
        Iterator it;
        int i5;
        long j4;
        C3176bs0 c3176bs02;
        C7680ts0 c7680ts05;
        FileDescriptor fd;
        EnumC7579tT enumC7579tT2;
        long j5;
        float f;
        InterfaceC3872ee1 interfaceC3872ee1;
        ArrayList arrayList3;
        Iterator it2;
        int i6;
        C3176bs0 c3176bs03;
        Object rk1;
        long j6;
        C7420sp2 c7420sp2;
        C4625he1 c4625he12;
        C4625he1 c4625he13;
        InterfaceC3872ee1 interfaceC3872ee12;
        InterfaceC9186zt2 interfaceC9186zt22;
        F82 f82;
        C0497Et2 c0497Et22;
        C7680ts0 c7680ts06 = c7680ts0;
        c7680ts0.getClass();
        if (cs instanceof C3176bs0) {
            c3176bs0 = (C3176bs0) cs;
            int i7 = c3176bs0.Z;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                c3176bs0.Z = i7 - Integer.MIN_VALUE;
                Object obj = c3176bs0.X;
                EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
                int i8 = 1;
                int i9 = 2;
                Object obj2 = null;
                switch (c3176bs0.Z) {
                    case 0:
                        LX2.c(obj);
                        i = c7680ts06.t;
                        j = 0;
                        i2 = 0;
                        while (c7680ts06.t != 0) {
                            if (((Boolean) c7680ts06.c.a()).booleanValue()) {
                                InterfaceC9186zt2 interfaceC9186zt23 = c7680ts06.v;
                                if (interfaceC9186zt23 == null) {
                                    c7680ts06.l();
                                    synchronized (c7680ts06.u) {
                                        f82 = c7680ts06.w;
                                    }
                                    if (f82 != null) {
                                        c3176bs0.Q = c7680ts06;
                                        c3176bs0.R = c7680ts06;
                                        c3176bs0.U = i2;
                                        c3176bs0.W = j;
                                        c3176bs0.V = i;
                                        c3176bs0.Z = i9;
                                        if (f82.r0(c3176bs0) == enumC7579tT3) {
                                            return enumC7579tT3;
                                        }
                                        c7680ts02 = c7680ts06;
                                        c7680ts03 = c7680ts02;
                                        i3 = i;
                                        i = i3;
                                        c7680ts06 = c7680ts02;
                                        interfaceC9186zt22 = c7680ts06.v;
                                        if (interfaceC9186zt22 == null) {
                                            c3176bs02 = c3176bs0;
                                            c7680ts05 = c7680ts03;
                                            if (i2 > 0) {
                                                InterfaceC0543Ff0 interfaceC0543Ff0 = c7680ts05.d;
                                                int i10 = c7680ts05.t;
                                                StringBuilder p = AbstractC5894mj.p(i, i2, "MEMSEARCH index queued=", " done=", " ms_per_item=");
                                                p.append(j / Math.max(1, i2));
                                                p.append(" pending=");
                                                p.append(i10);
                                                interfaceC0543Ff0.l(p.toString());
                                            }
                                            c4625he13 = c7680ts05.j;
                                            c3176bs02.Q = c7680ts05;
                                            c3176bs02.R = c4625he13;
                                            c3176bs02.S = null;
                                            c3176bs02.T = null;
                                            c3176bs02.Z = 6;
                                            if (c4625he13.d(c3176bs02, null) != enumC7579tT3) {
                                                return enumC7579tT3;
                                            }
                                            interfaceC3872ee12 = c4625he13;
                                            try {
                                                c0497Et22 = c7680ts05.m;
                                                if (c0497Et22 != null) {
                                                    c0497Et22.a();
                                                }
                                            } catch (Throwable unused) {
                                            }
                                            ((C4625he1) interfaceC3872ee12).f(null);
                                            return C0589Fq2.a;
                                        }
                                        C7680ts0 c7680ts07 = c7680ts03;
                                        interfaceC9186zt2 = interfaceC9186zt22;
                                        c7680ts06 = c7680ts07;
                                        c4625he12 = c7680ts06.j;
                                        c3176bs0.Q = c7680ts06;
                                        c3176bs0.R = interfaceC9186zt2;
                                        c3176bs0.S = c4625he12;
                                        c3176bs0.U = i2;
                                        c3176bs0.W = j;
                                        c3176bs0.V = i;
                                        c3176bs0.Z = 3;
                                        if (c4625he12.d(c3176bs0, obj2) != enumC7579tT3) {
                                            return enumC7579tT3;
                                        }
                                        c7680ts04 = c7680ts06;
                                        interfaceC3872ee1 = c4625he12;
                                        try {
                                            List l0 = SK.l0(c7680ts04.o, 8);
                                            arrayList3 = new ArrayList();
                                            it2 = l0.iterator();
                                            while (it2.hasNext()) {
                                                C2670Zr0 c2670Zr0 = (C2670Zr0) c7680ts04.k.get(new Long(((Number) it2.next()).longValue()));
                                                if (c2670Zr0 != null) {
                                                    j6 = j;
                                                    c7420sp2 = new C7420sp2(new Long(c2670Zr0.a), new Long(c2670Zr0.e), c2670Zr0.d);
                                                } else {
                                                    j6 = j;
                                                    c7420sp2 = null;
                                                }
                                                if (c7420sp2 != null) {
                                                    arrayList3.add(c7420sp2);
                                                }
                                                j = j6;
                                            }
                                            long j7 = j;
                                            ((C4625he1) interfaceC3872ee1).f(null);
                                            if (arrayList3.isEmpty()) {
                                                ArrayList arrayList4 = new ArrayList();
                                                ArrayList arrayList5 = new ArrayList();
                                                Iterator it3 = arrayList3.iterator();
                                                j2 = j7;
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        C7420sp2 c7420sp22 = (C7420sp2) it3.next();
                                                        Iterator it4 = it3;
                                                        long longValue = ((Number) c7420sp22.N).longValue();
                                                        i6 = i;
                                                        c3176bs03 = c3176bs0;
                                                        long longValue2 = ((Number) c7420sp22.O).longValue();
                                                        String str = (String) c7420sp22.P;
                                                        if (((Boolean) c7680ts04.c.a()).booleanValue()) {
                                                            long nanoTime = System.nanoTime();
                                                            try {
                                                            } catch (Throwable th) {
                                                                rk1 = new RK1(th);
                                                            }
                                                            rk1 = interfaceC9186zt2.Q(str);
                                                            if (rk1 instanceof RK1) {
                                                                rk1 = null;
                                                            }
                                                            float[] fArr = (float[]) rk1;
                                                            j2 = C2566Yr0.m(nanoTime) + j2;
                                                            if (fArr != null) {
                                                                arrayList4.add(new C7420sp2(new Long(longValue), new Long(longValue2), fArr));
                                                                i2++;
                                                                it3 = it4;
                                                                i = i6;
                                                                j2 = j2;
                                                            } else if (c7680ts04.v == interfaceC9186zt2) {
                                                                arrayList5.add(new Long(longValue));
                                                                it3 = it4;
                                                                i = i6;
                                                            }
                                                            c3176bs0 = c3176bs03;
                                                        }
                                                    } else {
                                                        i6 = i;
                                                        c3176bs03 = c3176bs0;
                                                    }
                                                }
                                                c4625he1 = c7680ts04.j;
                                                c3176bs0 = c3176bs03;
                                                c3176bs0.Q = c7680ts04;
                                                c3176bs0.R = arrayList4;
                                                c3176bs0.S = arrayList5;
                                                c3176bs0.T = c4625he1;
                                                c3176bs0.U = i2;
                                                c3176bs0.W = j2;
                                                int i11 = i6;
                                                c3176bs0.V = i11;
                                                c3176bs0.Z = 4;
                                                if (c4625he1.d(c3176bs0, null) == enumC7579tT3) {
                                                    return enumC7579tT3;
                                                }
                                                i4 = i11;
                                                arrayList2 = arrayList4;
                                                arrayList = arrayList5;
                                                try {
                                                    c0497Et2 = c7680ts04.m;
                                                    if (c0497Et2 == null) {
                                                        Iterator it5 = arrayList2.iterator();
                                                        while (it5.hasNext()) {
                                                            C7420sp2 c7420sp23 = (C7420sp2) it5.next();
                                                            long longValue3 = ((Number) c7420sp23.N).longValue();
                                                            long longValue4 = ((Number) c7420sp23.O).longValue();
                                                            float[] fArr2 = (float[]) c7420sp23.P;
                                                            Iterator it6 = it5;
                                                            C2670Zr0 c2670Zr02 = (C2670Zr0) c7680ts04.k.get(new Long(longValue3));
                                                            if (c2670Zr02 != null) {
                                                                j5 = j2;
                                                                if (c2670Zr02.e == longValue4) {
                                                                    int length = fArr2.length;
                                                                    int i12 = c0497Et2.b;
                                                                    if (length != i12) {
                                                                        throw new IllegalArgumentException("Failed requirement.".toString());
                                                                    }
                                                                    byte[] bArr = new byte[i12];
                                                                    enumC7579tT2 = enumC7579tT3;
                                                                    float f2 = 0.0f;
                                                                    int i13 = 0;
                                                                    for (int length2 = fArr2.length; i13 < length2; length2 = length2) {
                                                                        f2 = Math.max(f2, Math.abs(fArr2[i13]));
                                                                        i13++;
                                                                    }
                                                                    if (f2 == 0.0f) {
                                                                        Arrays.fill(bArr, 0, i12, (byte) 0);
                                                                        f = 0.0f;
                                                                    } else {
                                                                        f = f2 / 127.0f;
                                                                        int i14 = 0;
                                                                        for (int length3 = fArr2.length; i14 < length3; length3 = length3) {
                                                                            bArr[i14] = (byte) BU2.j(Math.rint(fArr2[i14] / f), -127.0d, 127.0d);
                                                                            i14++;
                                                                        }
                                                                    }
                                                                    byte[] d = c0497Et2.d(1, longValue3, longValue4, f, bArr);
                                                                    FileOutputStream fileOutputStream = c0497Et2.m;
                                                                    if (fileOutputStream == null) {
                                                                        fileOutputStream = new FileOutputStream(c0497Et2.a, true);
                                                                        c0497Et2.m = fileOutputStream;
                                                                    }
                                                                    fileOutputStream.write(d);
                                                                    c0497Et2.c(longValue3, longValue4, f, bArr);
                                                                    c7680ts04.o.remove(new Long(longValue3));
                                                                } else {
                                                                    enumC7579tT2 = enumC7579tT3;
                                                                }
                                                            } else {
                                                                enumC7579tT2 = enumC7579tT3;
                                                                j5 = j2;
                                                            }
                                                            it5 = it6;
                                                            j2 = j5;
                                                            enumC7579tT3 = enumC7579tT2;
                                                        }
                                                        enumC7579tT = enumC7579tT3;
                                                        j3 = j2;
                                                        FileOutputStream fileOutputStream2 = c0497Et2.m;
                                                        if (fileOutputStream2 != null) {
                                                            fileOutputStream2.flush();
                                                        }
                                                        FileOutputStream fileOutputStream3 = c0497Et2.m;
                                                        if (fileOutputStream3 != null && (fd = fileOutputStream3.getFD()) != null) {
                                                            fd.sync();
                                                        }
                                                    } else {
                                                        enumC7579tT = enumC7579tT3;
                                                        j3 = j2;
                                                    }
                                                    it = arrayList.iterator();
                                                    while (it.hasNext()) {
                                                        Long l = (Long) it.next();
                                                        Integer num = (Integer) c7680ts04.p.get(l);
                                                        if (num == null) {
                                                            num = new Integer(0);
                                                        }
                                                        int intValue = num.intValue() + 1;
                                                        c7680ts04.p.put(l, new Integer(intValue));
                                                        if (intValue >= 2) {
                                                            c7680ts04.o.remove(l);
                                                            c7680ts04.d.l("MEMSEARCH index item failed twice, left to words");
                                                        }
                                                    }
                                                    i5 = 2;
                                                    c7680ts04.f();
                                                    c4625he1.f(null);
                                                    c7680ts04.n();
                                                    if (arrayList2.isEmpty() || !arrayList.isEmpty()) {
                                                        j4 = c7680ts04.i;
                                                        c3176bs0.Q = c7680ts04;
                                                        c3176bs0.R = null;
                                                        c3176bs0.S = null;
                                                        c3176bs0.T = null;
                                                        c3176bs0.U = i2;
                                                        long j8 = j3;
                                                        c3176bs0.W = j8;
                                                        c3176bs0.V = i4;
                                                        c3176bs0.Z = 5;
                                                        enumC7579tT3 = enumC7579tT;
                                                        if (AbstractC4040fJ2.d(j4, c3176bs0) != enumC7579tT3) {
                                                            return enumC7579tT3;
                                                        }
                                                        i = i4;
                                                        j = j8;
                                                        c7680ts06 = c7680ts04;
                                                        i9 = i5;
                                                        i8 = 1;
                                                        obj2 = null;
                                                        while (c7680ts06.t != 0) {
                                                        }
                                                    } else {
                                                        i = i4;
                                                        c3176bs02 = c3176bs0;
                                                        c7680ts05 = c7680ts04;
                                                        j = j3;
                                                        enumC7579tT3 = enumC7579tT;
                                                        if (i2 > 0) {
                                                        }
                                                        c4625he13 = c7680ts05.j;
                                                        c3176bs02.Q = c7680ts05;
                                                        c3176bs02.R = c4625he13;
                                                        c3176bs02.S = null;
                                                        c3176bs02.T = null;
                                                        c3176bs02.Z = 6;
                                                        if (c4625he13.d(c3176bs02, null) != enumC7579tT3) {
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    c4625he1.f(null);
                                                    throw th2;
                                                }
                                            } else {
                                                c3176bs02 = c3176bs0;
                                                c7680ts05 = c7680ts04;
                                                j = j7;
                                                if (i2 > 0) {
                                                }
                                                c4625he13 = c7680ts05.j;
                                                c3176bs02.Q = c7680ts05;
                                                c3176bs02.R = c4625he13;
                                                c3176bs02.S = null;
                                                c3176bs02.T = null;
                                                c3176bs02.Z = 6;
                                                if (c4625he13.d(c3176bs02, null) != enumC7579tT3) {
                                                }
                                            }
                                        } finally {
                                            ((C4625he1) interfaceC3872ee1).f(null);
                                        }
                                    } else {
                                        c7680ts03 = c7680ts06;
                                        interfaceC9186zt22 = c7680ts06.v;
                                        if (interfaceC9186zt22 == null) {
                                        }
                                    }
                                } else {
                                    interfaceC9186zt2 = interfaceC9186zt23;
                                    c4625he12 = c7680ts06.j;
                                    c3176bs0.Q = c7680ts06;
                                    c3176bs0.R = interfaceC9186zt2;
                                    c3176bs0.S = c4625he12;
                                    c3176bs0.U = i2;
                                    c3176bs0.W = j;
                                    c3176bs0.V = i;
                                    c3176bs0.Z = 3;
                                    if (c4625he12.d(c3176bs0, obj2) != enumC7579tT3) {
                                    }
                                }
                            } else {
                                long j9 = c7680ts06.h;
                                c3176bs0.Q = c7680ts06;
                                c3176bs0.U = i2;
                                c3176bs0.W = j;
                                c3176bs0.V = i;
                                c3176bs0.Z = i8;
                                if (AbstractC4040fJ2.d(j9, c3176bs0) == enumC7579tT3) {
                                    return enumC7579tT3;
                                }
                            }
                        }
                        C3176bs0 c3176bs04 = c3176bs0;
                        c7680ts05 = c7680ts06;
                        c3176bs02 = c3176bs04;
                        if (i2 > 0) {
                        }
                        c4625he13 = c7680ts05.j;
                        c3176bs02.Q = c7680ts05;
                        c3176bs02.R = c4625he13;
                        c3176bs02.S = null;
                        c3176bs02.T = null;
                        c3176bs02.Z = 6;
                        if (c4625he13.d(c3176bs02, null) != enumC7579tT3) {
                        }
                        break;
                    case 1:
                        int i15 = c3176bs0.V;
                        j = c3176bs0.W;
                        i2 = c3176bs0.U;
                        C7680ts0 c7680ts08 = c3176bs0.Q;
                        LX2.c(obj);
                        i = i15;
                        c7680ts06 = c7680ts08;
                        while (c7680ts06.t != 0) {
                        }
                        C3176bs0 c3176bs042 = c3176bs0;
                        c7680ts05 = c7680ts06;
                        c3176bs02 = c3176bs042;
                        if (i2 > 0) {
                        }
                        c4625he13 = c7680ts05.j;
                        c3176bs02.Q = c7680ts05;
                        c3176bs02.R = c4625he13;
                        c3176bs02.S = null;
                        c3176bs02.T = null;
                        c3176bs02.Z = 6;
                        if (c4625he13.d(c3176bs02, null) != enumC7579tT3) {
                        }
                        break;
                    case 2:
                        i3 = c3176bs0.V;
                        j = c3176bs0.W;
                        i2 = c3176bs0.U;
                        c7680ts02 = (C7680ts0) c3176bs0.R;
                        c7680ts03 = c3176bs0.Q;
                        LX2.c(obj);
                        i = i3;
                        c7680ts06 = c7680ts02;
                        interfaceC9186zt22 = c7680ts06.v;
                        if (interfaceC9186zt22 == null) {
                        }
                        break;
                    case 3:
                        int i16 = c3176bs0.V;
                        j = c3176bs0.W;
                        i2 = c3176bs0.U;
                        InterfaceC3872ee1 interfaceC3872ee13 = (InterfaceC3872ee1) c3176bs0.S;
                        interfaceC9186zt2 = (InterfaceC9186zt2) c3176bs0.R;
                        C7680ts0 c7680ts09 = c3176bs0.Q;
                        LX2.c(obj);
                        i = i16;
                        c7680ts04 = c7680ts09;
                        interfaceC3872ee1 = interfaceC3872ee13;
                        List l02 = SK.l0(c7680ts04.o, 8);
                        arrayList3 = new ArrayList();
                        it2 = l02.iterator();
                        while (it2.hasNext()) {
                        }
                        long j72 = j;
                        ((C4625he1) interfaceC3872ee1).f(null);
                        if (arrayList3.isEmpty()) {
                        }
                        break;
                    case 4:
                        i4 = c3176bs0.V;
                        j2 = c3176bs0.W;
                        i2 = c3176bs0.U;
                        c4625he1 = c3176bs0.T;
                        arrayList = (ArrayList) c3176bs0.S;
                        arrayList2 = (ArrayList) c3176bs0.R;
                        c7680ts04 = c3176bs0.Q;
                        LX2.c(obj);
                        c0497Et2 = c7680ts04.m;
                        if (c0497Et2 == null) {
                        }
                        it = arrayList.iterator();
                        while (it.hasNext()) {
                        }
                        i5 = 2;
                        c7680ts04.f();
                        c4625he1.f(null);
                        c7680ts04.n();
                        if (arrayList2.isEmpty()) {
                            break;
                        }
                        j4 = c7680ts04.i;
                        c3176bs0.Q = c7680ts04;
                        c3176bs0.R = null;
                        c3176bs0.S = null;
                        c3176bs0.T = null;
                        c3176bs0.U = i2;
                        long j82 = j3;
                        c3176bs0.W = j82;
                        c3176bs0.V = i4;
                        c3176bs0.Z = 5;
                        enumC7579tT3 = enumC7579tT;
                        if (AbstractC4040fJ2.d(j4, c3176bs0) != enumC7579tT3) {
                        }
                        break;
                    case 5:
                        int i17 = c3176bs0.V;
                        j = c3176bs0.W;
                        i2 = c3176bs0.U;
                        C7680ts0 c7680ts010 = c3176bs0.Q;
                        LX2.c(obj);
                        i = i17;
                        i5 = 2;
                        c7680ts06 = c7680ts010;
                        i9 = i5;
                        i8 = 1;
                        obj2 = null;
                        while (c7680ts06.t != 0) {
                        }
                        C3176bs0 c3176bs0422 = c3176bs0;
                        c7680ts05 = c7680ts06;
                        c3176bs02 = c3176bs0422;
                        if (i2 > 0) {
                        }
                        c4625he13 = c7680ts05.j;
                        c3176bs02.Q = c7680ts05;
                        c3176bs02.R = c4625he13;
                        c3176bs02.S = null;
                        c3176bs02.T = null;
                        c3176bs02.Z = 6;
                        if (c4625he13.d(c3176bs02, null) != enumC7579tT3) {
                        }
                        break;
                    case 6:
                        interfaceC3872ee12 = (InterfaceC3872ee1) c3176bs0.R;
                        c7680ts05 = c3176bs0.Q;
                        LX2.c(obj);
                        c0497Et22 = c7680ts05.m;
                        if (c0497Et22 != null) {
                        }
                        ((C4625he1) interfaceC3872ee12).f(null);
                        return C0589Fq2.a;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c3176bs0 = new C3176bs0(c7680ts06, cs);
        Object obj3 = c3176bs0.X;
        EnumC7579tT enumC7579tT32 = EnumC7579tT.N;
        int i82 = 1;
        int i92 = 2;
        Object obj22 = null;
        switch (c3176bs0.Z) {
        }
    }

    public static final void b(C7680ts0 c7680ts0) {
        T71 t71;
        if (c7680ts0.q) {
            return;
        }
        c7680ts0.q = true;
        File file = c7680ts0.a;
        file.mkdirs();
        C1074Ki g = AbstractC4084fU2.g(new File(file, "index.json"), C7652tl0.n0);
        if (g.b == 4) {
            c7680ts0.d.l("MEMSEARCH state unreadable: starting empty, the store's reconcile fills it");
        }
        String str = g.a;
        if (str != null) {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("items");
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                String string = jSONArray2.getString(1);
                T71[] values = T71.values();
                int length2 = values.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        t71 = null;
                        break;
                    }
                    T71 t712 = values[i2];
                    if (TX2.b(t712.N, string)) {
                        t71 = t712;
                        break;
                    }
                    i2++;
                }
                if (t71 != null) {
                    c7680ts0.q(jSONArray2.getLong(0), jSONArray2.getString(3), t71, jSONArray2.getLong(2));
                }
            }
        }
        c7680ts0.h(true);
        c7680ts0.f();
    }

    public static final boolean c(C7680ts0 c7680ts0, long j) {
        if (((C2670Zr0) c7680ts0.k.remove(Long.valueOf(j))) == null) {
            return false;
        }
        c7680ts0.l.c(j);
        C0497Et2 c0497Et2 = c7680ts0.m;
        if (c0497Et2 != null) {
            c0497Et2.e(j);
        }
        c7680ts0.o.remove(Long.valueOf(j));
        c7680ts0.p.remove(Long.valueOf(j));
        return true;
    }

    public static final String d(C7680ts0 c7680ts0) {
        JSONArray jSONArray = new JSONArray();
        for (C2670Zr0 c2670Zr0 : c7680ts0.k.values()) {
            jSONArray.put(new JSONArray().put(c2670Zr0.a).put(c2670Zr0.b.N).put(c2670Zr0.c).put(c2670Zr0.d));
        }
        return new JSONObject().put("v", 1).put("items", jSONArray).toString();
    }

    public final C1727Qp1 e() {
        File file = this.a;
        return new C1727Qp1(Long.valueOf(new File(file, "index.json").length()), Long.valueOf(new File(file, "vectors.bin").length()));
    }

    public final void f() {
        this.s = this.k.size();
        this.t = this.m != null ? this.o.size() : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0055 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(CS cs) {
        C3676ds0 c3676ds0;
        int i;
        C7680ts0 c7680ts0;
        String str;
        if (cs instanceof C3676ds0) {
            c3676ds0 = (C3676ds0) cs;
            int i2 = c3676ds0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3676ds0.T = i2 - Integer.MIN_VALUE;
                Object obj = c3676ds0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3676ds0.T;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i != 0) {
                    LX2.c(obj);
                    C4178fs0 c4178fs0 = new C4178fs0(this, null);
                    c3676ds0.Q = this;
                    c3676ds0.T = 1;
                    obj = KX2.h(this.f, c4178fs0, c3676ds0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c7680ts0 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c7680ts0 = c3676ds0.Q;
                    LX2.c(obj);
                }
                str = (String) obj;
                if (str != null) {
                    return c0589Fq2;
                }
                AbstractC5830mT abstractC5830mT = c7680ts0.f;
                C3927es0 c3927es0 = new C3927es0(null, c7680ts0, str);
                c3676ds0.Q = null;
                c3676ds0.T = 2;
                return KX2.h(abstractC5830mT, c3927es0, c3676ds0) == enumC7579tT ? enumC7579tT : c0589Fq2;
            }
        }
        c3676ds0 = new C3676ds0(this, cs);
        Object obj2 = c3676ds0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3676ds0.T;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i != 0) {
        }
        str = (String) obj2;
        if (str != null) {
        }
    }

    public final void h(boolean z) {
        Object rk1;
        Object rk12;
        C0497Et2 c0497Et2;
        long currentTimeMillis = System.currentTimeMillis();
        if (z || this.v == null) {
            if (z || currentTimeMillis - this.r >= 30000) {
                this.r = currentTimeMillis;
                try {
                    rk1 = this.b.j();
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                String str = (String) rk1;
                if (TX2.b(str, this.n)) {
                    return;
                }
                this.d.l("MEMSEARCH model files ".concat(str == null ? "absent" : "present"));
                C0497Et2 c0497Et22 = this.m;
                if (c0497Et22 != null) {
                    try {
                        FileOutputStream fileOutputStream = c0497Et22.m;
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable unused) {
                    }
                    c0497Et22.m = null;
                }
                if (str != null) {
                    try {
                        rk12 = AbstractC8324wR2.h(new File(this.a, "vectors.bin"), str);
                    } catch (Throwable th2) {
                        rk12 = new RK1(th2);
                    }
                    if (rk12 instanceof RK1) {
                        rk12 = null;
                    }
                    c0497Et2 = (C0497Et2) rk12;
                } else {
                    c0497Et2 = null;
                }
                this.m = c0497Et2;
                if (c0497Et2 == null) {
                    str = null;
                }
                this.n = str;
                InterfaceC9186zt2 interfaceC9186zt2 = this.v;
                if (!TX2.b(interfaceC9186zt2 != null ? interfaceC9186zt2.getTag() : null, this.n)) {
                    o();
                }
                this.o.clear();
                C0497Et2 c0497Et23 = this.m;
                if (c0497Et23 != null) {
                    Iterator it = new HashSet(c0497Et23.k.keySet()).iterator();
                    while (it.hasNext()) {
                        long longValue = ((Number) it.next()).longValue();
                        if (!this.k.containsKey(Long.valueOf(longValue))) {
                            c0497Et23.e(longValue);
                        }
                    }
                    for (C2670Zr0 c2670Zr0 : this.k.values()) {
                        Integer num = (Integer) c0497Et23.k.get(Long.valueOf(c2670Zr0.a));
                        Long valueOf = num != null ? Long.valueOf(c0497Et23.e[num.intValue()]) : null;
                        long j = c2670Zr0.e;
                        if (valueOf == null || valueOf.longValue() != j) {
                            this.o.add(Long.valueOf(c2670Zr0.a));
                        }
                    }
                }
                f();
                if (!this.o.isEmpty()) {
                    this.B.o(C0589Fq2.a);
                }
            }
        }
    }

    public final UQ1 i() {
        boolean z = (this.v == null || this.n == null) ? false : true;
        int i = this.s;
        return (!z || (i != 0 && ((double) (i - this.t)) / ((double) i) < 0.8d)) ? UQ1.KEYWORD : UQ1.HYBRID;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.Object, SG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        C4680hs0 c4680hs0;
        int i;
        C7680ts0 c7680ts0;
        SG1 sg1;
        SG1 sg12;
        SG1 sg13;
        int i2;
        if (cs instanceof C4680hs0) {
            c4680hs0 = (C4680hs0) cs;
            int i3 = c4680hs0.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c4680hs0.W = i3 - Integer.MIN_VALUE;
                C4680hs0 c4680hs02 = c4680hs0;
                Object obj = c4680hs02.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4680hs02.W;
                if (i != 0) {
                    LX2.c(obj);
                    ?? obj2 = new Object();
                    ?? obj3 = new Object();
                    ?? obj4 = new Object();
                    AbstractC5830mT abstractC5830mT = this.f;
                    C4930is0 c4930is0 = new C4930is0(this, interfaceC0439Ef0, obj4, obj3, obj2, null);
                    c4680hs02.Q = this;
                    c4680hs02.R = obj2;
                    c4680hs02.S = obj3;
                    c4680hs02.T = obj4;
                    c4680hs02.W = 1;
                    if (KX2.h(abstractC5830mT, c4930is0, c4680hs02) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c7680ts0 = this;
                    sg1 = obj2;
                    sg12 = obj3;
                    sg13 = obj4;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sg13 = c4680hs02.T;
                    sg12 = c4680hs02.S;
                    sg1 = c4680hs02.R;
                    c7680ts0 = c4680hs02.Q;
                    LX2.c(obj);
                }
                InterfaceC0543Ff0 interfaceC0543Ff0 = c7680ts0.d;
                int i4 = sg13.N;
                int i5 = sg1.N;
                int i6 = sg12.N;
                int i7 = c7680ts0.t;
                StringBuilder p = AbstractC5894mj.p(i4, i5, "MEMSEARCH reconcile n=", " changed=", " removed=");
                p.append(i6);
                p.append(" pending=");
                p.append(i7);
                interfaceC0543Ff0.l(p.toString());
                if (sg1.N + sg12.N > 0) {
                    c7680ts0.m();
                }
                i2 = sg1.N;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i2 > 0) {
                    c7680ts0.B.o(c0589Fq2);
                }
                return c0589Fq2;
            }
        }
        c4680hs0 = new C4680hs0(this, cs);
        C4680hs0 c4680hs022 = c4680hs0;
        Object obj5 = c4680hs022.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4680hs022.W;
        if (i != 0) {
        }
        InterfaceC0543Ff0 interfaceC0543Ff02 = c7680ts0.d;
        int i42 = sg13.N;
        int i52 = sg1.N;
        int i62 = sg12.N;
        int i72 = c7680ts0.t;
        StringBuilder p2 = AbstractC5894mj.p(i42, i52, "MEMSEARCH reconcile n=", " changed=", " removed=");
        p2.append(i62);
        p2.append(" pending=");
        p2.append(i72);
        interfaceC0543Ff02.l(p2.toString());
        if (sg1.N + sg12.N > 0) {
        }
        i2 = sg1.N;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i2 > 0) {
        }
        return c0589Fq22;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(long j, CS cs) {
        C5180js0 c5180js0;
        Object obj;
        int i;
        C7680ts0 c7680ts0;
        if (cs instanceof C5180js0) {
            c5180js0 = (C5180js0) cs;
            int i2 = c5180js0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5180js0.T = i2 - Integer.MIN_VALUE;
                obj = c5180js0.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5180js0.T;
                if (i != 0) {
                    LX2.c(obj);
                    C5431ks0 c5431ks0 = new C5431ks0(this, j, null);
                    c5180js0.Q = this;
                    c5180js0.T = 1;
                    obj = KX2.h(this.f, c5431ks0, c5180js0);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c7680ts0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c7680ts0 = c5180js0.Q;
                    LX2.c(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    c7680ts0.m();
                }
                return C0589Fq2.a;
            }
        }
        c5180js0 = new C5180js0(this, cs);
        obj = c5180js0.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5180js0.T;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
        return C0589Fq2.a;
    }

    public final void l() {
        F82 f82;
        synchronized (this.u) {
            try {
                if (this.v == null && ((f82 = this.w) == null || !f82.c())) {
                    String str = this.n;
                    if (str == null) {
                        return;
                    }
                    if (TX2.b(this.y, str)) {
                        return;
                    }
                    this.w = KX2.d(this.e, this.f, 0, new C5681ls0(null, this, str), 2);
                }
            } finally {
            }
        }
    }

    public final void m() {
        synchronized (this.z) {
            F82 f82 = this.A;
            if (f82 == null || !f82.c()) {
                this.A = KX2.d(this.e, this.f, 0, new C5931ms0(this, null), 2);
            }
        }
    }

    public final void n() {
        synchronized (this.u) {
            F82 f82 = this.x;
            if (f82 != null) {
                f82.g(null);
            }
            this.x = KX2.d(this.e, this.f, 0, new C6681ps0(this, null), 2);
        }
    }

    public final void o() {
        InterfaceC9186zt2 interfaceC9186zt2;
        synchronized (this.u) {
            interfaceC9186zt2 = this.v;
            this.v = null;
        }
        if (interfaceC9186zt2 != null) {
            try {
                interfaceC9186zt2.close();
            } catch (Throwable unused) {
            }
            this.d.l("MEMSEARCH model unloaded");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(long j, String str, T71 t71, long j2, CS cs) {
        C6931qs0 c6931qs0;
        int i;
        C7680ts0 c7680ts0;
        boolean booleanValue;
        if (cs instanceof C6931qs0) {
            c6931qs0 = (C6931qs0) cs;
            int i2 = c6931qs0.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6931qs0.T = i2 - Integer.MIN_VALUE;
                C6931qs0 c6931qs02 = c6931qs0;
                Object obj = c6931qs02.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6931qs02.T;
                if (i != 0) {
                    LX2.c(obj);
                    C7180rs0 c7180rs0 = new C7180rs0(this, j, str, t71, j2, null);
                    c6931qs02.Q = this;
                    c6931qs02.T = 1;
                    obj = KX2.h(this.f, c7180rs0, c6931qs02);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c7680ts0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c7680ts0 = c6931qs02.Q;
                    LX2.c(obj);
                }
                booleanValue = ((Boolean) obj).booleanValue();
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (booleanValue) {
                    c7680ts0.m();
                    c7680ts0.B.o(c0589Fq2);
                }
                return c0589Fq2;
            }
        }
        c6931qs0 = new C6931qs0(this, cs);
        C6931qs0 c6931qs022 = c6931qs0;
        Object obj2 = c6931qs022.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6931qs022.T;
        if (i != 0) {
        }
        booleanValue = ((Boolean) obj2).booleanValue();
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (booleanValue) {
        }
        return c0589Fq22;
    }

    public final boolean q(long j, String str, T71 t71, long j2) {
        LinkedHashMap linkedHashMap = this.k;
        C2670Zr0 c2670Zr0 = (C2670Zr0) linkedHashMap.get(Long.valueOf(j));
        if (c2670Zr0 != null && TX2.b(c2670Zr0.d, str) && c2670Zr0.b == t71 && c2670Zr0.c == j2) {
            return false;
        }
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(str.getBytes(GC.a));
        long j3 = 0;
        for (int i = 0; i < 8; i++) {
            j3 = (digest[i] & 255) | (j3 << 8);
        }
        C4921iq c4921iq = this.l;
        if (c2670Zr0 == null) {
            linkedHashMap.put(Long.valueOf(j), new C2670Zr0(j, t71, j2, str, j3));
            c4921iq.b(j, AbstractC4403gl2.h(str));
        } else {
            if (!TX2.b(c2670Zr0.d, str)) {
                c4921iq.b(j, AbstractC4403gl2.h(str));
            }
            c2670Zr0.b = t71;
            c2670Zr0.c = j2;
            c2670Zr0.d = str;
            c2670Zr0.e = j3;
        }
        C0497Et2 c0497Et2 = this.m;
        LinkedHashSet linkedHashSet = this.o;
        if (c0497Et2 != null) {
            Integer num = (Integer) c0497Et2.k.get(Long.valueOf(j));
            Long valueOf = num != null ? Long.valueOf(c0497Et2.e[num.intValue()]) : null;
            if (valueOf == null || valueOf.longValue() != j3) {
                linkedHashSet.add(Long.valueOf(j));
                this.p.remove(Long.valueOf(j));
                return true;
            }
        }
        linkedHashSet.remove(Long.valueOf(j));
        this.p.remove(Long.valueOf(j));
        return true;
    }

    public final void r() {
        C7430ss0 c7430ss0 = new C7430ss0(this, null);
        KX2.d(this.e, this.f, 0, c7430ss0, 2);
    }
}
