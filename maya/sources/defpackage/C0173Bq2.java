package defpackage;

/* renamed from: Bq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0173Bq2 {
    public final int a = 100000;
    public C7700tx0 b;
    public C7700tx0 c;
    public int d;
    public Long e;
    public boolean f;

    /* JADX WARN: Removed duplicated region for block: B:31:0x0070 A[LOOP:0: B:26:0x0060->B:31:0x0070, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075 A[EDGE_INSN: B:32:0x0075->B:33:0x0075 BREAK  A[LOOP:0: B:26:0x0060->B:31:0x0070], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(C0669Gk2 c0669Gk2) {
        C7700tx0 c7700tx0;
        C0669Gk2 c0669Gk22;
        this.f = false;
        C7700tx0 c7700tx02 = this.b;
        if (c0669Gk2.equals(c7700tx02 != null ? (C0669Gk2) c7700tx02.P : null)) {
            return;
        }
        C9119zd c9119zd = c0669Gk2.a;
        String str = c9119zd.N;
        C7700tx0 c7700tx03 = this.b;
        if (TX2.b(str, (c7700tx03 == null || (c0669Gk22 = (C0669Gk2) c7700tx03.P) == null) ? null : c0669Gk22.a.N)) {
            C7700tx0 c7700tx04 = this.b;
            if (c7700tx04 == null) {
                return;
            }
            c7700tx04.P = c0669Gk2;
            return;
        }
        this.b = new C7700tx0(16, this.b, c0669Gk2);
        this.c = null;
        int length = c9119zd.N.length() + this.d;
        this.d = length;
        if (length > this.a) {
            C7700tx0 c7700tx05 = this.b;
            if ((c7700tx05 != null ? (C7700tx0) c7700tx05.O : null) == null) {
                return;
            }
            while (true) {
                if (c7700tx05 != null) {
                    C7700tx0 c7700tx06 = (C7700tx0) c7700tx05.O;
                    if (c7700tx06 != null) {
                        c7700tx0 = (C7700tx0) c7700tx06.O;
                        if (c7700tx0 != null) {
                            break;
                        } else {
                            c7700tx05 = (C7700tx0) c7700tx05.O;
                        }
                    }
                }
                c7700tx0 = null;
                if (c7700tx0 != null) {
                }
            }
            if (c7700tx05 == null) {
                return;
            }
            c7700tx05.O = null;
        }
    }
}
