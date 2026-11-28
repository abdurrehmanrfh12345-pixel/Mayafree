package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class V11 implements InterfaceC1151Lb0 {
    public final /* synthetic */ QG1 N;
    public final /* synthetic */ QG1 O;
    public final /* synthetic */ QG1 P;
    public final /* synthetic */ UG1 Q;
    public final /* synthetic */ UG1 R;
    public final /* synthetic */ UG1 S;
    public final /* synthetic */ SG1 T;
    public final /* synthetic */ SG1 U;
    public final /* synthetic */ MayaForegroundService V;
    public final /* synthetic */ QG1 W;
    public final /* synthetic */ UG1 X;
    public final /* synthetic */ UG1 Y;
    public final /* synthetic */ UG1 Z;
    public final /* synthetic */ M31 a0;

    public V11(QG1 qg1, QG1 qg12, QG1 qg13, UG1 ug1, UG1 ug12, UG1 ug13, SG1 sg1, SG1 sg12, MayaForegroundService mayaForegroundService, QG1 qg14, UG1 ug14, UG1 ug15, UG1 ug16, M31 m31) {
        this.N = qg1;
        this.O = qg12;
        this.P = qg13;
        this.Q = ug1;
        this.R = ug12;
        this.S = ug13;
        this.T = sg1;
        this.U = sg12;
        this.V = mayaForegroundService;
        this.W = qg14;
        this.X = ug14;
        this.Y = ug15;
        this.Z = ug16;
        this.a0 = m31;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x014b, code lost:
    
        if (defpackage.TX2.b((r15 == null || (r14 = r15.a) == null) ? null : r14.a, r2.Z.N) == false) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // defpackage.InterfaceC1151Lb0
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(C1727Qp1 c1727Qp1, CS cs) {
        T11 t11;
        int i;
        C0996Jo1 c0996Jo1;
        EnumC1719Qn1 enumC1719Qn1;
        int i2;
        V11 v11;
        int i3;
        QY1 qy1;
        M31 m31;
        C6906qm c6906qm;
        if (cs instanceof T11) {
            t11 = (T11) cs;
            int i4 = t11.U;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                t11.U = i4 - Integer.MIN_VALUE;
                Object obj = t11.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = t11.U;
                c0996Jo1 = null;
                if (i != 0) {
                    LX2.c(obj);
                    V41 v41 = (V41) c1727Qp1.N;
                    EnumC2336Wl2 enumC2336Wl2 = (EnumC2336Wl2) c1727Qp1.O;
                    boolean z = v41.X;
                    EnumC8263wC1 enumC8263wC1 = EnumC8263wC1.P;
                    this.N.N = v41.U || (z && AbstractC1508Om2.a(enumC2336Wl2, enumC8263wC1));
                    this.O.N = v41.L;
                    this.P.N = v41.a0;
                    this.Q.N = AbstractC5821mQ2.b(v41.M);
                    EnumC1719Qn1[] values = EnumC1719Qn1.values();
                    int length = values.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length) {
                            enumC1719Qn1 = null;
                            break;
                        }
                        enumC1719Qn1 = values[i5];
                        if (TX2.b(enumC1719Qn1.N, v41.N)) {
                            break;
                        }
                        i5++;
                    }
                    if (enumC1719Qn1 == null) {
                        enumC1719Qn1 = EnumC1719Qn1.S;
                    }
                    this.R.N = enumC1719Qn1;
                    this.S.N = AbstractC6087nU2.b(v41.P, v41.Q, new Integer(v41.R), Boolean.valueOf(v41.S));
                    this.T.N = v41.O;
                    this.U.N = v41.T;
                    MayaForegroundService mayaForegroundService = this.V;
                    boolean z2 = v41.X && AbstractC1508Om2.a(enumC2336Wl2, enumC8263wC1) && (!AbstractC3211c03.a(mayaForegroundService.getApplicationContext()) || v41.Z) && !(AbstractC4088fV2.f(mayaForegroundService.getApplicationContext()).b() ^ true);
                    QG1 qg1 = this.W;
                    boolean z3 = qg1.N;
                    UG1 ug1 = this.Y;
                    UG1 ug12 = this.X;
                    String str = v41.V;
                    if (z2 != z3 || !TX2.b(str, ug12.N) || enumC2336Wl2 != ug1.N) {
                        i2 = ug1.N == null ? 1 : 0;
                        qg1.N = z2;
                        ug12.N = str;
                        ug1.N = enumC2336Wl2;
                        if (z2) {
                            LV lv = AbstractC7349sY.b;
                            U11 u11 = new U11(mayaForegroundService, ug12, enumC2336Wl2, null);
                            t11.Q = this;
                            t11.R = i2;
                            t11.U = 1;
                            obj = KX2.h(lv, u11, t11);
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            v11 = this;
                            i3 = i2;
                        } else {
                            v11 = this;
                            qy1 = null;
                            if (i2 == 0) {
                            }
                            v11.Z.N = (qy1 != null || (c6906qm = qy1.a) == null) ? null : c6906qm.a;
                            m31 = v11.a0;
                            if (qy1 != null) {
                                LV lv2 = AbstractC7349sY.b;
                                S11 s11 = new S11(v11.V, qy1, null);
                                t11.Q = m31;
                                t11.U = 2;
                                obj = KX2.h(lv2, s11, t11);
                                if (obj == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                c0996Jo1 = (C0996Jo1) obj;
                            }
                            if (c0996Jo1 != m31.g) {
                            }
                        }
                    }
                    return C0589Fq2.a;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    m31 = (M31) t11.Q;
                    LX2.c(obj);
                    c0996Jo1 = (C0996Jo1) obj;
                    if (c0996Jo1 != m31.g) {
                        boolean z4 = m31.d != null;
                        if (z4) {
                            m31.c();
                        }
                        C0996Jo1 c0996Jo12 = m31.g;
                        if (c0996Jo12 != null) {
                            c0996Jo12.b();
                            c0996Jo12.c.i();
                        }
                        m31.g = c0996Jo1;
                        if (z4) {
                            m31.e(m31.h, m31.i);
                        }
                    }
                    return C0589Fq2.a;
                }
                i3 = t11.R;
                v11 = (V11) t11.Q;
                LX2.c(obj);
                qy1 = (QY1) obj;
                i2 = i3;
                if (i2 == 0) {
                }
                v11.Z.N = (qy1 != null || (c6906qm = qy1.a) == null) ? null : c6906qm.a;
                m31 = v11.a0;
                if (qy1 != null) {
                }
                if (c0996Jo1 != m31.g) {
                }
                return C0589Fq2.a;
            }
        }
        t11 = new T11(this, cs);
        Object obj2 = t11.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = t11.U;
        c0996Jo1 = null;
        if (i != 0) {
        }
        qy1 = (QY1) obj2;
        i2 = i3;
        if (i2 == 0) {
        }
        v11.Z.N = (qy1 != null || (c6906qm = qy1.a) == null) ? null : c6906qm.a;
        m31 = v11.a0;
        if (qy1 != null) {
        }
        if (c0996Jo1 != m31.g) {
        }
        return C0589Fq2.a;
    }
}
