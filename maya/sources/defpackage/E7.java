package defpackage;

import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class E7 implements InterfaceC1853Rv, InterfaceC4197fx {
    public final Object N;
    public long O;
    public final Object P;

    public /* synthetic */ E7(Object obj, long j, Object obj2) {
        this.P = obj;
        this.N = obj2;
        this.O = j;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [L90, java.lang.Object] */
    public synchronized String a(String str, String str2) {
        long longValue = ((Number) ((InterfaceC0439Ef0) this.P).a()).longValue();
        L90 l90 = (L90) ((HashMap) this.N).get(str);
        if (l90 != null) {
            long j = l90.a;
            if (longValue >= j && longValue - j < this.O) {
                l90.b++;
                return null;
            }
        }
        int i = l90 != null ? l90.b : 0;
        HashMap hashMap = (HashMap) this.N;
        ?? obj = new Object();
        obj.a = longValue;
        obj.b = 0;
        hashMap.put(str, obj);
        if (i > 0) {
            str2 = str2 + " (+" + i + " more)";
        }
        return str2;
    }

    @Override // defpackage.InterfaceC4197fx
    public C8380wf2 d() {
        return (C8380wf2) this.N;
    }

    @Override // defpackage.InterfaceC4197fx
    public long e() {
        InterfaceC4197fx interfaceC4197fx = (InterfaceC4197fx) this.P;
        if (interfaceC4197fx != null) {
            return interfaceC4197fx.e();
        }
        long j = this.O;
        if (j != -1) {
            return j;
        }
        throw new IllegalStateException("No timestamp is available.");
    }

    @Override // defpackage.InterfaceC1853Rv
    public void h(IOException iOException) {
        ((InterfaceC0543Ff0) this.P).l(AbstractC5894mj.n(new StringBuilder("AGENTIC warm failed host="), (String) this.N, " (", iOException.getClass().getSimpleName(), ") - not a fault"));
    }

    @Override // defpackage.InterfaceC1853Rv
    public void l(JK1 jk1) {
        jk1.close();
        long currentTimeMillis = System.currentTimeMillis() - this.O;
        StringBuilder sb = new StringBuilder("AGENTIC warm host=");
        sb.append((String) this.N);
        sb.append(" ms=");
        sb.append(currentTimeMillis);
        sb.append(" http=");
        ((InterfaceC0543Ff0) this.P).l(AbstractC5894mj.m(sb, jk1.Q, " keyless"));
    }

    @Override // defpackage.InterfaceC4197fx
    public EnumC3445cx n() {
        InterfaceC4197fx interfaceC4197fx = (InterfaceC4197fx) this.P;
        return interfaceC4197fx != null ? interfaceC4197fx.n() : EnumC3445cx.N;
    }

    @Override // defpackage.InterfaceC4197fx
    public EnumC3946ex o() {
        InterfaceC4197fx interfaceC4197fx = (InterfaceC4197fx) this.P;
        return interfaceC4197fx != null ? interfaceC4197fx.o() : EnumC3946ex.N;
    }

    @Override // defpackage.InterfaceC4197fx
    public int s() {
        InterfaceC4197fx interfaceC4197fx = (InterfaceC4197fx) this.P;
        if (interfaceC4197fx != null) {
            return interfaceC4197fx.s();
        }
        return 1;
    }

    @Override // defpackage.InterfaceC4197fx
    public EnumC3695dx v() {
        InterfaceC4197fx interfaceC4197fx = (InterfaceC4197fx) this.P;
        return interfaceC4197fx != null ? interfaceC4197fx.v() : EnumC3695dx.N;
    }

    public E7(int i) {
        switch (i) {
            case 5:
                this.P = new C7726u30();
                this.N = new C7726u30();
                return;
            default:
                this.O = 40L;
                int d = EnumC3097bY1.p0.d();
                long[] jArr = new long[d];
                for (int i2 = 0; i2 < d; i2++) {
                    jArr[i2] = -4611686018427387904L;
                }
                this.P = jArr;
                this.N = new float[EnumC3097bY1.p0.d()];
                return;
        }
    }

    public E7(long j) {
        K90 k90 = K90.V;
        this.O = j;
        this.P = k90;
        this.N = new HashMap();
    }

    public E7(String str, LinkedHashSet linkedHashSet, long j) {
        this.N = str;
        this.P = linkedHashSet;
        this.O = j;
    }
}
