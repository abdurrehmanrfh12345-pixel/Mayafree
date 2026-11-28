package defpackage;

/* renamed from: Gx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0721Gx2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ C1552Ox2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0721Gx2(C1552Ox2 c1552Ox2, CS cs) {
        super(2, cs);
        this.S = c1552Ox2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0721Gx2 c0721Gx2 = (C0721Gx2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c0721Gx2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0721Gx2 c0721Gx2 = new C0721Gx2(this.S, cs);
        c0721Gx2.R = obj;
        return c0721Gx2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d9  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        int i;
        int i2;
        C4862ib A;
        LX2.c(obj);
        try {
            rk1 = AbstractC4586hU2.a(this.S.a);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        IE2 ie2 = (IE2) rk1;
        C4804iM1 c4804iM1 = new C4804iM1(ie2 == null ? new IE2() : ie2, 4);
        long currentTimeMillis = System.currentTimeMillis();
        IE2 ie22 = (IE2) c4804iM1.O;
        if (ie22.a) {
            long j = ie22.b;
            if (currentTimeMillis < j) {
                i = 0;
                c4804iM1.O = C4804iM1.w(c4804iM1, ie22, currentTimeMillis, 0, 0, 0, null, 60);
                A = null;
                i2 = 2;
            } else {
                i = 0;
                int i3 = ie22.c - 1;
                i2 = 2;
                long l = 259200000 << BU2.l(i3, 0, 2);
                long j2 = currentTimeMillis - j;
                if (j2 >= l) {
                    StringBuilder f = AbstractC8232w42.f(j2 / 3600000, "after_h=", " ttl_h=");
                    f.append(l / 3600000);
                    A = c4804iM1.A("reprobe", f.toString());
                }
            }
            this.S.A1 = c4804iM1;
            this.S.M2 = true;
            if (A != null) {
                this.S.getClass();
                C1552Ox2.q0(C1552Ox2.s0(A, Float.NaN));
                try {
                    this.S.a.getApplicationContext().getSharedPreferences("maya_barge_words_only", i).edit().putString("state", C0779Hm0.e((IE2) c4804iM1.O)).apply();
                } catch (Throwable unused) {
                }
            }
            IE2 ie23 = (IE2) c4804iM1.O;
            C1552Ox2 c1552Ox2 = this.S;
            String str = !ie23.a ? "on" : "off";
            int i4 = ie23.c;
            int i5 = ie23.d;
            int l2 = 10 << BU2.l(i4 - 1, i, i2);
            int size = ie23.g.size();
            String e = !ie23.a ? AT0.e((currentTimeMillis - ie23.b) / 3600000, " since_h=") : "";
            String str2 = ie2 != null ? "none" : "1";
            StringBuilder q = AbstractC5894mj.q("BARGE words_only state=", i4, str, " entries=", " clean=");
            AbstractC8195vw.x(q, i5, " need=", l2, " window=");
            q.append(size);
            q.append(e);
            q.append(" stored=");
            q.append(str2);
            String sb = q.toString();
            c1552Ox2.getClass();
            C1552Ox2.q0(sb);
            return C0589Fq2.a;
        }
        i = 0;
        i2 = 2;
        A = null;
        this.S.A1 = c4804iM1;
        this.S.M2 = true;
        if (A != null) {
        }
        IE2 ie232 = (IE2) c4804iM1.O;
        C1552Ox2 c1552Ox22 = this.S;
        if (!ie232.a) {
        }
        int i42 = ie232.c;
        int i52 = ie232.d;
        int l22 = 10 << BU2.l(i42 - 1, i, i2);
        int size2 = ie232.g.size();
        if (!ie232.a) {
        }
        if (ie2 != null) {
        }
        StringBuilder q2 = AbstractC5894mj.q("BARGE words_only state=", i42, str, " entries=", " clean=");
        AbstractC8195vw.x(q2, i52, " need=", l22, " window=");
        q2.append(size2);
        q2.append(e);
        q2.append(" stored=");
        q2.append(str2);
        String sb2 = q2.toString();
        c1552Ox22.getClass();
        C1552Ox2.q0(sb2);
        return C0589Fq2.a;
    }
}
