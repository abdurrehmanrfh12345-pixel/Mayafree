package defpackage;

import java.io.IOException;
import org.json.JSONObject;

/* renamed from: Rr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1839Rr1 {
    public final C0556Fi1 a;
    public final InterfaceC0543Ff0 b;

    public C1839Rr1(C0556Fi1 c0556Fi1) {
        C0892Io1 c0892Io1 = C0892Io1.n0;
        this.a = c0556Fi1;
        this.b = c0892Io1;
    }

    public static EnumC6109na0 b(C1103Kp0 c1103Kp0) {
        Object rk1;
        int i = c1103Kp0.a;
        if (i != 401) {
            if (i == 413) {
                return EnumC6109na0.U;
            }
            if (i == 507) {
                try {
                    JSONObject optJSONObject = new JSONObject(c1103Kp0.a()).optJSONObject("detail");
                    rk1 = optJSONObject != null ? optJSONObject.optString("code") : null;
                    if (rk1 == null) {
                        rk1 = "";
                    }
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                return ((String) (rk1 instanceof RK1 ? "" : rk1)).equals("account_full") ? EnumC6109na0.V : EnumC6109na0.W;
            }
            if (i != 403) {
                return i != 404 ? EnumC6109na0.X : EnumC6109na0.S;
            }
        }
        return EnumC6109na0.Q;
    }

    public final void a(String str) {
        Object rk1;
        try {
            int i = WP2.a(this.a, "DELETE", "/files/".concat(str), null, null, null, 28).a;
            boolean z = false;
            if (200 <= i && i < 300) {
                z = true;
            }
            rk1 = Boolean.valueOf(z);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(String str) {
        Object rk1;
        C1103Kp0 c1103Kp0;
        boolean z;
        try {
            c1103Kp0 = (C1103Kp0) d(new C1735Qr1(this, str, 0));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (c1103Kp0.a == 200) {
            JSONObject b = c1103Kp0.b();
            if (TX2.b(b != null ? b.optString("status") : null, "fetched")) {
                z = true;
                rk1 = Boolean.valueOf(z);
                Object obj = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj;
                }
                return ((Boolean) rk1).booleanValue();
            }
        }
        z = false;
        rk1 = Boolean.valueOf(z);
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
        }
        return ((Boolean) rk1).booleanValue();
    }

    public final Object d(InterfaceC0439Ef0 interfaceC0439Ef0) {
        IOException e = null;
        for (int i = 0; i < 4; i++) {
            try {
                return interfaceC0439Ef0.a();
            } catch (C2107Ug1 e2) {
                throw e2;
            } catch (IOException e3) {
                e = e3;
                if (i < 3) {
                    this.b.l(Long.valueOf(Math.min(20000L, 1000 << (i + 1))));
                }
            }
        }
        if (e != null) {
            throw e;
        }
        throw new IOException("retry");
    }

    public final C8666xo2 e(C1527Or1 c1527Or1, String str, C2625Zg c2625Zg, C6178nr1 c6178nr1, L7 l7) {
        long optLong;
        boolean z;
        TF tf = new TF(c1527Or1);
        while (!((Boolean) c6178nr1.a()).booleanValue()) {
            try {
                C1727Qp1 b = c2625Zg.b();
                if (b == null) {
                    BU2.c(tf, null);
                    return null;
                }
                long longValue = ((Number) b.N).longValue();
                byte[] c = tf.c(((Number) b.O).intValue(), longValue);
                if (c == null) {
                    C8666xo2 c8666xo2 = new C8666xo2(EnumC6109na0.b0, str, null, 4);
                    BU2.c(tf, null);
                    return c8666xo2;
                }
                try {
                    C1103Kp0 c1103Kp0 = (C1103Kp0) d(new FG0(this, str, longValue, c, 2));
                    int i = c1103Kp0.a;
                    EnumC6109na0 enumC6109na0 = EnumC6109na0.X;
                    if (i == 200) {
                        JSONObject b2 = c1103Kp0.b();
                        optLong = b2 != null ? b2.optLong("received", longValue + c.length) : c.length + longValue;
                    } else {
                        if (i == 404) {
                            C8666xo2 c8666xo22 = new C8666xo2(EnumC6109na0.Z, str, null, 4);
                            BU2.c(tf, null);
                            return c8666xo22;
                        }
                        if (i == 409) {
                            Long n = C3841eW2.n(c1103Kp0.a());
                            if (n == null) {
                                C8666xo2 c8666xo23 = new C8666xo2(enumC6109na0, str, "409");
                                BU2.c(tf, null);
                                return c8666xo23;
                            }
                            optLong = n.longValue();
                        } else {
                            if (i != 413) {
                                C8666xo2 c8666xo24 = new C8666xo2(enumC6109na0, str, "chunk " + i);
                                BU2.c(tf, null);
                                return c8666xo24;
                            }
                            int length = c.length;
                            if (length <= 65536) {
                                z = false;
                            } else {
                                c2625Zg.c = Math.max(65536, Math.min(c2625Zg.c, length) / 2);
                                z = true;
                            }
                            if (!z) {
                                C8666xo2 c8666xo25 = new C8666xo2(enumC6109na0, str, "413");
                                BU2.c(tf, null);
                                return c8666xo25;
                            }
                            optLong = c2625Zg.b;
                        }
                    }
                    if (!c2625Zg.a(optLong)) {
                        C8666xo2 c8666xo26 = new C8666xo2(enumC6109na0, str, "received=" + optLong);
                        BU2.c(tf, null);
                        return c8666xo26;
                    }
                    l7.j(Long.valueOf(c2625Zg.b), Long.valueOf(c1527Or1.a));
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        BU2.c(tf, th2);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        C8666xo2 c8666xo27 = new C8666xo2(EnumC6109na0.f0, str, null, 4);
        BU2.c(tf, null);
        return c8666xo27;
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x0460, code lost:
    
        if (r0 != 404) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0462, code lost:
    
        r0 = new defpackage.C8666xo2(r8, (java.lang.String) r7.N, null, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x046d, code lost:
    
        defpackage.BU2.c(r6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0470, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0473, code lost:
    
        if (r0 == 401) goto L282;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0477, code lost:
    
        if (r0 != 403) goto L278;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x047a, code lost:
    
        r2 = new defpackage.C8666xo2(r13, (java.lang.String) r7.N, "chunk " + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0495, code lost:
    
        defpackage.BU2.c(r6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0498, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0499, code lost:
    
        r4 = null;
        r0 = new defpackage.C8666xo2(defpackage.EnumC6109na0.Q, (java.lang.String) r7.N, null, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x04a6, code lost:
    
        defpackage.BU2.c(r6, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x04a9, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x020a, code lost:
    
        defpackage.BU2.c(r5, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x020d, code lost:
    
        r5 = 0;
        r6 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0210, code lost:
    
        if (r5 >= 3) goto L366;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x0212, code lost:
    
        r1 = (defpackage.C1103Kp0) d(new defpackage.C5982n41(14, (java.lang.Object) r28, r6));
        r3 = r1.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x0225, code lost:
    
        if (r3 == 200) goto L361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0227, code lost:
    
        if (r3 == r2) goto L362;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0229, code lost:
    
        if (r3 == r7) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0264, code lost:
    
        r1 = defpackage.C3841eW2.n(r1.a());
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x026c, code lost:
    
        if (r1 == null) goto L365;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x026e, code lost:
    
        r2 = r1.longValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0274, code lost:
    
        if (r2 < r10) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x0282, code lost:
    
        r1 = new java.lang.Object();
        r1.a = r10;
        r7 = 65536;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x028b, code lost:
    
        if (r12 >= 65536) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x028f, code lost:
    
        r1.c = r7;
        r1.a(r2);
        r16 = r5;
        r7 = r6;
        r1 = e(r29, (java.lang.String) r6.N, r1, r34, r33);
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x02aa, code lost:
    
        if (r1 == null) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x02ad, code lost:
    
        r5 = r16 + 1;
        r6 = r7;
        r2 = 404;
        r7 = 409;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x02ac, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x028e, code lost:
    
        r7 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0281, code lost:
    
        return new defpackage.C8666xo2(r13, (java.lang.String) r6.N, "incomplete");
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x02cd, code lost:
    
        return new defpackage.C8666xo2(r13, (java.lang.String) r6.N, "409");
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x022d, code lost:
    
        if (r3 == 422) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0249, code lost:
    
        return new defpackage.C8666xo2(r13, (java.lang.String) r6.N, "complete " + r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0259, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x025e, code lost:
    
        return new defpackage.C8666xo2(defpackage.EnumC6109na0.Y, (java.lang.String) r6.N, null, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x024a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x02d6, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x02da, code lost:
    
        return new defpackage.C8666xo2(r8, (java.lang.String) r6.N, null, 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x02f4, code lost:
    
        return new defpackage.C8916yo2((java.lang.String) r6.N, r14, r30, (java.lang.String) r0.c, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x0301, code lost:
    
        return new defpackage.C8666xo2(r13, (java.lang.String) r6.N, "complete never settled");
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0302, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0411  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03ff A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x01cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0164 A[Catch: Ug1 -> 0x00bd, IOException -> 0x016e, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Ug1 -> 0x00bd, blocks: (B:336:0x0045, B:339:0x004d, B:341:0x0053, B:347:0x0066, B:356:0x006b, B:359:0x0083, B:361:0x008d, B:363:0x0095, B:365:0x00a3, B:367:0x00c1, B:369:0x00c9, B:15:0x00db, B:268:0x00e1, B:271:0x010f, B:278:0x011f, B:281:0x0125, B:285:0x0131, B:287:0x0137, B:290:0x0141, B:292:0x0147, B:309:0x0164, B:315:0x0173, B:319:0x0186, B:320:0x018c, B:19:0x019f, B:27:0x01ba), top: B:335:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x039c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v60, types: [java.lang.Object, Zg] */
    /* JADX WARN: Type inference failed for: r28v0, types: [Rr1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v49, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object, UG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC0061Ao2 f(C1527Or1 c1527Or1, String str, C6859qa0 c6859qa0, String str2, L7 l7, C6178nr1 c6178nr1, C6916qo1 c6916qo1) {
        String str3;
        ?? obj;
        int i;
        String str4;
        char c;
        String str5;
        int i2;
        long optLong;
        String optString;
        Object obj2;
        int i3;
        TF tf;
        UG1 ug1;
        TF tf2;
        Throwable th;
        int i4;
        C1727Qp1 c1727Qp1;
        ?? r2;
        ?? r3;
        UG1 ug12;
        int i5;
        C1103Kp0 c1103Kp0;
        String str6;
        char c2;
        boolean z;
        boolean z2;
        long length;
        boolean z3;
        C1839Rr1 c1839Rr1 = this;
        C1527Or1 c1527Or12 = c1527Or1;
        long j = c1527Or12.a;
        if (j <= 0) {
            return new C8666xo2(EnumC6109na0.c0, null, null, 6);
        }
        if (j > c6859qa0.a) {
            return new C8666xo2(EnumC6109na0.U, null, null, 6);
        }
        try {
            try {
                obj = new Object();
                i = c6859qa0.b;
                str4 = "received";
                c = '0';
                str5 = (String) c1527Or12.b;
            } catch (IOException e) {
                e = e;
            }
        } catch (C2107Ug1 unused) {
            str3 = null;
        }
        if (str2 != null) {
            try {
            } catch (C2107Ug1 unused2) {
                str3 = null;
                return new C8666xo2(EnumC6109na0.P, str3, str3, 6);
            }
            if (str2.length() == 32) {
                int i6 = 0;
                while (true) {
                    if (i6 < str2.length()) {
                        char charAt = str2.charAt(i6);
                        if (c <= charAt) {
                            if (charAt < ':') {
                                i6++;
                                c = '0';
                            }
                        }
                        if ('a' > charAt || charAt >= 'g') {
                            break;
                        }
                        i6++;
                        c = '0';
                    } else {
                        C1103Kp0 c1103Kp02 = (C1103Kp0) c1839Rr1.d(new C1735Qr1(c1839Rr1, str2, 2));
                        JSONObject b = c1103Kp02.b();
                        if (c1103Kp02.a == 200 && b != null && TX2.b(b.optString("sha256"), str) && b.optLong("size") == j) {
                            String optString2 = b.optString("status");
                            if (TX2.b(optString2, "ready")) {
                                return new C8916yo2(str2, b.optString("name", str5), str, (String) c1527Or12.c, j);
                            }
                            if (TX2.b(optString2, "uploading")) {
                                obj.N = str2;
                                i2 = i;
                                optLong = b.optLong("received", 0L);
                                optString = b.optString("name", str5);
                            }
                        }
                    }
                }
                obj2 = obj.N;
                EnumC6109na0 enumC6109na0 = EnumC6109na0.X;
                if (obj2 != null) {
                    try {
                        C1103Kp0 c1103Kp03 = (C1103Kp0) c1839Rr1.d(new C5982n41(15, c1839Rr1, new JSONObject().put("name", str5).put("size", j).put("sha256", str).put("mime", (String) c1527Or12.c)));
                        ?? r22 = c1103Kp03.a;
                        if (r22 != 200) {
                            try {
                                return new C8666xo2(b(c1103Kp03), null, null, 6);
                            } catch (C2107Ug1 unused3) {
                                str3 = null;
                            }
                        } else {
                            JSONObject b2 = c1103Kp03.b();
                            try {
                                if (b2 == null) {
                                    return new C8666xo2(enumC6109na0, null, "no body", 2);
                                }
                                String optString3 = b2.optString("file_id");
                                try {
                                    if (optString3.length() == 32) {
                                        for (0; i3 < optString3.length(); i3 + 1) {
                                            char charAt2 = optString3.charAt(i3);
                                            if ('0' <= charAt2) {
                                                i3 = charAt2 < ':' ? i3 + 1 : 0;
                                            }
                                            if ('a' <= charAt2 && charAt2 < 'g') {
                                            }
                                        }
                                        if (optString3 != null) {
                                            return new C8666xo2(enumC6109na0, null, "no file_id", 2);
                                        }
                                        obj.N = optString3;
                                        int i7 = i2;
                                        int optInt = b2.optInt("chunk_bytes", i7);
                                        Integer valueOf = Integer.valueOf(optInt);
                                        if (optInt <= 0) {
                                            valueOf = null;
                                        }
                                        int intValue = valueOf != null ? valueOf.intValue() : i7;
                                        String optString4 = b2.optString("name", str5);
                                        if (!AbstractC2396Xa2.p(optString4)) {
                                            str5 = optString4;
                                        }
                                        i2 = intValue;
                                    }
                                    optString3 = null;
                                    if (optString3 != null) {
                                    }
                                } catch (IOException e2) {
                                    e = e2;
                                    return new C8666xo2(EnumC6109na0.R, null, e.getClass().getSimpleName(), 2);
                                }
                            } catch (C2107Ug1 unused4) {
                                str3 = r22;
                            }
                        }
                    } catch (IOException e3) {
                        e = e3;
                    }
                    return new C8666xo2(EnumC6109na0.P, str3, str3, 6);
                }
                str5 = optString;
                c6916qo1.l(obj.N);
                int i8 = i2 >= 65536 ? 65536 : i2;
                if (optLong >= 0 || optLong > j) {
                    optLong = 0;
                }
                tf = new TF(c1527Or12);
                ug1 = obj;
                while (true) {
                    try {
                        try {
                            if (((Boolean) c6178nr1.a()).booleanValue()) {
                                if (optLong >= j) {
                                    i4 = i8;
                                    c1727Qp1 = null;
                                } else {
                                    i4 = i8;
                                    c1727Qp1 = new C1727Qp1(Long.valueOf(optLong), Integer.valueOf((int) Math.min(i8, j - optLong)));
                                }
                                EnumC6109na0 enumC6109na02 = EnumC6109na0.Z;
                                int i9 = 409;
                                int i10 = 404;
                                try {
                                    if (c1727Qp1 == null) {
                                        break;
                                    }
                                    ug12 = ug1;
                                    try {
                                        long longValue = ((Number) c1727Qp1.N).longValue();
                                        byte[] c3 = tf.c(((Number) c1727Qp1.O).intValue(), longValue);
                                        if (c3 == null) {
                                            try {
                                                r3 = 0;
                                                C8666xo2 c8666xo2 = new C8666xo2(EnumC6109na0.b0, (String) ug12.N, null, 4);
                                                try {
                                                    BU2.c(tf, null);
                                                    return c8666xo2;
                                                } catch (C2107Ug1 unused5) {
                                                    str3 = r3;
                                                    return new C8666xo2(EnumC6109na0.P, str3, str3, 6);
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                tf2 = tf;
                                            }
                                        } else {
                                            int i11 = i4;
                                            String str7 = str4;
                                            TF tf3 = tf;
                                            i5 = i2;
                                            try {
                                                try {
                                                    c1103Kp0 = (C1103Kp0) d(new FG0(this, ug12, longValue, c3, 3));
                                                    try {
                                                        r2 = c1103Kp0.a;
                                                        r3 = 1;
                                                        z3 = true;
                                                        z2 = true;
                                                        z = true;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        tf2 = tf3;
                                                        th = th;
                                                        throw th;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                            }
                                            try {
                                                if (r2 == 200) {
                                                    JSONObject b3 = c1103Kp0.b();
                                                    if (b3 != null) {
                                                        try {
                                                            str6 = str7;
                                                            length = b3.optLong(str6, longValue + c3.length);
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            tf2 = tf3;
                                                        }
                                                    } else {
                                                        str6 = str7;
                                                        length = longValue + c3.length;
                                                    }
                                                    if (length >= 0 && length <= j) {
                                                        optLong = length;
                                                        if (z3) {
                                                            C8666xo2 c8666xo22 = new C8666xo2(enumC6109na0, (String) ug12.N, "received=" + length);
                                                            BU2.c(tf3, null);
                                                            return c8666xo22;
                                                        }
                                                        tf2 = tf3;
                                                        i8 = i11;
                                                        c2 = 0;
                                                    }
                                                    z3 = false;
                                                    if (z3) {
                                                    }
                                                } else {
                                                    str6 = str7;
                                                    tf2 = tf3;
                                                    if (r2 != 409 || C3841eW2.n(c1103Kp0.a()) == null) {
                                                        int i12 = c1103Kp0.a;
                                                        if (i12 != 413) {
                                                            break;
                                                        }
                                                        int length2 = c3.length;
                                                        c2 = 0;
                                                        if (length2 <= 65536) {
                                                            z = false;
                                                        } else {
                                                            i11 = Math.max(65536, Math.min(i11, length2) / 2);
                                                        }
                                                        if (!z) {
                                                            C8666xo2 c8666xo23 = new C8666xo2(enumC6109na0, (String) ug12.N, "413");
                                                            BU2.c(tf2, null);
                                                            return c8666xo23;
                                                        }
                                                        i8 = i11;
                                                    } else {
                                                        long longValue2 = C3841eW2.n(c1103Kp0.a()).longValue();
                                                        if (longValue2 >= 0 && longValue2 <= j) {
                                                            optLong = longValue2;
                                                            if (z2) {
                                                                C8666xo2 c8666xo24 = new C8666xo2(enumC6109na0, (String) ug12.N, "offset");
                                                                BU2.c(tf2, null);
                                                                return c8666xo24;
                                                            }
                                                            i8 = i11;
                                                            c2 = 0;
                                                        }
                                                        z2 = false;
                                                        if (z2) {
                                                        }
                                                    }
                                                }
                                                try {
                                                    l7.j(Long.valueOf(optLong), Long.valueOf(j));
                                                    c1527Or12 = c1527Or1;
                                                    i2 = i5;
                                                    c1839Rr1 = this;
                                                    tf = tf2;
                                                    str4 = str6;
                                                    ug1 = ug12;
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    th = th;
                                                    throw th;
                                                }
                                            } catch (C2107Ug1 unused6) {
                                                str3 = r2;
                                                return new C8666xo2(EnumC6109na0.P, str3, str3, 6);
                                            }
                                        }
                                    } catch (Throwable th8) {
                                        th = th8;
                                        tf2 = tf;
                                    }
                                } catch (IOException e4) {
                                    e = e4;
                                }
                            } else {
                                try {
                                    str3 = null;
                                    C8666xo2 c8666xo25 = new C8666xo2(EnumC6109na0.f0, (String) ug1.N, null, 4);
                                    try {
                                        BU2.c(tf, null);
                                        return c8666xo25;
                                    } catch (C2107Ug1 unused7) {
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                    tf2 = tf;
                                }
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            tf2 = tf;
                        }
                        try {
                            throw th;
                        } finally {
                            try {
                            } catch (C2107Ug1 unused8) {
                                str3 = null;
                                return new C8666xo2(EnumC6109na0.P, str3, str3, 6);
                            }
                        }
                    } catch (IOException e5) {
                        e = e5;
                    }
                }
            }
        }
        i2 = i;
        optString = str5;
        optLong = 0;
        obj2 = obj.N;
        EnumC6109na0 enumC6109na03 = EnumC6109na0.X;
        if (obj2 != null) {
        }
        c6916qo1.l(obj.N);
        if (i2 >= 65536) {
        }
        if (optLong >= 0) {
        }
        optLong = 0;
        tf = new TF(c1527Or12);
        ug1 = obj;
        while (true) {
            if (((Boolean) c6178nr1.a()).booleanValue()) {
            }
            throw th;
            l7.j(Long.valueOf(optLong), Long.valueOf(j));
            c1527Or12 = c1527Or1;
            i2 = i5;
            c1839Rr1 = this;
            tf = tf2;
            str4 = str6;
            ug1 = ug12;
        }
    }
}
