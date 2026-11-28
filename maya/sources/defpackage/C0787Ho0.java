package defpackage;

/* renamed from: Ho0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0787Ho0 {
    public int a;
    public float b;
    public final Object c;

    public C0787Ho0(int i, GO go) {
        this.a = i;
        this.c = go;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float a(int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        int i2;
        int i3 = 1;
        C2124Uk2 c2124Uk2 = (C2124Uk2) this.c;
        if (z) {
            int b = HY2.b(c2124Uk2.f, i, z);
            int lineStart = c2124Uk2.f.getLineStart(b);
            int f = c2124Uk2.f(b);
            if (i == lineStart || i == f) {
                z4 = true;
                int i4 = i * 4;
                if (z3) {
                    i3 = z4 ? 2 : 3;
                } else if (z4) {
                    i3 = 0;
                }
                i2 = i4 + i3;
                if (this.a != i2) {
                    return this.b;
                }
                float h = z3 ? c2124Uk2.h(i, z) : c2124Uk2.i(i, z);
                if (z2) {
                    this.a = i2;
                    this.b = h;
                }
                return h;
            }
        }
        z4 = false;
        int i42 = i * 4;
        if (z3) {
        }
        i2 = i42 + i3;
        if (this.a != i2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(float f, CS cs) {
        C7283sH1 c7283sH1;
        int i;
        C0787Ho0 c0787Ho0;
        if (cs instanceof C7283sH1) {
            c7283sH1 = (C7283sH1) cs;
            int i2 = c7283sH1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c7283sH1.T = i2 - Integer.MIN_VALUE;
                Object obj = c7283sH1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c7283sH1.T;
                if (i != 0) {
                    LX2.c(obj);
                    Float f2 = new Float(f);
                    c7283sH1.Q = this;
                    c7283sH1.T = 1;
                    obj = ((InterfaceC0959Jf0) this.c).j(f2, c7283sH1);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0787Ho0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0787Ho0 = c7283sH1.Q;
                    LX2.c(obj);
                }
                c0787Ho0.b += ((Number) obj).floatValue();
                return C0589Fq2.a;
            }
        }
        c7283sH1 = new C7283sH1(this, cs);
        Object obj2 = c7283sH1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c7283sH1.T;
        if (i != 0) {
        }
        c0787Ho0.b += ((Number) obj2).floatValue();
        return C0589Fq2.a;
    }

    public C0787Ho0(C2124Uk2 c2124Uk2) {
        this.c = c2124Uk2;
        this.a = -1;
    }
}
