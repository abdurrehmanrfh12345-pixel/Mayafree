package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.getmaya.android.MainActivity;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class PN1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Bitmap R;
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C6264oC1 U;
    public final /* synthetic */ Context V;
    public final /* synthetic */ InterfaceC1367Nd1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PN1(boolean z, C6264oC1 c6264oC1, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = z;
        this.U = c6264oC1;
        this.V = context;
        this.W = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((PN1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new PN1(this.T, this.U, this.V, this.W, cs);
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x01fc, code lost:
    
        defpackage.TK.r();
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0200, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:276:0x04a1, code lost:
    
        defpackage.TK.r();
     */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x04a5, code lost:
    
        throw null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0561  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0546  */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v5, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r6v2, types: [CS] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v5, types: [int[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:167:0x006d -> B:10:0x0070). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:311:0x054d -> B:156:0x0552). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Bitmap bitmap;
        Object obj2;
        boolean z;
        EnumC7579tT enumC7579tT;
        ?? r9;
        int i;
        int i2;
        Object h;
        boolean z2;
        C7420sp2 c7420sp2;
        long j;
        boolean z3;
        char c;
        String str;
        String str2;
        String r2;
        boolean z4;
        int i3;
        int i4;
        int i5;
        String g;
        int i6;
        boolean z5;
        int i7;
        PN1 pn1 = this;
        int i8 = 2;
        int i9 = 3;
        boolean z6 = true;
        ?? r3 = 1;
        boolean z7 = true;
        z6 = true;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        int i10 = pn1.S;
        Bitmap bitmap2 = null;
        ?? r6 = 0;
        ?? r62 = 0;
        bitmap2 = null;
        long j2 = 1200;
        if (i10 == 0) {
            LX2.c(obj);
            pn1.S = 1;
            if (AbstractC4040fJ2.d(1200L, pn1) == enumC7579tT2) {
                return enumC7579tT2;
            }
        } else if (i10 == 1) {
            LX2.c(obj);
        } else if (i10 == 2) {
            LX2.c(obj);
            C1310Mp0 c1310Mp0 = MainActivity.k0;
            z = z7;
            obj2 = r62;
            if (MainActivity.l0) {
                bitmap = pn1.U.getBitmap();
                z = z7;
                obj2 = r62;
                if (bitmap != null) {
                    RV rv = AbstractC7349sY.a;
                    ON1 on1 = new ON1(bitmap, pn1.V, pn1.W, r62);
                    pn1.R = bitmap;
                    pn1.S = i9;
                    h = KX2.h(rv, on1, pn1);
                    r3 = z7;
                    r6 = r62;
                    if (h == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                    c7420sp2 = (C7420sp2) h;
                    if (c7420sp2 != null) {
                    }
                }
            }
            enumC7579tT = enumC7579tT2;
            r9 = obj2;
            i = i8;
            i2 = i9;
            z2 = z;
            pn1 = this;
            i9 = i2;
            i8 = i;
            bitmap2 = r9;
            enumC7579tT2 = enumC7579tT;
            j2 = 1200;
            z6 = z2;
        } else {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bitmap = pn1.R;
            try {
                LX2.c(obj);
                h = obj;
                c7420sp2 = (C7420sp2) h;
                if (c7420sp2 != null) {
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    byte[] bArr = (byte[]) c7420sp2.N;
                    int[] iArr = (int[]) c7420sp2.O;
                    C6751q90 c6751q90 = (C6751q90) c7420sp2.P;
                    C1310Mp0 c1310Mp02 = MainActivity.k0;
                    z = r3;
                    obj2 = r6;
                    if (MainActivity.l0) {
                        MayaForegroundService mayaForegroundService = MayaForegroundService.V5;
                        z = r3;
                        obj2 = r6;
                        if (mayaForegroundService != null) {
                            U41 u41 = mayaForegroundService.O;
                            z = r3;
                            obj2 = r6;
                            if (u41 != null) {
                                List list = U41.R0;
                                InterfaceC3945ew2 interfaceC3945ew2 = u41.W;
                                if (interfaceC3945ew2 == null) {
                                    interfaceC3945ew2 = r6;
                                }
                                interfaceC3945ew2.e(bArr, false);
                                long elapsedRealtime = SystemClock.elapsedRealtime();
                                if (!mayaForegroundService.G4.a()) {
                                    HN1 hn1 = mayaForegroundService.G4;
                                    boolean z8 = mayaForegroundService.u4;
                                    synchronized (hn1) {
                                        hn1.h = z8;
                                        hn1.a = elapsedRealtime;
                                        hn1.b = false;
                                        hn1.c = Long.MIN_VALUE;
                                        hn1.d = 0;
                                        hn1.e = r6;
                                        hn1.f = false;
                                        hn1.i = r6;
                                    }
                                    O60 o60 = mayaForegroundService.o4;
                                    o60.a = r6;
                                    o60.c = 0;
                                    o60.b = "";
                                }
                                HN1 hn12 = mayaForegroundService.G4;
                                synchronized (hn12) {
                                }
                                double d = 0.0d;
                                if (!hn12.a() || iArr.length == 0) {
                                    j = elapsedRealtime;
                                } else {
                                    int[] iArr2 = hn12.e;
                                    if (iArr2 == null) {
                                        j = elapsedRealtime;
                                    } else {
                                        if (iArr2.length != iArr.length || iArr2.length == 0) {
                                            j = elapsedRealtime;
                                            i7 = Reader.READ_DONE;
                                        } else {
                                            double d2 = AbstractC6140ni.d(iArr2);
                                            double d3 = AbstractC6140ni.d(iArr);
                                            int length = iArr2.length;
                                            int i11 = 0;
                                            double d4 = 0.0d;
                                            while (i11 < length) {
                                                d4 = Math.abs((iArr2[i11] - d2) - (iArr[i11] - d3)) + d4;
                                                i11 += r3;
                                                elapsedRealtime = elapsedRealtime;
                                            }
                                            j = elapsedRealtime;
                                            i7 = (int) (d4 / iArr2.length);
                                        }
                                        if (i7 <= 9) {
                                            z5 = r3;
                                            hn12.f = z5;
                                            hn12.e = iArr;
                                        }
                                    }
                                    z5 = false;
                                    hn12.f = z5;
                                    hn12.e = iArr;
                                }
                                if (c6751q90 != null && c6751q90.e) {
                                    mayaForegroundService.s2(c6751q90.d);
                                    String f = PP2.f(c6751q90.d);
                                    O60 o602 = mayaForegroundService.o4;
                                    if (f.equals(o602.b)) {
                                        o602.a = null;
                                        o602.c = 0;
                                    } else {
                                        if (f.equals(o602.a)) {
                                            o602.c += r3;
                                        } else {
                                            o602.a = f;
                                            o602.c = r3;
                                        }
                                        if (o602.c >= 2 && !mayaForegroundService.U0 && !mayaForegroundService.t0 && MayaForegroundService.D5.getValue() == EnumC5732m41.P) {
                                            List list2 = c6751q90.d;
                                            ArrayList arrayList = new ArrayList();
                                            for (Object obj3 : list2) {
                                                O80 o80 = ((C70) obj3).b;
                                                if (o80.a == M80.N && o80.b != null) {
                                                    arrayList.add(obj3);
                                                }
                                            }
                                            ArrayList arrayList2 = new ArrayList();
                                            for (Object obj4 : list2) {
                                                O80 o802 = ((C70) obj4).b;
                                                if (o802.a == M80.O && o802.b != null) {
                                                    arrayList2.add(obj4);
                                                }
                                            }
                                            if (!list2.isEmpty()) {
                                                Iterator it = list2.iterator();
                                                i5 = 0;
                                                while (it.hasNext()) {
                                                    if (((C70) it.next()).b.a == M80.P && (i5 = i5 + r3) < 0) {
                                                        break;
                                                    }
                                                }
                                            } else {
                                                i5 = 0;
                                            }
                                            if (arrayList.isEmpty() && arrayList2.isEmpty()) {
                                                g = "[CAMERA FACES — Boss ne nahi bola, iska jawab mat do, kuch bolo mat] Camera frame me ab koi saved chehra nahi hai. Pehle bataye naam ab is frame pe laagu nahi — kisi ka naam guess mat karna.";
                                            } else {
                                                ArrayList arrayList3 = new ArrayList();
                                                if (((arrayList.isEmpty() ? 1 : 0) ^ r3) != 0) {
                                                    arrayList3.add("pehchane gaye: ".concat(SK.R(arrayList, ", ", null, null, C4718i10.p0, 30)));
                                                }
                                                if (((arrayList2.isEmpty() ? 1 : 0) ^ r3) != 0) {
                                                    arrayList3.add("shayad (pakka nahi): ".concat(SK.R(arrayList2, ", ", null, null, C4718i10.q0, 30)));
                                                }
                                                if (i5 > 0) {
                                                    arrayList3.add("anjaan chehre: " + i5);
                                                }
                                                g = AbstractC1815Rl1.g("[CAMERA FACES — Boss ne nahi bola, iska jawab mat do, kuch bolo mat] Camera frame me — ", SK.R(arrayList3, "; ", null, null, null, 62), ". Pakke waalon ko naam se bula sakti ho; 'shayad' waale ko pakka mat bolna; anjaan ka naam kabhi guess mat karna.");
                                            }
                                            u41.W(g);
                                            O60 o603 = mayaForegroundService.o4;
                                            o603.b = f;
                                            o603.a = null;
                                            o603.c = 0;
                                            File file = W5.a;
                                            int size = c6751q90.d.size();
                                            if (f.length() == 0) {
                                                i6 = 0;
                                            } else {
                                                int i12 = 0;
                                                for (int i13 = 0; i13 < f.length(); i13 += r3) {
                                                    if (f.charAt(i13) == ',') {
                                                        i12 += r3;
                                                    }
                                                }
                                                i6 = i12 + 1;
                                            }
                                            W5.c("FACE told n=" + size + " named=" + i6);
                                        }
                                    }
                                }
                                boolean z9 = (mayaForegroundService.U0 || mayaForegroundService.t0 || mayaForegroundService.f1 || MayaForegroundService.D5.getValue() != EnumC5732m41.P || System.currentTimeMillis() - mayaForegroundService.M0 <= 2500) ? false : r3;
                                HN1 hn13 = mayaForegroundService.G4;
                                synchronized (hn13) {
                                }
                                int[] iArr3 = hn13.e;
                                if (hn13.a() && iArr3 != null && z9) {
                                    boolean z10 = hn13.b;
                                    if (z10 || j > hn13.g) {
                                        long j3 = j;
                                        if (!z10) {
                                            long j4 = j3 - hn13.a;
                                            if (j4 >= 2500 && (hn13.f || j4 >= 5000)) {
                                                hn13.b = r3;
                                                hn13.c = j3;
                                                hn13.i = iArr3;
                                                hn13.d += r3;
                                                z3 = r3;
                                                enumC7579tT = enumC7579tT2;
                                                c = 2;
                                                if (c != z3) {
                                                }
                                            }
                                        } else if (hn13.h) {
                                            int i14 = hn13.d;
                                            if (i14 < 8) {
                                                if (j3 - hn13.c < 10000 || !hn13.f) {
                                                    enumC7579tT = enumC7579tT2;
                                                } else {
                                                    int[] iArr4 = hn13.i;
                                                    if (iArr4 != null) {
                                                        if (iArr4.length != iArr3.length || iArr4.length == 0) {
                                                            enumC7579tT = enumC7579tT2;
                                                            i4 = Reader.READ_DONE;
                                                        } else {
                                                            double d5 = AbstractC6140ni.d(iArr4);
                                                            double d6 = AbstractC6140ni.d(iArr3);
                                                            int length2 = iArr4.length;
                                                            int i15 = 0;
                                                            while (i15 < length2) {
                                                                d = Math.abs((iArr4[i15] - d5) - (iArr3[i15] - d6)) + d;
                                                                i15++;
                                                                enumC7579tT2 = enumC7579tT2;
                                                                d5 = d5;
                                                            }
                                                            enumC7579tT = enumC7579tT2;
                                                            i4 = (int) (d / iArr4.length);
                                                        }
                                                        if (i4 >= 20) {
                                                            hn13.c = j3;
                                                            hn13.i = iArr3;
                                                            hn13.d++;
                                                            z3 = true;
                                                        }
                                                    } else {
                                                        hn13.c = j3;
                                                        hn13.i = iArr3;
                                                        hn13.d = i14 + r3;
                                                        z3 = r3;
                                                        enumC7579tT = enumC7579tT2;
                                                    }
                                                    c = 3;
                                                    if (c != z3) {
                                                        z2 = z3;
                                                        i2 = 3;
                                                        i = 2;
                                                        r9 = null;
                                                    } else {
                                                        File file2 = W5.a;
                                                        if (c == z3) {
                                                            i2 = 3;
                                                            str = "NOTHING";
                                                        } else if (c != 2) {
                                                            i2 = 3;
                                                            str = c != 3 ? "null" : "CHANGED";
                                                        } else {
                                                            i2 = 3;
                                                            str = "FIRST_LOOK";
                                                        }
                                                        W5.c("SCAN nudge ".concat(str));
                                                        mayaForegroundService.T0 = System.currentTimeMillis();
                                                        String r22 = MayaForegroundService.r2(c == 2 ? "serviceScanFirstLook" : "serviceScanMoved", new C1727Qp1[0]);
                                                        if (r22 == null) {
                                                            r22 = "";
                                                        }
                                                        if (c6751q90 != null) {
                                                            if (!c6751q90.e) {
                                                                c6751q90 = null;
                                                            }
                                                            if (c6751q90 != null) {
                                                                ArrayList arrayList4 = new ArrayList();
                                                                List list3 = c6751q90.d;
                                                                for (Object obj5 : list3) {
                                                                    O80 o803 = ((C70) obj5).b;
                                                                    if (o803.a == M80.N && o803.b != null) {
                                                                        arrayList4.add(obj5);
                                                                    }
                                                                }
                                                                ArrayList arrayList5 = new ArrayList();
                                                                for (Object obj6 : list3) {
                                                                    O80 o804 = ((C70) obj6).b;
                                                                    if (o804.a == M80.O && o804.b != null) {
                                                                        arrayList5.add(obj6);
                                                                    }
                                                                }
                                                                if (arrayList4.isEmpty() && arrayList5.isEmpty()) {
                                                                    str2 = null;
                                                                    r9 = null;
                                                                } else {
                                                                    if (list3.isEmpty()) {
                                                                        z4 = true;
                                                                        r9 = null;
                                                                        i3 = 0;
                                                                    } else {
                                                                        Iterator it2 = list3.iterator();
                                                                        int i16 = 0;
                                                                        while (it2.hasNext()) {
                                                                            if (((C70) it2.next()).b.a == M80.P && (i16 = i16 + 1) < 0) {
                                                                                break;
                                                                            }
                                                                        }
                                                                        z4 = true;
                                                                        r9 = null;
                                                                        i3 = i16;
                                                                    }
                                                                    ArrayList arrayList6 = new ArrayList();
                                                                    if (arrayList4.isEmpty() ^ z4) {
                                                                        arrayList6.add("pakka: ".concat(SK.R(arrayList4, ", ", null, null, C4718i10.r0, 30)));
                                                                    }
                                                                    if (!arrayList5.isEmpty()) {
                                                                        arrayList6.add("shayad: ".concat(SK.R(arrayList5, ", ", null, null, C4718i10.s0, 30)));
                                                                    }
                                                                    if (i3 > 0) {
                                                                        arrayList6.add("anjaan: " + i3);
                                                                    }
                                                                    str2 = AbstractC1815Rl1.g("Is view me saved chehre, phone ne pehchane — ", SK.R(arrayList6, "; ", null, null, null, 62), ". Pakke waalon ko naam se bolo ('ek aurat' nahi, seedha naam); 'shayad' waale ko pakka mat bolo; anjaan ka naam kabhi guess mat karo.");
                                                                }
                                                                if (str2 != null) {
                                                                    r22 = AbstractC3830eU.j(r22, " ", str2);
                                                                }
                                                                r2 = MayaForegroundService.r2("serviceScanNudge", new C1727Qp1("what", r22), new C1727Qp1("honesty", MayaForegroundService.S2()));
                                                                if (r2 == null) {
                                                                    z2 = true;
                                                                    i = 2;
                                                                    U41.V(u41, r2, false, true, 2);
                                                                } else {
                                                                    z2 = true;
                                                                    i = 2;
                                                                }
                                                            }
                                                        }
                                                        r9 = null;
                                                        str2 = null;
                                                        if (str2 != null) {
                                                        }
                                                        r2 = MayaForegroundService.r2("serviceScanNudge", new C1727Qp1("what", r22), new C1727Qp1("honesty", MayaForegroundService.S2()));
                                                        if (r2 == null) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        pn1 = this;
                                        i9 = i2;
                                        i8 = i;
                                        bitmap2 = r9;
                                        enumC7579tT2 = enumC7579tT;
                                        j2 = 1200;
                                        z6 = z2;
                                    } else {
                                        hn13.b = r3;
                                        hn13.c = j;
                                        hn13.i = iArr3;
                                    }
                                    z3 = r3;
                                    enumC7579tT = enumC7579tT2;
                                    c = r3;
                                    if (c != z3) {
                                    }
                                    pn1 = this;
                                    i9 = i2;
                                    i8 = i;
                                    bitmap2 = r9;
                                    enumC7579tT2 = enumC7579tT;
                                    j2 = 1200;
                                    z6 = z2;
                                } else {
                                    enumC7579tT = enumC7579tT2;
                                }
                                z3 = true;
                                c = 1;
                                if (c != z3) {
                                }
                                pn1 = this;
                                i9 = i2;
                                i8 = i;
                                bitmap2 = r9;
                                enumC7579tT2 = enumC7579tT;
                                j2 = 1200;
                                z6 = z2;
                            }
                        }
                    }
                }
                enumC7579tT = enumC7579tT2;
                r9 = obj2;
                i = i8;
                i2 = i9;
                z2 = z;
                pn1 = this;
                i9 = i2;
                i8 = i;
                bitmap2 = r9;
                enumC7579tT2 = enumC7579tT;
                j2 = 1200;
                z6 = z2;
            } finally {
                bitmap.recycle();
            }
        }
        if (!pn1.T) {
            pn1.R = bitmap2;
            pn1.S = i8;
            z7 = z6;
            r62 = bitmap2;
            if (AbstractC4040fJ2.d(j2, pn1) == enumC7579tT2) {
                return enumC7579tT2;
            }
            C1310Mp0 c1310Mp03 = MainActivity.k0;
            z = z7;
            obj2 = r62;
            if (MainActivity.l0) {
            }
            enumC7579tT = enumC7579tT2;
            r9 = obj2;
            i = i8;
            i2 = i9;
            z2 = z;
            pn1 = this;
            i9 = i2;
            i8 = i;
            bitmap2 = r9;
            enumC7579tT2 = enumC7579tT;
            j2 = 1200;
            z6 = z2;
            if (!pn1.T) {
                return C0589Fq2.a;
            }
        }
    }
}
