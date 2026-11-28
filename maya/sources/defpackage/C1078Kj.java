package defpackage;

import android.content.Context;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: Kj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1078Kj extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Object R;
    public MC2 S;
    public InterfaceC3872ee1 T;
    public ET1 U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ MC2 X;
    public final /* synthetic */ C6648pk Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ Context a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1078Kj(MC2 mc2, C6648pk c6648pk, String str, Context context, CS cs) {
        super(2, cs);
        this.X = mc2;
        this.Y = c6648pk;
        this.Z = str;
        this.a0 = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1078Kj) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1078Kj c1078Kj = new C1078Kj(this.X, this.Y, this.Z, this.a0, cs);
        c1078Kj.W = obj;
        return c1078Kj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0194 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x017e A[RETURN] */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20, types: [ET1] */
    /* JADX WARN: Type inference failed for: r2v23, types: [ee1] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        InterfaceC7329sT interfaceC7329sT;
        C0246Cj e;
        MC2 mc2;
        Context context;
        C6648pk c6648pk;
        C4625he1 c4625he1;
        Object a;
        Object obj2;
        Object obj3;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        ?? r2 = this.V;
        ?? r3 = 4;
        r3 = 4;
        ?? r4 = 3;
        try {
            try {
                try {
                    try {
                    } catch (Throwable th) {
                        th = th;
                        ((C4625he1) r4).f(null);
                        throw th;
                    }
                } finally {
                    ((ET1) r2).c();
                }
            } catch (Throwable th2) {
                rk1 = new RK1(th2);
            }
            if (r2 == 0) {
                LX2.c(obj);
                interfaceC7329sT = (InterfaceC7329sT) this.W;
                C0454Ej c0454Ej = C1493Oj.f;
                String str = this.X.a;
                synchronized (c0454Ej) {
                    ArrayList arrayList = (ArrayList) c0454Ej.a.get(AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT));
                    e = arrayList != null ? C0454Ej.e(arrayList) : null;
                }
                if (e == null) {
                    return C0589Fq2.a;
                }
                boolean o = this.Y.o();
                long j = o ? 8000L : 60000L;
                long j2 = this.Y.c(this.X.a).a;
                long m = BU2.m(Math.max(Math.min(e.c + 7000, e.b + 30000), j2 > 0 ? j2 + j : 0L) - System.currentTimeMillis(), 0L, 180000L);
                if (m > 8000) {
                    File file = W5.a;
                    C1493Oj c1493Oj = C1493Oj.a;
                    String str2 = o ? "SUPPORT" : "AUTOREPLY";
                    W5.c(str2 + " waiting ms=" + m + " msgs=" + e.a.size());
                }
                this.W = interfaceC7329sT;
                this.V = 1;
                if (AbstractC4040fJ2.d(m, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (r2 != 1) {
                    if (r2 == 2) {
                        ?? r22 = this.T;
                        mc2 = this.S;
                        c6648pk = (C6648pk) this.R;
                        context = (Context) this.W;
                        LX2.c(obj);
                        c4625he1 = r22;
                        C4625he1 c4625he12 = c4625he1;
                        ET1 et1 = C1493Oj.d;
                        this.W = context;
                        this.R = c6648pk;
                        this.S = mc2;
                        this.T = c4625he12;
                        this.U = et1;
                        this.V = 3;
                        a = et1.a(this);
                        obj2 = et1;
                        r4 = c4625he12;
                        if (a == enumC7579tT) {
                            return enumC7579tT;
                        }
                        Object obj4 = r4;
                        C1493Oj c1493Oj2 = C1493Oj.a;
                        this.W = obj4;
                        this.R = obj2;
                        this.S = null;
                        this.T = null;
                        this.U = null;
                        this.V = 4;
                        obj3 = obj2;
                        r3 = obj4;
                        if (C1493Oj.a(context, c6648pk, mc2, this) == enumC7579tT) {
                        }
                        ((C4625he1) r3).f(null);
                        rk1 = C0589Fq2.a;
                        SK1.a(rk1);
                        return C0589Fq2.a;
                    }
                    if (r2 != 3) {
                        if (r2 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Object obj5 = (BT1) this.R;
                        InterfaceC3872ee1 interfaceC3872ee1 = (InterfaceC3872ee1) this.W;
                        LX2.c(obj);
                        obj3 = obj5;
                        r3 = interfaceC3872ee1;
                        ((C4625he1) r3).f(null);
                        rk1 = C0589Fq2.a;
                        SK1.a(rk1);
                        return C0589Fq2.a;
                    }
                    Object obj6 = this.U;
                    InterfaceC3872ee1 interfaceC3872ee12 = this.T;
                    mc2 = this.S;
                    c6648pk = (C6648pk) this.R;
                    context = (Context) this.W;
                    LX2.c(obj);
                    obj2 = obj6;
                    r4 = interfaceC3872ee12;
                    Object obj42 = r4;
                    C1493Oj c1493Oj22 = C1493Oj.a;
                    this.W = obj42;
                    this.R = obj2;
                    this.S = null;
                    this.T = null;
                    this.U = null;
                    this.V = 4;
                    obj3 = obj2;
                    r3 = obj42;
                    if (C1493Oj.a(context, c6648pk, mc2, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    ((C4625he1) r3).f(null);
                    rk1 = C0589Fq2.a;
                    SK1.a(rk1);
                    return C0589Fq2.a;
                }
                interfaceC7329sT = (InterfaceC7329sT) this.W;
                LX2.c(obj);
            }
            InterfaceC1974Sz0 interfaceC1974Sz0 = (InterfaceC1974Sz0) interfaceC7329sT.i().P(C1779Rc1.S);
            HashMap hashMap = C1493Oj.g;
            String str3 = this.Z;
            synchronized (hashMap) {
                if (hashMap.get(str3) == interfaceC1974Sz0) {
                    hashMap.remove(str3);
                }
            }
            String str4 = this.Z;
            Context context2 = this.a0;
            C6648pk c6648pk2 = this.Y;
            mc2 = this.X;
            InterfaceC3872ee1 interfaceC3872ee13 = C1493Oj.e[(str4.hashCode() & Reader.READ_DONE) % 32];
            this.W = context2;
            this.R = c6648pk2;
            this.S = mc2;
            this.T = interfaceC3872ee13;
            this.V = 2;
            C4625he1 c4625he13 = (C4625he1) interfaceC3872ee13;
            if (c4625he13.d(this, null) == enumC7579tT) {
                return enumC7579tT;
            }
            context = context2;
            c6648pk = c6648pk2;
            c4625he1 = c4625he13;
            C4625he1 c4625he122 = c4625he1;
            ET1 et12 = C1493Oj.d;
            this.W = context;
            this.R = c6648pk;
            this.S = mc2;
            this.T = c4625he122;
            this.U = et12;
            this.V = 3;
            a = et12.a(this);
            obj2 = et12;
            r4 = c4625he122;
            if (a == enumC7579tT) {
            }
            Object obj422 = r4;
            C1493Oj c1493Oj222 = C1493Oj.a;
            this.W = obj422;
            this.R = obj2;
            this.S = null;
            this.T = null;
            this.U = null;
            this.V = 4;
            obj3 = obj2;
            r3 = obj422;
            if (C1493Oj.a(context, c6648pk, mc2, this) == enumC7579tT) {
            }
            ((C4625he1) r3).f(null);
            rk1 = C0589Fq2.a;
            SK1.a(rk1);
            return C0589Fq2.a;
        } catch (Throwable th3) {
            th = th3;
            r4 = r3;
            ((C4625he1) r4).f(null);
            throw th;
        }
    }
}
