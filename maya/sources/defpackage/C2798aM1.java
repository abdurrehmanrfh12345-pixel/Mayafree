package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* renamed from: aM1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2798aM1 implements InterfaceC8118vc2, InterfaceC7868uc2 {
    public static final TreeMap V = new TreeMap();
    public final int N;
    public volatile String O;
    public final long[] P;
    public final double[] Q;
    public final String[] R;
    public final byte[][] S;
    public final int[] T;
    public int U;

    public C2798aM1(int i) {
        this.N = i;
        int i2 = i + 1;
        this.T = new int[i2];
        this.P = new long[i2];
        this.Q = new double[i2];
        this.R = new String[i2];
        this.S = new byte[i2];
    }

    public static final C2798aM1 g(int i, String str) {
        TreeMap treeMap = V;
        synchronized (treeMap) {
            Map.Entry ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
            if (ceilingEntry == null) {
                C2798aM1 c2798aM1 = new C2798aM1(i);
                c2798aM1.O = str;
                c2798aM1.U = i;
                return c2798aM1;
            }
            treeMap.remove(ceilingEntry.getKey());
            C2798aM1 c2798aM12 = (C2798aM1) ceilingEntry.getValue();
            c2798aM12.O = str;
            c2798aM12.U = i;
            return c2798aM12;
        }
    }

    @Override // defpackage.InterfaceC7868uc2
    public final void B(int i) {
        this.T[i] = 1;
    }

    @Override // defpackage.InterfaceC7868uc2
    public final void E(int i, double d) {
        this.T[i] = 3;
        this.Q[i] = d;
    }

    @Override // defpackage.InterfaceC7868uc2
    public final void b0(int i, long j) {
        this.T[i] = 2;
        this.P[i] = j;
    }

    @Override // defpackage.InterfaceC8118vc2
    public final String c() {
        String str = this.O;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // defpackage.InterfaceC8118vc2
    public final void d(InterfaceC7868uc2 interfaceC7868uc2) {
        int i = this.U;
        if (1 > i) {
            return;
        }
        int i2 = 1;
        while (true) {
            int i3 = this.T[i2];
            if (i3 == 1) {
                interfaceC7868uc2.B(i2);
            } else if (i3 == 2) {
                interfaceC7868uc2.b0(i2, this.P[i2]);
            } else if (i3 == 3) {
                interfaceC7868uc2.E(i2, this.Q[i2]);
            } else if (i3 == 4) {
                String str = this.R[i2];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                interfaceC7868uc2.q(i2, str);
            } else if (i3 == 5) {
                byte[] bArr = this.S[i2];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                interfaceC7868uc2.h0(i2, bArr);
            }
            if (i2 == i) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // defpackage.InterfaceC7868uc2
    public final void h0(int i, byte[] bArr) {
        this.T[i] = 5;
        this.S[i] = bArr;
    }

    public final void m() {
        TreeMap treeMap = V;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.N), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                while (true) {
                    int i = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i;
                }
            }
        }
    }

    @Override // defpackage.InterfaceC7868uc2
    public final void q(int i, String str) {
        this.T[i] = 4;
        this.R[i] = str;
    }
}
