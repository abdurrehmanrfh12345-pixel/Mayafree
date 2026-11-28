package defpackage;

/* renamed from: kB1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5260kB1 {
    public final String a;
    public final int b;
    public int c = 1;
    public int d;

    public C5260kB1(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final synchronized int a() {
        int i;
        try {
            int C = AbstractC8195vw.C(this.c);
            i = 1;
            if (C == 0) {
                this.c = 4;
            } else if (C != 1) {
                i = 3;
                if (C != 2) {
                    if (C != 3) {
                        throw new RuntimeException();
                    }
                    i = 4;
                }
            } else {
                this.c = 4;
                i = 2;
            }
        } finally {
        }
        return i;
    }

    public final synchronized boolean b() {
        return this.c == 4;
    }

    public final synchronized boolean c() {
        return this.c == 3;
    }
}
