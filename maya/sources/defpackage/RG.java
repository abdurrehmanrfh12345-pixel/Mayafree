package defpackage;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public final class RG {
    public long A;
    public int B;
    public final Set a;
    public final long b;
    public final long c;
    public final long d;
    public final DE1 e;
    public final InterfaceC0543Ff0 f;
    public final String g;
    public EnumC7155rm h;
    public long i;
    public boolean j;
    public boolean k;
    public long l;
    public long m;
    public boolean n;
    public boolean o;
    public EnumC1463Ob1 p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public boolean v;
    public boolean w;
    public E7 x;
    public final int[] y;
    public long z;

    public RG(Set set, long j, long j2, InterfaceC0543Ff0 interfaceC0543Ff0, String str, int i) {
        j = (i & 4) != 0 ? 15000L : j;
        j2 = (i & 8) != 0 ? 25000L : j2;
        CE1 ce1 = DE1.N;
        interfaceC0543Ff0 = (i & 32) != 0 ? null : interfaceC0543Ff0;
        str = (i & 64) != 0 ? "" : str;
        this.a = set;
        this.b = 700L;
        this.c = j;
        this.d = j2;
        this.e = ce1;
        this.f = interfaceC0543Ff0;
        this.g = str;
        this.B = 1;
        this.m = j2 > j ? j + ce1.i((j2 - j) + 1) : j;
        this.y = new int[QG.a.d()];
        this.z = -1L;
        this.A = -4611686018427387904L;
    }

    public final void a(EnumC7405sm enumC7405sm, String str, long j) {
        E7 e7 = this.x;
        if (e7 != null) {
            b(e7, "superseded");
        }
        this.x = new E7(enumC7405sm, j, str);
    }

    public final void b(E7 e7, String str) {
        if (this.x == e7) {
            this.x = null;
        }
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.f;
        if (interfaceC0543Ff0 != null) {
            String str2 = ((EnumC7405sm) e7.P).N;
            String str3 = this.g;
            String concat = str3.length() == 0 ? "" : " at=".concat(str3);
            StringBuilder o = AbstractC8195vw.o("AVATAR cue dropped cue=", str2, " why=", str, " reason=");
            o.append((String) e7.N);
            o.append(concat);
            interfaceC0543Ff0.l(o.toString());
        }
    }

    public final EnumC7155rm c(int i, long j) {
        E7 e7 = this.x;
        if (e7 == null) {
            return null;
        }
        EnumC7405sm enumC7405sm = (EnumC7405sm) e7.P;
        List list = enumC7405sm.O;
        boolean z = i == 5;
        int ordinal = enumC7405sm.ordinal();
        int size = list.size();
        boolean z2 = false;
        for (int i2 = 0; i2 < size; i2++) {
            int[] iArr = this.y;
            int size2 = (iArr[ordinal] + i2) % list.size();
            EnumC7155rm enumC7155rm = (EnumC7155rm) list.get(size2);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            while (enumC7155rm != null) {
                Set set = this.a;
                String str = enumC7155rm.N;
                if (set.contains(str)) {
                    break;
                }
                if (!linkedHashSet.add(str)) {
                    break;
                }
                String str2 = enumC7155rm.P;
                if (str2 != null) {
                    EnumC7155rm.R.getClass();
                    enumC7155rm = C0767Hj0.B(str2);
                } else {
                    enumC7155rm = null;
                }
            }
            enumC7155rm = null;
            if (enumC7155rm != null && !enumC7155rm.O) {
                if (z) {
                    EnumC7155rm.R.getClass();
                    if (!EnumC7155rm.Y.contains(enumC7155rm)) {
                        z2 = true;
                    }
                }
                if (enumC7155rm == this.h && this.j) {
                    b(e7, "same_clip");
                    return null;
                }
                iArr[ordinal] = (size2 + 1) % list.size();
                this.x = null;
                d(enumC7155rm, j, (String) e7.N, 3);
                EnumC7155rm.R.getClass();
                this.k = EnumC7155rm.Y.contains(enumC7155rm);
                return enumC7155rm;
            }
        }
        if (!z2) {
            b(e7, "no_clip");
        }
        return null;
    }

    public final void d(EnumC7155rm enumC7155rm, long j, String str, int i) {
        InterfaceC0543Ff0 interfaceC0543Ff0;
        String str2;
        EnumC7155rm enumC7155rm2 = this.h;
        if (enumC7155rm != enumC7155rm2 && (interfaceC0543Ff0 = this.f) != null) {
            if (enumC7155rm2 == null || (str2 = enumC7155rm2.N) == null) {
                str2 = "-";
            }
            String str3 = enumC7155rm.N;
            String str4 = this.g;
            String concat = str4.length() == 0 ? "" : " at=".concat(str4);
            StringBuilder o = AbstractC8195vw.o("AVATAR clip ", str2, " -> ", str3, " reason=");
            o.append(str);
            o.append(concat);
            interfaceC0543Ff0.l(o.toString());
        }
        this.o = false;
        this.h = enumC7155rm;
        this.i = j;
        this.B = i;
        this.j = !enumC7155rm.O;
        this.k = false;
        if (enumC7155rm == EnumC7155rm.Z) {
            this.l = j;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC7155rm e(int i, EnumC1463Ob1 enumC1463Ob1, long j) {
        EnumC7155rm enumC7155rm;
        Set set;
        C1727Qp1 b;
        EnumC1463Ob1 enumC1463Ob12;
        EnumC7155rm enumC7155rm2;
        String str;
        int ordinal;
        List list;
        C1727Qp1 b2;
        EnumC7155rm c;
        C1727Qp1 b3;
        int i2;
        EnumC7155rm c2;
        int C = AbstractC8195vw.C(i);
        if (C == 0) {
            enumC7155rm = EnumC7155rm.a0;
        } else if (C == 1) {
            enumC7155rm = enumC1463Ob1 == EnumC1463Ob1.Q ? EnumC7155rm.b0 : EnumC7155rm.Z;
        } else if (C == 2) {
            enumC7155rm = EnumC7155rm.c0;
        } else if (C == 3) {
            enumC7155rm = EnumC7155rm.d0;
        } else if (C == 4) {
            int ordinal2 = enumC1463Ob1.ordinal();
            if (ordinal2 == 0) {
                enumC7155rm = EnumC7155rm.f0;
            } else if (ordinal2 == 1) {
                enumC7155rm = EnumC7155rm.e0;
            } else if (ordinal2 == 2) {
                enumC7155rm = EnumC7155rm.h0;
            } else {
                if (ordinal2 != 3) {
                    throw new RuntimeException();
                }
                enumC7155rm = EnumC7155rm.g0;
            }
        } else {
            if (C != 5) {
                throw new RuntimeException();
            }
            enumC7155rm = EnumC7155rm.Z;
        }
        Set set2 = this.a;
        EnumC7155rm c3 = MZ2.c(enumC7155rm, set2);
        if (c3 == null) {
            return null;
        }
        if (i != 3) {
            this.z = -1L;
        } else if (this.z < 0) {
            this.z = j;
        }
        boolean z = false;
        boolean z2 = (i == 1 || i == 6) ? false : true;
        E7 e7 = this.x;
        if (e7 != null) {
            if (z2) {
                set = set2;
                if (j - e7.O > 6000) {
                    b(e7, "stale");
                }
                if (this.j && this.h != null) {
                    if (i == 5 || this.k) {
                        return (this.x != null || !((i2 = this.B) == 2 || i2 == 3) || j - this.i < 1500 || (c2 = c(i, j)) == null) ? this.h : c2;
                    }
                    this.j = false;
                    this.k = false;
                }
                if ((i != 3 || i == 5) && !this.n) {
                    this.n = true;
                    EnumC7155rm.R.getClass();
                    b = MZ2.b(this.r, EnumC7155rm.T, set);
                    if (b != null) {
                        EnumC7155rm enumC7155rm3 = (EnumC7155rm) b.N;
                        this.r = ((Number) b.O).intValue();
                        if (!enumC7155rm3.O && enumC7155rm3 != this.h) {
                            d(enumC7155rm3, j, "greet", 4);
                            return enumC7155rm3;
                        }
                    }
                }
                if (this.v) {
                    this.v = false;
                    if (i != 5) {
                        EnumC7155rm.R.getClass();
                        C1727Qp1 b4 = MZ2.b(this.u, EnumC7155rm.W, set);
                        if (b4 != null) {
                            EnumC7155rm enumC7155rm4 = (EnumC7155rm) b4.N;
                            this.u = ((Number) b4.O).intValue();
                            if (!enumC7155rm4.O) {
                                d(enumC7155rm4, j, "tap", 4);
                                return enumC7155rm4;
                            }
                        }
                    }
                }
                if (i == 1 && this.w) {
                    this.w = false;
                    this.n = false;
                    EnumC7155rm.R.getClass();
                    b3 = MZ2.b(0, EnumC7155rm.X, set);
                    if (b3 != null) {
                        EnumC7155rm enumC7155rm5 = (EnumC7155rm) b3.N;
                        if (!enumC7155rm5.O) {
                            d(enumC7155rm5, j, "sleep", 4);
                            return enumC7155rm5;
                        }
                    }
                }
                if (i != 1) {
                    this.w = true;
                }
                if (i == 1) {
                    this.n = false;
                }
                if (this.x == null && (c = c(i, j)) != null) {
                    return c;
                }
                enumC1463Ob12 = this.p;
                if (enumC1463Ob12 != null && enumC1463Ob12 != enumC1463Ob1) {
                    z = true;
                }
                this.p = enumC1463Ob1;
                if (z && z2 && i != 5) {
                    ordinal = enumC1463Ob1.ordinal();
                    if (ordinal != 0) {
                        EnumC7155rm.R.getClass();
                        list = EnumC7155rm.U;
                    } else if (ordinal == 1) {
                        EnumC7155rm.R.getClass();
                        list = EnumC7155rm.V;
                    } else {
                        if (ordinal != 2 && ordinal != 3) {
                            throw new RuntimeException();
                        }
                        list = H30.N;
                    }
                    EnumC1463Ob1 enumC1463Ob13 = EnumC1463Ob1.N;
                    b2 = MZ2.b(enumC1463Ob1 != enumC1463Ob13 ? this.s : this.t, list, set);
                    if (b2 != null) {
                        EnumC7155rm enumC7155rm6 = (EnumC7155rm) b2.N;
                        int intValue = ((Number) b2.O).intValue();
                        if (enumC1463Ob1 == enumC1463Ob13) {
                            this.s = intValue;
                        } else {
                            this.t = intValue;
                        }
                        if (!enumC7155rm6.O && enumC7155rm6 != this.h) {
                            d(enumC7155rm6, j, "mood_".concat(enumC1463Ob1.name().toLowerCase(Locale.ROOT)), 4);
                            return enumC7155rm6;
                        }
                    }
                }
                enumC7155rm2 = this.h;
                if (c3 == enumC7155rm2) {
                    if (enumC7155rm2 != null && !this.o && j - this.i < this.b) {
                        return enumC7155rm2;
                    }
                    switch (i) {
                        case 1:
                            str = "DORMANT";
                            break;
                        case 2:
                            str = "WAKING";
                            break;
                        case 3:
                            str = "HEARING";
                            break;
                        case 4:
                            str = "THINKING";
                            break;
                        case 5:
                            str = "SPEAKING";
                            break;
                        case 6:
                            str = "FAULT";
                            break;
                        default:
                            throw null;
                    }
                    d(c3, j, "phase_".concat(str.toLowerCase(Locale.ROOT)), 1);
                    return c3;
                }
                if (c3 == EnumC7155rm.c0) {
                    long j2 = this.z;
                    if (j2 >= 0 && j - j2 >= 5000 && j - this.A >= 8000) {
                        this.A = j;
                        EnumC7155rm c4 = MZ2.c(EnumC7155rm.p0, set);
                        if (c4 != null && !c4.O) {
                            d(c4, j, "listening_nod", 2);
                            return c4;
                        }
                    }
                }
                EnumC7155rm enumC7155rm7 = EnumC7155rm.Z;
                if (c3 == enumC7155rm7 && j - this.l >= this.m) {
                    this.l = j;
                    long j3 = this.d;
                    long j4 = this.c;
                    if (j3 > j4) {
                        j4 += this.e.i((j3 - j4) + 1);
                    }
                    this.m = j4;
                    EnumC7155rm.R.getClass();
                    C1727Qp1 b5 = MZ2.b(this.q, EnumC7155rm.S, set);
                    if (b5 != null) {
                        EnumC7155rm enumC7155rm8 = (EnumC7155rm) b5.N;
                        this.q = ((Number) b5.O).intValue();
                        if (enumC7155rm8 != enumC7155rm7) {
                            d(enumC7155rm8, j, "idle_break", 2);
                            return enumC7155rm8;
                        }
                    }
                }
                return this.h;
            }
            b(e7, i == 6 ? "fault" : "asleep");
        }
        set = set2;
        if (this.j) {
            if (i == 5) {
            }
            if (this.x != null) {
            }
        }
        if (i != 3) {
        }
        this.n = true;
        EnumC7155rm.R.getClass();
        b = MZ2.b(this.r, EnumC7155rm.T, set);
        if (b != null) {
        }
        if (this.v) {
        }
        if (i == 1) {
            this.w = false;
            this.n = false;
            EnumC7155rm.R.getClass();
            b3 = MZ2.b(0, EnumC7155rm.X, set);
            if (b3 != null) {
            }
        }
        if (i != 1) {
        }
        if (i == 1) {
        }
        if (this.x == null) {
        }
        enumC1463Ob12 = this.p;
        if (enumC1463Ob12 != null) {
            z = true;
        }
        this.p = enumC1463Ob1;
        if (z) {
            ordinal = enumC1463Ob1.ordinal();
            if (ordinal != 0) {
            }
            EnumC1463Ob1 enumC1463Ob132 = EnumC1463Ob1.N;
            b2 = MZ2.b(enumC1463Ob1 != enumC1463Ob132 ? this.s : this.t, list, set);
            if (b2 != null) {
            }
        }
        enumC7155rm2 = this.h;
        if (c3 == enumC7155rm2) {
        }
    }
}
