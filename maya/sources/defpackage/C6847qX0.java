package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: qX0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6847qX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ MayaForegroundService T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6847qX0(MayaForegroundService mayaForegroundService, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6847qX0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6847qX0 c6847qX0 = new C6847qX0(this.T, cs);
        c6847qX0.S = obj;
        return c6847qX0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:165:0x00b9, code lost:
    
        if ((r9 - r5.h) <= 800) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0099, code lost:
    
        if ((r9 - r7.f) > (r7.g ? 4000 : 1500)) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0175 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0212  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0032 -> B:5:0x0035). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        String str;
        boolean z;
        C7748u82 c7748u82;
        C5482l41 c5482l41;
        boolean z2;
        double d;
        int i;
        boolean z3;
        C6847qX0 c6847qX0 = this;
        int i2 = 1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i3 = c6847qX0.R;
        if (i3 == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) c6847qX0.S;
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
            }
            return C0589Fq2.a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        interfaceC7329sT = (InterfaceC7329sT) c6847qX0.S;
        LX2.c(obj);
        MayaForegroundService mayaForegroundService = c6847qX0.T;
        C4843iW0 c4843iW0 = mayaForegroundService.I3;
        if (c4843iW0 != null) {
            U41 u41 = mayaForegroundService.O;
            C5482l41 Q = u41 != null ? u41.Q() : null;
            long currentTimeMillis = System.currentTimeMillis();
            synchronized (mayaForegroundService.H3) {
                QC qc = c4843iW0.c;
                str = qc != null ? qc.b : null;
                if (str == null) {
                    str = "";
                }
            }
            if (Q != null) {
                long j = Q.c;
                if (j != c4843iW0.g) {
                    c4843iW0.g = j;
                    c4843iW0.h = currentTimeMillis;
                }
            }
            if (Q != null && Q.a == c4843iW0.a && !Q.e) {
                long j2 = Q.b;
                if (j2 != 0) {
                    if (!Q.d) {
                        if (Q.c < j2 - 2400) {
                            if (!Q.h) {
                            }
                        }
                    }
                    z = false;
                } else if (Q.d) {
                }
                c7748u82 = c4843iW0.b;
                long j3 = Q == null ? Q.c : 0L;
                long j4 = Q == null ? Q.b : 0L;
                c7748u82.getClass();
                int length = str.length();
                if (z) {
                    c7748u82.d = true;
                }
                if (c7748u82.d) {
                    c7748u82.c = length;
                } else if (j4 > 0) {
                    long m = BU2.m(j3, 0L, j4);
                    c5482l41 = Q;
                    double d2 = m;
                    int floor = (int) Math.floor((d2 / j4) * length);
                    if (c7748u82.a) {
                        floor = Math.min(floor, (int) Math.floor((d2 / 48000.0d) * c7748u82.b));
                    }
                    if (floor < length) {
                        if (floor > 0) {
                            if (floor >= str.length()) {
                                floor = str.length();
                            } else if (!AbstractC5857mZ2.c(str.charAt(floor))) {
                                int i4 = floor - 1;
                                while (i4 >= 0 && !AbstractC5857mZ2.c(str.charAt(i4))) {
                                    i4--;
                                }
                                if (i4 >= 0) {
                                    floor = i4;
                                } else {
                                    for (int i5 = 0; i5 < str.length(); i5++) {
                                        if (AbstractC5857mZ2.c(str.charAt(i5))) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                        floor = 0;
                    } else {
                        floor = length;
                    }
                    int max = Math.max(c7748u82.c, floor);
                    if (max <= length) {
                        length = max;
                    }
                    c7748u82.c = length;
                    synchronized (mayaForegroundService.H3) {
                        z2 = length != c4843iW0.e;
                        c4843iW0.e = length;
                    }
                    if (z2 || z) {
                        if (z && c5482l41 != null) {
                            C5482l41 c5482l412 = c5482l41;
                            if (c5482l412.a == c4843iW0.a && !c5482l412.e && c5482l412.b > 0 && str.length() > 0) {
                                C3165bp1 c3165bp1 = mayaForegroundService.J3;
                                int length2 = str.length();
                                long j5 = c5482l412.b;
                                c3165bp1.getClass();
                                double d3 = j5 / 48000.0d;
                                if (length2 >= 20 && d3 >= 1.5d) {
                                    c3165bp1.a = (BU2.j(length2 / d3, 6.0d, 40.0d) * 0.3d) + (c3165bp1.a * 0.7d);
                                }
                            }
                        }
                        if (z) {
                            synchronized (mayaForegroundService.H3) {
                                if (mayaForegroundService.I3 == c4843iW0) {
                                    mayaForegroundService.I3 = null;
                                }
                            }
                        }
                        mayaForegroundService.O1();
                        int i6 = c4843iW0.f;
                        if (i6 >= 0) {
                            C6139nh2 c6139nh2 = C6139nh2.a;
                            if (!z && str.length() != 0) {
                                d = length / str.length();
                                C6139nh2.l(i6, d);
                            }
                            d = 1.0d;
                            C6139nh2.l(i6, d);
                        }
                    }
                    i = 1;
                    z3 = !z;
                } else {
                    int i7 = c7748u82.c;
                    if (i7 <= length) {
                        length = i7;
                    }
                }
                c5482l41 = Q;
                synchronized (mayaForegroundService.H3) {
                }
            }
            z = true;
            c7748u82 = c4843iW0.b;
            if (Q == null) {
            }
            if (Q == null) {
            }
            c7748u82.getClass();
            int length3 = str.length();
            if (z) {
            }
            if (c7748u82.d) {
            }
            c5482l41 = Q;
            synchronized (mayaForegroundService.H3) {
            }
        } else {
            i = i2;
            z3 = false;
        }
        if (z3) {
            c6847qX0 = this;
            i2 = i;
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
                c6847qX0.S = interfaceC7329sT;
                c6847qX0.R = i2;
                if (AbstractC4040fJ2.d(50L, c6847qX0) == enumC7579tT) {
                    return enumC7579tT;
                }
                MayaForegroundService mayaForegroundService2 = c6847qX0.T;
                C4843iW0 c4843iW02 = mayaForegroundService2.I3;
                if (c4843iW02 != null) {
                }
                if (z3) {
                }
            }
        }
        return C0589Fq2.a;
    }
}
