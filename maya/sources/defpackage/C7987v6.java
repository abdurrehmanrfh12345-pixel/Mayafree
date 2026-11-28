package defpackage;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: v6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7987v6 {
    public boolean c;
    public int e;
    public C5260kB1 f;
    public boolean h;
    public int i;
    public String j;
    public C1476Oe2 k;
    public final C1116Ks1 a = new C1116Ks1();
    public final ArrayDeque b = new ArrayDeque();
    public final C4181ft d = AbstractC5607lZ2.a(-1, 0, 6);
    public final ArrayList g = new ArrayList();

    public final void a() {
        synchronized (this) {
            this.e++;
            this.g.clear();
        }
    }

    public final void b() {
        synchronized (this) {
            Iterator it = this.a.b().iterator();
            while (it.hasNext()) {
                this.b.add(new C7487t6((String) it.next(), this.e));
            }
        }
        this.d.o(C0589Fq2.a);
    }

    public final void c(String str) {
        synchronized (this) {
            ((StringBuilder) this.a.d).append(str);
        }
        this.d.o(C0589Fq2.a);
    }

    public final void d() {
        synchronized (this) {
            try {
                this.b.clear();
                ((StringBuilder) this.a.d).setLength(0);
                C1476Oe2 c1476Oe2 = this.k;
                if (c1476Oe2 != null) {
                    c1476Oe2.k();
                }
                this.k = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0103 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x00f9 -> B:11:0x0049). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(C4491h7 c4491h7, CS cs) {
        C7737u6 c7737u6;
        EnumC7579tT enumC7579tT;
        int i;
        C7987v6 c7987v6;
        Throwable th;
        C5260kB1 c5260kB1;
        C7987v6 c7987v62;
        InterfaceC0959Jf0 interfaceC0959Jf0;
        InterfaceC0959Jf0 interfaceC0959Jf02;
        String str;
        boolean z;
        C5260kB1 c5260kB12;
        C4181ft c4181ft;
        String str2;
        if (cs instanceof C7737u6) {
            c7737u6 = (C7737u6) cs;
            int i2 = c7737u6.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7737u6.V = i2 - Integer.MIN_VALUE;
                Object obj = c7737u6.T;
                enumC7579tT = EnumC7579tT.N;
                i = c7737u6.V;
                if (i != 0) {
                    LX2.c(obj);
                    c7987v6 = this;
                    interfaceC0959Jf02 = c4491h7;
                } else if (i == 1) {
                    c5260kB1 = c7737u6.S;
                    interfaceC0959Jf0 = c7737u6.R;
                    c7987v62 = c7737u6.Q;
                    try {
                        LX2.c(obj);
                        synchronized (c7987v62) {
                            try {
                                if (c7987v62.f == c5260kB1) {
                                    c7987v62.f = null;
                                }
                                if (c5260kB1.c()) {
                                    c7987v62.h = true;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                        interfaceC0959Jf02 = interfaceC0959Jf0;
                        c7987v6 = c7987v62;
                    } catch (Throwable th3) {
                        th = th3;
                        synchronized (c7987v62) {
                            try {
                                if (c7987v62.f == c5260kB1) {
                                    c7987v62.f = null;
                                }
                                if (c5260kB1.c()) {
                                    c7987v62.h = true;
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                        throw th;
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    InterfaceC0959Jf0 interfaceC0959Jf03 = c7737u6.R;
                    c7987v6 = c7737u6.Q;
                    LX2.c(obj);
                    interfaceC0959Jf02 = interfaceC0959Jf03;
                }
                do {
                    synchronized (c7987v6) {
                        try {
                            C7487t6 c7487t6 = (C7487t6) c7987v6.b.pollFirst();
                            if (c7487t6 == null || (str = c7487t6.a) == null) {
                                C1116Ks1 c1116Ks1 = c7987v6.a;
                                C1727Qp1 f = c1116Ks1.f();
                                if (f == null) {
                                    str = null;
                                } else {
                                    int intValue = ((Number) f.N).intValue();
                                    Z72 z72 = (Z72) f.O;
                                    StringBuilder sb = (StringBuilder) c1116Ks1.d;
                                    String obj2 = AbstractC1564Pa2.s0(sb.substring(0, intValue)).toString();
                                    sb.delete(0, intValue);
                                    if (obj2.length() == 0) {
                                        obj2 = null;
                                    } else {
                                        c1116Ks1.c = false;
                                        c1116Ks1.e = z72;
                                    }
                                    str = obj2;
                                }
                            }
                            if (str != null) {
                                int i3 = c7987v6.i;
                                c7987v6.i = i3 + 1;
                                if (i3 == 0) {
                                    if (c7487t6 == null) {
                                        Z72 z722 = (Z72) c7987v6.a.e;
                                        if (z722 == null || (str2 = z722.N) == null) {
                                            str2 = "-";
                                        }
                                    } else {
                                        str2 = "drain";
                                    }
                                    c7987v6.j = str2;
                                }
                            }
                            z = str == null ? c7987v6.c : false;
                            if (str == null) {
                                c5260kB12 = null;
                            } else {
                                int i4 = c7487t6 != null ? c7487t6.b : c7987v6.e;
                                c5260kB12 = new C5260kB1(str, i4);
                                c7987v6.f = c5260kB12;
                                if (i4 == c7987v6.e) {
                                    c7987v6.g.add(c5260kB12);
                                }
                            }
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                    if (c5260kB12 != null) {
                        try {
                            c7737u6.Q = c7987v6;
                            c7737u6.R = interfaceC0959Jf02;
                            c7737u6.S = c5260kB12;
                            c7737u6.V = 1;
                            if (interfaceC0959Jf02.j(c5260kB12, c7737u6) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c7987v62 = c7987v6;
                            interfaceC0959Jf0 = interfaceC0959Jf02;
                            c5260kB1 = c5260kB12;
                            synchronized (c7987v62) {
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            c7987v62 = c7987v6;
                            c5260kB1 = c5260kB12;
                            synchronized (c7987v62) {
                            }
                        }
                    } else {
                        if (z) {
                            return C0589Fq2.a;
                        }
                        c4181ft = c7987v6.d;
                        c7737u6.Q = c7987v6;
                        c7737u6.R = interfaceC0959Jf02;
                        c7737u6.S = null;
                        c7737u6.V = 2;
                    }
                } while (c4181ft.r(c7737u6) != enumC7579tT);
                return enumC7579tT;
            }
        }
        c7737u6 = new C7737u6(this, cs);
        Object obj3 = c7737u6.T;
        enumC7579tT = EnumC7579tT.N;
        i = c7737u6.V;
        if (i != 0) {
        }
        do {
            synchronized (c7987v6) {
            }
        } while (c4181ft.r(c7737u6) != enumC7579tT);
        return enumC7579tT;
    }
}
