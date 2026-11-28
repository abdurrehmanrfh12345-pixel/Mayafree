package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class XR1 {
    public final /* synthetic */ int a;

    public /* synthetic */ XR1(int i) {
        this.a = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object, QG1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final WR1 a(InterfaceC6578pS1 interfaceC6578pS1) {
        VR1 d;
        VR1 vr1;
        VR1 vr12;
        boolean z;
        WR1 a;
        switch (this.a) {
            case 0:
                return new WR1(interfaceC6578pS1.e().a(interfaceC6578pS1.e().c), interfaceC6578pS1.j().a(interfaceC6578pS1.j().d), interfaceC6578pS1.k() == 1);
            case 1:
                return TY2.c(interfaceC6578pS1, C8356wZ2.b0);
            case 2:
                return TY2.c(interfaceC6578pS1, C3841eW2.d0);
            default:
                WR1 c = interfaceC6578pS1.c();
                if (c == null) {
                    return TY2.c(interfaceC6578pS1, C8356wZ2.b0);
                }
                boolean a2 = interfaceC6578pS1.a();
                VR1 vr13 = c.b;
                VR1 vr14 = c.a;
                if (a2) {
                    d = TY2.d(interfaceC6578pS1, interfaceC6578pS1.e(), vr14);
                    vr1 = d;
                    vr12 = vr13;
                    vr13 = vr14;
                } else {
                    d = TY2.d(interfaceC6578pS1, interfaceC6578pS1.j(), vr13);
                    vr1 = vr14;
                    vr12 = d;
                }
                if (!TX2.b(d, vr13)) {
                    boolean z2 = true;
                    if (interfaceC6578pS1.k() != 1 && (interfaceC6578pS1.k() != 3 || vr1.b <= vr12.b)) {
                        z2 = false;
                    }
                    c = new WR1(vr1, vr12, z2);
                    boolean z3 = false;
                    VR1 vr15 = c.a;
                    long j = vr15.c;
                    VR1 vr16 = c.b;
                    if (j == vr16.c) {
                        if (vr15.b == vr16.b) {
                            z = true;
                            if (z) {
                                String str = interfaceC6578pS1.b().f.a.a.N;
                                if (interfaceC6578pS1.m() <= 1 && interfaceC6578pS1.c() != null) {
                                    if (!(str.length() == 0)) {
                                        SR1 b = interfaceC6578pS1.b();
                                        String str2 = b.f.a.a.N;
                                        int length = str2.length();
                                        int i = b.c;
                                        if (i == 0) {
                                            int b2 = X03.b(0, str2);
                                            a = interfaceC6578pS1.a() ? WR1.a(c, TY2.h(c.a, b, b2), null, true, 2) : WR1.a(c, null, TY2.h(c.b, b, b2), false, 1);
                                        } else if (i == length) {
                                            int c2 = X03.c(length, str2);
                                            a = interfaceC6578pS1.a() ? WR1.a(c, TY2.h(c.a, b, c2), null, false, 2) : WR1.a(c, null, TY2.h(c.b, b, c2), true, 1);
                                        } else {
                                            WR1 c3 = interfaceC6578pS1.c();
                                            if (c3 != null && c3.c) {
                                                z3 = true;
                                            }
                                            int c4 = interfaceC6578pS1.a() ^ z3 ? X03.c(i, str2) : X03.b(i, str2);
                                            a = interfaceC6578pS1.a() ? WR1.a(c, TY2.h(c.a, b, c4), null, z3, 2) : WR1.a(c, null, TY2.h(c.b, b, c4), z3, 1);
                                        }
                                        c = a;
                                    }
                                }
                            }
                        }
                        z = false;
                        if (z) {
                        }
                    } else {
                        boolean z4 = c.c;
                        if ((z4 ? vr15 : vr16).b == 0) {
                            if (z4) {
                                vr15 = vr16;
                            }
                            if (interfaceC6578pS1.d().f.a.a.N.length() == vr15.b) {
                                ?? obj = new Object();
                                obj.N = true;
                                interfaceC6578pS1.l(new C4211g00(obj, 2));
                                z = obj.N;
                                if (z) {
                                }
                            }
                        }
                        z = false;
                        if (z) {
                        }
                    }
                }
                return c;
        }
    }
}
